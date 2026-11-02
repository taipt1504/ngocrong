package nro.hook.item;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import nro.hook.core.EventBus;
import nro.net.Cmd;
import org.junit.Before;
import org.junit.Test;

/** ItemCore (FEATURES.md 4.6, P1.6): one item clock, 1.5 s apart, after the server's reply, TDLT first. */
public class ItemCoreTest {
   @Before
   public void fresh() {
      EventBus.drain();
      ItemCore.reset();
   }

   private static void reply() {
      EventBus.post(Cmd.BAG, 0, 0, null);
      EventBus.drain();
   }

   @Test
   public void freeAtStartThenOneAndAHalfSecondsAfterAUseAndItsReply() {
      assertTrue(ItemCore.free(ItemCore.BUFF, 100000L));
      ItemCore.sent(100000L); // any use: ours, the stock bean, a tap by hand
      reply();
      assertFalse(ItemCore.free(ItemCore.BUFF, 101499L));
      assertTrue(ItemCore.free(ItemCore.BUFF, 101500L));
   }

   @Test
   public void noReplyWaitsUpToFiveSeconds() {
      ItemCore.sent(0L);
      assertFalse(ItemCore.free(ItemCore.BUFF, 1500L));
      assertFalse(ItemCore.free(ItemCore.BUFF, 4999L));
      assertTrue(ItemCore.free(ItemCore.BUFF, 5000L)); // a lost reply never stops the items for good
   }

   @Test
   public void aReplyBeforeTheUseIsNotItsReply() {
      reply();
      ItemCore.sent(0L);
      assertFalse(ItemCore.free(ItemCore.TDLT, 2000L));
      reply();
      assertTrue(ItemCore.free(ItemCore.TDLT, 2000L));
   }

   @Test
   public void aHigherOwnerWaitingGoesFirst() {
      ItemCore.sent(0L);
      ItemCore.want(ItemCore.TDLT, 1400L); // refused: too soon
      reply();
      assertFalse(ItemCore.free(ItemCore.CAPSULE, 1500L));
      assertFalse(ItemCore.free(ItemCore.BUFF, 1500L));
      assertTrue(ItemCore.free(ItemCore.TDLT, 1500L));
      assertTrue(ItemCore.free(ItemCore.CAPSULE, 1400L + ItemCore.WANT_MS)); // a want not renewed is gone
   }

   /** A long run of Viên Capsule kì bí (the server answering at once) never keeps TDLT or a buff waiting long. */
   @Test
   public void capsulesNeverStarveTheOthers() {
      long tdltAt = -1L;
      long buffAt = -1L;
      int capsules = 0;
      for (long now = 10000L; now < 70000L; now += 20L) { // a frame every 20 ms; the owners in the hook's order
         if (buffAt < 0L && now >= 20000L) {
            if (ItemCore.free(ItemCore.BUFF, now)) {
               ItemCore.sent(now);
               reply();
               buffAt = now;
            } else {
               ItemCore.want(ItemCore.BUFF, now);
            }
         }

         if (ItemCore.free(ItemCore.CAPSULE, now)) {
            ItemCore.sent(now);
            reply();
            capsules++;
         }

         if (tdltAt < 0L && now >= 20000L) {
            if (ItemCore.free(ItemCore.TDLT, now)) {
               ItemCore.sent(now);
               reply();
               tdltAt = now;
            } else {
               ItemCore.want(ItemCore.TDLT, now);
            }
         }
      }

      assertTrue("tdlt at " + tdltAt, tdltAt >= 20000L && tdltAt <= 21500L);
      assertTrue("buff at " + buffAt, buffAt > tdltAt && buffAt <= tdltAt + 1500L);
      assertTrue("capsules " + capsules, capsules >= 35 && capsules <= 40); // 60 s at one per 1.5 s, two slots lent
   }

   @Test
   public void neverTwoUsesWithinOneAndAHalfSeconds() {
      long last = -100000L;
      for (long now = 0L; now < 30000L; now += 16L) {
         for (int p = 0; p <= ItemCore.CAPSULE; p++) {
            if (ItemCore.free(p, now)) {
               assertTrue(now - last >= ItemCore.SPACING_MS);
               ItemCore.sent(now);
               reply();
               last = now;
            }
         }
      }

      assertEquals(true, last > 0L);
   }
}
