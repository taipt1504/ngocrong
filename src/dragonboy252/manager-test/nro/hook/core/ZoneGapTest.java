package nro.hook.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.junit.Test;

/** Zone changes ≥ 5 s apart (user confirmed 2026-11-02), escape included (FEATURES.md E14, X11, P0.5). Gradle runs tests from src/dragonboy252. */
public class ZoneGapTest {
   @Test
   public void anyTwoZoneChangesAreFiveSecondsApart() {
      long t = 5000000L;
      ZoneCore.sent(t); // any sender: a tap in the zone list, the stock -1, ours
      assertEquals(5000L, ZoneCore.gapLeft(t));
      assertEquals(1L, ZoneCore.gapLeft(t + 4999L));
      assertEquals(0L, ZoneCore.gapLeft(t + 5000L));
      assertEquals(0L, ZoneCore.gapLeft(t + 10000L));
      ZoneCore.sent(t + 6000L);
      assertTrue(ZoneCore.gapLeft(t + 7000L) > 0L);
   }

   @Test
   public void anEscapeBeforeFiveSecondsWalksThenSendsOnce() {
      long t = 7000000L;
      ZoneCore.sent(t);
      assertEquals(ZoneCore.ESC_WALK, ZoneCore.escapeAction(false, false, false, ZoneCore.gapLeft(t + 3000L)));
      assertEquals(ZoneCore.ESC_WALK, ZoneCore.escapeAction(false, false, false, ZoneCore.gapLeft(t + 4999L)));
      assertEquals(ZoneCore.ESC_SEND, ZoneCore.escapeAction(false, false, false, ZoneCore.gapLeft(t + 5000L)));
      // sent: then the reply is waited for, not a second request
      assertEquals(ZoneCore.ESC_REPLY, ZoneCore.escapeAction(false, true, false, 0L));
      assertEquals(ZoneCore.ESC_DONE, ZoneCore.escapeAction(true, false, false, 9000L));
      assertEquals(ZoneCore.ESC_GIVE_UP, ZoneCore.escapeAction(false, false, true, 0L));
   }

   @Test
   public void theWalkGoesAwayFromTheDangerAndOffTheMapEnds() {
      assertEquals(740, ZoneCore.fleeX(520, 500, 2000)); // our side of it
      assertEquals(260, ZoneCore.fleeX(480, 500, 2000));
      assertEquals(1840, ZoneCore.fleeX(1900, 2080, 2400)); // the danger on our right: left of it
      assertEquals(340, ZoneCore.fleeX(80, 100, 1000)); // our side would be off the map: the other side
      assertEquals(660, ZoneCore.fleeX(990, 900, 1000));
      assertEquals(560, ZoneCore.fleeX(990, 800, 1000));
      assertEquals(340, ZoneCore.fleeX(250, 200, 400)); // no room either side: our side, as far as the map allows
   }

   @Test
   public void everyZoneChangeIsStampedAndZoneCoreWaitsOnTheStamp() throws IOException {
      String service = read("java/nro/net/Service.java");
      int from = service.indexOf("public final void requestChangeZone(int zoneId)");
      String body = service.substring(from, service.indexOf("\n   }\n", from));
      assertTrue(body.contains("ZoneCore.sent("));
      String keeper = read("manager/nro/hook/core/ZoneCore.java");
      assertEquals("join and escape wait on the shared stamp", 2, count(keeper, "gapLeft(now)"));
      assertTrue("no gap of its own", !keeper.contains("now - lastRequestAt < GAP_MS"));
      assertTrue("escape walks with the stock walk", !keeper.contains("charMove()"));
      String goBack = read("manager/nro/hook/core/WayBack.java"); // Go back's and the trips' way back (R3)
      assertTrue("Go back asks ZoneCore", goBack.contains("ZoneCore.join(zone, ZoneCore.ASK)"));
      assertTrue(read("manager/nro/hook/core/GoBackTask.java").contains("way.tick("));
   }

   private static int count(String s, String what) {
      Matcher m = Pattern.compile(Pattern.quote(what)).matcher(s);
      int n = 0;
      while (m.find()) n++;
      return n;
   }

   private static String read(String path) throws IOException {
      return new String(Files.readAllBytes(new File(path).toPath()), StandardCharsets.UTF_8);
   }
}
