package nro.hook.farm;

import java.util.Hashtable;
import java.util.Vector;

import nro.hook.combat.CombatCore;
import nro.hook.combat.CombatTrace;
import nro.hook.combat.SkillBook;
import nro.hook.combat.SkillPick;
import nro.hook.combat.TimeBudget;
import nro.hook.core.Body;
import nro.hook.core.Clock;
import nro.hook.core.MapChange;
import nro.hook.core.PickCore;
import nro.hook.core.Values;
import nro.hook.core.ZoneCore;
import nro.map.MovePoint;
import nro.map.TileMap;
import nro.map.Waypoint;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.model.ItemMap;
import nro.model.Mob;
import nro.model.Skill;
import nro.model.SkillTemplate;
import nro.net.Service;
import nro.screen.GameScr;

/**
 * Tàn sát v2 (docs/control-manager/TANSAT.md): chooses which mob to kill next and lets the stock client do the
 * rest. Game thread only.
 *
 * Stock-client behaviour is kept on purpose: the engine only sets the focus and the skill, then arms the stock
 * auto-fire (doDoubleClickToObj -> GameScr.auto = 10). The stock loop fires every 5 frames through doFire, which
 * walks to dx - 20 px of the mob, honours cooldown, KI, stamina and the cast animation, and sends one attack packet
 * with one target. What the engine adds is the choice: sticky targets, travel + kill time with one step of
 * look-ahead, skipping mobs other players are hitting, waiting at the next respawn instead of hopping zones, picking
 * up own drops, and teleporting to mobs only while TDLT (canAutoPlay) is on, as the stock auto-play does.
 */
public final class FarmEngine {
   private static final long DECIDE_MS = 150L;
   /** A mob whose HP dropped while we were not attacking it counts as contested for this long. */
   private static final long CONTESTED_MS = 4000L;
   /**
    * Time between two teleports under TDLT. The stock auto-play moves once per 20 frames (0.8 s at the stock speed);
    * 400 ms paid as well as 200 ms (farm-strategy.md 14.11).
    */
   static final long TELE_GAP_MS = 400L;
   /** Char.statusMe while the client flies back to where the server reset us (Char.setResetPoint). */
   public static final int ST_RESET = 16;
   /**
    * Tàn sát's picks (PickCore, FEATURES.md 4.4): own and free drops within this box, its pick list, a jump to one under
    * TDLT (E9 exception (a) until B3).
    */
   static final PickCore.Spec PICK = new PickCore.Spec("farm", 120, false, true, true);
   /**
    * Mobs and drops this close to a map exit are left alone: the stock walk to them can step into the waypoint, and
    * the game then changes map on its own (Char.isInWaypoint; seen on Vũ trụ 15: home → Làng Mori → Đồi nấm tím).
    */
   private static final int WAYPOINT_MARGIN_PX = 60;
   /** A climb over a wall not finished in this long is dropped (a ceiling over us); the stock walk then goes on. */
   private static final long CLIMB_MS = 3000L;
   /** Walls higher than this many tiles are not climbed (UNREACHABLE_CLICKS then leaves the mob). */
   private static final int CLIMB_MAX_TILES = 12;
   /** The first leg goes at least this far up: a point within 16 px is only snapped to by Char, no jump. */
   private static final int CLIMB_RISE_PX = 24;
   /** A wall higher up than the first one found (the second leg hit it): climb again from there, this many times. */
   private static final int CLIMB_TRIES = 4;
   private static final int UNREACHABLE_CLICKS = 4;
   private static final long UNREACHABLE_MS = 30000L;
   private static final int NO_DAMAGE_FIRES = 8;
   /** A directly cast skill whose cast did not go through in this long is left alone for CAST_BLOCK_MS. */
   private static final long CAST_CHECK_MS = 1500L;
   private static final long CAST_BLOCK_MS = 60000L;
   /**
    * A cast counts as landed when the server's exp for it (PLAYER_UP_EXP, which the client adds to cPower/cTiemNang
    * at once) arrives within this long; a hit that reaches the server after the mob died gives none (seen on Đảo Balê:
    * minutes of "hits" without power gain).
    */
   private static final long LAND_MS = 800L;
   /** Time from deciding on a mob to our hit reaching the server (cast, round trip) until both are measured. */
   private static final long LAND_LEAD_MS = 600L;
   /** Under TDLT, teleport to a mob's spawn point this long before its predicted respawn. */
   private static final long PREPOS_LEAD_MS = 700L;
   private static boolean enabled;
   private static boolean attackSuper;
   /** Move on when this zone has run out of mobs for us (ZoneHop). */
   private static boolean hopZone;
   /** Full-HP bounds of the mobs to attack, 0 = none (farmhpmin, farmhpmax). */
   private static long hpMin;
   private static long hpMax;
   /** Mob template ids to attack; empty = every mob (farmmobs). */
   private static int[] mobFilter = new int[0];
   /** Map and zone the mob tracks belong to; a teleport was made in them (the server knows where we stand). */
   private static int trackedMap = -1;
   private static int trackedZone = -1;
   private static boolean teleInZone;
   private static boolean decideNow;
   /** The skill last cast directly (freeze, buffs, charges), when, and skill template id -> blocked until (ms). */
   private static Skill pendingCast;
   private static long pendingCastAt;
   private static final Hashtable castBlockedUntil = new Hashtable();
   /** Skill template ids to farm with, in priority order, by planet (Char.cgender: Trái Đất, Namek, Xayda); empty = by damage. */

   private static final Hashtable tracks = new Hashtable();
   /** Variant st: the stuck walk without TDLT. */
   private static final Stuck stuck = new Stuck();
   /**
    * Variant st: a fire of ours at the target this recently (or within its cooldown + 1 s) means it is in reach: in
    * run N1 the stock fire's casts at one mob came 0.7 s apart (median), 1.6 s at p90.
    */
   static final long ENGAGED_MS = 3000L;
   /** The spawn (Track.aliveAt) the stuck walk was counted for. */
   private static long stuckAlive = -1L;
   /** E9 back-off of the jumps (combat audit bug 1). */
   private static final PullBack pull = new PullBack();
   private static long lastDecide;
   private static long enabledAt;
   static long lastTeleport;
   /** Without TDLT: the point above a wall the stock walk stopped at (climbWall), and until when it is followed. */
   private static MovePoint climb;
   /** The second leg of a climb: across, over the wall's top. */
   private static MovePoint climbNext;
   /** Climbs started towards climbMob: a wall that stops CLIMB_TRIES of them is left to the stock walk (and skip). */
   private static int climbMob = -1;
   private static int climbs;
   private static long climbUntil;
   private static int targetId = -1;
   private static long targetHpSeen = -1L;
   private static final long[] dmgSamples = new long[8];
   private static int dmgCount;
   private static final long[] respawnSamples = new long[16];
   private static int respawnCount;
   private static int kills;
   /** HP our own hits took off mobs, summed. */
   private static long dmgTotal;
   /** Exp-confirmed casts, casts without exp, exp without a recent cast, distinct mob spawns with a landed hit. */
   private static int landed;
   private static int wasted;
   private static int wastedLow;
   private static int wastedContested;
   private static int expOrphan;
   private static int tags;
   /** Deaths right after one of our exp-confirmed hits (likely our last hit), and Viên Capsule kì bí drops of ours. */
   private static int lastHits;
   private static int capDrops;
   /**
    * CombatCore.syncs() when the farm started: farm.cdsync is the server cooldown corrections (UPDATE_COOLDOWN) applied
    * since, counted where they are applied (the official server sends them periodically: no sign of a refusal).
    */
   private static int cdSyncBase;
   /** Server pull-backs (RESET_POINT, statusMe ST_RESET) while the farm was on. */
   private static int resets;
   /** CombatCore's own exp count and send count last booked, when the last own exp came, our attacks since. */
   private static int ownSeen;
   private static int sendsSeen;
   private static long ownExpSeenAt;
   private static int firesSinceOwn;
   /** As CombatTrace: no own exp this long over this many attacks and the character is taken to be capped. */
   private static final long CAPPED_MS = 60000L;
   private static final int CAPPED_STREAK = 10;
   private static boolean skillsTraced;
   private static int lastFireSkill = -1;
   private static long lastExpSeen = -1L;
   /** The cast waiting for its exp: when, on which mob, whether it was low (< 30 % HP) or contested then. */
   private static long expFireAt = -1L;
   private static int expFireTarget = -1;
   private static boolean expFireLow;
   private static boolean expFireContested;
   /**
    * Latency of our hits, medians of the last samples: cast → attack packet (the cast animation's frames,
    * Char.setAttack), attack packet → exp (server round trip), mob respawn → our first cast on it (reaction).
    */
   private static final long[] castSamples = new long[16];
   private static int castCount;
   private static final long[] rttSamples = new long[16];
   private static int rttCount;
   private static final long[] reactSamples = new long[16];
   private static int reactCount;
   private static boolean sentSeen;
   private static long sentAt = -1L;
   /** Diagnostics: focus re-arms and our own casts (myskill.lastTimeUseThisSkill changes). */
   private static int clicks;
   private static int fires;
   private static long lastFireSeen;
   private static int lastFireTarget = -1;
   private static long lastFireAt;
   private static int drops;
   private static final Hashtable seenDrops = new Hashtable();
   /** PICK.gone() when the farm started: farm.picks counts from there. */
   private static int picksBase;
   private static String state = "";
   private static String tracedState = "";
   /** Where the farm's time goes since it started (farm.t.*), and when the last BUDGET trace line was printed. */
   private static final TimeBudget budget = new TimeBudget();
   private static long budgetMarkAt;
   private static String budgetVariant = "";
   private static final long BUDGET_MARK_MS = 30000L;
   /**
    * Research trace (-Dnro.farmtrace=true): one stdout line per own cast, attack packet, exp, HP change, death and
    * respawn, to tell from a log whether the server pays exp per hit or per kill.
    */
   private static final boolean TRACE = "true".equals(System.getProperty("nro.farmtrace"));

