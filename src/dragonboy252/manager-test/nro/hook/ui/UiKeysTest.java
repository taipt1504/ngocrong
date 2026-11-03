package nro.hook.ui;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.junit.Test;

/**
 * Desktop shortcuts (docs/design/client-ui.md 3.3.4): each runs the stock handler of its on-screen row, never a
 * packet of its own, and only when no other input layer holds the keys. Panel and Menu cannot be built in a plain
 * JUnit run (their constructors load images), so the handlers are checked on the source.
 */
public class UiKeysTest {
   @Test
   public void lettersAndDigits() {
      assertEquals(UiKeys.BAG, UiKeys.letter('b'));
      assertEquals(UiKeys.BAG, UiKeys.letter('B'));
      assertEquals(UiKeys.SKILLS, UiKeys.letter('k'));
      assertEquals(UiKeys.ZONE, UiKeys.letter('z'));
      assertEquals(UiKeys.MAP, UiKeys.letter('M'));
      // q..p are the stock skill slots under qwerty (GameScr.updateKey): none of them is a shortcut
      for (char c : "qwertyuiop".toCharArray()) {
         assertEquals("stock skill key " + c, UiKeys.NONE, UiKeys.letter(c));
      }

      assertEquals(UiKeys.NONE, UiKeys.letter(-5));
      assertEquals(0, UiKeys.digitRow('1'));
      assertEquals(8, UiKeys.digitRow('9'));
      assertEquals(-1, UiKeys.digitRow('0'));
      assertEquals(-1, UiKeys.digitRow('a'));
   }

   @Test
   public void aLetterIsTakenOnlyWithNoOtherInputLayer() {
      assertTrue(UiKeys.letterFree(true, true, false, false, false, false, false, false, false, -1));
      assertTrue("the main panel open: switch its tab", UiKeys.letterFree(true, true, false, false, false, false, false, false, true, 0));
      assertFalse("uikeys off", UiKeys.letterFree(false, true, false, false, false, false, false, false, false, -1));
      assertFalse("login, server list...", UiKeys.letterFree(true, false, false, false, false, false, false, false, false, -1));
      assertFalse("dialog", UiKeys.letterFree(true, true, true, false, false, false, false, false, false, -1));
      assertFalse("typing a chat", UiKeys.letterFree(true, true, false, true, false, false, false, false, false, -1));
      assertFalse("typing in the panel", UiKeys.letterFree(true, true, false, false, true, false, false, false, true, 0));
      assertFalse("chat popup", UiKeys.letterFree(true, true, false, false, false, true, false, false, false, -1));
      assertFalse("mob captcha: its letters go to the server", UiKeys.letterFree(true, true, false, false, false, false, true, false, false, -1));
      assertFalse("menu open", UiKeys.letterFree(true, true, false, false, false, false, false, true, false, -1));
      assertFalse("shop, chest, zone list", UiKeys.letterFree(true, true, false, false, false, false, false, false, true, 1));
   }

   @Test
   public void aDigitPicksARowOfTheMenuInFront() {
      assertTrue(UiKeys.digitFree(true, true, false, false, false, 0, 3, true));
      assertTrue(UiKeys.digitFree(true, true, false, false, false, 2, 3, true));
      assertFalse("no such row: the stock client keeps the key", UiKeys.digitFree(true, true, false, false, false, 3, 3, true));
      assertFalse("no menu: digits move or chat as stock", UiKeys.digitFree(true, false, false, false, false, 0, 0, true));
      assertFalse(UiKeys.digitFree(false, true, false, false, false, 0, 3, true));
      assertFalse(UiKeys.digitFree(true, true, true, false, false, 0, 3, true));
      assertFalse(UiKeys.digitFree(true, true, false, true, false, 0, 3, true));
      assertFalse(UiKeys.digitFree(true, true, false, false, true, 0, 3, true));
      assertFalse("a menu that spends or teleports keeps 2/4/6/8/5", UiKeys.digitFree(true, true, false, false, false, 0, 3, false));
      assertEquals(0, UiKeys.digitZone('0'));
      assertEquals(9, UiKeys.digitZone('9'));
      assertEquals(-1, UiKeys.digitZone('a'));
   }

