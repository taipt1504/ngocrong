package nro.hook.supply;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Auto Đậu Thần as MOD DP 250: ask every 305 s, give every 500 ms, eight eat thresholds, take beans from the chest. */
public class BeanKeeperTest {
   @Test
   public void asksEvery305sAndGivesEvery500msAsDp() {
      assertEquals(305000L, BeanKeeper.CLAN_ASK_MS);
      assertEquals(500L, BeanKeeper.DONATE_GAP_MS);
   }

   @Test
   public void eatsWhenAnyOfTheFourThresholdsIsCrossed() {
      // hp, hpFull, mp, mpFull, hpMin, mpMin, hpPct, mpPct
      assertTrue("HP under its number", BeanKeeper.needs(9, 1000, 1000, 1000, 10, 10, 10, 10));
      assertTrue("KI under its number", BeanKeeper.needs(1000, 1000, 9, 1000, 10, 10, 10, 10));
      assertTrue("HP under 10 %", BeanKeeper.needs(99, 1000, 1000, 1000, 10, 10, 10, 10));
      assertTrue("KI under 10 %", BeanKeeper.needs(1000, 1000, 99, 1000, 10, 10, 10, 10));
      assertFalse("at 10 % is not under", BeanKeeper.needs(100, 1000, 100, 1000, 10, 10, 10, 10));
      assertFalse("all off", BeanKeeper.needs(1, 1000, 1, 1000, 0, 0, 0, 0));
      assertFalse("no KI info: the KI rules wait", BeanKeeper.needs(1000, 1000, 0, 0, 10, 10, 10, 10));
   }

   @Test
   public void takesBeansFromTheChestOnlyAtHomeWithEatOnAndTheBagAtTheReserve() {
      assertTrue(BeanKeeper.takeWanted(true, true, false, 5, 5, 1000));
      assertFalse("away", BeanKeeper.takeWanted(false, true, false, 5, 5, 1000));
      assertFalse("eat off", BeanKeeper.takeWanted(true, false, false, 5, 5, 1000));
      assertFalse("Cho đậu fills the chest", BeanKeeper.takeWanted(true, true, true, 5, 5, 1000));
      assertFalse("bag above reserve", BeanKeeper.takeWanted(true, true, false, 6, 5, 1000));
      assertFalse("one stack a second", BeanKeeper.takeWanted(true, true, false, 5, 5, 999));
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
