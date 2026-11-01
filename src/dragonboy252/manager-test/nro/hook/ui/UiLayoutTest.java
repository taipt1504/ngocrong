package nro.hook.ui;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.junit.Test;

/** Layout of the new UI (docs/design/client-ui.md 3.1.4, 3.2.6, 3.6). Gradle runs tests from src/dragonboy252. */
public class UiLayoutTest {
   private static final int[][] SCREENS = {{320, 240}, {480, 320}, {640, 360}, {800, 480}, {1280, 720}, {377, 291}};

   @Test
   public void thePanelIsAThirdOfTheScreenWithin176And260() {
      assertEquals(150, UiLayout.panelWidth(150)); // stock: never wider than the screen
      assertEquals(176, UiLayout.panelWidth(176));
      assertEquals(176, UiLayout.panelWidth(480));
      assertEquals(213, UiLayout.panelWidth(640));
      assertEquals(260, UiLayout.panelWidth(800));
      assertEquals(260, UiLayout.panelWidth(1920));
   }

   @Test
   public void sideBySidePanelsAppearExactlyWhereTheyDidWith176() {
      for (int w = 100; w <= 2000; w++) {
         assertEquals("w=" + w, w > 2 * 176, w > 2 * UiLayout.panelWidth(w));
      }
   }

   @Test
   public void theCloseButtonIsTwentyFromTheRightEdgeAndStockIn176() {
      assertEquals(156, UiLayout.closeX(0, 0, 176));
      assertEquals(193, UiLayout.closeX(0, 0, 213));
      assertEquals(240, UiLayout.closeX(0, 0, 260));
      assertEquals(156, UiLayout.closeX(1, 380, 260)); // a right-hand panel keeps the stock x
      assertEquals(156, UiLayout.closeX(0, 0, 0)); // not laid out yet
   }

   @Test
   public void theStatusBlockAndTheFpsLineStayOutOfTheTouchAreas() {
      for (int[] s : SCREENS) {
         int[] strip = UiLayout.topRight(s[0], s[1], 2000, 2000); // as wide and tall as it could ask
         int[] fps = UiLayout.debugLine(s[0], s[1], 48, 15);
         assertTrue(strip[2] >= 0 && strip[3] >= 0);
         assertFalse("strip over the fps line " + s[0], strip[3] > 0 && UiLayout.overlaps(strip, fps));
         for (int[] t : UiLayout.touchAreas(s[0], s[1])) {
            if (strip[2] > 0 && strip[3] > 0) {
               assertFalse("strip " + s[0] + "x" + s[1] + " over " + t[0] + "," + t[1], UiLayout.overlaps(strip, t));
            }

            assertFalse("fps " + s[0] + "x" + s[1] + " over " + t[0] + "," + t[1], UiLayout.overlaps(fps, t));
         }

         assertTrue("right of the character frame", strip[0] >= UiLayout.LEFT_RESERVED);
         assertEquals(s[0] - UiTheme.SP2, strip[0] + strip[2]);
      }
   }

   @Test
   public void uidebugIsOffByDefaultAndSetThroughTheModCommand() {
      assertEquals("0", UiFlags.get("uidebug"));
      assertEquals("ok", nro.hook.control.ModControl.set("uidebug", "1"));
      assertTrue(UiFlags.debug);
      assertEquals("1", nro.hook.control.ModControl.get("uidebug"));
      assertTrue(nro.hook.control.ModControl.known("uidebug"));
      assertEquals("ok", nro.hook.control.ModControl.set("uidebug", "0"));
      assertFalse(UiFlags.debug);
   }

   @Test
   public void theNewUiIsReadOnly() throws IOException {
      for (String f : new String[] {"ModStrip", "Hud", "UiText", "UiTheme", "UiLayout"}) {
         String src = read("manager/nro/hook/ui/" + f + ".java");
         assertFalse(f + " takes no touch", src.contains("GameCanvas.isPointer") || src.contains("GameCanvas.px"));
         assertFalse(f + " sends nothing", src.contains("Service."));
      }

      String strip = read("manager/nro/hook/ui/ModStrip.java");
      String render = strip.substring(strip.indexOf("public static void render("), strip.indexOf("public static void renderCenter("));
      assertFalse("no string built per frame", render.contains("\" +") || render.contains("+ \""));
      String gameScr = read("java/nro/screen/GameScr.java");
      assertFalse("the old overlay is not painted any more", gameScr.contains("ModInfoOverlay.paintModInfo(g)"));
      assertTrue(gameScr.contains("nro.hook.ui.ModStrip.paint(g);"));
      String canvas = read("java/nro/GameCanvas.java");
      assertFalse("no FPS at (0, 0)", canvas.contains("String.valueOf(fps), 0, 0"));
      assertTrue(canvas.contains("nro.hook.ui.Hud.paintDebug(this.g);"));
   }

   private static String read(String path) throws IOException {
      return new String(Files.readAllBytes(new File(path).toPath()), StandardCharsets.UTF_8);
   }
}
