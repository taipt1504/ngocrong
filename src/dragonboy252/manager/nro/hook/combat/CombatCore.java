package nro.hook.combat;

import nro.hook.core.Body;
import nro.hook.core.Clock;
import nro.mod.TaiptMod;
import nro.mod.auto.AutoSkillExecutor;
import nro.model.Char;
import nro.model.IMapObject;
import nro.model.Mob;
import nro.model.Skill;
import nro.net.Service;
import nro.screen.GameScr;
import nro.util.MyVector;

/**
 * CombatCore (docs/control-manager/FEATURES.md 4.3, P1.3, X2, X3, X7): the one send path of every attack owner, Tàn
 * sát (farm), Săn boss sự kiện (evhunt), Boss cần auto đánh (akb), Tự đánh (ak), the pet's call (petcall) and Skill
 * được chọn (autoskill). The owners still choose what to attack; the core decides whether the packet may go now.
 *
 * Each attack goes through the rules E1-E7 in this order: hard stop (E7: dead, map loading, captcha, no stamina) ->
 * a higher attack owner wants the body (Body) -> the target is alive (E2) -> its skill is the selected one, else one
 * skill select and nothing more this step (E5) -> in the stock reach box (E4) -> the gate (E3) -> one packet with one
 * target in the stock format (E1). Under TDLT (quick) the owners send the stock attack packet as soon as the gate
 * opens, without the cast animation; without TDLT they arm the stock sticky auto-fire (arm), which fires with its own
 * animation and cooldown. Skills without a target use the stock "use alone" path only (E6, cast).
 *
 * Also here, since every owner needs them: the server's cooldown corrections (UPDATE_COOLDOWN, applied on the game
 * thread from the EventBus so a reader never sees the stamp move without the record), and holding the stock TDLT
 * auto-play off while a mod attack owner has the body (given back as it was afterwards). Game thread only.
 */
public final class CombatCore {
   /**
    * No two attack packets closer than this, whatever the skill's cooldown: the 2.5.2 PC client's
    * Service.sendPlayerAttack drops an attack sent less than 500 ms after the previous one (docs/control-manager/
    * research/v252.md section 6), so a faster one would only stand out.
    */
   public static final long MIN_GAP_MS = 500L;
   /** A quick attack waits this much past the skill's cooldown, so network jitter never brings two attacks closer. */
   public static final long MARGIN_MS = 30L;
   /**
    * The server times a skill's cooldown from when it handled the last attack, not from when we sent it, and on
    * Vũ trụ 4 it handles them 54-445 ms after the send (s90). An attack sent less than 150 ms after the previous one's
    * exp showed up was taken 34 % of the time, 250 ms or more 66-71 % (farm-strategy.md section 21). So the next attack
    * also waits until coolDown - PACE_EARLY_MS after the previous one's exp was seen. Only ever later than the stock
    * client, never sooner. s91 (Vũ trụ 4, 3 × 150 s each): 100 ms took 90 % of the attacks and 722 k TN a minute,
    * 250 ms 80 % and 661 k, none 65 % and 520 k.
    */
   public static final long PACE_EARLY_MS = 100L;
   /**
    * Variant "gp" (gap pad): when our previous packet's exp was not seen (someone else's kill, refused, a dead mob),
    * the server may still have handled it late and timed the cooldown from then. Run T5 (Vũ trụ 15, map 94): a packet
    * sent less than 580 ms after such a packet (skill cooldown 500 ms) got exp 32 % of the time and none at all with
    * the mob alive 44 %; 580-650 ms after, 62 % and 11 %. So the next one waits cd + the median round trip (clamped to
    * GAP_PAD_MIN_MS..GAP_PAD_MAX_MS) after that send.
    */
   static final long GAP_PAD_MIN_MS = 80L;
   static final long GAP_PAD_MAX_MS = 250L;
   /** The stock sticky fire is armed again at most this often by the owners that ask for a paced arm. */
   public static final long ARM_MS = 1000L;
   /** A skill select is not repeated for the same skill within this long while it has not taken (E5). */
   static final long SELECT_MS = 1000L;
   /** Skill được chọn goes in while the selected attack skill has at least this much cooldown left (4.3). */
   public static final long SLOT_MS = 300L;

   /**
    * A stock cast of the current skill is on screen and its packet 54/-60 (sent at the last frame of the animation,
    * Char.setAttack) has not gone yet while a target is focused: a skill select now would make the server take that
    * packet as the new skill (it uses the skill it holds), cooling the new skill down on the server. Pure.
    */
   static boolean castPending(boolean painting, boolean sent, boolean focus) {
      return painting && !sent && focus;
   }

   /** castPending now: a new focus would also take the cast's packet (Char.setAttack hits whatever is focused then). */
   public static boolean castPending() {
      Char me = Char.myCharz();
      return castPending(me.skillPaint != null, me.hasSendAttack, me.mobFocus != null || me.charFocus != null);
   }