   /** Per-mob memory: death time, last HP, when someone else last damaged it. */
   private static final class Track {
      boolean alive;
      long diedAt = -1L;
      long lastHp = -1L;
      long otherHitAt = -1L;
      /** The other players' HP drops on this spawn, decayed (FarmPlanner.decay), and when the sum was last updated. */
      double otherAcc;
      long otherAt;
      /** We damaged it since it last spawned. */
      boolean hitByUs;
      /** An exp-confirmed hit of ours landed on this spawn, and when the last one did. */
      boolean tagged;
      long landedAt = -1L;
      /** When this spawn came alive, and whether we cast at it since. */
      long aliveAt = -1L;
      /** When the mob was first seen in this zone (alive or not). */
      long seenAt = -1L;
      boolean castAt;
      /** Re-arms of the stock auto-fire on it without a cast in between, and how long it is skipped after too many. */
      int clicksNoFire;
      /** Own casts on it since its HP last dropped, and its HP at the first of them. */
      int firesNoDamage;
      long hpAtFirstFire;
      long blockedUntil = -1L;
   }

   private FarmEngine() {
   }

   private static void setEnabled(boolean on) {
      if (on && !enabled) {
         enabledAt = Clock.now();
         budget.reset(enabledAt);
         budgetMarkAt = enabledAt;
         kills = 0;
         dmgTotal = 0L;
         landed = 0;
         wasted = 0;
         wastedLow = 0;
         wastedContested = 0;
         expOrphan = 0;
         tags = 0;
         lastHits = 0;
         castCount = 0;
         rttCount = 0;
         reactCount = 0;
         capDrops = 0;
         cdSyncBase = CombatCore.syncs();
         resets = 0;
         lastExpSeen = -1L;
         expFireAt = -1L;
         ownSeen = CombatCore.ownExps();
         sendsSeen = CombatCore.sends();
         ownExpSeenAt = enabledAt;
         firesSinceOwn = 0;
         ZoneHop.reset();
         drops = 0;
         seenDrops.clear();
         picksBase = PICK.gone();
         tracks.clear();
         pull.clear();
         dmgCount = 0;
         respawnCount = 0;
         targetId = -1;
      }

      if (!on && enabled) {
         GameScr.gI().auto = 0;
         PickCore.stop(PICK);
         state = "";
         long now = Clock.now();
         budget.step(now, TimeBudget.STALL);
         CombatTrace.mark("BUDGET", now, "farm," + budget.line());
      }

      enabled = on;
   }

   /** Status for the manager: "farm.*" snapshot keys. */
   /** The zone ceilings the manager saved for this account (farm.zonemem), after a login (FEATURES.md P2.8). */
   public static void zoneMemory(String text) {
      ZoneHop.restore(text, Clock.now());
   }

   public static void report(Hashtable h) {
      if (!enabled) {
         return;
      }

      long hours = Math.max(1L, Clock.now() - enabledAt);
      h.put("farm.state", state);
      h.put("farm.kills", String.valueOf(kills));
      h.put("farm.picks", String.valueOf(PICK.gone() - picksBase));
      h.put("farm.drops", String.valueOf(drops));
      h.put("farm.fires", String.valueOf(fires));
      h.put("farm.clicks", String.valueOf(clicks));
      h.put("farm.kph", String.valueOf(kills * 3600000L / hours));
      h.put("farm.respawnMs", String.valueOf(median(respawnSamples, respawnCount)));
      h.put("farm.hopWait", String.valueOf(ZoneHop.waitNow())); // Tự đổi khu's wait without an own hit now
      h.put("farm.dmg", String.valueOf(median(dmgSamples, dmgCount)));
      h.put("farm.mobs", mobCounts);
      h.put("farm.dmgTotal", String.valueOf(dmgTotal));
      h.put("farm.landed", String.valueOf(landed));
      h.put("farm.wasted", String.valueOf(wasted));
      h.put("farm.wastedLow", String.valueOf(wastedLow));
      h.put("farm.wastedContested", String.valueOf(wastedContested));
      h.put("farm.expOrphan", String.valueOf(expOrphan));
      h.put("farm.tags", String.valueOf(tags));
      h.put("farm.lastHits", String.valueOf(lastHits));
      h.put("farm.castMs", String.valueOf(median(castSamples, castCount)));
      h.put("farm.rttMs", String.valueOf(median(rttSamples, rttCount)));
      h.put("farm.reactMs", String.valueOf(median(reactSamples, reactCount)));
      h.put("farm.capDrops", String.valueOf(capDrops));
      h.put("farm.cdsync", String.valueOf(CombatCore.syncs() - cdSyncBase));
      h.put("farm.resets", String.valueOf(resets));
      h.put("farm.idle", String.valueOf(ZoneHop.idlePercent(Clock.now())));
      h.put("farm.hops", String.valueOf(ZoneHop.hops()));
      h.put("farm.hop", ZoneHop.last());
      h.put("farm.zonemem", ZoneHop.memoryText(Clock.now())); // kept by the manager across logins (P2.8)
      budget.report(h, "farm");
   }

   /**
    * Game thread (EventBus RESET_POINT): the server put us back where it last accepted us. The jumps back off
    * (PullBack); a target whose jump it refused PullBack.GIVE_UP times is left: a mob for SKIP_MS, a drop for this
    * map.
    */
   public static void onReset() {
      if (!enabled) {
         return;
      }

      resets++;
      long now = Clock.now();
      int gone = pull.reset(now);
      if (TRACE) trace(now, "RESET " + resets + " target=" + gone);
      if (gone >= 0) {
         block(gone, now + SKIP_MS);
      } else if (gone != PullBack.NONE) {
         PickCore.skip(-gone - ITEM_KEY);
      }
   }

   /** Leaves a mob alone until then (unreachable, immune, refused jumps); our target is dropped. */
   private static void block(int mobId, long until) {
      Track t = (Track)tracks.get(new Integer(mobId));
      if (t != null) {
         t.blockedUntil = until;
      }

      if (mobId == targetId) {
         targetId = -1;
      }
   }

   /** The planet's skills for the manager's skill picker: "gender|id=name;id=name"; "" before the class is known. */
   public static String skillset() {
      Char me = Char.myCharz();
      if (me == null || me.nClass == null || me.nClass.skillTemplates == null) {
         return "";
      }

      StringBuffer b = new StringBuffer().append(me.cgender).append('|');
      for (int i = 0; i < me.nClass.skillTemplates.length; i++) {
         SkillTemplate t = me.nClass.skillTemplates[i];
         if (t != null && t.name != null) {
            b.append(i > 0 ? ";" : "").append(t.id).append('=').append(t.name.replace(';', ',').replace('|', '/'));
         }
      }

      return b.toString();
   }

   public static void tick() {
      if (!enabled) {
         return;
      }

      long now = Clock.now();
      if (Body.attackOwnerAbove(Body.FARM)) { // the event hunter owns the attack while it is on
         stepBudget(now, TimeBudget.PREEMPTED);
         return;
      }

      MapChange.guard(now, "farm"); // a map or zone change (farmhop, a respawn trip) hung 20 s with no map loading
      decide();
      stepBudget(now, bucket(now));
      if (TRACE && !state.equals(tracedState)) {
         tracedState = state;
         trace(Clock.now(), "STATE " + state);
      }

      if (TRACE) traceHurt(now);
   }

   private static boolean hurtWired;
   private static long tracedMyHp = -1L;

   /**
    * Trace only: who hits us (a mob's NPC_ATTACK_ME, a player's PLAYER_ATTACK_PLAYER on us, with our HP when the game
    * thread takes the event) and every change of our HP, so a run tells what killed the character (run R1: 5 deaths,
    * the attacker not in the log).
    */
   private static void traceHurt(long now) {
      if (!hurtWired) {
         hurtWired = true;
         nro.hook.core.EventBus.listen(nro.net.Cmd.NPC_ATTACK_ME, new nro.hook.core.EventBus.Listener() {
            public void on(nro.hook.core.EventBus.Event e) {
               Mob m = (Mob)e.obj;
               trace(Clock.now(), "HURT mob=" + (m != null ? m.mobId + " tpl=" + m.templateId : "?") + " hp="
                  + Char.myCharz().cHP + "/" + Char.myCharz().cHPFull);
            }
         });
         nro.hook.core.EventBus.listen(nro.net.Cmd.PLAYER_ATTACK_PLAYER, new nro.hook.core.EventBus.Listener() {
            public void on(nro.hook.core.EventBus.Event e) {
               trace(Clock.now(), "HURT char=" + e.a + " hp=" + Char.myCharz().cHP + "/" + Char.myCharz().cHPFull);
            }
         });
      }

      long hp = Char.myCharz().cHP;
      if (hp != tracedMyHp) {
         trace(now, "MEHP " + tracedMyHp + "->" + hp + "/" + Char.myCharz().cHPFull);
         tracedMyHp = hp;
      }
   }

   private static void stepBudget(long now, int bucket) {
      budget.step(now, bucket);
      // also when the A/B variant changed: ctrace.py books each interval to the variant at its start
      if (CombatTrace.on() && (now - budgetMarkAt >= BUDGET_MARK_MS || !CombatCore.variant().equals(budgetVariant))) {
         budgetMarkAt = now;
         budgetVariant = CombatCore.variant();
         CombatTrace.mark("BUDGET", now, "farm," + budget.line());
      }
   }

