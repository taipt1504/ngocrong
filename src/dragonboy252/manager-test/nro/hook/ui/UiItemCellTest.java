package nro.hook.ui;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.InputStream;

import javax.imageio.ImageIO;
import javax.microedition.lcdui.Image;

import nro.gfx.mFont;
import nro.gfx.XorImageLoader;
import nro.gfx.mGraphics;
import nro.model.Item;
import nro.model.ItemOption;
import nro.model.ItemOptionTemplate;
import nro.model.ItemTemplate;

import org.junit.BeforeClass;
import org.junit.Test;
import org.microemu.app.HeadlessEmulatorContext;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.DeviceImpl;
import org.microemu.device.j2se.J2SEDevice;
import org.microemu.device.j2se.J2SEDisplayGraphics;
import org.microemu.device.j2se.J2SEMutableImage;

/**
 * A bag cell's quantity and time left on a pill, and a worn row's stars at its right edge (UiItemCell): the layout and
 * format math, then the cells and rows drawn with the game's own bitmap fonts at s = 1, 2 to build/ui-shots, with
 * the stock cell colours (Panel.paintItemGrid, paintItemRow) behind them.
 */
public class UiItemCellTest {
   /** Panel's cell colours: normal, selected, an upgrade colour (getColorItemBg 5), empty */
   private static final int[] CELL_BG = {15723751, 16383818, 13279744, 15723751};
   private static File dir;

   @BeforeClass
   public static void device() throws Exception {
      DeviceFactory.setDevice(DeviceImpl.create(new HeadlessEmulatorContext(null), UiItemCellTest.class.getClassLoader(),
         "org/microemu/device/resizable/device.xml", J2SEDevice.class));
      dir = new File(System.getProperty("nro.uishots", "build/ui-shots"));
      dir.mkdirs();
      load(mFont.tahoma_7_yellow, "/myfont/tahoma_7");
      load(mFont.tahoma_7_white, "/myfont/tahoma_7");
      load(mFont.tahoma_7_green2, "/myfont/tahoma_7");
      load(mFont.tahoma_7_blue, "/myfont/tahoma_7");
      load(mFont.tahoma_7b_red, "/myfont/tahoma_7b");
   }

   /**
    * mFont reads its files through String.class, which on a test JVM sees the boot path only, not the game's
    * resources: the same files read here the same way (XorImageLoader's key, the glyph table), through this class.
    */
   private static void load(mFont f, String data) throws Exception {
      byte[] b = read("/x1" + f.pathImage);
      for (int j = 0; j < b.length; j++) {
         b[j] = (byte)(XorImageLoader.xorKey[j % XorImageLoader.xorKey.length] & 0xFF ^ b[j] & 0xFF);
      }

      f.imgFont = Image.createImage(b, 0, b.length);
      DataInputStream in = new DataInputStream(new ByteArrayInputStream(read(data)));
      f.fImages = new int[in.readShort()][];
      for (int i = 0; i < f.fImages.length; i++) {
         f.fImages[i] = new int[] {in.readShort(), in.readShort(), in.readShort(), in.readShort()};
         f.height = f.fImages[i][3];
      }
   }

   private static byte[] read(String path) throws Exception {
      InputStream in = UiItemCellTest.class.getResourceAsStream(path);
      assertTrue("resource " + path, in != null);
      ByteArrayOutputStream out = new ByteArrayOutputStream();
      byte[] buf = new byte[4096];
      for (int n; (n = in.read(buf)) > 0; ) {
         out.write(buf, 0, n);
      }

      in.close();
      return out.toByteArray();
   }

   private static ItemOption option(int id, int param) {
      ItemOption o = new ItemOption();
      o.optionTemplate = new ItemOptionTemplate();
      o.optionTemplate.id = id;
      o.param = param;
      return o;
   }

   private static Item item(int id, String name, int type, int quantity, ItemOption[] options) {
      Item it = new Item();
      it.template = new ItemTemplate((short)id, (byte)type, (byte)0, name, "", (byte)0, 0, (short)-1, (short)-1, false);
      it.quantity = quantity;
      it.itemOption = options;
      return it;
   }

