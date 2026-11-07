package nro.hook.control;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import org.junit.Test;

import nro.mod.TaiptMod;
import nro.mod.auto.ReduceGraphics;

/** Nền (DoD: the background colour set is the one painted; -1 keeps the game's own). */
public class ModOptionsTest {
   @Test
   public void theBackgroundColourIsTheOneSetWithinRgb() {
      ModControl.set("bgcolor", "0");
      assertEquals(0, TaiptMod.backgroundColor);
      ModControl.set("bgcolor", "99999999");
      assertEquals(0xFFFFFF, TaiptMod.backgroundColor);
      ModControl.set("bgcolor", "");
      assertEquals(-1, TaiptMod.backgroundColor);
      assertFalse("-1: the game paints its own background", ReduceGraphics.paintCustomBackground(null));
   }
}
