package nro.hook.item;

import java.util.Hashtable;
import java.util.Random;

import nro.GameCanvas;
import nro.hook.core.TripLock;
import nro.hook.core.Values;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.model.Item;
import nro.model.ItemObject;
import nro.net.Service;
import nro.ui.Dialog;

/**
 * Drops listed junk when the bag is full (features/items.md F26 + bag-full policy), one item at a time with the
 * stock two-step confirmation: useItem(1) -> the server's prompt -> YES on that same slot only. Never in maps
 * 21-23, never a protected item (ItemGuard). The mod's version auto-confirms every prompt and sleeps in AutoThread.
 * Game thread only.
 */
public final class DropQueue {
   private static final Random RANDOM = new Random();

   private static boolean enabled;
   private static int[] ids = new int[0];
   private static int freeTrigger;
   private static int maxPerSession = 50;
   private static int dropped;

   private static int pendingIndex = -1;
   private static int pendingTemplate = -1;
   private static long sentAt;
   private static long confirmDelay;
   private static boolean confirmed;
   private static long nextAt;
   private static String state = "";

   private DropQueue() {
   }

   private static void setEnabled(boolean on) {
      enabled = on;
      TaiptMod.filterItemEnabled = false;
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

         Dialog d = GameCanvas.currentDialog;
         if (!confirmed && d != null && d.left != null && d.left.idAction == 2004 && d.left.p instanceof ItemObject
            && ((ItemObject)d.left.p).id == pendingIndex && now - sentAt >= confirmDelay) {
            d.left.performAction(); // YES for the slot we asked about, nothing else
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
      if (now < nextAt || TripLock.busy() || TaiptMod.isMeDead() || map >= 21 && map <= 23
         || Item.getEmptyBagSlotCount() > freeTrigger) {
         return;
      }

      if (dropped >= maxPerSession) {
         state = "need:đã vứt " + dropped + " món (giới hạn phiên)";
         return;
      }

      for (int i = me.arrItemBag.length - 1; i >= 0; i--) {
         Item it = me.arrItemBag[i];
         if (it != null && it.template != null && listed(it.template.id) && !ItemGuard.isProtected(it, true)) {
            pendingIndex = i;
            pendingTemplate = it.template.id;
            confirmed = false;
            sentAt = now;
            confirmDelay = 400L + RANDOM.nextInt(500);
            Service.gI().useItem((byte)1, (byte)1, (byte)i, (short)-1);
            state = "vứt ô " + i;
            return;
         }
      }

      state = "";
   }

   private static boolean listed(int templateId) {
      for (int i = 0; i < ids.length; i++) {
         if (ids[i] == templateId) return true;
      }

      return false;
   }

   public static final String[] KEYS = {"dropids", "dropfree", "dropmax", "drop"};

   public static String get(String key) {
      if (key.equals("drop")) return Values.bool(enabled);
      if (key.equals("dropids")) return Values.ids(ids);
      if (key.equals("dropfree")) return String.valueOf(freeTrigger);
      return String.valueOf(maxPerSession);
   }

   public static String set(String key, String value) {
      if (key.equals("drop")) {
         setEnabled(Values.on(value));
      } else if (key.equals("dropids")) {
         ids = Values.parseIds(value);
      } else if (key.equals("dropfree")) {
         freeTrigger = Math.max(0, Integer.parseInt(value));
      } else {
         maxPerSession = Math.max(0, Integer.parseInt(value));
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