   /**
    * This frame's TimeBudget bucket: from the state of the last decision, an attack state from the live reach and gate
    * (the state is decided every DECIDE_MS only): in reach with the gate open ATTACK_READY, closed COOLDOWN_WAIT, out
    * of reach TRAVEL (the teleport gap, the stock walk).
    */
   private static int bucket(long now) {
      int b = TimeBudget.of(state);
      if (b != TimeBudget.ATTACK_READY && b != TimeBudget.COOLDOWN_WAIT) {
         return b;
      }

      Char me = Char.myCharz();
      Mob mob = targetId >= 0 ? findMob(targetId) : null;
      if (mob == null || me.myskill == null || !alive(mob)) {
         return TimeBudget.STALL;
      }

      if (quick() ? !inReach(me, mob) : !stockReach(me, mob)) {
         return TimeBudget.TRAVEL; // without TDLT the stock fire's own reach (N1: it fires at 26-48 px, inReach is 24)
      }

      return CombatCore.ready(me.myskill, now) ? TimeBudget.ATTACK_READY : TimeBudget.COOLDOWN_WAIT;
   }

   private static void decide() {
      // the stock TDLT loop stays out of the way while we have the body (CombatCore.tick); auto pick stands back on its own
      long now = Clock.now();
      observe(now);
      traceSkillsOnce(now);
      if (now - lastDecide < DECIDE_MS && !decideNow) {
         return;
      }

      lastDecide = now;
      decideNow = false;
      Char me = Char.myCharz();
      if (waiting(me, now)) {
         return;
      }

      // kill through (rule 7): a live target is attacked until it dies, is gone, or is left as unreachable; nothing
      // below (a zone hop judged on its bucket, a drop, the stock focus) takes us off it
      boolean held = holding();
      String boss = bossInZone(); // left at once even with "Tự đổi khu" off: a boss kills a farming character
      if (ZoneHop.tick(now, hopZone || boss != null, boss, held)) {
         state = "zone:" + ZoneCore.state();
         return;
      }

      FarmPlanner.Params p = params(me);
      Vector views = views(now);
      // a drop waits while we hold a live target, or while a mob that came back after the pick started is there to hit:
      // its first hits are the race (bug 7 of the combat audit: a pick held the body for up to 5 s)
      if (pick(PICK, me, now, held || spawnedSince(views, PickCore.startedAt(PICK), p))) {
         ZoneHop.sample(now, false);
         return;
      }

      // The stock client re-focuses the nearest mob in its search box (Char.searchFocus) while auto-fire runs.
      // Fighting it means re-clicking, which cancels the walk; when its pick is a mob we would attack anyway, adopt it,
      // but only while we hold no live target (kill through).
      if (!held && me.mobFocus != null && me.mobFocus.mobId != targetId && acceptable(views, me.mobFocus.mobId, p)) {
         targetId = me.mobFocus.mobId;
      }

      int id = FarmPlanner.chooseTarget(views, me.cx, me.cy, targetId, p);
      ZoneHop.sample(now, id < 0);
      if (id < 0) {
         if (TRACE) traceNoPick(views, now);
         targetId = -1;
         waitForRespawn(me, views, p, now);
         return;
      }

      Mob mob = findMob(id);
      if (mob == null) {
         return;
      }

      if (id != targetId) {
         targetId = id;
         targetHpSeen = mob.hp;
      }

      if (teleporting() && !inReach(me, mob)) {
         // under TDLT never walk (the stock fire walks to dx - 20 of the mob): stand still until the next teleport
         me.currentMovePoint = null;
         if (now - lastTeleport < TELE_GAP_MS) {
            state = "tele-wait:" + id;
            decideNow = quick(); // farmquick: teleport on the frame the gap ends, not at the next decision step
            return;
         }

         // what the stock auto-play does under TDLT (GameScr.update): one move packet onto the mob. Also for mobs
         // close by and mobs that walked off: walking there loses the first hits in a crowded zone. Onto its spawn
         // point (where the server has it: mobs only wander on the client), on the ground under it (E9).
         int j = jump(me, mob.xFirst, mob.yFirst, reachDy(me), flying(mob), mob.mobId, now);
         if (j == JUMP_HELD) {
            state = "tele:server kéo về";
            return;
         }

         if (j == JUMP_NONE) {
            // nowhere to stand within its reach (over the sea, high up), or we stand on that spot already and it is
            // still out of reach: left for a while, as an unreachable mob (kill through allows it)
            block(mob.mobId, now + UNREACHABLE_MS);
            if (TRACE) trace(now, "NOGROUND mob=" + mob.mobId + " at=" + mob.xFirst + "," + mob.yFirst);
            state = "skip:" + mob.mobId;
            return;
         }
      }

      attack(me, mob, id, now);
   }

   /** Tàn sát's trace: the shortcut bar's skills, once. */
   private static void traceSkillsOnce(long now) {
      if (TRACE && !skillsTraced) {
         skillsTraced = true;
         StringBuffer b = new StringBuffer("SKILLS");
         for (int i = 0; i < GameScr.keySkill.length; i++) {
            Skill k = GameScr.keySkill[i];
            if (k != null) {
               b.append(' ').append(k.template.id).append(":t").append(k.template.type).append(":cd").append(k.coolDown)
                  .append(":dx").append(k.dx).append(":dmg").append(k.damage);
            }
         }

         trace(now, b.toString());
      }
   }

   /**
    * The frames Tàn sát does not play: paused (dead, loading, captcha, stamina, attacked, eating), a trip or the low-HP
    * guard holds the body, a zone or map change, Biến hình charging. Also drops a stock focus on a player or on an item
    * the lists exclude. Sets the state; true when this frame is skipped.
    */
   private static boolean waiting(Char me, long now) {
      String pause = pauseReason(me);
      if (pause.length() > 0) {
         state = "paused:" + pause;
         return true;
      }

      // never let the stock focus land on a player: the stock auto-fire would then send player attacks (-60)
      me.charFocus = null;
      // nor on an item the Auto nhặt lists exclude: the stock auto-fire picks a focused item up instead of attacking
      // (s117: gold picked with gold on the "không nhặt" list)
      if (me.itemFocus != null && !PickCore.wanted(me.itemFocus, true)) {
         me.itemFocus = null;
      }

      if (Body.busyAt(Body.TRIP)) {
         String trip = Body.ownerAt(Body.TRIP); // a drop/stash trip owns the character, or the low-HP guard (RECOVER)
         state = trip.equals(nro.hook.supply.Recover.WHO) ? nro.hook.supply.Recover.state() : "trip:" + trip;
         return true;
      }

      if (ZoneCore.moving() || Char.ischangingMap || Char.isLoadingMap) {
         state = "zone:" + ZoneCore.state();
         return true;
      }

      if (me.isWaitMonkey) {
         // Biến hình charges (-45 status 6, the stock client locks the character) until the server sends the new body:
         // a skill select, an attack or a move before that made the server refuse it (run T10, user report)
         if (monkeyAt == 0L) monkeyAt = now;
         if (!monkeyRefused(now - monkeyAt)) {
            state = "cast-wait:Biến hình";
            return true;
         }

         // no new body: the server refused it (run T10: once 23 s locked after a relogin, its cooldown on the server
         // still running while the client's had started over); free the character as the stock time-out does, later
         me.isWaitMonkey = false;
         me.isLockMove = false;
         Skill m = findSkill(me, MONKEY);
         castBlockedUntil.put(new Integer(MONKEY), new Long(now + Math.max(CAST_BLOCK_MS, m != null ? m.coolDown : 0L)));
         if (TRACE) trace(now, "MONKEY refused after " + (now - monkeyAt) + " ms");
      }

      monkeyAt = 0L;
      return false;
   }

   /**
    * The attack on the chosen mob: wait out a direct cast, choose the skill (a buff is cast, an attack selected first),
    * then the quick hit when in reach, else climb or unstick, else the stock auto-fire on it (skipped after too many
    * clicks without a fire).
    */
   private static void attack(Char me, Mob mob, int id, long now) {
      checkPendingCast(now);
      if (pendingCast != null && me.skillPaint != null && now - pendingCastAt < CAST_CHECK_MS) {
         // a direct cast (freeze...) sends its attack at the end of its animation, as the skill selected on the server
         // then: selecting the farm skill before that made the server hit with it instead, so the freeze never landed
         state = "cast-wait:" + pendingCast.template.name;
         decideNow = quick();
         return;
      }

      Skill skill = chooseSkill(me, mob, now);
      if (skill == null) {
         state = "paused:hết KI";
         return;
      }

      if (skill.template.type != 1) {
         // not a plain attack (Huýt sáo, Khiên, Biến khỉ, Quả cầu kênh khí...): the stock auto-fire never uses it
         if (pendingCast == null) {
            cast(me, mob, skill, now);
         }

         state = "cast:" + skill.template.name;
         return;
      }

      if (me.myskill != skill) {
         CombatCore.select(Body.FARM, skill, now); // sends the skill select once; fire comes on a later tick (E5)
         state = "skill:" + skill.template.name;
         decideNow = quick(); // farmquick: the attack on the next frame, with the other skill's own cooldown
         return;
      }

      if (quick() && inReach(me, mob)) {
         if (me.mobFocus != mob && CombatCore.castPending()) {
            state = "cast-wait:" + id; // a stock cast's packet still to go would hit the new focus
            return;
         }

         GameScr.gI().auto = 0; // the stock auto-fire would cast at it too
         me.mobFocus = mob;
         // the stock packet with this one mob as soon as CombatCore's gate opens (E1-E5); it stamps the skill as the
         // stock cast does, and observe() books that as a fire
         int r = CombatCore.hitMob(Body.FARM, mob, skill, now);
         if (r == CombatCore.WAIT) {
            state = "cd:" + id;
            decideNow = true; // fire on the frame the cooldown ends
            return;
         }

         if (r == CombatCore.SENT) {
            state = "attack:" + id;
         } else {
            state = (r == CombatCore.DEAD ? "dead:" : r == CombatCore.FAR ? "far:" : "hold:") + id;
         }

         return;
      }

      if (!teleporting() && !inReach(me, mob) && climbWall(me, mob.getX(), mob.mobId, now)) {
         state = "climb:" + id;
         return;
      }

      if (!teleporting() && !stockReach(me, mob) && CombatCore.has("st")) {
         if (unstick(me, mob, now)) {
            return;
         }
      } else {
         stuck.clear();
      }

      if (me.mobFocus != mob || GameScr.gI().auto <= 0) {
         Track t = (Track)tracks.get(new Integer(mob.mobId));
         if (t != null && ++t.clicksNoFire > UNREACHABLE_CLICKS) {
            // the stock auto keeps dropping it (a ceiling between us, out of reach): leave it for a while
            t.blockedUntil = now + UNREACHABLE_MS;
            t.clicksNoFire = 0;
            if (TRACE) trace(now, "BLOCK mob=" + mob.mobId + " at=" + mob.getX() + "," + mob.getY() + " me=" + me.cx + "," + me.cy
               + " st=" + me.statusMe + " v=" + me.cvx + "," + me.cvy + " mp=" + (me.currentMovePoint != null) + " climbs=" + climbs);
            targetId = -1;
            state = "skip:" + mob.mobId;
            return;
         }

         if (me.mobFocus != mob && CombatCore.castPending()) {
            // the cast on screen sends its packet at its last frame to whatever is focused then: a new focus now
            // made it hit a mob out of reach (run T10d: Galick at 150-340 px, no exp)
            state = "cast-wait:" + id;
            return;
         }

         me.mobFocus = mob;
         CombatCore.arm(Body.FARM, mob, false, now);
         clicks++;
      }

      state = "attack:" + id;
   }

