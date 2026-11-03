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
 * The vertical menu (UiMenuV, docs/design/client-ui.md 3.3.2): geometry as pure functions, and the stock flow kept
 * (rows run through the stock updateMenu; the key and touch handling mirror the stock updateMenuKey). Menu cannot be
 * built in a plain JUnit run, so the call sites are checked on the source; the PNGs come from UiRenderTest.
 */
public class UiMenuVTest {
   @Test
   public void geometry() {
      assertEquals(24, UiMenuV.rowHeight(14));
      assertEquals(26, UiMenuV.rowHeight(18));
      assertEquals("at least MIN_W", UiMenuV.MIN_W, UiMenuV.width(10, 0, 480));
      assertEquals(UiMenuV.MAX_W, UiMenuV.width(400, 0, 800));
      assertEquals("never past the screen", 200 - 8, UiMenuV.width(400, 0, 200));
      assertEquals(6, UiMenuV.visible(6, 24, 320));
      assertEquals("half the screen, the rest scrolls", 4, UiMenuV.visible(10, 24, 240));
      assertEquals(1, UiMenuV.visible(3, 24, 40));
      assertEquals(0, UiMenuV.rowAt(200, 200, 0, 24, 5));
      assertEquals(1, UiMenuV.rowAt(224, 200, 0, 24, 5));
      assertEquals("scrolled by two rows", 3, UiMenuV.rowAt(224, 200, 48, 24, 5));
      assertEquals("above the rows", -1, UiMenuV.rowAt(199, 200, 0, 24, 5));
      assertEquals("past the last row", -1, UiMenuV.rowAt(200 + 5 * 24, 200, 0, 24, 5));
      assertEquals(0, UiMenuV.scrollTo(0, 24, 96, 144));
      assertEquals(24 * 5 + 24 - 48, UiMenuV.scrollTo(5, 24, 96, 144));
      assertEquals(144, UiMenuV.scrollTo(9, 24, 96, 144));
      assertEquals("Vào ô thứ 1", UiMenuV.oneLine("Vào ô\nthứ 1"));
      assertEquals("Hồi sinh ngay (1 ngọc)", UiMenuV.oneLine("Hồi sinh\nngay\n(1 ngọc)"));
      assertEquals("", UiMenuV.oneLine(null));
      assertEquals("1", UiMenuV.number(0, true));
      assertEquals("no tenth digit", "", UiMenuV.number(9, true));
      assertEquals("", UiMenuV.number(0, false));
   }

   /** An NPC's text, capped by the stock code at h - 80 high, keeps its first line on the screen above the menu. */
   @Test
   public void aTallPopupAboveTheMenuStaysOnTheScreen() {
      int[][] screens = {{320, 240}, {480, 320}, {640, 360}, {800, 480}};
      for (int[] sc : screens) {
         int h = sc[1];
         int rh = 24;
         int menuH = UiMenuV.visible(10, rh, h) * rh;
         int menuY = h - menuH - UiMenuV.BOTTOM;
         for (int ch = 20; ch <= h - 80; ch += 10) {
            int kept = UiMenuV.keepRows(menuY, menuH, rh, ch, UiMenuV.POPUP_TOP);
            int top = menuY + (menuH - kept) - ch;
            assertTrue(h + " ch " + ch + ": top " + top, top >= UiMenuV.POPUP_TOP || kept == 2 * rh);
            assertTrue("never fewer than two rows", kept >= Math.min(menuH, 2 * rh));
            assertTrue("the stock cap h - 80 always fits with two rows", top >= 0);
         }
      }

      assertEquals("a short popup keeps every row", 6 * 24, UiMenuV.keepRows(150, 6 * 24, 24, 40, 10));
      assertEquals(4 * 24, UiMenuV.keepRows(150, 6 * 24, 24, 180, 10));
   }

   @Test
   public void theRowsAreTheStockMenusAndSendNothing() throws IOException {
      String v = read("manager/nro/hook/ui/UiMenuV.java");
      String code = v.substring(v.indexOf("public final class UiMenuV"));
      assertFalse(code.contains("Service") || code.contains("performAction"));
      String key = body(code, "public static boolean updateKey(Menu m) {");
      // the stock updateMenuKey's checks and steps, on the vertical axis
      assertTrue(key.contains("scr.activeRongThan && scr.isUseFreez || !m.showMenu || m.isScrolling()"));
      assertTrue(key.contains("} else if (GameCanvas.keyPressed[5]) {\n         m.waitToPerform = 2;"));
      assertTrue(key.contains("if (m.left.idAction <= 0) {\n            m.waitToPerform = 2;"));
      assertTrue(key.contains("!scr.isRongThanMenu() && !m.disableClose && (GameCanvas.keyPressed[13] || mScreen.getCmdPointerLast(m.right))"));
      assertTrue("the bag's second tap first", key.indexOf("!UiBag.secondTap(m) && !m.disableClose") > 0);
      assertTrue("the tap outside is outside the vertical rect",
         key.contains("!GameCanvas.isPointerHoldInRect(m.menuX, m.menuY, m.menuW, m.menuH)"));
      assertTrue(key.contains("m.waitToPerform = UiWaits.MENU_TAP;"));
      assertTrue(key.contains("GameCanvas.clearKeyPressed();\n      GameCanvas.clearKeyHold();"));

      String menu = read("java/nro/ui/Menu.java");
      String paint = menu.substring(menu.indexOf("public final void paintMenu(mGraphics g) {"));
      assertTrue(paint.indexOf("nro.hook.ui.UiMenuV.paint(this, g)") < paint.indexOf("g.translate(-cmx, 0);"));
      String update = menu.substring(menu.indexOf("public final void updateMenuKey() {"));
      assertTrue(update.indexOf("nro.hook.ui.UiMenuV.updateKey(this)") < update.indexOf("boolean i = false;"));
      String start = menu.substring(menu.indexOf("public final void startAt(MyVector items) {"));
      assertTrue("after the stock geometry", start.indexOf("this.w = GameCanvas.w - 2;") < start.indexOf("nro.hook.ui.UiMenuV.layout(this);"));
      assertTrue(start.indexOf("nro.hook.ui.UiMenuV.layout(this);") < start.indexOf("public final void paintMenu("));
      String at = menu.substring(menu.indexOf("public final void startAt(MyVector items, int x, int y) {"));
      assertTrue(at.indexOf("this.menuY -= 2;") < at.indexOf("nro.hook.ui.UiMenuV.fit(this);"));
      // a row still runs in the stock updateMenu: waitToPerform, then the command
      assertTrue(menu.contains("command1 = (Command)this.menuItems.elementAt(this.menuSelectedItem)) != null) {\n               command1.performAction();"));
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
