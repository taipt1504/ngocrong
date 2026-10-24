package nro.hook.farm;

import java.util.Hashtable;
import java.util.Vector;

import nro.hook.core.TripLock;
import nro.hook.core.Values;
import nro.hook.core.ZoneKeeper;
import nro.hook.supply.BeanKeeper;
import nro.map.MovePoint;
import nro.map.TileMap;
import nro.map.Waypoint;
import nro.mod.TaiptMod;
import nro.mod.auto.AutoAttack;
import nro.mod.auto.AutoPick;
import nro.mod.auto.AutoTanSat;
import nro.model.Char;
import nro.model.ItemMap;
import nro.model.Mob;
import nro.model.Skill;
import nro.model.SkillTemplate;
import nro.net.Service;
import nro.screen.GameScr;
import nro.util.MyVector;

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
   /** The stock auto-play under TDLT moves at most once per 20 frames (~0.8 s); farmtelegap may shorten it. */
   private static long teleGapMs = 800L;
   private static final int PICK_REACH_PX = 120;
   /**
    * Mobs and drops this close to a map exit are left alone: the stock walk to them can step into the waypoint, and
    * the game then changes map on its own (Char.isInWaypoint; seen on Vũ trụ 15: home → Làng Mori → Đồi nấm tím).
    */
   private static final int WAYPOINT_MARGIN_PX = 60;
   private static final int PICK_TRIES = 3;
   private static final long PICK_RETRY_MS = 1000L;
   /**
    * A drop not picked in this long is left (seen on Đảo Balê, Vũ trụ 15: 30-50 s on one drop that teleports never
    * got within reach of, no attack meanwhile); it is not tried again in this map.
    */
   private static final long PICK_GIVE_UP_MS = 5000L;
   private static final int UNREACHABLE_CLICKS = 4;
   private static final long UNREACHABLE_MS = 30000L;
   private static final int NO_DAMAGE_FIRES = 8;
   /**
    * Skills that stop a mob, first found wins: Thái Dương Hạ San (6, stuns around), Thôi miên (22), Trói (23), Biến
    * Sôcôla (18, Namek; the game shows no mob state for it, so only its cooldown limits it).
    */
   private static final int[] FREEZE_SKILLS = {6, 22, 23, 18};
   /** A directly cast skill whose cast did not go through in this long is left alone for CAST_BLOCK_MS. */
   private static final long CAST_CHECK_MS = 1500L;
   private static final long CAST_BLOCK_MS = 60000L;
   /**
    * A cast counts as landed when the server's exp for it (PLAYER_UP_EXP, which the client adds to cPower/cTiemNang
    * at once) arrives within this long; a hit that reaches the server after the mob died gives none (seen on Đảo Balê:
    * minutes of "hits" without power gain).
    */
   private static final long LAND_MS = 800L;
   /** Other players' damage on a mob is averaged over this long to predict when it dies. */
   private static final long RATE_WINDOW_MS = 2000L;
   /** Time from deciding on a mob to our hit reaching the server (teleport, cast, round trip), for farmsurvive. */
   private static final long LAND_LEAD_MS = 600L;
   /** farmquick waits this much past the skill's cooldown, so network jitter never brings two attacks closer. */
   private static final long QUICK_MARGIN_MS = 30L;
   /** farmprepos: teleport to a mob's spawn point this long before its predicted respawn. */
   private static final long PREPOS_LEAD_MS = 700L;
   /**
    * Under this HP % with no bean to eat, or still under the 20 % eating mark BEAN_GRACE_MS after reaching it, the farm
    * stops and stands away from the mobs until RESUME_PCT (seen on Đảo Balê, Vũ trụ 15: HP fell from 67 % to 0 in
    * 80 s while the farm stood on spawn points, 4 % HP without a heal; died at 22:42).
    */
   private static final int REST_PCT = 30;
   private static final int RESUME_PCT = 80;
   private static final int EAT_PCT = 20;
   /** The game's bean cooldown (10 s) and a little more. */
   private static final long BEAN_GRACE_MS = 12000L;
   /**
    * Danger: the HP lost in the last DMG_WINDOW_MS, lost twice more, would kill. Then eat a bean at once instead of at
    * 20 %, or rest when there is none: in a zone with few players every mob attacks us (lượt 76, khu 15: 381 k → 0 in
    * 40 s with beans eaten at 20 %, 4 deaths in 12 min, about 45 s dead each time; a bean gave about 250 k).
    */
   private static final long DMG_WINDOW_MS = 10000L;
   private static final long[] hpAt = new long[128];
   private static final long[] hpSeen = new long[128];
   private static int hpHead;
   /** Rest point candidates: this far left and right of each mob's spawn point, on its level. */
   private static final int[] REST_OFFSETS_PX = {150, 300, 450};

   private static boolean enabled;
   /** Teleport to mobs while TDLT is active (in game mechanics); walking otherwise. */
   private static boolean teleport = true;
   private static boolean attackSuper;
   /** Move to the least crowded zone when farming starts and after each map change (crowds take the last hits). */
   private static boolean pickZone = true;
   private static int zoneCheckedMap = -1;
   /** Move on when this zone has run out of mobs for us (ZoneHop). */
   private static boolean hopZone;
   /** Also attack mobs other players are hitting (crowded zones: fight for the last hit instead of leaving). */
   private static boolean contest;
   /** Stop the target with a freeze skill when one is ready (FREEZE_SKILLS). */
   private static boolean freeze;
   /** Decide at once when a mob respawns instead of at the next DECIDE_MS step (the first hit on a fresh mob is a race). */
   private static boolean fast;
   /** Skip mobs other players will kill before our hit lands (their damage rate over RATE_WINDOW_MS). */
   private static boolean survive;
   /** Under TDLT, stand on the spawn point of the next respawn just before it comes back. */
   private static boolean prepos;
   /** Mob template ids to attack; empty = every mob (farmmobs). */
   private static int[] mobFilter = new int[0];
   /** Touch mode (FarmPlanner.Params.tagMode). */
   private static boolean tagMode;
   /**
    * farmquick: send the attack packet as soon as the skill is cooled down and the mob is in reach, without the cast
    * animation (49 ms at tg 100, 140-175 ms at tg 90). Outside the game's mechanics; the packet is the stock one.
    */
   private static boolean quick;
   /** When the last farmquick attack went out, until observe() books it as a fire. */
   private static long quickSentAt = -1L;
   /** Map and zone the mob tracks belong to; a teleport was made in them (the server knows where we stand). */
   private static int trackedMap = -1;
   private static int trackedZone = -1;
   private static boolean teleInZone;
   private static boolean decideNow;
   private static boolean resting;
   private static long lowSince = -1L;
   /** The skill last cast directly (freeze, buffs, charges), when, and skill template id -> blocked until (ms). */
   private static Skill pendingCast;
   private static long pendingCastAt;
   private static final Hashtable castBlockedUntil = new Hashtable();
   /** Skill template ids to farm with, in priority order, by planet (Char.cgender: Trái Đất, Namek, Xayda); empty = by damage. */
   private static final int[][] planetSkills = {new int[0], new int[]{17}, new int[0]}; // Namek: Liên hoàn

   private static final Hashtable tracks = new Hashtable();
   private static long lastDecide;
   private static long enabledAt;
   private static long lastTeleport;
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
   private static int picks;
   private static int pickItemId = -1;
   private static int pickTries;
   private static long pickAt;
   private static long pickStartedAt;
   private static final Hashtable pickSkipped = new Hashtable();
   private static int pickSkippedMap = -1;
   private static String state = "";
   private static String tracedState = "";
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
      /** We damaged it since it last spawned. */
      boolean hitByUs;
      /** An exp-confirmed hit of ours landed on this spawn, and when the last one did. */
      boolean tagged;
      long landedAt = -1L;
      /** When this spawn came alive, and whether we cast at it since. */
      long aliveAt = -1L;
      boolean castAt;
      /** Other players' damage since otherWindowAt, to estimate how fast they kill it. */
      long otherWindowAt = -1L;
      long otherWindowDmg;
      /** We stopped the client-side walk of this mob while the server shows it as chocolate (pinChocolate). */
      boolean pinned;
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
         enabledAt = System.currentTimeMillis();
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
         lastExpSeen = -1L;
         expFireAt = -1L;
         ZoneHop.reset();
         drops = 0;
         seenDrops.clear();
         picks = 0;
         tracks.clear();
         dmgCount = 0;
         respawnCount = 0;
         targetId = -1;
         zoneCheckedMap = -1;
      }

      if (!on && enabled) {
         GameScr.gI().auto = 0;
         state = "";
      }

      enabled = on;
   }

   /** Status for the manager: "farm.*" snapshot keys. */
   public static void report(Hashtable h) {
      if (!enabled) {
         return;
      }

      long hours = Math.max(1L, System.currentTimeMillis() - enabledAt);
      h.put("farm.state", state);
      h.put("farm.kills", String.valueOf(kills));
      h.put("farm.picks", String.valueOf(picks));
      h.put("farm.drops", String.valueOf(drops));
      h.put("farm.fires", String.valueOf(fires));
      h.put("farm.clicks", String.valueOf(clicks));
      h.put("farm.kph", String.valueOf(kills * 3600000L / hours));
      h.put("farm.respawnMs", String.valueOf(median(respawnSamples, respawnCount)));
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
      h.put("farm.idle", String.valueOf(ZoneHop.idlePercent(System.currentTimeMillis())));
      h.put("farm.hops", String.valueOf(ZoneHop.hops()));
      h.put("farm.hop", ZoneHop.last());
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

      decide();
      if (TRACE && !state.equals(tracedState)) {
         tracedState = state;
         trace(System.currentTimeMillis(), "STATE " + state);
      }
   }

   private static void decide() {

      // one decision maker: the mod's tàn sát, auto attack, auto pick and the stock TDLT loop stay out of the way
      AutoTanSat.isEnabled = false;
      AutoAttack.autoAttack = false;
      AutoPick.isAutoPick = false;
      GameScr.isAutoPlay = false;

      long now = System.currentTimeMillis();
      observe(now);
      if (now - lastDecide < DECIDE_MS && !decideNow) {
         return;
      }

      lastDecide = now;
      decideNow = false;
      Char me = Char.myCharz();
      String pause = pauseReason(me);
      if (pause.length() > 0) {
         state = "paused:" + pause;
         return;
      }

      // never let the stock focus land on a player: the stock auto-fire would then send player attacks (-60)
      me.charFocus = null;

      // what the stock TDLT loop does at <= 20 % HP or KI; doUseHP keeps the game's own 10 s bean cooldown. Also
      // earlier when the damage of the last 10 s, twice more, would kill (DMG_WINDOW_MS)
      long lost = recentDamage(me.cHP, now);
      boolean danger = me.cHP <= 2L * lost;
      if (!BeanKeeper.eats() && (lowPercent(me.cHP, me.cHPFull) || lowPercent(me.cMP, me.cMPFull) || danger)) {
         GameScr.gI().doUseHP();
      }

      if (TripLock.busy()) {
         state = "trip:" + TripLock.owner(); // a sell/drop/refill trip owns the character
         return;
      }

      long hpPct = me.cHPFull > 0L ? me.cHP * 100L / me.cHPFull : 100L;
      lowSince = hpPct >= EAT_PCT ? -1L : lowSince < 0L ? now : lowSince;
      boolean noHeal = !BeanKeeper.canEat(me) || lowSince > 0L && now - lowSince > BEAN_GRACE_MS;
      // without beans rest only when one more window like the last would leave under 10 %: at "twice" it rested from
      // 74 % HP and stood idle half of the time (lượt 77, no beans left)
      boolean deadly = me.cHP <= lost + me.cHPFull / 10L;
      resting = hpPct < RESUME_PCT && (resting || (hpPct < REST_PCT || deadly) && noHeal);
      if (resting) {
         rest(me, now, hpPct);
         return;
      }

      if (pickZone && zoneCheckedMap != TileMap.mapID) {
         zoneCheckedMap = TileMap.mapID;
         ZoneKeeper.leastCrowded();
      }

      if (ZoneKeeper.busy()) {
         state = "zone:" + ZoneKeeper.state();
         return;
      }

      if (ZoneHop.tick(now, hopZone, hopZone ? bossInZone() : null)) {
         state = "zone:" + ZoneKeeper.state();
         return;
      }

      if (pickUp(me, now)) {
         ZoneHop.sample(now, false);
         return;
      }

      FarmPlanner.Params p = params(me);
      Vector views = views(now);
      // The stock client re-focuses the nearest mob in its search box (Char.searchFocus) while auto-fire runs.
      // Fighting it means re-clicking, which cancels the walk; when its pick is a mob we would attack anyway, adopt it.
      if (me.mobFocus != null && me.mobFocus.mobId != targetId && acceptable(views, me.mobFocus.mobId, p)) {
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
         if (TRACE && survive) traceSurvive(views, me, id, p, now);
         targetId = id;
         targetHpSeen = mob.hp;
      }

      if (teleporting() && !inReach(me, mob)) {
         // under TDLT never walk (the stock fire walks to dx - 20 of the mob): stand still until the next teleport
         me.currentMovePoint = null;
         if (now - lastTeleport < teleGapMs) {
            state = "tele-wait:" + id;
            decideNow = quick; // farmquick: teleport on the frame the gap ends, not at the next decision step
            return;
         }

         // what the stock auto-play does under TDLT (GameScr.update): stand on the mob with one move packet. Also for
         // mobs close by and mobs that walked off: walking there loses the first hits in a crowded zone.
         teleportTo(me, mob.x, mob.y, now);
      }

      checkPendingCast(now);
      if (pendingCast != null && me.skillPaint != null && now - pendingCastAt < CAST_CHECK_MS) {
         // a direct cast (freeze...) sends its attack at the end of its animation, as the skill selected on the server
         // then: selecting the farm skill before that made the server hit with it instead, so the freeze never landed
         state = "cast-wait:" + pendingCast.template.name;
         decideNow = quick;
         return;
      }

      if (freeze && pendingCast == null) {
         Skill fz = freezeSkill(me, mob, now);
         if (fz != null) {
            cast(me, mob, fz, now);
            state = "freeze:" + fz.template.name;
            return;
         }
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
         GameScr.gI().doSelectSkill(skill, true); // sends the skill select once; fire comes on a later tick
         state = "skill:" + skill.template.name;
         decideNow = quick; // farmquick: the attack on the next frame, with the other skill's own cooldown
         return;
      }

      if (quick && inReach(me, mob)) {
         GameScr.gI().auto = 0; // the stock auto-fire would cast at it too
         me.mobFocus = mob;
         if (now - skill.lastTimeUseThisSkill < skill.coolDown + QUICK_MARGIN_MS) {
            state = "cd:" + id;
            decideNow = true; // fire on the frame the cooldown ends
            return;
         }

         skill.lastTimeUseThisSkill = now; // what the stock cast stamps; observe() books it as a fire
         MyVector v = new MyVector("vMob");
         v.addElement(mob);
         Service.gI().sendPlayerAttack(v, new MyVector(""), 1);
         quickSentAt = now;
         state = "attack:" + id;
         return;
      }

      if (me.mobFocus != mob || GameScr.gI().auto <= 0) {
         Track t = (Track)tracks.get(new Integer(mob.mobId));
         if (t != null && ++t.clicksNoFire > UNREACHABLE_CLICKS) {
            // the stock auto keeps dropping it (a ceiling between us, out of reach): leave it for a while
            t.blockedUntil = now + UNREACHABLE_MS;
            t.clicksNoFire = 0;
            targetId = -1;
            state = "skip:" + mob.mobId;
            return;
         }

         me.mobFocus = mob;
         GameScr.gI().doDoubleClickToObj(mob);
         clicks++;
      }

      state = "attack:" + id;
   }

   /**
    * Biến Sôcôla (18) turns the mob into chocolate on the server (CHAGE_MOD_BODY: Mob.changBody) and stops it, but the
    * client keeps walking it (Mob.update looks at isFreez, sleep, blind, hold and isDontMove, not at the body): the mob
    * looked unfrozen. Hold it in place while the body is changed.
    */
   private static void pinChocolate(Mob m, Track t) {
      if (m.changBody && !t.pinned) {
         t.pinned = true;
         m.isDontMove = true;
         if (TRACE) trace(System.currentTimeMillis(), "FROZEN mob=" + m.mobId + " body=" + m.smallBody);
      } else if (!m.changBody && t.pinned) {
         t.pinned = false;
         m.isDontMove = false;
         if (TRACE) trace(System.currentTimeMillis(), "UNFROZEN mob=" + m.mobId);
      }
   }

   /** HP lost (drops only, beans ignored) over the last DMG_WINDOW_MS; samples at most every 100 ms. */
   private static long recentDamage(long hp, long now) {
      int last = (hpHead - 1 + hpAt.length) % hpAt.length;
      if (now - hpAt[last] >= 100L) {
         hpAt[hpHead] = now;
         hpSeen[hpHead] = hp;
         hpHead = (hpHead + 1) % hpAt.length;
      }

      long lost = 0L;
      for (int k = 1; k < hpAt.length; k++) {
         int i = (hpHead - 1 - k + hpAt.length) % hpAt.length;
         int j = (i + 1) % hpAt.length;
         if (hpAt[i] == 0L || now - hpAt[i] > DMG_WINDOW_MS) {
            break;
         }

         lost += Math.max(0L, hpSeen[i] - hpSeen[j]);
      }

      return lost;
   }

   /** Close enough to fire without the stock walk: within the skill's reach, as doFire measures it (dx - 20). */
   private static boolean inReach(Char me, Mob mob) {
      Skill s = me.myskill;
      int dx = s != null ? Math.max(24, s.dx - 20) : 24;
      int dy = s != null ? Math.max(24, s.dy) : 24;
      if (quick && teleporting() && !teleInZone) {
         return false; // first teleport in this zone before a packet attack: the server must know where we stand
      }

      return Math.abs(me.cx - mob.x) <= dx && Math.abs(me.cy - mob.y) <= dy
         // farmquick: mobs only wander on the client (no mob move message; a miss snaps them back to xFirst), so
         // standing at the spawn point is in reach too, instead of a new teleport every time the mob steps away
         || quick && teleInZone && Math.abs(me.cx - mob.xFirst) <= dx && Math.abs(me.cy - mob.yFirst) <= dy;
   }

   /**
    * GameScr.isMeCanAttackMob without its char lookup by mob index: findCharInMap(mob.mobId) takes a player whose
    * char id equals the mob's index for the mob, so one player with a small id hides a mob for good (Đảo Balê, Vũ trụ
    * 15, 2026-10-24: mob 5 never attacked, 1 spawn in 7). The stock fire refuses such a mob too; only farmquick sends
    * its own packet, so only farmquick uses this.
    */
   private static boolean canAttack(Mob m) {
      if (!quick) {
         return GameScr.isMeCanAttackMob(m);
      }

      Char me = Char.myCharz();
      return me.cTypePk == 5 || !me.isAttacPlayerStatus() && (me.mobMe == null || !m.equals(me.mobMe));
   }

   private static boolean acceptable(Vector views, int mobId, FarmPlanner.Params p) {
      for (int i = 0; i < views.size(); i++) {
         FarmPlanner.MobView m = (FarmPlanner.MobView)views.elementAt(i);
         if (m.id == mobId) {
            return m.alive && (contest || !m.contested) && FarmPlanner.eligible(m, p);
         }
      }

      return false;
   }

   private static String pauseReason(Char me) {
      if (TaiptMod.isMeDead()) return "chết";
      if (Char.isLoadingMap) return "đang tải map";
      if (GameScr.gI().mobCapcha != null) return "captcha";
      if (me.cStamina <= 0) return "hết thể lực";
      if (GameScr.isAutoPlaySuspended) return "bị tấn công";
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
      p.radius = TaiptMod.tanSatRange;
      p.centerX = TaiptMod.tanSatCenterX;
      p.centerY = TaiptMod.tanSatCenterY;
      p.survive = survive;
      p.teleport = teleporting();
      p.tagMode = tagMode;
      // our hit reaches the server after the cast animation (game speed) and the round trip, both measured
      p.landLeadMs = leadMs() + (teleporting() ? Math.max(0L, teleGapMs - (System.currentTimeMillis() - lastTeleport)) : 0L);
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
         targetId = -1;
         teleInZone = false;
      }

      Char mc = Char.myCharz();
      long exp = mc.cPower + mc.cTiemNang;
      if (lastExpSeen >= 0L && exp > lastExpSeen) {
         ZoneHop.gained(exp - lastExpSeen);
         if (TRACE) trace(now, "EXP +" + (exp - lastExpSeen) + " fireAgo=" + (expFireAt > 0L ? now - expFireAt : -1L) + " sentAgo="
            + (sentAt > 0L ? now - sentAt : -1L) + " mob=" + expFireTarget);
         if (expFireAt > 0L && now - expFireAt <= LAND_MS) {
            landed++;
            if (sentAt >= expFireAt) {
               add(rttSamples, rttCount++, now - sentAt);
            }

            Track et = (Track)tracks.get(new Integer(expFireTarget));
            if (et != null) {
               et.landedAt = now;
               et.blockedUntil = -1L; // our hits reach it after all (the server lagged on them)
               et.firesNoDamage = 0;
               if (!et.tagged) {
                  et.tagged = true;
                  tags++;
                  ZoneHop.tagged();
               }
            }

            expFireAt = -1L;
         } else {
            expOrphan++;
         }
      }

      lastExpSeen = exp;
      if (expFireAt > 0L && now - expFireAt > LAND_MS) {
         countWasted();
      }

      if (mc.hasSendAttack && !sentSeen && expFireAt > 0L) {
         sentAt = now; // the attack packet of the cast went out on this frame
         if (TRACE) trace(now, "SENT mob=" + expFireTarget);
         add(castSamples, castCount++, now - expFireAt);
      }

      sentSeen = mc.hasSendAttack;

      Skill sk = mc.myskill;
      if (sk != null && sk.lastTimeUseThisSkill != lastFireSeen) {
         lastFireSeen = sk.lastTimeUseThisSkill;
         fires++;
         if (expFireAt > 0L) {
            countWasted(); // the next cast came before any exp for the previous one
         }

         expFireAt = now;
         expFireTarget = mc.mobFocus != null ? mc.mobFocus.mobId : -1;
         if (TRACE) trace(now, "FIRE mob=" + expFireTarget + " skill=" + sk.template.id + " hp="
            + (mc.mobFocus != null ? mc.mobFocus.hp + "/" + mc.mobFocus.maxHp : "-"));
         if (quickSentAt > 0L) {
            // farmquick: the packet left when the skill was stamped, with no cast animation before it
            expFireAt = quickSentAt;
            sentAt = quickSentAt;
            if (TRACE) trace(now, "SENT mob=" + expFireTarget);
            add(castSamples, castCount++, 0L);
            quickSentAt = -1L;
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
         lastFireTarget = Char.myCharz().mobFocus != null ? Char.myCharz().mobFocus.mobId : -1;
         Track ft = (Track)tracks.get(new Integer(lastFireTarget));
         if (ft != null) {
            ft.clicksNoFire = 0;
            Mob fm = findMob(lastFireTarget);
            if (fm != null && ++ft.firesNoDamage > NO_DAMAGE_FIRES && fm.hp >= ft.hpAtFirstFire) {
               // we keep hitting it and its HP never moves (out of the server's reach, immune): leave it
               ft.blockedUntil = now + UNREACHABLE_MS;
               ft.firesNoDamage = 0;
               if (lastFireTarget == targetId) {
                  targetId = -1;
               }
            } else if (fm != null && ft.firesNoDamage == 1) {
               ft.hpAtFirstFire = fm.hp;
            }
         }
      }

      for (int i = 0; i < GameScr.vMob.size(); i++) {
         Mob m = (Mob)GameScr.vMob.elementAt(i);
         Integer key = new Integer(m.mobId);
         Track t = (Track)tracks.get(key);
         if (t == null) {
            t = new Track();
            t.alive = alive(m);
            t.lastHp = m.hp;
            tracks.put(key, t);
            continue;
         }

         boolean nowAlive = alive(m);
         pinChocolate(m, t);
         if (nowAlive && !m.isMobMe) {
            ZoneHop.mobAlive(now);
         }

         if (TRACE && t.lastHp != m.hp) {
            trace(now, "HP mob=" + m.mobId + " " + t.lastHp + "->" + m.hp + "/" + m.maxHp);
         }

         if (t.alive && !nowAlive) {
            t.diedAt = now;
            if (TRACE) trace(now, "DIE mob=" + m.mobId);
            ZoneHop.died(t.tagged || t.aliveAt > 0L && now - t.aliveAt > leadMs());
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
            ZoneHop.spawned();
            t.hitByUs = false;
            t.tagged = false;
            t.otherWindowAt = -1L;
            t.aliveAt = now;
            t.castAt = false;
            t.firesNoDamage = 0; // casts at the last spawn that others killed first are no sign of an immune mob
            if (fast) {
               decideNow = true;
            }

            if (t.diedAt > 0L) {
               add(respawnSamples, respawnCount++, now - t.diedAt);
            }
         }

         if (nowAlive && t.lastHp > 0L && m.hp < t.lastHp) {
            long d = t.lastHp - m.hp;
            t.firesNoDamage = 0;
            if (m.mobId == lastFireTarget && now - lastFireAt < 1500L) {
               add(dmgSamples, dmgCount++, d); // the first drop after our own cast is our hit
               dmgTotal += d;
               t.hitByUs = true;
               lastFireTarget = -1;
            } else {
               if (m.mobId != targetId) {
                  t.otherHitAt = now;
               }

               if (t.otherWindowAt < 0L || now - t.otherWindowAt > RATE_WINDOW_MS) {
                  t.otherWindowAt = now;
                  t.otherWindowDmg = 0L;
               }

               t.otherWindowDmg += d;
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

   /** No target although the game has live mobs: why each of them was left out. */
   private static void traceNoPick(Vector views, long now) {
      StringBuffer b = new StringBuffer();
      for (int i = 0; i < GameScr.vMob.size(); i++) {
         Mob m = (Mob)GameScr.vMob.elementAt(i);
         if (!alive(m)) {
            continue;
         }

         Track t = (Track)tracks.get(new Integer(m.mobId));
         String why = m.isMobMe ? "mine" : !canAttack(m) ? "noattack"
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

   /** A new pick: the live mobs farmsurvive judged as dying before our hit lands, and whether the pick is one. */
   private static void traceSurvive(Vector views, Char me, int id, FarmPlanner.Params p, long now) {
      StringBuffer b = new StringBuffer();
      for (int i = 0; i < views.size(); i++) {
         FarmPlanner.MobView m = (FarmPlanner.MobView)views.elementAt(i);
         if (m.alive && m.hp > 0L && FarmPlanner.diesFirst(m, me.cx, me.cy, p)) {
            b.append(' ').append(m.id).append(m.id == id ? "*" : "").append(':').append(m.lifeMs);
         }
      }

      if (b.length() > 0) trace(now, "SURV pick=" + id + " lead=" + p.landLeadMs + " dying" + b);
   }

   private static void trace(long now, String s) {
      System.out.println("[ftrace] " + now + " " + s);
   }

   private static boolean wantedMob(Mob m) {
      if (mobFilter.length == 0) {
         return true;
      }

      for (int i = 0; i < mobFilter.length; i++) {
         if (mobFilter[i] == m.templateId) return true;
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

   /** A boss (named non-player char that is not a pet) in the zone, or null. */
   private static String bossInZone() {
      for (int i = 0; i < GameScr.vCharInMap.size(); i++) {
         Char c = (Char)GameScr.vCharInMap.elementAt(i);
         if (c != null && c.charID <= 0 && !c.isPet && !c.isMiniPet && c.cName != null && c.cName.trim().length() > 0
            && c.cName.charAt(0) != '$' && c.cName.charAt(0) != '#' && !c.cName.startsWith("Đệ tử")) {
            return c.cName.trim();
         }
      }

      return null;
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
         if (m.isMobMe || !canAttack(m)) {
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
            // touch mode: a mob others are hitting still counts once we land a hit, so it is not left to them
            mv.contested = !contest && !tagMode && t.otherHitAt > 0L && now - t.otherHitAt < CONTESTED_MS;
            mv.tagged = t.tagged;
            if (!mv.alive && t.diedAt > 0L && respawn > 0L) {
               mv.respawnAt = t.diedAt + respawn;
            }

            if (mv.alive && t.otherWindowAt > 0L && now - t.otherWindowAt <= RATE_WINDOW_MS && t.otherWindowDmg > 0L) {
               // HP left / other players' damage per ms: when they will have killed it without us
               mv.lifeMs = m.hp * Math.max(300L, now - t.otherWindowAt) / t.otherWindowDmg;
            }
         }

         v.addElement(mv);
      }

      mobCounts = GameScr.vMob.size() + "/" + v.size() + "/" + blocked + "/" + atExit;
      return v;
   }

   static boolean nearWaypoint(int x, int y) {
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
         if (prepos && next.respawnAt - now <= PREPOS_LEAD_MS && Math.abs(me.cx - s[0]) > 24
            && now - lastTeleport >= teleGapMs) {
            teleportTo(me, s[0], s[1], now); // be there when it comes back: the first hit decides who gets it
         }
      } else if (Math.abs(me.cx - s[0]) > 24 && me.currentMovePoint == null) {
         me.currentMovePoint = new MovePoint(s[0], s[1]);
      }

      state = "wait:" + next.id;
   }

   /** Stands still at the point farthest from every mob of the zone, attacking nothing. */
   private static void rest(Char me, long now, long hpPct) {
      me.mobFocus = null;
      GameScr.gI().auto = 0; // the stock auto-fire would focus the nearest mob again
      targetId = -1;
      Vector views = views(now);
      Vector cand = new Vector();
      for (int i = 0; i < views.size(); i++) {
         FarmPlanner.MobView m = (FarmPlanner.MobView)views.elementAt(i);
         for (int k = 0; k < REST_OFFSETS_PX.length; k++) {
            for (int side = -1; side <= 1; side += 2) {
               int x = m.x + side * REST_OFFSETS_PX[k];
               if (x > 24 && x < TileMap.pxw - 24 && !nearWaypoint(x, m.y)) {
                  cand.addElement(new int[] {x, m.y});
               }
            }
         }
      }

      int[][] c = new int[cand.size()][];
      cand.copyInto(c);
      int[] p = FarmPlanner.restPoint(views, c);
      state = "rest:" + hpPct + "%";
      if (p == null || Math.abs(me.cx - p[0]) <= 24) {
         me.currentMovePoint = null;
         return;
      }

      if (teleporting()) {
         if (now - lastTeleport >= teleGapMs) {
            teleportTo(me, p[0], p[1], now);
         }
      } else if (me.currentMovePoint == null) {
         me.currentMovePoint = new MovePoint(p[0], p[1]);
      }
   }

   /** Own (or free) drops near us are picked before the next mob; one item at a time, a few tries each. */
   private static boolean pickUp(Char me, long now) {
      if (pickItemId >= 0) {
         ItemMap it = findItem(pickItemId);
         if (it == null) {
            picks++;
            pickItemId = -1;
         } else if (pickTries >= PICK_TRIES || now - pickStartedAt >= PICK_GIVE_UP_MS) {
            pickSkipped.put(new Integer(pickItemId), Boolean.TRUE);
            pickItemId = -1;
         } else {
            if (Math.abs(me.cx - it.x) <= 40 && Math.abs(me.cy - it.y) < 40) {
               if (now - pickAt >= PICK_RETRY_MS) {
                  Service.gI().pickItem(it.itemMapID);
                  pickAt = now;
                  pickTries++;
               }
            } else if (teleporting()) {
               me.currentMovePoint = null;
               if (now - lastTeleport >= teleGapMs) {
                  teleportTo(me, it.x, it.y, now);
               }
            } else if (me.currentMovePoint == null) {
               me.currentMovePoint = new MovePoint(it.x, it.y);
            }

            state = "pick:" + it.itemMapID;
            return true;
         }
      }

      if (targetId >= 0 && findMob(targetId) != null && alive(findMob(targetId)) || !bagHasRoom(me)) {
         return false; // finish the current mob first; never pick with a full bag
      }

      if (pickSkippedMap != TileMap.mapID || pickSkipped.size() > 200) {
         pickSkippedMap = TileMap.mapID;
         pickSkipped.clear();
      }

      for (int i = 0; i < GameScr.vItemMap.size(); i++) {
         ItemMap it = (ItemMap)GameScr.vItemMap.elementAt(i);
         if ((it.playerId == me.charID || it.playerId == -1) && !pickSkipped.containsKey(new Integer(it.itemMapID))
            && Math.abs(me.cx - it.x) <= PICK_REACH_PX
            && Math.abs(me.cy - it.y) <= PICK_REACH_PX && !nearWaypoint(it.x, it.y)) {
            pickItemId = it.itemMapID;
            pickTries = 0;
            pickAt = 0L;
            pickStartedAt = now;
            return true;
         }
      }

      return false;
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
   private static Skill chooseSkill(Char me, Mob mob, long now) {
      int[] want = me.cgender >= 0 && me.cgender < planetSkills.length ? planetSkills[me.cgender] : new int[0];
      boolean anyLearned = false;
      Skill waitFor = null;
      for (int w = 0; w < want.length; w++) {
         Skill s = findSkill(me, want[w]);
         if (s == null) {
            continue;
         }

         anyLearned = true;
         if (ready(me, s, now)) {
            return s;
         }

         if (s.template.type == 1 && me.cMP >= manaCost(me, s) && (waitFor == null || s == me.myskill)) {
            waitFor = s;
         }
      }

      return waitFor != null ? waitFor : bestSkill(me, mob);
   }

   /** Teleport mode: TDLT active and the option on; then the engine never walks. */
   private static boolean teleporting() {
      return teleport && GameScr.canAutoPlay && !GameScr.isAutoPlaySuspended;
   }

   private static void teleportTo(Char me, int x, int y, long now) {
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
      me.mobFocus = mob;
      if (s.template.isUseAlone()) {
         GameScr.gI().doUseSkillNotFocus(s);
      } else {
         GameScr.gI().doUseSkill(s, true);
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

   /** Ready to use now: learned, not greyed out, enough KI, cooled down, not blocked after a failed cast. */
   private static boolean ready(Char me, Skill s, long now) {
      Long blocked = (Long)castBlockedUntil.get(new Integer(s.template.id));
      return !s.paintCanNotUseSkill && me.cMP >= manaCost(me, s) && now - s.lastTimeUseThisSkill >= s.coolDown
         && (blocked == null || blocked.longValue() <= now);
   }

   /** The character's skill with this template id: learned combat skills, then the shortcut bar. */
   private static Skill findSkill(Char me, int templateId) {
      for (int i = 0; i < me.vSkillFight.size(); i++) {
         Skill s = (Skill)me.vSkillFight.elementAt(i);
         if (s != null && s.template.id == templateId) return s;
      }

      for (int i = 0; i < GameScr.keySkill.length; i++) {
         Skill s = GameScr.keySkill[i];
         if (s != null && s.template.id == templateId) return s;
      }

      return null;
   }

   /** A ready freeze skill for a target in reach that is not stopped yet, or null. */
   private static Skill freezeSkill(Char me, Mob mob, long now) {
      if (mob.isFreez || mob.blindEff || mob.sleepEff || mob.holdEffID != 0 || mob.changBody || !inReach(me, mob)) {
         return null;
      }

      for (int f = 0; f < FREEZE_SKILLS.length; f++) {
         Skill s = findSkill(me, FREEZE_SKILLS[f]);
         if (s != null && ready(me, s, now)) {
            return s;
         }
      }

      return null;
   }

   private static Skill bestSkill(Char me, Mob mob) {
      Skill best = null;
      double bestRate = -1.0;
      boolean lowHp = me.cHPFull > 0L && me.cHP * 100L / me.cHPFull < 30L;
      for (int i = 0; i < GameScr.keySkill.length; i++) {
         Skill s = GameScr.keySkill[i];
         if (s == null || s.template.type != 1 || s.paintCanNotUseSkill) {
            continue;
         }

         int id = s.template.id;
         if (id == 7 || id == 10 || id == 11 || id == 14 || id == 23 || id == 9 && lowHp) {
            continue;
         }

         if (me.cMP < manaCost(me, s)) {
            continue;
         }

         double rate = Math.max(1, (int)s.damage) / (double)Math.max(400, s.coolDown);
         if (rate > bestRate) {
            bestRate = rate;
            best = s;
         }
      }

      Skill cur = me.myskill;
      if (best != null && cur != null && cur != best && cur.template.type == 1 && me.cMP >= 2L * manaCost(me, cur)
         && Math.max(1, (int)cur.damage) / (double)Math.max(400, cur.coolDown) >= 0.7 * bestRate) {
         return cur; // close enough: not worth a skill-select packet and a stop of the auto-fire
      }

      return best;
   }

   private static boolean lowPercent(long v, long full) {
      return full > 0L && v * 100L / full <= 20L;
   }

   private static long manaCost(Char me, Skill s) {
      if (s.template.manaUseType == 2) return 1L;
      if (s.template.manaUseType == 1) return s.manaUse * me.cMPFull / 100L;
      return s.manaUse;
   }

   private static boolean bagHasRoom(Char me) {
      if (me.arrItemBag == null) return false;
      for (int i = 0; i < me.arrItemBag.length; i++) {
         if (me.arrItemBag[i] == null) return true;
      }

      return false;
   }

   /**
    * A MOB_HP for a mob that already died gives it HP 1 and the hurt status (setInjure), so it looks alive with 1 HP
    * until the next respawn; the server ignores hits on it (lượt 73: 14 of 17 blocked mobs, 51 false respawns).
    */
   private static boolean alive(Mob m) {
      return m.status != 0 && m.status != 1 && m.hp > 0L && !(m.hp == 1L && m.maxHp > 1L);
   }

   private static Mob findMob(int id) {
      for (int i = 0; i < GameScr.vMob.size(); i++) {
         Mob m = (Mob)GameScr.vMob.elementAt(i);
         if (m.mobId == id) return m;
      }

      return null;
   }

   private static ItemMap findItem(int id) {
      for (int i = 0; i < GameScr.vItemMap.size(); i++) {
         ItemMap it = (ItemMap)GameScr.vItemMap.elementAt(i);
         if (it.itemMapID == id) return it;
      }

      return null;
   }

   private static void add(long[] ring, int index, long v) {
      ring[index % ring.length] = v;
   }

   private static long median(long[] ring, int count) {
      int n = Math.min(count, ring.length);
      if (n == 0) return -1L;
      long[] c = new long[n];
      System.arraycopy(ring, 0, c, 0, n);
      java.util.Arrays.sort(c);
      return c[n / 2];
   }

   public static final String[] KEYS = {"farm", "farmtele", "farmsuper", "farmzone", "farmhop", "farmcontest", "farmfreeze", "farmfast",
      "farmsurvive", "farmprepos", "farmtag", "farmquick", "farmtelegap", "farmmobs",
      "farmskill0", "farmskill1", "farmskill2"};

   public static String get(String key) {
      if (key.startsWith("farmskill")) return Values.ids(planetSkills[key.charAt(9) - '0']);
      if (key.equals("farmcontest")) return Values.bool(contest);
      if (key.equals("farmfreeze")) return Values.bool(freeze);
      if (key.equals("farmhop")) return Values.bool(hopZone);
      if (key.equals("farmfast")) return Values.bool(fast);
      if (key.equals("farmsurvive")) return Values.bool(survive);
      if (key.equals("farmprepos")) return Values.bool(prepos);
      if (key.equals("farmtag")) return Values.bool(tagMode);
      if (key.equals("farmquick")) return Values.bool(quick);
      if (key.equals("farmtelegap")) return String.valueOf(teleGapMs);
      if (key.equals("farmmobs")) return Values.ids(mobFilter);
      if (key.equals("farm")) return Values.bool(enabled);
      if (key.equals("farmtele")) return Values.bool(teleport);
      if (key.equals("farmsuper")) return Values.bool(attackSuper);
      return Values.bool(pickZone);
   }

   public static String set(String key, String value) {
      if (key.equals("farmtelegap")) {
         teleGapMs = Values.clamp(value, 200, 2000);
         return "ok";
      }

      if (key.equals("farmmobs")) {
         mobFilter = Values.parseIds(value);
         targetId = -1;
         return "ok";
      }

      if (key.startsWith("farmskill")) {
         planetSkills[key.charAt(9) - '0'] = Values.parseIds(value);
         return "ok";
      }

      boolean on = Values.on(value);
      if (key.equals("farmcontest")) {
         contest = on;
      } else if (key.equals("farmfreeze")) {
         freeze = on;
      } else if (key.equals("farmhop")) {
         hopZone = on;
      } else if (key.equals("farmfast")) {
         fast = on;
      } else if (key.equals("farmsurvive")) {
         survive = on;
      } else if (key.equals("farmprepos")) {
         prepos = on;
      } else if (key.equals("farmtag")) {
         tagMode = on;
      } else if (key.equals("farmquick")) {
         quick = on;
      } else if (key.equals("farm")) {
         setEnabled(on);
      } else if (key.equals("farmtele")) {
         teleport = on;
      } else if (key.equals("farmsuper")) {
         attackSuper = on;
      } else {
         pickZone = on;
      }

      return "ok";
   }

   /** Whether the farm engine runs: the other attack features stand back while it does. */
   public static boolean running() {
      return enabled;
   }
}
