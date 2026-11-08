package nro.hook.farm;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * DoD (Tàn sát without a skill list): the engine fires the attack with the most damage per second it can afford, never
 * a heal, charge, self-destruct or bind skill, never Kaioken at low HP, and keeps the selected skill when it is close
 * enough (no select packet for a few percent). It waits while dead, loading, on a captcha, without stamina, attacked or eating.
 */
public class FarmSkillTest {
   @Test
   public void onlyPlainAttacksAndNoKaiokenAtLowHp() {
      assertTrue(FarmEngine.farmAttack(1, 4, false));
      assertFalse("a buff", FarmEngine.farmAttack(3, 4, false));
      int[] never = {7, 10, 11, 14, 23};
      for (int i = 0; i < never.length; i++) assertFalse(String.valueOf(never[i]), FarmEngine.farmAttack(1, never[i], false));
      assertTrue(FarmEngine.farmAttack(1, 9, false));
      assertFalse("Kaioken under 30 % HP", FarmEngine.farmAttack(1, 9, true));
   }

   @Test
   public void rateIsDamagePerMillisecondWithFloors() {
      assertEquals(1.0, FarmEngine.rate(1000, 1000), 1e-9);
      assertEquals("cooldown floor 400 ms", 1000 / 400.0, FarmEngine.rate(1000, 100), 1e-9);
      assertEquals("damage floor 1", 1 / 1000.0, FarmEngine.rate(0, 1000), 1e-9);
   }

   @Test
   public void theSelectedSkillStaysWithinSeventyPercentWhenTwoCastsAreAffordable() {
      assertTrue(FarmEngine.keepCurrent(0.7, 1.0, true));
      assertFalse(FarmEngine.keepCurrent(0.69, 1.0, true));
      assertFalse(FarmEngine.keepCurrent(1.0, 1.0, false));
   }

   @Test
   public void medianOfTheRingSoFar() {
      long[] ring = new long[5];
      assertEquals(-1L, FarmEngine.median(ring, 0));
      ring[0] = 30;
      ring[1] = 10;
      ring[2] = 20;
      assertEquals(20L, FarmEngine.median(ring, 3));
      assertEquals("a full ring counts its size, not the count: 0 0 10 20 30", 10L, FarmEngine.median(ring, 9));
   }

   @Test
   public void tanSatWaitsForDeathLoadingCaptchaStaminaAnAttackAndEatingInThatOrder() {
      assertEquals("", FarmEngine.pauseReason(false, false, false, 5, false, false));
      assertEquals("chết", FarmEngine.pauseReason(true, true, true, 0, true, true));
      assertEquals("đang tải map", FarmEngine.pauseReason(false, true, true, 0, true, true));
      assertEquals("captcha", FarmEngine.pauseReason(false, false, true, 0, true, true));
      assertEquals("hết thể lực", FarmEngine.pauseReason(false, false, false, 0, true, true));
      assertEquals("bị tấn công", FarmEngine.pauseReason(false, false, false, 1, true, true));
      assertEquals("ăn đùi gà", FarmEngine.pauseReason(false, false, false, 1, false, true));
   }
}
