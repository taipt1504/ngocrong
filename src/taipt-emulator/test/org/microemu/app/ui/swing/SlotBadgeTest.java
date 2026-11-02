package org.microemu.app.ui.swing;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;

import javax.imageio.ImageIO;

import org.junit.Test;

/**
 * The status strip on each slot (docs/design/client-ui.md 3.5.2): alias, place, HP and alerts, colour never alone;
 * drawn by Swing above the game image. A 2 x 2 grid of strips over stand-in slots goes to build/slot-shots (not in
 * git) for review: headless, no window, made-up aliases.
 */
public class SlotBadgeTest {
   @Test
   public void textAndWords() {
      SlotBadge b = new SlotBadge(SlotBadge.State.IN_GAME, "Farm 1", "Map 12 K5", 82, SlotBadge.CAPTCHA);
      assertEquals("Farm 1   Map 12 K5   HP 82%", b.text());
      assertTrue(b.describe().startsWith("Trong game"));
      assertTrue(b.describe().contains("captcha"));
      assertEquals("HP only in game", "Slot 2", new SlotBadge(SlotBadge.State.LOGGING_IN, "Slot 2", "", 50, 0).text());
      assertEquals("Đang đăng nhập", new SlotBadge(SlotBadge.State.LOGGING_IN, "x", "", -1, 0).describe());
      assertEquals(new SlotBadge(SlotBadge.State.IN_GAME, "a", "p", 1, 0), new SlotBadge(SlotBadge.State.IN_GAME, "a", "p", 1, 0));
      assertNotEquals(new SlotBadge(SlotBadge.State.IN_GAME, "a", "p", 1, 0), new SlotBadge(SlotBadge.State.IN_GAME, "a", "p", 2, 0));
      assertEquals(SlotBadge.State.IDLE, new SlotBadge(null, null, null, -1, 0).state);
   }

   @Test
   public void everyStateHasItsOwnDotColour() {
      assertEquals(SlotBadgeStrip.OK, SlotBadgeStrip.dot(SlotBadge.State.IN_GAME));
      assertEquals(SlotBadgeStrip.WARN, SlotBadgeStrip.dot(SlotBadge.State.LOGGING_IN));
      assertEquals(SlotBadgeStrip.DANGER, SlotBadgeStrip.dot(SlotBadge.State.DISCONNECTED));
      assertEquals(SlotBadgeStrip.DANGER, SlotBadgeStrip.dot(SlotBadge.State.ERROR));
      assertEquals(SlotBadgeStrip.IDLE, SlotBadgeStrip.dot(SlotBadge.State.IDLE));
   }

   @Test
   public void zoomStripKeepsTheTilesUsable() {
      assertEquals(140, MultiScreenPanel.zoomStripWidth(400));
      assertEquals(240, MultiScreenPanel.zoomStripWidth(1200));
      assertEquals(260, MultiScreenPanel.zoomStripWidth(3000));
   }

   @Test
   public void stripsOnAFourSlotGridToPng() throws Exception {
      SlotBadge[] badges = {
         new SlotBadge(SlotBadge.State.IN_GAME, "Farm 1", "Map 12 K5", 82, 0),
         new SlotBadge(SlotBadge.State.LOGGING_IN, "Up đệ", "", -1, 0),
         new SlotBadge(SlotBadge.State.IN_GAME, "Săn boss", "Map 5 K2", 23, SlotBadge.CAPTCHA | SlotBadge.LOW_HP),
         new SlotBadge(SlotBadge.State.DISCONNECTED, "Slot 4", "", -1, 0),
      };
      int tw = 360;
      int th = 260;
      BufferedImage img = new BufferedImage(2 * tw + 12, 2 * th + 12, BufferedImage.TYPE_INT_RGB);
      Graphics2D g = img.createGraphics();
      g.setColor(new Color(18, 20, 26));
      g.fillRect(0, 0, img.getWidth(), img.getHeight());
      for (int i = 0; i < 4; i++) {
         int x = 4 + i % 2 * (tw + 4);
         int y = 4 + i / 2 * (th + 4);
         g.setColor(new Color(32, 35, 43)); // the header
         g.fillRect(x, y, tw, 20);
         g.setColor(new Color(0x6FB7E9)); // stand-in game image, letterboxed
         g.fillRect(x + 20, y + 22, tw - 40, th - 24);
         g.setColor(i == 0 ? new Color(0xFFC83D) : i == 2 ? SlotBadgeStrip.DANGER : new Color(50, 53, 62));
         g.drawRect(x, y, tw - 1, th - 1);
         if (i == 0 || i == 2) {
            g.drawRect(x + 1, y + 1, tw - 3, th - 3);
         }

         SlotBadgeStrip s = new SlotBadgeStrip(i + 1);
         s.setBadge(badges[i]);
         s.setSize(tw - 90, 18); // the header's buttons keep their right part
         Graphics2D sg = (Graphics2D)g.create(x + 6, y + 1, tw - 90, 18);
         s.paint(sg);
         sg.dispose();
         assertTrue(s.getToolTipText().startsWith("Tab " + (i + 1) + ": "));
      }

      g.dispose();
      File dir = new File(System.getProperty("nro.slotshots", "build/slot-shots"));
      dir.mkdirs();
      assertTrue(ImageIO.write(img, "png", new File(dir, "grid-4.png")));
      // the dot of slot 1 is the in-game colour
      assertEquals(SlotBadgeStrip.OK.getRGB(), img.getRGB(4 + 6 + 2 + 4, 4 + 1 + 9));
   }

   @Test
   public void aLongTextIsCutWithAnEllipsis() {
      BufferedImage img = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
      Graphics2D g = img.createGraphics();
      java.awt.FontMetrics fm = g.getFontMetrics(new java.awt.Font("SansSerif", java.awt.Font.PLAIN, 11));
      String cut = SlotBadgeStrip.fit(fm, "Một tên gợi nhớ rất dài   Map 12 K5   HP 82%", 80);
      assertTrue(cut.endsWith("…"));
      assertTrue(fm.stringWidth(cut) <= 80);
      assertEquals("", SlotBadgeStrip.fit(fm, "abc", 0));
      assertFalse(SlotBadgeStrip.fit(fm, "abc", 200).endsWith("…"));
      g.dispose();
   }
}
