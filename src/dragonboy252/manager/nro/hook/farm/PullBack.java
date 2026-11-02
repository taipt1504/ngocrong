package nro.hook.farm;

/**
 * E9 for Tàn sát's jumps, as akb and the event hunter keep it (combat audit bug 1): no jump while the server pulls us
 * back (Char.statusMe ST_RESET) and for BACKOFF_MS after, and a target (a mob, a drop, a spot to wait at) whose jump
 * the server refused GIVE_UP times is given up. Pure: the caller passes the time and the game's state. Game thread
 * only.
 */
final class PullBack {
   static final long BACKOFF_MS = 2000L;
   static final int GIVE_UP = 3;
   /** No target: a key no mob id or drop key ever takes. */
   static final int NONE = Integer.MIN_VALUE;

   private long resetAt = -BACKOFF_MS;
   private int key = NONE;
   private int count;

   /** Forget everything (the farm starts, the zone changes). */
   void clear() {
      resetAt = -BACKOFF_MS;
      key = NONE;
      count = 0;
   }

   /**
    * Whether a jump may go now: not while the server pulls us back (resetting, which also restarts the back-off),
    * nor within BACKOFF_MS of the last pull-back.
    */
   boolean mayJump(long now, boolean resetting) {
      if (resetting) {
         resetAt = now;
         return false;
      }

      return now - resetAt >= BACKOFF_MS;
   }

   /** A jump went out towards this target: pull-backs from now on are its own. */
   void jumped(int target) {
      if (target != key) {
         key = target;
         count = 0;
      }
   }

   /** Our hit took HP off the target we jumped to: the server keeps us there, its count starts over. */
   void held(int target) {
      if (target == key) {
         count = 0;
      }
   }

   /**
    * The server pulled us back (RESET_POINT): the back-off starts, the last jump's target counts one more refusal.
    * @return the target to give up (GIVE_UP refusals), or NONE
    */
   int reset(long now) {
      resetAt = now;
      if (key == NONE || ++count < GIVE_UP) {
         return NONE;
      }

      int out = key;
      key = NONE;
      count = 0;
      return out;
   }
}
