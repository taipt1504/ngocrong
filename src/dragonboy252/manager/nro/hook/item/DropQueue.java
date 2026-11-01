package nro.hook.item;

import java.util.Hashtable;
import java.util.Random;

import nro.hook.core.TripLock;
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
 * Game thread only.
 */
public final class DropQueue {
   private static final Random RANDOM = new Random();

   private static boolean enabled;
   private static int[] ids = new int[0];
   private static int dropped;

   private static volatile int pendingIndex = -1; // read by takePrompt on the network thread
   private static int pendingTemplate = -1;
   private static long sentAt;
   private static long confirmDelay;
   private static boolean confirmed;
   /** The server's prompt for pendingIndex arrived (not shown): its action type and where, as the stock YES sends them. */
   private static volatile boolean prompted; // set last by takePrompt (network thread), after type and where
   private static int promptType;
   private static int promptWhere;
   private static long nextAt;
   private static String state = "";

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
            state = "need:server không cho vứt " + pendingTemplate;
            pendingIndex = -1;
            nextAt = now + 10000L;
         }

         return;
      }

      int map = TileMap.mapID;
      if (now < nextAt || TripLock.busy() || TaiptMod.isMeDead() || map >= 21 && map <= 23) {
         return;
      }

      for (int i = me.arrItemBag.length - 1; i >= 0; i--) {
         Item it = me.arrItemBag[i];
         if (it != null && it.template != null && listed(it.template.id) && !ItemGuard.isProtected(it, true)) {
            pendingIndex = i;
            pendingTemplate = it.template.id;
            confirmed = false;
            prompted = false;
            sentAt = now;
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
    * by tick without showing; false lets the stock dialog show it. Network thread (Controller).
    */
   public static boolean takePrompt(int type, int where, int index) {
      if (!enabled || pendingIndex < 0 || index != pendingIndex || prompted) {
         return false;
      }

      promptType = type;
      promptWhere = where;
      prompted = true;
      return true;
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
