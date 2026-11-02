package nro.hook.ui;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.junit.Test;

/**
 * Double tap on a bag cell uses the item (docs/design/client-ui.md 3.3.2): the two stock taps (the cell, then the
 * menu's Dùng) through their own paths, so the same packets in the same order. Panel and Menu cannot be built in a
 * plain JUnit run, so the call sites are checked on the source.
 */
public class UiBagTest {
   @Test
   public void aDoubleTapIsTheSameCellQuicklyAndClose() {
      assertTrue(UiBag.isDouble(5, 1300, 40, 60, 5, 1000, 42, 58));
      assertFalse("another cell", UiBag.isDouble(6, 1300, 40, 60, 5, 1000, 40, 60));
      assertFalse("too slow", UiBag.isDouble(5, 1000 + UiBag.WINDOW + 1, 40, 60, 5, 1000, 40, 60));
      assertFalse("too far", UiBag.isDouble(5, 1100, 40 + UiBag.NEAR + 1, 60, 5, 1000, 40, 60));
      assertFalse("the bag's header row", UiBag.isDouble(0, 1100, 40, 60, 0, 1000, 40, 60));
      assertFalse("clock went back", UiBag.isDouble(5, 900, 40, 60, 5, 1000, 40, 60));
   }

   @Test
   public void onlyTheBagsDungAndOnlyInTheMainPanel() {
      assertTrue(UiBag.isUse(2000));
      assertTrue(UiBag.isUse(2001));
      assertFalse("Lấy ra (worn item)", UiBag.isUse(2002));
      assertFalse("dùng để nâng cấp", UiBag.isUse(6000));
      assertFalse("dùng để giao dịch", UiBag.isUse(7000));
      assertTrue(UiBag.bag(true, 0, 1));
      assertFalse("another tab", UiBag.bag(true, 0, 2));
      assertFalse("upgrade panel", UiBag.bag(true, 12, 1));
      assertFalse("trade panel", UiBag.bag(true, 13, 1));
      assertFalse("panel2", UiBag.bag(false, 0, 1));
   }

   @Test
   public void bothTapsRunTheStockPathsAndSendNothingThemselves() throws IOException {
      String bag = read("manager/nro/hook/ui/UiBag.java");
      String code = bag.substring(bag.indexOf("public final class UiBag"));
      assertFalse(code.contains("Service"));
      assertFalse(code.contains("performAction"));
      String pick = code.substring(code.indexOf("private static void pick(Menu m) {"));
      assertTrue("the menu's own tap: select, then perform after its wait",
         pick.contains("m.menuSelectedItem = 0;") && pick.contains("m.waitToPerform = UiWaits.MENU_TAP;"));

      String panel = read("java/nro/ui/Panel.java");
      String inv = panel.substring(panel.indexOf("public void doFireInventory() {"), panel.indexOf("public static int getInventorySelectBag("));
      assertTrue("noted after the menu opens", inv.indexOf("GameCanvas.menu.startAt(myvector") < inv.indexOf("nro.hook.ui.UiBag.opened(this, myvector);"));
      assertTrue("Dùng is the first row of the bag's menu",
         inv.indexOf("new Command(mResources.USE, this, 2000, this.currItem)") < inv.indexOf("mResources.MOVEOUT"));
      int tap = panel.indexOf("nro.hook.ui.UiBag.tap(this);");
      assertTrue("before the panel's own wait starts", tap > 0 && tap < panel.indexOf("this.waitToPerform = 10;", tap));

      String menu = read("java/nro/ui/Menu.java");
      assertTrue(menu.contains("if (!nro.hook.ui.UiBag.secondTap(this) && !this.disableClose"));
      String perform = menu.substring(menu.indexOf("if (!this.isScrolling() && this.waitToPerform > 0) {"));
      assertTrue("the wait runs the picked row as a tap does",
         perform.indexOf("this.isClose = true;") < perform.indexOf("this.touch = true;"));
   }

   private static String read(String path) throws IOException {
      return new String(Files.readAllBytes(new File(path).toPath()), StandardCharsets.UTF_8);
   }
}
