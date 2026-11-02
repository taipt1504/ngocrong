package nro.hook.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import nro.hook.farm.EventHunter;
import nro.hook.farm.FarmEngine;
import nro.hook.supply.HomeHeal;
import nro.hook.combat.BossAttack;
import org.junit.Test;

/** One owner of the character at a time, by level (FEATURES.md 4.2, P1.2). Owner names "t-..." are this test's own. */
public class BodyTest {
   /** Logs its callbacks; wants the body while want is set. */
   private static final class Log extends Body.Owner {
      final String name;
      final List<String> log;
      boolean want = true;

      Log(String name, List<String> log) {
         this.name = name;
         this.log = log;
      }

      public boolean wants() {
         return want;
      }

      public void onPreempt(String by) {
         log.add(name + " preempted by " + by);
      }

      public void onResume() {
         log.add(name + " resumed");
      }
   }

   @Test
   public void theHighestLevelActsAndALowerOneIsPreemptedThenGetsTheBodyBack() {
      List<String> log = new ArrayList<String>();
      Log farm = new Log("t-farm", log);
      Log trip = new Log("t-trip", log);
      try {
         assertEquals("", Body.owner());
         assertTrue(Body.claim("t-farm", Body.FARM, farm));
         assertTrue(Body.holds("t-farm"));
         assertTrue(log.isEmpty());

         assertTrue(Body.claim("t-trip", Body.TRIP, trip));
         assertEquals("t-trip", Body.owner());
         assertEquals("[t-farm preempted by t-trip]", log.toString());
         assertEquals("the preempted claim stays", "t-farm", Body.ownerAt(Body.FARM));

         Body.release("t-trip");
         assertEquals("t-farm", Body.owner());
         assertEquals("[t-farm preempted by t-trip, t-farm resumed]", log.toString());
         Body.release("t-trip"); // twice: nothing
         assertEquals(2, log.size());
      } finally {
         Body.release("t-trip");
         Body.release("t-farm");
      }

      assertEquals("", Body.owner());
   }

   @Test
   public void aLowerClaimWhileAHigherOneActsWaitsAndIsCalledWhenItsTurnComes() {
      List<String> log = new ArrayList<String>();
      Log home = new Log("t-home", log);
      Log trip = new Log("t-trip", log);
      try {
         assertTrue(Body.claim("t-home", Body.HOME, home));
         assertTrue("the claim stands, the trip waits", Body.claim("t-trip", Body.TRIP, trip));
         assertTrue(Body.holds("t-home"));
         assertTrue(Body.busyAt(Body.TRIP));
         assertTrue(Body.takenAbove(Body.TRIP));
         assertTrue(log.isEmpty());

         home.want = false; // the chicken is eaten: no release, it just stops wanting
         assertTrue("queries see it at once", Body.holds("t-trip"));
         assertFalse(Body.takenAbove(Body.TRIP));
         Body.tick();
         assertEquals("[t-trip resumed]", log.toString());

         home.want = true;
         Body.tick();
         assertEquals("[t-trip resumed, t-trip preempted by t-home]", log.toString());
      } finally {
         Body.release("t-home");
         Body.release("t-trip");
      }
   }

   @Test
   public void withinOneLevelTheFirstClaimKeepsItLikeTheOldTripLock() {
      try {
         assertTrue(Body.claim("t-goto", Body.TRIP));
         assertTrue("again by the same owner", Body.claim("t-goto", Body.TRIP));
         assertFalse(Body.claim("t-stash", Body.TRIP));
         assertEquals("t-goto", Body.ownerAt(Body.TRIP));
         Body.release("t-stash"); // never registered: nothing
         assertEquals("t-goto", Body.ownerAt(Body.TRIP));
         Body.release("t-goto");
         assertFalse(Body.busyAt(Body.TRIP));
         assertTrue(Body.claim("t-stash", Body.TRIP));
         assertEquals("t-stash", Body.ownerAt(Body.TRIP));
      } finally {
         Body.release("t-goto");
         Body.release("t-stash");
      }
   }

   @Test
   public void anOwnerThatDoesNotWantTheBodyCountsForNothing() {
      List<String> log = new ArrayList<String>();
      Log event = new Log("t-event", log);
      event.want = false;
      try {
         assertTrue(Body.claim("t-event", Body.EVENT, event));
         assertEquals("", Body.owner());
         assertFalse(Body.attackOwnerAbove(Body.FARM));
         assertTrue("its level is free for another", Body.claim("t-other", Body.EVENT));
         Body.release("t-other");

         event.want = true;
         assertTrue(Body.attackOwnerAbove(Body.FARM));
         assertTrue(Body.attackOwnerAbove(Body.AKB));
         assertFalse("not above itself", Body.attackOwnerAbove(Body.EVENT));
         assertTrue(Body.claim("t-trip", Body.TRIP));
         assertFalse("a trip is not an attack owner", Body.attackOwnerAbove(Body.EVENT));
         assertTrue(Body.attackOwnerAbove(Body.FARM));
      } finally {
         Body.release("t-event");
         Body.release("t-other");
         Body.release("t-trip");
      }
   }

