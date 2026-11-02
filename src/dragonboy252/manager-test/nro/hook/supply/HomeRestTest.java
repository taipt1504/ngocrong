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
   public void theStayEndsHealedOrWhenNothingHeals() {
      assertTrue(HomeRest.stayOver(true, 0L, true, true));
      assertFalse(HomeRest.stayOver(false, HomeRest.STAY_MS - 1L, false, false));
      assertFalse(HomeRest.stayOver(false, HomeRest.STAY_MS, true, false)); // HomeHeal eating the chicken
      assertFalse(HomeRest.stayOver(false, HomeRest.STAY_MS, false, true)); // harvesting the tree
      assertTrue(HomeRest.stayOver(false, HomeRest.STAY_MS, false, false));
   }
}