   /** Results of hitMob / hitChar. */
   public static final int SENT = 0;
   /** The gate is closed (cooldown, the 500 ms floor, the exp pace): try again on a later frame. */
   public static final int WAIT = 1;
   /** Another skill was selected (one 34); the attack goes out at a later step. */
   public static final int SWITCH = 2;
   public static final int DEAD = 3;
   public static final int FAR = 4;
   /** Hard stop (E7). */
   public static final int STOP = 5;
   /** A higher attack owner wants the body. */
   public static final int BUSY = 6;

   /** The game calls that are not attack packets: GameScr in the game, a recorder in a test. */
   public interface Wire {
      /** One skill select as a key press (GameScr.doSelectSkill: cmd 34 when it changes). */
      void select(Skill s);

      /** The stock sticky auto-fire on a target (GameScr.doDoubleClickToObj). */
      void arm(IMapObject target);

      /** Stops the stock auto-fire (GameScr.auto = 0), so it never fires beside a quick attack. */
      void holdFire();

      /** GameScr.auto: > 0 while the stock auto-fire is armed. */
      int auto();

      /** A skill without a target, as the stock client uses it (GameScr.doUseSkillNotFocus: 34 then -45). */
      void useAlone(Skill s);

      /** A skill on the focused target, as a key press (GameScr.doUseSkill). */
      void useOn(Skill s);

      /** Skill được chọn: the mod's double tap (AutoSkillExecutor.useBuffSkill). */
      void useOwn(Skill s);

      /** A captcha mob is up (GameScr.mobCapcha). */
      boolean captcha();
   }

   /** The game build's Wire. */
   static final class GameWire implements Wire {
      public void select(Skill s) {
         Char me = Char.myCharz();
         GameScr g = GameScr.gI();
         if (s.template.isSkillSpec() || me.isCreateDark || g.isCharging() || me.taskMaint == null
            || me.taskMaint.taskId <= 1) {
            g.doSelectSkill(s, true); // the stock rules where they differ (a special skill, charging, a new player)
            return;
         }

         // the select alone, as doSelectSkill's select, without its doFire: with a mob focused that fire starts the
         // stock cast, whose packet 54 goes out at the end of its animation with the skill the server holds then,
         // after the next select (runs T10: Galick and Antomic in turns got exp from half of their packets)
         Service.gI().selectSkill(s.template.id);
         g.lastSkill = s;
         me.myskill = s;
         g.selectedIndexSkill = -1;
         g.resetButton();
      }

      public void arm(IMapObject target) {
         GameScr.gI().doDoubleClickToObj(target);
      }

      public void holdFire() {
         GameScr.gI().auto = 0;
      }

      public int auto() {
         return GameScr.gI().auto;
      }

      public void useAlone(Skill s) {
         GameScr.gI().doUseSkillNotFocus(s);
      }

      public void useOn(Skill s) {
         GameScr.gI().doUseSkill(s, true);
      }

      public void useOwn(Skill s) {
         AutoSkillExecutor.useBuffSkill(s);
      }

      public boolean captcha() {
         return GameScr.gI().mobCapcha != null;
      }
   }

