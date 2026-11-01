package nro.hook.core;

import java.util.Hashtable;
import java.util.Vector;

/**
 * Timed work and waits for a server event on the game thread (FEATURES.md 4.1, 4.8): at(ms, task) runs the task once
 * the Clock reaches ms; await(type, filter, timeout, onEvent, onTimeout) runs onEvent at the first matching EventBus
 * event, or onTimeout when none came in time, never both. ManagerHook.tick runs runDue() right after EventBus.drain(),
 * so an event and its deadline in the same frame count as the event. Game thread only.
 */
public final class Scheduler {
   /** One piece of work; not java.lang.Runnable (no class of the hook implements it: GameThreadOnlyTest). */
   public interface Task {
      void run();
   }

   /** Which events of the awaited type end the wait; null takes the first one. */
   public interface Filter {
      boolean accept(EventBus.Event e);
   }

   private static final class Entry {
      final long at;
      final Task task;
      final int type;
      final Filter filter;
      final Task onTimeout;
      final boolean waits;
      boolean done;

      Entry(long at, Task task, int type, Filter filter, Task onTimeout, boolean waits) {
         this.at = at;
         this.task = task;
         this.type = type;
         this.filter = filter;
         this.onTimeout = onTimeout;
         this.waits = waits;
      }
   }

   private static final Vector entries = new Vector();
   /** Event types the scheduler already listens to (one listener for all of them). */
   private static final Hashtable listening = new Hashtable();
   private static final EventBus.Listener ON_EVENT = new EventBus.Listener() {
      public void on(EventBus.Event e) {
         Scheduler.onEvent(e);
      }
   };

   private Scheduler() {
   }

   /** Runs task once the clock reaches ms. @return a handle for cancel */
   public static Object at(long ms, Task task) {
      Entry e = new Entry(ms, task, 0, null, null, false);
      entries.addElement(e);
      return e;
   }

   public static Object after(long delayMs, Task task) {
      return at(Clock.now() + delayMs, task);
   }

   /**
    * Waits for the first event of this type that filter accepts: onEvent runs when it is drained, onTimeout once
    * timeoutMs passed without one. Either task may be null. @return a handle for cancel
    */
   public static Object await(int type, Filter filter, long timeoutMs, Task onEvent, Task onTimeout) {
      Integer k = new Integer(type);
      if (!listening.containsKey(k)) {
         listening.put(k, Boolean.TRUE);
         EventBus.listen(type, ON_EVENT);
      }

      Entry e = new Entry(Clock.now() + timeoutMs, onEvent, type, filter, onTimeout, true);
      entries.addElement(e);
      return e;
   }

   /** Drops a timer or a wait that has not run yet; nothing happens for one already run or cancelled. */
   public static void cancel(Object handle) {
      if (handle instanceof Entry) {
         ((Entry)handle).done = true;
         entries.removeElement(handle);
      }
   }

   /** Timers and waits not run yet. */
   public static int pending() {
      return entries.size();
   }

   /**
    * Runs every timer due by now and the timeout of every wait past its deadline, oldest first. Work they schedule
    * for now runs at the next call, not in this one. @return how many ran
    */
   public static int runDue() {
      if (entries.isEmpty()) {
         return 0;
      }

      long now = Clock.now();
      Vector due = new Vector();
      for (int i = 0; i < entries.size(); i++) {
         Entry e = (Entry)entries.elementAt(i);
         if (e.at <= now) {
            due.addElement(e);
         }
      }

      int ran = 0;
      for (int i = 0; i < due.size(); i++) {
         Entry e = (Entry)due.elementAt(i);
         if (!entries.removeElement(e)) {
            continue; // cancelled by a task that ran before it
         }

         e.done = true;
         run(e.waits ? e.onTimeout : e.task);
         ran++;
      }

      return ran;
   }

   private static void onEvent(EventBus.Event ev) {
      Vector hit = null;
      for (int i = 0; i < entries.size(); i++) {
         Entry e = (Entry)entries.elementAt(i);
         if (e.waits && !e.done && e.type == ev.type && accepts(e.filter, ev)) {
            if (hit == null) {
               hit = new Vector();
            }

            hit.addElement(e);
         }
      }

      for (int i = 0; hit != null && i < hit.size(); i++) {
         Entry e = (Entry)hit.elementAt(i);
         if (!entries.removeElement(e)) {
            continue; // cancelled by a task that ran before it
         }

         e.done = true;
         run(e.task);
      }
   }

   private static boolean accepts(Filter f, EventBus.Event ev) {
      try {
         return f == null || f.accept(ev);
      } catch (Throwable t) {
         return false;
      }
   }

   private static void run(Task t) {
      if (t == null) {
         return;
      }

      try {
         t.run();
      } catch (Throwable x) {
         // one task's bug must not stop the others or the tick
      }
   }
}