   private static final int[] PLAIN = {0, 0, 0};

   @Test
   public void digitsRunOnlyMenusThatNeitherSpendNorTeleport() {
      // the skill slot menus (GameScr.doSetOnScreenSkill / doSetKeySkill): the menu digits are for
      assertTrue(UiKeys.digitSafe(new String[]{"Vào ô\nthứ 1", "Vào ô\nthứ 2", "Vào ô\nthứ 3"}, new int[]{11120, 11120, 11120}));
      assertTrue(UiKeys.digitSafe(new String[]{"Vào\nphím Q", "Vào\nphím W"}, new int[]{11121, 11121}));
      assertTrue(UiKeys.digitSafe(new String[]{"Gán phím", "Đóng"}, new int[]{9003, 2}));
      assertTrue(UiKeys.digitSafe(new String[]{"Kiệt sức", "Chờ"}, new int[]{110381, 110382}));
      // a menu opened by an NPC or the server, whatever its rows say
      assertFalse(UiKeys.digitSafe(new String[]{"Nói chuyện", "Từ chối"}, new int[]{11057, 11057}));
      assertFalse(UiKeys.digitSafe(new String[]{"Ok"}, new int[]{88817}));
      assertFalse(UiKeys.digitSafe(new String[]{"Thu hoạch"}, new int[]{888392}));
      assertFalse(UiKeys.digitSafe(new String[]{"A", "B"}, new int[]{88819, 88820}));
      assertFalse(UiKeys.digitSafe(new String[]{"A"}, new int[]{88821}));
      assertFalse(UiKeys.digitSafe(new String[]{"A"}, new int[]{88822}));
      // shop, upgrade, exchange, travel, use, drop, prices: any one row is enough
      String[][] risky = {
         {"Cửa hàng"}, {"Mua"}, {"Bán"}, {"Nâng cấp", "Đóng"}, {"Ép sao"}, {"Đổi đồ"}, {"Dịch chuyển"}, {"Đi tới Namếc"},
         {"Về nhà"}, {"Hồi sinh\nngay\n(1 ngọc)"}, {"Sử dụng", "Bỏ ra", "Đóng"}, {"Dùng"}, {"Giá 5 tr"}, {"500k"},
         {"Quay 1 lần"}, {"Ký gửi"}, {"MUA NGAY"}, {"10 vàng"}, {"Xóa"}, {"Học"}
      };
      for (int i = 0; i < risky.length; i++) {
         int[] actions = new int[risky[i].length];
         assertFalse(risky[i][0], UiKeys.digitSafe(risky[i], actions));
         String last = risky[i][risky[i].length - 1].equals("Đóng") ? risky[i][0] : risky[i][risky[i].length - 1];
         String[] withSafe = new String[]{"Vào ô\nthứ 1", last};
         assertFalse("one risky row among safe ones: " + last, UiKeys.digitSafe(withSafe, new int[]{11120, 11120}));
      }

      assertTrue("a slot number is no price", UiKeys.price("5k") && !UiKeys.price("thứ 1") && !UiKeys.price("ô 12 khu"));
      assertTrue(UiKeys.price("1.000m") && UiKeys.price("5 tr") && !UiKeys.price("2 trận") && !UiKeys.price("3 kẻ"));
      assertTrue(UiKeys.digitSafe(new String[]{null, ""}, PLAIN));
   }

