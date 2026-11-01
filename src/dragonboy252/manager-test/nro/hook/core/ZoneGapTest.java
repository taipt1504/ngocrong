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
      ZoneKeeper.sent(t); // any sender: a tap in the zone list, the stock -1, ours
      assertEquals(5000L, ZoneKeeper.gapLeft(t));
      assertEquals(1L, ZoneKeeper.gapLeft(t + 4999L));
      assertEquals(0L, ZoneKeeper.gapLeft(t + 5000L));
      assertEquals(0L, ZoneKeeper.gapLeft(t + 10000L));
      ZoneKeeper.sent(t + 6000L);
      assertTrue(ZoneKeeper.gapLeft(t + 7000L) > 0L);
   }

   @Test
   public void anEscapeBeforeFiveSecondsWalksThenSendsOnce() {
      long t = 7000000L;
      ZoneKeeper.sent(t);
      assertEquals(ZoneKeeper.ESC_WALK, ZoneKeeper.escapeAction(false, false, false, ZoneKeeper.gapLeft(t + 3000L)));
      assertEquals(ZoneKeeper.ESC_WALK, ZoneKeeper.escapeAction(false, false, false, ZoneKeeper.gapLeft(t + 4999L)));
      assertEquals(ZoneKeeper.ESC_SEND, ZoneKeeper.escapeAction(false, false, false, ZoneKeeper.gapLeft(t + 5000L)));
      // sent: then the reply is waited for, not a second request
      assertEquals(ZoneKeeper.ESC_REPLY, ZoneKeeper.escapeAction(false, true, false, 0L));
      assertEquals(ZoneKeeper.ESC_DONE, ZoneKeeper.escapeAction(true, false, false, 9000L));
      assertEquals(ZoneKeeper.ESC_GIVE_UP, ZoneKeeper.escapeAction(false, false, true, 0L));
   }

   @Test
   public void theWalkGoesAwayFromTheDangerAndOffTheMapEnds() {
      assertEquals(740, ZoneKeeper.fleeX(520, 500, 2000)); // our side of it
      assertEquals(260, ZoneKeeper.fleeX(480, 500, 2000));
      assertEquals(1840, ZoneKeeper.fleeX(1900, 2080, 2400)); // the danger on our right: left of it
      assertEquals(340, ZoneKeeper.fleeX(80, 100, 1000)); // our side would be off the map: the other side
      assertEquals(660, ZoneKeeper.fleeX(990, 900, 1000));
      assertEquals(560, ZoneKeeper.fleeX(990, 800, 1000));
      assertEquals(340, ZoneKeeper.fleeX(250, 200, 400)); // no room either side: our side, as far as the map allows
   }

   @Test
   public void everyZoneChangeIsStampedAndZoneKeeperWaitsOnTheStamp() throws IOException {
      String service = read("java/nro/net/Service.java");
      int from = service.indexOf("public final void requestChangeZone(int zoneId)");
      String body = service.substring(from, service.indexOf("\n   }\n", from));
      assertTrue(body.contains("ZoneKeeper.sent("));
      String keeper = read("manager/nro/hook/core/ZoneKeeper.java");
      assertEquals("join and escape wait on the shared stamp", 2, count(keeper, "gapLeft(now)"));
      assertTrue("no gap of its own", !keeper.contains("now - lastRequestAt < GAP_MS"));
      assertTrue("escape walks with the stock walk", !keeper.contains("charMove()"));
      String goBack = read("java/nro/mod/auto/GoBack.java"); // asked again every second before
      assertTrue("Go back waits on the stamp", goBack.contains("ZoneKeeper.gapLeft(System.currentTimeMillis()) == 0L"));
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
