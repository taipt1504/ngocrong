package nro.hook.core;

import java.util.Hashtable;

/**
 * Shortest map route: breadth-first over the map links (waypoints and NPC menus, one hop each), with an optional flying
 * capsule hop from the start map. Pure logic, no game state (MapRoute test); Travel builds the inputs from the mod's
 * Xmap tables and runs the route. The mod's own path finder tries every path depth-first (exponential) and only uses a
 * capsule to land on a map of its own walking path.
 *
 * Rules carried over from the mod (XMap.findPath / isInvalidPath):
 * - the cold planet (maps 105..110) is only crossed when allowed (task > 30) or when the start or the target is there;
 * - 102 -> 24 is not taken right after coming from 27, 28 or 29;
 * - a blocked map (one the character's main task has not opened yet, or one the server refused this session) is never
 *   crossed nor reached (user 2026-11-07: the test character could not pass Thành phố phía bắc).
 */
public final class MapRoute {
   /** A route: the maps from start to target (both included); {@code capsule} when the first hop is a capsule flight. */
   public static final class Plan {
      public final int[] maps;
      public final boolean capsule;

      Plan(int[] maps, boolean capsule) {
         this.maps = maps;
         this.capsule = capsule;
      }

      public int hops() {
         return maps.length - 1;
      }
   }

   private MapRoute() {
   }

   /**
    * @param links       map id (Integer) -> int[] maps reachable in one hop
    * @param capsuleMaps maps a capsule lands on (may be empty); used from the start map only
    * @param capsuleCost hops a capsule use is worth (1 = like one walk hop); larger for consumed capsules
    * @return the shortest plan, or null when there is no route
    */
   public static Plan route(Hashtable links, int from, int to, boolean coldOk, int[] capsuleMaps, int capsuleCost) {
      return route(links, from, to, coldOk, capsuleMaps, capsuleCost, null);
   }

   /** As route, never through or to a map of {@code blocked} (Integer keys; null none). */
   public static Plan route(Hashtable links, int from, int to, boolean coldOk, int[] capsuleMaps, int capsuleCost,
      Hashtable blocked) {
      if (blocked != null && blocked.containsKey(new Integer(to))) {
         return null;
      }

      if (from == to) {
         return new Plan(new int[]{from}, false);
      }

      boolean cold = coldOk || isCold(from) || isCold(to);
      Hashtable cost = new Hashtable();
      Hashtable prev = new Hashtable();
      int[] best = walk(links, from, to, cold, cost, prev, blocked);
      int bestCost = best != null ? best.length - 1 : Integer.MAX_VALUE;
      int[] viaCapsule = null;
      for (int i = 0; capsuleMaps != null && i < capsuleMaps.length; i++) {
         int land = capsuleMaps[i];
         if (land == from || !cold && isCold(land) && land != to || blocked != null && blocked.containsKey(new Integer(land))) {
            continue;
         }

         int[] rest = land == to ? new int[]{to} : walk(links, land, to, cold, new Hashtable(), new Hashtable(), blocked);
         if (rest != null && capsuleCost + rest.length - 1 < bestCost) {
            bestCost = capsuleCost + rest.length - 1;
            viaCapsule = new int[rest.length + 1];
            viaCapsule[0] = from;
            System.arraycopy(rest, 0, viaCapsule, 1, rest.length);
         }
      }

      if (viaCapsule != null) {
         return new Plan(viaCapsule, true);
      }

      return best != null ? new Plan(best, false) : null;
   }

   /** Hops from {@code from} to {@code to} on foot, or -1. */
   public static int hops(Hashtable links, int from, int to, boolean coldOk) {
      return hops(links, from, to, coldOk, null);
   }

   /** As hops, never through or to a map of {@code blocked}. */
   public static int hops(Hashtable links, int from, int to, boolean coldOk, Hashtable blocked) {
      if (from == to) {
         return 0;
      }

      if (blocked != null && blocked.containsKey(new Integer(to))) {
         return -1;
      }

      int[] r = walk(links, from, to, coldOk || isCold(from) || isCold(to), new Hashtable(), new Hashtable(), blocked);
      return r == null ? -1 : r.length - 1;
   }

   private static int[] walk(Hashtable links, int from, int to, boolean cold, Hashtable dist, Hashtable prev,
      Hashtable blocked) {
      int[] queue = new int[512];
      int head = 0;
      int tail = 0;
      queue[tail++] = from;
      dist.put(new Integer(from), new Integer(0));
      while (head < tail) {
         int u = queue[head++];
         int[] next = (int[])links.get(new Integer(u));
         if (next == null) {
            continue;
         }

         Integer before = (Integer)prev.get(new Integer(u));
         for (int i = 0; i < next.length; i++) {
            int v = next[i];
            Integer key = new Integer(v);
            if (dist.containsKey(key) || !cold && isCold(v) && v != to || blocked != null && blocked.containsKey(key)) {
               continue;
            }

            if (u == 102 && v == 24 && before != null && before.intValue() >= 27 && before.intValue() <= 29) {
               continue;
            }

            dist.put(key, new Integer(((Integer)dist.get(new Integer(u))).intValue() + 1));
            prev.put(key, new Integer(u));
            if (v == to) {
               return path(prev, from, to);
            }

            if (tail < queue.length) {
               queue[tail++] = v;
            }
         }
      }

      return null;
   }

   private static int[] path(Hashtable prev, int from, int to) {
      int n = 1;
      for (int m = to; m != from; m = ((Integer)prev.get(new Integer(m))).intValue()) {
         n++;
      }

      int[] p = new int[n];
      int m = to;
      for (int i = n - 1; i >= 0; i--) {
         p[i] = m;
         if (m != from) {
            m = ((Integer)prev.get(new Integer(m))).intValue();
         }
      }

      return p;
   }

   static boolean isCold(int mapId) {
      return mapId >= 105 && mapId <= 110;
   }
}