   @Test
   public void timeLeftIsCompactWholeUnitsRoundedDown() {
      assertEquals("0p", UiFormat.left(0));
      assertEquals("59p", UiFormat.left(59));
      assertEquals("1g", UiFormat.left(60));
      assertEquals("11g", UiFormat.left(693));
      assertEquals("23g", UiFormat.left(1439));
      assertEquals("1n", UiFormat.left(1440));
      assertEquals("3n", UiFormat.left(3 * 1440 + 5));
   }

   @Test
   public void onlyTimeLeftOptionsCountAndTheSmallestWins() {
      assertEquals(693, UiItemCell.minutes(9, 693)); // Hiệu lực trong # phút
      assertEquals(3 * 1440, UiItemCell.minutes(63, 3));
      assertEquals(5 * 60, UiItemCell.minutes(64, 5));
      assertEquals(20, UiItemCell.minutes(65, 20));
      assertEquals(7 * 1440, UiItemCell.minutes(93, 7));
      assertEquals(2 * 60, UiItemCell.minutes(252, 2));
      assertEquals("+# giờ sử dụng is a bonus", -1, UiItemCell.minutes(185, 5));
      assertEquals("Thời gian sử dụng # phút: the effect's length", -1, UiItemCell.minutes(1, 30));
      assertEquals("no time held", -1, UiItemCell.minutes(9, 0));
      assertEquals("an attack option", -1, UiItemCell.minutes(0, 2994));
      assertEquals("11g", UiItemCell.timeLeft(item(535, "Giáp tập luyện cấp 2", 32, 1, new ItemOption[] {option(9, 693), option(107, 2)})));
      assertEquals("3g", UiItemCell.timeLeft(item(1, "x", 27, 1, new ItemOption[] {option(63, 2), option(64, 3)})));
      assertNull(UiItemCell.timeLeft(item(1, "x", 27, 1, new ItemOption[] {option(0, 50)})));
      assertNull(UiItemCell.timeLeft(item(1, "x", 27, 1, null)));
   }

   @Test
   public void aNameKeepsWhatFitsWithTheCut() {
      int[] w = {4, 4, 4, 4, 4};
      assertEquals("fits whole", 5, UiItemCell.keep(w, 5, 20, 6));
      assertEquals("cut: 3 chars + .. = 18", 3, UiItemCell.keep(w, 5, 19, 6));
      assertEquals("no room", 0, UiItemCell.keep(w, 5, 3, 6));
   }

   @Test
   public void pillsHoldTheirTextAndTheLevelAndTimeShareTheTopOfTheSmallestCell() {
      int[] p = UiItemCell.pill(100, 10, 20, 11);
      assertTrue("text inside", p[0] < 100 - 20 && p[0] + p[2] > 100);
      // the smallest cell (Panel.invCell: wScroll / max(4, wScroll / 38)) is 38 px wide at wScroll 152..
      int cell = 152 / Math.max(4, 152 / 38);
      int levelEnd = 3 + mFont.tahoma_7_green2.getWidth("+11");
      int timeStart = UiItemCell.pill(cell - 3, 3, mFont.tahoma_7_white.getWidth("23g"), 11)[0];
      assertTrue("+11 ends at " + levelEnd + ", 23g starts at " + timeStart, levelEnd < timeStart);
   }

   /** Relative luminance (WCAG 2) of an RGB colour. */
   private static double lum(int rgb) {
      double[] c = {(rgb >> 16 & 255) / 255.0, (rgb >> 8 & 255) / 255.0, (rgb & 255) / 255.0};
      for (int i = 0; i < 3; i++) {
         c[i] = c[i] <= 0.03928 ? c[i] / 12.92 : Math.pow((c[i] + 0.055) / 1.055, 2.4);
      }

      return 0.2126 * c[0] + 0.7152 * c[1] + 0.0722 * c[2];
   }

   static double contrast(int a, int b) {
      double la = lum(a);
      double lb = lum(b);
      return (Math.max(la, lb) + 0.05) / (Math.min(la, lb) + 0.05);
   }

