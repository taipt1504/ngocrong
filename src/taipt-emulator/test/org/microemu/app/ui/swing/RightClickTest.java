package org.microemu.app.ui.swing;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/** The right click's key code (SwingDisplayComponentMouseListener.rightClickCode), decoded by the game's UiKeys. */
public class RightClickTest {
   @Test
   public void theCodeCarriesThePoint() {
      // the game's UiKeysTest pins the same number (RIGHT_100_200)
      assertEquals(-268845256, SwingDisplayComponentMouseListener.rightClickCode(100, 200));
      assertEquals(-0x10000000, SwingDisplayComponentMouseListener.rightClickCode(0, 0));
      assertEquals("clamped to 0..4095", -0x10000000 - 0xFFFFFF, SwingDisplayComponentMouseListener.rightClickCode(9999, 9999));
      assertEquals(-0x10000000, SwingDisplayComponentMouseListener.rightClickCode(-3, -3));
   }
}