   /**
    * Without TDLT the stock walk to a mob behind a wall jumps once, hits it, and Char drops the move point (cx clamped,
    * cvy 0); the auto-fire then walks into it again until the mob is skipped. A player flies over it: tap a point above
    * the wall. This sets that point (stock flight and charMove, no teleport) when we stand against a wall towards the
    * mob, and holds the stock auto-fire until it is reached. True while climbing. Also the event hunter's walk to a
    * boss without TDLT (key: the boss's charID, negative, so never a mob id).
    * @param tx  the x of the mob or boss walked to
    * @param key the mob id or boss charID
    */
   static boolean climbWall(Char me, int tx, int key, long now) {
      if (climb != null) {
         if (me.currentMovePoint == climb && now < climbUntil) {
            GameScr.gI().auto = 0; // its walk to the mob would replace the point within 5 frames
            return true;
         }

         boolean reached = me.currentMovePoint == null && now < climbUntil;
         climb = null;
         if (reached && climbNext != null) {
            // not below where we hover: Char flies across only to a point above its feet + 10 (lower, it just falls)
            MovePoint next = new MovePoint(climbNext.xEnd, Math.min(climbNext.yEnd, me.cy));
            climbNext = null;
            moveTo(me, next, next.xEnd > me.cx ? 1 : -1, now);
            return true;
         }

         climbNext = null; // done, replaced or timed out: the stock walk goes on, unless a wall still stops us
      }

      if (key != climbMob) {
         climbMob = key;
         climbs = 0;
      }

      int d = tx > me.cx ? 1 : -1;
      int bit = d == 1 ? 4 : 8;
      int px = d == 1 ? me.cx + me.chw + 1 : me.cx - me.chw - 2;
      if (me.cvx != 0 || !TileMap.tileTypeAt(px, me.cy - 1, bit) && !TileMap.tileTypeAt(px, me.cy - me.chh, bit)
         || climbs >= CLIMB_TRIES) {
         return false;
      }

      // the wall's top: the first tile up its column without the wall side (the body, chh, fits in one tile)
      int size = TileMap.size;
      int y = TileMap.tileYofPixel(me.cy - 1);
      for (int n = 0; TileMap.tileTypeAt(px, y, bit); n++) {
         y -= size;
         if (n >= CLIMB_MAX_TILES || y < 0) {
            return false;
         }
      }

      int x = TileMap.tileXofPixel(px) + size / 2;
      if (nearWaypoint(x, y)) {
         return false;
      }

      // up first (the stock jump: a point straight above), then across at that height: flying at the wall's side
      // makes Char drop the point again. At least CLIMB_RISE_PX up, so it is a real jump, not the stock snap.
      int top = Math.min(y + size - 2, me.cy - CLIMB_RISE_PX);
      climbNext = new MovePoint(x + d * size / 2 + d * me.chw, top);
      climbs++;
      moveTo(me, new MovePoint(me.cx, top), d, now);
      return true;
   }

   /**
    * Variant st: the stock walk to mob gets no closer (Stuck): the stock jump or climb, then the approach from its other
    * side, then it is left as unreachable. Stock input only (a tap on a point, moveTo); true when this step acted.
    * TODO(MoveCore): MoveCore (hook/core) has the same recovery for trip legs; share it once it takes attack targets.
    */
   private static boolean unstick(Char me, Mob mob, long now) {
      // to where the stock walk heads (the mob, not its spawn point); our fire at it lately: in reach, not stuck
      int dist = Math.abs(me.cx - mob.getX()) + Math.abs(me.cy - mob.getY());
      long window = Math.max(ENGAGED_MS, (me.myskill != null ? me.myskill.coolDown : 0L) + 1000L);
      Track t = (Track)tracks.get(new Integer(mob.mobId));
      if (t != null && t.aliveAt != stuckAlive) {
         stuck.clear(); // it died and came back: the walk to it starts over (N1: the old clock fired at once)
         stuckAlive = t.aliveAt;
      }

      boolean engaged = lastFireTarget == mob.mobId && now - lastFireAt <= window
         || t != null && t.landedAt > 0L && now - t.landedAt <= window; // a landed hit whose cast went unseen
      int a = stuck.step(mob.mobId, dist, engaged, now);
      if (a == Stuck.NONE) {
         return false;
      }

      int d = mob.xFirst > me.cx ? 1 : -1;
      if (TRACE) trace(now, "STUCK " + a + " mob=" + mob.mobId + " me=" + me.cx + "," + me.cy + " dist=" + dist);
      if (a == Stuck.JUMP) {
         if (!climbWall(me, mob.xFirst, mob.mobId, now)) {
            moveTo(me, new MovePoint(me.cx, Math.max(0, me.cy - 3 * TileMap.size)), d, now); // the stock jump: a tap above
         }

         state = "stuck-jump:" + mob.mobId;
         return true;
      }

      if (a == Stuck.OTHER_SIDE) {
         int off = Math.max(24, (me.myskill != null ? me.myskill.dx : 40) - 20);
         int x = mob.xFirst + (me.cx < mob.xFirst ? off : -off); // the far side of the mob
         int g = ground(x, mob.yFirst, TileMap.size * 2);
         moveTo(me, new MovePoint(x, g >= 0 ? g : mob.yFirst), x > me.cx ? 1 : -1, now);
         state = "stuck-around:" + mob.mobId;
         return true;
      }

      stuck.clear();
      block(mob.mobId, now + UNREACHABLE_MS); // unreachable: kill through lets it go
      state = "skip:" + mob.mobId;
      return true;
   }

   /** A tap on a point (GameScr's tap to move): the stock walk and flight take the character there. */
   private static void moveTo(Char me, MovePoint p, int d, long now) {
      climb = p;
      climbUntil = now + CLIMB_MS;
      GameScr.gI().auto = 0;
      me.delayFall = 20; // as a tap in the air: hover there instead of falling back
      me.endMovePointCommand = null;
      me.cdir = d;
      me.currentMovePoint = p;
      if (TRACE) trace(now, "CLIMB " + me.cx + "," + me.cy + " -> " + p.xEnd + "," + p.yEnd);
   }

   /**
    * Where the stock auto-fire casts without walking (GameScr: |dx| <= skill dx and |dy| <= skill dy, at the mob's
    * place now): its walk stops here, so a stand here is never a stuck walk.
    */
   static boolean stockReach(Char me, Mob mob) {
      Skill s = me.myskill;
      return s != null && Math.abs(me.cx - mob.getX()) <= s.dx && Math.abs(me.cy - mob.getY()) <= s.dy;
   }

   /** Close enough to fire without the stock walk: within the skill's reach, as doFire measures it (dx - 20). */
   private static boolean inReach(Char me, Mob mob) {
      Skill s = me.myskill;
      int dx = s != null ? Math.max(24, s.dx - 20) : 24;
      int dy = s != null ? Math.max(24, s.dy) : 24;
      if (quick() && teleporting() && !teleInZone) {
         return false; // first teleport in this zone before a packet attack: the server must know where we stand
      }

      return Math.abs(me.cx - mob.x) <= dx && Math.abs(me.cy - mob.y) <= dy
         // farmquick: mobs only wander on the client (no mob move message; a miss snaps them back to xFirst), so
         // standing at the spawn point is in reach too, instead of a new teleport every time the mob steps away
         || quick() && teleInZone && Math.abs(me.cx - mob.xFirst) <= dx && Math.abs(me.cy - mob.yFirst) <= dy;
   }

   private static boolean acceptable(Vector views, int mobId, FarmPlanner.Params p) {
      for (int i = 0; i < views.size(); i++) {
         FarmPlanner.MobView m = (FarmPlanner.MobView)views.elementAt(i);
         if (m.id == mobId) {
            return m.alive && FarmPlanner.eligible(m, p);
         }
      }

      return false;
   }

   private static String pauseReason(Char me) {
      return pauseReason(TaiptMod.isMeDead(), Char.isLoadingMap, GameScr.gI().mobCapcha != null, me.cStamina,
         GameScr.isAutoPlaySuspended, Body.busyAt(Body.HOME));
   }

