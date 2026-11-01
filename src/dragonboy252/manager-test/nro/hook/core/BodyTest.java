package nro.hook.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.List;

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
}
