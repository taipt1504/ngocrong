package nro.hook.farm;

import java.util.Vector;

/**
 * Target choice for Tàn sát v2 (docs/control-manager/TANSAT.md section 5). Pure logic on plain values, no game
 * calls, so it can be unit-tested. Distances are in pixels, times in milliseconds.
 */
public final class FarmPlanner {
   /** How many of the cheapest first steps get a look-ahead. */
   private static final int LOOKAHEAD = 6;
   /** Hits assumed per mob until a real damage figure has been measured. */
   private static final int UNKNOWN_HITS = 3;

   public static final class MobView {
      public int id;
      public int x;
      public int y;
      public long hp;
      public long maxHp;
      public boolean alive;
      /** Predicted respawn time (ms) of a dead mob, or -1 when unknown. */
      public long respawnAt = -1L;
      public boolean superMob;
      /** Another player hit it in the last seconds: its drop would likely not be ours. */
      public boolean contested;
      /** When other players will have killed it at their current damage rate (ms from now), or -1 when unknown. */
      public long lifeMs = -1L;
      /** One of our hits on this spawn already landed (exp-confirmed). */
      public boolean tagged;

      public MobView(int id, int x, int y, long hp, long maxHp, boolean alive) {
         this.id = id;
         this.x = x;
         this.y = y;
         this.hp = hp;
         this.maxHp = maxHp;
         this.alive = alive;
      }
   }

   public static final class Params {
      /** Range of the skill in use (Skill.dx / dy). */
      public int dx = 40;
      public int dy = 20;
      /** Walking speed in px per ms (stock: speed 4 per 40 ms frame = 0.1). */
      public double speed = 0.1;
      /** Time between two hits (cooldown / animation / 200 ms, whichever is longest). */
      public long cadenceMs = 500L;
      /** Measured damage per hit, or <= 0 when not known yet. */
      public long dmgPerHit = -1L;
      public boolean skipSuper = true;
      /** Only mobs within this distance of (centerX, centerY); <= 0 for the whole zone. */
      public int radius = -1;
      public int centerX;
      public int centerY;
      /** Leave mobs that die (lifeMs) before our hit can land: travel + landLeadMs. */
      public boolean survive;
      public long landLeadMs = 600L;
      /** Under TDLT we teleport: no walking time before the hit. */
      public boolean teleport;
      /** Touch mode: one landed hit per mob, then the next untagged one (count of mobs damaged, not kills). */
      public boolean tagMode;
      /**
       * HP a hit must take to be paid in full (the server caps the exp of one hit, tansat-audit.md 1.2): a mob with
       * less HP left pays in proportion. <= 0 while not measured.
       */
      public long payHp = -1L;
   }

   private FarmPlanner() {
   }

   /** Where to stand to hit m: dx - 20 px from it on the side nearer to us, on its level (stock doFire does the same). */
   public static int[] standPoint(MobView m, int myX, int dx) {
      int off = Math.max(0, dx - 20);
      return new int[] {m.x + (myX < m.x ? -off : off), m.y};
   }

   private static long travelMs(int x0, int y0, int x1, int y1, double speed) {
      double d = Math.sqrt((double)(x1 - x0) * (x1 - x0) + (double)(y1 - y0) * (y1 - y0));
      return (long)(d / Math.max(0.01, speed));
   }

   public static long killMs(MobView m, Params p) {
      long hits = p.dmgPerHit > 0L ? Math.max(1L, (m.hp + p.dmgPerHit - 1L) / p.dmgPerHit) : UNKNOWN_HITS;
      return hits * p.cadenceMs;
   }

   /** The next hit should finish m: pick the next target right after sending it instead of waiting for the death. */
   public static boolean lastHit(long hp, long dmgPerHit) {
      return dmgPerHit > 0L && hp <= dmgPerHit;
   }

