package nro.hook.item;

import java.util.Hashtable;
import java.util.Random;
import java.util.Vector;

import nro.hook.core.Pace;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.mod.auto.AutoUseBuffItems;
import nro.model.Char;
import nro.model.Item;
import nro.model.ItemTemplate;
import nro.model.ItemTemplates;
import nro.model.ItemTime;

/**
 * "Item dùng tự động" of Auto item (docs/control-manager/enhance-plan.md 1): any item the player chose, each with its
 * buffer in seconds ("itemuse" = "id:buf,id:buf"). A timed item is used once its effect has ended plus the buffer and
 * 0-3 s (BuffTimer); its effect is the game's ItemTime icon, which is the item's template icon. Two items work their
 * own way, as the mod did: Viên Capsule kì bí (380) is opened while there is one, Nho (211, 212) is eaten when the
 * stamina is low. The detector (379) is only used in the Tương lai maps. Game thread only.
 */
public final class BuffScheduler {
   /** Spacing between two different buff items used back to back. */
   private static final long SPACING_MS = 1500L;
   /** Tương lai maps, where the Máy dò (379) makes mobs drop Viên Capsule kì bí (private-server source, features/items.md). */
   private static final int[] FUTURE_MAPS = {92, 93, 94, 96, 97, 98, 99, 100};
   private static final int CAPSULE = 380;
   /** One Viên Capsule kì bí at most this often: the pace of the mod's AutoThread, now on the game thread. */
   static final long CAPSULE_MS = 300L;
   private static final Pace capsulePace = new Pace(CAPSULE_MS);
   private static final int DETECTOR = 379;

   public static final String[] KEYS = {"itemuse"};
   /** Items whose effect icon is known to be their template icon (features/items.md): retried up to 3 times. */
   private static final int[] KNOWN = {379, 381, 382, 383, 384, 385, 764};
   /**
    * Never used from the list, whatever the manager sends: they change the pet, its skills or name, toggle fusion,
    * open the capsule map list, or belong to TDLT / Auto up đệ.
    */
   private static final int[] NEVER = {193, 194, 400, 401, 402, 403, 404, 454, 521, 759, 921, 1628, 1884, 1890};

   /** BuffTimer per chosen timed item, in the player's order; a timer is kept across sets while its item stays. */
   private static final Vector timers = new Vector();
   private static String value = "";
   private static boolean openCapsules;
   private static final Random RANDOM = new Random();
   private static long lastUseAt;

   private BuffScheduler() {
   }

   /** Called every game tick while in game. */
   public static void tick() {
      long now = System.currentTimeMillis();
      for (int i = 0; i < timers.size(); i++) {
         BuffTimer t = (BuffTimer)timers.elementAt(i);
         ItemTemplate tpl = ItemTemplates.get((short)t.itemId);
         ItemTime it = tpl != null ? ItemTime.getItemById(tpl.iconID) : null;
         int bag = Item.findBagIndexByTemplateId((short)t.itemId);
         if (t.step(now, it != null ? Math.max(0, it.coutTime) : -1, bag >= 0, blocked(t.itemId),
            now - lastUseAt >= SPACING_MS, RANDOM.nextDouble())) {
            AutoUseBuffItems.useItemAtIndex(bag);
            lastUseAt = now;
         }
      }

      if (openCapsules && !TaiptMod.isMeDead()) {
         int bag = Item.findBagIndexByTemplateId((short)CAPSULE);
         if (bag != -1 && capsuleDue(now)) {
            AutoUseBuffItems.useItemAtIndex(bag);
         }
      }
   }

   /** Whether to open the next Viên Capsule kì bí (one is in the bag): chosen, and CAPSULE_MS since the last one. */
   static boolean capsuleDue(long now) {
      return openCapsules && capsulePace.due(now);
   }

   private static String blocked(int itemId) {
      if (TaiptMod.isMeDead()) {
         return "chết";
      }

      if (Char.isLoadingMap) {
         return "đang tải map";
      }

      if (itemId == DETECTOR && !isFutureMap(TileMap.mapID)) {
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

   public static String get(String key) {
      return value;
   }

   public static String set(String key, String v) {
      Vector next = new Vector();
      boolean capsule = false;
      boolean grapes = false;
      int from = 0;
      while (from < v.length()) {
         int comma = v.indexOf(',', from);
         String part = (comma < 0 ? v.substring(from) : v.substring(from, comma)).trim();
         from = comma < 0 ? v.length() : comma + 1;
         int colon = part.indexOf(':');
         try {
            int id = Integer.parseInt((colon < 0 ? part : part.substring(0, colon)).trim());
            int buf = colon < 0 ? 5 : Integer.parseInt(part.substring(colon + 1).trim());
            if (id == CAPSULE) {
               capsule = true;
            } else if (id == 211 || id == 212) {
               grapes = true;
            } else if (!in(NEVER, id)) {
               BuffTimer t = find(id);
               if (t == null) t = new BuffTimer(id);
               t.maxMisses = in(KNOWN, id) ? 3 : 1;
               t.bufferMs = Math.max(0, Math.min(3600, buf)) * 1000L;
               next.addElement(t);
            }
         } catch (NumberFormatException e) {
            // a malformed part is skipped
         }
      }

      timers.removeAllElements();
      for (int i = 0; i < next.size(); i++) timers.addElement(next.elementAt(i));
      openCapsules = capsule;
      AutoUseBuffItems.isAutoNho = grapes;
      value = v;
      return "ok";
   }

   private static boolean in(int[] a, int id) {
      for (int i = 0; i < a.length; i++) {
         if (a[i] == id) return true;
      }

      return false;
   }

   private static BuffTimer find(int id) {
      for (int i = 0; i < timers.size(); i++) {
         BuffTimer t = (BuffTimer)timers.elementAt(i);
         if (t.itemId == id) return t;
      }

      return null;
   }

   public static void report(Hashtable h) {
      for (int i = 0; i < timers.size(); i++) {
         BuffTimer t = (BuffTimer)timers.elementAt(i);
         if (t.status().length() > 0) {
            h.put("buff." + t.itemId, t.status());
         }
      }
   }
}