   @Test
   public void aDigitOnTheZonePanelPicksThatZoneNumber() {
      assertTrue(UiKeys.zoneDigitFree(true, true, 3, false, false, false, false, false));
      assertFalse("another panel", UiKeys.zoneDigitFree(true, true, 1, false, false, false, false, false));
      assertFalse("panel closed", UiKeys.zoneDigitFree(true, false, 3, false, false, false, false, false));
      assertFalse(UiKeys.zoneDigitFree(false, true, 3, false, false, false, false, false));
      assertFalse(UiKeys.zoneDigitFree(true, true, 3, true, false, false, false, false));
      assertFalse(UiKeys.zoneDigitFree(true, true, 3, false, true, false, false, false));
      assertFalse(UiKeys.zoneDigitFree(true, true, 3, false, false, true, false, false));
      assertFalse(UiKeys.zoneDigitFree(true, true, 3, false, false, false, true, false));
      assertFalse(UiKeys.zoneDigitFree(true, true, 3, false, false, false, false, true));
      int[] zones = {0, 1, 2, 5, 7};
      assertEquals(3, UiKeys.zoneIndex(zones, 5, 5));
      assertEquals("the number shown, not the row", 0, UiKeys.zoneIndex(zones, 0, 5));
      assertEquals(-1, UiKeys.zoneIndex(zones, 3, 5));
      assertEquals("beyond the list shown", -1, UiKeys.zoneIndex(zones, 7, 4));
      assertEquals(-1, UiKeys.zoneIndex(null, 1, 5));
   }

   /** -0x10000000 - (100 << 12 | 200): the emulator's RightClickTest pins the same number */
   static final int RIGHT_100_200 = -268845256;

   @Test
   public void aRightClickCarriesItsPointAndOpensOnlyItemMenus() {
      assertTrue(UiKeys.isRightClick(RIGHT_100_200));
      assertEquals(100, UiKeys.rightClickX(RIGHT_100_200));
      assertEquals(200, UiKeys.rightClickY(RIGHT_100_200));
      assertEquals(0, UiKeys.rightClickX(UiKeys.RIGHT_CLICK));
      assertEquals(4095, UiKeys.rightClickY(UiKeys.RIGHT_CLICK - 0xFFFFFF));
      assertFalse("stock key codes", UiKeys.isRightClick(-5) || UiKeys.isRightClick('b') || UiKeys.isRightClick(-39));
      assertFalse(UiKeys.isRightClick(UiKeys.RIGHT_CLICK - 0x1000000));
      assertTrue("the bag", UiKeys.itemPanel(0, true));
      assertFalse("Nhiệm vụ, Kỹ năng, Chức năng", UiKeys.itemPanel(0, false));
      assertTrue("shop, chest, upgrade, trade", UiKeys.itemPanel(1, false) && UiKeys.itemPanel(2, false)
         && UiKeys.itemPanel(12, false) && UiKeys.itemPanel(13, false));
      assertFalse("zone list", UiKeys.itemPanel(3, false));
   }

   @Test
   public void chucNangIsTheLastMainTab() {
      assertEquals("Nhiệm vụ, Hành trang, Kỹ năng, Chức năng", 3, UiKeys.toolTab(4));
      assertEquals("with Bang", 4, UiKeys.toolTab(5));
   }

