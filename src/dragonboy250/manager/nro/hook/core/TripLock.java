package nro.hook.core;

/**
 * One trip at a time (sell, drop, TDLT refill) owns the character; the farm engine and the buff scheduler's
 * movement wait while it is held. Always released when a trip ends, fails or is switched off. Game thread only.
 */
public final class TripLock {
   private static String owner = "";

   private TripLock() {
   }

   public static boolean busy() {
      return owner.length() > 0;
   }

   public static String owner() {
      return owner;
   }

   public static boolean acquire(String who) {
      if (busy() && !owner.equals(who)) {
         return false;
      }

      owner = who;
      return true;
   }

   public static void release(String who) {
      if (owner.equals(who)) {
         owner = "";
      }
   }
}
