package nro.hook.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import org.junit.Test;

/** Go back as one task (FEATURES.md 2.1, P1.7, X9): died, taken away, logged in again; gb 0, 1, 2. */
public class GoBackTaskTest {
   @Test
   public void offDoesNothingAndAnotherTripForgetsTheSpot() {
      assertEquals(GoBackTask.STAY, GoBackTask.idle(0, false, true, false, true, true));
      assertEquals("Auto map, stash, Về nhà hồi phục move us on purpose", GoBackTask.FORGET,
         GoBackTask.idle(1, true, true, false, true, false));
   }

   @Test
   public void theSpotFollowsUsInItsMapAndATripStartsWhenTakenAway() {
      assertEquals(GoBackTask.SAVE, GoBackTask.idle(1, false, false, false, false, false)); // nothing saved yet
      assertEquals(GoBackTask.SAVE, GoBackTask.idle(2, false, true, true, false, false)); // in the map: follows us
      assertEquals("out, not for 5 s yet", GoBackTask.STAY, GoBackTask.idle(1, false, true, false, false, false));
      assertEquals("died and home, or taken to another map", GoBackTask.START,
         GoBackTask.idle(1, false, true, false, true, false));
      assertEquals("logged in again: the manager's spot at once", GoBackTask.START,
         GoBackTask.idle(1, false, true, true, false, true));
   }

   @Test
   public void deadSendsOneTownRequestUnlessTheHunterDoes() {
      assertTrue(GoBackTask.askTown(true, false, GoBackTask.TOWN_RETRY_MS));
      assertFalse("not before the server shows us dead", GoBackTask.askTown(false, false, GoBackTask.TOWN_RETRY_MS));
      assertFalse("once, not every 5 s", GoBackTask.askTown(true, false, 5000L));
      assertFalse("the event hunter sends its own", GoBackTask.askTown(true, true, GoBackTask.TOWN_RETRY_MS));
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
}
