package nro.hook.farm;

/**
 * Variant "st": Tàn sát's walk to a mob without TDLT that gets no closer (terrain the stock walk cannot pass). No
 * progress of PROGRESS_PX for STUCK_MS: the stock jump or climb (JUMP), then the approach from the mob's other side
 * (OTHER_SIDE), then the mob is left as unreachable (GIVE_UP). Pure: the caller passes the distance and the time; the
 * actions are stock input (a MovePoint, as a tap), never a charMove of ours. Game thread only.
 */
final class Stuck {
   static final long STUCK_MS = 1500L;
   static final int PROGRESS_PX = 12;
   static final int NONE = 0;
   static final int JUMP = 1;
   static final int OTHER_SIDE = 2;
   static final int GIVE_UP = 3;

   private int key = Integer.MIN_VALUE;
   private int best;
   private long improvedAt;
   private int stage;

   /** Forget the walk (in reach, a new target, the body taken). */
   void clear() {
      key = Integer.MIN_VALUE;
   }

   /**
    * One step of the walk to target key, dist px away now.
    * @return NONE, or the action due now: JUMP, OTHER_SIDE, GIVE_UP
    */
   int step(int target, int dist, long now) {
      if (target != key) {
         key = target;
         best = dist;
         improvedAt = now;
         stage = NONE;
         return NONE;
      }

      if (dist <= best - PROGRESS_PX) {
         best = dist;
         improvedAt = now;
         return NONE;
      }

      if (now - improvedAt < STUCK_MS || stage >= GIVE_UP) {
         return NONE;
      }

      stage++;
      improvedAt = now;
      best = Math.min(best, dist);
      return stage;
   }
}
