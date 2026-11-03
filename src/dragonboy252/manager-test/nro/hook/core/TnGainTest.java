package nro.hook.core;

import static org.junit.Assert.assertEquals;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.junit.Test;

/** view5's TN Sư phụ and TN/hour (FEATURES.md 2.8): counted every frame in game, shown or not. */
public class TnGainTest {
   @Test
   public void potentialSpentOnPointsIsNoGain() {
      assertEquals(500L, TnGain.gain(1000L, 1500L));
      assertEquals(0L, TnGain.gain(1500L, 200L)); // cộng điểm lowers TN
      assertEquals(0L, TnGain.gain(200L, 200L));
      assertEquals("no look before", 0L, TnGain.gain(-1L, 5000L));
   }

   @Test
   public void itCountsFromTheStartAndStartsOverWithIt() {
      TnGain.count(0L, 100L); // not started: nothing
      TnGain.count(1000L, 100L);
      TnGain.count(1000L, 400L);
      TnGain.count(1000L, 300L); // points spent
      TnGain.count(1000L, 500L);
      assertEquals(500L, TnGain.gained());
      TnGain.offline(); // a relogin, maybe another character with more TN
      TnGain.count(1000L, 90000L);
      assertEquals("no jump booked", 500L, TnGain.gained());
      TnGain.count(1000L, 90100L);
      assertEquals(600L, TnGain.gained());
      TnGain.count(2000L, 90100L); // FarmStats.reset
      assertEquals(0L, TnGain.gained());
   }

   /** The count runs from ManagerHook.tick in game, not from the strip that shows it. */
   @Test
   public void theHookCountsAndTheStripOnlyReads() throws IOException {
      String hook = read("manager/nro/ManagerHook.java");
      assertEquals(true, hook.contains("nro.hook.core.TnGain.tick();"));
      assertEquals(true, hook.contains("nro.hook.core.TnGain.offline();"));
      String strip = read("manager/nro/hook/ui/ModStrip.java");
      assertEquals(-1, strip.indexOf("cTiemNang;"));
   }

   private static String read(String path) throws IOException {
      return new String(Files.readAllBytes(new File(path).toPath()), StandardCharsets.UTF_8);
   }
}
