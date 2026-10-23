package nro.hook.farm;

import java.util.Enumeration;
import java.util.Hashtable;

import nro.hook.core.ZoneKeeper;
import nro.map.TileMap;
import nro.net.Service;
import nro.screen.GameScr;

/**
 * Tàn sát v2 "farmhop": leave a zone that has run out of mobs for us (docs/control-manager/research/bench-dao-bale.md:
 * on a crowded map the farm mostly waits for respawns that other players then take).
 *
 * - Starved: in the last 30 s the farm had no mob to attack (waiting for a respawn) at least 60 % of its decisions.
 * - While it is getting there (≥ 30 %) the zone list is read in the background, at most every 15 s and silently (no
 *   panel), so the move can start at once when the trigger fires.
 * - Move to the zone with the fewest players, at least 2 fewer than ours, not full, not one we left in the last 3 min
 *   (no ping-pong); stay at least 40 s in a zone before judging it. The move itself goes through ZoneKeeper (one
 *   request, ≥ 10 s apart, as a player). Game thread only.
 */
final class ZoneHop {
   static final long WINDOW_MS = 30000L;
   /** The window must hold at least this much history before a zone is judged. */
   static final long MIN_HISTORY_MS = 20000L;
   static final long MIN_STAY_MS = 40000L;
   static final int LIST_PERCENT = 30;
   static final int HOP_PERCENT = 60;
   static final long LIST_EVERY_MS = 15000L;
   static final long LIST_FRESH_MS = 20000L;
   static final int MIN_GAIN = 2;
   static final long AVOID_MS = 180000L;
   /**
    * No mob alive in the zone for this long: move even to a zone that is not emptier of players (seen on Đảo Balê,
    * Vũ trụ 15: zone 4 with nobody else in it and no live mob for 5 minutes).
    */
   static final long DEAD_ZONE_MS = 45000L;

   private static final int RING = 256;
   private static final long[] sampleAt = new long[RING];
   private static final boolean[] sampleIdle = new boolean[RING];
   private static int head;
   private static int count;

   private static int map = -1;
   private static int zone = -1;
   private static long zoneSince;
   private static long listAskedAt;
   private static int[] listRef;
   private static long listGotAt;
   /** Zone id (Integer) -> when we left it, this map. */
   private static final Hashtable leftAt = new Hashtable();
   private static long aliveSeenAt;
   private static int hops;
   private static String last = "";

   private ZoneHop() {
   }

   static void reset() {
      head = 0;
      count = 0;
      map = -1;
      zone = -1;
      hops = 0;
      last = "";
      leftAt.clear();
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
    * @return true when a move to another zone was started
    */
   static boolean tick(long now, boolean on, String boss) {
      if (TileMap.mapID != map || TileMap.zoneID != zone) {
         if (TileMap.mapID == map && zone >= 0) {
            leftAt.put(new Integer(zone), new Long(now));
         } else {
            leftAt.clear();
         }

         map = TileMap.mapID;
         zone = TileMap.zoneID;
         zoneSince = now;
         aliveSeenAt = now;
         count = 0; // a new zone is judged on its own
      }

      GameScr g = GameScr.gI();
      if (g.zones != null && g.zones != listRef) {
         listRef = g.zones;
         listGotAt = now;
      }

      if (!on || ZoneKeeper.busy()) {
         return false;
      }

      int idle = idlePercent(now);
      if ((boss != null || idle >= LIST_PERCENT) && now - listAskedAt >= LIST_EVERY_MS && now - listGotAt >= LIST_EVERY_MS) {
         Service.gI().openUIZone(); // silent: only fills GameScr.zones
         listAskedAt = now;
      }

      if (boss == null && (idle < HOP_PERCENT || now - zoneSince < MIN_STAY_MS) || now - listGotAt > LIST_FRESH_MS
         || g.zones == null) {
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

      boolean dead = now - aliveSeenAt >= DEAD_ZONE_MS;
      int z = pick(g.zones, g.numPlayer, g.maxPlayer, TileMap.zoneID, leftAt,
         dead || boss != null ? Integer.MIN_VALUE : MIN_GAIN);
      if (z < 0) {
         last = "ở lại (không khu nào vắng hơn " + MIN_GAIN + " người)";
         zoneSince = now; // judge again after another stay instead of every decision
         return false;
      }

      last = "khu " + TileMap.zoneID + " → " + z
         + (boss != null ? " (boss " + boss + ")" : dead ? " (không còn quái sống)" : " (rảnh " + idle + " %)");
      hops++;
      ZoneKeeper.join(z);
      return true;
   }

   /** The zone to move to: fewest players, ≥ minGain fewer than here, not full, not recently left; or -1. */
   static int pick(int[] zones, int[] num, int[] max, int here, Hashtable avoid, int minGain) {
      int hereNum = -1;
      int best = -1;
      for (int i = 0; i < zones.length; i++) {
         if (zones[i] == here) {
            hereNum = num[i];
            continue;
         }

         if (num[i] >= max[i] || avoid.containsKey(new Integer(zones[i]))) {
            continue;
         }

         if (best < 0 || num[i] < num[best]) {
            best = i;
         }
      }

      return best < 0 || hereNum >= 0 && minGain != Integer.MIN_VALUE && hereNum - num[best] < minGain ? -1 : zones[best];
   }

   static int hops() {
      return hops;
   }

   static String last() {
      return last;
   }
}