   private static Wire wire = new GameWire();
   /** Our last attack packet of any owner, and its skill (template id). */
   private static long lastSend = -1L;
   private static int lastSendSkill = -1;
   /** The send whose exp was seen last (Tàn sát's attribution, landed) and when. */
   private static long landFor = -2L;
   private static long landSeenAt;
   /** The last stock arm of the paced owners. */
   private static long armAt;
   /** The last skill select asked for, when, and the skill selected before it (E5). */
   private static Skill selected;
   private static long selectedAt;
   private static Skill selectedOver;
   /** The server's last cooldown correction: when (Clock) and the ms it said were left. */
   private static long syncAt;
   private static int syncLeft;
   /** Skill id (Integer) -> the stamp (Long) the server's last correction of that skill wrote (syncStamp). */
   private static final java.util.Hashtable syncStamps = new java.util.Hashtable();
   /**
    * The last attack packet of the whole client (Service.sendPlayerAttack through attackPacket: CombatCore's, the stock
    * fire's, the pet call's, Trị thương's), and how many the floor dropped.
    */
   private static long lastPacket = -1L;
   private static int floorDrops;
   /** Attack packets of any kind that went out (attackPacket let them through): Link's "unanswered attacks". */
   private static int packets;
   /** Attack packets CombatCore sent so far, and the owner level of the last one (the owners book their own sends). */
   private static int sends;
   private static int lastSendLevel = -1;
   /**
    * Own hit exps seen so far, when the last one was confirmed (Clock) and its amount. The -3's byte (Controller
    * PLAYER_UP_EXP) only says which stat rises (0 power, 1 potential, 2 both; the official server sends 2 for our own
    * hits: bench-2026-11-02.md), never who caused it: an exp of any type is ours only when it comes within HP_EXP_MS
    * (either order) of an HP drop of a target we attacked in the last WATCH_MS (onExp, watchTick).
    */
   private static int ownExps;
   private static long ownExpAt = -1L;
   private static long ownExpAmount;
   /** When the last exp of any type came (Clock), -1 none: the power-limit fallback needs none for a minute. */
   private static long anyExpAt = -1L;
   /** An exp and the HP drop of our hit come this close (the same frame, in practice). */
   static final long HP_EXP_MS = 100L;
   /**
    * Send-to-own-exp round trips of the last RTT_N own hits, always kept (CombatTrace's ring fills only with the trace
    * on), and their p90, -1 until RTT_MIN samples: MoveCore sizes its pull-back window on it.
    */
   static final int RTT_N = 16;
   static final int RTT_MIN = 4;
   private static final long[] rtts = new long[RTT_N];
   private static final long[] rttSorted = new long[RTT_N];
   private static int rttCount;
   private static long rttP90 = -1L;
   private static long rttMed = -1L;
   /** A target stays watched for its HP drop this long after our attack packet at it (CombatTrace.RESOLVE_MS). */
   static final long WATCH_MS = 1500L;
   static final int WATCH = 8;
   /**
    * The targets of our recent attack packets (a Mob or a Char), their HP last read, the send time, the time of their
    * last HP drop not yet given to an exp (-1 none), and whether an exp was given to that packet already (one per packet).
    */
   private static final Object[] wTarget = new Object[WATCH];
   private static final long[] wHp = new long[WATCH];
   private static final long[] wSent = new long[WATCH];
   private static final long[] wDrop = new long[WATCH];
   private static final boolean[] wHit = new boolean[WATCH];
   /** CombatCore's own packet about to go through attackPacket: its exact target (any other packet: the focus). */
   private static Object sending;
   /** An exp not yet matched to an HP drop: when it came (-1 none) and its amount. */
   private static long pendExpAt = -1L;
   private static long pendExpAmount;
   /** The EventBus listener of the exp is registered (lazily, from the first tick in game). */
   private static boolean wired;
   /** Server cooldown corrections applied so far (farm.cdsync counts them from the farm's start). */
   private static int syncs;
   /** The stock TDLT auto-play is held off by us, and what it was before. */
   private static boolean autoPlayHeld;
   private static boolean autoPlayWas;
   /**
    * The strategy choices of the attack owners in force by default (docs/control-manager/research/combat-deep-dive.md
    * section A/B): "kt" Tàn sát's target choice by expected pay and last-hit chance, "ks" the last hit on a shared
    * boss (akb, the event hunter), "st" the stuck walk of Tàn sát without TDLT (on again since run N3 of
    * bench-2026-11-02.md: kills per minute even with kt alone, a third of its TRAVEL time; it was off after run N1,
    * where it fired while the stock fire was hitting); "ks" off since run E2: fewer boss last hits per hour than
    * without it. Off until measured: "ks2" (never holds; in a boss's final
    * window the strongest skill at the floor cadence, the gate alone, KillShot.floorSkill; wins over "ks"), "hf" (the
    * event hunter's zone order by what it saw, EventHunter.rank; on since run S2), "gp" (the gap pad after a packet
    * with no exp seen, padAt; on since run T6: landed hits a minute +7 %, TN a minute +10 %). Bug fixes are never variants.
    */
   public static final String DEFAULT_VARIANT = "kt-st-hf-gp";
   /**
    * The in-session A/B variant of the attack owners (bench runs only: -Dnro.bench=true and the manager's
    * "act variant <name>"; never a setting): tags joined by '-' (has), "base" none of them (the behaviour before
    * combat-deep-dive.md). CombatTrace prints it on every attack line.
    */
   private static String variant = DEFAULT_VARIANT;

   private CombatCore() {
   }

   /** Tests: game calls go to w from now on; null puts the game's back. */
   static void use(Wire w) {
      wire = w != null ? w : new GameWire();
   }

   /** Tests: forget every send, landing, arm and select. */
   static void reset() {
      lastSend = -1L;
      lastSendSkill = -1;
      lastPacket = -1L;
      floorDrops = 0;
      landFor = -2L;
      landSeenAt = 0L;
      armAt = 0L;
      selected = null;
      selectedAt = 0L;
      selectedOver = null;
      syncs = 0;
      syncStamps.clear();
      sends = 0;
      lastSendLevel = -1;
      ownExps = 0;
      ownExpAt = -1L;
      ownExpAmount = 0L;
      anyExpAt = -1L;
      rttCount = 0;
      rttP90 = -1L;
      rttMed = -1L;
      for (int i = 0; i < WATCH; i++) {
         wTarget[i] = null;
      }

      sending = null;
      pendExpAt = -1L;
      variant = DEFAULT_VARIANT;
   }

