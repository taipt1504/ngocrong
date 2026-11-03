package nro.hook.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.junit.Test;

/** Dead: one sender of the free "Về nhà" (-15) for every mod feature (run S1, bench-2026-11-02.md). */
public class DeadHomeTest {
   @Test
   public void firstAfterTheFlightThenEveryRetry() {
      assertTrue(DeadHome.ask(true, false, DeadHome.FIRST_MS, 0L, 0));
      assertFalse("the death flight first", DeadHome.ask(true, false, DeadHome.FIRST_MS - 1L, 0L, 0));
      assertFalse("not every frame", DeadHome.ask(true, false, 60000L, 5000L, 1));
      assertTrue("again while still dead", DeadHome.ask(true, false, 60000L, DeadHome.RETRY_MS, 1));
      assertTrue("retry within 10-30 s", DeadHome.RETRY_MS >= 10000L && DeadHome.RETRY_MS <= 30000L);
   }

   @Test
   public void theEventHunterWaitsForAnEventRevive() {
      assertFalse(DeadHome.ask(true, true, DeadHome.FIRST_MS, 0L, 0));
      assertTrue(DeadHome.ask(true, true, DeadHome.HUNTER_FIRST_MS, 0L, 0));
   }

   @Test
   public void noModFeatureLeavesTheDeadMenuToThePlayer() {
      assertFalse(DeadHome.ask(false, false, 600000L, 600000L, 0));
   }

   /** Go back gated on statusMe 14 (S1 sat in 5) and the hunter on its own: both are gone, DeadHome sends. */
   @Test
   public void oneSenderNoStatus14Gate() throws IOException {
      assertFalse(read("manager/nro/hook/core/GoBackTask.java").contains("returnTownFromDead"));
      assertFalse(read("manager/nro/hook/farm/EventHunter.java").contains("returnTownFromDead"));
      String dead = read("manager/nro/hook/core/DeadHome.java");
      assertTrue(dead.contains("Service.gI().returnTownFromDead();"));
      assertFalse("never the gem revive", dead.contains("wakeUpFromDead"));
      assertFalse(dead.contains("statusMe == 14"));
      assertTrue(dead.contains("TaiptMod.isMeDead()"));
      String hook = read("manager/nro/ManagerHook.java");
      assertTrue(hook.contains("nro.hook.core.DeadHome.tick();"));
      assertTrue(hook.indexOf("DeadHome.tick();") < hook.indexOf("Link.tick();"));
   }

   @Test
   public void theBenchCountsTheTownRequest() throws IOException {
      assertTrue(read("manager/nro/hook/core/Bench.java").contains("PKT = {54, -7, 21, -20, -15}"));
      assertTrue(read("../../tools/bench/Driver.java").contains("\"pkt.-20\", \"pkt.-15\""));
      assertEquals(-15, nro.net.Cmd.ME_BACK);
   }

   private static String read(String path) throws IOException {
      return new String(Files.readAllBytes(new File(path).toPath()), StandardCharsets.UTF_8);
   }
}