   public static boolean eligible(MobView m, Params p) {
      if (p.skipSuper && m.superMob) {
         return false;
      }

      if (p.radius > 0) {
         long ddx = m.x - p.centerX;
         long ddy = m.y - p.centerY;
         if (ddx * ddx + ddy * ddy > (long)p.radius * p.radius) {
            return false;
         }
      }

      return true;
   }

   /**
    * @param currentId the mob being attacked, kept while it is alive and eligible (never abandon a damaged mob)
    * @return the mob id to attack, or -1 when no eligible mob is alive
    */
   public static int chooseTarget(Vector mobs, int myX, int myY, int currentId, Params p) {
      Vector live = new Vector();
      boolean anyFree = false;
      MobView doomed = null;
      for (int i = 0; i < mobs.size(); i++) {
         MobView m = (MobView)mobs.elementAt(i);
         if (m.alive && m.hp > 0L && eligible(m, p)) {
            if (m.id == currentId && !(p.tagMode && m.tagged)) {
               return m.id;
            }

            // survive only prefers: the prediction is right about half the time (farm-strategy.md section 13), so a
            // mob others are about to kill still beats waiting for a respawn
            if (diesFirst(m, myX, myY, p)) {
               if (doomed == null || m.lifeMs > doomed.lifeMs) {
                  doomed = m;
               }

               continue;
            }

            live.addElement(m);
            anyFree |= !m.contested;
         }
      }

      if (live.isEmpty() && doomed != null) {
         return doomed.id;
      }

      if (anyFree) {
         for (int i = live.size() - 1; i >= 0; i--) {
            if (((MobView)live.elementAt(i)).contested) {
               live.removeElementAt(i);
            }
         }
      }

      if (p.tagMode) {
         boolean anyUntagged = false;
         for (int i = 0; i < live.size(); i++) {
            anyUntagged |= !((MobView)live.elementAt(i)).tagged;
         }

         for (int i = live.size() - 1; anyUntagged && i >= 0; i--) {
            if (((MobView)live.elementAt(i)).tagged) {
               live.removeElementAt(i);
            }
         }

         if (!anyUntagged && currentId >= 0 && !p.teleport) {
            for (int i = 0; i < live.size(); i++) {
               if (((MobView)live.elementAt(i)).id == currentId) return currentId; // nothing new: finish it
            }
         }
      }

      if (live.isEmpty()) {
         return -1;
      }

      if (p.teleport && p.tagMode) {
         return mostPaid(live, myX, myY, currentId, p);
      }

      // first step cost for every candidate
      int n = live.size();
      long[] first = new long[n];
      for (int i = 0; i < n; i++) {
         MobView m = (MobView)live.elementAt(i);
         int[] s = standPoint(m, myX, p.dx);
         first[i] = travelMs(myX, myY, s[0], s[1], p.speed) + killMs(m, p);
      }

      // look ahead one more kill for the cheapest few, so a near mob that leads away from the rest loses
      int best = -1;
      long bestTotal = Long.MAX_VALUE;
      boolean[] tried = new boolean[n];
      for (int k = 0; k < Math.min(LOOKAHEAD, n); k++) {
         int c = -1;
         for (int i = 0; i < n; i++) {
            if (!tried[i] && (c < 0 || first[i] < first[c])) {
               c = i;
            }
         }

         tried[c] = true;
         MobView m = (MobView)live.elementAt(c);
         int[] s = standPoint(m, myX, p.dx);
         long next = 0L;
         boolean found = false;
         for (int j = 0; j < n; j++) {
            if (j == c) {
               continue;
            }

            MobView o = (MobView)live.elementAt(j);
            int[] t = standPoint(o, s[0], p.dx);
            long cost = travelMs(s[0], s[1], t[0], t[1], p.speed) + killMs(o, p);
            if (!found || cost < next) {
               next = cost;
               found = true;
            }
         }

         long total = first[c] + next / 2L;
         if (total < bestTotal) {
            bestTotal = total;
            best = c;
         }
      }

      return ((MobView)live.elementAt(best)).id;
   }

