package nro.hook.farm;

import java.util.Enumeration;
import java.util.Hashtable;

import nro.hook.core.ZoneCore;
import nro.map.TileMap;
import nro.screen.GameScr;

/**
 * Tàn sát v2 "farmhop": farm in the zone that pays the most exp (docs/control-manager/research/farm-strategy.md
 * section 10: on Đảo Balê, Vũ trụ 15, one zone paid 3.2 M power + potential a minute and others 0.05-0.5 M; the number
 * of players and the share of time without a live mob did not tell them apart).
 *
 * - Each zone is judged on 60 s buckets by its ceiling: the share of mobs that died that lived longer than our lead
 *   (cast + round trip) or got a hit of ours. A mob others kill faster than that cannot be won by any target choice
 *   (tansat-v3-design.md section 3), so the ceiling is what the zone allows, measured without having to win.
 *   Counted over the last two buckets in the zone; the numbers of each zone visited are kept for 10 min.
 * - After a bucket with at least 8 deaths: stay when the ceiling is at least 85 %. Else go to a known zone whose
 *   ceiling is at least 10 points higher, or else try the zone with the fewest players among the zones not judged yet
 *   and not left in the last 3 min. Once every zone is judged it stays in the best one (no tour every minute).
 * - Leave at once for a boss, or after the wait without a hit of ours that got exp (no live mob to attack, or others
 *   kill every one first: on the Cold maps mobs come back in 2-3 s, so "no live mob" never lasted the old 10 s
 *   floor; user report 2026-11-05). The wait is farmhopdead (ms) when set, else autoWaitMs of the map's respawn delay
 *   (3 respawns, 6-30 s; 15 s until one is measured), or, when
 *   farmhopevery (ms) is set, every everyMs in a zone whether mobs are left or not (after the held target's death).
 * - Every move goes to the zone with the fewest players (not full; a zone just left may be chosen again at once, user's
 *   rule 2026-11-05, except one left for a boss or that the server refused, for AVOID_MS); among zones with as few,
 *   the one with the higher known ceiling.
 * - Whether to leave is judged on the zone's own numbers and the memory of the zones visited; only then is the zone
 *   list asked for (one 29, ZoneCore.askList, FEATURES.md E15, X17) and the zone to go to chosen on it. The move goes
 *   through ZoneCore (one request, ≥ 5 s apart, as a player; only while no hunter holds the zone choice). Game thread
 *   only.
 */
final class ZoneHop {
   static final long WINDOW_MS = 30000L;
   /** The window must hold at least this much history before a zone is judged. */
   static final long MIN_HISTORY_MS = 20000L;
   /** A choice waits this long at most for its zone list. */
   static final long PENDING_MS = 10000L;
   static final long AVOID_MS = 180000L;
   static final long BUCKET_MS = 60000L;
   static final long KNOWN_MS = 600000L;
   static final int MIN_SPAWNS = 8;
   /**
    * A zone with this ceiling is kept. At 95 % it left zones of 89-91 % to try others of 55-79 % and came back a
    * minute later (lượt 73-75, Đảo Balê, Vũ trụ 15, at night): every try costs a minute in a worse zone.
    */
   static final int GOOD_PERCENT = 85;
   /** A known zone must have a ceiling this many points higher to go back to it. */
   static final int BETTER_POINTS = 10;
   /**
    * Try a zone not judged yet at most this often: when every zone is crowded (Đảo Balê, Vũ trụ 15, 04:35-04:55, ceilings
    * 34-84 %) a try every minute moved 12 times in 20 minutes, each move with its own wait and worse zones half the time.
    */
   static final long EXPLORE_GAP_MS = 180000L;
   /** farmhopdead: no own hit this long, leave; 0 = autoWaitMs of the respawn delay. */
   private static long deadMs;
   /** The map's respawn delay now (FarmEngine's median), -1 unknown. */
   private static long respawnMs = -1L;
   /** Our last hit with exp (FarmEngine.landHit). */
   private static long ownHitAt;
   static final long AUTO_WAIT_UNKNOWN_MS = 15000L;
   static final long AUTO_WAIT_MIN_MS = 6000L;
   static final long AUTO_WAIT_MAX_MS = 30000L;
   static final int AUTO_RESPAWNS = 3;
   /** farmhopevery: leave a zone after this long in it, mobs or not; 0 off. */
   private static long everyMs;
   /** When we came into this zone (the farmhopevery clock). */
   private static long enteredAt;

