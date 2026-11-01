package nro.hook.core;

import java.util.Hashtable;
import java.util.Vector;

/**
 * Server messages handed from the network thread to the game thread (FEATURES.md 4.1, E24). The lines that
 * tools/manager/apply_hooks.py inserts into Controller and Controller2 call post() once the stock code has read the
 * message; post only appends a record under a lock and never throws. ManagerHook.tick drains the queue at the top of
 * every frame, on the game thread, and calls the listeners of each type there, in the order the messages came.
 * Listeners and counts: game thread only. A server message's type is its Cmd id (-128..127); the hook's own events
 * are 1000 and up.
 */
public final class EventBus {
   /**
    * The map load step ended (Controller, "Loadmap thanh cong"): printed after a failed load too (back to the login
    * screen), so a listener checks the screen and Char.isLoadingMap; not yet "loaded OK" (P1.5).
    */
   public static final int MAP_READY = 1000;
   /** Our own pick the server confirmed (ManagerHook.onPick): a = template id, b = quantity, obj = Integer map id. */
   public static final int PICKED = 1001;
   /** The server's prompt for a use or drop (DropQueue.takePrompt): a = action type, b = where, obj = int[] {index, request}. */
   public static final int USE_PROMPT = 1002;
   /** A chat bubble of any char in the map (Char.addInfo through ManagerHook.onChat): obj = Object[] {Char, String}. */
   public static final int CHAT = 1003;
   /** A server notice shown in the info line: a = its Cmd id (SERVER_MESSAGE, SERVER_ALERT), obj = the text. */
   public static final int SERVER_TEXT = 1004;
   /**
    * Records kept at most: a game thread that stops ticking (a long map load) must not let a flood of MOB_HP grow
    * the queue without end. When full, the oldest record is dropped (the newest state wins) and counted (dropped).
    */
   public static final int CAP = 2048;

   /** One message: what and up to two numbers and one object from the stock code's locals. */
   public static final class Event {
      public final int type;
      public final int a;
      public final int b;
      public final Object obj;

      Event(int type, int a, int b, Object obj) {
         this.type = type;
         this.a = a;
         this.b = b;
         this.obj = obj;
      }
   }

   /** Called on the game thread for each drained event of the types it listens to. */
   public interface Listener {
      void on(Event e);
   }

   private static final Object LOCK = new Object();
   private static Vector queue = new Vector();
   /** The drained batch, emptied after its listeners ran; only drain touches it. */
   private static Vector spare = new Vector();
   private static int dropped;
   private static final Hashtable listeners = new Hashtable();
   /** Events drained so far by server message id (index id & 0xFF). */
   private static final int[] counts = new int[256];

   private EventBus() {
   }

   /** Any thread: queue one event. Only appends; never calls a listener, never throws. */
   public static void post(int type, int a, int b, Object obj) {
      try {
         Event e = new Event(type, a, b, obj);
         synchronized (LOCK) {
            if (queue.size() >= CAP) {
               queue.removeElementAt(0);
               dropped++;
            }

            queue.addElement(e);
         }
      } catch (Throwable t) {
         // the network thread must never fail because of the hook
      }
   }

   /** Game thread: l is called for every drained event of this type; the same listener is added once only. */
   public static void listen(int type, Listener l) {
      Integer k = new Integer(type);
      Vector v = (Vector)listeners.get(k);
      if (v == null) {
         v = new Vector();
         listeners.put(k, v);
      }

      if (!v.contains(l)) {
         v.addElement(l);
      }
   }

   public static void unlisten(int type, Listener l) {
      Vector v = (Vector)listeners.get(new Integer(type));
      if (v != null) {
         v.removeElement(l);
      }
   }

   /**
    * Game thread: takes every event queued so far and calls their listeners, oldest first. An event posted while the
    * listeners run (from any thread) waits for the next drain. A listener that throws loses that event only.
    * @return the number of events drained
    */
   public static int drain() {
      Vector batch;
      synchronized (LOCK) {
         if (queue.isEmpty()) {
            return 0;
         }

         batch = queue;
         queue = spare;
         spare = batch;
      }

      int n = batch.size();
      try {
         for (int i = 0; i < n; i++) {
            Event e = (Event)batch.elementAt(i);
            if (e.type >= -128 && e.type <= 127) {
               counts[e.type & 0xFF]++;
            }

            Vector v = (Vector)listeners.get(new Integer(e.type));
            for (int j = 0; v != null && j < v.size(); j++) {
               try {
                  ((Listener)v.elementAt(j)).on(e);
               } catch (Throwable t) {
                  // one listener's bug must not stop the others or the tick
               }
            }
         }
      } finally {
         batch.removeAllElements(); // never handed out again: it becomes the queue at the next drain
      }

      return n;
   }

   /** Game thread: how many events of this server message id were drained so far. */
   public static int count(int cmd) {
      return counts[cmd & 0xFF];
   }

   /** Events dropped because the queue was full (CAP). */
   public static int dropped() {
      synchronized (LOCK) {
         return dropped;
      }
   }

   /** Events waiting for the next drain. */
   public static int pending() {
      synchronized (LOCK) {
         return queue.size();
      }
   }
}
