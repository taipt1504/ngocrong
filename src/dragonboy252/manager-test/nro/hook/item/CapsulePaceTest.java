package nro.hook.item;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Viên Capsule kì bí (FEATURES.md X22): one open per server reply, then 1-2 s, never the old 300 ms. */
public class CapsulePaceTest {
   @Test
   public void opensOneThenWaitsForTheReplyThenOneToTwoSeconds() {
      BuffScheduler.set("itemusems", "");
      BuffScheduler.set("itemusems", "380");
      assertTrue(BuffScheduler.capsuleDue(10000, 5, false, 0));
      assertFalse(BuffScheduler.capsuleDue(10300, 5, false, 0)); // no reply yet: nothing more
      assertFalse(BuffScheduler.capsuleDue(12000, 5, false, 0));
      assertFalse(BuffScheduler.capsuleDue(12100, 4, false, 0.5)); // the reply: next one 1 000 + 500 ms later
      assertFalse(BuffScheduler.capsuleDue(13599, 4, false, 0));
      assertTrue(BuffScheduler.capsuleDue(13600, 4, false, 0));
   }

   @Test
   public void atMostOneOpenASecondWhateverTheReplies() {
      BuffScheduler.set("itemusems", "");
      BuffScheduler.set("itemusems", "380");
      int opened = 0;
      int count = 1000;
      for (long now = 0; now < 60000; now += 20) { // a frame every 20 ms, the server answers at once
         if (BuffScheduler.capsuleDue(now, count, false, 0)) {
            opened++;
            count--;
         }
      }
      assertTrue("opened " + opened, opened <= 60 && opened >= 30);
   }

   @Test
   public void noReplyWithinFiveSecondsCountsAsOne() {
      BuffScheduler.set("itemusems", "");
      BuffScheduler.set("itemusems", "380");
      assertTrue(BuffScheduler.capsuleDue(0, 3, false, 0));
      assertFalse(BuffScheduler.capsuleDue(4999, 3, false, 0));
      assertFalse(BuffScheduler.capsuleDue(5000, 3, false, 0)); // given up waiting: 1 s more
      assertTrue(BuffScheduler.capsuleDue(6000, 3, false, 0));
   }

   @Test
   public void noneWithAFullBagOrNoCapsule() {
      BuffScheduler.set("itemusems", "");
      BuffScheduler.set("itemusems", "380");
      assertFalse(BuffScheduler.capsuleDue(0, 3, true, 0));
      assertFalse(BuffScheduler.capsuleDue(0, 0, false, 0));
      assertTrue(BuffScheduler.capsuleDue(0, 3, false, 0));
   }

   @Test
   public void notOpenedWhenNotChosen() {
      BuffScheduler.set("itemusems", "381:5000");
      assertFalse(BuffScheduler.capsuleDue(100000, 5, false, 0));
      BuffScheduler.set("itemusems", "");
   }
}