   /** Why Tàn sát waits this frame, in this order; "" when it plays. Pure. */
   static String pauseReason(boolean dead, boolean loadingMap, boolean captcha, int stamina, boolean suspended,
      boolean eating) {
      if (dead) return "chết";
      if (loadingMap) return "đang tải map";
      if (captcha) return "captcha";
      if (stamina <= 0) return "hết thể lực";
      if (suspended) return "bị tấn công";
      if (eating) return "ăn đùi gà";
      return "";
   }

   private static FarmPlanner.Params params(Char me) {
      FarmPlanner.Params p = new FarmPlanner.Params();
      Skill s = me.myskill;
      if (s != null) {
         p.dx = s.dx;
         p.dy = s.dy;
         p.cadenceMs = Math.max(200L, s.coolDown);
      }

      p.speed = Math.max(1, me.cspeed) / (double)Math.max(1L, TaiptMod.gameSpeedDelay);
      p.dmgPerHit = median(dmgSamples, dmgCount);
      p.skipSuper = !attackSuper;
      p.hpMin = hpMin;
      p.hpMax = hpMax;
      // kt: the real gate, the jump instead of the walk under TDLT, the wait for the gate and our half round trip
      p.kt = CombatCore.has("kt");
      long now = Clock.now();
      if (s != null) {
         p.gateCadenceMs = Math.max(s.coolDown + CombatCore.MARGIN_MS, CombatCore.MIN_GAP_MS);
         p.gateMs = Math.max(0L, s.coolDown + CombatCore.MARGIN_MS - (now - s.lastTimeUseThisSkill));
         if (CombatCore.lastSend() > 0L) {
            p.gateMs = Math.max(p.gateMs, CombatCore.MIN_GAP_MS - (now - CombatCore.lastSend()));
         }
      }

      p.teleport = teleporting();
      p.teleWaitMs = Math.max(0L, TELE_GAP_MS - (now - lastTeleport));
      long rtt = median(rttSamples, rttCount);
      p.oneWayMs = rtt > 0L ? rtt / 2L : 100L;
      return p;
   }

   /** From deciding on a mob to our hit reaching the server: cast and round trip, both measured. */
   private static long leadMs() {
      long cast = median(castSamples, castCount);
      long rtt = median(rttSamples, rttCount);
      return cast >= 0L && rtt > 0L ? cast + rtt : LAND_LEAD_MS;
   }

   /** Damage, deaths, respawns and other players' hits, from the HP values the server keeps sending. */
   private static void observe(long now) {
      if (TileMap.mapID != trackedMap || TileMap.zoneID != trackedZone) {
         // mob indexes mean other mobs in another zone: the old tracks made a live mob there look like a fresh respawn
         // and kept firing at it from where we stood in the old zone (lượt 74: 9 casts, no damage, then blocked)
         trackedMap = TileMap.mapID;
         trackedZone = TileMap.zoneID;
         tracks.clear();
         pull.clear();
         targetId = -1;
         teleInZone = false;
         skillsTraced = false;
      }

      Char mc = Char.myCharz();
      long exp = mc.cPower + mc.cTiemNang;
      if (lastExpSeen >= 0L && exp > lastExpSeen) {
         ZoneHop.gained(exp - lastExpSeen); // the zone's pay: every exp, the pet's and the clan's too
      }

      lastExpSeen = exp;
      // our hits: a PLAYER_UP_EXP with an HP drop of our target (CombatCore.onExp; its type is the stat, not who); the
      // pet's, the egg's, a clan share never are. The cPower + cTiemNang difference used before counted them all.
      int own = CombatCore.ownExps();
      if (own != ownSeen) {
         int n = own - ownSeen;
         ownSeen = own;
         ownExpSeenAt = now;
         firesSinceOwn = 0;
         if (TRACE) trace(now, "EXP +" + CombatCore.ownExpAmount() + " fireAgo=" + (expFireAt > 0L ? now - expFireAt : -1L)
            + " sentAgo=" + (sentAt > 0L ? now - sentAt : -1L) + " mob=" + expFireTarget);
         if (expFireAt > 0L && now - expFireAt <= LAND_MS) {
            landHit(now);
            n--;
         }

         expOrphan += n;
      }

      if (expFireAt > 0L && now - expFireAt > LAND_MS) {
         countWasted();
      }

      if (mc.hasSendAttack && !sentSeen && expFireAt > 0L) {
         sentAt = now; // the attack packet of the cast went out on this frame
         if (TRACE) trace(now, "SENT mob=" + expFireTarget);
         add(castSamples, castCount++, now - expFireAt);
      }

      sentSeen = mc.hasSendAttack;
      // a quick attack of ours: CombatCore says it sent one (combat audit bug 3: a stamp change after a correction of
      // another skill was taken for a correction, and the real attack lost its exp pace)
      boolean quickSent = CombatCore.sends() != sendsSeen && CombatCore.sendLevel() == Body.FARM;
      sendsSeen = CombatCore.sends();
      Skill sk = mc.myskill;
      if (sk != null && sk.template.id != lastFireSkill) {
         // another skill selected: its own older stamp is no cast (s94 counted every switch to skill 5 as one)
         lastFireSkill = sk.template.id;
         lastFireSeen = sk.lastTimeUseThisSkill;
      }

      boolean cast = false;
      if (sk != null && sk.lastTimeUseThisSkill != lastFireSeen) {
         lastFireSeen = sk.lastTimeUseThisSkill;
         if (!quickSent && sk.lastTimeUseThisSkill == CombatCore.syncStamp(sk)) {
            // not a cast: the server's periodic UPDATE_COOLDOWN moved this skill's stamp (CombatCore.onCooldown)
            if (TRACE) trace(now, "CDSYNC left=" + CombatCore.syncLeft() + " sinceSent="
               + (sentAt > 0L ? now - sentAt : -1L));
         } else {
            cast = true; // a quick attack, or the stock cast (its packet follows at the end of the animation)
         }
      }

      if (cast || quickSent) {
         fires++;
         firesSinceOwn++;
         if (expFireAt > 0L) {
            countWasted(); // the next cast came before any exp for the previous one
         }

         expFireAt = now;
         expFireTarget = mc.mobFocus != null ? mc.mobFocus.mobId : -1;
         if (TRACE) trace(now, "FIRE mob=" + expFireTarget + " skill=" + (sk != null ? sk.template.id : -1) + " hp="
            + (mc.mobFocus != null ? mc.mobFocus.hp + "/" + mc.mobFocus.maxHp : "-")
            + " dist=" + (mc.mobFocus != null ? Math.abs(mc.cx - mc.mobFocus.x) + "," + Math.abs(mc.cy - mc.mobFocus.y) : "-"));
         if (quickSent) {
            // farmquick: the packet left at CombatCore's send, with no cast animation before it
            expFireAt = CombatCore.lastSend();
            sentAt = expFireAt;
            if (TRACE) trace(now, "SENT mob=" + expFireTarget);
            add(castSamples, castCount++, 0L);
         }

         Track xt = (Track)tracks.get(new Integer(expFireTarget));
         if (xt != null && !xt.castAt) {
            xt.castAt = true;
            if (xt.aliveAt > 0L && now - xt.aliveAt < 5000L) {
               add(reactSamples, reactCount++, now - xt.aliveAt);
            }
         }

         expFireLow = mc.mobFocus != null && mc.mobFocus.maxHp > 0L && mc.mobFocus.hp * 100L < mc.mobFocus.maxHp * 30L;
         expFireContested = xt != null && xt.otherHitAt > 0L && now - xt.otherHitAt < CONTESTED_MS;
         lastFireAt = now;
         lastFireTarget = expFireTarget;
         Track ft = (Track)tracks.get(new Integer(lastFireTarget));
         if (ft != null) {
            ft.clicksNoFire = 0;
            Mob fm = findMob(lastFireTarget);
            if (fm != null && ++ft.firesNoDamage > NO_DAMAGE_FIRES && fm.hp >= ft.hpAtFirstFire) {
               // we keep hitting it and its HP never moves (out of the server's reach, immune): leave it
               ft.firesNoDamage = 0;
               block(lastFireTarget, now + UNREACHABLE_MS);
            } else if (fm != null && ft.firesNoDamage == 1) {
               ft.hpAtFirstFire = fm.hp;
            }
         }
      }

      FarmPlanner.Params fp = params(mc);
      for (int i = 0; i < GameScr.vMob.size(); i++) {
         Mob m = (Mob)GameScr.vMob.elementAt(i);
         Integer key = new Integer(m.mobId);
         Track t = (Track)tracks.get(key);
         if (t == null) {
            t = new Track();
            t.alive = alive(m);
            t.lastHp = m.hp;
            t.seenAt = now;
            tracks.put(key, t);
            continue;
         }

         boolean nowAlive = alive(m);
         // the zone's numbers (live mobs, deaths, spawns) count only the mobs Tàn sát would attack (combat audit bug 5:
         // a zone of mobs the filter leaves out never looked dead, and their deaths pulled its ceiling down)
         boolean ours = attackable(m, t, now, fp);
         if (nowAlive && ours) {
            ZoneHop.mobAlive(now);
         }

         if (TRACE && t.lastHp != m.hp) {
            trace(now, "HP mob=" + m.mobId + " " + t.lastHp + "->" + m.hp + "/" + m.maxHp);
         }

         if (t.alive && !nowAlive) {
            t.diedAt = now;
            if (TRACE) trace(now, "DIE mob=" + m.mobId);
            if (ours) {
               // a mob alive when we came into the zone counts from when we first saw it (combat audit bug 8: with no
               // spawn time, every such death was "not winnable" and the first bucket in a zone came out too low)
               ZoneHop.died(t.tagged || now - (t.aliveAt > 0L ? t.aliveAt : t.seenAt) > leadMs());
            }

            if (t.hitByUs) {
               kills++; // we took part; the last hit (and the drop) may still be someone else's: see "drops"
            }

            if (t.landedAt > 0L && now - t.landedAt <= 1000L) {
               lastHits++; // died within 1 s of a hit of ours that gave exp
            }

            if (m.mobId == targetId) {
               targetId = -1;
            }
         } else if (!t.alive && nowAlive) {
            if (TRACE) trace(now, "LIVE mob=" + m.mobId + " hp=" + m.hp + " at=" + m.xFirst + "," + m.yFirst);
            if (ours) {
               ZoneHop.spawned();
            }

            t.hitByUs = false;
            t.otherAcc = 0.0;
            t.otherAt = 0L;
            t.tagged = false;
            t.aliveAt = now;
            t.castAt = false;
            t.firesNoDamage = 0; // casts at the last spawn that others killed first are no sign of an immune mob
            decideNow = true; // the first hit on a fresh mob is a race: decide on this frame

            if (t.diedAt > 0L) {
               add(respawnSamples, respawnCount++, now - t.diedAt);
            }
         }

         if (nowAlive && t.lastHp > 0L && m.hp < t.lastHp) {
            long d = t.lastHp - m.hp;
            t.firesNoDamage = 0;
            if (m.mobId == lastFireTarget && now - lastFireAt < 1500L) {
               dmgTotal += d;
               t.hitByUs = true;
               lastFireTarget = -1;
               if (capped(now) && m.mobId == expFireTarget && expFireAt > 0L && now - expFireAt <= LAND_MS) {
                  landHit(now); // at the power limit the server sends no exp: the HP drop is the only sign
               }
            } else {
               if (m.mobId != targetId) {
                  t.otherHitAt = now;
               }

               // the other players' damage rate on it (kt), our target too: a drop we did not just cause
               t.otherAcc = FarmPlanner.decay(t.otherAcc, t.otherAt, now) + d;
               t.otherAt = now;
            }
         }

         t.alive = nowAlive;
         t.lastHp = m.hp;
      }

      // drops owned by us = kills where we made the last hit (the server gives the drop to the killer)
      int me = Char.myCharz().charID;
      for (int i = 0; i < GameScr.vItemMap.size(); i++) {
         ItemMap it = (ItemMap)GameScr.vItemMap.elementAt(i);
         Integer key = new Integer(it.itemMapID);
         if (it.playerId == me && !seenDrops.containsKey(key)) {
            seenDrops.put(key, Boolean.TRUE);
            drops++;
            if (it.template != null && it.template.id == 380) {
               capDrops++;
            }
         }
      }

      if (seenDrops.size() > 500) {
         seenDrops.clear();
      }
   }

