package nro.hook.core;

/**
 * Wall-clock time for the hook's timers (Scheduler): System.currentTimeMillis() in the game, a fixed or stepped time
 * in a test (use). Frames are no clock: their period changes with the mod's game speed.
 */
public class Clock {
   private static Clock clock = new Clock();

   /** This clock's time in ms; override in a test. */
   public long millis() {
      return System.currentTimeMillis();
   }

   /** The current clock's time in ms. */
   public static long now() {
      return clock.millis();
   }

   /** Tests: time comes from c from now on; null puts the wall clock back. */
   public static void use(Clock c) {
      clock = c != null ? c : new Clock();
   }
}
