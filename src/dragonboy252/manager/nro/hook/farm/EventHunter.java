package nro.hook.farm;

import java.util.Hashtable;
import java.util.Vector;
import nro.hook.combat.CombatCore;
import nro.hook.combat.KillShot;
import nro.hook.combat.CombatTrace;
import nro.hook.combat.TimeBudget;
import nro.hook.core.Body;
import nro.hook.core.Travel;
import nro.hook.core.Values;
import nro.hook.core.MapChange;
import nro.hook.core.ZoneCore;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.model.Skill;
import nro.net.Service;
import nro.screen.GameScr;

/**
 * Săn boss sự kiện Halloween (docs/control-manager/research/event-halloween.md): goes through the maps where the
 * chosen creatures live, zone by zone, attacks one until it dies, picks what it leaves and moves on.
 * - The creatures are server bosses: charID < 0, cTypePk 5, named "Bí ma 47", "Ma trơi 41"... Players wearing their
 *   disguise are never targets (positive id).
 * - Every hit takes a fixed amount of HP whatever the damage, so the skill is the fastest attack skill we can afford.
 * - Without TDLT: the stock sticky fire on charFocus (the double tap) and the stock walk, as a player, with Tàn sát's
 *   climb over a wall the walk stops at. With TDLT, as Tàn sát: always teleport onto it (one jump, any distance) and send
 *   the stock attack packet as soon as the skill is cooled down (no animation).
 * - A Zombie blows itself up when it dies: the zone is left at once (the stock "any zone" request).
 * - Zone changes through ZoneCore (one request, 5 s apart, as a player); trips through Travel under a Body trip claim.
 * While on, the farm engine, auto attack and the stock TDLT loop stand back. Game thread only.
 */
public final class EventHunter {
   /**
    * In-game name prefixes (the game's spelling, not the post's), the maps they were seen on, the lowest zone, and
    * whether they only reward with a Túi Đựng Ngọc in the bag (the admin's post: Ma Trơi, Dơi Nhí).
    */
   static final String[] NAMES = {"Bí ma", "Ma trơi", "Zombie", "Dơi nhí"};
   static final int[][] MAPS = {{37, 29, 33}, {99, 100, 84}, {37, 29, 42}, {7, 14, 0, 42}};
   static final int[] MIN_ZONE = {0, 0, 2, 0};
   static final boolean[] NEEDS_BAG = {false, true, false, true};
   /** Blows itself up when it dies (the user): leave its zone at once. */
   static final boolean[] EXPLODES = {false, false, true, false};
   public static final String[] KEYS = {"evhunt", "evbima", "evmatroi", "evzombie", "evdoinhi"};

   /** Zones of one map tried before the next map, so a 50-zone map does not starve the others. */
   static final int ZONES_PER_MAP = 15;
   private static final long LIST_WAIT_MS = 3000L;
   /** After entering a zone: the chars arrive with the zone, this only lets the map settle. */
   private static final long SETTLE_MS = 1500L;
   private static final long ARM_MS = 1000L;
   /** A target present this long without one of our casts: select the skill again, walk to it. */
   private static final long STALL_MS = 6000L;
   private static final int STALL_GIVE_UP = 3;
   private static final long SKIP_MS = 120000L;
   /** Picks this long after a kill are the kill's (Lịch sử nhặt source). */
   private static final long LOOT_MS = 30000L;

   private static boolean enabled;
   /** Zombie by default: it drops disguises and permanent pets; Bí ma's candy also drops from plain mobs. */
   private static final boolean[] want = {false, false, true, false};

   private static String state = "";
   /** Where the hunter's time goes since it was switched on (event.t.*), and the last BUDGET trace line. */
   private static final TimeBudget budget = new TimeBudget();
   private static long budgetMarkAt;
   private static String budgetVariant = "";
   private static Char target;
   private static int targetType = -1;
   private static long castSeen, castSeenAt, selectAt, hpSeen;
   /**
    * Server resets (Char.setResetPoint: it refused our teleport) since the target's HP last went down; a boss where
    * we cannot follow (image: over the sea) is left after RESET_GIVE_UP instead of a teleport-reset loop.
    */
   private static int resets;
   private static boolean inReset;
   private static long resetAt;
   private static final int RESET_GIVE_UP = 3;
   private static final long RESET_BACKOFF_MS = 2000L;
   private static final boolean TRACE = "true".equals(System.getProperty("nro.farmtrace"));
   private static int stalls;
   /** Variant ks: who takes the target's HP, and since when the hit the gate allows has been held (-1 none). */
   private static final nro.hook.combat.HitRates rates = new nro.hook.combat.HitRates();
   private static long heldSince = -1L;
   /**
    * Variant ks2: the target's final window (KillShot.finalWindow) was entered, and the HP drops ours and the others'
    * when it was; bench: the drops in final windows that were ours and the others'.
    */
   private static boolean inFinal;
   private static int finalOwnAt, finalOtherAt, finalOwn, finalOther;
   private static final Hashtable skipped = new Hashtable();
   private static final int[] kills = new int[NAMES.length];
   /**
    * Bench counters since the start: creatures found (a new target), zones entered while scanning, kills whose last
    * HP drop was our hit (HitRates: these creatures give no exp, our hit is the first drop within DROP_LAND_MS of our
    * packet), picks confirmed in a kill's loot window; the last target found and the attack packet seen last.
    */
   private static int found, zonesSeen, lastHits, drops;
   private static int foundId;
   private static long packetSeen = -1L;
   private static long startedAt;
   private static int lootType = -1;
   private static long lootUntil;
   /**
    * A creature that blows up and whose last hit was ours: its drop is ours (drops belong to the last hit), so the zone
    * is left only once it is picked (run E2: 0 picks, the escape left at once). The window opens at the kill; the drop
    * item comes within ITEM_WAIT_MS, it is picked within PICK_WINDOW_MS, our HP going down ends it at once.
    */
   static final long ITEM_WAIT_MS = 1000L;
   static final long PICK_WINDOW_MS = 4000L;
   /** How far from us an item of ours counts as the kill's drop: as far as the hunter's pick reaches (PICK). */
   private static final int LOOT_PX = 120;
   /**
    * The hunter's picks (PickCore): own and free drops within LOOT_PX, every item but "Item auto bỏ qua không nhặt"
    * (the event loot is the point, FEATURES.md 2.14), a jump to one under TDLT as Tàn sát does.
    */
   static final nro.hook.core.PickCore.Spec PICK = new nro.hook.core.PickCore.Spec("evhunt", LOOT_PX, false, false, true);
   static final int AK_WAIT = 0;
   static final int AK_PICK = 1;
   static final int AK_LEAVE = 2;
   private static long ownLootAt = -1L;
   private static int ownLootX, ownLootMap, ownLootZone;
   private static long ownLootHp;
   private static final Hashtable ownSeenIds = new Hashtable();
   /** Bench: items of ours seen on the ground in such a window (0 with kills: the reward went straight to the bag). */
   private static int ownSeen;
   /** The bag when the last kill happened, and what we picked since: what else came, the boss gave straight to the bag. */
   private static Hashtable bagAtKill;
   private static final Hashtable pickedSinceKill = new Hashtable();
   /** Dead this long without the server reviving us: the dead menu's free "Về nhà", then the trip back. */
   private static final long HOME_AFTER_DEAD_MS = 45000L;
   private static final long HOME_RETRY_MS = 30000L;
   private static long deadSince, homeAskedAt;

