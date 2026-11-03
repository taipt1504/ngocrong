package org.microemu.device.j2se;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.awt.Font;

import org.junit.After;
import org.junit.Test;

/**
 * The bundled font of the new UI's text (BundledFont): it covers Vietnamese, Bold comes from its own file, and a font
 * that cannot be read falls back to the system font instead of leaving the slot without metrics.
 */
public class BundledFontTest {
   private static final String VI = "Làng Aru [0] - Khu: 5 · Đổi khu · Hồi sinh · Ổ Ễ ỹ ặ ữ ợ ừ Ỷ đ Đ 0123456789";

   @After
   public void restore() {
      BundledFont.reset("/org/microemu/fonts/");
   }

   @Test
   public void coversVietnameseInBothWeights() {
      Font regular = BundledFont.get(BundledFont.NAME, Font.PLAIN, 12);
      Font bold = BundledFont.get(BundledFont.NAME, Font.BOLD, 12);
      assertNotNull(regular);
      assertNotNull(bold);
      assertEquals(-1, regular.canDisplayUpTo(VI));
      assertEquals(-1, bold.canDisplayUpTo(VI));
      assertEquals("Be Vietnam Pro", regular.getFamily());
      assertTrue(bold.getFontName().indexOf("Bold") >= 0);
      assertEquals(12f, regular.getSize2D(), 0f);
      assertNull("another family keeps its system font", BundledFont.get("Monospaced", Font.PLAIN, 12));
   }

   @Test
   public void anUnreadableFileFallsBackToTheSystemFont() {
      BundledFont.reset("/no/such/dir/");
      assertNull(BundledFont.get(BundledFont.NAME, Font.PLAIN, 12));
      J2SESystemFont f = new J2SESystemFont(BundledFont.NAME, "plain", 12, true);
      assertTrue("metrics from the system font", f.getHeight() > 0 && f.stringWidth(VI) > 0);
      assertEquals("the logical SansSerif", "SansSerif", f.getFont().getName());
   }

   @Test
   public void theDeviceFontOfTheProportionalFaceIsTheBundledOne() {
      J2SESystemFont f = new J2SESystemFont(BundledFont.NAME, "bold", 14, true);
      assertEquals("Be Vietnam Pro", f.getFont().getFamily());
      assertTrue(f.getFont().getFontName().indexOf("Bold") >= 0);
   }
}