   @Test
   public void aThrowingOwnerNeitherWantsNorStopsTheOthers() {
      List<String> log = new ArrayList<String>();
      Body.Owner bad = new Body.Owner() {
         public boolean wants() {
            throw new IllegalStateException("bug");
         }
      };
      Log trip = new Log("t-trip", log);
      try {
         assertTrue(Body.claim("t-bad", Body.HOME, bad));
         assertTrue(Body.claim("t-trip", Body.TRIP, trip));
         assertTrue(Body.holds("t-trip"));
         Body.tick();
      } finally {
         Body.release("t-bad");
         Body.release("t-trip");
      }
   }

   /**
    * The port to Body is a pure refactor (P1.2): in every state of the trip lock, HomeHeal, Tàn sát and the event
    * hunter, each check gives what the old code (TripLock, HomeHeal.busy, FarmEngine/EventHunter.running) gave.
    */
   @Test
   public void theOldChecksGiveTheSameAnswersInEveryState() throws Exception {
      String[] trips = {null, "goto", "event", "stash"};
      try {
         for (int t = 0; t < trips.length; t++) {
            for (int bits = 0; bits < 8; bits++) {
               String trip = trips[t];
               boolean home = (bits & 1) != 0;
               boolean farm = (bits & 2) != 0;
               boolean event = (bits & 4) != 0;
               set(HomeHeal.class, "busy", home);
               set(FarmEngine.class, "enabled", farm);
               set(EventHunter.class, "enabled", event);
               if (trip != null) {
                  assertTrue(Body.claim(trip, Body.TRIP));
               }

               String at = trip + " home=" + home + " farm=" + farm + " event=" + event;
               // akb's focus by name (KeepTarget): FarmEngine.running() || EventHunter.running(); akb itself (P1.3: above
               // Tàn sát) only for the event hunter
               assertEquals(at, farm || event, BossAttack.focusStandsAside());
               assertEquals(at, event, BossAttack.standsAside());
               // Auto nhặt (P1.4, PickCore): only while nobody holds the body, trips and HomeHeal included
               assertEquals(at, !(farm || event || home || trip != null), PickCore.mayAct(PickCore.AUTO));
               // TripLock.busy(), TripLock.owner(): Tàn sát, DropQueue, TDLT, đậu, Go back's reset in ManagerHook
               assertEquals(at, trip != null, Body.busyAt(Body.TRIP));
               assertEquals(at, trip != null ? trip : "", Body.ownerAt(Body.TRIP));
               // HomeHeal.busy(): Travel.to and Go back wait, Tàn sát pauses
               assertEquals(at, home, Body.takenAbove(Body.TRIP));
               assertEquals(at, home, Body.busyAt(Body.HOME));
               // FarmEngine.tick: EventHunter.running()
               assertEquals(at, event, Body.attackOwnerAbove(Body.FARM));
               // TargetKeeper (ak): farm || event || TripLock.busy()
               assertEquals(at, farm || event || trip != null, Body.attackOwnerAbove(Body.AK) || Body.busyAt(Body.TRIP));
               // PetKeeper: farm || event (petcall), and || TripLock.busy() (antiidle)
               assertEquals(at, farm || event, Body.attackOwnerAbove(Body.PET));
               // EventHunter: TripLock.busy() && !TripLock.owner().equals("event")
               assertEquals(at, trip != null && !trip.equals("event"), Body.busyAt(Body.TRIP) && !Body.ownerAt(Body.TRIP).equals("event"));
               // TripLock.acquire(who): free, or held by who already
               for (int w = 1; w < trips.length; w++) {
                  boolean was = Body.busyAt(Body.TRIP);
                  boolean got = Body.claim(trips[w], Body.TRIP);
                  assertEquals(at + " acquire " + trips[w], trip == null || trip.equals(trips[w]), got);
                  if (got && !was) {
                     Body.release(trips[w]);
                  }
               }

               Body.tick(); // callbacks of the ported owners do nothing
               if (trip != null) {
                  Body.release(trip);
               }
            }
         }
      } finally {
         set(HomeHeal.class, "busy", false);
         set(FarmEngine.class, "enabled", false);
         set(EventHunter.class, "enabled", false);
         for (int t = 1; t < trips.length; t++) {
            Body.release(trips[t]);
         }
      }
   }

   private static void set(Class<?> c, String name, boolean v) throws Exception {
      Field f = c.getDeclaredField(name);
      f.setAccessible(true);
      f.setBoolean(null, v);
   }
}