   /** -1 until the first scan: then a start that differs by character, so several accounts spread over the maps. */
   private static int mapIndex = -1;
   private static int scanMap = -1;
   private static int scanZone = -1;
   private static long zoneAt;
   private static long listAskedAt;
   private static int[] listSeen;
   private static final Hashtable visited = new Hashtable();
   /** map id -> Vector of zones a target was last seen in, newest first. */
   private static final Hashtable hot = new Hashtable();
   private static int travelMap = -1;
   /**
    * Variant hf: what the hunter saw of each zone, kept across maps and rounds (the round's visited list is cleared on
    * every map change, so the list order scanned the same first ZONES_PER_MAP zones again and again): map << 8 | zone
    * -> long[] {looked (no creature, or one found), seen alive, died}, -1 never. The respawn estimate is the shortest
    * gap from a death to a creature found in that zone after we came back (an upper bound, -1 none yet).
    */
   private static final Hashtable zoneMem = new Hashtable();
   private static long respawnMs = -1L;
   private static long zoneArrivedAt;
   static final int LOOKED = 0;
   static final int SEEN = 1;
   static final int DIED = 2;
   /** A zone looked at this recently with nothing in it is not looked at again (hf). */
   static final long RECHECK_MS = 60000L;
   /** A creature seen alive this recently, not seen dead since, is gone back to first (hf). */
   static final long SEEN_MS = 60000L;

   private EventHunter() {
   }

   public static boolean running() {
      return enabled;
   }

   /**
    * The hunter's claim on the body while it runs (Body.EVENT): Tàn sát, akb, ak and Auto nhặt stand aside. Taken by
    * HomeHeal or another trip (not its own travel, "event"), it lets go of its target, the stock fire and the walk.
    */
   static {
      Body.claim("evhunt", Body.EVENT, new Body.Owner() {
         public boolean wants() {
            return enabled;
         }

         public void onPreempt(String by) {
            if (!by.equals("event")) {
               ownLootAt = -1L; // HomeHeal or a trip: no loot window left to leave from afterwards
            }

            if (!by.equals("event") && target != null) {
               drop();
               Char.myCharz().currentMovePoint = null;
            }
         }
      });
   }

   /**
    * The creature type of a char, or -1: a server boss (negative id, attackable by all) whose name starts with one of
    * the names (case-insensitive).
    */
   public static int typeOf(String name, int charId, int typePk) {
      if (name == null || charId >= 0 || typePk != 5) return -1;
      String n = name.toLowerCase();
      for (int i = 0; i < NAMES.length; i++) {
         if (n.startsWith(NAMES[i].toLowerCase())) return i;
      }

      return -1;
   }

   /**
    * The next zone to look in: zones a target was seen in first (newest first), then the list order; never the
    * current one, a visited one, a full one or one below minZone. -1 when none is left.
    */
   static int nextZone(int[] zones, int[] num, int[] max, int here, Vector hotZones, Hashtable done, int minZone) {
      if (zones == null) return -1;
      for (int i = 0; hotZones != null && i < hotZones.size(); i++) {
         int z = ((Integer)hotZones.elementAt(i)).intValue();
         for (int j = 0; j < zones.length; j++) {
            if (zones[j] == z && usable(zones, num, max, j, here, done, minZone)) return z;
         }
      }

      for (int j = 0; j < zones.length; j++) {
         if (usable(zones, num, max, j, here, done, minZone)) return zones[j];
      }

      return -1;
   }

   private static boolean usable(int[] zones, int[] num, int[] max, int j, int here, Hashtable done, int minZone) {
      int z = zones[j];
      boolean full = num != null && max != null && j < num.length && j < max.length && max[j] > 0 && num[j] >= max[j];
      return z != here && z >= minZone && !full && !done.containsKey(new Integer(z));
   }