   /**
    * Once per frame in game, before the owners (ManagerHook.tick): the stock TDLT auto-play stays off while Tàn sát,
    * akb or the event hunter wants the body (one decision maker: it re-picks skills and mobs), and gets back the value
    * it had once none of them does.
    */
   public static void tick() {
      if (!wired) {
         wired = true;
         nro.hook.core.EventBus.listen(nro.net.Cmd.PLAYER_UP_EXP, new nro.hook.core.EventBus.Listener() {
            public void on(nro.hook.core.EventBus.Event e) {
               onExp(e.a, e.b); // a: the stat that rises (0 power, 1 potential, 2 both), not who caused it; b: the amount
            }
         });
      }

      if (Body.attackOwnerAbove(Body.AK)) {
         if (!autoPlayHeld) {
            autoPlayHeld = true;
            autoPlayWas = GameScr.isAutoPlay;
         }

         GameScr.isAutoPlay = false;
         Char me = Char.myCharz();
         if (stockBean(GameScr.canAutoPlay, nro.hook.core.Values.on(nro.hook.supply.BeanKeeper.get("eatbean")),
            TaiptMod.isMeDead(), nro.hook.supply.BeanKeeper.beans(me.arrItemBag) > 0, me.cHP, me.cHPFull, me.cMP, me.cMPFull)) {
            GameScr.gI().doUseHP(); // the stock auto-play's own step, with its 10 s cooldown
         }
      } else if (autoPlayHeld) {
         autoPlayHeld = false;
         GameScr.isAutoPlay = autoPlayWas;
      }

      watchTick(Clock.now());
      CombatTrace.tick(Clock.now());
   }

   /**
    * While the stock TDLT auto-play is held off for an attack owner, whether to eat a bean now as that auto-play would
    * (GameScr.update: HP or KI at most 20 % -> doUseHP; under TDLT the stock client turns auto-play on at the first
    * attack). Run R1 of bench-2026-11-02.md: 5 deaths in zone 15 with 8 beans in the bag, none eaten, each revive at
    * 7-10 % HP straight back into the fight. Auto đậu thần (eatbean) on keeps its own percentages and reserve. An empty
    * bag asks nothing: doUseHP would post "hết đậu" every frame (its cooldown starts only on a bean eaten). Pure.
    */
   static boolean stockBean(boolean canAutoPlay, boolean eatOn, boolean dead, boolean hasBean, long hp, long hpFull,
      long mp, long mpFull) {
      return canAutoPlay && !eatOn && !dead && hasBean && (hpFull > 0L && hp <= hpFull * 20L / 100L || mpFull > 0L && mp <= mpFull * 20L / 100L);
   }

   /** Under TDLT (and not suspended by a player's attack): quick attacks and teleports; else the stock fire and walk. */
   public static boolean quick() {
      return GameScr.canAutoPlay && !GameScr.isAutoPlaySuspended;
   }

   /** Why no attack may go out now (E7), "" when it may. Pure. */
   static String stopReason(boolean dead, boolean loading, boolean captcha, long stamina) {
      if (dead) return "chết";
      if (loading) return "đang tải map";
      if (captcha) return "captcha";
      if (stamina <= 0L) return "hết thể lực";
      return "";
   }

   /** Hard stop (E7) of the character now: dead, loading a map, a captcha, no stamina. */
   public static boolean stopped() {
      Char me = Char.myCharz();
      return stopReason(TaiptMod.isMeDead(), Char.isLoadingMap, wire.captcha(), me.cStamina).length() > 0;
   }

   /**
    * An owner at this level may act: no attack owner above it wants the body, and for the owners with a claim (Tàn
    * sát, akb, the event hunter) no trip and no HomeHeal either (FEATURES.md 4.2: the trips over the attack owners;
    * combat audit bug 2), except the event hunter's own travel. The pet keeper and ak only ask (X26).
    */
   private static boolean mayAct(int level) {
      return !Body.attackOwnerAbove(level) && !(level >= Body.FARM && tripHolds(level));
   }

   /** A trip or HomeHeal holds the body over this attack owner (not the event hunter's own travel, "event"). Pure on Body. */
   static boolean tripHolds(int level) {
      return Body.busyAt(Body.HOME) || Body.busyAt(Body.TRIP) && !(level == Body.EVENT && Body.ownerAt(Body.TRIP).equals("event"));
   }