   /** The brightest pixel inside a rectangle of the shot (the glyph colour on the dark pill). */
   private static int brightest(BufferedImage img, int x, int y, int w, int h) {
      int best = 0;
      double bl = -1;
      for (int j = y; j < y + h; j++) {
         for (int i = x; i < x + w; i++) {
            int c = img.getRGB(i, j) & 0xFFFFFF;
            if (lum(c) > bl) {
               bl = lum(c);
               best = c;
            }
         }
      }

      return best;
   }

   @Test
   public void drawsCellsAndRowsToPngWithReadableLabels() throws Exception {
      Item[] cells = {
         item(457, "Thỏi vàng", 27, 8056, new ItemOption[0]),
         item(535, "Giáp tập luyện cấp 2", 32, 1, new ItemOption[] {option(9, 693)}),
         item(14, "Ngọc rồng 1 sao", 12, 39, new ItemOption[] {option(72, 11), option(65, 45)}),
         null,
      };
      Item[] rows = {
         item(265, "Găng lưỡng long", 1, 1, new ItemOption[] {option(72, 8), option(107, 8)}),
         item(1705, "Cải Trang Chi Chi Ở Đài", 5, 1, new ItemOption[0]),
         item(561, "Nhẫn Thần Linh", 4, 1, new ItemOption[] {option(72, 20)}),
         item(535, "Giáp tập luyện cấp 2", 32, 1, new ItemOption[] {option(9, 693), option(107, 2)}),
         item(2094, "Pet ma dơi", 21, 1, new ItemOption[0]),
      };
      int cell = 42;
      int rowH = 24; // Panel.ITEM_HEIGHT
      for (int pass = 0; pass < 2; pass++) {
         int rowW = pass == 0 ? 230 : 160; // a wide panel, then one that cuts the long names
         int w = Math.max(cells.length * cell, rowW) + 4;
         int h = cell + rows.length * rowH + 4;
         for (int s = 1; s <= 2; s++) {
            J2SEMutableImage img = new J2SEMutableImage(w * s, h * s);
            Graphics2D g2 = (Graphics2D)img.getImage().getGraphics();
            g2.scale(s, s);
            g2.setClip(0, 0, w, h);
            mGraphics g = new mGraphics();
            g.cachedTextures = new J2SEDisplayGraphics(g2, img);
            g.setColor(0x6E5A3C);
            g.fillRect(0, 0, w, h);
            for (int i = 0; i < cells.length; i++) { // Panel.paintItemGrid's cell
               int x = 2 + i * cell;
               int y = 2;
               g.setColor(CELL_BG[i]);
               g._fillRect(x + 1, y + 1, cell - 2, cell - 2);
               g.setColor(i == 1 ? 9541120 : 11837316);
               g.drawRect(x + 1, y + 1, cell - 3, cell - 3);
               if (cells[i] != null) {
                  if (i == 2) {
                     mFont.tahoma_7_green2.drawString(g, "+11", x + 3, y + 2, 0);
                  }

                  UiItemCell.quantity(g, cells[i], x + cell - 3, y + cell - 3);
                  UiItemCell.time(g, cells[i], x + cell - 3, y + 3);
               }
            }

            for (int r = 0; r < rows.length; r++) { // Panel.paintItemRow
               int l = 2 + cell + r * rowH;
               int l3 = 2 + 36;
               int i1 = rowW - 36;
               g.setColor(r == 1 ? 16383818 : 15196114);
               g._fillRect(l3, l, i1, rowH - 1);
               g.setColor(9993045);
               g._fillRect(2, l, 34, rowH - 1);
               String suffix = "";
               for (int k = 0; k < rows[r].itemOption.length; k++) {
                  if (rows[r].itemOption[k].optionTemplate.id == 72) {
                     suffix = " [+" + rows[r].itemOption[k].param + "]";
                  }
               }

               Item.paintItemIdName(g, rows[r], suffix, l3, l, l3 + i1);
               mFont.tahoma_7_blue.drawString(g, "Sức đánh+24%,HP+23%", l3 + 5, l + 11, 0);
               UiItemCell.time(g, rows[r], 2 + 33, l + 1);
            }

            BufferedImage shot = (BufferedImage)img.getImage();
            assertTrue(ImageIO.write(shot, "png", new File(dir, "bag-cells-" + rowW + "-s" + s + ".png")));
            // every pill reads: its brightest pixel (a glyph) against the pill
            for (int i = 0; i < 3; i++) {
               int right = 2 + i * cell + cell - 3;
               int top = 2 + cell - 3 - mFont.tahoma_7_yellow.getWidth();
               String q = String.valueOf(cells[i].quantity);
               if (cells[i].quantity > 1) {
                  int[] p = UiItemCell.pill(right, top, mFont.tahoma_7_yellow.getWidth(q), mFont.tahoma_7_yellow.getWidth());
                  double c = contrast(brightest(shot, p[0] * s, p[1] * s, p[2] * s, p[3] * s), UiItemCell.PILL);
                  assertTrue("quantity " + q + " contrast " + c, c >= 4.5);
               }
            }
         }
      }
   }

