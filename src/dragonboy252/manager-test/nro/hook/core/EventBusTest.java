package nro.hook.core;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.Test;

/**
 * The network thread only posts; the game thread drains and runs the listeners (FEATURES.md 4.1, E24, P1.1). Each
 * test uses event types of its own (5000 and up) so the shared static bus does not mix them.
 */
public class EventBusTest {
   /** Records what a listener saw and on which thread. */
   private static final class Seen implements EventBus.Listener {
      final List<EventBus.Event> events = new ArrayList<EventBus.Event>();
      final List<Thread> threads = new ArrayList<Thread>();

      public void on(EventBus.Event e) {
         events.add(e);
         threads.add(Thread.currentThread());
      }
   }

   @Test
   public void postedFromAnotherThreadAndDrainedOnTheCallersThreadInOrder() throws Exception {
      final int type = 5001;
      Seen seen = new Seen();
      EventBus.listen(type, seen);
      try {
         EventBus.drain();
         Thread net = new Thread(new Runnable() {
            public void run() {
               for (int i = 0; i < 100; i++) {
                  EventBus.post(type, i, -i, "m" + i);
               }
            }
         });
         net.start();
         net.join();
         assertTrue("post never calls a listener", seen.events.isEmpty());
         assertEquals(100, EventBus.drain());
         assertEquals(100, seen.events.size());
         for (int i = 0; i < 100; i++) {
            EventBus.Event e = seen.events.get(i);
            assertEquals(i, e.a);
            assertEquals(-i, e.b);
            assertEquals("m" + i, e.obj);
            assertSame(Thread.currentThread(), seen.threads.get(i));
         }

         assertEquals(0, EventBus.drain());
      } finally {
         EventBus.unlisten(type, seen);
      }
   }

   @Test
   public void typesKeepTheirArrivalOrderAcrossListeners() {
      final List<String> order = new ArrayList<String>();
      EventBus.Listener a = new EventBus.Listener() {
         public void on(EventBus.Event e) {
            order.add("a" + e.a);
         }
      };
      EventBus.Listener b = new EventBus.Listener() {
         public void on(EventBus.Event e) {
            order.add("b" + e.a);
         }
      };
      EventBus.listen(5011, a);
      EventBus.listen(5012, b);
      EventBus.listen(5012, b); // added once only
      try {
         EventBus.drain();
         EventBus.post(5011, 1, 0, null);
         EventBus.post(5012, 2, 0, null);
         EventBus.post(5011, 3, 0, null);
         EventBus.post(5013, 4, 0, null); // nobody listens: drained all the same
         assertEquals(4, EventBus.drain());
         assertEquals("[a1, b2, a3]", order.toString());
      } finally {
         EventBus.unlisten(5011, a);
         EventBus.unlisten(5012, b);
      }
   }

   @Test
   public void aPostDuringTheListenersWaitsForTheNextDrain() {
      final int type = 5021;
      final List<Integer> got = new ArrayList<Integer>();
      EventBus.Listener l = new EventBus.Listener() {
         public void on(EventBus.Event e) {
            got.add(new Integer(e.a));
            if (e.a == 1) {
               EventBus.post(type, 2, 0, null);
            }
         }
      };
      EventBus.listen(type, l);
      try {
         EventBus.drain();
         EventBus.post(type, 1, 0, null);
         assertEquals(1, EventBus.drain());
         assertEquals("[1]", got.toString());
         assertEquals(1, EventBus.pending());
         assertEquals(1, EventBus.drain());
         assertEquals("[1, 2]", got.toString());
      } finally {
         EventBus.unlisten(type, l);
      }
   }

   @Test
   public void aFullQueueDropsTheOldestAndCountsIt() {
      final int type = 5031;
      Seen seen = new Seen();
      EventBus.listen(type, seen);
      try {
         EventBus.drain();
         int before = EventBus.dropped();
         for (int i = 0; i < EventBus.CAP + 10; i++) {
            EventBus.post(type, i, 0, null);
         }

         assertEquals(EventBus.CAP, EventBus.pending());
         assertEquals(10, EventBus.dropped() - before);
         assertEquals(EventBus.CAP, EventBus.drain());
         assertEquals(10, seen.events.get(0).a); // the newest state wins
         assertEquals(EventBus.CAP + 9, seen.events.get(EventBus.CAP - 1).a);
      } finally {
         EventBus.unlisten(type, seen);
      }
   }

