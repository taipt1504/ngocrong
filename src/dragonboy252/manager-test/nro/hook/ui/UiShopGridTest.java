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
 * The shop grid (UiShopGrid, docs/design/client-ui.md 3.3.1): NPC shops only, Ký gửi's paging untouched, a cell is
 * the stock row's index. Panel cannot be built in a plain JUnit run, so its call sites are checked on the source.
 */
public class UiShopGridTest {
   @Test
   public void onlyAnNpcShopsItemTabs() {
      assertTrue(UiShopGrid.on(true, 1, 0, 0, 3, true));
      assertTrue(UiShopGrid.on(true, 1, 1, 1, 3, true));
      assertFalse("the bag tab (paintInventory's grid)", UiShopGrid.on(true, 1, 0, 2, 3, true));
      assertTrue("with a second panel every tab holds items", UiShopGrid.on(true, 1, 0, 2, 3, false));
      assertFalse("Ký gửi: pages load by dragging past the edge", UiShopGrid.on(true, 1, 2, 0, 5, true));
      assertFalse("hud = Gốc", UiShopGrid.on(false, 1, 0, 0, 3, true));
      assertFalse("not a shop", UiShopGrid.on(true, 17, 0, 0, 3, true));
      assertFalse(UiShopGrid.on(true, 1, 0, -1, 3, true));
   }

   @Test
   public void theCellShowsThePriceTheRowShowsFirst() {
      assertEquals(UiShopGrid.SPEC, UiShopGrid.priceKind(5, 10, 10, 0));
      assertEquals(UiShopGrid.GOLD, UiShopGrid.priceKind(0, 10, 20, 0));
      assertEquals(UiShopGrid.GEM, UiShopGrid.priceKind(0, 10, 0, 0));
      assertEquals(UiShopGrid.GEM, UiShopGrid.priceKind(0, 10, -1, 0));
      assertEquals("the stock row shows no price with a power requirement", UiShopGrid.NONE, UiShopGrid.priceKind(0, 10, 20, 1000));
      assertEquals(UiShopGrid.NONE, UiShopGrid.priceKind(0, -1, 0, 0));
   }

   @Test
   public void theTapAndTheBuyMenuFollowTheCells() throws IOException {
      String panel = new String(Files.readAllBytes(new File("java/nro/ui/Panel.java").toPath()), StandardCharsets.UTF_8);
      assertTrue(panel.contains("&& nro.hook.ui.UiShopGrid.on(this.type, this.typeShop, this.currentTabIndex, this.currentTabName.length, GameCanvas.panel2 == null);"));
      String at = panel.substring(panel.indexOf("public int listIndexAt(int px, int py) {"));
      assertTrue(at.indexOf("this.zoneGrid && this.type == 3 || this.shopGrid()") < at.indexOf("if (!this.invGrid) {"));
      String grid = panel.substring(panel.indexOf("private void paintShopGrid("), panel.indexOf("public boolean invGrid;"));
      assertFalse("display only", grid.contains("Service."));
      String shop = panel.substring(panel.indexOf("public final void setTabShop() {"));
      assertTrue(shop.substring(0, shop.indexOf("\n   }\n")).contains("nro.hook.ui.UiZoneGrid.height(this.currentListLength, this.wScroll)"));
      // the buy menu opens below the tapped cell, the same rows as before
      assertTrue(panel.contains("GameCanvas.menu.startAt(myvector3, this.X, (this.shopGrid() ? nro.hook.ui.UiZoneGrid.rowY(this.selected, this.wScroll) + nro.hook.ui.UiZoneGrid.cell(this.wScroll)"));
      // Ký gửi's paging (kigui on a key past either end) stays where it was, and only for typeShop 2
      String keys = panel.substring(panel.indexOf("public void updateKeyScrollView() {"));
      keys = keys.substring(0, keys.indexOf("\n   }\n"));
      assertEquals(4, count(keys, "Service.gI().kigui((byte)4"));
      assertEquals(2, count(keys, "this.typeShop == 2 && this.currentTabIndex <= 3"));
   }

   private static int count(String s, String what) {
      int n = 0;
      for (int i = s.indexOf(what); i >= 0; i = s.indexOf(what, i + 1)) {
         n++;
      }

      return n;
   }
}
