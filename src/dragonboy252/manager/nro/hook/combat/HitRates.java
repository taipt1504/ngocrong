package nro.hook.combat;

/**
 * Who takes a target's HP, from its HP each frame (a char, a boss: no MOB_HP for chars, so read every frame): a drop
 * in the frame of an own exp (CombatCore.ownExpAt: a PLAYER_UP_EXP of any type with an HP drop of our target) within LAND_MS of our send is our damage
 * (median of the last samples), any other drop is the other players' (an exponentially decayed rate, TAU_MS). The
 * drop and the exp come in either order within a frame or two (as CombatCore's trace found): a drop booked to the
 * others is moved to ours when an own exp follows within SAME_FRAME_MS. Also
 * the round trip of our hits (send to own exp). A target that never gives exp (the event creatures: run E1 of
 * bench-2026-11-02.md had no -3 in 40 min of hits; target(hp, true)): the first drop within DROP_LAND_MS of our send,
 * one per send, is our hit instead (another player's hit in that window is taken for ours: the median damage keeps
 * the error small). Pure: the caller passes the values. Game thread only.
 */
public final class HitRates {
   /** The other players' rate forgets a drop with this time constant. */
   public static final double TAU_MS = 2000.0;
   static final long LAND_MS = 800L;
   /** The own exp and the HP drop of our hit come in the same frame; a frame is at most this long. */
   static final long SAME_FRAME_MS = 100L;
   static final long DEFAULT_RTT_MS = 200L;
   /**
    * A target without exp: an HP drop this soon after our send is our hit. E1 (Zombie, a send every 510 ms): the send
    * to the first drop was 0-399 ms for 406 of 556 packets, then fewer (29 at 400-499 ms).
    */
   public static final long DROP_LAND_MS = 400L;
   /** lastDrop: the target's last HP drop was our hit, another's, or no drop was seen since target(). */
   public static final int OURS = 1;
   public static final int NOT_OURS = 0;
   public static final int UNKNOWN = -1;

   private long lastHp = -1L;
   private double otherAcc;
   private long otherAt;
   private final long[] dmg = new long[8];
   private int dmgCount;
   private final long[] rtt = new long[8];
   private int rttCount;
   private long sentAt = -1L;
   private long ownSeen = -1L;
   /** The last drop booked to the others and when, until an own exp within SAME_FRAME_MS claims it. */
   private long pendingDrop;
   private long pendingAt = -1L;
   /** The target gives no exp: our hits are told by the drop alone; the send whose drop was taken; the last drop's. */
   private boolean dropOnly;
   private long claimedSent = -1L;
   private int last = UNKNOWN;
   /** HP drops of the target told ours and the others', since the last target(): the share of the final window. */
   private int ownDrops, otherDrops;

   /** A new target: everything about the old one is forgotten (our damage and round trip stay). */
   public void target(long hp) {
      target(hp, false);
   }

   /** A new target; dropOnly: it never gives exp (our hit is the first drop within DROP_LAND_MS of our send). */
   public void target(long hp, boolean dropOnly) {
      this.dropOnly = dropOnly;
      claimedSent = -1L;
      last = UNKNOWN;
      ownDrops = 0;
      otherDrops = 0;
      lastHp = hp;
      otherAcc = 0.0;
      otherAt = 0L;
      pendingAt = -1L;
   }

   /** We sent an attack packet at it. */
   public void sent(long now) {
      sentAt = now;
   }

   /**
    * The target's HP this frame.
    * @param ownExpAt when the last own exp came (CombatCore.ownExpAt), -1 none
    */
   public void observe(long hp, long now, long ownExpAt) {
      boolean ownNow = ownExpAt >= 0L && ownExpAt != ownSeen && now - ownExpAt <= SAME_FRAME_MS && sentAt >= 0L
         && ownExpAt - sentAt <= LAND_MS && ownExpAt >= sentAt;
      if (ownNow) {
         ownSeen = ownExpAt;
         rtt[rttCount++ % rtt.length] = ownExpAt - sentAt;
      }

      boolean dropped = lastHp >= 0L && hp < lastHp;
      if (ownNow && !dropped && pendingAt >= 0L && now - pendingAt <= SAME_FRAME_MS) {
         // our exp after the drop it belongs to: the drop was ours, not the others'
         dmg[dmgCount++ % dmg.length] = pendingDrop;
         otherAcc = Math.max(0.0, decayed(now) - pendingDrop * Math.exp(-(now - pendingAt) / TAU_MS));
         otherAt = now;
         pendingAt = -1L;
         last = OURS;
         ownDrops++;
         otherDrops = Math.max(0, otherDrops - 1);
      }

      if (dropped) {
         long d = lastHp - hp;
         boolean byDrop = dropOnly && sentAt >= 0L && sentAt != claimedSent && now >= sentAt
            && now - sentAt <= DROP_LAND_MS;
         last = ownNow || byDrop ? OURS : NOT_OURS;
         if (last == OURS) ownDrops++; else otherDrops++;
         if (byDrop) {
            claimedSent = sentAt;
            rtt[rttCount++ % rtt.length] = now - sentAt;
         }

         if (ownNow || byDrop) {
            if (hp > 0L) dmg[dmgCount++ % dmg.length] = d; // the killing drop is only what was left
            pendingAt = -1L;
         } else {
            otherAcc = decayed(now) + d;
            otherAt = now;
            pendingDrop = d;
            pendingAt = now;
         }
      }

      lastHp = hp;
   }

   /** Whether the target's last HP drop was our hit (its killing one, read on the frame it died or left). */
   public boolean lastDropOurs() {
      return last == OURS;
   }

   /** Whose the target's last HP drop was: OURS, NOT_OURS, or UNKNOWN when no drop was seen since target(). */
   public int lastDrop() {
      return last;
   }

   /** HP drops of this target that were our hits, since target(). */
   public int ownDrops() {
      return ownDrops;
   }

   /** HP drops of this target that were the others', since target(). */
   public int otherDrops() {
      return otherDrops;
   }

   private double decayed(long now) {
      return otherAt == 0L ? 0.0 : otherAcc * Math.exp(-(now - otherAt) / TAU_MS);
   }

   /** The other players' damage rate now, HP per ms. */
   public double others(long now) {
      return decayed(now) / TAU_MS;
   }

   /** Our damage per hit, median of the last samples; -1 unknown. */
   public long damage() {
      return median(dmg, dmgCount, -1L);
   }

   /** Our send-to-exp round trip, median; DEFAULT_RTT_MS until measured. */
   public long rtt() {
      return median(rtt, rttCount, DEFAULT_RTT_MS);
   }

   private static long median(long[] ring, int count, long none) {
      int n = Math.min(count, ring.length);
      if (n == 0) return none;
      long[] c = new long[n];
      System.arraycopy(ring, 0, c, 0, n);
      java.util.Arrays.sort(c);
      return c[n / 2];
   }
}
