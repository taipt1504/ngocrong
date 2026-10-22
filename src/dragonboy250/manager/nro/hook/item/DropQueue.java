package nro.hook.item;

import java.util.Random;

import nro.Char;
import nro.Dialog;
import nro.GameCanvas;
import nro.HeroMod;
import nro.Item;
import nro.ItemObject;
import nro.Service;
import nro.TileMap;
import nro.hook.core.TripLock;

/**
 * Drops listed junk when the bag is full (features/items.md F26 + bag-full policy), one item at a time with the
 * stock two-step confirmation: useItem(1) -> the server's prompt -> YES on that same slot only. Never in maps
 * 21-23, never a protected item (ItemGuard). The mod's version auto-confirms every prompt and sleeps in AutoThread.
 * Game thread only.
 */
public final class DropQueue {
   private static final Random RANDOM = new Random();

   public static boolean enabled;
   public static int[] ids = new int[0];
   public static int freeTrigger;
   public static int maxPerSession = 50;
   public static int dropped;

   private static int pendingIndex = -1;
   private static int pendingTemplate = -1;
   private static long sentAt;
   private static long confirmDelay;
   private static boolean confirmed;
   private static long nextAt;
   private static String state = "";

   private DropQueue() {
   }

   public static void setEnabled(boolean on) {
      enabled = on;
      HeroMod.filterItemEnabled = false;
      pendingIndex = -1;
   }

   public static String state() {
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
      if (now < nextAt || TripLock.busy() || HeroMod.isMeDead() || map >= 21 && map <= 23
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
}