   /**
    * Under TDLT the way there costs nothing: the mob whose next hit pays most (min(hp, payHp)); ties keep the current
    * mob, then the nearest. A fresh spawn pays in full, what others left of a mob pays little.
    */
   static int mostPaid(Vector live, int myX, int myY, int currentId, Params p) {
      MobView best = null;
      long bestPay = -1L;
      long bestD = 0L;
      for (int i = 0; i < live.size(); i++) {
         MobView m = (MobView)live.elementAt(i);
         long pay = p.payHp > 0L ? Math.min(m.hp, p.payHp) : m.hp;
         long d = (long)(m.x - myX) * (m.x - myX) + (long)(m.y - myY) * (m.y - myY);
         boolean better = best == null || pay > bestPay
            || pay == bestPay && best.id != currentId && (m.id == currentId || d < bestD);
         if (better) {
            best = m;
            bestPay = pay;
            bestD = d;
         }
      }

      return best.id;
   }

   /**
    * The HP one hit must take to be paid in full, from pairs (damage of our hit, exp it paid): cap = median pay
    * without the rare 5x bonus hits; k = median pay per damage of the hits paid clearly under the cap; payHp = cap / k.
    * -1 until at least 5 such small hits were seen.
    */
   public static long payHp(long[] dmg, long[] exp, int count) {
      int n = Math.min(count, dmg.length);
      long[] e = new long[n];
      System.arraycopy(exp, 0, e, 0, n);
      java.util.Arrays.sort(e);
      if (n == 0) {
         return -1L;
      }

      long median = e[n / 2];
      int m = 0;
      for (int i = 0; i < n; i++) {
         if (e[i] <= 3L * median) e[m++] = e[i];
      }

      long cap = e[m / 2];
      double[] k = new double[n];
      int small = 0;
      for (int i = 0; i < n; i++) {
         if (dmg[i] > 0L && exp[i] < cap / 2L) k[small++] = exp[i] / (double)dmg[i];
      }

      if (small < 5) {
         return -1L;
      }

      java.util.Arrays.sort(k, 0, small);
      return (long)(cap / k[small / 2]);
   }

   /** survive: other players will have killed m before a hit we decide on now reaches the server. */
   static boolean diesFirst(MobView m, int myX, int myY, Params p) {
      if (!p.survive || m.lifeMs < 0L) {
         return false;
      }

      int[] s = standPoint(m, myX, p.dx);
      return m.lifeMs < p.landLeadMs + (p.teleport ? 0L : travelMs(myX, myY, s[0], s[1], p.speed));
   }

   /**
    * Where to wait out low HP: of the candidate points (x, y pairs), the one farthest from every mob, alive or not
    * (a mob attacks what stands near it, and dead ones come back where they were); null without candidates.
    */
   public static int[] restPoint(Vector mobs, int[][] candidates) {
      int[] best = null;
      long bestD = -1L;
      for (int c = 0; c < candidates.length; c++) {
         long nearest = Long.MAX_VALUE;
         for (int i = 0; i < mobs.size(); i++) {
            MobView m = (MobView)mobs.elementAt(i);
            long ddx = candidates[c][0] - m.x;
            long ddy = candidates[c][1] - m.y;
            nearest = Math.min(nearest, ddx * ddx + ddy * ddy);
         }

         if (nearest > bestD) {
            bestD = nearest;
            best = candidates[c];
         }
      }

      return best;
   }

   /** Nothing to attack: the eligible dead mob that comes back first, to wait next to it; null when unknown. */
   public static MobView nextRespawn(Vector mobs, Params p) {
      MobView best = null;
      for (int i = 0; i < mobs.size(); i++) {
         MobView m = (MobView)mobs.elementAt(i);
         if (!m.alive && m.respawnAt > 0L && eligible(m, p) && (best == null || m.respawnAt < best.respawnAt)) {
            best = m;
         }
      }

      return best;
   }
}
