package nro.hook.item;

import java.util.Hashtable;
import java.util.Random;

import nro.hook.core.Values;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.mod.auto.AutoUseBuffItems;
import nro.model.Char;
import nro.model.Item;
import nro.model.ItemTime;

/**
 * Uses timed buff items for the Control Manager (MODS.md 4.4), replacing the mod's AutoUseBuffItems flags for the
 * keys the manager manages: the mod re-uses as soon as the icon is gone, polled by game tick; this waits for the effect
 * to end, adds the buffer and 0-3 s, and checks by wall clock. Game thread only.
 */
public final class BuffScheduler {
   /** Spacing between two different buff items used back to back. */
   private static final long SPACING_MS = 1500L;
   /** Tương lai maps, where the Máy dò (379) makes mobs drop Viên Capsule kì bí (private-server source, features/items.md). */
   private static final int[] FUTURE_MAPS = {92, 93, 94, 96, 97, 98, 99, 100};

   public static final String[] KEYS = {"acn", "abh", "abk", "agx", "aad", "akt", "amd"};
   private static final short[] ITEMS = {381, 382, 383, 384, 385, 764, 379};
   private static final int[] ICONS = {2754, 2755, 2756, 2757, 2760, 7149, 2758};

   private static final BuffTimer[] TIMERS = new BuffTimer[KEYS.length];
   private static final boolean[] ENABLED = new boolean[KEYS.length];
   private static final Random RANDOM = new Random();
   private static long lastUseAt;

   static {
      for (int i = 0; i < KEYS.length; i++) {
         TIMERS[i] = new BuffTimer(ITEMS[i]);
      }
   }

   private BuffScheduler() {
   }

   private static int index(String key) {
      for (int i = 0; i < KEYS.length; i++) {
         if (KEYS[i].equals(key)) {
            return i;
         }
      }

      return -1;
   }

   private static void setEnabled(int i, boolean on) {
      if (ENABLED[i] != on) {
         TIMERS[i].reset();
      }

      ENABLED[i] = on;
      modFlag(i, false); // the scheduler is the only user of this item while the manager manages it
   }

   private static boolean isEnabled(int i) {
      return ENABLED[i];
   }

   private static void setBufferSec(int i, int sec) {
      TIMERS[i].bufferMs = Math.max(0, sec) * 1000L;
   }

   private static int bufferSec(int i) {
      return (int)(TIMERS[i].bufferMs / 1000L);
   }

   private static String status(int i) {
      return ENABLED[i] ? TIMERS[i].status() : "";
   }

   /** Called every game tick while in game. */
   public static void tick() {
      long now = System.currentTimeMillis();
      for (int i = 0; i < KEYS.length; i++) {
         if (!ENABLED[i]) {
            continue;
         }

         ItemTime t = ItemTime.getItemById(ICONS[i]);
         int bag = Item.findBagIndexByTemplateId(ITEMS[i]);
         if (TIMERS[i].step(now, t != null ? Math.max(0, t.coutTime) : -1, bag >= 0, blocked(i), now - lastUseAt >= SPACING_MS,
            RANDOM.nextDouble())) {
            AutoUseBuffItems.useItemAtIndex(bag);
            lastUseAt = now;
         }
      }
   }

   private static String blocked(int i) {
      if (TaiptMod.isMeDead()) {
         return "chết";
      }

      if (Char.isLoadingMap) {
         return "đang tải map";
      }

      if (ITEMS[i] == 379 && !isFutureMap(TileMap.mapID)) {
         return "không phải map Tương lai";
      }

      return "";
   }

   private static boolean isFutureMap(int mapId) {
      for (int i = 0; i < FUTURE_MAPS.length; i++) {
         if (FUTURE_MAPS[i] == mapId) {
            return true;
         }
      }

      return false;
   }

   private static void modFlag(int i, boolean v) {
      switch (i) {
         case 0: AutoUseBuffItems.isAutoCuongNo = v; break;
         case 1: AutoUseBuffItems.isAutoBoHuyet = v; break;
         case 2: AutoUseBuffItems.isAutoBoKhi = v; break;
         case 3: AutoUseBuffItems.isAutoGiapXen = v; break;
         case 4: AutoUseBuffItems.isAutoAnDanh = v; break;
         case 5: AutoUseBuffItems.isAutoKhauTrang = v; break;
         default: AutoUseBuffItems.isAutoMayDo = v; break;
      }
   }

   /** A buff key, or a buff key + ".buf" (its buffer in seconds). */
   public static String get(String key) {
      if (key.endsWith(".buf")) {
         return String.valueOf(bufferSec(index(key.substring(0, key.length() - 4))));
      }

      return Values.bool(isEnabled(index(key)));
   }

   public static String set(String key, String value) {
      if (key.endsWith(".buf")) {
         setBufferSec(index(key.substring(0, key.length() - 4)), Integer.parseInt(value));
      } else {
         setEnabled(index(key), Values.on(value));
      }

      return "ok";
   }

   public static void report(Hashtable h) {
      for (int i = 0; i < KEYS.length; i++) {
         String st = status(i);
         if (st.length() > 0) {
            h.put("buff." + KEYS[i], st);
         }
      }
   }
}
