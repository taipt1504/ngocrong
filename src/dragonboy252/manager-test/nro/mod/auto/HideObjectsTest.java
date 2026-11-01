package nro.mod.auto;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

import org.junit.Test;

/**
 * Đồ hoạ (FEATURES.md X5, X6): annguoi and tdhs only change what is drawn. Nothing of the mod or hook removes chars
 * from GameScr.vCharInMap, and being frozen by Thái dương hạ san blocks skills like stock whatever tdhs says. Gradle
 * runs tests from src/dragonboy252.
 */
public class HideObjectsTest {
   @Test
   public void noModOrHookClassRemovesCharsFromTheMap() throws IOException {
      List<File> files = new ArrayList<File>();
      collect(new File("java/nro/mod"), files);
      collect(new File("manager"), files);
      List<String> bad = new ArrayList<String>();
      for (File f : files) {
         if (read(f).contains("vCharInMap.removeElement")) bad.add(f.getPath());
      }

      assertEquals(new ArrayList<String>(), bad);
   }

   @Test
   public void hiddenPlayersAreSkippedOnlyWhenPainting() throws IOException {
      String scr = read(new File("java/nro/screen/GameScr.java"));
      String paint = scr.substring(scr.indexOf("public final void paint(mGraphics g)"));
      paint = paint.substring(0, paint.indexOf("\n   }\n"));
      assertTrue(paint.contains("HideObjects.hidden(c2)")); // body
      assertTrue(paint.contains("HideObjects.hidden(c1)")); // shadow
      assertTrue(paint.contains("HideObjects.hidden(c3)")); // skill and mount
      assertTrue(paint.contains("HideObjects.hidden(c4)")); // chat bubble
   }

   @Test
   public void beingFrozenStillBlocksSkillsWithTdhsOn() throws IOException {
      String scr = read(new File("java/nro/screen/GameScr.java"));
      String charging = scr.substring(scr.indexOf("public boolean isCharging()"));
      charging = charging.substring(0, charging.indexOf("\n   }\n"));
      assertTrue(charging.contains("Char.myCharz().isFreez"));
      assertFalse(charging.contains("hideTdhs"));
   }

   private static String read(File f) throws IOException {
      return new String(Files.readAllBytes(f.toPath()), StandardCharsets.UTF_8);
   }

   private static void collect(File dir, List<File> out) {
      File[] list = dir.listFiles();
      assertTrue(dir + " exists", list != null);
      for (File f : list) {
         if (f.isDirectory()) {
            collect(f, out);
         } else if (f.getName().endsWith(".java")) {
            out.add(f);
         }
      }
   }
}
