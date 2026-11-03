package nro.hook.ui;

import javax.microedition.lcdui.Graphics;

import nro.GameCanvas;
import nro.gfx.SoundMn;
import nro.gfx.mGraphics;
import nro.screen.GameScr;
import nro.screen.mScreen;
import nro.ui.ChatPopup;
import nro.ui.Command;
import nro.ui.Menu;
import nro.util.Res;

/**
 * The menu as a vertical list (docs/design/client-ui.md 3.3.2: "Menu NPC xếp dọc"), with the new HUD (hud = Mới):
 * rows of one line each, the full caption readable, the row number shown when digits run it (UiKeys.digitSafe).
 * Display and touch geometry only: the rows are the stock Command list, a row runs through the stock updateMenu
 * (waitToPerform, then performAction), the keys and their checks are the stock updateMenuKey's with the scroll on the
 * vertical axis (the stock statics cmx, cmtoX, cmxLim hold the vertical offset). Nothing here sends a packet.
 *
 * layout runs at the end of Menu.startAt (the stock horizontal geometry computed), fit after startAt(items, x, y)
 * placed a panel's item menu, paint and updateKey at the top of Menu.paintMenu and Menu.updateMenuKey: each returns
 * false for a horizontal menu, which the stock code then handles.
 */
public final class UiMenuV {
   /** the rows in front are vertical (set by layout for the menu just opened) */
   static boolean active;
   static int rowH = 24;
   /** room left under the menu for the stock command bar (mScreen.cmdH and a gap) */
   static final int BOTTOM = 30;
   /** a popup above the menu keeps its top at least here (the stock detail popup's floor, popUpDetailInit) */
   static final int POPUP_TOP = 10;
   static final int MIN_W = 120;
   static final int MAX_W = 260;
   private static String[] captions = new String[0];
   /** rows the stock menu paints red (Command.isPlaySoundButton: a skill slot already holding a skill) */
   private static boolean[] warns = new boolean[0];
   private static boolean numbered;

   private UiMenuV() {
   }

   /** A row: at least 24 logical px (3.3.1 touch targets), room for one line of body text. */
   static int rowHeight(int lh) {
      return Math.max(24, lh + UiTheme.SP3);
   }

   /** The menu's width for its longest caption (and the number column), within MIN_W..MAX_W and the screen. */
   static int width(int maxText, int numW, int screenW) {
      int w = maxText + numW + 2 * UiTheme.SP3;
      return Math.max(Math.min(MIN_W, screenW - 2 * UiTheme.SP2), Math.min(w, Math.min(MAX_W, screenW - 2 * UiTheme.SP2)));
   }

   /**
    * Rows shown at once: all of them when they fit in half the screen, at least one; the rest scroll. An NPC's chat
    * popup sits right above the menu (ChatPopup: cy = menu.menuY - ch), so the menu leaves it the upper half.
    */
   static int visible(int n, int rowH, int screenH) {
      return Math.max(1, Math.min(n, (screenH / 2 - BOTTOM / 2) / rowH));
   }

   /** The row under y (screen), with the list scrolled by scroll, -1 off the rows. */
   static int rowAt(int y, int menuY, int scroll, int rowH, int n) {
      int d = y - menuY + scroll;
      if (d < 0) {
         return -1;
      }

      int i = d / rowH;
      return i < n ? i : -1;
   }

   /** The scroll that brings row sel into view, centred as the stock key scroll does, within 0..lim. */
   static int scrollTo(int sel, int rowH, int viewH, int lim) {
      int s = sel * rowH + rowH - viewH / 2;
      return Math.max(0, Math.min(lim, s));
   }

   /** A caption on one line: the stock menu breaks its 60 px cells with "\n". */
   static String oneLine(String c) {
      if (c == null) {
         return "";
      }

      StringBuffer b = new StringBuffer(c.length());
      boolean space = false;
      for (int i = 0; i < c.length(); i++) {
         char ch = c.charAt(i);
         if (ch == '\n' || ch == '\r' || ch == ' ') {
            space = b.length() > 0;
         } else {
            if (space) {
               b.append(' ');
               space = false;
            }

            b.append(ch);
         }
      }

      return b.toString();
   }

   /** The number shown on row i, "" when digits do not run this menu. */
   static String number(int i, boolean shown) {
      return shown && i < 9 ? String.valueOf(i + 1) : "";
   }