   public static void tick() {
      if (!enabled) {
         return;
      }

      long now = System.currentTimeMillis();
      hunt(now);
      budget.step(now, bucket(now));
      if (CombatTrace.on() && (now - budgetMarkAt >= 30000L || !CombatCore.variant().equals(budgetVariant))) {
         budgetMarkAt = now;
         budgetVariant = CombatCore.variant();
         CombatTrace.mark("BUDGET", now, "evhunt," + budget.line());
      }
   }

   /**
    * This frame's TimeBudget bucket: a trip that is not its own travel PREEMPTED, else from the state; an attack from
    * the live reach and gate (ATTACK_READY, COOLDOWN_WAIT, TRAVEL out of reach).
    */
   private static int bucket(long now) {
      if (Body.busyAt(Body.TRIP) && !Body.ownerAt(Body.TRIP).equals("event") || Body.attackOwnerAbove(Body.EVENT)) {
         return Body.ownerAt(Body.TRIP).equals(nro.hook.supply.Recover.WHO) ? TimeBudget.RECOVER : TimeBudget.PREEMPTED;
      }

      int b = TimeBudget.of(state);
      if (b != TimeBudget.ATTACK_READY) {
         return b;
      }

      Char me = Char.myCharz();
      Skill s = me.myskill;
      if (target == null || s == null) {
         return TimeBudget.STALL;
      }

      if (!inReach(me, target, s)) {
         return TimeBudget.TRAVEL;
      }

      return CombatCore.ready(s, now) ? TimeBudget.ATTACK_READY : TimeBudget.COOLDOWN_WAIT;
   }

   private static void hunt(long now) {
      settleLoot(now);
      if (TaiptMod.isMeDead()) {
         if (deadSince == 0L) deadSince = now;
         target = null;
         ownLootAt = -1L;
         state = "wait:chết";
         if (now - deadSince >= HOME_AFTER_DEAD_MS && now - homeAskedAt >= HOME_RETRY_MS) {
            Service.gI().returnTownFromDead(); // the dead menu's free "Về nhà"; never the gem revive
            homeAskedAt = now;
         }

         return;
      }

      deadSince = 0L;
      // run E1: 5.3 min still in the zone scan, no -7 (the stock client sends no move while ischangingMap holds)
      MapChange.guard(now, "event");
      if (Char.isLoadingMap) {
         state = "wait:đổi map";
         return;
      }

      if (Body.busyAt(Body.TRIP) && !Body.ownerAt(Body.TRIP).equals("event")) {
         String trip = Body.ownerAt(Body.TRIP);
         state = trip.equals(nro.hook.supply.Recover.WHO) ? nro.hook.supply.Recover.state() : "wait:" + trip;
         return;
      }

      Char me = Char.myCharz();
      checkBag(now);
      if (travelMap >= 0) {
         travel(now);
         return;
      }

      if (target != null) {
         follow(me, now);
         if (target != null) return;
      }

      if (ownLootAt >= 0L && ownLoot(me, now)) {
         return;
      }

      if (ZoneCore.busy()) {
         state = "zone:" + ZoneCore.state(); // a zone change (the scan, or leaving a Zombie that blows up) owns us
         return;
      }

      if (FarmEngine.pick(PICK, me, now, false)) {
         state = "pick";
         return;
      }

      Char c = find(me, now);
      if (c != null) {
         start(me, c, now);
         return;
      }

      scan(me, now);
   }

   /**
    * After our last hit on a creature that blows up: wait for its drop, pick ours, then leave the zone (afterKill).
    * @return whether the window still owns this frame
    */
   private static boolean ownLoot(Char me, long now) {
      if (TileMap.mapID != ownLootMap || TileMap.zoneID != ownLootZone) {
         ownLootAt = -1L; // died, went home, a trip: the zone is already left
         return false;
      }

      boolean own = false;
      for (int i = 0; i < GameScr.vItemMap.size(); i++) {
         nro.model.ItemMap it = (nro.model.ItemMap)GameScr.vItemMap.elementAt(i);
         if (it.playerId != me.charID || Math.abs(it.x - me.cx) > LOOT_PX || Math.abs(it.y - me.cy) > LOOT_PX) continue;
         own = true;
         Integer k = new Integer(it.itemMapID);
         if (!ownSeenIds.containsKey(k)) {
            ownSeenIds.put(k, Boolean.TRUE);
            ownSeen++;
         }
      }

      boolean picking = own && FarmEngine.pick(PICK, me, now, false);
      int a = afterKill(now, ownLootAt, own, picking, me.cHP < ownLootHp);
      if (a == AK_LEAVE) {
         if (TRACE) trace("LOOT " + ownSeenIds.size() + " own in " + (now - ownLootAt) + " ms");
         ownLootAt = -1L;
         me.currentMovePoint = null;
         escape(ownLootX);
         return false;
      }

      state = a == AK_PICK ? "pick:của mình" : "wait:đồ rơi";
      return true;
   }

   /**
    * The step after our last hit on a creature that blows up, pure: leave once hurt (the blast) or the window is over,
    * pick while an item of ours is there, wait ITEM_WAIT_MS for one to come, then leave.
    */
   static int afterKill(long now, long killAt, boolean ownDrop, boolean picking, boolean hurt) {
      if (hurt || now - killAt >= PICK_WINDOW_MS) return AK_LEAVE;
      if (ownDrop || picking) return AK_PICK;
      return now - killAt < ITEM_WAIT_MS ? AK_WAIT : AK_LEAVE;
   }

