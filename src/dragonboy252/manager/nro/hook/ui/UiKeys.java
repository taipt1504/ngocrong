package nro.hook.ui;

import nro.GameCanvas;
import nro.screen.GameScr;
import nro.ui.ChatPopup;
import nro.ui.ChatTextField;
import nro.ui.Menu;
import nro.ui.Panel;

/**
 * Desktop shortcuts (docs/design/client-ui.md 3.3.4), on with uikeys. Each one runs the stock handler of the row the
 * player would tap, with every check of that handler; none touches Service. Not a mod feature: no key runs a mod.
 *
 * <ul>
 * <li>B: main panel, Hành trang tab (as the stock Menu command 11000 with the tab picked);</li>
 * <li>K: main panel, Kỹ năng tab;</li>
 * <li>Z: the Đổi khu row of Chức năng (Panel.doFireTool on that row: the dead check, then openUIZone);</li>
 * <li>M: the map panel (the Nhiệm vụ tab's tap, Panel.setTypeMap, with its own guards);</li>
 * <li>1-9 while a menu is open: row n, as moving the selection there and pressing fire (waits 2 frames as a key).</li>
 * </ul>
 *
 * B and not I for the bag: under qwerty (on once any letter was typed in a TField) the stock client gives q..p to
 * the skill slots, and i is slot 8. A letter is taken only when no other input layer holds keys: no dialog, no chat
 * field, no chat popup, no mob captcha (its letters go to the server), the game screen in front; otherwise the stock
 * client gets it (a letter then opens the chat as before).
 *
 * The key arrives on the emulator's Swing thread (GameCanvas.keyPressed); latch only takes it there, before the
 * stock code sets keyAsciiPress (which GameScr would turn into a chat), and run() acts on it on the game thread at
 * the top of GameCanvas.update.
 */
public final class UiKeys {
   static final int NONE = 0;
   static final int BAG = 1;
   static final int SKILLS = 2;
   static final int ZONE = 3;
   static final int MAP = 4;
   /** MENU_ROW + n: row n (0-based) of the open menu */
   static final int MENU_ROW = 100;

   /** main panel tabs: 0 Nhiệm vụ, 1 Hành trang, 2 Kỹ năng, (3 Bang,) last Chức năng (Panel.setTypeMain) */
   static final int TAB_TASK = 0;
   static final int TAB_BAG = 1;
   static final int TAB_SKILL = 2;

   private static volatile int pending = NONE;

   private UiKeys() {
   }

   /** The shortcut a letter names, NONE for any other key. */
   static int letter(int keyCode) {
      switch (keyCode) {
         case 'b':
         case 'B':
            return BAG;
         case 'k':
         case 'K':
            return SKILLS;
         case 'z':
         case 'Z':
            return ZONE;
         case 'm':
         case 'M':
            return MAP;
         default:
            return NONE;
      }
   }

   /** 1-9 as a menu row (0-based), -1 for any other key. */
   static int digitRow(int keyCode) {
      return keyCode >= '1' && keyCode <= '9' ? keyCode - '1' : -1;
   }

   /**
    * Whether a letter shortcut may take the key: the game screen in front with no input layer above it. A main panel
    * already open may switch tab; any other panel (shop, chest, zone list...) keeps the key as stock.
    */
   static boolean letterFree(boolean on, boolean gameScreen, boolean dialog, boolean chatField, boolean panelChat,
                             boolean chatPopup, boolean captcha, boolean menu, boolean panelOpen, int panelType) {
      return on && gameScreen && !dialog && !chatField && !panelChat && !chatPopup && !captcha && !menu
         && (!panelOpen || panelType == 0);
   }

   /** Whether a digit may pick a menu row: a menu open, in front (no dialog, chat or chat popup), row on the list. */
   static boolean digitFree(boolean on, boolean menu, boolean dialog, boolean chatField, boolean chatPopup, int row,
                            int rows) {
      return on && menu && !dialog && !chatField && !chatPopup && row >= 0 && row < rows;
   }

