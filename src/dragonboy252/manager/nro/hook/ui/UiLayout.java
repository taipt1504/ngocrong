package nro.hook.ui;

/**
 * Layout of the new UI in logical units (docs/design/client-ui.md 3.1.4): panel width by screen width, the close
 * button anchored to the panel's right edge, and the safe area the read-only blocks keep out of. Pure arithmetic,
 * computed when a screen or panel opens, never per frame.
 */
public final class UiLayout {
   public static final int PANEL_MIN = 176;
   public static final int PANEL_MAX = 260;
   /** the close button's left edge from the panel's right edge (stock: 156 in a 176 panel) */
   public static final int CLOSE_INSET = 20;
   /** stock x of the close button of every panel (Panel.show) */
   public static final int STOCK_CLOSE_X = 156;
   /** below the stock chat button, top right (GameScr: xC = gW - 40, yC = 2, 34 x 34) */
   public static final int TOP_RESERVED = 2 + 34 + UiTheme.SP2;
   /** above the stock touch bar (GameScr: yTouchBar = gH - 88) */
   public static final int BOTTOM_RESERVED = 88 + UiTheme.SP2;
   /** left of this the stock character frame and menu button (0, 0, 155, 41) and (0, 50) */
   public static final int LEFT_RESERVED = 155 + UiTheme.SP2;

   private UiLayout() {
   }

   /** Panel.WIDTH_PANEL: w / 3 within 176..260, never wider than the screen (the stock 176, or w when w < 176). */
   public static int panelWidth(int w) {
      return Math.min(w, Math.max(PANEL_MIN, Math.min(PANEL_MAX, w / 3)));
   }

   /**
    * The close button's x: W - 20 from the left panel's edge (156 in a 176 panel, as stock); a panel on the right
    * (position 1), or one not laid out yet (W still 0), keeps the stock x.
    */
   public static int closeX(int position, int panelX, int panelW) {
      return position == 0 && panelW > CLOSE_INSET ? panelX + panelW - CLOSE_INSET : STOCK_CLOSE_X;
   }

   /**
    * A block anchored top right under the chat button: {x, y, w, h}, its width cut so it stays right of the
    * character frame and its height so it stays above the touch bar and the diagnostic line.
    */
   public static int[] topRight(int screenW, int screenH, int w, int h) {
      int maxW = Math.max(0, screenW - UiTheme.SP2 - LEFT_RESERVED);
      int bw = Math.min(w, maxW);
      int y = TOP_RESERVED;
      int maxH = Math.max(0, screenH - BOTTOM_RESERVED - debugLineHeight() - y);
      return new int[] {screenW - UiTheme.SP2 - bw, y, bw, Math.min(h, maxH)};
   }

   /** The diagnostic line, bottom right just above the touch bar: {x, y, w, h}. */
   public static int[] debugLine(int screenW, int screenH, int w, int h) {
      return new int[] {screenW - UiTheme.SP2 - w, screenH - BOTTOM_RESERVED - h, w, h};
   }

   /** Room kept for the diagnostic line under the top-right block. */
   static int debugLineHeight() {
      return 16;
   }

   /** Whether two {x, y, w, h} rectangles overlap. */
   public static boolean overlaps(int[] a, int[] b) {
      return a[0] < b[0] + b[2] && b[0] < a[0] + a[2] && a[1] < b[1] + b[3] && b[1] < a[1] + a[3];
   }

   /** The stock touch areas a read-only block must not cover, for a touch screen of w x h (GameScr.loadCamera). */
   public static int[][] touchAreas(int w, int h) {
      int gW = w;
      int gH = h;
      int yTouchBar = gH - 88;
      int xC = w <= 240 ? gW - 35 : gW - 40;
      int yC = w <= 240 ? 5 : 2;
      return new int[][] {
         {0, 0, 60, 50}, // character frame: the menu command (GameScr isPointerHoldIn(0, 0, 60, 50))
         {0, 50, 34, 34}, // menu button
         {xC, yC, 34, 34}, // chat
         {0, yTouchBar, w, h - yTouchBar} // touch bar, skills, attack, HP, commands
      };
   }
}