   private static Char find(Char me, long now) {
      Char best = null;
      int bestD = Integer.MAX_VALUE;
      for (int i = 0; i < GameScr.vCharInMap.size(); i++) {
         Char c = (Char)GameScr.vCharInMap.elementAt(i);
         if (c == null || c.cHP <= 0L) continue;
         int t = typeOf(c.cName, c.charID, c.cTypePk);
         if (t < 0 || !hunted(t) || TileMap.zoneID < MIN_ZONE[t]) continue;
         if (offMap(c)) continue; // out of reach
         Long until = (Long)skipped.get(new Integer(c.charID));
         if (until != null && until.longValue() > now) continue;
         int d = Math.abs(me.cx - c.cx) + Math.abs(me.cy - c.cy);
         if (d < bestD) {
            bestD = d;
            best = c;
         }
      }

      return best;
   }

   private static void start(Char me, Char c, long now) {
      target = c;
      targetType = typeOf(c.cName, c.charID, c.cTypePk);
      stalls = 0;
      resets = 0;
      castSeen = me.myskill != null ? me.myskill.lastTimeUseThisSkill : 0L;
      castSeenAt = now;
      hpSeen = c.cHP;
      heldSince = -1L;
      inFinal = false;
      rates.target(c.cHP, true); // no exp from these: our hits are told by the HP drop after our packet
      packetSeen = CombatCore.lastPacketAt();
      if (c.charID != foundId) {
         foundId = c.charID;
         found++;
      }

      CombatCore.rearm();
      remember(TileMap.mapID, TileMap.zoneID);
      long[] m = mem(TileMap.mapID, TileMap.zoneID);
      if (m[DIED] >= 0L && zoneArrivedAt > m[DIED]) {
         respawnMs = respawnSample(respawnMs, now - m[DIED]); // it came back while we were away
      }

      m[SEEN] = now;
      m[LOOKED] = now;
   }

   /** Attacks the target until it dies or leaves. */
   private static void follow(Char me, long now) {
      Char c = target;
      boolean gone = !GameScr.vCharInMap.contains(c);
      long lp = CombatCore.lastPacketAt();
      if (lp != packetSeen) {
         packetSeen = lp; // an attack packet at the focus: ours (quickHit) or the stock fire's
         if (me.charFocus == c) rates.sent(lp);
      }

      rates.observe(c.cHP, now, CombatCore.ownExpAt()); // every frame, the one it dies in too (its last drop)
      if (inFinal && (gone || c.cHP <= 0L)) {
         finalOwn += rates.ownDrops() - finalOwnAt;
         finalOther += rates.otherDrops() - finalOtherAt;
      }

      if (gone || c.cHP <= 0L) {
         // a Zombie may leave the map as it blows up, before its HP 0 arrives: gone at 5 % or less counts as a kill
         if (c.cHP <= 0L || gone && EXPLODES[targetType] && c.cHP * 20L <= c.cHPFull) {
            settleLoot(Long.MAX_VALUE); // the previous kill's window, if still open
            kills[targetType]++;
            long[] m = mem(TileMap.mapID, TileMap.zoneID);
            m[DIED] = now;
            m[LOOKED] = now;
            if (rates.lastDropOurs()) lastHits++;
            nro.hook.combat.BossKills.add(c.cName, TileMap.mapID, TileMap.zoneID, System.currentTimeMillis(), rates.lastDrop());
            lootType = targetType;
            lootUntil = now + LOOT_MS;
            bagAtKill = bag();
            pickedSinceKill.clear();
            if (EXPLODES[targetType]) {
               if (rates.lastDropOurs()) {
                  ownLootAt = now; // our kill: its drop first, then the escape (afterKill)
                  ownLootX = c.cx;
                  ownLootMap = TileMap.mapID;
                  ownLootZone = TileMap.zoneID;
                  ownLootHp = me.cHP;
                  ownSeenIds.clear();
               } else {
                  escape(c.cx);
               }
            }
         }

         drop();
         return;
      }

      me.mobFocus = null;
      me.npcFocus = null;
      me.itemFocus = null;
      if (me.charFocus != c) {
         me.charFocus = c;
         CombatCore.rearm();
      }

      Skill s = fastest(me);
      if (s != null && CombatCore.has("ks2") && me.myskill != null && me.myskill != s && usable(me, me.myskill)
         && KillShot.cadence(me.myskill.coolDown) <= KillShot.cadence(s.coolDown)) {
         s = me.myskill; // ks2: as fast at the gate (floor cadence) and every hit takes the same HP: no select
      }

      if (s == null) {
         state = "need:không có skill đánh được boss (cần skill đánh thường, đủ KI)";
         return;
      }

      if (me.myskill != s) {
         if (now - selectAt >= ARM_MS) {
            CombatCore.select(Body.EVENT, s, now); // one cmd 34, as a key press; resets the sticky fire (E5)
            selectAt = now;
            CombatCore.rearm();
         }

         return;
      }

      boolean quick = FarmEngine.teleporting();
      if (c.cHP < hpSeen || !quick && s.lastTimeUseThisSkill != castSeen) {
         // progress: its HP went down, or (stock fire) one of our casts went out
         hpSeen = c.cHP;
         castSeen = s.lastTimeUseThisSkill;
         castSeenAt = now;
         stalls = 0;
         if (quick) resets = 0;
      } else if (now - castSeenAt > STALL_MS) {
         castSeenAt = now;
         if (++stalls >= STALL_GIVE_UP) {
            skipped.put(new Integer(c.charID), new Long(now + SKIP_MS));
            mem(TileMap.mapID, TileMap.zoneID)[SEEN] = -1L; // not one to come back for
            state = "need:không đánh được " + c.cName;
            drop();
            return;
         }

         if (!quick) me.currentMovePoint = new nro.map.MovePoint(c.cx, c.cy); // walk to it as a tap on the ground does
         CombatCore.holdFire();
         CombatCore.rearm();
      }

      if (quick) {
         quickHit(me, c, s, now);
         return;
      }

      if (!inReach(me, c, s) && FarmEngine.climbWall(me, c.cx, c.charID, now)) {
         state = "climb:" + c.cName; // a wall the stock walk stopped at: flown over as a player taps above it
         return;
      }

      if (me.currentMovePoint == null) {
         CombatCore.arm(Body.EVENT, c, true, now); // stock sticky fire, once a second at most: walks into reach, fires at the skill's pace
      }

      state = "hit:" + c.cName + " " + c.cHP + "/" + c.cHPFull;
   }

