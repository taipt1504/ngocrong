package nro.hook.pet;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

/** PET_INFO -107 (FEATURES.md X18, E16): at most one ask per 5 min, once more after our PET_STATUS. */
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
   public void atMostOncePerFiveMinutes() {
      int n = asks(1000000L, 1000000L + 30L * 60000L, true); // 30 min, no reply ever (a lost reply)
      assertEquals(6, n); // 0, 5, 10, 15, 20, 25 min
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

   @Test
   public void onceMoreAfterOurPetStatus() {
      long t = 5000000L;
      assertTrue(PetInfoSource.ask(t, true, true));
      PetInfoSource.afterStatus(t + 1000L);
      assertEquals(1, asks(t + 1, t + 60000L, true)); // the follow-up, 2 s after the status
      assertFalse(PetInfoSource.ask(t + 3000L, true, true));
   }

   @Test
   public void noFollowUpWhenAnInfoCameMeanwhile() {
      long t = 5000000L;
      PetInfoSource.onInfo(t);
      PetInfoSource.afterStatus(t + 1000L);
      PetInfoSource.onInfo(t + 1500L);
      assertEquals(0, asks(t + 1500L, t + 60000L, true));
   }

   /** A new session asks at once, whatever the session before asked (E2E petunfuse 2026-11-07). */
   @Test
   public void afterALogoutTheNextSessionAsksAtOnce() {
      PetInfoSource.reset();
      assertTrue(PetInfoSource.ask(1000000L, true, true));
      assertFalse("asked: not again within 5 min", PetInfoSource.ask(1000000L + 60000L, true, true));
      PetInfoSource.offline();
      assertTrue(PetInfoSource.ask(1000000L + 61000L, true, true));
      assertFalse("nothing known of the pet yet", PetKeeper.petKnown(PetInfoSource.infoAt()));
   }
}
