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
      assertTrue("the gem revive only behind hoisinh", dead.contains("if (reviveNow(revive, ")
         && dead.indexOf("Service.gI().wakeUpFromDead()") == dead.lastIndexOf("Service.gI().wakeUpFromDead()")
         && dead.indexOf("Service.gI().wakeUpFromDead()") > dead.indexOf("if (reviveNow(revive, "));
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

   @Test
   public void theGemReviveAnswersATrainingDeathWithAGem() {
      long f = DeadHome.FIRST_MS;
      assertTrue(DeadHome.reviveNow(true, true, 1, f, 0L, 0, 0));
      assertFalse("hoisinh off", DeadHome.reviveNow(false, true, 5, f, 0L, 0, 0));
      assertFalse("not training", DeadHome.reviveNow(true, false, 5, f, 0L, 0, 0));
      assertFalse("no gem", DeadHome.reviveNow(true, true, 0, f, 0L, 0, 0));
      assertFalse("the dead menu is not up yet", DeadHome.reviveNow(true, true, 5, f - 1L, 0L, 0, 0));
      assertFalse("retry gap", DeadHome.reviveNow(true, true, 5, f, DeadHome.REVIVE_RETRY_MS - 1L, 1, 1));
      assertTrue(DeadHome.reviveNow(true, true, 5, f, DeadHome.REVIVE_RETRY_MS, 1, 1));
      assertFalse("tries used", DeadHome.reviveNow(true, true, 5, f, DeadHome.REVIVE_RETRY_MS, DeadHome.REVIVE_TRIES, 2));
      assertFalse("too many in the window", DeadHome.reviveNow(true, true, 5, f, 0L, 0, DeadHome.REVIVE_MAX));
   }

   @Test
   public void theFreeWayHomeWaitsForTheReviveThenTakesOver() {
      assertTrue(DeadHome.reviveHolds(true, true, 5, 0L, 0, 0));
      assertTrue("the last try is still out", DeadHome.reviveHolds(true, true, 5, 1000L, DeadHome.REVIVE_TRIES, 2));
      assertFalse("the server did not revive", DeadHome.reviveHolds(true, true, 5, DeadHome.REVIVE_RETRY_MS,
         DeadHome.REVIVE_TRIES, 2));
      assertFalse("no gem", DeadHome.reviveHolds(true, true, 0, 0L, 0, 0));
      assertFalse("off", DeadHome.reviveHolds(false, true, 5, 0L, 0, 0));
   }

   @Test
   public void theWindowCountsRecentRevivesOnly() {
      long now = 10_000_000L;
      long[] t = {now - 1000L, now - DeadHome.REVIVE_WINDOW_MS, 0L, now - 5000L};
      assertEquals(2, DeadHome.recent(t, now));
   }
}