   /**
    * Under TDLT, as Tàn sát: always teleports, never walks. The boss, near or far, is landed on in one jump in the
    * tick the attack can go out, with the stock attack packet: on the next tick
    * a drifting boss is out of reach again (a teleport each tick while the skill cooled down was e7's storm, 70 in
    * 30 s). A boss off the map (it flies, y < 0) is waited for.
    */
   private static void quickHit(Char me, Char c, Skill s, long now) {
      CombatCore.holdFire(); // the stock auto-fire would cast at it too
      me.currentMovePoint = null;
      boolean ready = CombatCore.ready(s, now); // the gate of every attack owner (E3)
      long cad = KillShot.cadence(s.coolDown);
      if (!inFinal && CombatCore.has("ks2") && KillShot.finalWindow(c.cHP, rates.damage(), rates.others(now), cad)) {
         // ks2 never holds: in the final window it stays where it is while in reach and fires at the gate
         inFinal = true;
         finalOwnAt = rates.ownDrops();
         finalOtherAt = rates.otherDrops();
         CombatTrace.mark("FINAL", now, "evhunt," + c.charID + "," + c.cHP + "," + rates.damage() + "," + rates.others(now));
      }

      if (ready && CombatCore.has("ks") && !CombatCore.has("ks2")) {
         // variant ks: the last hit on a shared creature (KillShot): the hit waits, at most one cadence
         if (heldSince < 0L) heldSince = now;
         ready = !KillShot.hold(c.cHP, rates.damage(), rates.others(now), cad, rates.rtt() / 2L, now - heldSince);
      }
      state = "hit:" + c.cName + " " + c.cHP + "/" + c.cHPFull;
      if (me.statusMe == FarmEngine.ST_RESET) {
         // the server refused a teleport and pulls us back: a teleport during it is refused again (hunt run 2: 20 s
         // of it, hop after hop)
         if (!inReset) {
            inReset = true;
            resets++;
            if (TRACE) trace("RESET " + resets + " " + c.cName + " at=" + c.cx + "," + c.cy + " me=" + me.cx + "," + me.cy);
         }

         resetAt = now;
         state = "tele:server kéo về";
         if (resets >= RESET_GIVE_UP) {
            skipped.put(new Integer(c.charID), new Long(now + SKIP_MS));
            mem(TileMap.mapID, TileMap.zoneID)[SEEN] = -1L;
            state = "need:không tới được " + c.cName;
            drop();
         }

         return;
      }

      inReset = false;
      if (!inReach(me, c, s)) {
         // where we can stand to hit it: the ground under it within the skill's reach; none over the sea, or high up
         int gy = offMap(c) ? -1 : FarmEngine.ground(c.cx, c.cy, Math.max(24, s.dy));
         if (gy < 0) {
            state = "tele:" + c.cName + " ở chỗ không đứng được";
            return;
         }

         if (now - FarmEngine.lastTeleport < FarmEngine.TELE_GAP_MS || now - resetAt < RESET_BACKOFF_MS) return;
         if (!ready) return;
         if (TRACE) trace("TELE " + c.cName + " at=" + c.cx + "," + c.cy + " me=" + me.cx + "," + me.cy + " st=" + me.statusMe);
         FarmEngine.teleportTo(me, c.cx, gy, now);
      }

      if (!ready) return;
      if (CombatCore.hitChar(Body.EVENT, c, s, now) == CombatCore.SENT) { // the stock packet for a char focus, this one char (E1)
         rates.sent(now);
         heldSince = -1L;
      }
   }

   private static boolean offMap(Char c) {
      return c.cx < 0 || c.cy < 0 || c.cx > TileMap.pxw || c.cy > TileMap.pxh;
   }

   /**
    * Leaves the zone of a boss that blows itself up as it dies (at x): the stock "any zone" request as soon as 5 s
    * have passed since the last zone change, walking away from it until then. Its zone goes out of the hot list (no
    * boss there now).
    */
   private static void escape(int fromX) {
      long now = System.currentTimeMillis();
      if (CombatCore.has("hf")) {
         Char me = Char.myCharz();
         if (find(me, now) != null) {
            if (TRACE) trace("STAY m" + TileMap.mapID + "z" + TileMap.zoneID + ": another one here");
            return; // another creature in this zone: the blast was at the death, hunt it (hunt: find, start)
         }

         GameScr g = GameScr.gI();
         int z = ZoneCore.gapLeft(now) == 0L && scanMap == TileMap.mapID && g.zones != null
            ? rankedZone(g, TileMap.mapID, TileMap.zoneID, now) : -1;
         if (z >= 0) {
            visited.put(new Integer(z), Boolean.TRUE);
            ZoneCore.join(z, ZoneCore.HUNT); // the best zone we know of, not the one the server picks
            Vector v = (Vector)hot.get(new Integer(TileMap.mapID));
            if (v != null) v.removeElement(new Integer(TileMap.zoneID));
            if (TRACE) trace("ESCAPE m" + TileMap.mapID + "z" + TileMap.zoneID + " to z" + z);
            return;
         }
      }

      ZoneCore.escape(fromX);
      Vector v = (Vector)hot.get(new Integer(TileMap.mapID));
      if (v != null) v.removeElement(new Integer(TileMap.zoneID));
      if (TRACE) trace("ESCAPE m" + TileMap.mapID + "z" + TileMap.zoneID);
   }

