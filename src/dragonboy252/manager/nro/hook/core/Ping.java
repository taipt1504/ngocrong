package nro.hook.core;

/**
 * The round trip to the game server as the client sees it, measured on requests the client sends anyway (no packet of
 * its own: mod rule 1): an attack packet to its own exp (CombatCore), a zone list asked to its answer (ZoneCore). The
 * value shown is the median of the last SAMPLES within MAX_AGE_MS, -1 while there is none. It includes the server's
 * handling (about one 50 ms tick for an attack), so it reads a little above an ICMP ping. Game thread only.
 */
public final class Ping {
   static final int SAMPLES = 8;
   static final long MAX_AGE_MS = 120000L;

   private static final long[] ms = new long[SAMPLES];
   private static final long[] at = new long[SAMPLES];
   private static int count;
   private static final long[] scratch = new long[SAMPLES];

   private Ping() {
   }

   /** One round trip of rtt ms, seen at now. */
   public static void sample(long rtt, long now) {
      if (rtt < 0L || rtt > 30000L) {
         return;
      }

      int i = count++ % SAMPLES;
      ms[i] = rtt;
      at[i] = now;
   }

   /** The median of the samples younger than MAX_AGE_MS, -1 none. */
   public static long now(long now) {
      return median(ms, at, Math.min(count, SAMPLES), now, scratch);
   }

   /** Pure part of now. */
   static long median(long[] ms, long[] at, int n, long now, long[] work) {
      int k = 0;
      for (int i = 0; i < n; i++) {
         if (now - at[i] <= MAX_AGE_MS) work[k++] = ms[i];
      }

      if (k == 0) return -1L;
      java.util.Arrays.sort(work, 0, k);
      return work[k / 2];
   }

   /** Tests: forget every sample. */
   static void reset() {
      count = 0;
   }
}