   @Test
   public void shortcutsRunTheStockHandlersAndSendNothing() throws IOException {
      String keys = read("manager/nro/hook/ui/UiKeys.java");
      String code = keys.substring(keys.indexOf("public final class UiKeys"));
      assertFalse("never a packet of its own", code.contains("Service"));
      assertFalse(keys.contains("import nro.net"));
      assertFalse(code.contains("session"));
      // B, K: Menu command 11000's own calls, the tab set first
      String main = body(code, "static void mainTab(Panel p, int tab) {");
      assertTrue(main.indexOf("p.currentTabIndex = tab;") < main.indexOf("p.setTypeMain();"));
      assertTrue(main.indexOf("p.setTypeMain();") < main.indexOf("p.show();"));
      // Z: the Chức năng row through doFireTool (dead check, then openUIZone), row 0 being Đổi khu
      String zone = body(code, "static void zone(Panel p) {");
      assertTrue(zone.contains("UiMenus.zoneShownFirst()"));
      assertTrue(zone.indexOf("p.selected = 0;") < zone.indexOf("p.doFireTool();"));
      // M: the Nhiệm vụ tab's tap handler
      String map = body(code, "static void map(Panel p) {");
      assertTrue(map.indexOf("mainTab(p, TAB_TASK);") < map.indexOf("p.setTypeMap();"));
      // 1-9: the menu's fire path (keyPressed[5] sets waitToPerform = 2)
      String row = body(code, "static void menuRow(Menu m, int row) {");
      assertTrue(row.contains("m.menuSelectedItem = row;") && row.contains("m.waitToPerform = 2;"));
      assertTrue("updateMenuKey's own guard", row.contains("scr.activeRongThan && scr.isUseFreez"));
      assertTrue("judged again on the game thread", row.contains("!menuSafe(m)"));
      // 0-9 on the zone panel: the row of that zone, then the panel's fire key (Panel.updateKey, keyPressed[5])
      String pick = body(code, "static void zonePick(Panel p, int zone) {");
      assertTrue(pick.indexOf("p.selected = at;") < pick.indexOf("p.waitToPerform = 2;"));
      assertTrue(pick.contains("p.perform(p.cmdSelect.idAction, p.cmdSelect.p);"));
      // right click: the row selected, then the panel's fire path as the tap's (waitToPerform), no double tap
      String right = body(code, "static void rightClick(int x, int y) {");
      assertTrue(right.indexOf("p.selected = i;") < right.indexOf("p.waitToPerform = 1;"));
      assertTrue(right.contains("p.checkOptionSelect();") && !right.contains("UiBag"));
      String latch = body(code, "public static boolean latch(int keyCode) {");
      assertTrue("swallowed even with uikeys off", latch.indexOf("isRightClick(keyCode)") < latch.indexOf("if (!UiFlags.keys) {"));
      String tap = read("java/nro/ui/Panel.java");
      tap = tap.substring(tap.indexOf("if (Res.abs(l) < 20 && Res.abs(GameCanvas.py - this.pointerDownFirstX) < 20"));
      assertTrue("the tap's fire path", tap.indexOf("this.checkOptionSelect();") < tap.indexOf("this.waitToPerform = 10;"));

      String panel = read("java/nro/ui/Panel.java");
      String tool = panel.substring(panel.indexOf("public void doFireTool() {"));
      assertTrue("the row Z fires is Đổi khu: dead check before openUIZone",
         tool.indexOf("Char.myCharz().statusMe == 14") < tool.indexOf("Service.gI().openUIZone();"));
      String menu = read("java/nro/ui/Menu.java");
      assertTrue(menu.contains("         } else if (GameCanvas.keyPressed[5]) {\n            this.waitToPerform = 2;\n"));
      assertTrue("the panel's fire key", panel.contains("               if (GameCanvas.keyPressed[12] || GameCanvas.keyPressed[5]) {\n"
         + "                  if (this.cmdSelect.idAction > 0) {\n                     this.perform(this.cmdSelect.idAction, this.cmdSelect.p);\n"
         + "                  } else {\n                     this.waitToPerform = 2;\n"));
   }

   @Test
   public void theKeyIsTakenBeforeTheStockCodeAndRunOnTheGameThread() throws IOException {
      String canvas = read("java/nro/GameCanvas.java");
      String press = canvas.substring(canvas.indexOf("public final void keyPressed(int keyCode) {"));
      int latch = press.indexOf("if (nro.hook.ui.UiKeys.latch(keyCode)) {");
      assertTrue(latch > 0 && latch < press.indexOf("keyAsciiPress = keyCode;"));
      assertTrue(press.indexOf("return;", latch) < press.indexOf("keyAsciiPress = keyCode;"));
      String update = canvas.substring(canvas.indexOf("public final void update() {"));
      assertTrue(update.indexOf("ManagerHook.tick();") < update.indexOf("nro.hook.ui.UiKeys.run();"));
      assertTrue(update.indexOf("nro.hook.ui.UiKeys.run();") < update.indexOf("menu.updateMenu();"));
   }

   private static String body(String code, String head) {
      int at = code.indexOf(head);
      assertTrue(head, at >= 0);
      return code.substring(at, code.indexOf("\n   }\n", at));
   }

   private static String read(String path) throws IOException {
      return new String(Files.readAllBytes(new File(path).toPath()), StandardCharsets.UTF_8);
   }
}
