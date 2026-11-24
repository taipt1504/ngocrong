package nro.hook.ui;

import nro.GameCanvas;
import nro.gfx.mGraphics;
import nro.screen.GameScr;
import nro.ui.ChatPopup;
import nro.ui.ChatTextField;
import nro.ui.Command;
import nro.ui.Menu;
import nro.ui.Panel;

/**
 * Desktop shortcuts (docs/design/client-ui.md 3.3.4), on with uikeys. B, K, Z, M, digits and the right click run the
 * stock handler of the row the player would tap. MOD DP 250's letters (x [ ] a c d f n, see DP_MENU) run the
 * mod: its menu, a zone change, a capsule or earring use, or flip a setting through ModEdits.
 *
 * <ul>
 * <li>B: main panel, Hành trang tab (as the stock Menu command 11000 with the tab picked);</li>
 * <li>K: main panel, Kỹ năng tab;</li>
 * <li>Z: the Đổi khu row of Chức năng (Panel.doFireTool on that row: the dead check, then openUIZone);</li>
 * <li>M: the map panel (the Nhiệm vụ tab's tap, Panel.setTypeMap, with its own guards);</li>
 * <li>1-9 while a menu is open: row n, as moving the selection there and pressing fire (waits 2 frames as a key),
 * only on a menu with no row that spends or moves the character (digitSafe): an NPC or server menu, or one whose
 * rows name a purchase, sale, upgrade, exchange, use, travel or a price, keeps the stock keys (2/4/6/8 move, 5 runs
 * the lit row), so a digit never buys or teleports by accident;</li>
 * <li>0-9 on the zone panel (type 3): the zone of that number, as selecting its row and pressing fire;</li>
 * <li>right click on an item of the bag, a shop, the chest, the upgrade or trade panel: its stock menu at once, as the
 * tap's own fire path without the tap's 10-frame wait (the emulator sends a right click as one key code carrying the
 * point, never as a tap: it neither moves the character nor counts towards the bag's double tap).</li>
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
   /** MOD DP 250's keys (AutoMenu.cmc): x the mod menu, [ ] zone -1 / +1, a Tự đánh, c capsule, d Đóng băng quái,
    * f bông tai Porata, n Auto nhặt. Its b, k, m, j, l stay ours (above); its e (Tự hồi sinh) and i (lock the target)
    * are the stock skill slots 3 and 8 under qwerty here, so they stay the game's; DP_REVIVE and DP_LOCK run from
    * the chat commands instead. */
   static final int DP_MENU = 10;
   static final int DP_ZONE_PREV = 11;
   static final int DP_ZONE_NEXT = 12;
   static final int DP_AK = 13;
   static final int DP_CAPSULE = 14;
   static final int DP_FREEZE = 15;
   static final int DP_REVIVE = 16;
   static final int DP_FUSE = 17;
   static final int DP_LOCK = 18;
   static final int DP_PICK = 19;
   /** MENU_ROW + n: row n (0-based) of the open menu */
   static final int MENU_ROW = 100;
   /** ZONE_PICK + n: zone number n on the zone panel */
   static final int ZONE_PICK = 200;
   /** a right click, at (rightX, rightY) */
   static final int RIGHT = 5;
   /**
    * The emulator's right click code: RIGHT_CLICK - (x << 12 | y), x and y within 0..4095 (emulator
    * SwingDisplayComponentMouseListener.rightClickCode, RightClickTest there).
    */
   static final int RIGHT_CLICK = -0x10000000;

   private static volatile int rightX;
   private static volatile int rightY;

   /**
    * idAction of the commands of a menu an NPC or the server opens: GameScr.createMenu (11057), Controller's
    * OPEN_UI_NEWMENU (88817), OPEN_MENU_ID (88819), OPEN_UI_MENU (88820, 88822), magic tree (888392) and
    * GameCanvas' NPC sub-menu (88821). Digits never run their rows.
    */
   static final int[] NPC_ACTIONS = {11057, 88817, 88819, 88820, 88821, 88822, 888392};

   /**
    * Words (lower case, with and without tones) of a row that spends, sells, upgrades, exchanges, uses, drops or moves
    * the character. Matched as substrings, so a few harmless rows also match ("phép", "bạn"): that only leaves the
    * stock keys on, never runs anything.
    */
   static final String[] RISK = {
      "mua", "bán", "ban", "cửa hàng", "cua hang", "shop", "nâng", "nang cap", "ép", "ep sao", "đổi", "doi", "dịch chuyển", "dich chuyen", "đi tới",
      "di toi", "tới", "đến", "về", "bay", "dùng", "dung", "sử dụng", "su dung", "bỏ", "vứt", "xoá", "xóa", "huỷ",
      "hủy", "nạp", "nap", "giao dịch", "trao", "rút", "gửi", "gui", "ký gửi", "quay", "đập", "khảm", "pha lê", "cược",
      "đặt", "học", "hoc", "giá", "lệ phí", "mất phí", "vàng", "vang", "ngọc", "ngoc", "xu", "tiền", "tien", "triệu", "tỷ", "hồi sinh"
   };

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
         case 'x':
         case 'X':
            return DP_MENU;
         case '[':
            return DP_ZONE_PREV;
         case ']':
            return DP_ZONE_NEXT;
         case 'a':
         case 'A':
            return DP_AK;
         case 'c':
         case 'C':
            return DP_CAPSULE;
         case 'd':
         case 'D':
            return DP_FREEZE;
         case 'f':
         case 'F':
            return DP_FUSE;
         case 'n':
         case 'N':
            return DP_PICK;
         default:
            return NONE;
      }
   }

   /** 1-9 as a menu row (0-based), -1 for any other key. */
   static int digitRow(int keyCode) {
      return keyCode >= '1' && keyCode <= '9' ? keyCode - '1' : -1;
   }

   static boolean isRightClick(int keyCode) {
      return keyCode <= RIGHT_CLICK && keyCode >= RIGHT_CLICK - 0xFFFFFF;
   }

   static int rightClickX(int keyCode) {
      return (RIGHT_CLICK - keyCode) >> 12;
   }

   static int rightClickY(int keyCode) {
      return (RIGHT_CLICK - keyCode) & 0xFFF;
   }

   /** Panels whose tap on a row opens that item's menu: the bag, a shop, the chest, upgrade, trade. */
   static boolean itemPanel(int type, boolean tabInven) {
      return tabInven || type == 1 || type == 2 || type == 12 || type == 13;
   }

   /** 0-9 as a zone number, -1 for any other key. */
   static int digitZone(int keyCode) {
      return keyCode >= '0' && keyCode <= '9' ? keyCode - '0' : -1;
   }

   /**
    * Whether digits may run the rows of a menu: no row from an NPC or server menu (NPC_ACTIONS), no row naming a risky
    * action (RISK) or a price ("500k", "5 tr"). Anything else (the skill slot menu, Chức năng's own menus) takes them.
    */
   static boolean digitSafe(String[] captions, int[] actions) {
      for (int i = 0; i < actions.length; i++) {
         for (int j = 0; j < NPC_ACTIONS.length; j++) {
            if (actions[i] == NPC_ACTIONS[j]) {
               return false;
            }
         }
      }

      for (int i = 0; i < captions.length; i++) {
         String c = captions[i] == null ? "" : captions[i].toLowerCase().replace('\n', ' ');
         for (int j = 0; j < RISK.length; j++) {
            if (c.indexOf(RISK[j]) >= 0) {
               return false;
            }
         }

         if (price(c)) {
            return false;
         }
      }

      return true;
   }

   /** A number followed by k, tr or m (spaces, dots and commas between allowed): "500k", "5 tr", "1.000m". */
   static boolean price(String c) {
      int n = c.length();
      for (int i = 0; i < n; i++) {
         if (!Character.isDigit(c.charAt(i))) {
            continue;
         }

         int j = i + 1;
         while (j < n && (Character.isDigit(c.charAt(j)) || c.charAt(j) == '.' || c.charAt(j) == ',' || c.charAt(j) == ' ')) {
            j++;
         }

         if (j < n && (c.charAt(j) == 'k' || c.charAt(j) == 'm' || c.startsWith("tr", j))) {
            int e = c.charAt(j) == 't' ? j + 2 : j + 1;
            if (e >= n || !isLetter(c.charAt(e))) {
               return true;
            }
         }

         i = j;
      }

      return false;
   }

   /** A letter, CLDC only: ASCII case, and any non-ASCII character (the Vietnamese letters) counts as one. */
   static boolean isLetter(char ch) {
      return ch > 127 || Character.isLowerCase(ch) || Character.isUpperCase(ch);
   }

   /** digitSafe on the commands of a menu (a null row reads as an empty caption). */
   static boolean menuSafe(Menu m) {
      int n = m.menuItems.size();
      String[] captions = new String[n];
      int[] actions = new int[n];
      for (int i = 0; i < n; i++) {
         Command c = (Command)m.menuItems.elementAt(i);
         captions[i] = c == null ? null : c.caption;
         actions[i] = c == null ? 0 : c.idAction;
      }

      return digitSafe(captions, actions);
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

   /**
    * Whether a digit may pick a menu row: a menu open, in front (no dialog, chat or chat popup), row on the list, the
    * menu safe for digits (digitSafe).
    */
   static boolean digitFree(boolean on, boolean menu, boolean dialog, boolean chatField, boolean chatPopup, int row,
                            int rows, boolean safe) {
      return on && menu && !dialog && !chatField && !chatPopup && row >= 0 && row < rows && safe;
   }

   /** Whether a digit may pick a zone: the zone panel in front, no menu, dialog, chat or chat popup above it. */
   static boolean zoneDigitFree(boolean on, boolean panelOpen, int panelType, boolean menu, boolean dialog,
                                boolean chatField, boolean panelChat, boolean chatPopup) {
      return on && panelOpen && panelType == 3 && !menu && !dialog && !chatField && !panelChat && !chatPopup;
   }

   /**
    * GameCanvas.keyPressed, before anything else (Swing thread): true takes the key from the stock client, which then
    * never sees it; run() handles it on the game thread.
    */
   public static boolean latch(int keyCode) {
      try {
         if (isRightClick(keyCode)) {
            if (UiFlags.keys) { // never reaches the stock code, which knows no such key
               rightX = rightClickX(keyCode) / mGraphics.zoomLevel; // as TCanvas.pointerPressed
               rightY = rightClickY(keyCode) / mGraphics.zoomLevel;
               pending = RIGHT;
            }

            return true;
         }

         if (!UiFlags.keys) {
            return false;
         }

         int shortcut = letter(keyCode);
         int row = digitRow(keyCode);
         int zone = digitZone(keyCode);
         if (shortcut == NONE && zone < 0) {
            return false;
         }

         boolean dialog = GameCanvas.currentDialog != null;
         boolean chatField = ChatTextField.gI().isShow;
         boolean chatPopup = ChatPopup.currChatPopup != null || ChatPopup.serverChatPopUp != null;
         Menu menu = GameCanvas.menu;
         boolean menuOpen = menu != null && menu.showMenu;
         Panel panel = GameCanvas.panel;
         boolean panelChat = panel != null && panel.chatTField != null && panel.chatTField.isShow;
         if (zone >= 0) {
            if (menuOpen) {
               int rows = menu.menuItems != null ? menu.menuItems.size() : 0;
               if (!digitFree(true, true, dialog, chatField, chatPopup, row, rows, rows > 0 && menuSafe(menu))) {
                  return false;
               }

               pending = MENU_ROW + row;
               return true;
            }

            if (!zoneDigitFree(true, panel != null && panel.isShow, panel != null ? panel.type : -1, false, dialog,
               chatField, panelChat, chatPopup)
               || GameScr.instance == null || zoneIndex(GameScr.instance.zones, zone, panel.currentListLength) < 0) {
               return false; // no such zone: the stock keys keep moving the list
            }

            pending = ZONE_PICK + zone;
            return true;
         }

         GameScr scr = GameScr.instance;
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
         if (k >= ZONE_PICK) {
            zonePick(GameCanvas.panel, k - ZONE_PICK);
            return;
         }

         if (k >= MENU_ROW) {
            menuRow(GameCanvas.menu, k - MENU_ROW);
            return;
         }

         if (k == RIGHT) {
            rightClick(rightX, rightY);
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
               dp(k);
               break;
         }
      } catch (Throwable t) {
         // a shortcut that fails is a key that did nothing
      }
   }

   /** MOD DP 250's keys; a setting it flips goes through ModEdits (the manager keeps it as this account's own). */
   static void dp(int k) {
      switch (k) {
         case DP_MENU:
            ModMenu.open();
            break;
         case DP_ZONE_PREV:
         case DP_ZONE_NEXT:
            int z = nro.map.TileMap.zoneID + (k == DP_ZONE_NEXT ? 1 : -1);
            if (z >= 0) nro.hook.control.Actions.run("zone", String.valueOf(z));
            break;
         case DP_AK:
            flip("ak", "Tự đánh");
            break;
         case DP_CAPSULE:
            nro.hook.control.Actions.run("capsule", "");
            break;
         case DP_FREEZE:
            flip("dbq", "Đóng băng quái");
            break;
         case DP_REVIVE:
            flip("hoisinh", "Tự hồi sinh");
            break;
         case DP_FUSE:
            nro.hook.pet.PetKeeper.fuseKey(); // the earring; a split sends the pet home (Cho đệ về nhà)
            break;
         case DP_LOCK:
            nro.model.Char me = nro.model.Char.myCharz();
            if (nro.mod.auto.KeepTarget.target != null) {
               nro.mod.auto.KeepTarget.target = null;
               GameScr.info1.addInfo("Bỏ khoá mục tiêu", 0);
            } else if (me.charFocus != null) {
               nro.mod.auto.KeepTarget.target = me.charFocus;
               GameScr.info1.addInfo("Khoá: " + me.charFocus.cName, 0);
            }
            break;
         case DP_PICK:
            flip("anhat", "Auto nhặt");
            break;
         default:
            break;
      }
   }

   private static void flip(String key, String label) {
      boolean on = !"1".equals(nro.hook.control.ModControl.get(key));
      nro.hook.control.ModEdits.edit(key, on ? "1" : "0");
      GameScr.info1.addInfo(label + ": " + (on ? "ON" : "OFF"), 0);
   }


   /**
    * The menu's own fire path on row n (Menu.updateMenuKey, keyPressed[5]): select it, perform after 2 frames. The
    * menu is judged again here, on the game thread: the server may have opened another one since the key.
    */
   static void menuRow(Menu m, int row) {
      if (m == null || !m.showMenu || m.menuItems == null || row < 0 || row >= m.menuItems.size() || m.isScrolling()
         || !menuSafe(m)) {
         return;
      }

      GameScr scr = GameScr.instance;
      if (scr != null && scr.activeRongThan && scr.isUseFreez) {
         return; // updateMenuKey's own guard: no key works on that menu
      }

      m.menuSelectedItem = row;
      m.waitToPerform = 2;
   }

   /**
    * Zone n on the zone panel: its row selected, then the panel's fire key (Panel.updateKey, keyPressed[5]: the
    * select command's action, or doFireZone after 2 frames). Nothing when the list has no zone n.
    */
   static void zonePick(Panel p, int zone) {
      GameScr scr = GameScr.instance;
      if (p == null || !p.isShow || p.type != 3 || scr == null || GameCanvas.menu.showMenu
         || GameCanvas.currentDialog != null) {
         return;
      }

      int at = zoneIndex(scr.zones, zone, p.currentListLength);
      if (at < 0) {
         return;
      }

      p.selected = at;
      if (p.cmdSelect != null && p.cmdSelect.idAction > 0) {
         p.perform(p.cmdSelect.idAction, p.cmdSelect.p);
      } else {
         p.waitToPerform = 2;
      }
   }

   /**
    * A right click at (x, y): over an item row of a panel in front (the second panel first, where shown), that row
    * selected and the panel's own fire path run (waitToPerform, as the tap sets it, here 1 frame instead of 10): the
    * item's stock menu opens. The tap's own bookkeeping (UiBag's double tap) is left out on purpose.
    */
   static void rightClick(int x, int y) {
      if (GameCanvas.menu.showMenu || GameCanvas.currentDialog != null || ChatTextField.gI().isShow) {
         return;
      }

      Panel p2 = GameCanvas.panel2;
      Panel p = p2 != null && p2.isShow && inList(p2, x, y) ? p2 : GameCanvas.panel;
      if (p == null || !p.isShow || !inList(p, x, y) || !itemPanel(p.type, p.isTabInven()) || p.waitToPerform > 0) {
         return;
      }

      int i = p.listIndexAt(x, y);
      if (i < (p.invGrid ? 1 : 0) || i >= p.currentListLength) {
         return; // the bag grid's header row, or past the list
      }

      p.selected = i;
      p.checkOptionSelect();
      p.waitToPerform = 1;
   }

   static boolean inList(Panel p, int x, int y) {
      return x >= p.xScroll && x < p.xScroll + p.wScroll && y >= p.yScroll && y < p.yScroll + p.hScroll;
   }

   /** The list index of zone number zone among the first n of zones, -1 when it is not there. */
   static int zoneIndex(int[] zones, int zone, int n) {
      if (zones == null) {
         return -1;
      }

      for (int i = 0; i < zones.length && i < n; i++) {
         if (zones[i] == zone) {
            return i;
         }
      }

      return -1;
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