   /** {x, y, w, h, row height} of n rows, the longest caption maxText wide, bottom centre over the command bar. */
   static int[] place(int maxText, int n, boolean numbers, int screenW, int screenH) {
      int numW = numbers ? UiText.width("9", UiText.BODY) + UiTheme.SP3 : 0;
      int rh = rowHeight(UiText.height(UiText.BODY));
      int w = width(maxText, numW, screenW);
      int h = visible(n, rh, screenH) * rh;
      return new int[] {(screenW - w) / 2, screenH - h - BOTTOM, w, h, rh};
   }

   /** Whether the new layout applies: the new HUD on. */
   static boolean on() {
      return UiFlags.hud;
   }

   /** End of Menu.startAt(items): the vertical geometry over the stock one, with the new HUD. */
   public static void layout(Menu m) {
      active = false;
      try {
         if (!on() || m.menuItems == null || m.menuItems.size() == 0) {
            return;
         }

         int n = m.menuItems.size();
         String[] cap = new String[n];
         boolean[] warn = new boolean[n];
         int maxText = 0;
         for (int i = 0; i < n; i++) {
            Command c = (Command)m.menuItems.elementAt(i);
            cap[i] = oneLine(c == null ? null : c.caption);
            warn[i] = c != null && c.isPlaySoundButton;
            maxText = Math.max(maxText, UiText.width(cap[i], UiText.BODY));
         }

         numbered = UiFlags.keys && UiKeys.menuSafe(m);
         int[] r = place(maxText, n, numbered, GameCanvas.w, GameCanvas.h);
         m.menuX = r[0];
         m.menuY = r[1];
         m.menuW = r[2];
         m.menuH = r[3];
         rowH = r[4];
         m.w = m.menuW;
         Menu.cmxLim = Math.max(0, n * rowH - m.menuH);
         Menu.cmtoX = 0;
         Menu.cmx = 0;
         captions = cap;
         warns = warn;
         active = true;
      } catch (Throwable t) {
         active = false; // the stock horizontal menu
      }
   }

   /**
    * The rows to keep so a popup ch high still fits above the menu with its top at top or lower: rows are dropped from
    * the top (the menu's bottom stays), down to two; the rest scroll.
    */
   static int keepRows(int menuY, int menuH, int rowH, int ch, int top) {
      int h = menuH;
      while (menuY + (menuH - h) - ch < top && h > 2 * rowH) {
         h -= rowH;
      }

      return h;
   }

   /**
    * The top of a popup ch high placed right above the menu (ChatPopup's NPC text every frame, Panel.popUpDetailInit's
    * detail): with the vertical menu, rows are dropped first so the popup's first lines stay on the screen (the stock
    * code never clamps that top). Unchanged once it fits, so it may run every frame.
    */
   public static int popupTop(Menu m, int ch) {
      if (active) {
         try {
            int h = keepRows(m.menuY, m.menuH, rowH, ch, POPUP_TOP);
            if (h != m.menuH) {
               m.menuY += m.menuH - h;
               m.menuH = h;
               Menu.cmxLim = Math.max(0, m.menuItems.size() * rowH - h);
               Menu.cmtoX = Math.min(Menu.cmtoX, Menu.cmxLim);
               Menu.cmx = Math.min(Menu.cmx, Menu.cmxLim);
            }
         } catch (Throwable t) {
            // the stock top
         }
      }

      return m.menuY - ch;
   }

   /** After Menu.startAt(items, x, y) placed a panel's item menu at x: keep it on the screen. */
   public static void fit(Menu m) {
      if (!active) {
         return;
      }

      m.menuX = Math.max(UiTheme.SP1, Math.min(m.menuX, GameCanvas.w - m.menuW - UiTheme.SP1));
      m.menuY = Math.max(UiTheme.SP1, m.menuY);
   }

   /** Top of Menu.paintMenu: true when the vertical rows were drawn. */
   public static boolean paint(Menu m, mGraphics mg) {
      if (!active) {
         return false;
      }

      GameScr scr = GameScr.gI();
      if (scr.activeRongThan && scr.isUseFreez) {
         return true; // the stock paints nothing then either
      }

      try {
         Graphics g = mg.cachedTextures;
         g.translate(-g.getTranslateX(), -g.getTranslateY());
         int y0 = Menu.menuTemY != null && Menu.menuTemY.length > 0 ? Menu.menuTemY[0] : m.menuY;
         render(g, captions, warns, m.menuSelectedItem, m.menuX, y0, m.menuW, m.menuH, rowH, Menu.cmx, numbered);
      } catch (Throwable t) {
         // a frame without the menu drawn; the next one tries again
      }

      return true;
   }

