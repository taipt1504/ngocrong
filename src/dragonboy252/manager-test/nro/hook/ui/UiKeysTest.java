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
      assertTrue(UiKeys.digitFree(true, true, false, false, false, 0, 3));
      assertTrue(UiKeys.digitFree(true, true, false, false, false, 2, 3));
      assertFalse("no such row: the stock client keeps the key", UiKeys.digitFree(true, true, false, false, false, 3, 3));
      assertFalse("no menu: digits move or chat as stock", UiKeys.digitFree(true, false, false, false, false, 0, 0));
      assertFalse(UiKeys.digitFree(false, true, false, false, false, 0, 3));
      assertFalse(UiKeys.digitFree(true, true, true, false, false, 0, 3));
      assertFalse(UiKeys.digitFree(true, true, false, true, false, 0, 3));
      assertFalse(UiKeys.digitFree(true, true, false, false, true, 0, 3));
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

      String panel = read("java/nro/ui/Panel.java");
      String tool = panel.substring(panel.indexOf("public void doFireTool() {"));
      assertTrue("the row Z fires is Đổi khu: dead check before openUIZone",
         tool.indexOf("Char.myCharz().statusMe == 14") < tool.indexOf("Service.gI().openUIZone();"));
      String menu = read("java/nro/ui/Menu.java");
      assertTrue(menu.contains("         } else if (GameCanvas.keyPressed[5]) {\n            this.waitToPerform = 2;\n"));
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
