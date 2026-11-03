package nro.hook.ui;

/**
 * The zone list as a grid of zone numbers (docs/design/client-ui.md 3.3.1), with the new HUD (hud = Mới): a cell per
 * zone coloured by how full it is (Panel.zoneColor of the pts the server just sent with openUIZone), the players over
 * the maximum under the number, the zone we stand in outlined. Display only: a cell is the list index the stock row
 * was, so the tap still runs doFireZone on that index (UiZone, the same packet). Maps whose list carries the top
 * players (rankName1) keep the stock list, the names do not fit a cell.
 */
public final class UiZoneGrid {
   /** a cell is at least this wide, in logical px (3.3.1: touch targets of 24 and more, with room for "12/15") */
   static final int MIN_CELL = 40;

   private UiZoneGrid() {
   }

   /** Whether the zone panel shows the grid: the new HUD on and no ranking in the list. */
   public static boolean on(boolean hud, String[] rankName1) {
      if (!hud) {
         return false;
      }

      if (rankName1 != null) {
         for (int i = 0; i < rankName1.length; i++) {
            if (rankName1[i] != null) {
               return false;
            }
         }
      }

      return true;
   }

   public static boolean on(String[] rankName1) {
      return on(UiFlags.hud, rankName1);
   }

   /** Columns for a list w wide: as many MIN_CELL cells as fit, at least 4. */
   public static int cols(int w) {
      return Math.max(4, w / MIN_CELL);
   }

   /** Width and height of a cell. */
   public static int cell(int w) {
      return w / cols(w);
   }

   /** Height of the grid of n zones. */
   public static int height(int n, int w) {
      return (n + cols(w) - 1) / cols(w) * cell(w);
   }

   /** Top of zone i's row within the scrolled content. */
   public static int rowY(int i, int w) {
      return i / cols(w) * cell(w);
   }

   /** The zone index under a point of the content (x from the list's left, y from its scrolled top), -1 off a cell. */
   public static int indexAt(int x, int y, int w, int n) {
      if (x < 0 || y < 0) {
         return -1;
      }

      int c = cell(w);
      int col = x / c;
      if (col >= cols(w)) {
         return -1;
      }

      int i = y / c * cols(w) + col;
      return i < n ? i : -1;
   }

   /** Left / right: one cell, in list order (the end of a row goes on to the next row), kept on the grid. */
   public static int side(int selected, boolean left, int n) {
      if (n <= 0) {
         return -1;
      }

      if (selected < 0) {
         return 0;
      }

      return left ? Math.max(0, selected - 1) : Math.min(n - 1, selected + 1);
   }

   /** Up / down: one row of cells, kept on the grid (the stock list moves one row as well). */
   public static int step(int selected, boolean up, int w, int n) {
      if (n <= 0) {
         return -1;
      }

      if (selected < 0) {
         return 0;
      }

      int next = up ? selected - cols(w) : selected + cols(w);
      return next < 0 ? selected : Math.min(next, n - 1);
   }
}
