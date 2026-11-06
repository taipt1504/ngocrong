package nro.hook.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.junit.After;
import org.junit.Test;

/** Go back as one task (FEATURES.md 2.1, P1.7, X9): died, taken away, logged in again; gb 0, 1, 2. */
public class GoBackTaskTest {
   @After
   public void tearDown() {
      GoBackTask.cancel();
      Body.release(GoBackTask.WHO);
      Body.release("stash");
      Body.release("homerest");
      Body.release("goto");
   }

   @Test
   public void offDoesNothingAndAnotherTripForgetsTheSpot() {
      assertEquals(GoBackTask.STAY, GoBackTask.idle(0, false, false, true, false, true, true));
      assertEquals("Đi tới map, Auto map, the stash command move us on purpose", GoBackTask.FORGET,
         GoBackTask.idle(1, false, true, true, false, true, false));
   }

   @Test
   public void aTripThatBringsUsBackKeepsTheSpotUntouched() {
      assertEquals("Cất đồ, Về nhà hồi phục on TRIP", GoBackTask.STAY,
         GoBackTask.idle(1, true, true, true, false, true, false));
      assertEquals("Đi săn boss scanning zones in the boss map, off TRIP: no start", GoBackTask.STAY,
         GoBackTask.idle(1, true, false, true, false, true, false));
      assertEquals("nor does the spot follow us meanwhile", GoBackTask.STAY,
         GoBackTask.idle(2, true, false, true, true, false, false));
      assertEquals("the hold over and still away: back at once", GoBackTask.START,
         GoBackTask.idle(1, false, false, true, false, true, false));
   }

   @Test
   public void theSpotFollowsUsInItsMapAndATripStartsWhenTakenAway() {
      assertEquals(GoBackTask.SAVE, GoBackTask.idle(1, false, false, false, false, false, false)); // nothing saved yet
      assertEquals(GoBackTask.SAVE, GoBackTask.idle(2, false, false, true, true, false, false)); // in the map: follows us
      assertEquals("out, not for 5 s yet", GoBackTask.STAY, GoBackTask.idle(1, false, false, true, false, false, false));
      assertEquals("died and home, or taken to another map", GoBackTask.START,
         GoBackTask.idle(1, false, false, true, false, true, false));
      assertEquals("logged in again: the manager's spot at once", GoBackTask.START,
         GoBackTask.idle(1, false, false, true, true, false, true));
   }

   /** Cất đồ khi đầy túi waited behind a running Go back; now Go back gives way and goes on after it. */
   @Test
   public void aRunningGoBackGivesWayToAHigherTripAndGoesOnAfter() {
      GoBackTask.map = 5;
      GoBackTask.zone = 3;
      assertTrue(Body.claim(GoBackTask.WHO, Body.TRIP));
      GoBackTask.step = GoBackTask.TO_ZONE;
      assertTrue("only Go back on TRIP: free", GoBackTask.tripFree());
      assertTrue(GoBackTask.takeTrip("stash"));
      assertTrue(Body.holds("stash"));
      assertFalse(GoBackTask.busy());
      assertTrue(GoBackTask.held(System.currentTimeMillis()));
      assertEquals("the spot is kept", 5, GoBackTask.map);
      assertFalse("one trip at a time", GoBackTask.takeTrip("homerest"));
      assertFalse(GoBackTask.tripFree());
      Body.release("stash");
      GoBackTask.unhold("stash");
      assertFalse(GoBackTask.held(System.currentTimeMillis()));
      assertEquals(GoBackTask.STAY, GoBackTask.idle(1, false, false, true, false, false, false)); // not out 5 s yet
      assertEquals("it was under way: on again at once", GoBackTask.START,
         GoBackTask.idle(1, false, false, true, false, false, GoBackTask.wanted()));
   }

