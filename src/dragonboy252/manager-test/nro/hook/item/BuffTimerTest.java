package nro.hook.item;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class BuffTimerTest {
   private static final int NONE = -1;

   private static BuffTimer timer(long bufferMs) {
      BuffTimer t = new BuffTimer(381);
      t.bufferMs = bufferMs;
      return t;
   }

   @Test
   public void neverUsesWhileTheEffectIsActive() {
      BuffTimer t = timer(5000);
      assertFalse(t.step(0, 120, true, "", true, 0));
      assertEquals("active:120", t.status());
   }

   @Test
   public void usesAfterExpiryPlusBufferPlusRandom() {
      BuffTimer t = timer(5000);
      t.step(0, 1, true, "", true, 0.5);
      assertFalse(t.step(1000, NONE, true, "", true, 0.5)); // due = 1000 + 5000 + 1500
      assertFalse(t.step(7499, NONE, true, "", true, 0.9));
      assertTrue(t.step(7500, NONE, true, "", true, 0.9));
   }

   @Test
   public void firstUseDoesNotWaitTheBuffer() {
      BuffTimer t = timer(300000); // detector: 5 min after the icon ends, not before the first use
      assertTrue(t.step(0, NONE, true, "", true, 0));
   }

   @Test
   public void randomPartIsAtMostThreeSeconds() {
      BuffTimer t = timer(0);
      assertFalse(t.step(0, NONE, true, "", true, 0.999));
      assertFalse(t.step(2996, NONE, true, "", true, 0));
      assertTrue(t.step(2997, NONE, true, "", true, 0));
   }

   @Test
   public void waitsForTheIconAfterUsingAndDoesNotUseTwice() {
      BuffTimer t = timer(0);
      assertTrue(t.step(0, NONE, true, "", true, 0)); // no buffer, no random: due at once
      assertFalse(t.step(5000, NONE, true, "", true, 0));
      assertEquals("confirm", t.status());
      assertFalse(t.step(6000, 600, true, "", true, 0)); // icon arrived
      assertEquals("active:600", t.status());
   }

   @Test
   public void stopsAfterThreeUsesWithoutAnIcon() {
      BuffTimer t = timer(0);
      long now = 0;
      for (int i = 0; i < 3; i++) {
         assertTrue("use " + i, t.step(now, NONE, true, "", true, 0));
         now += BuffTimer.CONFIRM_MS;
      }
      assertFalse(t.step(now, NONE, true, "", true, 0));
      assertEquals("need:server không nhận", t.status());
      assertFalse(t.step(now + 100000, NONE, true, "", true, 0));
   }

   @Test
   public void reportsMissingItemAndBlockedReasons() {
      BuffTimer t = timer(0);
      t.step(0, NONE, false, "", true, 0);
      assertFalse(t.step(0, NONE, false, "", true, 0));
      assertEquals("need:item 381", t.status());
      assertFalse(t.step(0, NONE, true, "chết", true, 0));
      assertEquals("idle:chết", t.status());
      assertFalse(t.step(0, NONE, true, "", false, 0));
      assertTrue(t.step(0, NONE, true, "", true, 0));
   }

   @Test
   public void resetForgetsAStop() {
      BuffTimer t = timer(0);
      for (int i = 0; i <= 3; i++) {
         t.step(i * BuffTimer.CONFIRM_MS, NONE, true, "", true, 0);
      }
      assertEquals("need:server không nhận", t.status());
      t.reset();
      assertTrue(t.step(0, NONE, true, "", true, 0));
   }

   private static BuffTimer stopped() {
      BuffTimer t = timer(0);
      for (int i = 0; i <= 3; i++) {
         t.step(i * BuffTimer.CONFIRM_MS, NONE, true, "", true, 0);
      }
      assertEquals("need:server không nhận", t.status());
      return t;
   }

   @Test
   public void applyingAgainRevivesOnlyAStoppedTimer() {
      BuffTimer t = stopped();
      t.revive();
      assertTrue(t.step(100000, NONE, true, "", true, 0));
      t.revive(); // a running timer keeps waiting for its icon: no second use
      assertFalse(t.step(100001, NONE, true, "", true, 0));
      assertEquals("confirm", t.status());
   }

   @Test
   public void theItemShowingUpAgainRevivesAStoppedTimer() {
      BuffTimer t = stopped();
      assertFalse(t.step(100000, NONE, true, "", true, 0)); // still there: stays stopped
      assertFalse(t.step(101000, NONE, false, "", true, 0)); // gone
      assertTrue(t.step(102000, NONE, true, "", true, 0)); // back in the bag
   }
}