   /**
    * The other item places with the same labels: a shop row (24 px icon box, Panel.paintShop), a pet, trade or
    * combine row (34 px box), and a shop grid cell (level top left, time top right, price at the bottom).
    */
   @Test
   public void drawsTheShopTradeAndCombineLabelsToPng() throws Exception {
      Item stack = item(457, "Thỏi vàng", 27, 520, new ItemOption[] {option(65, 45)});
      Item many = item(14, "Ngọc rồng 1 sao", 12, 99, new ItemOption[] {option(93, 3)});
      Item sold = item(1, "Áo", 0, 1, new ItemOption[] {option(72, 11), option(93, 7)});
      int rowH = 24;
      int cell = 42;
      int w = 200;
      int h = 2 * rowH + cell + 6;
      for (int s = 1; s <= 2; s++) {
         J2SEMutableImage img = new J2SEMutableImage(w * s, h * s);
         Graphics2D g2 = (Graphics2D)img.getImage().getGraphics();
         g2.scale(s, s);
         g2.setClip(0, 0, w, h);
         mGraphics g = new mGraphics();
         g.cachedTextures = new J2SEDisplayGraphics(g2, img);
         g.setColor(0x6E5A3C);
         g.fillRect(0, 0, w, h);
         int[] box = {24, 34};
         Item[] its = {stack, many};
         int[][] at = new int[2][];
         for (int r = 0; r < 2; r++) {
            int l = 2 + r * rowH;
            g.setColor(16383818); // the selected row, the hardest colour
            g._fillRect(2, l, w - 4, rowH - 1);
            g.setColor(9993045);
            g._fillRect(2, l, box[r], rowH - 1);
            mFont.tahoma_7_green2.drawString(g, its[r].template.name, 2 + box[r] + 5, l + 1, 0);
            UiItemCell.quantity(g, its[r], 2 + box[r], l + rowH - 1);
            UiItemCell.time(g, its[r], 2 + box[r] - 1, l + 1);
            at[r] = new int[] {2 + box[r], l + rowH - 1 - mFont.tahoma_7_yellow.getWidth()};
         }

         int x = 2;
         int y = 2 + 2 * rowH + 2;
         g.setColor(16383818);
         g._fillRect(x + 1, y + 1, cell - 2, cell - 2);
         g.setColor(9541120);
         g.drawRect(x + 1, y + 1, cell - 3, cell - 3);
         mFont.tahoma_7_green2.drawString(g, "+11", x + 3, y + 2, 0);
         UiItemCell.time(g, sold, x + cell - 3, y + 3);
         mFont.tahoma_7b_red.drawString(g, "12K", x + cell / 2, y + cell - 13, 2);
         BufferedImage shot = (BufferedImage)img.getImage();
         assertTrue(ImageIO.write(shot, "png", new File(dir, "item-rows-s" + s + ".png")));
         for (int r = 0; r < 2; r++) {
            String q = String.valueOf(its[r].quantity);
            int[] p = UiItemCell.pill(at[r][0], at[r][1], mFont.tahoma_7_yellow.getWidth(q), mFont.tahoma_7_yellow.getWidth());
            double c = contrast(brightest(shot, p[0] * s, p[1] * s, p[2] * s, p[3] * s), UiItemCell.PILL);
            assertTrue("quantity " + q + " contrast " + c, c >= 4.5);
         }
      }
   }
}
