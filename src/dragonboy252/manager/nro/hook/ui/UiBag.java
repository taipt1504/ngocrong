package nro.hook.ui;

import nro.GameCanvas;
import nro.ui.Command;
import nro.ui.Menu;
import nro.ui.Panel;
import nro.util.MyVector;

/**
 * Double tap on a bag cell uses the item (docs/design/client-ui.md 3.3.2): the same as tapping the cell, then the
 * menu's first row "Dùng" (Panel.doFireInventory's command 2000 or 2001), through the menu's own tap path (select,
 * perform after UiWaits.MENU_TAP frames), so the packets and the server's own Yes/No popups are those of the two taps.
 * Only in the main panel (type 0) on Hành trang: in an upgrade (12) or trade (13) panel the first row is "dùng để nâng
 * cấp" / "dùng để giao dịch", and a double tap there opens the menu as one tap does. No setting: a default of the UI.
 *
 * Two ways the second tap comes: before the panel's own wait after the first tap (10 frames) ran out, so the panel
 * still waits to open the menu (tap: flagged, and the menu picks Dùng as it opens), or once the menu is open, as a tap
 * on the cell outside it, which stock closes the menu with (secondTap: Dùng instead).
 */
public final class UiBag {
   /** two taps within this many ms are a double tap */
   static final long WINDOW = 450L;
   /** and at most this far apart, in logical px */
   static final int NEAR = 12;
   /** Panel.doFireInventory: Dùng for a worn-type item, Dùng for any other */
   static final int USE_BODY = 2000;
   static final int USE = 2001;

   private static int lastIndex = -1;
   private static long lastAt;
   private static int lastX;
   private static int lastY;
   /** a second tap came while the panel still waited: Dùng as soon as the menu opens */
   private static boolean doubled;
   /** the menu opened by the last tap and its Dùng, waiting for a second tap on the cell */
   private static Command openUse;

   private UiBag() {
   }

   /** Whether two taps make a double tap: same cell, within WINDOW ms and NEAR px. */
   static boolean isDouble(int index, long at, int x, int y, int lastIndex, long lastAt, int lastX, int lastY) {
      return index > 0 && index == lastIndex && at - lastAt >= 0 && at - lastAt <= WINDOW
         && Math.abs(x - lastX) <= NEAR && Math.abs(y - lastY) <= NEAR;
   }

   /** Whether a menu's first row is the bag's Dùng. */
   static boolean isUse(int idAction) {
      return idAction == USE || idAction == USE_BODY;
   }

   /** Whether a panel is the bag a double tap uses an item in: the main panel, Hành trang tab. */
   static boolean bag(boolean mainPanel, int type, int tab) {
      return mainPanel && type == 0 && tab == 1;
   }

   /** Panel's tap release on a row or cell, before its own wait starts (Panel.updateKeyScrollView). */
   public static void tap(Panel p) {
      try {
         if (!bag(p == GameCanvas.panel, p.type, p.currentTabIndex)) {
            lastIndex = -1;
            return;
         }

         long now = System.currentTimeMillis();
         doubled = p.waitToPerform > 0 && isDouble(p.selected, now, GameCanvas.px, GameCanvas.py, lastIndex, lastAt, lastX, lastY);
         lastIndex = doubled ? -1 : p.selected;
         lastAt = now;
         lastX = GameCanvas.px;
         lastY = GameCanvas.py;
         openUse = null;
      } catch (Throwable t) {
         doubled = false;
      }
   }

   /** Panel.doFireInventory opened the item menu (after GameCanvas.menu.startAt). */
   public static void opened(Panel p, MyVector items) {
      try {
         openUse = null;
         Command first = items != null && items.size() > 0 ? (Command)items.elementAt(0) : null;
         boolean use = first != null && isUse(first.idAction) && bag(p == GameCanvas.panel, p.type, p.currentTabIndex);
         Menu m = GameCanvas.menu;
         if (use && doubled && m.showMenu && m.menuItems == items) {
            pick(m);
         } else if (use && lastIndex == p.selected) {
            openUse = first; // a second tap on the cell, while the menu is open, uses it
         }
      } catch (Throwable t) {
         // the menu stays as stock opened it
      } finally {
         doubled = false;
      }
   }

   /**
    * Menu.updateMenuKey, before a tap release outside the menu closes it: true when that release is the second tap
    * on the cell whose menu this is, which then runs Dùng instead.
    */
   public static boolean secondTap(Menu m) {
      Command use = openUse;
      if (use == null || !GameCanvas.isPointerJustRelease) {
         return false;
      }

      openUse = null;
      try {
         if (m.menuItems == null || m.menuItems.size() == 0 || m.menuItems.elementAt(0) != use
            || !isDouble(lastIndex, System.currentTimeMillis(), GameCanvas.px, GameCanvas.py, lastIndex, lastAt, lastX, lastY)) {
            return false;
         }

         lastIndex = -1;
         pick(m);
         m.pointerIsDowning = false;
         GameCanvas.clearAllPointerEvent();
         return true;
      } catch (Throwable t) {
         return false;
      }
   }

   /** The menu's tap on its first row (Menu.updateMenuKey's release): select it, perform after MENU_TAP frames. */
   private static void pick(Menu m) {
      m.menuSelectedItem = 0;
      m.waitToPerform = UiWaits.MENU_TAP;
   }
}
