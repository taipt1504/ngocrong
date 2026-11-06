package nro.hook.pet;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Tự tách hợp thể and Chống mất kết nối (DoD: split a fusion every 10 s at most; step 12 px aside then back). */
public class PetCardsTest {
   @Test
   public void splitsAFusionTenSecondsApart() {
      assertTrue(PetKeeper.unfuseDue(true, 20000L, 10000L));
      assertFalse("not fused", PetKeeper.unfuseDue(false, 20000L, 0L));
      assertFalse("10 s gap", PetKeeper.unfuseDue(true, 19999L, 10000L));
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
}
