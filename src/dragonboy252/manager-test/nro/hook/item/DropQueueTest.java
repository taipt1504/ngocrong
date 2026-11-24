package nro.hook.item;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import nro.hook.core.EventBus;
import org.junit.Test;

public class DropQueueTest {
   @Test
   public void aPromptNotForOurOwnDropShowsAsUsual() {
      DropQueue.set("drop", "0");
      assertFalse(DropQueue.takePrompt(1, 1, 3)); // off
      DropQueue.set("drop", "1");
      assertFalse(DropQueue.takePrompt(1, 1, 3)); // on, but no drop of ours waiting: the player's own drop
      DropQueue.set("drop", "0");
   }

   /** E24: the network thread decides only whether the prompt shows; the game thread keeps it from the EventBus. */
   @Test
   public void ourPromptIsTakenOnceAndKeptOnlyOnTheGameThread() throws Exception {
      final List<EventBus.Event> seen = new ArrayList<EventBus.Event>();
      EventBus.Listener l = new EventBus.Listener() {
         public void on(EventBus.Event e) {
            seen.add(e);
         }
      };
      EventBus.listen(EventBus.USE_PROMPT, l);
      try {
         EventBus.drain();
         DropQueue.set("drop", "1");
         set("request", 7);
         set("pendingIndex", 3); // tick asked to drop slot 3
         final boolean[] taken = new boolean[2];
         Thread net = new Thread(new Runnable() {
            public void run() {
               taken[0] = DropQueue.takePrompt(0, 1, 3);
               taken[1] = DropQueue.takePrompt(0, 1, 3); // a second prompt for the same request shows
            }
         });
         net.start();
         net.join();
         assertTrue(taken[0]);
         assertFalse(taken[1]);
         assertFalse("nothing kept before the game thread drains", (Boolean)get("prompted"));
         EventBus.drain();
         assertEquals(1, seen.size());
         EventBus.Event e = seen.get(0);
         int[] o = (int[])e.obj;
         assertEquals(3, o[0]);
         assertEquals(7, o[1]);
         DropQueue.onPrompt(e.a, e.b, o[0], o[1] - 1); // an older request's prompt: not ours any more
         assertFalse((Boolean)get("prompted"));
         DropQueue.onPrompt(e.a, e.b, o[0], o[1]);
         assertTrue((Boolean)get("prompted"));
         assertEquals(1, get("promptWhere"));
      } finally {
         EventBus.unlisten(EventBus.USE_PROMPT, l);
         set("prompted", false);
         DropQueue.set("drop", "0");
      }
   }

   private static Field field(String name) throws Exception {
      Field f = DropQueue.class.getDeclaredField(name);
      f.setAccessible(true);
      return f;
   }

   private static Object get(String name) throws Exception {
      return field(name).get(null);
   }

   private static void set(String name, Object v) throws Exception {
      field(name).set(null, v);
   }

   /** MOD DP 250's dropids: "ID" drops every one, "ID-N" only those expiring in under N days (option 93). */
   @Test
   public void idDashNDropsOnlyItemsExpiringSooner() {
      int[][] r = DropQueue.parseRules("225, 226-7, x, 9");
      org.junit.Assert.assertArrayEquals(new int[] {225, 226, 9}, r[0]);
      org.junit.Assert.assertArrayEquals(new int[] {0, 7, 0}, r[1]);
      org.junit.Assert.assertTrue(DropQueue.dropNow(r[0], r[1], 225, -1));
      org.junit.Assert.assertTrue(DropQueue.dropNow(r[0], r[1], 226, 6));
      org.junit.Assert.assertFalse("7 days left: kept", DropQueue.dropNow(r[0], r[1], 226, 7));
      org.junit.Assert.assertFalse("no expiry: kept", DropQueue.dropNow(r[0], r[1], 226, -1));
      org.junit.Assert.assertFalse(DropQueue.dropNow(r[0], r[1], 1, -1));
   }

   /** Set activation (option type 9) and "$[n]" skill lines (type 10) are never dropped. */
   @Test
   public void setActivationAndSkillLinesAreProtected() {
      org.junit.Assert.assertTrue(ItemGuard.activation(9));
      org.junit.Assert.assertTrue(ItemGuard.activation(10));
      org.junit.Assert.assertFalse(ItemGuard.activation(0));
   }
}
