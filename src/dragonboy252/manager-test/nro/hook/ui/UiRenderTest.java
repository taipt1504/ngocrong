package nro.hook.ui;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintStream;

import javax.imageio.ImageIO;
import javax.microedition.lcdui.Graphics;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;
import org.microemu.app.HeadlessEmulatorContext;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.DeviceImpl;
import org.microemu.device.j2se.J2SEDevice;
import org.microemu.device.j2se.J2SEDisplayGraphics;
import org.microemu.device.j2se.J2SEMutableImage;

/**
 * Offline render harness (docs/design/client-ui.md 5): the new UI drawn with made-up data, without the game, a server
 * or a window, through the emulator's own MIDP graphics under its render scale s = 1, 2, 3, the way a slot paints.
 * PNGs and timings go to build/ui-shots (not in git): the status block, the FPS line, the panel width and close
 * button, over the stock touch areas outlined in red.
 */
public class UiRenderTest {
   private static final int[][] SCREENS = {{320, 240}, {480, 320}, {640, 360}, {800, 480}};
   private static final String[] LINES = {
      "Làng Aru [0] - Khu: 5", "Time: 21:4:9", "Tàn sát 132 quái/ph - danh", "Săn sự kiện - di chuyen", "[Sư phụ]", "SM: 1,2Tỷ",
      "TN: 820Tr", "HP: 1,2Tr (82%)", "KI: 820K (74%)", "SĐ: 45K", "TL: 97%", "Fide - Núi Paozu - 3 phút trước", "0.Khách [12Tr - XD] >",
   };
   private static File dir;
   private static PrintStream timings;

   @BeforeClass
   public static void device() throws Exception {
      DeviceFactory.setDevice(DeviceImpl.create(new HeadlessEmulatorContext(null), UiRenderTest.class.getClassLoader(),
         "org/microemu/device/resizable/device.xml", J2SEDevice.class));
      dir = new File(System.getProperty("nro.uishots", "build/ui-shots"));
      dir.mkdirs();
      timings = new PrintStream(new FileOutputStream(new File(dir, "timings.txt")), true, "UTF-8");
   }

   @AfterClass
   public static void close() {
      timings.close();
   }

   private static int[] colors(int n) {
      int[] c = new int[n];
      for (int i = 0; i < n; i++) {
         c[i] = i == 0 ? UiTheme.ACCENT : i == 11 ? UiTheme.BOSS : UiTheme.TEXT;
      }

      return c;
   }

   private static int[] dots(int n) {
      int[] d = new int[n];
      for (int i = 0; i < n; i++) {
         d[i] = i == 2 ? UiTheme.OK : i == 3 ? UiTheme.WARN : -1;
      }

      return d;
   }

   /** A frame of a slot w x h at scale s: a stand-in scene, the touch areas, the panel outline and the new UI. */
   private static BufferedImage frame(int w, int h, int s) {
      J2SEMutableImage img = new J2SEMutableImage(w * s, h * s);
      Graphics2D g2 = (Graphics2D)img.getImage().getGraphics();
      g2.scale(s, s);
      g2.setClip(0, 0, w, h); // as paintDisplayable sets it
      Graphics g = new J2SEDisplayGraphics(g2, img);
      g.setColor(0x6FB7E9); // sky
      g.fillRect(0, 0, w, h);
      g.setColor(0x4E8C3A); // ground
      g.fillRect(0, h * 2 / 3, w, h / 3);
      g.setColor(0xFF0000);
      int[][] touch = UiLayout.touchAreas(w, h);
      for (int i = 0; i < touch.length; i++) {
         g.drawRect(touch[i][0], touch[i][1], touch[i][2] - 1, touch[i][3] - 1);
      }

      int pw = UiLayout.panelWidth(w); // the main panel and its close button, outlined
      g.setColor(UiTheme.BORDER);
      g.drawRect(0, 0, pw - 1, h - 1);
      g.drawRect(UiLayout.closeX(0, 0, pw), 3, 16, 16);
      ModStrip.render(g, LINES, colors(LINES.length), dots(LINES.length), LINES.length, w, h, false);
      Hud.renderDebug(g, 58, w, h, false);
      return (BufferedImage)img.getImage();
   }

   @Test
   public void rendersTheNewUiAtEveryScaleToPng() throws Exception {
      for (int[] sc : SCREENS) {
         for (int s = 1; s <= 3; s++) {
            BufferedImage shot = frame(sc[0], sc[1], s);
            assertEquals(sc[0] * s, shot.getWidth());
            File f = new File(dir, "ui-" + sc[0] + "x" + sc[1] + "-s" + s + ".png");
            assertTrue(ImageIO.write(shot, "png", f));
            // the status block is drawn where UiLayout put it: its surface covers the sky there
            int[] r = UiLayout.topRight(sc[0], sc[1], 40, 20);
            int px = shot.getRGB((r[0] + r[2] - 2) * s, (r[1] + 1) * s) & 0xFFFFFF;
            assertTrue("surface at " + sc[0] + "x" + sc[1] + " s" + s + ": " + Integer.toHexString(px), px != 0x6FB7E9);
         }
      }
   }

   /** The new UI's cost per frame (budget 3.1.5: 1 ms p95 at s = 2, 0.5 ms at s = 1). */
   @Test
   public void timesTheNewUiPerFrame() throws Exception {
      int w = 480;
      int h = 320;
      int[] c = colors(LINES.length);
      int[] d = dots(LINES.length);
      for (int s = 1; s <= 3; s++) {
         J2SEMutableImage img = new J2SEMutableImage(w * s, h * s);
         Graphics2D g2 = (Graphics2D)img.getImage().getGraphics();
         g2.scale(s, s);
         g2.setClip(0, 0, w, h);
         Graphics g = new J2SEDisplayGraphics(g2, img);
         int n = 600;
         long[] us = new long[n];
         for (int i = 0; i < n; i++) {
            long t0 = System.nanoTime();
            ModStrip.render(g, LINES, c, d, LINES.length, w, h, false);
            Hud.renderDebug(g, 58, w, h, false);
            us[i] = (System.nanoTime() - t0) / 1000L;
         }

         java.util.Arrays.sort(us, 100, n); // the first 100 warm up
         long sum = 0L;
         for (int i = 100; i < n; i++) {
            sum += us[i];
         }

         timings.println("ui " + w + "x" + h + " s=" + s + " lines=" + LINES.length + " n=" + (n - 100) + " avg=" + sum / (n - 100) + "us p95="
            + us[100 + (n - 100) * 95 / 100 - 1] + "us max=" + us[n - 1] + "us");
      }
   }
}
