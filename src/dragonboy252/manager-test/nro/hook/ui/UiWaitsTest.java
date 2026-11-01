package nro.hook.ui;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.junit.Test;

/** The waits table of docs/design/client-ui.md 3.3.3: display-only waits cut, server-pacing waits kept. */
public class UiWaitsTest {
   @Test
   public void theDisplayOnlyWaitsAreCutAsTheTableSays() throws IOException {
      assertEquals(2, UiWaits.MENU_TAP);
      assertEquals(4, UiWaits.CHAT_POPUP);
      assertEquals(4, UiWaits.PANEL_LOCK);
      String menu = read("java/nro/ui/Menu.java");
      assertTrue(menu.contains("this.waitToPerform = nro.hook.ui.UiWaits.MENU_TAP;"));
      assertFalse(menu.contains("this.waitToPerform = 10;"));
      assertEquals("keys keep 2 frames", 2, count(menu, "this.waitToPerform = 2;"));
      String popup = read("java/nro/ui/ChatPopup.java");
      assertEquals(2, count(popup, "performDelay = nro.hook.ui.UiWaits.CHAT_POPUP;"));
      assertFalse(popup.contains("performDelay = 10;"));
      String panel = read("java/nro/ui/Panel.java");
      String show = body(panel, "public final void show() {");
      assertTrue(show.contains("this.timeShow = nro.hook.ui.UiWaits.PANEL_LOCK;"));
      assertTrue("the pet panel's own lock is not in the table", panel.contains("Service.gI().petInfo();\n                  this.timeShow = 20;"));
      assertTrue(panel.contains("this.cmvx = (this.cmtoX - this.cmx) * nro.hook.ui.UiWaits.SLIDE_GAIN;"));
   }

   @Test
   public void theWaitsThatPacePacketsOrWaitOnTheServerStay() throws IOException {
      String canvas = read("java/nro/GameCanvas.java");
      String update = body(canvas, "public final void update() {");
      int tick = update.indexOf("gameTick % 2 == 0");
      assertTrue("one icon request every 2 frames", tick >= 0 && update.indexOf("Service.gI().requestIcon(small.id);") > tick);
      assertTrue("map load steps", update.contains("loadMapStep == 1 && loadMapStepTime < mSystem.currentTimeMillis()"));
      assertTrue("splash 150 frames", read("java/nro/screen/SplashScr.java").contains("splashScrStat >= 150"));
      assertTrue("Info at least 70 frames", read("java/nro/ui/Info.java").contains("infoitem.speed = 70;"));
      String yesNo = read("java/nro/ui/PopUpYesNo.java");
      assertTrue("PopUpYesNo max(15, len / 3)", yesNo.contains("this.info[0].length() / 3;") && yesNo.contains("if (this.dem < 15) {"));
      assertTrue("the zone list still waits on the server", read("java/nro/ui/Panel.java").contains("Service.gI().openUIZone();"));
   }

   /** Panel.moveCamera's slide with the stock fixed point (cmdx >> 3, cmdx &= 15) and its snap under 10 px. */
   private static int slideFrames(int from, int to, int gain) {
      int cmx = from;
      int cmdx = 0;
      int frames = 0;
      while (cmx != to && frames < 100) {
         int cmvx = (to - cmx) * gain;
         cmdx += cmvx;
         cmx += cmdx >> 3;
         cmdx &= 15;
         if (Math.abs(to - cmx) < 10) {
            cmx = to;
         }

         frames++;
      }

      return frames;
   }

   @Test
   public void aPanelSlidesInThreeFramesEasingOut() {
      assertEquals("stock gain 4: 5 frames for 176", 5, slideFrames(176, 0, 4));
      int[][] slides = {{176, 0}, {0, 176}, {260, 0}, {0, 260}, {-(1280 + 260), 1280 - 260}, {-(640 + 213), 640 - 213}};
      for (int[] s : slides) {
         assertTrue(s[0] + "->" + s[1], slideFrames(s[0], s[1], UiWaits.SLIDE_GAIN) <= 3);
      }
   }

   private static String body(String src, String signature) {
      int from = src.indexOf(signature);
      assertTrue(signature, from >= 0);
      return src.substring(from, src.indexOf("\n   }\n", from));
   }

   private static int count(String s, String what) {
      int n = 0;
      for (int i = s.indexOf(what); i >= 0; i = s.indexOf(what, i + 1)) {
         n++;
      }

      return n;
   }

   private static String read(String path) throws IOException {
      return new String(Files.readAllBytes(new File(path).toPath()), StandardCharsets.UTF_8);
   }
}
