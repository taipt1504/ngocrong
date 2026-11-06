package nro.hook.farm;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.junit.Test;

/**
 * The stock TDLT auto-play's skill goes through FarmEngine.stockAutoSkill (user report 2026-11-07: only Đấm Galick or
 * Liên hoàn set, the character also used Huýt sáo, Biến hình, Đẻ trứng), and a fusion is state even with its effect
 * hidden (Tự hợp thể then split again). Gradle runs tests from src/dragonboy252.
 */
public class StockAutoSkillTest {
   private static String read(String path) throws IOException {
      return new String(Files.readAllBytes(new File(path).toPath()), StandardCharsets.UTF_8);
   }

   @Test
   public void bothStockAutoPlayPicksGoThroughTheSkillList() throws IOException {
      String gs = read("java/nro/screen/GameScr.java");
      String call = "skill = nro.hook.farm.FarmEngine.stockAutoSkill(skill);";
      int first = gs.indexOf(call);
      assertTrue(first > 0);
      assertTrue(gs.indexOf(call, first + 1) > first);
      assertEquals(-1, gs.indexOf(call, gs.indexOf(call, first + 1) + 1));
   }

   @Test
   public void aHiddenFusionStillSetsTheFusedState() throws IOException {
      String ch = read("java/nro/model/Char.java");
      int set = ch.indexOf("this.isNhapThe = fusion != 1;");
      int gate = ch.indexOf("if (!HideObjects.hideFusion) {", ch.indexOf("public final void setFusion(byte fusion)"));
      assertTrue(set > 0 && gate > set);
   }
}