   private static void trace(String s) {
      System.out.println("[evtrace] " + System.currentTimeMillis() + " " + s);
   }

   /** Within the skill's reach, as the stock fire measures it (dx - 20). */
   private static boolean inReach(Char me, Char c, Skill s) {
      return CombatCore.reach(me.cx - c.cx, me.cy - c.cy, s.dx, s.dy);
   }

   private static void drop() {
      Char me = Char.myCharz();
      if (me.charFocus == target) me.charFocus = null;
      GameScr.gI().auto = 0;
      target = null;
      targetType = -1;
   }

   /** The learned plain attack skill with the shortest cooldown we can afford: every hit takes the same HP. */
   private static Skill fastest(Char me) {
      Skill best = null;
      for (int i = 0; i < me.vSkillFight.size(); i++) {
         Skill s = (Skill)me.vSkillFight.elementAt(i);
         if (!usable(me, s)) continue;
         if (best == null || s.coolDown < best.coolDown) best = s;
      }

      return best;
   }

   /** A plain attack skill we can afford now. */
   private static boolean usable(Char me, Skill s) {
      return s != null && s.template != null && s.template.type == 1 && !s.template.isUseAlone()
         && me.cMP >= FarmEngine.manaCost(me, s);
   }

   private static void scan(Char me, long now) {
      int[] maps = maps();
      if (maps.length == 0) {
         state = warning().length() > 0 ? "need:" + warning() : "need:chọn ít nhất một boss";
         return;
      }

      if (mapIndex < 0) mapIndex = Math.abs(me.charID % maps.length);
      int here = indexOf(maps, TileMap.mapID);
      if (here < 0) {
         go(maps[mapIndex % maps.length]);
         return;
      }

      if (scanMap != TileMap.mapID) {
         scanMap = TileMap.mapID;
         visited.clear();
         listSeen = GameScr.gI().zones;
         listAskedAt = 0L;
         zoneAt = now;
      }

      if (scanZone != TileMap.zoneID) {
         scanZone = TileMap.zoneID;
         zoneArrivedAt = now;
         zonesSeen++;
         visited.put(new Integer(TileMap.zoneID), Boolean.TRUE);
         zoneAt = now;
      }

      if (ZoneCore.busy() || now - zoneAt < SETTLE_MS) {
         state = "scan:khu " + TileMap.zoneID;
         return;
      }

      ZoneCore.takeFailedZone();
      mem(TileMap.mapID, TileMap.zoneID)[LOOKED] = now; // settled, and find() saw nothing to hunt
      GameScr g = GameScr.gI();
      if (g.zones == null || g.zones == listSeen) {
         if (listAskedAt == 0L || now - listAskedAt > LIST_WAIT_MS) {
            ZoneCore.askList(now); // silent: only fills GameScr.zones; right before the choice (E15)
            listAskedAt = now;
         }

         state = "scan:danh sách khu";
         return;
      }

      boolean hf = CombatCore.has("hf");
      int z = visited.size() >= ZONES_PER_MAP ? -1
         : hf ? rankedZone(g, TileMap.mapID, TileMap.zoneID, now)
         : nextZone(g.zones, g.numPlayer, g.maxPlayer, TileMap.zoneID, (Vector)hot.get(new Integer(TileMap.mapID)),
            visited, minZone(TileMap.mapID));
      if (z < 0) {
         int next = hf ? bestMap(maps, here, now) : -1;
         mapIndex = next >= 0 ? next : here + 1;
         scanMap = -1;
         go(maps[mapIndex % maps.length]);
         return;
      }

      visited.put(new Integer(z), Boolean.TRUE); // a zone that refuses us is not asked again this round
      ZoneCore.join(z, ZoneCore.HUNT);
      state = "scan:sang khu " + z;
   }

   private static void go(int map) {
      if (map == TileMap.mapID) {
         scanMap = -1;
         return;
      }

      travelMap = map;
      state = "go:" + map;
   }

   private static void travel(long now) {
      if (!Body.claim("event", Body.TRIP)) {
         return;
      }

      String r = Travel.to(travelMap);
      if (r.equals("go")) {
         state = "go:" + travelMap;
         return;
      }

      Body.release("event");
      if (!r.equals("ok")) {
         state = "need:không tới được map " + travelMap;
         mapIndex++;
      }

      travelMap = -1;
   }

   /** Chosen, and able to reward us: a creature that needs the bag is left alone while the bag has none. */
   static boolean hunted(int t) {
      return want[t] && (!NEEDS_BAG[t] || hasGemBag);
   }

   /** Whether the bag holds a Túi Đựng Ngọc, by name (its item id is not known yet); checked every few seconds. */
   private static boolean hasGemBag;
   private static long bagCheckedAt;