   /**
    * GameCanvas.keyPressed, before anything else (Swing thread): true takes the key from the stock client, which then
    * never sees it; run() handles it on the game thread.
    */
   public static boolean latch(int keyCode) {
      try {
         if (!UiFlags.keys) {
            return false;
         }

         int shortcut = letter(keyCode);
         int row = digitRow(keyCode);
         if (shortcut == NONE && row < 0) {
            return false;
         }

         boolean dialog = GameCanvas.currentDialog != null;
         boolean chatField = ChatTextField.gI().isShow;
         boolean chatPopup = ChatPopup.currChatPopup != null || ChatPopup.serverChatPopUp != null;
         Menu menu = GameCanvas.menu;
         boolean menuOpen = menu != null && menu.showMenu;
         if (row >= 0) {
            int rows = menuOpen && menu.menuItems != null ? menu.menuItems.size() : 0;
            if (!digitFree(true, menuOpen, dialog, chatField, chatPopup, row, rows)) {
               return false;
            }

            pending = MENU_ROW + row;
            return true;
         }

         GameScr scr = GameScr.instance;
         Panel panel = GameCanvas.panel;
         boolean panelChat = panel != null && panel.chatTField != null && panel.chatTField.isShow;
         if (!letterFree(true, scr != null && GameCanvas.currentScreen == scr, dialog, chatField, panelChat, chatPopup,
            scr != null && scr.mobCapcha != null, menuOpen, panel != null && panel.isShow, panel != null ? panel.type : -1)) {
            return false;
         }

         pending = shortcut;
         return true;
      } catch (Throwable t) {
         return false; // never break the stock key path
      }
   }

   /** Top of GameCanvas.update (game thread): runs the latched shortcut, if any. */
   public static void run() {
      int k = pending;
      if (k == NONE) {
         return;
      }

      pending = NONE;
      try {
         if (k >= MENU_ROW) {
            menuRow(GameCanvas.menu, k - MENU_ROW);
            return;
         }

         Panel p = GameCanvas.panel;
         if (p == null || p.isShow && p.type != 0 || GameCanvas.currentDialog != null || GameCanvas.menu.showMenu) {
            return; // the screen changed between the key and this frame: drop it, as a tap on a row now hidden
         }

         switch (k) {
            case BAG:
               mainTab(p, TAB_BAG);
               break;
            case SKILLS:
               mainTab(p, TAB_SKILL);
               break;
            case ZONE:
               zone(p);
               break;
            case MAP:
               map(p);
               break;
            default:
               break;
         }
      } catch (Throwable t) {
         // a shortcut that fails is a key that did nothing
      }
   }

   /** The menu's own fire path on row n (Menu.updateMenuKey, keyPressed[5]): select it, perform after 2 frames. */
   static void menuRow(Menu m, int row) {
      if (m == null || !m.showMenu || m.menuItems == null || row < 0 || row >= m.menuItems.size() || m.isScrolling()) {
         return;
      }

      GameScr scr = GameScr.instance;
      if (scr != null && scr.activeRongThan && scr.isUseFreez) {
         return; // updateMenuKey's own guard: no key works on that menu
      }

      m.menuSelectedItem = row;
      m.waitToPerform = 2;
   }

   /** The main panel on a tab, as Menu command 11000 (setTypeMain, show) with the tab the player would tap. */
   static void mainTab(Panel p, int tab) {
      p.currentTabIndex = tab;
      p.setTypeMain();
      if (!p.isShow) {
         p.show();
      }
   }

   /** Index of Chức năng among the main tabs: the last one (4 with Bang, 3 without; Panel.setTypeMain). */
   static int toolTab(int tabs) {
      return tabs - 1;
   }

   /**
    * Đổi khu: the Chức năng tab, then doFireTool on its shown row 0, which is Đổi khu (UiMenus.zoneFirst moves it
    * there). doFireTool maps the row back to the stock case: the dead check (statusMe 14), then openUIZone, the
    * zone panel; the pet branch has its own switch with the same case. Nothing when the list has no Đổi khu.
    */
   static void zone(Panel p) {
      if (p.mainTabName == null) {
         return;
      }

      mainTab(p, toolTab(p.mainTabName.length));
      if (!UiMenus.zoneShownFirst()) {
         return;
      }

      p.selected = 0;
      p.doFireTool();
   }

   /** The map: the Nhiệm vụ tab and its tap's handler, setTypeMap (it checks isMapFize and isPaintMap itself). */
   static void map(Panel p) {
      mainTab(p, TAB_TASK);
      p.setTypeMap();
   }
}
