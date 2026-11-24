package nro.hook.pet;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

/** PET_INFO -107 as MOD DP 250: at most one ask per second while a feature wants it, none without a pet. */
public class PetInfoSourceTest {
   @Before
   public void fresh() {
      PetInfoSource.reset();
   }

   private static int asks(long from, long to, boolean wanted) {
      int n = 0;
      for (long now = from; now < to; now += 50L) { // asked every frame
         if (PetInfoSource.ask(now, wanted, true)) {
            n++;
         }
      }

      return n;
   }

   @Test
   public void atMostOncePerSecond() {
      assertEquals(10, asks(1000000L, 1000000L + 10000L, true)); // no reply ever (a lost reply)
   }

   @Test
   public void noneUnlessAFeatureWantsItOrWithoutAPet() {
      assertEquals(0, asks(1000000L, 1000000L + 20L * 60000L, false));
      assertFalse(PetInfoSource.ask(1000000L, true, false));
   }

   @Test
   public void anInfoTheServerSentCountsAsFresh() {
      long t = 5000000L;
      PetInfoSource.onInfo(t); // the stock panel or a push
      assertEquals(0, asks(t, t + PetInfoSource.EVERY_MS, true));
      assertTrue(PetInfoSource.ask(t + PetInfoSource.EVERY_MS, true, true));
   }

   /** A new session asks at once (E2E petunfuse 2026-11-07). */
   @Test
   public void afterALogoutTheNextSessionAsksAtOnce() {
      assertTrue(PetInfoSource.ask(1000000L, true, true));
      assertFalse("asked: not again within 1 s", PetInfoSource.ask(1000000L + 500L, true, true));
      PetInfoSource.offline();
      assertTrue(PetInfoSource.ask(1000000L + 600L, true, true));
      assertFalse("nothing known of the pet yet", PetKeeper.petKnown(PetInfoSource.infoAt()));
   }
}