   private static final int RING = 256;
   private static final long[] sampleAt = new long[RING];
   private static final boolean[] sampleIdle = new boolean[RING];
   private static int head;
   private static int count;

   private static int map = -1;
   private static int zone = -1;
   /** The choice made, waiting for its zone list: none, leave at once (a boss, a dead zone), judged on a bucket. */
   private static final int NONE = 0;
   private static final int URGENT = 1;
   private static final int JUDGE = 2;
   /** farmhopevery's time in the zone is up: waits for the held target like JUDGE. */
   private static final int TIMED = 3;
   private static int pending = NONE;
   private static long pendingAt;
   /** The list the choice needs is one that came after this. */
   private static long listBase;
   private static int pendingCeil;
   private static int pendingDeaths;
   private static boolean pendingExplore;
   private static String why = "";
   /** Zone id (Integer) -> when we left it for a boss or the server refused it, this map: not chosen for AVOID_MS. */
   private static final Hashtable leftAt = new Hashtable();
   private static long aliveSeenAt;
   /** Zone id (Integer) -> long[] {ceiling %, when measured, deaths, winnable deaths} of the last bucket, this map. */
   private static Hashtable known = new Hashtable();
   /**
    * Map id (Integer) -> its known table: the ceilings are remembered per map across map changes (a death, a trip),
    * farm restarts and logins (the manager saves farm.zonemem per account and sends it back, FEATURES.md P2.8,
    * farm-strategy.md 19.3), each for KNOWN_MS from when it was measured, as within one visit.
    */
   private static final Hashtable memory = new Hashtable();
   private static long bucketAt;
   private static long bucketExp;
   private static int bucketSpawns;
   private static int bucketTags;
   private static int bucketDeaths;
   private static int bucketWinnable;
   private static int hops;
   private static long exploredAt = -EXPLORE_GAP_MS;
   private static String last = "";

   private ZoneHop() {
   }

   /** farmhopdead (ms: 0 auto, else clamped to 1 000..600 000) and farmhopevery (ms, 0 off, at most 4 h). */
   static void setDeadMs(long ms) {
      deadMs = ms <= 0L ? 0L : Math.max(1000L, Math.min(600000L, ms));
   }

   /** The wait without an own hit before leaving: the setting, or 3 respawn delays (6-30 s; 15 s unknown). Pure. */
   static long waitMs(long setting, long respawn) {
      if (setting > 0L) return setting;
      if (respawn <= 0L) return AUTO_WAIT_UNKNOWN_MS;
      return Math.max(AUTO_WAIT_MIN_MS, Math.min(AUTO_WAIT_MAX_MS, respawn * AUTO_RESPAWNS));
   }

   /** FarmEngine: the map's respawn delay (median of the last ones), -1 unknown. */
   static void respawn(long ms) {
      respawnMs = ms;
   }

   /** FarmEngine: a hit of ours got its exp. */
   static void ownHit(long now) {
      ownHitAt = now;
   }

   static long waitNow() {
      return waitMs(deadMs, respawnMs);
   }

   static long deadMs() {
      return deadMs;
   }

   static void setEveryMs(long ms) {
      everyMs = Math.max(0L, Math.min(14400000L, ms));
   }

   static long everyMs() {
      return everyMs;
   }

   static void reset() {
      head = 0;
      count = 0;
      map = -1;
      zone = -1;
      hops = 0;
      exploredAt = -EXPLORE_GAP_MS;
      pending = NONE;
      last = "";
      leftAt.clear(); // the ceilings stay remembered (memory)
   }

   /** Exp (power + potential) the server paid for our hits. */
   static void gained(long exp) {
      bucketExp += exp;
   }

   /** A mob came back to life in this zone. */
   static void spawned() {
      bucketSpawns++;
   }

   /** A respawned mob got its first landed hit of ours. */
   static void tagged() {
      bucketTags++;
   }

   /**
    * A mob of the zone died.
    * @param winnable it lived longer than our lead, or a hit of ours landed on it
    */
   static void died(boolean winnable) {
      bucketDeaths++;
      if (winnable) bucketWinnable++;
   }

   /** One farm decision: idle = no mob to attack, waiting for a respawn. */
   static void sample(long now, boolean idle) {
      sampleAt[head] = now;
      sampleIdle[head] = idle;
      head = (head + 1) % RING;
      count = Math.min(count + 1, RING);
   }

