package nro.hook.supply;

import java.util.Hashtable;

import nro.hook.core.Body;
import nro.hook.core.Values;
import nro.hook.item.ItemCore;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.model.Item;
import nro.model.ItemTime;

/**
 * TDLT (item 521, "Tự động luyện tập") for the Control Manager (features/pet-beans-tdlt.md F46), within game
 * mechanics: when the effect (icon 4387) is absent and the bag has 521, use one, then wait for the icon. Never used
 * while active (using it again switches it off). Buying at Santa was removed (enhance-plan.md 1). Replaces the mod's
 * AutoTDLT. Game thread only.
 */
public final class TdltKeeper {
   private static final short ITEM = 521;
   private static final int ICON = 4387;
   private static final long USE_WAIT_MS = 10000L;

   private static boolean use;

   static long usedAt = -1L;
   static int useMisses;
   private static String state = "";

   private TdltKeeper() {
   }

   private static boolean active() {
      return ItemTime.getItemById(ICON) != null;
   }

   public static void tick() {
      if (!use) {
         return;
      }

      long now = System.currentTimeMillis();
      if (Body.busyAt(Body.TRIP) || TaiptMod.isMeDead() || Char.isLoadingMap) {
         return;
      }

      ItemTime t = ItemTime.getItemById(ICON);
      int stock = count();
      if (useDue(t != null, stock, useMisses)) {
         if (usedAt < 0L || now - usedAt > USE_WAIT_MS) {
            if (!ItemCore.free(ItemCore.TDLT, now)) {
               ItemCore.want(ItemCore.TDLT, now); // first in line for the item clock
               return;
            }

            if (usedAt >= 0L) {
               useMisses++;
            }

            ItemCore.use(ItemCore.TDLT, ITEM);
            usedAt = now;
            state = "dùng TDLT";
         }

         return;
      }

      if (t != null) {
         usedAt = -1L;
         useMisses = 0;
         state = "active:" + Math.max(0, t.coutTime / 60) + " phút";
      } else if (useMisses >= 3) {
         state = "need:server không nhận TDLT";
      }
   }

   /** TDLT: its effect is off, a 521 is in the bag, and the server took one of the last 3 uses. Pure. */
   static boolean useDue(boolean active, int stock, int misses) {
      return !active && stock > 0 && misses < 3;
   }

   private static int count() {
      Item[] bag = Char.myCharz().arrItemBag;
      int n = 0;
      if (bag == null) return 0;
      for (int i = 0; i < bag.length; i++) {
         if (bag[i] != null && bag[i].template != null && bag[i].template.id == ITEM) {
            n += Math.max(1, bag[i].quantity);
         }
      }

      return n;
   }

   public static final String[] KEYS = {"tdlt"};

   public static String get(String key) {
      return Values.bool(use);
   }

   public static String set(String key, String value) {
      use = Values.on(value);
      useMisses = 0; // applied again or switched on: three more tries (FEATURES.md X23); usedAt stays, so a use
      // still waiting for its icon is not sent twice (a second 521 switches TDLT off)
      return "ok";
   }

   public static void report(Hashtable h) {
      h.put("tdlt.on", active() ? "1" : "0");
      if (use) {
         h.put("buff.tdlt", state);
      }
   }
}
