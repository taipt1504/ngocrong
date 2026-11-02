package nro.hook.item;

/**
 * When to use one timed buff item (MODS.md 4.4). Pure logic, no game calls, so it can be unit-tested.
 *
 * Use the item only after its effect has ended plus a buffer and a random 0..RANDOM_MS extra; never while the effect
 * is active (re-using resets the timer and wastes the rest). After a use, wait up to CONFIRM_MS for the effect icon;
 * maxMisses uses in a row without an icon stop this item.
 */
public final class BuffTimer {
   private static final long RANDOM_MS = 3000L;
   public static final long CONFIRM_MS = 15000L;
   /** Uses in a row without the effect icon before giving up (1 for an item not known to show one). */
   public int maxMisses = 3;

   public final int itemId;
   public long bufferMs = 5000L;
   private long dueAt = -1L;
   private long confirmUntil = -1L;
   private int misses;
   private boolean stopped;
   /** The effect was seen active since the last reset: only then does its end get the buffer (a first use does not). */
   private boolean seenActive;
   /** The item was in the bag at the last step: a stopped timer starts over when the item shows up again. */
   private boolean hadItem = true;
   private String status = "";

   public BuffTimer(int itemId) {
      this.itemId = itemId;
   }

   /** Forget everything (feature switched off or on again). */
   public void reset() {
      this.dueAt = -1L;
      this.confirmUntil = -1L;
      this.misses = 0;
      this.stopped = false;
      this.seenActive = false;
      this.status = "";
   }

   /** Applied again by the manager: a timer that gave up starts over; a running one keeps its state. */
   public void revive() {
      if (this.stopped) {
         this.reset();
      }
   }

   public String status() {
      return this.status;
   }

   /** The last step would have used the item but for the shared item clock (spacingOk false). */
   public boolean waitsForSlot() {
      return this.status.equals("wait:0");
   }

   /**
    * @param remainingSec effect seconds left, or -1 when the effect icon is absent
    * @param haveItem     the item is in the bag
    * @param blocked      why it cannot be used now ("" when it can): dead, loading, wrong map
    * @param spacingOk    no other buff item was used in the last moments
    * @param random01     a random number in [0,1)
    * @return true when the caller should use the item now
    */
   public boolean step(long now, int remainingSec, boolean haveItem, String blocked, boolean spacingOk, double random01) {
      boolean back = haveItem && !this.hadItem;
      this.hadItem = haveItem;
      if (this.stopped) {
         if (!back) {
            return false;
         }

         this.reset(); // the item is in the bag again (bought, picked up): another go
      }

      if (remainingSec >= 0) {
         this.seenActive = true;
         this.dueAt = -1L;
         this.confirmUntil = -1L;
         this.misses = 0;
         this.status = "active:" + remainingSec;
         return false;
      }

      if (this.confirmUntil >= 0L) {
         if (now < this.confirmUntil) {
            this.status = "confirm";
            return false;
         }

         this.confirmUntil = -1L;
         this.dueAt = -1L;
         if (++this.misses >= this.maxMisses) {
            this.stopped = true;
            this.status = "need:server không nhận";
            return false;
         }
      }

      if (this.dueAt < 0L) {
         this.dueAt = now + (this.seenActive ? this.bufferMs : 0L) + (long)(random01 * RANDOM_MS);
      }

      if (now < this.dueAt) {
         this.status = "wait:" + ((this.dueAt - now + 999L) / 1000L);
         return false;
      }

      if (!haveItem) {
         this.status = "need:item " + this.itemId;
         return false;
      }

      if (blocked.length() > 0) {
         this.status = "idle:" + blocked;
         return false;
      }

      if (!spacingOk) {
         this.status = "wait:0";
         return false;
      }

      this.confirmUntil = now + CONFIRM_MS;
      this.status = "confirm";
      return true;
   }
}