   /**
    * A mob alive for every attack owner (E2). Dead since its NPC_DIE: Mob.startDie sets isDisable, and only NPC_LIVE
    * (or a new map's mob list) clears it, so a late MOB_HP or a hit effect (setInjure) that gives a dead mob HP 1 and
    * the hurt status never makes it look alive (lượt 73: 14 of 17 blocked mobs, 51 false respawns). A live mob at
    * exactly 1 HP is alive: a fresh mob the first hit would kill is left at HP 1 (server-combat.md section 4: the
    * damage on a full-HP mob is capped to hp - 1), and the hit that takes that 1 HP is the kill and the drop.
    */
   public static boolean alive(Mob m) {
      return m != null && m.status != 0 && m.status != 1 && m.hp > 0L && !m.isDisable;
   }

   /** A char target (boss, event creature) is alive: still in the map's list, HP above 0 (E2). */
   public static boolean alive(Char c) {
      return c != null && c.cHP > 0L && GameScr.vCharInMap.contains(c);
   }

   /** The stock fire's reach box (E4): dx - 20 px across (24 at least), the skill's dy up and down (24 at least). Pure. */
   public static boolean reach(int dx, int dy, int skillDx, int skillDy) {
      return Math.abs(dx) <= Math.max(24, skillDx - 20) && Math.abs(dy) <= Math.max(24, skillDy);
   }

   /**
    * The attack gate (E3), pure: the skill's cooldown plus MARGIN_MS since it was last used (since our own last packet
    * with it when that was later: a server correction that moves the stamp back never brings a packet sooner), the
    * MIN_GAP_MS floor since our last attack packet of any owner (lastSend <= 0: none yet), and not before pacedAt.
    */
   public static boolean due(long now, long lastCast, long coolDown, long lastSend, boolean sameSkill, long pacedAt) {
      long from = sameSkill && lastSend > lastCast ? lastSend : lastCast;
      return now - from >= coolDown + MARGIN_MS && (lastSend <= 0L || now - lastSend >= MIN_GAP_MS) && now >= pacedAt;
   }

   /** The exp pace of E3: our last packet's exp was seen, so the next one with that skill waits for cd - 100 after it. */
   private static long pacedAt(Skill s) {
      if (s.template.id != lastSendSkill) {
         return 0L;
      }

      if (landFor == lastSend) {
         return landSeenAt + s.coolDown - PACE_EARLY_MS;
      }

      // Tàn sát only: it alone reports its exp (landed); the other owners would be padded after every packet, and a
      // boss or an event creature gives no exp at all
      return has("gp") && lastSendLevel == Body.FARM ? padAt(lastSend, s.coolDown, rttMed) : 0L;
   }

   /** Variant gp, pure: the earliest next send after a packet sent at sent whose exp was not seen (lastSend <= 0: none). */
   static long padAt(long sent, long coolDown, long rttMedian) {
      if (sent <= 0L) {
         return 0L;
      }

      long pad = rttMedian < GAP_PAD_MIN_MS ? GAP_PAD_MIN_MS : rttMedian > GAP_PAD_MAX_MS ? GAP_PAD_MAX_MS : rttMedian;
      return sent + coolDown + pad;
   }

   /** The gate is open for this skill now (E3): the owners that teleport first jump only in a slot the attack may use. */
   public static boolean ready(Skill s, long now) {
      return due(now, s.lastTimeUseThisSkill, s.coolDown, lastSend, s.template.id == lastSendSkill, pacedAt(s))
         && floorOpen(now);
   }

   /** MIN_GAP_MS has passed since the client's last attack packet of any kind (attackPacket). */
   public static boolean floorOpen(long now) {
      return lastPacket <= 0L || now - lastPacket >= MIN_GAP_MS;
   }

   /**
    * Service.sendPlayerAttack, first thing (tools/manager/apply_hooks.py): every attack packet of the client passes
    * here, CombatCore's own, the stock fire (Char.setAttack), the pet call, Trị thương (combat audit bug 4). One less
    * than MIN_GAP_MS after the previous one is dropped, as the 2.5.2 PC client drops it (research/v252.md section 6):
    * the mod never makes two attack packets closer than that. type 0 sends nothing.
    * @return whether the packet may go
    */
   public static boolean attackPacket(int type) {
      if (type == 0) {
         return true;
      }

      long now = Clock.now();
      if (!floorOpen(now)) {
         floorDrops++;
         return false;
      }

      long prev = lastPacket;
      lastPacket = now;
      packets++;
      Object t = sending;
      sending = null;
      if (t == null) {
         Char me = Char.myCharz(); // the stock fire, the pet call: at the focus
         t = me.mobFocus != null ? (Object)me.mobFocus : me.charFocus;
         if (t != null && type > 0) {
            CombatTrace.stock(t, me.myskill, now, prev); // ours went to CombatTrace at hitMob / hitChar
         }
      }

      if (t != null) {
         watch(t, now);
      }

      return true;
   }

   private static long hpOf(Object t) {
      return t instanceof Mob ? ((Mob)t).hp : ((Char)t).cHP;
   }

