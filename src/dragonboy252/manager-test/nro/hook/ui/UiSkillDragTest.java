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
 * Skill drag-drop (docs/design/client-ui.md 3.3.1): the drop is the stock slot command of the assign menu, nothing of
 * its own. Panel, GameScr and Command cannot be built in a plain JUnit run, so the flow is checked on the source.
 */
public class UiSkillDragTest {
   @Test
   public void onlyASkillRowDrags() {
      assertEquals(-1, UiSkillDrag.skillIndex(0, 7));
      assertEquals("potential rows 0-5", -1, UiSkillDrag.skillIndex(5, 7));
      assertEquals(0, UiSkillDrag.skillIndex(6, 7));
      assertEquals(6, UiSkillDrag.skillIndex(12, 7));
      assertEquals("past the list", -1, UiSkillDrag.skillIndex(13, 7));
      assertEquals(-1, UiSkillDrag.skillIndex(-1, 7));
   }

   @Test
   public void aDragStartsSidewaysOutOfThePanel() {
      assertTrue(UiSkillDrag.starts(40, 5, 200, 176));
      assertFalse("still over the panel: the list's own press", UiSkillDrag.starts(40, 5, 170, 176));
      assertFalse("mostly vertical: a scroll", UiSkillDrag.starts(30, 40, 200, 176));
      assertFalse("too short", UiSkillDrag.starts(10, 0, 200, 176));
   }

   @Test
   public void slotsAreTheStockMenusAndItsTouchSquares() {
      assertEquals(10, UiSkillDrag.slots(true, 10));
      assertEquals(5, UiSkillDrag.slots(false, 10));
      assertEquals("never past the bar", 5, UiSkillDrag.slots(true, 5));
      int[] xS = {100, 140, 180, 220, 260};
      int[] yS = {280, 280, 280, 280, 280};
      // slot k: (xSkill + xS[k] - w / 2 + 12, yS[k] - w / 2 + 12), side w
      int xSkill = 10;
      int w = 40;
      assertEquals(0, UiSkillDrag.slotAt(10 + 100 - 20 + 12, 280 - 20 + 12, xSkill, xS, yS, w, 5));
      assertEquals(2, UiSkillDrag.slotAt(10 + 180 + 5, 285, xSkill, xS, yS, w, 5));
      assertEquals("beyond the slots the menu lists", -1, UiSkillDrag.slotAt(10 + 260 + 5, 285, xSkill, xS, yS, w, 4));
      assertEquals("above the bar", -1, UiSkillDrag.slotAt(10 + 180 + 5, 200, xSkill, xS, yS, w, 5));
      assertEquals(-1, UiSkillDrag.slotAt(0, 0, xSkill, null, yS, w, 5));
   }

   @Test
   public void theDropIsTheStockSlotCommand() throws IOException {
      String drag = read("manager/nro/hook/ui/UiSkillDrag.java");
      String code = drag.substring(drag.indexOf("public final class UiSkillDrag"));
      assertFalse("never a packet of its own", code.contains("Service"));
      String drop = body(code, "private static void drop(");
      assertTrue("dead check first", drop.indexOf("statusMe == 14") < drop.indexOf("performAction()"));
      assertTrue(drop.contains("GameCanvas.startOKDlg(mResources.can_not_do_when_die);"));
      String cmd = body(code, "static Command command(");
      assertTrue(cmd.contains("p[0] = skill;") && cmd.contains("p[1] = String.valueOf(slot);"));
      assertTrue(code.contains("ACTION_TOUCH = 11120;") && code.contains("ACTION_KEYS = 11121;"));
      // the stock menus build those rows the same way, and the actions send one changeOnKeyScr
      String scr = read("java/nro/screen/GameScr.java");
      String onScreen = body(scr, "public static void doSetOnScreenSkill(");
      assertTrue(onScreen.contains("aobject[1] = String.valueOf(j);") && onScreen.contains("new Command(mResources.putInSlot + (j + 1), 11120, aobject)"));
      String keys = body(scr, "public static void doSetKeySkill(");
      assertTrue(keys.contains("new Command(astring[j], 11121, aobject)"));
      assertTrue(scr.contains("            onScreenSkill[i] = skill1;\n            sendOnScreenSkill();\n"));
      assertTrue(scr.contains("            keySkill[j] = skill2;\n            sendKeySkill();\n"));
      // the Kỹ năng row offers Gán phím (9003) for a learned skill only, after the dead check
      String panel = read("java/nro/ui/Panel.java");
      int row = panel.indexOf("if (this.currentTabIndex == 2 && this.selected >= 0) {");
      String tap = panel.substring(row, panel.indexOf("this.addSkillDetail(", row));
      assertTrue(tap.indexOf("statusMe == 14") < tap.indexOf("9003"));
      assertTrue(tap.indexOf("if (skill != null) {") < tap.indexOf("9003"));
      assertTrue(panel.contains("if (this.currentTabIndex == 2 && !nro.hook.ui.UiSkillDrag.update(this)) {"));
      String canvas = read("java/nro/GameCanvas.java");
      assertTrue(canvas.indexOf("panel.paint(this.g);") < canvas.indexOf("nro.hook.ui.UiSkillDrag.paint(this.g);"));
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