   /** Idle share of the decisions in the last WINDOW_MS, or -1 while there is not enough history. */
   static int idlePercent(long now) {
      int n = 0;
      int idle = 0;
      long oldest = now;
      for (int k = 0; k < count; k++) {
         int i = (head - 1 - k + RING) % RING;
         if (now - sampleAt[i] > WINDOW_MS) {
            break;
         }

         n++;
         oldest = sampleAt[i];
         if (sampleIdle[i]) idle++;
      }

      return n == 0 || now - oldest < MIN_HISTORY_MS ? -1 : idle * 100 / n;
   }

   /** Some mob in the zone is alive now. */
   static void mobAlive(long now) {
      aliveSeenAt = now;
   }

   /**
    * @param boss the name of a boss in the zone, or null: leave at once for any other zone (seen on Đảo Balê,
    *             Vũ trụ 15: Thỏ đại ca killed the farming character in under 30 s)
    * @param held Tàn sát holds a live target: a move judged on the bucket waits until it is dead (kill through); a
    *             boss in the zone still moves at once (the one exception: a boss kills a farming character)
    * @return true when a move to another zone was started
    */
   static boolean tick(long now, boolean on, String boss, boolean held) {
      if (TileMap.mapID != map || TileMap.zoneID != zone) {
         if (TileMap.mapID != map) {
            leftAt.clear();
            known = mapMemory(TileMap.mapID); // this map's ceilings, from an earlier visit or login
         }

         map = TileMap.mapID;
         zone = TileMap.zoneID;
         aliveSeenAt = now;
         enteredAt = now;
         ownHitAt = now;
         count = 0; // a new zone is judged on its own
         pending = NONE;
         newBucket(now);
      }

      int refused = ZoneCore.takeFailedZone();
      if (refused >= 0) {
         leftAt.put(new Integer(refused), new Long(now)); // not tried again for AVOID_MS: pick another zone
      }

      if (!on || ZoneCore.busy() || !ZoneCore.mayChoose(ZoneCore.HOP)) {
         pending = NONE;
         return false;
      }

      if (pending == NONE && !leaveNow(now, boss, held)) {
         return false;
      }

      // decided to leave: one zone list (29) right before the choice of the zone to go to (E15)
      if (now - pendingAt > PENDING_MS) {
         pending = NONE;
         last = "ở lại (không có danh sách khu)";
         return false;
      }

      if ((pending == JUDGE || pending == TIMED) && waits(boss != null, held)) {
         return false; // kill through: the move waits for the target's death
      }

      GameScr g = GameScr.gI();
      if (ZoneCore.listGotAt() <= listBase || !ZoneCore.listFresh(now) || g.zones == null) {
         ZoneCore.askList(now);
         return false;
      }

      java.util.Vector old = new java.util.Vector();
      for (Enumeration e = leftAt.keys(); e.hasMoreElements(); ) {
         Object k = e.nextElement();
         if (now - ((Long)leftAt.get(k)).longValue() > AVOID_MS) old.addElement(k);
      }

      for (int i = 0; i < old.size(); i++) {
         leftAt.remove(old.elementAt(i));
      }

      int z;
      if (pending == URGENT || pending == TIMED) {
         z = emptiest(g.zones, g.numPlayer, g.maxPlayer, TileMap.zoneID, leftAt, known, now);
         if (z < 0 && pending == TIMED) {
            enteredAt = now; // nowhere to go: the clock starts over
         }
      } else {
         z = decide(TileMap.zoneID, pendingCeil, pendingDeaths, known, now, g.zones, g.numPlayer, g.maxPlayer, leftAt,
            pendingExplore);
         long[] target = z >= 0 ? (long[])known.get(new Integer(z)) : null;
         if (z >= 0 && (target == null || now - target[1] > KNOWN_MS)) {
            exploredAt = now;
         }
      }

      pending = NONE;
      if (z < 0) {
         last = "ở lại (" + why + ")";
         return false;
      }

      last = "khu " + TileMap.zoneID + " → " + z + " (" + why + ")";
      hops++;
      ZoneCore.join(z, ZoneCore.HOP);
      return true;
   }

