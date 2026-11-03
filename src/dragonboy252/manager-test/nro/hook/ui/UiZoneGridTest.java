package nro.hook.ui;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.junit.Test;

/** The zone list as a grid (docs/design/client-ui.md 3.3.1): display only, a cell is the stock row's index. */
public class UiZoneGridTest {
   @Test
   public void onlyWithTheNewHudAndNoRanking() {
      assertTrue(UiZoneGrid.on(true, new String[3]));
      assertTrue(UiZoneGrid.on(true, null));
      assertFalse("hud = Cũ keeps the stock list", UiZoneGrid.on(false, new String[3]));
      assertFalse("top players do not fit a cell", UiZoneGrid.on(true, new String[] {null, "A", null}));
   }

   @Test
   public void cellsAreWideEnoughAndEveryIndexMapsBack() {
      for (int w = 160; w <= 260; w += 10) {
         int cols = UiZoneGrid.cols(w);
         int cell = UiZoneGrid.cell(w);
         assertTrue(cols >= 4);
         assertTrue("touch target >= 24 at " + w, cell >= 24);
         assertTrue(cols * cell <= w);
         for (int n = 1; n <= 30; n++) {
            assertEquals(((n + cols - 1) / cols) * cell, UiZoneGrid.height(n, w));
            for (int i = 0; i < n; i++) {
               int x = i % cols * cell + cell / 2;
               int y = UiZoneGrid.rowY(i, w) + cell / 2;
               assertEquals("w " + w + " n " + n + " zone " + i, i, UiZoneGrid.indexAt(x, y, w, n));
            }

            assertEquals("below the last row", -1, UiZoneGrid.indexAt(cell / 2, UiZoneGrid.height(n, w) + 1, w, n));
         }
      }

      assertEquals(-1, UiZoneGrid.indexAt(-1, 5, 200, 10));
      assertEquals(-1, UiZoneGrid.indexAt(5, -1, 200, 10));
      assertEquals("right of the last column", -1, UiZoneGrid.indexAt(UiZoneGrid.cols(210) * UiZoneGrid.cell(210), 5, 210, 10));
   }

   @Test
   public void upAndDownMoveOneRow() {
      int w = 200; // 5 columns
      assertEquals(5, UiZoneGrid.cols(w));
      assertEquals(7, UiZoneGrid.step(2, false, w, 12));
      assertEquals("last row: to the last zone", 11, UiZoneGrid.step(9, false, w, 12));
      assertEquals(2, UiZoneGrid.step(7, true, w, 12));
      assertEquals("top row stays", 2, UiZoneGrid.step(2, true, w, 12));
      assertEquals("nothing picked yet", 0, UiZoneGrid.step(-1, false, w, 12));
   }

   @Test
   public void leftAndRightMoveOneCell() throws IOException {
      assertEquals(3, UiZoneGrid.side(4, true, 12));
      assertEquals(5, UiZoneGrid.side(4, false, 12));
      assertEquals("end of a row: on to the next", 5, UiZoneGrid.side(4, false, 12));
      assertEquals("first zone stays", 0, UiZoneGrid.side(0, true, 12));
      assertEquals("last zone stays", 11, UiZoneGrid.side(11, false, 12));
      assertEquals("nothing picked yet", 0, UiZoneGrid.side(-1, false, 12));
      assertEquals(-1, UiZoneGrid.side(0, false, 0));
      String panel = new String(Files.readAllBytes(new File("java/nro/ui/Panel.java").toPath()), StandardCharsets.UTF_8);
      String keys = panel.substring(panel.indexOf("public void updateKeyScrollView() {"));
      keys = keys.substring(0, keys.indexOf("} else if (GameCanvas.keyPressed[2]) {"));
      assertTrue(keys.contains("this.zoneGrid && this.type == 3\n            && (GameCanvas.keyPressed[2] || GameCanvas.keyPressed[8] || GameCanvas.keyPressed[4] || GameCanvas.keyPressed[6])"));
      assertTrue(keys.contains("nro.hook.ui.UiZoneGrid.side(this.selected, GameCanvas.keyPressed[4], this.currentListLength)"));
      assertFalse("moving sends nothing", keys.substring(keys.indexOf("the zone grid")).contains("Service."));
   }

   @Test
   public void theTapStillFiresTheZoneItPicks() throws IOException {
      String panel = new String(Files.readAllBytes(new File("java/nro/ui/Panel.java").toPath()), StandardCharsets.UTF_8);
      String at = panel.substring(panel.indexOf("public int listIndexAt(int px, int py) {"));
      assertTrue(at.indexOf("this.zoneGrid && this.type == 3") < at.indexOf("if (!this.invGrid) {"));
      String grid = panel.substring(panel.indexOf("private void paintZoneGrid("), panel.indexOf("public static void paintMapInfo("));
      assertFalse("display only", grid.contains("Service."));
      // only the zone list (type 3) paints through paintZone: a map pick (type 14, requestMapSelect) never shows the grid
      assertTrue(panel.contains("            case 3:\n               this.paintZone(g);\n"));
      assertTrue("paintZone is called once", panel.indexOf("this.paintZone(g);") == panel.lastIndexOf("this.paintZone(g);"));
      assertTrue(panel.substring(panel.indexOf("public void doFireZone() {")).contains("nro.hook.ui.UiZone.fire(this);"));
   }
}
