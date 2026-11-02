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
      /** The other players' damage rate on it now, HP per ms (HitRates-style decayed sum of drops not ours). */
      public double otherRate;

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
      /** "Ngưỡng HP quái cần tấn công": only mobs whose full HP is at least hpMin and at most hpMax; 0 = no bound. */
      public long hpMin;
      public long hpMax;
      /** Variant "kt": choose a new target by expected pay and last-hit chance (scoreKt) instead of travel + kill time. */
      public boolean kt;
      /** kt: under TDLT the way to any mob is one jump: travel is the wait for the teleport gap, not the distance. */
      public boolean teleport;
      public long teleWaitMs;
      /** kt: ms until the attack gate opens, and from our send to the server handling it (half the round trip). */
      public long gateMs;
      public long oneWayMs = 100L;
      /** kt: ms between two of our hits at the real gate: max(cooldown + 30, 500). */
      public long gateCadenceMs = 500L;
   }

   /**
    * A last hit (the drop, server-combat.md section 6) is worth this many full hits of pay in the kt score: the
    * default goal of Tàn sát is potential and its own drops (combat-deep-dive.md section 1).
    */
   public static final double DROP_HITS = 1.0;
   /** The other players' rate forgets a drop with this time constant (ms), as HitRates. */
   public static final double TAU_MS = 2000.0;

   /** A decayed sum of drops (acc, last updated at, 0 never) as it stands at now. Pure. */
   public static double decay(double acc, long at, long now) {
      return at == 0L ? 0.0 : acc * Math.exp(-(now - at) / TAU_MS);
   }

   /**
    * Variant kt, pure: what attacking m next is worth per ms, in hits of pay. Our first hit lands after A = travel +
    * gate + one way; the others take otherRate HP per ms meanwhile. P(alive when it lands) = exp(-others' HP in A /
    * HP); our share of the remaining HP is our rate over the total rate (we keep hitting until it dies: kill through).
    * Pay: exp is min(damage, HP left) per hit (server-combat.md section 4), so the HP we take, in hits of our damage;
    * a full-HP mob alone needs two hits (the first is capped to hp - 1). Last hit: alive and our share of the race.
    * Value = (pay + DROP_HITS x P(last hit)) / (A + our hits x cadence).
    */
   public static double scoreKt(MobView m, int myX, int myY, Params p) {
      long a = p.gateMs + p.oneWayMs;
      if (p.teleport) {
         a += p.teleWaitMs;
      } else {
         int[] s = standPoint(m, myX, p.dx);
         a += travelMs(myX, myY, s[0], s[1], p.speed);
      }

      double c = Math.max(1L, p.gateCadenceMs);
      double d = p.dmgPerHit > 0L ? p.dmgPerHit : Math.max(1L, m.maxHp / UNKNOWN_HITS);
      double r = Math.max(0.0, m.otherRate);
      double hp = Math.max(1L, m.hp);
      double alive = r <= 0.0 ? 1.0 : Math.exp(-r * a / hp);
      double left = Math.max(1.0, hp - r * a);
      double ours = d / c;
      double share = ours / (ours + r);
      double hits = Math.max(1.0, Math.ceil(share * left / d));
      if (r <= 0.0 && m.hp >= m.maxHp && d >= hp && m.maxHp > 1L) {
         hits = 2.0; // the first hit on a full-HP mob is capped to hp - 1: the second one kills
      }

      double pay = alive * Math.max(Math.min(d, left), share * left) / d;
      double last = alive * share;
      return (pay + DROP_HITS * last) / (a + hits * c);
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

      if (p.hpMin > 0L && m.maxHp < p.hpMin || p.hpMax > 0L && m.maxHp > p.hpMax) {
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
      for (int i = 0; i < mobs.size(); i++) {
         MobView m = (MobView)mobs.elementAt(i);
         if (m.alive && m.hp > 0L && eligible(m, p)) {
            if (m.id == currentId) {
               return m.id; // a mob is killed before the target changes
            }

            live.addElement(m);
         }
      }

      if (live.isEmpty()) {
         return -1;
      }

      if (p.kt) {
         int bestKt = 0;
         double bestScore = -1.0;
         for (int i = 0; i < live.size(); i++) {
            double v = scoreKt((MobView)live.elementAt(i), myX, myY, p);
            if (v > bestScore) {
               bestScore = v;
               bestKt = i;
            }
         }

         return ((MobView)live.elementAt(bestKt)).id;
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
