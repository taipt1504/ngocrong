package nro.hook.ui;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.junit.Test;

/** The detail column (UiDetail, docs/design/client-ui.md 3.3.1): position only, where the screen has room. */
public class UiDetailTest {
   @Test
   public void theColumnIsRightOfALeftPanelWithRoom() {
      assertEquals(180, UiDetail.column(0, 176, 480, 180));
      assertEquals(264, UiDetail.column(0, 260, 800, 180));
      assertEquals("320 wide: no room, stock place", -1, UiDetail.column(0, 176, 320, 180));
      assertEquals("a panel on the right keeps the stock place", -1, UiDetail.column(100, 176, 800, 180));
   }

   @Test
   public void onlyThePopupsTopAndXMove() throws IOException {
      String panel = new String(Files.readAllBytes(new File("java/nro/ui/Panel.java").toPath()), StandardCharsets.UTF_8);
      String init = panel.substring(panel.indexOf("public void popUpDetailInit(ChatPopup popup, String chat) {"));
      init = init.substring(0, init.indexOf("\n   }\n"));
      int top = init.indexOf("popup.cy = nro.hook.ui.UiDetail.top(this, popup, GameCanvas.menu.menuY - popup.ch);");
      assertTrue(top > init.indexOf("popup.ch = 15 - popup.sayRun"));
      assertTrue("before the stock loop that pushes the menu down", top < init.indexOf("while (popup.cy < 10) {"));
      String code = new String(Files.readAllBytes(new File("manager/nro/hook/ui/UiDetail.java").toPath()), StandardCharsets.UTF_8);
      assertFalse(code.contains("Service"));
      assertTrue("never above the stock loop's floor", UiDetail.TOP >= 10);
   }
}