   /**
    * The hit sent at expFireAt landed (its own exp came, or capped, its target's HP dropped): the exp pace of the next
    * attack (E3), the round trip, our damage, the mob's tag.
    */
   private static void landHit(long now) {
      landed++;
      CombatCore.landed(sentAt, now); // the next attack with this skill is paced on it (E3)
      if (sentAt >= expFireAt) {
         add(rttSamples, rttCount++, now - sentAt);
         nro.hook.core.Ping.sample(now - sentAt, now); // the stock fire's hits too (no TDLT), not only CombatCore's
      }

      Track et = (Track)tracks.get(new Integer(expFireTarget));
      Mob em = findMob(expFireTarget);
      if (et != null && em != null && et.lastHp > em.hp) {
         // our damage: the HP drop in the frame of our exp (the trace has both in the same ms). The first drop
         // after a cast was often the pet's (Vũ trụ 4: pet 80-95 k, ours 25-40 k) or merged with it.
         add(dmgSamples, dmgCount++, et.lastHp - em.hp);
      }

      pull.held(expFireTarget);
      if (et != null) {
         et.landedAt = now;
         et.blockedUntil = -1L; // our hits reach it after all (the server lagged on them)
         et.firesNoDamage = 0;
         if (!et.tagged) {
            et.tagged = true;
            tags++;
            ZoneHop.tagged(); // the zone's spawns count only the mobs we attack: so does this
         }
      }

      expFireAt = -1L;
   }

   /**
    * The character gets no exp (at the power limit, server-combat.md section 1): none of any type for
    * CombatTrace.CAPPED_MS while CAPPED_STREAK or more of our attacks went out since the last own one. Then an HP drop
    * of the target is a hit. (Any type: exp that comes but never matches a drop is an attribution fault, not the limit.)
    */
   private static boolean capped(long now) {
      return firesSinceOwn >= CAPPED_STREAK && now - Math.max(ownExpSeenAt, CombatCore.anyExpAt()) >= CAPPED_MS;
   }

   /** No target although the game has live mobs: why each of them was left out. */
   private static void traceNoPick(Vector views, long now) {
      StringBuffer b = new StringBuffer();
      for (int i = 0; i < GameScr.vMob.size(); i++) {
         Mob m = (Mob)GameScr.vMob.elementAt(i);
         if (!alive(m)) {
            continue;
         }

         Track t = (Track)tracks.get(new Integer(m.mobId));
         String why = m.isMobMe ? "mine" : !GameScr.isMeCanAttackMob(m) ? "noattack"
            : t != null && t.blockedUntil > now ? "blocked" : !wantedMob(m) ? "unwanted"
            : nearWaypoint(m.xFirst, m.yFirst) ? "exit" : "view";
         if (why.equals("view")) {
            for (int k = 0; k < views.size(); k++) {
               FarmPlanner.MobView v = (FarmPlanner.MobView)views.elementAt(k);
               if (v.id == m.mobId) why = "view(alive=" + v.alive + ",hp=" + v.hp + ",super=" + v.superMob + ")";
            }
         }

         b.append(' ').append(m.mobId).append(':').append(why);
      }

      if (b.length() > 0) trace(now, "NOPICK" + b);
   }

   private static void trace(long now, String s) {
      System.out.println("[ftrace] " + now + " " + s);
   }

   private static boolean wantedMob(Mob m) {
      return wantedMob(mobFilter, m.templateId);
   }

   /** Chỉ đánh các loại quái: an empty list is every mob, else only the listed templates. Pure. */
   static boolean wantedMob(int[] filter, int templateId) {
      if (filter.length == 0) {
         return true;
      }

      for (int i = 0; i < filter.length; i++) {
         if (filter[i] == templateId) return true;
      }

      return false;
   }

   /** The mob kinds of this map for the manager's picker: "mapId|templateId=name;..." ("" while loading). */
   public static String mobTypes() {
      if (Char.isLoadingMap) {
         return "";
      }

      StringBuffer b = new StringBuffer().append(TileMap.mapID).append('|');
      Hashtable seen = new Hashtable();
      for (int i = 0; i < GameScr.vMob.size(); i++) {
         Mob m = (Mob)GameScr.vMob.elementAt(i);
         Integer k = new Integer(m.templateId);
         if (m.isMobMe || seen.containsKey(k) || m.getTemplate() == null || m.getTemplate().name == null) {
            continue;
         }

         seen.put(k, Boolean.TRUE);
         b.append(seen.size() > 1 ? ";" : "").append(m.templateId).append('=')
            .append(m.getTemplate().name.trim().replace(';', ',').replace('|', '/').replace('=', '-'));
      }

      return seen.isEmpty() ? "" : b.toString();
   }

   /**
    * A boss not in bossnames in the zone (FEATURES.md 2.1, C7: Tàn sát leaves for it; a listed one is akb's, it takes
    * the body above Tàn sát), or null. The one check of BossDodge.
    */
   private static String bossInZone() {
      Char c = nro.hook.core.BossDodge.unlisted(true); // the event creatures too, as before
      return c != null ? c.cName.trim() : null;
   }

   private static void countWasted() {
      wasted++;
      if (expFireLow) wastedLow++;
      if (expFireContested) wastedContested++;
      expFireAt = -1L;
   }

   /** "total/usable/blocked/at exit" mob counts of the last decision, for the snapshot. */
   private static String mobCounts = "";

   private static Vector views(long now) {
      long respawn = median(respawnSamples, respawnCount);
      Vector v = new Vector();
      int blocked = 0;
      int atExit = 0;
      for (int i = 0; i < GameScr.vMob.size(); i++) {
         Mob m = (Mob)GameScr.vMob.elementAt(i);
         Track t = (Track)tracks.get(new Integer(m.mobId));
         if (m.isMobMe || !GameScr.isMeCanAttackMob(m)) {
            continue;
         }

         if (t != null && t.blockedUntil > now || !wantedMob(m)) {
            blocked++;
            continue;
         }

         if (nearWaypoint(m.xFirst, m.yFirst)) {
            atExit++;
            continue;
         }

         FarmPlanner.MobView mv = new FarmPlanner.MobView(m.mobId, m.xFirst, m.yFirst, m.hp, m.maxHp, alive(m));
         mv.superMob = m.levelBoss > 0;
         if (t != null) {
            mv.otherRate = FarmPlanner.decay(t.otherAcc, t.otherAt, now) / FarmPlanner.TAU_MS;
            if (!mv.alive && t.diedAt > 0L && respawn > 0L) {
               mv.respawnAt = t.diedAt + respawn;
            }
         }

         v.addElement(mv);
      }

      mobCounts = GameScr.vMob.size() + "/" + v.size() + "/" + blocked + "/" + atExit;
      return v;
   }

   /** A mob Tàn sát would attack: the filter of views (not ours, attackable, unblocked, wanted, not at an exit) and eligible. */
   private static boolean attackable(Mob m, Track t, long now, FarmPlanner.Params p) {
      if (m.isMobMe || !GameScr.isMeCanAttackMob(m) || t != null && t.blockedUntil > now || !wantedMob(m)
         || nearWaypoint(m.xFirst, m.yFirst)) {
         return false;
      }

      FarmPlanner.MobView v = new FarmPlanner.MobView(m.mobId, m.xFirst, m.yFirst, m.hp, m.maxHp, true);
      v.superMob = m.levelBoss > 0;
      return FarmPlanner.eligible(v, p);
   }

