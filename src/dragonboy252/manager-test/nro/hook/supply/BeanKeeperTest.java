package nro.hook.supply;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Xin đậu / Cho đậu (user 2026-11-07): ask every 5 min whatever the bag holds, give to every member, no cap. */
public class BeanKeeperTest {
   @Test
   public void asksEveryFiveMinutesAndAFewSeconds() {
      assertEquals(301000L, BeanKeeper.askGap(0));
      assertEquals(321000L, BeanKeeper.askGap(20000));
      assertEquals(301000L, BeanKeeper.askGap(-5));
   }

   @Test
   public void givesToAnyOtherMembersOpenRequest() {
      assertTrue(BeanKeeper.givable(1, 7, 9, 0, 5));
      assertTrue(BeanKeeper.givable(1, 7, 9, 4, 5));
      assertFalse("filled", BeanKeeper.givable(1, 7, 9, 5, 5));
      assertFalse("ours", BeanKeeper.givable(1, 9, 9, 0, 5));
      assertFalse("a chat line", BeanKeeper.givable(0, 7, 9, 0, 5));
   }

   @Test
   public void anEmptyChestOrUnansweredGivesRefill() {
      assertFalse(BeanKeeper.chestEmpty(25, 0));
      assertTrue(BeanKeeper.chestEmpty(0, 0));
      assertTrue(BeanKeeper.chestEmpty(25, BeanKeeper.DONATE_FAILS));
   }

   @Test
   public void noCapOrReserveKeysAnyMore() {
      for (int i = 0; i < BeanKeeper.KEYS.length; i++) {
         assertFalse(BeanKeeper.KEYS[i], BeanKeeper.KEYS[i].equals("donatemax") || BeanKeeper.KEYS[i].equals("donatereserve"));
      }
   }
}