   /** The rows of a menu: pure drawing, also used by the offline render test. */
   static void render(Graphics g, String[] cap, boolean[] warn, int sel, int x, int y, int w, int h, int rh,
                      int scroll, boolean numbers) {
      int cx = g.getClipX();
      int cy = g.getClipY();
      int cw = g.getClipWidth();
      int ch = g.getClipHeight();
      UiTheme.fillSurface(g, x, y, w, h);
      g.setColor(UiTheme.BORDER);
      g.drawRect(x, y, w - 1, h - 1);
      g.clipRect(x + 1, y + 1, w - 2, h - 2);
      int lh = UiText.height(UiText.BODY);
      int numW = numbers ? UiText.width("9", UiText.BODY) + UiTheme.SP3 : 0;
      for (int i = 0; i < cap.length; i++) {
         int ry = y + i * rh - scroll;
         if (ry + rh <= y || ry >= y + h) {
            continue;
         }

         if (i == sel) {
            g.setColor(UiTheme.ACCENT);
            g.fillRect(x + 1, ry + 1, w - 2, rh - 2);
         } else if (i > 0) {
            g.setColor(UiTheme.BORDER);
            g.drawLine(x + UiTheme.SP3, ry, x + w - UiTheme.SP3, ry);
         }

         int color = i == sel ? UiTheme.SURFACE : warn != null && i < warn.length && warn[i] ? UiTheme.WARN : UiTheme.TEXT;
         int ty = ry + (rh - lh) / 2;
         if (numbers) {
            UiText.draw(g, number(i, true), x + UiTheme.SP3, ty, Graphics.TOP | Graphics.LEFT, UiText.BODY,
               i == sel ? UiTheme.SURFACE : UiTheme.TEXT_DIM, -1);
         }

         UiText.draw(g, cap[i], x + UiTheme.SP3 + numW, ty, Graphics.TOP | Graphics.LEFT, UiText.BODY, color, -1);
      }

      g.setClip(cx, cy, cw, ch);
      if (scroll > 0) { // more rows above / below: a small mark on the border
         g.setColor(UiTheme.ACCENT);
         g.fillRect(x + w / 2 - 6, y, 12, 2);
      }

      if (scroll < cap.length * rh - h) {
         g.setColor(UiTheme.ACCENT);
         g.fillRect(x + w / 2 - 6, y + h - 2, 12, 2);
      }
   }

