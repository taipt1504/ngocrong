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

   /** Made-up HUD data: no game, no account (docs/design/client-ui.md 5). */
   static void hudData(long now) {
      UiFlags.hud = true;
      HudData.hp = 1200000L;
      HudData.hpFull = 1500000L;
      HudData.hpLag = 1350000L;
      HudData.ki = 820000L;
      HudData.kiFull = 1100000L;
      HudData.kiLag = 820000L;
      HudData.level = 17;
      HudData.expPct = 4532L;
      HudData.head = -1;
      int[] secs = {192, 45, 720, 8, 3600, 59, 1200};
      HudData.buffs = secs.length;
      for (int i = 0; i < secs.length; i++) {
         HudData.buffIcon[i] = i;
         HudData.buffSecs[i] = secs[i];
      }

      HudData.targetKind = HudData.TARGET_MOB;
      HudData.targetName = "Khủng long đỏ";
      HudData.targetBoss = true;
      HudData.targetHp = 1900000L;
      HudData.targetHpFull = 3000000L;
      HudData.mapName = "Làng Aru";
      HudData.mapId = 0;
      HudData.zone = 5;
      HudData.zoneWaitMs = 3200L;
      int tw = 60;
      int th = 20;
      int[] t = new int[tw * th];
      for (int y = 0; y < th; y++) {
         for (int x = 0; x < tw; x++) {
            boolean ground = y >= 16 || y == 10 && x > 8 && x < 22 || y == 7 && x > 34 && x < 50 || (x == 0 || x == tw - 1);
            t[y * tw + x] = ground ? 1 : 0;
         }
      }

      HudData.tiles = t;
      HudData.tilesW = tw;
      HudData.tilesH = th;
      HudData.mapPxW = tw * 24;
      HudData.mapPxH = th * 24;
      HudData.tilesVersion++;
      int n = 0;
      int[][] d = {{60, 370, HudData.DOT_GATE}, {1380, 370, HudData.DOT_GATE}, {300, 370, HudData.DOT_MOB}, {420, 370, HudData.DOT_MOB},
         {520, 230, HudData.DOT_MOB}, {700, 370, HudData.DOT_MOB}, {980, 160, HudData.DOT_MOB}, {1100, 370, HudData.DOT_CHAR},
         {1200, 370, HudData.DOT_CHAR}, {1000, 160, HudData.DOT_BOSS}, {640, 370, HudData.DOT_ME}};
      for (int i = 0; i < d.length; i++) {
         HudData.dotX[n] = d[i][0];
         HudData.dotY[n] = d[i][1];
         HudData.dotKind[n] = d[i][2];
         n++;
      }

      HudData.dots = n;
      Toasts.clear();
      Toasts.add("Boss Fide - Núi Paozu", UiTheme.BOSS, now - 1200L);
      Toasts.add("Rơi: Ngọc rồng 4 sao", UiTheme.OK, now - 400L);
      Toasts.add("HP thấp: 18%", UiTheme.DANGER, now - 60L);
   }

   /** Five stock-like skill slots along the bottom, with the ring in each state: ready, cooling, flashing, no KI. */
   static void skills(Graphics g, int w, int h) {
      int lh = UiText.height(UiText.SMALL);
      int cell = w <= 320 ? 30 : 40;
      int x0 = w <= 320 ? (w - 5 * cell) / 2 : 70;
      int y = h - 40;
      long[] remain = {0L, 4200L, 700L, 2500L, 0L};
      boolean[] flash = {false, false, false, true, false};
      boolean[] noKi = {false, false, false, false, true};
      for (int i = 0; i < 5; i++) {
         int cx = x0 + i * cell + 13;
         int cy = y + 13;
         g.setColor(0x2B2B2B);
         g.fillRect(cx - 13, cy - 13, 27, 27);
         g.setColor(0x7CC4FF);
         g.fillRect(cx - 10, cy - 10, 20, 20); // the icon stand-in
         HudSkillRing.render(g, cx, cy, remain[i], 5000, flash[i], noKi[i], lh, false);
      }
   }

   private static BufferedImage hudFrame(int w, int h, int s, long now) {
      J2SEMutableImage img = new J2SEMutableImage(w * s, h * s);
      Graphics2D g2 = (Graphics2D)img.getImage().getGraphics();
      g2.scale(s, s);
      g2.setClip(0, 0, w, h);
      Graphics g = new J2SEDisplayGraphics(g2, img);
      g.setColor(0x6FB7E9);
      g.fillRect(0, 0, w, h);
      g.setColor(0x4E8C3A);
      g.fillRect(0, h * 2 / 3, w, h / 3);
      g.setColor(0xFF0000);
      int[][] touch = UiLayout.touchAreas(w, h);
      for (int i = 0; i < touch.length; i++) {
         g.drawRect(touch[i][0], touch[i][1], touch[i][2] - 1, touch[i][3] - 1);
      }

      hudData(now);
      int lh = UiText.height(UiText.SMALL);
      Hud.render(g, UiLayout.hud(w, h, lh), lh, null, null, now, false);
      g.setClip(0, 0, w, h);
      ModStrip.render(g, LINES, colors(LINES.length), dots(LINES.length), LINES.length, w, h, false);
      ModStrip.renderCenter(g, new String[] {"Đang khiên: 12 giây"}, 1, w, h, false);
      Hud.renderDebug(g, 58, w, h, false);
      skills(g, w, h);
      return (BufferedImage)img.getImage();
   }

   @Test
   public void rendersTheNewHudAtEveryScaleToPng() throws Exception {
      long now = 1000000L;
      try {
         for (int[] sc : SCREENS) {
            for (int s = 1; s <= 3; s++) {
               BufferedImage shot = hudFrame(sc[0], sc[1], s, now);
               assertTrue(ImageIO.write(shot, "png", new File(dir, "hud-" + sc[0] + "x" + sc[1] + "-s" + s + ".png")));
               int[] bar = UiLayout.hud(sc[0], sc[1], UiText.height(UiText.SMALL))[UiLayout.HUD_BAR];
               int px = shot.getRGB((bar[2] - 6) * s, (bar[1] + 4) * s) & 0xFFFFFF; // inside the HP bar
               assertTrue("HP bar at " + sc[0] + "x" + sc[1] + " s" + s + ": " + Integer.toHexString(px), px != 0x6FB7E9);
            }
         }
      } finally {
         UiFlags.hud = false;
         Toasts.clear();
      }
   }

   /** The vertical menu (UiMenuV, hud = Mới): an NPC's long rows, then the skill slot menu with its digits. */
   @Test
   public void rendersTheVerticalMenuToPng() throws Exception {
      String[][] menus = {
         {"Nói chuyện", "Cửa hàng bùa", "Nâng cấp vật phẩm", "Đổi đồ hủy diệt", "Dịch chuyển tới Namếc", "Từ chối"},
         {"Vào ô thứ 1", "Vào ô thứ 2", "Vào ô thứ 3", "Vào ô thứ 4", "Vào ô thứ 5", "Vào ô thứ 6", "Vào ô thứ 7",
            "Vào ô thứ 8", "Vào ô thứ 9", "Vào ô thứ 10"},
      };
      for (int[] sc : SCREENS) {
         for (int s = 1; s <= 3; s++) {
            for (int k = 0; k < menus.length; k++) {
               int w = sc[0];
               int h = sc[1];
               J2SEMutableImage img = new J2SEMutableImage(w * s, h * s);
               Graphics2D g2 = (Graphics2D)img.getImage().getGraphics();
               g2.scale(s, s);
               g2.setClip(0, 0, w, h);
               Graphics g = new J2SEDisplayGraphics(g2, img);
               g.setColor(0x6FB7E9);
               g.fillRect(0, 0, w, h);
               g.setColor(0x4E8C3A);
               g.fillRect(0, h * 2 / 3, w, h / 3);
               String[] cap = menus[k];
               int maxText = 0;
               for (int i = 0; i < cap.length; i++) {
                  maxText = Math.max(maxText, UiText.width(cap[i], UiText.BODY));
               }

               boolean numbers = k == 1;
               int[] r = UiMenuV.place(maxText, cap.length, numbers, w, h);
               boolean[] warn = new boolean[cap.length];
               warn[1] = numbers; // a slot that already holds a skill
               UiMenuV.render(g, cap, warn, 2, r[0], r[1], r[2], r[3], r[4], 0, numbers);
               BufferedImage shot = (BufferedImage)img.getImage();
               assertTrue(ImageIO.write(shot, "png", new File(dir, "menu" + k + "-" + w + "x" + h + "-s" + s + ".png")));
               assertTrue("on the screen", r[0] >= 0 && r[0] + r[2] <= w && r[1] >= 0 && r[1] + r[3] <= h);
               assertTrue("rows of 24 and more", r[4] >= 24);
               assertTrue("the upper half left to the chat popup", r[1] >= h / 2 - UiMenuV.BOTTOM);
            }
         }
      }
   }

   /** The HUD's cost per frame, alone and with the status block (budget 3.1.5: 1 ms p95 at s = 2, 0.5 ms at s = 1). */
   @Test
   public void timesTheNewHudPerFrame() throws Exception {
      int[] c = colors(LINES.length);
      int[] d = dots(LINES.length);
      try {
         for (int[] sc : new int[][] {{480, 320}, {640, 360}}) {
            int w = sc[0];
            int h = sc[1];
            for (int s = 1; s <= 3; s++) {
               for (int mode = 0; mode < 3; mode++) {
                  J2SEMutableImage img = new J2SEMutableImage(w * s, h * s);
                  Graphics2D g2 = (Graphics2D)img.getImage().getGraphics();
                  g2.scale(s, s);
                  g2.setClip(0, 0, w, h);
                  Graphics g = new J2SEDisplayGraphics(g2, img);
                  long now = 1000000L;
                  hudData(now);
                  int lh = UiText.height(UiText.SMALL);
                  int[][] l = UiLayout.hud(w, h, lh);
                  int warm = 400;
                  int n = 2400;
                  long[] us = new long[n];
                  for (int i = 0; i < n; i++) {
                     now += 40L;
                     if (i % 75 == 0) { // keep three toasts on screen
                        Toasts.add("Boss Fide - Núi Paozu", UiTheme.BOSS, now);
                     }

                     long t0 = System.nanoTime();
                     if (mode != 1) {
                        Hud.render(g, l, lh, null, null, now, false);
                        g.setClip(0, 0, w, h);
                        for (int k = 0; k < 5; k++) {
                           HudSkillRing.render(g, 80 + k * 40, h - 27, k == 1 ? 4200L - i % 4000 : 0L, 5000, false, k == 4, lh, false);
                        }
                     }

                     if (mode != 0) {
                        ModStrip.render(g, LINES, c, d, LINES.length, w, h, false);
                     }

                     us[i] = (System.nanoTime() - t0) / 1000L;
                  }

                  java.util.Arrays.sort(us, warm, n);
                  long sum = 0L;
                  for (int i = warm; i < n; i++) {
                     sum += us[i];
                  }

                  int m = n - warm;
                  String what = mode == 0 ? "hud" : mode == 1 ? "strip" : "hud+strip";
                  timings.println(what + " " + w + "x" + h + " s=" + s + " n=" + m + " avg=" + sum / m + "us p50=" + us[warm + m / 2] + "us p95="
                     + us[warm + m * 95 / 100 - 1] + "us max=" + us[n - 1] + "us");
               }
            }
         }
      } finally {
         UiFlags.hud = false;
         Toasts.clear();
      }
   }
}
