package nro.hook.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.junit.Test;

/** A session connected but answering nothing is closed for the auto login (run S1, bench-2026-11-02.md). */
public class LinkTest {
   @Test
   public void keepsAHealthySession() {
      assertEquals("", Link.verdict(0, false, 0));
      assertEquals("one hung change happens (run E1)", "", Link.verdict(Link.HUNG - 1, false, 0));
      assertEquals("one unanswered zone list", "", Link.verdict(0, false, Link.PROBES - 1));
   }

   @Test
   public void closesOnTheFirstSign() {
      assertTrue("S1: 14 hung changes in one map", Link.verdict(14, false, 0).length() > 0);
      assertTrue("S1: dead 35 min", Link.verdict(0, true, 0).length() > 0);
      assertTrue("S1: Tàn sát, 0/7 alive 16 min", Link.verdict(0, false, Link.PROBES).length() > 0);
   }

   @Test
   public void townUnansweredAfterTheRetriesRanOut() {
      assertFalse(Link.townUnanswered(true, Link.TOWN - 1, 600000L));
      assertFalse("the last one may still be answered", Link.townUnanswered(true, Link.TOWN, 1000L));
      assertTrue(Link.townUnanswered(true, Link.TOWN, DeadHome.RETRY_MS));
      assertFalse(Link.townUnanswered(false, Link.TOWN, DeadHome.RETRY_MS));
   }

   @Test
   public void probesOnlyWhereAZoneListWasAnswered() {
      assertTrue("S1: farmhop got lists in map 94", Link.probeHere(true, false, false, true));
      assertFalse("one zone or an instance: mobs need not come back", Link.probeHere(true, false, false, false));
      assertFalse(Link.probeHere(false, false, false, true));
      assertFalse("dead: Về nhà's", Link.probeHere(true, true, false, true));
      assertFalse("a map change waited: MapChange's", Link.probeHere(true, false, true, true));
   }

   @Test
   public void atMostOncePerGap() {
      assertTrue(Link.mayClose(Link.GAP_MS, 0L));
      assertFalse(Link.mayClose(Link.GAP_MS - 1L, 0L));
      assertTrue("S1's stall ends within 2 min", Link.EMPTY_MS + Link.PROBES * Link.PROBE_MS <= 120000L);
   }

   @Test
   public void closesLikeTheSilenceCheckAndAsksNoPanel() throws IOException {
      String link = read("manager/nro/hook/core/Link.java");
      assertTrue(link.contains("session.close();"));
      assertTrue("as a real drop: close alone never reports it", link.indexOf("nro.util.mSystem.onDisconnected(true);")
         > link.indexOf("session.close();"));
      assertTrue("the zone list without a panel", link.contains("ZoneCore.askList(now);"));
      assertFalse(link.contains("openUIZone"));
      String hook = read("manager/nro/ManagerHook.java");
      assertTrue(hook.indexOf("watchStall();") < hook.indexOf("nro.hook.core.Link.tick();"));
      String stall = hook.substring(hook.indexOf("private static void watchStall()"));
      stall = stall.substring(0, stall.indexOf("\n   }\n"));
      assertTrue("the silence check reports its close as a drop too", stall.indexOf("nro.util.mSystem.onDisconnected(true);")
         > stall.indexOf("session.close();"));
   }

   private static String read(String path) throws IOException {
      return new String(Files.readAllBytes(new File(path).toPath()), StandardCharsets.UTF_8);
   }

   @Test
   public void attacksWithNoAnswerOfTheFightAreProbed() {
      assertFalse(Link.deaf(9, 60000L));
      assertFalse(Link.deaf(30, 19999L));
      assertTrue("run T10d: attacks at frozen mobs", Link.deaf(10, 20000L));
   }

   @Test
   public void aMobListThatStaysEmptyWhereMobsWereIsProbed() {
      assertTrue("mobs listed, none alive", Link.emptyZone(3, false));
      assertTrue("none listed in a map that had mobs: never loaded", Link.emptyZone(0, true));
      assertFalse("a map without mobs", Link.emptyZone(0, false));
   }

   @Test
   public void aMapLoadThatNeverEndsCloses() {
      assertFalse("not loading", Link.loadHung(-1L, 100000L));
      assertFalse("a slow load", Link.loadHung(1000L, 1000L + Link.LOAD_HUNG_MS - 1L));
      assertTrue("user report, Rừng băng: loading for good", Link.loadHung(1000L, 1000L + Link.LOAD_HUNG_MS));
   }
}
