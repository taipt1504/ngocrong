package nro.hook.ui;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.junit.Test;

/** "Đổi khu" first in Chức năng, each row still running its stock handler (docs/design/client-ui.md 3.3.1). */
public class UiMenusTest {
   private static final String ZONE = "Đổi khu";

   /** SoundMn.getSoundOption's four lists (logged in with task >= 2 or not, with or without a pet). */
   private static final String[][] VARIANTS = {
      {"Rada", "Mini game", "Thông tin", "Đổi cờ", ZONE, "Kênh thế giới", "Tài khoản", "Tuỳ chọn", "Đổi tài khoản", "Đăng ký"},
      {"Rada", "Mini game", "Thông tin", "Đệ tử", "Đổi cờ", ZONE, "Kênh thế giới", "Tài khoản", "Tuỳ chọn", "Đổi tài khoản", "Đăng ký"},
      {"Rada", "Mini game", "Thông tin", "Đổi cờ", ZONE, "Kênh thế giới", "Tài khoản", "Tuỳ chọn", "Đổi tài khoản"},
      {"Rada", "Mini game", "Thông tin", "Đệ tử", "Đổi cờ", ZONE, "Kênh thế giới", "Tài khoản", "Tuỳ chọn", "Đổi tài khoản"},
   };

   @Test
   public void zoneIsFirstAndEveryRowRunsItsStockCase() {
      for (String[] stock : VARIANTS) {
         for (int del = 0; del < 2; del++) {
            String[] list = stock;
            if (del == 1) { // isShowDeleteAccount appends one more row
               list = new String[stock.length + 1];
               System.arraycopy(stock, 0, list, 0, stock.length);
               list[stock.length] = "Xoá tài khoản";
            }

            String[] shown = UiMenus.zoneFirst(list, new String(ZONE)); // equals, not the same object
            assertEquals(list.length, shown.length);
            assertEquals(ZONE, shown[0]);
            assertEquals("the last row stays last (delete account checks length - 1)", list[list.length - 1], shown[shown.length - 1]);
            for (int d = 0; d < shown.length; d++) {
               assertEquals(shown[d] + " at " + d, shown[d], list[UiMenus.toolCase(d)]);
            }

            for (int i = 1, j = 0; i < shown.length; i++, j++) {
               if (list[j].equals(ZONE)) j++;
               assertEquals("the others keep their order", list[j], shown[i]);
            }

            assertEquals("nothing picked", -1, UiMenus.toolCase(-1));
         }
      }
   }

   @Test
   public void aListWithoutZoneIsLeftAsItIs() {
      String[] list = {"a", "b", "c"};
      assertTrue(list == UiMenus.zoneFirst(list, ZONE));
      assertEquals(2, UiMenus.toolCase(2));
   }

   @Test
   public void panelShowsTheMovedListAndMapsBothSwitches() throws IOException {
      String panel = new String(Files.readAllBytes(new File("java/nro/ui/Panel.java").toPath()), StandardCharsets.UTF_8);
      String setTab = panel.substring(panel.indexOf("public void setTabTool() {"));
      assertTrue(setTab.indexOf("strTool = nro.hook.ui.UiMenus.zoneFirst(strTool, mResources.changeZone);") < setTab.indexOf("this.currentListLength = strTool.length;"));
      String fire = panel.substring(panel.indexOf("public void doFireTool() {"), panel.indexOf("public void doFireTool() {") + 6000);
      int first = fire.indexOf("switch (nro.hook.ui.UiMenus.toolCase(this.selected)) {");
      assertTrue(first > 0 && fire.indexOf("switch (nro.hook.ui.UiMenus.toolCase(this.selected)) {", first + 1) > first);
      assertTrue("the stock dead check before openUIZone", fire.contains("if (Char.myCharz().statusMe == 14) {\n                     GameCanvas.startOKDlg(mResources.can_not_do_when_die);"));
   }
}
