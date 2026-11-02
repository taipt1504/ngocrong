package nro.hook.farm;

/**
 * Variant "st": Tàn sát's walk to a mob without TDLT that gets no closer (terrain the stock walk cannot pass). No
 * progress of PROGRESS_PX for STUCK_MS: the stock jump or climb (JUMP), then the approach from the mob's other side
 * (OTHER_SIDE), then the mob is left as unreachable (GIVE_UP). A step that says engaged (our fire went at it lately:
 * the stock fire stands still while it hits) is progress, and a walk not stepped for IDLE_MS (a pick, another target
 * in between; longer than a climb, FarmEngine.CLIMB_MS, which steps nothing; the caller clears it on a respawn) starts
 * over: run N1 of bench-2026-11-02.md had 107 stuck steps, 74 within
 * 1.5 s of a fire at that mob, the rest cooldown gaps, the jump's own aftermath or a respawn, none a real wall. Pure:
 * the caller passes the distance and the time; the actions are stock input (a MovePoint, as a tap), never a charMove
 * of ours. Game thread only.
 */
final class Stuck {
   static final long STUCK_MS = 1500L;
   static final int PROGRESS_PX = 12;
   static final int NONE = 0;
   static final int JUMP = 1;
   static final int OTHER_SIDE = 2;
   static final int GIVE_UP = 3;
   /** A walk not stepped for this long is a new walk: above a climb (3 s) and a decide (150 ms), below a respawn (5-6 s). */
   static final long IDLE_MS = 4000L;

   private int key = Integer.MIN_VALUE;
   private int best;
   private long improvedAt;
   private int stage;
   private long steppedAt;

   /** Forget the walk (in reach, a new target, the body taken). */
   void clear() {
      key = Integer.MIN_VALUE;
   }

   /**
    * One step of the walk to target key, dist px away now.
    * @param engaged our fire went at this target lately: it is in reach, whatever the distance does
    * @return NONE, or the action due now: JUMP, OTHER_SIDE, GIVE_UP
    */
   int step(int target, int dist, boolean engaged, long now) {
      boolean idle = now - steppedAt > IDLE_MS;
      steppedAt = now;
      if (target != key || idle || engaged) {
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
