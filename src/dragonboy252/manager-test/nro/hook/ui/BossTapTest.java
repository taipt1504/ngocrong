package nro.hook.ui;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/** MOD DP 250: a tap on a boss notice line (right-aligned, 10 px apart from y 50) picks that line. */
public class BossTapTest {
   @Test
   public void picksTheLineUnderTheTap() {
      int[] w = {100, 60};
      assertEquals(0, BossTap.lineAt(750, 55, 800, w));
      assertEquals(1, BossTap.lineAt(790, 65, 800, w));
      assertEquals("left of the short line", -1, BossTap.lineAt(700, 65, 800, w));
      assertEquals("below", -1, BossTap.lineAt(790, 75, 800, w));
   }
}
