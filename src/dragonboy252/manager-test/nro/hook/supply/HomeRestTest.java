package nro.hook.supply;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Về nhà hồi phục (FEATURES.md C1): when it goes home, when it only reports, when it ends. */
public class HomeRestTest {
   private static final long LONG = HomeRest.EVERY_MS;

   @Test
   public void goesOnlyWhenFightingLowAndOutOfBeans() {
      assertEquals(HomeRest.GO, HomeRest.decide(true, true, true, true, false, false, LONG, false));
      assertEquals(HomeRest.NONE, HomeRest.decide(false, true, true, true, false, false, LONG, false)); // eatbean off
      assertEquals(HomeRest.NONE, HomeRest.decide(true, false, true, true, false, false, LONG, false)); // no attack owner
      assertEquals(HomeRest.NONE, HomeRest.decide(true, true, false, true, false, false, LONG, false)); // HP and KI fine
      assertEquals(HomeRest.NONE, HomeRest.decide(true, true, true, false, false, false, LONG, false)); // a bean to eat
      assertEquals(HomeRest.NONE, HomeRest.decide(true, true, true, true, true, false, LONG, false)); // clan beans may come
      assertEquals(HomeRest.NONE, HomeRest.decide(true, true, true, true, false, true, LONG, false)); // home, dead, a trip
   }

   @Test
   public void atMostOncePerTenMinutesThenOnlyReports() {
      assertEquals(HomeRest.NONE, HomeRest.decide(true, true, true, true, false, false, LONG - 1L, false));
      assertEquals(HomeRest.REPORT, HomeRest.decide(true, true, true, true, false, false, LONG, true));
   }

   @Test
   public void endsWhenEatbeanGoesOffOrOnDeath() {
      assertFalse(HomeRest.abort(true, false));
      assertTrue(HomeRest.abort(false, false)); // Dừng tất cả turns eatbean off
      assertTrue(HomeRest.abort(true, true));
   }

   @Test
   public void theStockBeanRuleGoesHomeTooWhileAnOwnerFights() {
      assertTrue(HomeRest.active(true, false, false)); // eatbean on: its own rule, as before
      assertTrue(HomeRest.active(false, true, true)); // eatbean off, TDLT on, Tàn sát fights: the stock rule (run V1)
      assertFalse(HomeRest.active(false, true, false)); // the owner stopped (Dừng tất cả turns farm off): the trip ends
      assertFalse(HomeRest.active(false, false, true)); // no TDLT: the stock client eats nothing by itself
      // the trip holds the body above the farm, whose claim stays: still active at every step of the trip
      assertFalse(HomeRest.abort(HomeRest.active(false, true, true), false));
      assertEquals(HomeRest.STOCK_PCT, HomeRest.pct(false, 35));
      assertEquals(35, HomeRest.pct(true, 35));
      assertTrue(HomeRest.noBeans(false, 0, 5)); // the stock rule: an empty bag, no reserve
      assertFalse(HomeRest.noBeans(false, 1, 5));
      assertTrue(HomeRest.noBeans(true, 5, 5)); // eatbean: at or under beanreserve
   }

   @Test
   public void theStockRuleAsksTheClanAsTheStockAutoPlayWould() {
      assertTrue(BeanKeeper.stockAsk(true, true, 0, 12000L));
      assertFalse(BeanKeeper.stockAsk(true, true, 0, 11999L)); // at most once per 12 s
      assertFalse(BeanKeeper.stockAsk(true, true, 1, 12000L)); // a bean left
      assertFalse(BeanKeeper.stockAsk(true, false, 0, 12000L)); // no owner holds the stock auto-play off
      assertFalse(BeanKeeper.stockAsk(false, true, 0, 12000L)); // eatbean on or no TDLT: eatStep or nobody asks
   }

   @Test
   public void theStayEndsHealedOrWhenNothingHeals() {
      assertTrue(HomeRest.stayOver(true, 0L, true, true));
      assertFalse(HomeRest.stayOver(false, HomeRest.STAY_MS - 1L, false, false));
      assertFalse(HomeRest.stayOver(false, HomeRest.STAY_MS, true, false)); // HomeHeal eating the chicken
      assertFalse(HomeRest.stayOver(false, HomeRest.STAY_MS, false, true)); // harvesting the tree
      assertTrue(HomeRest.stayOver(false, HomeRest.STAY_MS, false, false));
   }
}
