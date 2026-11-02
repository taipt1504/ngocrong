package nro.mod.auto;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

import nro.hook.farm.EventHunter;
import nro.hook.farm.FarmEngine;
import org.junit.Test;

/** Auto nhặt (FEATURES.md X1, X8, P0.4, E18). Gradle runs tests from src/dragonboy252. */
public class AutoPickTest {
   private static final long LONG_AGO = 100000L;

   @Test
   public void picksOnlyInsideTheStock40PxBox() {
      assertEquals(AutoPick.PICK, AutoPick.step(40, 39, 0, 0L, LONG_AGO));
      assertEquals(AutoPick.PICK, AutoPick.step(-40, -39, 0, 0L, LONG_AGO));
      assertEquals(AutoPick.WALK, AutoPick.step(41, 0, 0, 0L, LONG_AGO));
      assertEquals(AutoPick.WALK, AutoPick.step(0, 40, 0, 0L, LONG_AGO)); // |dy| < 40, as GameScr.pickItem
      assertEquals(AutoPick.WALK, AutoPick.step(150, 0, 0, 0L, LONG_AGO)); // the old 150 px reach: walk, no packet
   }

   @Test
   public void oneSecondBetweenTwoPicks() {
      assertEquals(AutoPick.WAIT, AutoPick.step(0, 0, 0, 0L, 0L));
      assertEquals(AutoPick.WAIT, AutoPick.step(0, 0, 1, 0L, 999L));
      assertEquals(AutoPick.PICK, AutoPick.step(0, 0, 1, 0L, 1000L));
   }

   @Test
   public void threeTriesPerItemThenLeftAndAnItemNotReachedIsLeft() {
      assertEquals(AutoPick.PICK, AutoPick.step(0, 0, 2, 0L, LONG_AGO));
      assertEquals(AutoPick.LEAVE, AutoPick.step(0, 0, 3, 0L, LONG_AGO));
      assertEquals(AutoPick.WALK, AutoPick.step(100, 0, 0, 5000L, LONG_AGO));
      assertEquals(AutoPick.LEAVE, AutoPick.step(100, 0, 0, 5001L, LONG_AGO));
   }

   @Test
   public void aConfirmedPickCountsForAutoPickOnlySoonAfterItsPacketAndNotWhileTheFarmPicks() {
      assertTrue(AutoPick.isOurs(0L, false));
      assertTrue(AutoPick.isOurs(AutoPick.GOT_MS, false));
      assertFalse(AutoPick.isOurs(AutoPick.GOT_MS + 1L, false));
      assertFalse(AutoPick.isOurs(100L, true)); // Tàn sát or the event hunter picks its own drops
   }

   @Test
   public void neverTeleports() throws IOException {
      String src = read("java/nro/mod/auto/AutoPick.java");
      assertFalse(Pattern.compile("teleportTo\\s*\\(|charMove\\(|AutoMove\\.").matcher(src).find());
      assertEquals(1, src.split("pickItem\\(", -1).length - 1);
   }

   @Test
   public void standsBackWhileTànSátOrTheHunterRunsAndAnhatIsBackAfter() throws Exception {
      AutoPick.isAutoPick = true;
      setEnabled(FarmEngine.class, true);
      try {
         assertTrue(AutoPick.standsAside());
      } finally {
         setEnabled(FarmEngine.class, false);
      }

      setEnabled(EventHunter.class, true);
      try {
         assertTrue(AutoPick.standsAside());
      } finally {
         setEnabled(EventHunter.class, false);
      }

      assertFalse(AutoPick.standsAside());
      assertTrue("anhat as the user set it", AutoPick.isAutoPick);
      AutoPick.isAutoPick = false;
   }

   @Test
   public void onlyTheManagerSettingWritesTheFlag() throws IOException {
      List<String> writers = new ArrayList<String>();
      collect(new File("manager"), writers);
      collect(new File("java/nro"), writers);
      List<String> expected = new ArrayList<String>();
      expected.add("manager/nro/hook/control/ModFlags.java");
      assertEquals("files that assign AutoPick.isAutoPick", expected, writers);
   }

   private static void collect(File dir, List<String> out) throws IOException {
      File[] list = dir.listFiles();
      assertTrue(dir + " exists", list != null);
      for (File f : list) {
         if (f.isDirectory()) {
            collect(f, out);
         } else if (f.getName().endsWith(".java") && Pattern.compile("isAutoPick\\s*=[^=]").matcher(read(f.getPath())).find()) {
            out.add(f.getPath());
         }
      }
   }

   private static void setEnabled(Class<?> c, boolean on) throws Exception {
      Field f = c.getDeclaredField("enabled");
      f.setAccessible(true);
      f.setBoolean(null, on);
   }

   private static String read(String path) throws IOException {
      return new String(Files.readAllBytes(new File(path).toPath()), StandardCharsets.UTF_8);
   }
}
