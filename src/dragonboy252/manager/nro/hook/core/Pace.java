package nro.hook.core;

/**
 * A wall-clock gate for work the game thread does from tick() at a fixed period: frames are no clock (their period
 * changes with the mod's game speed). Pure logic, no game calls, so it can be unit-tested.
 */
public final class Pace {
   public final long periodMs;
   private boolean started;
   private long last;

   public Pace(long periodMs) {
      this.periodMs = periodMs;
   }

   /** @return true on the first call, then once a full period has passed since the last true */
   public boolean due(long now) {
      if (this.started && now - this.last < this.periodMs) {
         return false;
      }

      this.started = true;
      this.last = now;
      return true;
   }
}