   /**
    * Whether to leave the zone, judged on what was measured here and the memory of the zones visited, without a zone
    * list: at once for a boss or a zone without an own hit for waitMs; after a bucket only when another zone may be better
    * (worthLeaving). Sets the pending choice and asks for the list.
    */
   private static boolean leaveNow(long now, String boss, boolean held) {
      long wait = waitMs(deadMs, respawnMs);
      boolean dead = now - Math.max(ownHitAt, enteredAt) >= wait;
      if (boss != null || dead) {
         pending = URGENT;
         why = boss != null ? "boss " + boss
            : (now - aliveSeenAt >= wait ? "không còn quái sống " : "không đánh được quái ") + wait + " ms";
         if (boss != null) {
            leftForBoss(known, TileMap.zoneID);
            leftAt.put(new Integer(TileMap.zoneID), new Long(now)); // not straight back while the boss may be there
         }
      } else if (now - bucketAt >= BUCKET_MS && !waits(false, held)) {
         long elapsed = Math.max(1L, now - bucketAt);
         long rate = bucketExp * 60000L / elapsed;
         int deaths = bucketDeaths;
         int winnable = bucketWinnable;
         long[] before = (long[])known.get(new Integer(TileMap.zoneID));
         if (before != null && now - before[1] <= KNOWN_MS) {
            deaths += (int)before[2]; // two buckets: one swings too much
            winnable += (int)before[3];
         }

         int ceil = deaths > 0 ? winnable * 100 / deaths : 0;
         known.put(new Integer(TileMap.zoneID), new long[] {ceil, now, bucketDeaths, bucketWinnable});
         why = "trần " + ceil + " % (" + winnable + "/" + deaths + "), trúng " + bucketTags + "/" + bucketSpawns
            + " lần hồi sinh, " + rate / 1000L + " k/phút";
         boolean explore = now - exploredAt >= EXPLORE_GAP_MS;
         newBucket(now);
         if (!worthLeaving(TileMap.zoneID, ceil, deaths, known, now, explore)) {
            last = "ở lại (" + why + ")";
            return false;
         }

         pending = JUDGE;
         pendingCeil = ceil;
         pendingDeaths = deaths;
         pendingExplore = explore;
      } else if (timeUp(now, enteredAt, everyMs)) {
         pending = TIMED;
         why = "đổi khu định kỳ " + everyMs + " ms";
      } else {
         return false;
      }

      pendingAt = now;
      listBase = ZoneCore.listFresh(now) ? Long.MIN_VALUE : ZoneCore.listGotAt();
      ZoneCore.askList(now);
      return true;
   }

   /**
    * After a bucket: whether decide could move us at all, without the zone list (stay when the zone is good or too
    * few died; else only when exploring is due or a known zone is BETTER_POINTS higher). Pure.
    */
   static boolean worthLeaving(int here, int ceil, int deaths, Hashtable known, long now, boolean mayExplore) {
      if (deaths < MIN_SPAWNS || ceil >= GOOD_PERCENT) {
         return false;
      }

      if (mayExplore) {
         return true;
      }

      for (Enumeration e = known.keys(); e.hasMoreElements(); ) {
         Integer z = (Integer)e.nextElement();
         long[] k = (long[])known.get(z);
         if (z.intValue() != here && now - k[1] <= KNOWN_MS && k[2] >= MIN_SPAWNS && k[0] >= ceil + BETTER_POINTS) {
            return true;
         }
      }

      return false;
   }

   /**
    * Leaving zone for a boss: its ceiling, measured before the boss came, is forgotten, so decide never sends us back
    * to it from a known zone while the boss may still be there (run R1 of bench-2026-11-02.md: one Thỏ đại ca in zone
    * 15, the farm went 15 → 3 → 15 → 10 → 1 → 15 → 4 in 2.5 min). After AVOID_MS it is an unjudged zone again.
    */
   static void leftForBoss(Hashtable known, int zone) {
      known.remove(new Integer(zone));
   }

   /** A move judged on the bucket waits while Tàn sát holds a live target (kill through); a boss never waits. Pure. */
   static boolean waits(boolean boss, boolean held) {
      return held && !boss;
   }

   private static void newBucket(long now) {
      bucketAt = now;
      bucketExp = 0L;
      bucketSpawns = 0;
      bucketTags = 0;
      bucketDeaths = 0;
      bucketWinnable = 0;
   }

   /**
    * After a bucket in zone here whose ceiling was ceil % over deaths deaths: the zone to move to, or -1.
    * @param known zone id (Integer) -> long[] {ceiling %, when measured, deaths, winnable deaths}
    */
   static int decide(int here, int ceil, int deaths, Hashtable known, long now, int[] zones, int[] num, int[] max,
      Hashtable left, boolean mayExplore) {
      if (!worthLeaving(here, ceil, deaths, known, now, mayExplore)) {
         return -1;
      }

      return emptiest(zones, num, max, here, left, known, now);
   }