   private static void checkBag(long now) {
      if (now - bagCheckedAt < 5000L) return;
      bagCheckedAt = now;
      boolean found = false;
      nro.model.Item[] bag = Char.myCharz().arrItemBag;
      for (int i = 0; bag != null && i < bag.length && !found; i++) {
         if (bag[i] == null || bag[i].template == null || bag[i].template.name == null) continue;
         String n = bag[i].template.name.toLowerCase();
         found = n.indexOf("túi đựng ngọc") >= 0 || n.indexOf("giỏ đựng ngọc") >= 0;
      }

      if (found != hasGemBag && target != null && NEEDS_BAG[targetType]) drop();
      hasGemBag = found;
   }

   /** The chosen creatures that need a Túi Đựng Ngọc the bag does not have, for the manager's warning; "" when none. */
   static String warning() {
      StringBuffer b = new StringBuffer();
      for (int t = 0; t < NAMES.length; t++) {
         if (want[t] && NEEDS_BAG[t] && !hasGemBag) b.append(b.length() > 0 ? ", " : "").append(NAMES[t]);
      }

      return b.length() == 0 ? "" : b + ": cần Túi Đựng Ngọc trong hành trang (bán ở NPC Santa), không có thì hạ cũng không rơi"
         + " Ngọc Bí; bỏ qua cho tới khi có túi";
   }

   /** The maps of the chosen creatures, in the order of NAMES, each once. */
   static int[] maps() {
      Vector v = new Vector();
      for (int t = 0; t < NAMES.length; t++) {
         if (!hunted(t)) continue;
         for (int i = 0; i < MAPS[t].length; i++) {
            Integer m = new Integer(MAPS[t][i]);
            if (!v.contains(m)) v.addElement(m);
         }
      }

      int[] out = new int[v.size()];
      for (int i = 0; i < out.length; i++) out[i] = ((Integer)v.elementAt(i)).intValue();
      return out;
   }

   /** The lowest zone worth a look on a map: the smallest of the chosen creatures that live there. */
   private static int minZone(int map) {
      int min = Integer.MAX_VALUE;
      for (int t = 0; t < NAMES.length; t++) {
         if (hunted(t) && indexOf(MAPS[t], map) >= 0) min = Math.min(min, MIN_ZONE[t]);
      }

      return min == Integer.MAX_VALUE ? 0 : min;
   }

   /** What the hunter saw of a zone (hf), created on first use. */
   private static long[] mem(int map, int zone) {
      Integer k = new Integer(map << 8 | zone & 0xff);
      long[] m = (long[])zoneMem.get(k);
      if (m == null) {
         m = new long[] {-1L, -1L, -1L};
         zoneMem.put(k, m);
      }

      return m;
   }

   /** The zone of this map's list to look in next (hf, rank), -1 none. */
   private static int rankedZone(GameScr g, int map, int here, long now) {
      long[][] m = new long[g.zones.length][];
      for (int i = 0; i < m.length; i++) {
         long[] v = (long[])zoneMem.get(new Integer(map << 8 | g.zones[i] & 0xff));
         m[i] = v != null ? v : new long[] {-1L, -1L, -1L};
      }

      return rank(g.zones, g.numPlayer, g.maxPlayer, here, visited, minZone(map), m, respawnMs, now);
   }

   /**
    * hf: the next zone, pure. Tier 3: a creature seen alive within SEEN_MS and not dead since (newest first); tier
    * 2: it died at least the respawn estimate ago (oldest death first); tier 1: the longest not looked at (never
    * first), but none looked at within RECHECK_MS. Ties: the list order. Never the current zone, a visited one, a
    * full one or one below minZone; -1 none.
    * @param mem per zone of the list: {looked, seen, died}, -1 never
    */
   static int rank(int[] zones, int[] num, int[] max, int here, Hashtable done, int minZone, long[][] mem, long respawn,
         long now) {
      if (zones == null) return -1;
      int best = -1;
      int bestTier = 0;
      long bestKey = 0L;
      for (int j = 0; j < zones.length; j++) {
         if (!usable(zones, num, max, j, here, done, minZone)) continue;
         long[] m = mem[j];
         int tier = tier(m, respawn, now);
         long key = tier == 3 ? m[SEEN] : tier == 2 ? now - m[DIED] : m[LOOKED] < 0L ? Long.MAX_VALUE : now - m[LOOKED];
         if (tier == 1 && key < RECHECK_MS) continue;

         if (tier > bestTier || tier == bestTier && key > bestKey) {
            best = j;
            bestTier = tier;
            bestKey = key;
         }
      }

      return best >= 0 ? zones[best] : -1;
   }

   /** The respawn estimate with one more sample: the shortest gap seen (each one is an upper bound). Pure. */
   static long respawnSample(long current, long sample) {
      if (sample <= 0L) return current;
      return current < 0L ? sample : Math.min(current, sample);
   }

   /**
    * hf: the index of the map to go to next, pure on zoneMem: another map with a zone of tier 3 or 2 (rank), the
    * best one; -1 none (the round order).
    */
   private static int bestMap(int[] maps, int here, long now) {
      int best = -1;
      int bestTier = 1;
      for (java.util.Enumeration e = zoneMem.keys(); e.hasMoreElements(); ) {
         int k = ((Integer)e.nextElement()).intValue();
         int i = indexOf(maps, k >> 8);
         if (i < 0 || i == here) continue;
         int t = tier((long[])zoneMem.get(new Integer(k)), respawnMs, now);
         if (t > bestTier) {
            best = i;
            bestTier = t;
         }
      }

      return best;
   }