   public static boolean nearWaypoint(int x, int y) {
      for (int i = 0; i < TileMap.vGo.size(); i++) {
         Waypoint w = (Waypoint)TileMap.vGo.elementAt(i);
         if (!w.isEnter && x >= w.minX - WAYPOINT_MARGIN_PX && x <= w.maxX + WAYPOINT_MARGIN_PX
            && y >= w.minY - WAYPOINT_MARGIN_PX && y <= w.maxY + WAYPOINT_MARGIN_PX) {
            return true;
         }
      }

      return false;
   }

   private static void waitForRespawn(Char me, Vector views, FarmPlanner.Params p, long now) {
      FarmPlanner.MobView next = FarmPlanner.nextRespawn(views, p);
      if (next == null) {
         state = "wait";
         return;
      }

      int[] s = FarmPlanner.standPoint(next, me.cx, p.dx);
      if (teleporting()) {
         me.currentMovePoint = null; // stand still; the teleport comes when it is back
         if (next.respawnAt - now <= PREPOS_LEAD_MS && Math.abs(me.cx - s[0]) > 24
            && now - lastTeleport >= TELE_GAP_MS) {
            jump(me, s[0], s[1], Math.max(24, p.dy), false, next.id, now); // be there when it comes back: the first hit decides who gets it
         }
      } else if (Math.abs(me.cx - s[0]) > 24 && me.currentMovePoint == null) {
         me.currentMovePoint = new MovePoint(s[0], s[1]);
      }

      state = "wait:" + next.id;
   }

   /**
    * Own (or free) drops near us are picked before the next mob, one item at a time (PickCore); under TDLT a drop out
    * of the stock box is jumped to with the farm's jump (PullBack, TELE_GAP_MS), and left when there is nowhere to
    * stand by it. Tàn sát and the event hunter.
    * @param yield a mob to hit comes first: no pick is started or carried on now (the one in progress is kept)
    * @return whether the pick owns this frame
    */
   static boolean pick(PickCore.Spec spec, Char me, long now, boolean yield) {
      int r = PickCore.step(spec, me, now, yield);
      if (r == PickCore.JUMP) {
         ItemMap it = PickCore.item();
         me.currentMovePoint = null;
         if (now - lastTeleport >= TELE_GAP_MS && jump(me, it.x, it.y, 24, false, -it.itemMapID - ITEM_KEY, now) == JUMP_NONE) {
            PickCore.skip(it.itemMapID); // nowhere to stand by it
         }
      }

      if (r != PickCore.NONE && spec == PICK) {
         state = "pick:" + PickCore.itemId(PICK);
      }

      return r != PickCore.NONE;
   }

   /**
    * The one skill to farm with: the attack skill on the shortcut bar with the best sustained damage per second
    * (damage % / max(cooldown, 400 ms)) that we can afford, skipping what the stock auto skips. It does not depend on
    * which skill is ready right now, so the choice stays stable: every switch sends a skill-select packet and resets
    * the stock auto-fire. The stock loop fires it whenever its cooldown allows.
    */
   /**
    * The planet's skill list, if set: the first listed skill that is ready; while none is ready, an attack skill of
    * the list (the selected one first: the stock auto-fire waits for its cooldown). Listed skills are looked up among
    * all learned skills, not only the shortcut bar. No listed attack skill usable: by damage, as without a list.
    */
   /**
    * The stock TDLT auto-play's skill (GameScr.update, the skill with the longest cooldown it can afford, which is
    * Biến hình, Huýt sáo or Đẻ trứng): while a mod attack owner holds the body none (it slipped in between our
    * attack, which turns the stock auto-play on, and CombatCore's hold on the next tick); with the planet's skill list
    * (farmskill) set, the first listed skill that is ready, else the first listed one it can afford, else none (user
    * report 2026-11-07: only Đấm Galick or Liên hoàn set, the character also used Huýt sáo, Biến hình, Đẻ trứng).
    */
   public static Skill stockAutoSkill(Skill stockPick) {
      if (Body.attackOwnerAbove(Body.AK)) {
         return null;
      }

      Char me = Char.myCharz();
      int[] want = SkillBook.mine(SkillBook.FARM);
      if (want.length == 0) {
         want = SkillBook.mine(SkillBook.AUTO); // Skill được chọn when no Tàn sát list: the player's skills either way
      }

      if (want.length == 0) {
         return stockPick;
      }

      return SkillPick.firstReady(me, want, READY, System.currentTimeMillis(), false);
   }

   /** Tàn sát's own "ready": cooled down, affordable, no Biến hình already on, no cast the server refused lately. */
   private static final SkillPick.Ready READY = new SkillPick.Ready() {
      public boolean ready(Skill s, long now) {
         return FarmEngine.ready(Char.myCharz(), s, now);
      }
   };

   private static Skill chooseSkill(Char me, Mob mob, long now) {
      Skill s = SkillPick.firstReady(me, SkillBook.mine(SkillBook.FARM), READY, now, true);
      return s != null ? s : bestSkill(me, mob);
   }

   /** Teleport mode: TDLT active; then the engine never walks. Without TDLT it walks and fires as the stock client. */
   public static boolean teleporting() {
      return CombatCore.quick();
   }

   /**
    * Under TDLT the attack packet goes out as soon as the skill is cooled down and the mob is in reach, without the cast
    * animation (49 ms at tg 100, 140-175 ms at tg 90); the packet is the stock one. Without TDLT the stock fire, as a
    * player would.
    */
   private static boolean quick() {
      return teleporting();
   }

   /**
    * One teleport straight onto a point (the caller passes the ground under its target), whatever the distance: with
    * TDLT the stock client jumps to its mob in one move, and the server keeps it (user confirmed 2026-11-02). The old
    * 150 px hops came from Vũ trụ 15, Zombie hunt, where none of 44 teleports of 300 px or more landed; those were most
    * likely spots nobody can stand on (unverified), so the pull-back (ST_RESET) back-off of the callers stays.
    */
   public static void teleportToward(Char me, int x, int y, long now) {
      teleportTo(me, x, y, now);
   }

   /**
    * The ground nearest to y at x within maxDy: a y where Char stands (a tile top, bit 2; cy % 24 == 0), or -1 when
    * there is none (the sea, the sky).
    */
   public static int ground(int x, int y, int maxDy) {
      if (x < 0 || x >= TileMap.pxw) return -1;
      int best = -1;
      for (int ty = 0; ty < TileMap.pxh; ty += TileMap.size) {
         if (TileMap.tileTypeAt(x, ty, 2) && Math.abs(ty - y) <= maxDy && (best < 0 || Math.abs(ty - y) < Math.abs(best - y))) {
            best = ty;
         }
      }

      return best;
   }

   /** TELE_GAP_MS has passed since the last teleport of any feature (lastTeleport). */
   public static boolean teleportDue(long now) {
      return now - lastTeleport >= TELE_GAP_MS;
   }

   /** Results of jump. */
   private static final int JUMPED = 0;
   /** The server pulls us back, or did less than PullBack.BACKOFF_MS ago: no jump now (E9). */
   private static final int JUMP_HELD = 1;
   /** No ground to stand on there, or we stand on that very spot already: a jump would change nothing. */
   private static final int JUMP_NONE = 2;
   /** Drops are PullBack targets under this key: -itemMapID - ITEM_KEY (never a mob id, never PullBack.NONE). */
   private static final int ITEM_KEY = 2;
   /** A target the server refused the jump to PullBack.GIVE_UP times is left this long (E9). */
   private static final long SKIP_MS = 120000L;

   /**
    * Tàn sát's one jump (TDLT, E9, E10), the way akb and the event hunter jump: none while the server pulls us back
    * or within its back-off (PullBack), onto the ground at x nearest to y within maxDy; a flying mob (no ground within
    * its reach) onto the ground under it, where the stock client draws it following our height. The caller has
    * checked TELE_GAP_MS.
    * TODO(MoveCore): once MoveCore (hook/core) offers a jump to an attack target, this goes there.
    * @param target the mob id, or -itemMapID - ITEM_KEY for a drop: the PullBack target
    */
   private static int jump(Char me, int x, int y, int maxDy, boolean fly, int target, long now) {
      if (!pull.mayJump(now, me.statusMe == ST_RESET)) {
         return JUMP_HELD;
      }

      int g = ground(x, y, maxDy);
      if (g < 0 && fly) {
         g = groundBelow(x, y);
      }

      if (g < 0 || Math.abs(me.cx - x) <= 4 && me.cy == g) {
         return JUMP_NONE;
      }

      pull.jumped(target);
      teleportTo(me, x, g, now);
      return JUMPED;
   }

   /** The first ground at or under y at x, or -1 (the sea). */
   private static int groundBelow(int x, int y) {
      if (x < 0 || x >= TileMap.pxw) return -1;
      for (int ty = Math.max(0, y - y % TileMap.size); ty < TileMap.pxh; ty += TileMap.size) {
         if (TileMap.tileTypeAt(x, ty, 2)) {
            return ty;
         }
      }

      return -1;
   }

   /** The landing height a jump to a mob may use: the reach box's dy (24 at least), as the reach check. */
   private static int reachDy(Char me) {
      return me.myskill != null ? Math.max(24, me.myskill.dy) : 24;
   }

   /** A flying mob (template type 4): the stock client draws it at our height, its spawn point is in the air. */
   private static boolean flying(Mob m) {
      return m.getTemplate() != null && m.getTemplate().type == 4;
   }

   static void teleportTo(Char me, int x, int y, long now) {
      int g = ground(x, y, TileMap.size);
      if (g >= 0 && g < y) y = g; // a point inside a step, below its top: on the top (a character stuck in the slope)
      me.cx = x;
      me.cy = y;
      me.currentMovePoint = null;
      Service.gI().charMove();
      lastTeleport = now;
      teleInZone = true;
      if (TRACE) trace(now, "TELE " + x + "," + y);
   }

