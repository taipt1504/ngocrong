package nro.hook.pet;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Tự tách hợp thể and Chống mất kết nối (DoD: split a fusion every 2 s at most, MOD DP 250; step 12 px aside then back). */
public class PetCardsTest {
   @Test
   public void splitsAFusionTwoSecondsApart() {
      assertTrue(PetKeeper.unfuseDue(true, 12000L, 10000L));
      assertFalse("not fused", PetKeeper.unfuseDue(false, 20000L, 0L));
      assertFalse("2 s gap", PetKeeper.unfuseDue(true, 11999L, 10000L));
   }

   @Test
   public void stepsAsideAfterTheIdleTimeThenBack() {
      assertFalse(PetKeeper.idleDue(0L, 240000L, 239999L));
      assertTrue(PetKeeper.idleDue(0L, 240000L, 240000L));
      assertEquals(12, PetKeeper.idleStep(0, true));
      assertEquals(-12, PetKeeper.idleStep(0, false));
      assertEquals(-12, PetKeeper.idleStep(12, true));
      assertEquals(12, PetKeeper.idleStep(-12, false));
   }

   /** Item x2 TNSM đệ tử: used only with its icon gone, the time due and one in the bag. */
   @Test
   public void theX2CharmIsUsedOnlyWhenDueAndInTheBag() {
      assertTrue(PetKeeper.x2Due(false, 1000L, 1000L, true));
      assertFalse("still shown", PetKeeper.x2Due(true, 1000L, 0L, true));
      assertFalse("not due", PetKeeper.x2Due(false, 999L, 1000L, true));
      assertFalse("none in the bag", PetKeeper.x2Due(false, 1000L, 0L, false));
   }
}