   /**
    * The tier of rank for one zone, pure: 3 seen alive and not looked at since (a scan that found it empty ends it), 2
    * its respawn came due and it was not looked at since then, 1 else.
    */
   static int tier(long[] m, long respawn, long now) {
      if (m[SEEN] >= 0L && m[SEEN] > m[DIED] && m[SEEN] >= m[LOOKED] && now - m[SEEN] <= SEEN_MS) return 3;
      if (m[DIED] >= 0L && respawn > 0L && now - m[DIED] >= respawn && m[LOOKED] < m[DIED] + respawn) return 2;
      return 1;
   }

   private static void remember(int map, int zone) {
      Integer k = new Integer(map);
      Vector v = (Vector)hot.get(k);
      if (v == null) {
         v = new Vector();
         hot.put(k, v);
      }

      v.removeElement(new Integer(zone));
      v.insertElementAt(new Integer(zone), 0);
      if (v.size() > 5) v.removeElementAt(5);
   }

   private static int indexOf(String[] a, String v) {
      for (int i = 0; i < a.length; i++) {
         if (a[i].equals(v)) return i;
      }

      return -1;
   }

   private static int indexOf(int[] a, int v) {
      for (int i = 0; i < a.length; i++) {
         if (a[i] == v) return i;
      }

      return -1;
   }

   /** A pick the server confirmed (ManagerHook.onPick): not a gift straight to the bag. */
   public static void onPick(int templateId, int quantity) {
      if (bagAtKill == null) return;
      drops++;
      Integer k = new Integer(templateId);
      Integer had = (Integer)pickedSinceKill.get(k);
      pickedSinceKill.put(k, new Integer((had != null ? had.intValue() : 0) + Math.max(1, quantity)));
   }

   /**
    * When the loot window of a kill ends: what the bag gained besides our picks came from the boss straight into the
    * bag (a reward the server gives without a drop); it goes to Lịch sử nhặt with the boss as the source.
    */
   private static void settleLoot(long now) {
      if (bagAtKill == null || now < lootUntil) return;
      Hashtable after = bag();
      for (java.util.Enumeration e = after.keys(); e.hasMoreElements(); ) {
         Integer k = (Integer)e.nextElement();
         int gain = ((Integer)after.get(k)).intValue();
         Integer before = (Integer)bagAtKill.get(k);
         Integer picked = (Integer)pickedSinceKill.get(k);
         gain -= (before != null ? before.intValue() : 0) + (picked != null ? picked.intValue() : 0);
         if (gain > 0 && lootType >= 0) nro.hook.item.PickLog.add(k.intValue(), gain, TileMap.mapID, NAMES[lootType]);
      }

      bagAtKill = null;
      pickedSinceKill.clear();
   }

   /** Quantity per item template in the bag. */
   private static Hashtable bag() {
      Hashtable h = new Hashtable();
      nro.model.Item[] items = Char.myCharz().arrItemBag;
      for (int i = 0; items != null && i < items.length; i++) {
         if (items[i] == null || items[i].template == null) continue;
         Integer k = new Integer(items[i].template.id);
         Integer had = (Integer)h.get(k);
         h.put(k, new Integer((had != null ? had.intValue() : 0) + Math.max(1, items[i].quantity)));
      }

      return h;
   }

   /** The creature a pick confirmed now belongs to (Lịch sử nhặt), or "". */
   public static String pickSource() {
      if (!enabled) return "";
      if (target != null && targetType >= 0) return NAMES[targetType];
      return lootType >= 0 && System.currentTimeMillis() < lootUntil ? NAMES[lootType] : "";
   }

   public static void report(Hashtable h) {
      if (!enabled && startedAt == 0L) return;
      h.put("event.state", enabled ? state : "off");
      StringBuffer b = new StringBuffer();
      for (int i = 0; i < NAMES.length; i++) {
         if (kills[i] > 0) b.append(b.length() > 0 ? "," : "").append(NAMES[i]).append(':').append(kills[i]);
      }

      h.put("event.kills", b.toString());
      h.put("event.found", String.valueOf(found));
      h.put("event.zones", String.valueOf(zonesSeen));
      h.put("event.lastHits", String.valueOf(lastHits));
      h.put("event.drops", String.valueOf(drops));
      h.put("event.ownSeen", String.valueOf(ownSeen));
      h.put("event.respawn", String.valueOf(respawnMs));
      h.put("event.finalShare", finalOwn + "/" + (finalOwn + finalOther));
      h.put("event.since", String.valueOf(startedAt));
      h.put("event.warn", enabled ? warning() : "");
      budget.report(h, "event");
   }

   public static String get(String key) {
      if (key.equals("evhunt")) return Values.bool(enabled);
      int i = indexOf(KEYS, key) - 1;
      return i >= 0 ? Values.bool(want[i]) : "0";
   }

   public static String set(String key, String value) {
      boolean on = Values.on(value);
      if (key.equals("evhunt")) {
         if (enabled && !on) {
            stop();
            long now = System.currentTimeMillis();
            budget.step(now, TimeBudget.STALL);
            CombatTrace.mark("BUDGET", now, "evhunt," + budget.line());
         }
         if (on && startedAt == 0L) startedAt = System.currentTimeMillis();
         if (on && !enabled) {
            budget.reset(System.currentTimeMillis());
            budgetMarkAt = System.currentTimeMillis();
         }

         enabled = on;
         return "ok";
      }

      int i = indexOf(KEYS, key) - 1;
      if (i < 0) return "err:unknown key";
      want[i] = on;
      if (!on && targetType == i) drop();
      return "ok";
   }

   private static void stop() {
      drop();
      nro.hook.core.PickCore.stop(PICK);
      ownLootAt = -1L;
      if (travelMap >= 0) {
         Travel.stop();
         Body.release("event");
         travelMap = -1;
      }

      scanMap = -1;
      state = "";
   }
}
