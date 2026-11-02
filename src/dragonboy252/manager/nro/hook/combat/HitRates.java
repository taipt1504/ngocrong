package nro.hook.combat;

/**
 * Who takes a target's HP, from its HP each frame (a char, a boss: no MOB_HP for chars, so read every frame): a drop
 * in the frame of an own exp (CombatCore.ownExpAt: a PLAYER_UP_EXP of any type with an HP drop of our target) within LAND_MS of our send is our damage
 * (median of the last samples), any other drop is the other players' (an exponentially decayed rate, TAU_MS). The
 * drop and the exp come in either order within a frame or two (as CombatCore's trace found): a drop booked to the
 * others is moved to ours when an own exp follows within SAME_FRAME_MS. Also
 * the round trip of our hits (send to own exp). Pure: the caller passes the values. Game thread only.
 */
public final class HitRates {
   /** The other players' rate forgets a drop with this time constant. */
   public static final double TAU_MS = 2000.0;
   static final long LAND_MS = 800L;
   /** The own exp and the HP drop of our hit come in the same frame; a frame is at most this long. */
   static final long SAME_FRAME_MS = 100L;
   static final long DEFAULT_RTT_MS = 200L;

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

   /** A new target: everything about the old one is forgotten (our damage and round trip stay). */
   public void target(long hp) {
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
      }

      if (dropped) {
         long d = lastHp - hp;
         if (ownNow) {
            dmg[dmgCount++ % dmg.length] = d;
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
