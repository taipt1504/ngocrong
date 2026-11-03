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
      return topRight(screenW, screenH, w, h, TOP_RESERVED, LEFT_RESERVED);
   }

   /** topRight from y = top and right of x = left: under the new HUD's zone line, clear of its buffs (hud = Mới). */
   public static int[] topRight(int screenW, int screenH, int w, int h, int top, int left) {
      int maxW = Math.max(0, screenW - UiTheme.SP2 - left);
      int bw = Math.min(w, maxW);
      int y = top;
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

   // --- the new HUD (3.2): rectangles {x, y, w, h} by index in hud()'s result ---
   public static final int HUD_BAR = 0;
   public static final int HUD_MINI = 1;
   /** the zone line under the minimap: its right edge and the widest it may be (x = leftmost) */
   public static final int HUD_ZONE = 2;
   /** buff cells: w = room for the cells per row, h = the rows allowed */
   public static final int HUD_BUFFS = 3;
   public static final int HUD_TARGET = 4;
   /** toasts: h = the room, in whole lines of toastLine(lh) */
   public static final int HUD_TOASTS = 5;
   /** {y, x}: where ModStrip starts, under the zone line, and its leftmost x, right of the bar and buffs */
   public static final int HUD_STRIP = 6;
   /** {y} of the focus checks (view6), under the target and toasts */
   public static final int HUD_CENTER = 7;
   public static final int BUFF_CELL = 30; // room for "12:00" in the small text under the icon
   public static final int BUFF_ICON = 16;
   /** the stock menu button's bottom (0, 50, 34, 34): the buff row starts right of it */
   static final int MENU_RIGHT = 34;
   static final int MENU_BOTTOM = 84;
   /** the character frame's touch area is 50 high; the bar stays above the menu button under it */
   static final int BAR_MAX_H = 48;

   /** A row of the top bar: the small text height, cut so three rows and their gaps stay within BAR_MAX_H. */
   public static int barRow(int lh) {
      return Math.min(lh, (BAR_MAX_H - 4 * UiTheme.SP1) / 3);
   }

   public static int toastLine(int lh) {
      return lh + UiTheme.SP2;
   }

   public static int buffCellH(int lh) {
      return BUFF_ICON + lh;
   }

   /**
    * The new HUD for a screen of w x h with small text lh high, computed when the screen size changes, never per
    * frame. Top bar top left (where the stock frame was); minimap top right left of the chat button, the zone line
    * under it; buffs under the bar, right of the menu button; the target box centred between bar and minimap when
    * it fits there, else in the left column under the menu button with the toasts under it; toasts otherwise under
    * the target box. Every block keeps out of touchAreas.
    */
   public static int[][] hud(int w, int h, int lh) {
      int[][] r = new int[8][4];
      int row = barRow(lh);
      int barW = Math.max(150, Math.min(240, w * 9 / 25));
      r[HUD_BAR] = new int[] {0, 0, barW, 3 * row + 4 * UiTheme.SP1};
      int chatX = w <= 240 ? w - 35 : w - 40;
      int miniW = Math.max(64, Math.min(128, w / 5));
      int miniH = miniW * 2 / 3;
      int miniR = chatX - UiTheme.SP2;
      r[HUD_MINI] = new int[] {miniR - miniW, UiTheme.SP1, miniW, miniH};
      int zoneY = UiTheme.SP1 + miniH + UiTheme.SP1;
      int zoneLeft = barW + UiTheme.SP2;
      r[HUD_ZONE] = new int[] {zoneLeft, zoneY, Math.max(0, w - UiTheme.SP2 - zoneLeft), lh + UiTheme.SP1};
      int stripTop = zoneY + lh + UiTheme.SP1 + UiTheme.SP2;
      r[HUD_STRIP][0] = Math.max(TOP_RESERVED, stripTop);
      r[HUD_STRIP][1] = Math.max(LEFT_RESERVED, barW + UiTheme.SP2);
      int bottom = h - BOTTOM_RESERVED;
      int targetW = Math.max(110, Math.min(180, w / 4));
      int targetH = 2 * lh + 3 * UiTheme.SP1;
      int tx = (w - targetW) / 2;
      boolean top = tx >= barW + UiTheme.SP2 && tx + targetW <= r[HUD_MINI][0] - UiTheme.SP2;
      int cellH = buffCellH(lh);
      int buffY = Math.max(r[HUD_BAR][3] + UiTheme.SP1, 50); // under the character frame's touch area (0, 0, 60, 50)
      int buffX = MENU_RIGHT + UiTheme.SP2;
      int line = toastLine(lh);
      if (top) {
         r[HUD_TARGET] = new int[] {tx, UiTheme.SP1, targetW, targetH};
         r[HUD_BUFFS] = new int[] {buffX, buffY, barW - buffX, 2 * cellH};
         int ty = UiTheme.SP1 + targetH + UiTheme.SP2;
         int tw = r[HUD_MINI][0] - UiTheme.SP2 - (barW + UiTheme.SP2);
         int room = Math.min(3 * line, Math.min(r[HUD_STRIP][0], bottom) - UiTheme.SP2 - ty);
         r[HUD_TOASTS] = new int[] {barW + UiTheme.SP2, ty, tw, Math.max(0, room / line * line)};
         int zoneLeft2 = r[HUD_MINI][0]; // the toasts take the middle: the zone line stays under the minimap
         r[HUD_ZONE][2] = Math.max(0, r[HUD_ZONE][0] + r[HUD_ZONE][2] - zoneLeft2);
         r[HUD_ZONE][0] = zoneLeft2;
      } else {
         int colW = LEFT_RESERVED - 2 * UiTheme.SP2;
         int y = MENU_BOTTOM + UiTheme.SP2;
         r[HUD_TARGET] = new int[] {UiTheme.SP2, y, colW, targetH};
         r[HUD_BUFFS] = new int[] {buffX, buffY, barW - buffX, Math.max(0, Math.min(cellH, MENU_BOTTOM - buffY))};
         int ty = y + targetH + UiTheme.SP2;
         int room = Math.min(3 * line, bottom - UiTheme.SP2 - ty);
         r[HUD_TOASTS] = new int[] {UiTheme.SP2, ty, colW, Math.max(0, room / line * line)};
      }

      int center = Math.max(r[HUD_TARGET][1] + targetH, r[HUD_TOASTS][1] + r[HUD_TOASTS][3]) + UiTheme.SP2;
      r[HUD_CENTER][0] = Math.min(center, bottom - 3 * lh); // room for three lines above the touch bar
      return r;
   }
}
