package nro.mod.auto;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/** Up đệ Kaioken (DoD, user 2026-11-07 "as coded"): the master bounces in place once a second, standing and free. */
public class AutoKaiokenTest {
   @Test
   public void bouncesOnceASecondWhenStandingAndFree() {
      assertTrue(AutoKaioken.bounceDue(2000L, 1000L, 1, false));
      assertFalse("1 s gap", AutoKaioken.bounceDue(1999L, 1000L, 1, false));
      assertFalse("in the air", AutoKaioken.bounceDue(2000L, 1000L, 3, false));
      assertFalse("move locked", AutoKaioken.bounceDue(2000L, 1000L, 1, true));
   }
}