   /** Our attack packet at t went out now: t is watched for an HP drop for WATCH_MS (the oldest slot is reused). */
   private static void watch(Object t, long now) {
      int slot = 0;
      for (int i = 0; i < WATCH; i++) {
         if (wTarget[i] == null || now - wSent[i] > WATCH_MS) {
            slot = i;
            break;
         }

         if (wSent[i] < wSent[slot]) slot = i;
      }

      wTarget[slot] = t;
      wHp[slot] = hpOf(t);
      wSent[slot] = now;
      wDrop[slot] = -1L;
      wHit[slot] = false;
   }

   /**
    * Every frame, after the server messages were drained: an HP drop of a watched target (MOB_HP and NPC_DIE set the
    * mob's hp, a char's is read) is our hit when an exp came within HP_EXP_MS; an exp left unmatched that long is
    * other exp (the pet's, the egg's, a clan share, a quest).
    */
   static void watchTick(long now) {
      for (int i = 0; i < WATCH; i++) {
         Object t = wTarget[i];
         if (t == null) {
            continue;
         }

         if (now - wSent[i] > WATCH_MS) {
            wTarget[i] = null;
            continue;
         }

         long hp = hpOf(t);
         if (hp < wHp[i] && !wHit[i]) {
            if (pendExpAt >= wSent[i] && now - pendExpAt <= HP_EXP_MS) { // an exp never comes before its packet
               own(i, now, pendExpAmount);
               pendExpAt = -1L;
            } else {
               wDrop[i] = now;
            }
         }

         wHp[i] = hp;
      }

      if (pendExpAt >= 0L && now - pendExpAt > HP_EXP_MS) {
         pendExpAt = -1L; // not ours
      }
   }

   private static void own(int slot, long now, long amount) {
      wHit[slot] = true;
      ownExps++;
      ownExpAt = now;
      ownExpAmount = amount;
      noteRtt(now - wSent[slot]);
   }

   /** One send-to-own-exp round trip (ms): the p90 of the last RTT_N is worked out here, not on every read. */
   static void noteRtt(long ms) {
      if (ms < 0L) {
         return;
      }

      nro.hook.core.Ping.sample(ms, Clock.now());

      rtts[rttCount++ % RTT_N] = ms;
      int n = Math.min(rttCount, RTT_N);
      if (n < RTT_MIN) {
         return;
      }

      System.arraycopy(rtts, 0, rttSorted, 0, n);
      java.util.Arrays.sort(rttSorted, 0, n);
      rttP90 = rttSorted[Math.min(n - 1, n * 9 / 10)];
      rttMed = rttSorted[n / 2];
   }

   /** The p90 of our last own hits' send-to-exp round trips (ms), -1 until RTT_MIN of them. */
   public static long rttP90() {
      return rttP90;
   }

   /** Attack packets the floor dropped (attackPacket). */
   public static int packets() {
      return packets;
   }

   public static int floorDrops() {
      return floorDrops;
   }

   /**
    * Tàn sát saw the exp of our attack packet sent at sentAt (its own attribution: the exp within its window of that
    * send, not a pet's or someone else's): the next attack with that skill is paced on it (E3).
    */
   public static void landed(long sentAt, long now) {
      landFor = sentAt;
      landSeenAt = now;
   }

   /** When our last attack packet of any owner went out, -1 for none yet. */
   public static long lastSend() {
      return lastSend;
   }

   /**
    * One skill select for the owner at this level (E5): nothing when the skill is already selected or was just asked
    * for. The attack with it goes out at a later step.
    * @return whether the select was sent now
    */
   public static boolean select(int level, Skill s, long now) {
      Char me = Char.myCharz();
      if (s == null || me.myskill == s || !mayAct(level) || stopped()) {
         return false;
      }

      if (castPending(me.skillPaint != null, me.hasSendAttack, me.mobFocus != null || me.charFocus != null)) {
         return false; // a cast of the current skill has not sent its packet yet: it would go out with the new one
      }

      if (s == selected && me.myskill == selectedOver && now - selectedAt < SELECT_MS) {
         return false; // asked already and not taken yet (charging, a dark skill): no 34 again
      }

      selected = s;
      selectedAt = now;
      selectedOver = me.myskill;
      wire.select(s);
      return true;
   }

   /**
    * The stock sticky auto-fire on target for the owner at this level (STOCK mode, without TDLT): the stock walk into
    * reach, its own cooldown and cast. paced: only while the stock fire is not armed and at most once per ARM_MS (ak,
    * akb, the event hunter); unpaced: now (Tàn sát re-arms on a new target at once, counting its re-arms itself).
    * @return whether it was armed now
    */
   public static boolean arm(int level, IMapObject target, boolean paced, long now) {
      if (target == null || !mayAct(level) || stopped()) {
         return false;
      }

      if (paced && (wire.auto() > 0 || now - armAt < ARM_MS)) {
         return false;
      }

      wire.arm(target);
      armAt = now;
      return true;
   }