   /**
    * Uses a skill as a player presses it: "use alone" skills (Thái Dương Hạ San, Huýt sáo, Khiên, Biến khỉ...) without
    * a target, the others on the focused mob. The stock auto-fire only fires plain attack skills.
    */
   private static void cast(Char me, Mob mob, Skill s, long now) {
      if (!CombatCore.cast(Body.FARM, mob, s)) { // E6: "use alone" skills without a target, the stock way
         return;
      }

      pendingCast = s;
      pendingCastAt = now;
      if (TRACE) trace(now, "CAST skill=" + s.template.id + " mob=" + mob.mobId + " paint=" + (me.skillPaint != null)
         + " used=" + (s.lastTimeUseThisSkill >= now - 5L));
   }

   /** A cast the game did not carry out (KI, map, animation, not learned) blocks that skill for a while. */
   private static void checkPendingCast(long now) {
      if (pendingCast == null || now - pendingCastAt <= CAST_CHECK_MS) {
         return;
      }

      if (pendingCast.lastTimeUseThisSkill < pendingCastAt) {
         castBlockedUntil.put(new Integer(pendingCast.template.id), new Long(now + CAST_BLOCK_MS));
      }

      pendingCast = null;
   }

   /** Biến hình (Xayda). */
   static final int MONKEY = 13;
   /** The new body came 2.4 s after the start in run T10; none within this long: the server refused it. */
   static final long MONKEY_WAIT_MS = 6000L;
   /** When the character started charging Biến hình (0: not charging). */
   private static long monkeyAt;

   /** Charging Biến hình for waited ms with no new body: refused. Pure. */
   static boolean monkeyRefused(long waited) {
      return waited >= MONKEY_WAIT_MS;
   }

   /** Biến hình can start: not a monkey already (isMonkey != 0) and not charging one. Pure. */
   static boolean monkeyUsable(int isMonkey, boolean waiting) {
      return isMonkey == 0 && !waiting;
   }

   /** Ready to use now: learned, not greyed out, enough KI, cooled down, not blocked after a failed cast. */
   private static boolean ready(Char me, Skill s, long now) {
      if (s.template.id == MONKEY && !monkeyUsable(me.isMonkey, me.isWaitMonkey)) {
         return false; // already one, or charging: the stock client does nothing for it but the skill select goes out
      }

      Long blocked = (Long)castBlockedUntil.get(new Integer(s.template.id));
      return !s.paintCanNotUseSkill && me.cMP >= manaCost(me, s) && now - s.lastTimeUseThisSkill >= s.coolDown
         && (blocked == null || blocked.longValue() <= now);
   }

   /** The character's skill with this template id: learned combat skills, then the shortcut bar. */
   private static Skill findSkill(Char me, int templateId) {
      return SkillPick.find(me, templateId);
   }

   private static Skill bestSkill(Char me, Mob mob) {
      Skill best = null;
      double bestRate = -1.0;
      boolean lowHp = me.cHPFull > 0L && me.cHP * 100L / me.cHPFull < 30L;
      for (int i = 0; i < GameScr.keySkill.length; i++) {
         Skill s = GameScr.keySkill[i];
         if (s == null || s.paintCanNotUseSkill || !farmAttack(s.template.type, s.template.id, lowHp)
            || me.cMP < manaCost(me, s)) {
            continue;
         }

         double rate = rate(s.damage, s.coolDown);
         if (rate > bestRate) {
            bestRate = rate;
            best = s;
         }
      }

      Skill cur = me.myskill;
      if (best != null && cur != null && cur != best && cur.template.type == 1
         && keepCurrent(rate(cur.damage, cur.coolDown), bestRate, me.cMP >= 2L * manaCost(me, cur))) {
         return cur; // close enough: not worth a skill-select packet and a stop of the auto-fire
      }

      return best;
   }

   /**
    * A shortcut-bar skill Tàn sát may fire by itself: an attack (type 1) that no automatic attack avoids
    * (SkillPick.NEVER_ATTACK), and not Kaioken (9) at low HP. Pure.
    */
   static boolean farmAttack(int type, int templateId, boolean lowHp) {
      return type == 1 && SkillPick.plainAttack(type, false, templateId) && !(templateId == 9 && lowHp);
   }

   /** Damage per millisecond of a skill, with a floor on both so a 0-damage or instant skill does not win. Pure. */
   static double rate(int damage, int coolDown) {
      return Math.max(1, damage) / (double)Math.max(400, coolDown);
   }

   /** The selected skill stays when it is within 70 % of the best and two casts of it are affordable. Pure. */
   static boolean keepCurrent(double currentRate, double bestRate, boolean twoCastsAffordable) {
      return twoCastsAffordable && currentRate >= 0.7 * bestRate;
   }

   static long manaCost(Char me, Skill s) {
      return SkillPick.manaCost(me, s);
   }

   /** The current target is alive: it is attacked until it dies (kill through, rule 7). */
   private static boolean holding() {
      Mob m = targetId >= 0 ? findMob(targetId) : null;
      return m != null && alive(m);
   }

   /** While a pick is in progress: an eligible mob came alive after it started (its first hit is a race). */
   private static boolean spawnedSince(Vector views, long since, FarmPlanner.Params p) {
      if (PickCore.itemId(PICK) < 0) {
         return false;
      }

      for (int i = 0; i < views.size(); i++) {
         FarmPlanner.MobView v = (FarmPlanner.MobView)views.elementAt(i);
         Track t = (Track)tracks.get(new Integer(v.id));
         if (v.alive && t != null && t.aliveAt >= since && FarmPlanner.eligible(v, p)) {
            return true;
         }
      }

      return false;
   }

   /** A mob alive for the farm: CombatCore.alive (dead from its NPC_DIE to its NPC_LIVE, E2). */
   private static boolean alive(Mob m) {
      return CombatCore.alive(m);
   }

   private static Mob findMob(int id) {
      for (int i = 0; i < GameScr.vMob.size(); i++) {
         Mob m = (Mob)GameScr.vMob.elementAt(i);
         if (m.mobId == id) return m;
      }

      return null;
   }

   private static void add(long[] ring, int index, long v) {
      ring[index % ring.length] = v;
   }

   /** The median of the first count entries of a ring (all of it once full); -1 when empty. Pure. */
   static long median(long[] ring, int count) {
      int n = Math.min(count, ring.length);
      if (n == 0) return -1L;
      long[] c = new long[n];
      System.arraycopy(ring, 0, c, 0, n);
      java.util.Arrays.sort(c);
      return c[n / 2];
   }

   /**
    * The settings of Tàn sát: on, zone hop, rest at low HP, which mobs, super mobs, skills. Everything else (teleport under TDLT,
    * quick attacks, reacting to respawns, standing on the next spawn, killing a mob before the next) is how the engine
    * always plays (docs/control-manager/MODS.md, nguyên tắc mod). Freezing mobs is the separate dbq.
    */
   public static final String[] KEYS = {"farm", "farmsuper", "farmhop", "farmhopdead", "farmhopevery", "farmmobs", "farmhpmin", "farmhpmax", "farmskill0", "farmskill1", "farmskill2"};

   public static String get(String key) {
      if (key.startsWith("farmskill")) return SkillBook.get(key);
      if (key.equals("farmhop")) return Values.bool(hopZone);
      if (key.equals("farmhopdead")) return String.valueOf(ZoneHop.deadMs());
      if (key.equals("farmhopevery")) return String.valueOf(ZoneHop.everyMs());
      if (key.equals("farmhpmin")) return String.valueOf(hpMin);
      if (key.equals("farmhpmax")) return String.valueOf(hpMax);
      if (key.equals("farmmobs")) return Values.ids(mobFilter);
      if (key.equals("farmsuper")) return Values.bool(attackSuper);
      return Values.bool(enabled);
   }

   public static String set(String key, String value) {
      if (key.equals("farmmobs")) {
         mobFilter = Values.parseIds(value);
         targetId = -1;
         return "ok";
      }

      if (key.startsWith("farmskill")) {
         return SkillBook.set(key, value);
      }

      if (key.equals("farmhopdead") || key.equals("farmhopevery")) {
         long n = Long.parseLong(value.trim());
         if (key.equals("farmhopdead")) ZoneHop.setDeadMs(n); else ZoneHop.setEveryMs(n);
         return "ok";
      }

      if (key.equals("farmhpmin") || key.equals("farmhpmax")) {
         long n = Math.max(0L, Long.parseLong(value.trim()));
         if (key.equals("farmhpmin")) hpMin = n; else hpMax = n;
         targetId = -1;
         return "ok";
      }

      boolean on = Values.on(value);
      if (key.equals("farmhop")) {
         hopZone = on;
      } else if (key.equals("farmsuper")) {
         attackSuper = on;
      } else {
         setEnabled(on);
      }

      return "ok";
   }

   /** Whether "Item cần auto nhặt" lists any item (the HUD's drop toasts follow that list only). */
   public static boolean hasPickList() {
      return PickCore.hasList();
   }

   /** Whether "Item cần auto nhặt" lists this item template. */
   public static boolean listedPick(int templateId) {
      return PickCore.listed(templateId);
   }

   /** Whether the farm engine runs: the other attack features stand back while it does (its Body claim). */
   public static boolean running() {
      return enabled;
   }

   /**
    * Tàn sát's claim on the body: wanted while it runs, below the trips, the event hunter and akb (Body.FARM). Taken by
    * a higher owner, it lets go cleanly: the stock auto-fire and the walk or climb. The target is kept: when the body
    * comes back a mob still alive is finished first (kill through), a dead one is dropped by the next decision.
    */
   static {
      Body.claim("farm", Body.FARM, new Body.Owner() {
         public boolean wants() {
            return enabled;
         }

         public void onPreempt(String by) {
            CombatCore.holdFire();
            Char.myCharz().currentMovePoint = null;
            climb = null;
            climbNext = null;
         }
      });
   }
}