   /** farmhopevery: the time in the zone is up (everyMs 0: never). Pure. */
   static boolean timeUp(long now, long enteredAt, long everyMs) {
      return everyMs > 0L && now - enteredAt >= everyMs;
   }

   /**
    * The zone every move goes to: the fewest players, not full, not here, not in avoid; among as few, the higher
    * ceiling measured within KNOWN_MS (unknown counts as 0); or -1. Pure.
    */
   static int emptiest(int[] zones, int[] num, int[] max, int here, Hashtable avoid, Hashtable known, long now) {
      int best = -1;
      long bestCeil = -1L;
      for (int i = 0; i < zones.length; i++) {
         if (zones[i] == here || num[i] >= max[i] || avoid.containsKey(new Integer(zones[i]))) {
            continue;
         }

         long[] k = (long[])known.get(new Integer(zones[i]));
         long c = k != null && now - k[1] <= KNOWN_MS ? k[0] : 0L;
         if (best < 0 || num[i] < num[best] || num[i] == num[best] && c > bestCeil) {
            best = i;
            bestCeil = c;
         }
      }

      return best < 0 ? -1 : zones[best];
   }

   private static Hashtable mapMemory(int mapId) {
      Integer k = new Integer(mapId);
      Hashtable t = (Hashtable)memory.get(k);
      if (t == null) {
         t = new Hashtable();
         memory.put(k, t);
      }

      return t;
   }

   /** farm.zonemem for the manager: "map:zone=ceil,at,deaths,winnable;...|map:..." of what is still within KNOWN_MS. */
   static String memoryText(long now) {
      return text(memory, now);
   }

   /** The manager's saved farm.zonemem after a login: added to what this game already knows (newer entry wins). */
   static void restore(String text, long now) {
      parse(text, memory, now);
      if (map >= 0) {
         known = mapMemory(map);
      }
   }

   /** Pure: the memory as text, entries older than KNOWN_MS left out, maps by id order of the table. */
   static String text(Hashtable mem, long now) {
      StringBuffer b = new StringBuffer();
      for (Enumeration m = mem.keys(); m.hasMoreElements(); ) {
         Integer mapId = (Integer)m.nextElement();
         Hashtable t = (Hashtable)mem.get(mapId);
         StringBuffer z = new StringBuffer();
         for (Enumeration e = t.keys(); e.hasMoreElements(); ) {
            Integer zoneId = (Integer)e.nextElement();
            long[] k = (long[])t.get(zoneId);
            if (now - k[1] > KNOWN_MS) continue;
            z.append(z.length() > 0 ? ";" : "").append(zoneId).append('=').append(k[0]).append(',').append(k[1])
               .append(',').append(k[2]).append(',').append(k[3]);
         }

         if (z.length() > 0) {
            b.append(b.length() > 0 ? "|" : "").append(mapId).append(':').append(z);
         }
      }

      return b.toString();
   }

   /** Pure: text (as text() writes it) into mem; stale or broken entries skipped, a newer entry already there kept. */
   static void parse(String text, Hashtable mem, long now) {
      if (text == null) return;
      String[] maps = nro.util.NinjaUtil.split(text, "|");
      for (int i = 0; i < maps.length; i++) {
         int c = maps[i].indexOf(':');
         if (c <= 0) continue;
         try {
            Integer mapId = new Integer(Integer.parseInt(maps[i].substring(0, c).trim()));
            String[] zones = nro.util.NinjaUtil.split(maps[i].substring(c + 1), ";");
            for (int j = 0; j < zones.length; j++) {
               int e = zones[j].indexOf('=');
               if (e <= 0) continue;
               String[] f = nro.util.NinjaUtil.split(zones[j].substring(e + 1), ",");
               if (f.length != 4) continue;
               long[] v = new long[4];
               for (int k = 0; k < 4; k++) v[k] = Long.parseLong(f[k].trim());
               long at = v[1];
               if (now - at > KNOWN_MS || at > now) continue;
               Hashtable t = (Hashtable)mem.get(mapId);
               if (t == null) {
                  t = new Hashtable();
                  mem.put(mapId, t);
               }

               Integer zoneId = new Integer(Integer.parseInt(zones[j].substring(0, e).trim()));
               long[] have = (long[])t.get(zoneId);
               if (have == null || have[1] < at) {
                  t.put(zoneId, v);
               }
            }
         } catch (NumberFormatException x) {
            // a broken map entry: skipped
         }
      }
   }

   static int hops() {
      return hops;
   }

   static String last() {
      return last;
   }
}