   /** Đi săn boss started while Go back was on its way: at its end it goes back to the kept spot, not halfway. */
   @Test
   public void aHuntDoesNotOverwriteTheSpotGoBackKept() throws IOException {
      assertFalse(GoBackTask.hasSpot());
      GoBackTask.map = 5;
      GoBackTask.hold("bosshunt");
      assertTrue("BossHunt.finish resumes only without a spot", GoBackTask.hasSpot());
      String hunt = read("manager/nro/hook/farm/BossHunt.java");
      int guard = hunt.indexOf("!GoBackTask.hasSpot()");
      assertTrue(guard > 0 && guard < hunt.indexOf("GoBackTask.resume("));
   }

   @Test
   public void anExplicitGotoStillCancelsAndAStaleHoldExpires() {
      GoBackTask.map = 5;
      GoBackTask.hold("bosshunt");
      GoBackTask.cancel(); // goto, Dừng tất cả, gb 0
      assertEquals(-1, GoBackTask.map);
      assertFalse(GoBackTask.held(System.currentTimeMillis()));
      assertTrue(Body.claim("goto", Body.TRIP));
      assertFalse("goto is no trip Go back gives way to", GoBackTask.takeTrip("stash"));
      Body.release("goto");
      GoBackTask.hold("stash");
      assertTrue(GoBackTask.held(System.currentTimeMillis()));
      assertFalse("a holder that never let go", GoBackTask.held(System.currentTimeMillis() + GoBackTask.HOLD_MAX_MS + 1L));
   }

   @Test
   public void theZoneOnlyWhenNoChooserHoldsItAndTheSpotOnlyWithGb2() {
      assertTrue(GoBackTask.zoneWanted(3, 5, true));
      assertFalse("already there", GoBackTask.zoneWanted(5, 5, true));
      assertFalse("Tự đổi khu or a hunter picks the zone", GoBackTask.zoneWanted(3, 5, false));
      assertFalse("the manager left the zone out (Rà boss)", GoBackTask.zoneWanted(3, -1, true));
      assertTrue(GoBackTask.spotWanted(2, 400, 300, 100, 300));
      assertFalse("gb 1: map and zone only", GoBackTask.spotWanted(1, 400, 300, 100, 300));
      assertFalse("within 24 px", GoBackTask.spotWanted(2, 400, 300, 420, 310));
   }

   /** One Go back: the mod's GoBack, its XMap planner and the manager's walkBack/zoneBack are gone. */
   @Test
   public void oneGoBack() throws IOException {
      assertFalse(new File("java/nro/mod/auto/GoBack.java").exists());
      assertFalse(new File("java/nro/mod/xmap/XmapStep.java").exists());
      assertFalse(new File("java/nro/mod/xmap/XMap.java").exists());
      assertFalse("the old name of ZoneCore", new File("manager/nro/hook/core/ZoneKeeper.java").exists());
      assertFalse(read("java/nro/mod/TaiptMod.java").contains("quickCapsuleMode"));
      String slot = read("../manager/java/dev/taipt/manager/slot/SlotController.java");
      assertFalse(slot.contains("walkBack("));
      assertFalse(slot.contains("zoneBack("));
   }

   private static String read(String path) throws IOException {
      return new String(Files.readAllBytes(new File(path).toPath()), StandardCharsets.UTF_8);
   }

   /** R2: an automatic trip starts only with the body free: alive, no load, no change, no captcha, TRIP free, HomeHeal idle. */
   @Test
   public void anAutomaticTripNeedsAFreeBody() {
      assertTrue(GoBackTask.tripAllowed(false, false, false, false, true, false));
      assertFalse("dead", GoBackTask.tripAllowed(true, false, false, false, true, false));
      assertFalse("loading", GoBackTask.tripAllowed(false, true, false, false, true, false));
      assertFalse("changing map", GoBackTask.tripAllowed(false, false, true, false, true, false));
      assertFalse("captcha", GoBackTask.tripAllowed(false, false, false, true, true, false));
      assertFalse("trip held", GoBackTask.tripAllowed(false, false, false, false, false, false));
      assertFalse("HomeHeal", GoBackTask.tripAllowed(false, false, false, false, true, true));
   }
}
