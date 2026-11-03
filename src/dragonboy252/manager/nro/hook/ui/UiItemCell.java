package nro.hook.ui;

import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.model.Item;
import nro.model.ItemOption;

/**
 * Labels on an item's bag cell and row, drawing only (both HUDs: readability, not a look). A cell's quantity and time
 * left sit on a solid dark pill, so they read on every cell colour (grey, the selected yellow, an upgrade colour); the
 * time left is the smallest of the item's "time left" options, as the server last sent it (the client counts none of
 * them down, the stock row text shows the same number). A worn row's "N sao" is right-aligned at the row's right
 * edge and the name is cut with ".." before it, so the two never overlap.
 */
public final class UiItemCell {
   /** option ids that hold a time left (docs/research/data/item_options.tsv) and minutes per unit of their param */
   static final int[] TIME_IDS = {9, 63, 64, 65, 93, 252}; // Hiệu lực trong # phút, Còn lại # ngày/giờ/phút, Hạn sử dụng # ngày/giờ
   static final int[] TIME_MINUTES = {1, 1440, 60, 1, 1440, 60};
   /** the pill's colour (UiTheme.SURFACE, solid: mGraphics has no alpha) */
   static final int PILL = UiTheme.SURFACE;

   private UiItemCell() {
   }

   /** Minutes left an option holds, or -1 when it is not a time left (or holds none). */
   static int minutes(int optionId, int param) {
      if (param <= 0) {
         return -1;
      }

      for (int i = 0; i < TIME_IDS.length; i++) {
         if (TIME_IDS[i] == optionId) {
            long m = (long)param * TIME_MINUTES[i];
            return m > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)m;
         }
      }

      return -1;
   }

   /** An item's time left as cell text (UiFormat.left), or null when it has none. */
   public static String timeLeft(Item item) {
      ItemOption[] o = item == null ? null : item.itemOption;
      if (o == null) {
         return null;
      }

      int best = -1;
      for (int i = 0; i < o.length; i++) {
         if (o[i] != null && o[i].optionTemplate != null) {
            int m = minutes(o[i].optionTemplate.id, o[i].param);
            if (m >= 0 && (best < 0 || m < best)) {
               best = m;
            }
         }
      }

      return best < 0 ? null : UiFormat.left(best);
   }

   /** The pill of text tw wide, h high, ending at right, top at y: x, y, w, h. */
   static int[] pill(int right, int y, int tw, int h) {
      return new int[] {right - tw - 2, y, tw + 3, h};
   }

   /** Draws s on a dark pill, its right end at right and its top at y. */
   public static void badge(mGraphics g, mFont f, String s, int right, int y) {
      int h = f.getWidth(); // the font height (decompiled name)
      int[] p = pill(right, y, f.getWidth(s), h);
      g.setColor(PILL);
      g._fillRect(p[0], p[1], p[2], p[3]);
      f.drawString(g, s, right, y, 1);
   }

   /** A cell's quantity at its bottom right (the stock place), on a pill. */
   public static void quantity(mGraphics g, Item item, int right, int bottom) {
      if (item.quantity > 1) {
         mFont f = mFont.tahoma_7_yellow;
         badge(g, f, String.valueOf(item.quantity), right, bottom - f.getWidth());
      }
   }

   /** A cell's time left at its top right, on a pill; nothing for an item without one. */
   public static void time(mGraphics g, Item item, int right, int top) {
      String s = timeLeft(item);
      if (s != null) {
         badge(g, mFont.tahoma_7_white, s, right, top);
      }
   }

   /**
    * How many of the chars (widths w[0..n)) fit in max: all when they do, else the most that fit with cut (the ".."
    * width) after them, 0 at least.
    */
   static int keep(int[] w, int n, int max, int cut) {
      int sum = 0;
      for (int i = 0; i < n; i++) {
         sum += w[i];
      }

      if (sum <= max) {
         return n;
      }

      sum = cut;
      int k = 0;
      while (k < n && sum + w[k] <= max) {
         sum += w[k];
         k++;
      }

      return k;
   }

   /** name cut to fit max px in f, ".." at the end when cut */
   static String fit(mFont f, String name, int max) {
      if (f.getWidth(name) <= max) {
         return name;
      }

      int n = name.length();
      int[] w = new int[n];
      for (int i = 0; i < n; i++) {
         w[i] = f.getWidth(name.substring(i, i + 1));
      }

      return name.substring(0, keep(w, n, max, f.getWidth(UiStrings.CUT))) + UiStrings.CUT;
   }

   /**
    * A worn row's first line: "[id] name suffix" from x + 5 and the star text right-aligned at right - 3, the name
    * cut so the line ends 4 px before the stars (Item.paintItemIdName drew the stars at x + 110 over long names).
    */
   public static void idName(mGraphics g, Item item, String suffix, int x, int y, int right) {
      String star = Item.getStarText(item);
      mFont nf = mFont.tahoma_7_green2;
      mFont sf = mFont.tahoma_7b_red;
      int end = right - 3;
      if (star.length() > 0) {
         sf.drawString(g, star, end, y + 1, 1);
         end -= sf.getWidth(star) + 4;
      }

      String head = "[" + item.template.id + "] ";
      int room = end - (x + 5) - nf.getWidth(head) - nf.getWidth(suffix);
      nf.drawString(g, head + fit(nf, item.template.name, Math.max(0, room)) + suffix, x + 5, y + 1, 0);
   }
}
