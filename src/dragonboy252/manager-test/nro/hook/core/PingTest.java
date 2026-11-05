package nro.hook.core;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class PingTest {
   @Test
   public void theMedianOfTheRecentSamples() {
      long[] ms = {80, 120, 95, 300};
      long[] at = {1000, 2000, 3000, 4000};
      long[] w = new long[8];
      assertEquals(120L, Ping.median(ms, at, 4, 5000, w));
      assertEquals("only the samples younger than 2 min", 300L, Ping.median(ms, at, 4, 3001 + Ping.MAX_AGE_MS, w));
      assertEquals("none", -1L, Ping.median(ms, at, 4, 10000 + Ping.MAX_AGE_MS, w));
   }
}
