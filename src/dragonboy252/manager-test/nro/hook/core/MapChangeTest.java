package nro.hook.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import nro.model.Char;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

/**
 * MapChange: a map change the client waited for 20 s with no map loading, the character alive, is cleared as
 * Menu.closeAll does (run E1: a trip timed out after 180 s, then the event hunter stood still 5.3 min in its zone scan).
 * Frames are 100 ms apart; each test starts far after the last one's looks, so the wait starts over.
 */
public class MapChangeTest {
   private static long base = 5000000000L;
   private long t0;

   @Before
   public void setUp() {
      base += 10000000L;
      t0 = base;
      Char me = Char.myCharz();
      me.cHP = 100L;
      me.statusMe = 1;
      Char.ischangingMap = true;
      Char.isLockKey = true;
      Char.isLoadingMap = false;
   }

   @After
   public void tearDown() {
      Char.ischangingMap = false;
      Char.isLockKey = false;
      Char.isLoadingMap = false;
   }

   /** Looks every 100 ms from t0 to t0 + until; true when one of them cleared. */
   private boolean looks(long until) {
      boolean cleared = false;
      for (long t = 0L; t <= until; t += 100L) {
         cleared |= MapChange.guard(t0 + t, "test");
      }

      return cleared;
   }

   @Test
   public void aMapChangeWaitedForTwentySecondsIsCleared() {
      int before = MapChange.unlocks();
      assertFalse(looks(MapChange.WAIT_MS - 100L));
      assertTrue("still waiting", Char.ischangingMap);
      assertEquals(MapChange.WAIT_MS - 100L, MapChange.waited(t0 + MapChange.WAIT_MS - 100L));
      assertTrue(MapChange.guard(t0 + MapChange.WAIT_MS, "test"));
      assertFalse(Char.ischangingMap);
      assertFalse(Char.isLockKey);
      assertEquals(before + 1, MapChange.unlocks());
      assertEquals(-1L, MapChange.waited(t0 + MapChange.WAIT_MS));
      assertTrue("well inside a trip's 180 s", MapChange.WAIT_MS * 3L < 180000L);
   }

   @Test
   public void aMapLoadingIsTheChangeComing() {
      Char.isLoadingMap = true;
      assertFalse(looks(60000L));
      assertTrue(Char.ischangingMap);
   }

   @Test
   public void theDeadAreLeftAlone() {
      Char.myCharz().cHP = 0L;
      assertFalse(looks(60000L));
      assertTrue(Char.ischangingMap);
   }

   @Test
   public void aGapInTheLooksStartsTheWaitOver() {
      assertFalse(looks(10000L));
      // no mod drove the character for 30 s: the wait counts from the next look, not from t0
      t0 += 40000L;
      assertFalse(looks(MapChange.WAIT_MS - 100L));
      assertTrue(Char.ischangingMap);
      assertTrue(MapChange.guard(t0 + MapChange.WAIT_MS, "test"));
   }

   @Test
   public void theWaitIsPure() {
      assertEquals(-1L, MapChange.since(5L, 0L, 100L, false));
      assertEquals(100L, MapChange.since(-1L, 0L, 100L, true));
      assertEquals(5L, MapChange.since(5L, 50L, 100L, true));
      assertEquals(5L, MapChange.since(5L, 50L, 50L + MapChange.LOOK_GAP_MS, true));
      assertEquals(51L + MapChange.LOOK_GAP_MS, MapChange.since(5L, 50L, 51L + MapChange.LOOK_GAP_MS, true));
      assertFalse(MapChange.hung(100000L, -1L));
      assertFalse(MapChange.hung(MapChange.WAIT_MS - 1L, 0L));
      assertTrue(MapChange.hung(MapChange.WAIT_MS, 0L));
   }

   private static String read(String path) throws java.io.IOException {
      return new String(java.nio.file.Files.readAllBytes(new java.io.File(path).toPath()), "UTF-8");
   }

   /** The trip clears before it waits for the change; it then steps again. */
   @Test
   public void theTripLooksBeforeItWaitsForTheChange() throws java.io.IOException {
      String src = read("manager/nro/hook/core/Travel.java");
      int check = src.indexOf("if (MapChange.guard(now, \"trip\")) {");
      int wait = src.indexOf("if (Char.isLoadingMap || Char.ischangingMap || TaiptMod.isMeDead() || now < nextStepAt) {");
      assertTrue(check > 0 && wait > check);
      assertFalse("one clear, MapChange's", src.contains("Char.ischangingMap = false;"));
   }

   /** The hunter looks every frame it is alive, before any wait (map load, a trip, a zone change, the scan). */
   @Test
   public void theEventHunterLooksBeforeItsWaits() throws java.io.IOException {
      String src = read("manager/nro/hook/farm/EventHunter.java");
      int hunt = src.indexOf("private static void hunt(long now) {");
      int alive = src.indexOf("state = \"wait:chết\";", hunt); // the dead branch returns first
      int check = src.indexOf("MapChange.guard(now, \"event\");", hunt);
      int loading = src.indexOf("if (Char.isLoadingMap) {", hunt);
      int zone = src.indexOf("if (ZoneCore.busy()) {", hunt);
      int scan = src.indexOf("scan(me, now);", hunt);
      assertTrue(hunt > 0 && alive > hunt && check > alive && loading > check && zone > check && scan > check);
   }

   /** Tàn sát looks every frame it drives the character (its farmhop waits in ZoneCore inside decide). */
   @Test
   public void tanSatLooksBeforeItDecides() throws java.io.IOException {
      String src = read("manager/nro/hook/farm/FarmEngine.java");
      int tick = src.indexOf("public static void tick() {");
      int check = src.indexOf("MapChange.guard(now, \"farm\");", tick);
      int decide = src.indexOf("decide();", tick);
      assertTrue(tick > 0 && check > tick && decide > check);
   }
}