   /**
    * Top of Menu.updateMenuKey: the stock method with the rows stacked vertically (py for px, rowH for menuW, the
    * menu rect for the tap-outside test); true when it handled the frame.
    */
   public static boolean updateKey(Menu m) {
      if (!active) {
         return false;
      }

      GameScr scr = GameScr.gI();
      if (scr.activeRongThan && scr.isUseFreez || !m.showMenu || m.isScrolling()) {
         return true;
      }

      int n = m.menuItems.size();
      boolean moved = false;
      if (GameCanvas.keyPressed[2] || GameCanvas.keyPressed[4]) {
         moved = true;
         m.menuSelectedItem--;
         if (m.menuSelectedItem < 0) {
            m.menuSelectedItem = n - 1;
         }
      } else if (GameCanvas.keyPressed[8] || GameCanvas.keyPressed[6]) {
         moved = true;
         m.menuSelectedItem++;
         if (m.menuSelectedItem > n - 1) {
            m.menuSelectedItem = 0;
         }
      } else if (GameCanvas.keyPressed[5]) {
         m.waitToPerform = 2;
      } else if (GameCanvas.keyPressed[12] && !scr.isRongThanMenu()) {
         if (m.left.idAction <= 0) {
            m.waitToPerform = 2;
         }

         SoundMn.gI();
      } else if (!scr.isRongThanMenu() && !m.disableClose && (GameCanvas.keyPressed[13] || mScreen.getCmdPointerLast(m.right))) {
         if (!m.close) {
            m.close = true;
         }

         m.isClose = true;
         SoundMn.gI();
      }

      if (moved) {
         Menu.cmtoX = scrollTo(m.menuSelectedItem, rowH, m.menuH, Menu.cmxLim);
         if (m.menuSelectedItem == n - 1 || m.menuSelectedItem == 0) {
            Menu.cmx = Menu.cmtoX;
         }
      }

      boolean free = true;
      ChatPopup cp = GameCanvas.panel.cp;
      if (cp != null && cp.isClip && GameCanvas.isPointerHoldIn(cp.cx, 0, cp.sayWidth + 2, cp.ch)) {
         free = false;
         cp.updateKey();
      }

      if (!UiBag.secondTap(m) && !m.disableClose && GameCanvas.isPointerJustRelease
         && !GameCanvas.isPointerHoldInRect(m.menuX, m.menuY, m.menuW, m.menuH) && !m.pointerIsDowning
         && !scr.isRongThanMenu() && free) {
         m.pointerDownTime = m.pointerDownFirstX = 0;
         m.pointerIsDowning = false;
         GameCanvas.clearAllPointerEvent();
         m.isClose = true;
         m.close = true;
         SoundMn.gI();
         return true;
      }

      int py = GameCanvas.py;
      if (GameCanvas.isPointerDown) {
         if (!m.pointerIsDowning && GameCanvas.isPointerHoldInRect(m.menuX, m.menuY, m.menuW, m.menuH)) {
            m.pointerDownLastX[0] = py;
            m.pointerDownFirstX = py;
            m.pointerIsDowning = true;
            m.isDownWhenRunning = m.cmRun != 0;
            m.cmRun = 0;
         } else if (m.pointerIsDowning) {
            m.pointerDownTime++;
            if (m.pointerDownTime > 5 && m.pointerDownFirstX == py && !m.isDownWhenRunning) {
               m.pointerDownFirstX = -1000;
               m.menuSelectedItem = rowAt(py, m.menuY, Menu.cmtoX, rowH, n);
            }

            int d = py - m.pointerDownLastX[0];
            if (d != 0 && m.menuSelectedItem != -1) {
               m.menuSelectedItem = -1;
            }

            for (int j = m.pointerDownLastX.length - 1; j > 0; j--) {
               m.pointerDownLastX[j] = m.pointerDownLastX[j - 1];
            }

            m.pointerDownLastX[0] = py;
            Menu.cmtoX = Math.max(0, Math.min(Menu.cmxLim, Menu.cmtoX - d));
            if (Menu.cmx < 0 || Menu.cmx > Menu.cmxLim) {
               d /= 2;
            }

            Menu.cmx -= d;
         }
      }

      if (GameCanvas.isPointerJustRelease && m.pointerIsDowning) {
         int d = py - m.pointerDownLastX[0];
         GameCanvas.isPointerJustRelease = false;
         if (Res.abs(d) < 20 && Res.abs(py - m.pointerDownFirstX) < 20 && !m.isDownWhenRunning) {
            m.cmRun = 0;
            Menu.cmtoX = Menu.cmx;
            m.pointerDownFirstX = -1000;
            m.menuSelectedItem = rowAt(py, m.menuY, Menu.cmtoX, rowH, n);
            m.pointerDownTime = 0;
            m.waitToPerform = UiWaits.MENU_TAP;
         } else if (m.menuSelectedItem != -1 && m.pointerDownTime > 5) {
            m.pointerDownTime = 0;
            m.waitToPerform = 1;
         } else if (m.menuSelectedItem == -1 && !m.isDownWhenRunning) {
            if (Menu.cmx < 0) {
               Menu.cmtoX = 0;
            } else if (Menu.cmx > Menu.cmxLim) {
               Menu.cmtoX = Menu.cmxLim;
            } else {
               int v = py - m.pointerDownLastX[0] + (m.pointerDownLastX[0] - m.pointerDownLastX[1])
                  + (m.pointerDownLastX[1] - m.pointerDownLastX[2]);
               int b = v > 10 ? 10 : v < -10 ? -10 : 0;
               m.cmRun = -b * 100;
            }
         }

         m.pointerIsDowning = false;
         m.pointerDownTime = 0;
         GameCanvas.isPointerJustRelease = false;
      }

      GameCanvas.clearKeyPressed();
      GameCanvas.clearKeyHold();
      return true;
   }
}