   @Test
   public void aThrowingListenerLosesOnlyItsOwnCall() {
      final int type = 5041;
      EventBus.Listener bad = new EventBus.Listener() {
         public void on(EventBus.Event e) {
            throw new IllegalStateException("bug");
         }
      };
      Seen seen = new Seen();
      EventBus.listen(type, bad);
      EventBus.listen(type, seen);
      try {
         EventBus.drain();
         EventBus.post(type, 1, 0, null);
         EventBus.post(type, 2, 0, null);
         assertEquals(2, EventBus.drain());
         assertEquals(2, seen.events.size());
         assertEquals(0, EventBus.pending());
      } finally {
         EventBus.unlisten(type, bad);
         EventBus.unlisten(type, seen);
      }
   }

   @Test
   public void serverMessagesAreCountedAsDrained() {
      int cmd = -42; // ME_LOAD_POINT
      EventBus.drain();
      int before = EventBus.count(cmd);
      EventBus.post(cmd, 0, 0, null);
      EventBus.post(cmd, 0, 0, null);
      assertEquals("not before the drain", before, EventBus.count(cmd));
      EventBus.drain();
      assertEquals(before + 2, EventBus.count(cmd));
   }

   /** A clock the test moves by hand. */
   private static final class FakeClock extends Clock {
      long t;

      public long millis() {
         return t;
      }
   }

   @Test
   public void timersRunOnceTheInjectedClockIsDue() {
      FakeClock c = new FakeClock();
      c.t = 1000L;
      Clock.use(c);
      try {
         final List<String> ran = new ArrayList<String>();
         Scheduler.at(1500L, task(ran, "a"));
         Object b = Scheduler.after(200L, task(ran, "b")); // at 1200
         Object x = Scheduler.after(300L, task(ran, "x"));
         Scheduler.cancel(x);
         assertEquals(0, Scheduler.runDue());
         c.t = 1200L;
         assertEquals(1, Scheduler.runDue());
         assertEquals("[b]", ran.toString());
         Scheduler.cancel(b); // already run: nothing
         c.t = 5000L;
         assertEquals(1, Scheduler.runDue());
         assertEquals("[b, a]", ran.toString());
         assertEquals(0, Scheduler.runDue());
      } finally {
         Clock.use(null);
      }
   }

   @Test
   public void aWaitEndsAtTheFirstMatchingEventOrAtItsTimeoutNeverBoth() {
      FakeClock c = new FakeClock();
      c.t = 10000L;
      Clock.use(c);
      try {
         final int type = 5051;
         final List<String> ran = new ArrayList<String>();
         EventBus.drain();
         Scheduler.Filter third = new Scheduler.Filter() {
            public boolean accept(EventBus.Event e) {
               return e.a == 3;
            }
         };
         Scheduler.await(type, third, 4000L, task(ran, "event"), task(ran, "timeout"));
         Scheduler.await(type, null, 1000L, task(ran, "any"), task(ran, "late"));
         EventBus.post(type, 1, 0, null);
         EventBus.drain();
         assertEquals("[any]", ran.toString());
         c.t = 12000L;
         Scheduler.runDue();
         assertEquals("[any]", ran.toString());
         EventBus.post(type, 3, 0, null);
         EventBus.drain();
         assertEquals("[any, event]", ran.toString());
         c.t = 20000L;
         Scheduler.runDue();
         assertEquals("[any, event]", ran.toString()); // the wait ended: no timeout after

         Scheduler.await(type, third, 1000L, task(ran, "event2"), task(ran, "timeout2"));
         c.t = 21000L;
         EventBus.post(type, 3, 0, null); // same frame as the deadline: drained first, so the event counts
         EventBus.drain();
         Scheduler.runDue();
         assertEquals("[any, event, event2]", ran.toString());

         Scheduler.await(type, third, 1000L, task(ran, "event3"), task(ran, "timeout3"));
         c.t = 22000L;
         Scheduler.runDue();
         EventBus.post(type, 3, 0, null);
         EventBus.drain();
         assertEquals("[any, event, event2, timeout3]", ran.toString());
         assertFalse(ran.contains("event3"));
      } finally {
         Clock.use(null);
      }
   }

   private static Scheduler.Task task(final List<String> ran, final String name) {
      return new Scheduler.Task() {
         public void run() {
            ran.add(name);
         }
      };
   }
}