   /** The next paced arm may go out at once (a new target, another skill). */
   public static void rearm() {
      armAt = 0L;
   }

   /** Stops the stock sticky auto-fire (it would fire beside a quick attack, or walk off during a preemption). */
   public static void holdFire() {
      wire.holdFire();
   }

   /** Quick attack (TDLT) at a mob: the stock packet 54 with this one mob (E1). Reach: where it is or its spawn point. */
   public static int hitMob(int level, Mob m, Skill s, long now) {
      Char me = Char.myCharz();
      boolean near = reach(me.cx - m.x, me.cy - m.y, s.dx, s.dy) || reach(me.cx - m.xFirst, me.cy - m.yFirst, s.dx, s.dy);
      int r = check(level, alive(m), near, s, now);
      if (r != SENT) {
         return r;
      }

      wire.holdFire(); // the stock auto-fire would cast at it too
      CombatTrace.mob(level, m, s, now, lastSend);
      sending = m;
      MyVector v = new MyVector("vMob");
      v.addElement(m);
      send(level, s, v, new MyVector(""), 1, now);
      return SENT;
   }

   /** Quick attack (TDLT) at a char (boss, event creature): the stock packet -60 with this one char (E1). */
   public static int hitChar(int level, Char c, Skill s, long now) {
      Char me = Char.myCharz();
      int r = check(level, alive(c), reach(me.cx - c.cx, me.cy - c.cy, s.dx, s.dy), s, now);
      if (r != SENT) {
         return r;
      }

      wire.holdFire();
      CombatTrace.chr(level, c, s, now, lastSend);
      sending = c;
      MyVector v = new MyVector("vChar");
      v.addElement(c);
      send(level, s, new MyVector("vMob"), v, 2, now);
      return SENT;
   }

   /** E7, the owner, E2, E5, E4, E3 in this order; SENT means the packet may go now. */
   private static int check(int level, boolean alive, boolean near, Skill s, long now) {
      if (stopped()) {
         return STOP;
      }

      if (!mayAct(level)) {
         return BUSY;
      }

      if (!alive) {
         return DEAD;
      }

      if (Char.myCharz().myskill != s) {
         select(level, s, now);
         return SWITCH;
      }

      if (!near) {
         return FAR;
      }

      return ready(s, now) ? SENT : WAIT;
   }

   private static void send(int level, Skill s, MyVector mobs, MyVector chars, int type, long now) {
      s.lastTimeUseThisSkill = now; // what the stock cast stamps
      Service.gI().sendPlayerAttack(mobs, chars, type);
      sending = null;
      lastSend = now;
      lastSendSkill = s.template.id;
      lastSendLevel = level;
      sends++;
   }

   /** When the client's last attack packet of any kind left (attackPacket), -1 none. */
   public static long lastPacketAt() {
      return lastPacket;
   }

   /** Attack packets CombatCore sent so far: an owner books a send of its own when this moves (sendLevel). */
   public static int sends() {
      return sends;
   }

   /** The owner level of the last attack packet CombatCore sent, -1 none. */
   public static int sendLevel() {
      return lastSendLevel;
   }

   /**
    * A skill a player presses on its own (freeze, buffs, charges) for the owner at this level: a "use alone" skill
    * through the stock path without a target (E6: 34, then -45), any other on the focused mob.
    * @return whether it was used now
    */
   public static boolean cast(int level, Mob focus, Skill s) {
      if (!mayAct(level) || stopped()) {
         return false;
      }

      Char.myCharz().mobFocus = focus;
      if (s.template.isUseAlone()) {
         wire.useAlone(s);
      } else {
         wire.useOn(s);
      }

      return true;
   }

   /** Skill được chọn (autoskill): the mod's double tap on the skill, in a slot (slotFree) only. */
   public static void useOwn(Skill s) {
      wire.useOwn(s);
   }

   /**
    * Whether Skill được chọn may go in now (4.3): always while no attack owner wants the body; else only while the
    * selected attack skill has SLOT_MS or more of its cooldown left, so it never delays the owner's next attack.
    */
   public static boolean slotFree(long now) {
      Skill s = Char.myCharz().myskill;
      return slot(Body.attackOwnerAbove(0), s != null ? s.coolDown : 0L, s != null ? now - s.lastTimeUseThisSkill : 0L);
   }

   /** Pure part of slotFree. */
   static boolean slot(boolean attacking, long coolDown, long sinceCast) {
      return !attacking || coolDown - sinceCast >= SLOT_MS;
   }

