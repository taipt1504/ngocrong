package org.microemu.app.ui.swing;

import static org.junit.Assert.assertEquals;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import org.junit.BeforeClass;
import org.junit.Test;
import org.microemu.app.HeadlessEmulatorContext;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.DeviceImpl;
import org.microemu.device.j2se.J2SEDevice;
import org.microemu.device.j2se.J2SEDisplayGraphics;
import org.microemu.device.j2se.J2SEMutableImage;

/** Render scale, letterbox and the pixel paths under the scale (docs/design/client-ui.md 3.1.1, 4.5). */
public class RenderScaleTest {
   @BeforeClass
   public static void device() throws Exception {
      System.setProperty("java.awt.headless", "true");
      DeviceFactory.setDevice(DeviceImpl.create(new HeadlessEmulatorContext(null), RenderScaleTest.class.getClassLoader(),
         "org/microemu/device/resizable/device.xml", J2SEDevice.class));
   }

   @Test
   public void theScaleIsTheLargestWholeNumberThatFitsFromOneToThree() {
      assertEquals(1, SwingDisplayComponent.renderScale(480, 320, 480, 320));
      assertEquals(1, SwingDisplayComponent.renderScale(959, 700, 480, 320)); // not yet twice as wide
      assertEquals(2, SwingDisplayComponent.renderScale(960, 640, 480, 320));
      assertEquals(2, SwingDisplayComponent.renderScale(1500, 700, 480, 320)); // the height decides
      assertEquals(3, SwingDisplayComponent.renderScale(3000, 2000, 480, 320)); // capped
      assertEquals(1, SwingDisplayComponent.renderScale(200, 150, 480, 320)); // a small grid tile
      assertEquals(1, SwingDisplayComponent.renderScale(100, 100, 0, 0));
   }

   @Test
   public void anImageThatFitsIsDrawnAtAWholeMultipleWithLetterbox() {
      assertEquals(new Rectangle(10, 5, 480, 320), SwingDisplayComponent.imageBounds(500, 330, 480, 320));
      assertEquals(new Rectangle(20, 30, 960, 640), SwingDisplayComponent.imageBounds(1000, 700, 960, 640));
      // a front image of the old scale right after a resize: a whole multiple too
      assertEquals(new Rectangle(20, 30, 960, 640), SwingDisplayComponent.imageBounds(1000, 700, 480, 320));
   }

   @Test
   public void anImageLargerThanItsAreaIsShrunkKeepingItsRatio() {
      Rectangle r = SwingDisplayComponent.imageBounds(240, 240, 480, 320);
      assertEquals(240, r.width);
      assertEquals(160, r.height);
      assertEquals(40, r.y);
   }

   @Test
   public void aClickMapsBackToTheLogicalPixelAtEveryScale() {
      int lw = 480;
      for (int s = 1; s <= 3; s++) {
         Rectangle r = SwingDisplayComponent.imageBounds(lw * s + 37, 400 * s, lw * s, 320 * s);
         for (int x = 0; x < lw; x += 7) {
            for (int d = 0; d < s; d++) {
               assertEquals("s=" + s, x, SwingDisplayComponent.toLogical(r.x + x * s + d, r.x, r.width, lw));
            }
         }

         assertEquals(0, SwingDisplayComponent.toLogical(r.x - 5, r.x, r.width, lw)); // in the letterbox: the edge
         assertEquals(lw - 1, SwingDisplayComponent.toLogical(r.x + r.width + 5, r.x, r.width, lw));
      }

      Rectangle shrunk = SwingDisplayComponent.imageBounds(240, 160, 480, 320); // a tile half the size
      assertEquals(100, SwingDisplayComponent.toLogical(shrunk.x + 50, shrunk.x, shrunk.width, lw));
   }

   @Test
   public void fillRectDrawRgbAndCopyAreaGiveTheSamePixelsScaled() {
      BufferedImage one = paint(1);
      for (int s = 2; s <= 3; s++) {
         BufferedImage big = paint(s);
         for (int y = 0; y < 24; y++) {
            for (int x = 0; x < 32; x++) {
               for (int d = 0; d < s; d++) {
                  assertEquals("s=" + s + " at " + x + "," + y, Integer.toHexString(one.getRGB(x, y)),
                     Integer.toHexString(big.getRGB(x * s + d, y * s + d)));
               }
            }
         }
      }
   }

   private static BufferedImage paint(int s) {
      J2SEMutableImage img = new J2SEMutableImage(32 * s, 24 * s);
      Graphics2D g2 = (Graphics2D)img.getImage().getGraphics();
      g2.scale(s, s);
      J2SEDisplayGraphics g = new J2SEDisplayGraphics(g2, img);
      g.setColor(0x102030);
      g.fillRect(0, 0, 32, 24);
      g.setColor(0xE5484D);
      g.fillRect(2, 3, 5, 4);
      int[] rgb = new int[6 * 3];
      for (int i = 0; i < rgb.length; i++) {
         rgb[i] = 0xFF000000 | (i * 0x0A0B0C);
      }

      g.drawRGB(rgb, 0, 6, 10, 2, 6, 3, false);
      g.copyArea(2, 3, 5, 4, 20, 10, 20); // TOP | LEFT
      return (BufferedImage)img.getImage();
   }
}
