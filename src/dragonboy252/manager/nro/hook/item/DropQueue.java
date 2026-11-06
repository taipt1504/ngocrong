package nro.hook.item;

import java.util.Hashtable;
import java.util.Random;

import nro.hook.core.Body;
import nro.hook.core.EventBus;
import nro.hook.core.Values;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.model.Item;
import nro.net.Service;

/**
 * Drops listed items as soon as they are in the bag ("Item auto bỏ trong hành trang", enhance-plan.md), one at a time with the
 * stock two-step confirmation: useItem(1) -> the server's prompt -> the YES packet for that same slot only. The prompt
 * for our own request never shows (takePrompt); any other prompt shows as usual. Never in maps 21-23, never a
 * protected item (ItemGuard). The mod's version auto-confirms every prompt and sleeps in AutoThread.
 * Game thread only, but for takePrompt: the network thread decides there whether the prompt shows and hands the rest
 * to the game thread through the EventBus (USE_PROMPT, onPrompt).
 */
public final class DropQueue {
   private static final Random RANDOM = new Random();

   private static boolean enabled;
   private static int[] ids = new int[0];
   private static int dropped;

   private static volatile int pendingIndex = -1; // read by takePrompt on the network thread
   /** Bumped at each drop we ask for, read by takePrompt: a prompt is taken once per request. */
   private static volatile int request;
   /** Network thread only: the request whose prompt takePrompt already took. */
   private static int takenRequest = -1;
   private static int pendingTemplate = -1;
   private static long sentAt;
   private static long confirmDelay;
   private static boolean confirmed;
   /** The server's prompt for pendingIndex arrived (not shown): its action type and where, as the stock YES sends them. */
   private static boolean prompted;
   private static int promptType;
   private static int promptWhere;
   private static long nextAt;
   private static String state = "";
   /** The server's last notice while a drop is pending (its reason when it refuses), "" none. */
   private static String refusal = "";
   private static boolean wired;

   private DropQueue() {
   }

   private static void setEnabled(boolean on) {
      enabled = on;
      pendingIndex = -1;
   }

   private static String state() {
      return enabled ? state : "";
   }

   public static void tick() {
      if (!enabled) {
         return;
      }

      if (!wired) {
         wired = true;
         EventBus.listen(EventBus.SERVER_TEXT, new EventBus.Listener() {
            public void on(EventBus.Event e) {
               if (pendingIndex >= 0 && e.obj instanceof String) refusal = (String)e.obj;
            }
         });
      }

      long now = System.currentTimeMillis();
      Char me = Char.myCharz();
      if (pendingIndex >= 0) {
         Item it = me.arrItemBag[pendingIndex];
         if (it == null || it.template.id != pendingTemplate) {
            dropped++;
            pendingIndex = -1;
            nextAt = now + 500L + RANDOM.nextInt(700);
            return;
         }

         if (prompted && !confirmed && now - sentAt >= confirmDelay) {
            // what the prompt's YES (Panel action 2004) sends, for the slot we asked about only
            Service.gI().useItem((byte)(promptType == 0 ? 3 : 2), (byte)promptWhere, (byte)pendingIndex, (short)-1);
            confirmed = true;
         }

         if (now - sentAt > 4000L) {
            state = "need:server không cho vứt " + pendingTemplate + (refusal.length() > 0 ? " (" + refusal + ")" : "")
               + (prompted ? "" : ", không có câu hỏi xác nhận");
            System.out.println("[drop] " + now + " " + state);
            pendingIndex = -1;
            nextAt = now + 10000L;
         }

         return;
      }

      int map = TileMap.mapID;
      if (now < nextAt || Body.busyAt(Body.TRIP) || TaiptMod.isMeDead() || map >= 21 && map <= 23) {
         return;
      }

      for (int i = me.arrItemBag.length - 1; i >= 0; i--) {
         Item it = me.arrItemBag[i];
         if (it != null && it.template != null && listed(it.template.id) && !ItemGuard.isProtected(it, true)) {
            request++;
            pendingIndex = i;
            pendingTemplate = it.template.id;
            confirmed = false;
            prompted = false;
            sentAt = now;
            refusal = "";
            confirmDelay = 400L + RANDOM.nextInt(500);
            Service.gI().useItem((byte)1, (byte)1, (byte)i, (short)-1);
            state = "vứt ô " + i;
            return;
         }
      }

      state = "";
   }

   /**
    * The server's drop prompt (USE_ITEM) arrived: true when it is for the item we asked to drop, then it is confirmed
    * by tick without showing; false lets the stock dialog show it. Network thread (Controller): it only decides and
    * posts USE_PROMPT; onPrompt keeps the prompt on the game thread before tick runs.
    */
   public static boolean takePrompt(int type, int where, int index) {
      int req = request;
      if (!enabled || pendingIndex < 0 || index != pendingIndex || takenRequest == req) {
         return false;
      }

      takenRequest = req;
      EventBus.post(EventBus.USE_PROMPT, type, where, new int[] {index, req});
      return true;
   }

   /** Game thread (EventBus USE_PROMPT): the prompt takePrompt took, kept for tick's YES if still for our drop. */
   public static void onPrompt(int type, int where, int index, int req) {
      if (!enabled || req != request || index != pendingIndex || prompted) {
         return;
      }

      promptType = type;
      promptWhere = where;
      prompted = true;
   }

   private static boolean listed(int templateId) {
      for (int i = 0; i < ids.length; i++) {
         if (ids[i] == templateId) return true;
      }

      return false;
   }

   public static final String[] KEYS = {"dropids", "drop"};

   public static String get(String key) {
      if (key.equals("drop")) return Values.bool(enabled);
      return Values.ids(ids);
   }

   public static String set(String key, String value) {
      if (key.equals("drop")) {
         setEnabled(Values.on(value));
      } else {
         ids = Values.parseIds(value);
      }

      return "ok";
   }

   public static void report(Hashtable h) {
      if (enabled) {
         h.put("spend.drop", String.valueOf(dropped));
         h.put("buff.drop", state());
      }
   }
}