   /**
    * The server's cooldown correction (UPDATE_COOLDOWN -94, through the EventBus): the stock stamp move, applied here
    * on the game thread, with its record (syncAt), so Tàn sát never sees the stamp move without it.
    */
   public static void onCooldown(int skillId, int left) {
      long now = Clock.now();
      Char me = Char.myCharz();
      boolean applied = false;
      for (int i = 0; me.vSkill != null && i < me.vSkill.size(); i++) {
         Skill skill = (Skill)me.vSkill.elementAt(i);
         if (skill != null && skill.skillId == skillId && left < skill.coolDown) {
            skill.lastTimeUseThisSkill = now - (skill.coolDown - left);
            syncStamps.put(new Integer(skill.skillId), new Long(skill.lastTimeUseThisSkill));
            syncAt = now;
            syncLeft = left;
            applied = true;
         }
      }

      if (applied) {
         syncs++;
      }
   }

   /**
    * Server cooldown corrections applied so far. UPDATE_COOLDOWN is a periodic sync of the official server, not a
    * refusal (server-combat.md section 7): this counts them, not refused attacks.
    */
   public static int syncs() {
      return syncs;
   }

   /**
    * The stamp the server's last correction of this skill wrote, -1 none: a skill whose stamp equals it was moved by
    * the server, not by a cast (combat audit bug 3: one global sync time made a real cast after a correction of
    * another skill look like a correction).
    */
   public static long syncStamp(Skill s) {
      Long v = s != null ? (Long)syncStamps.get(new Integer(s.skillId)) : null;
      return v != null ? v.longValue() : -1L;
   }

   /**
    * PLAYER_UP_EXP (-3), on the game thread: the server sends one per hit at once, none for a hit on a dead mob. type
    * only picks the stat that rises (Controller.java PLAYER_UP_EXP: 0 power, 1 potential, 2 both), so any type is our
    * hit when a watched target lost HP within HP_EXP_MS before it, or loses some within HP_EXP_MS after (watchTick);
    * else it is the pet's, the egg's, a clan share or a quest's. Known limit: such exp in the frame of someone else's
    * drop on our target counts as ours.
    */
   public static void onExp(int type, long amount) {
      long now = Clock.now();
      anyExpAt = now;
      int best = -1;
      for (int i = 0; i < WATCH; i++) {
         if (wTarget[i] != null && !wHit[i] && wDrop[i] >= 0L && now - wDrop[i] <= HP_EXP_MS
            && (best < 0 || wSent[i] < wSent[best])) {
            best = i;
         }
      }

      if (best >= 0) {
         own(best, now, amount);
         return;
      }

      pendExpAt = now; // an older unmatched one is not ours
      pendExpAmount = amount;
   }

   /** When the last exp of any type came (Clock), -1 none. */
   public static long anyExpAt() {
      return anyExpAt;
   }

   /** Own hit exps seen so far (an exp with an HP drop of our target): an owner books one of its hits as landed when this moves. */
   public static int ownExps() {
      return ownExps;
   }

   /** When the last own hit exp was confirmed (Clock: the frame of the exp or of the HP drop that came second), -1 none. */
   public static long ownExpAt() {
      return ownExpAt;
   }

   /** The amount of the last own hit exp. */
   public static long ownExpAmount() {
      return ownExpAmount;
   }

   /** The A/B variant in force (DEFAULT_VARIANT unless a bench run set another). */
   public static String variant() {
      return variant;
   }

   /** Whether the variant in force has this strategy tag ("kt", "ks", "st", "ks2", "hf"). */
   public static boolean has(String tag) {
      return hasTag(variant, tag);
   }

   /** Pure part of has: tag is one of the '-'-separated parts of name. */
   static boolean hasTag(String name, String tag) {
      int from = 0;
      while (from <= name.length()) {
         int end = name.indexOf('-', from);
         if (end < 0) end = name.length();
         if (name.substring(from, end).equals(tag)) return true;
         from = end + 1;
      }

      return false;
   }

   /**
    * Sets the A/B variant: only in a bench run (bench) and for a name of 1-16 letters, digits, '_' or '-'.
    * @return whether it was set
    */
   public static boolean setVariant(String name, boolean bench) {
      if (!bench || name == null || name.length() == 0 || name.length() > 16) {
         return false;
      }

      for (int i = 0; i < name.length(); i++) {
         char ch = name.charAt(i);
         if (!(ch >= 'a' && ch <= 'z' || ch >= 'A' && ch <= 'Z' || ch >= '0' && ch <= '9' || ch == '_' || ch == '-')) {
            return false;
         }
      }

      variant = name;
      CombatTrace.mark("VARIANT", Clock.now(), name);
      return true;
   }

   /** When the last server cooldown correction was applied (0 none). */
   public static long syncAt() {
      return syncAt;
   }

   public static int syncLeft() {
      return syncLeft;
   }
}
