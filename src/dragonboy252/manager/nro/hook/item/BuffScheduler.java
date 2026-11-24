package nro.hook.item;

import java.util.Hashtable;
import java.util.Random;
import java.util.Vector;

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
 * buffer in ms ("itemusems" = "id:buf,id:buf"). A timed item is used once its effect has ended plus the buffer and
 * 0-3 s (BuffTimer); its effect is the game's ItemTime icon, which is the item's template icon. Two items work their
 * own way: Viên Capsule kì bí (380) is opened one at a time while there is one, Nho (211, 212) is eaten when the
 * stamina is low. The detector (379) is only used in the Tương lai maps. Game thread only.
 */
public final class BuffScheduler {
   /** Tương lai maps, where the Máy dò (379) makes mobs drop Viên Capsule kì bí (private-server source, features/items.md). */
   private static final int[] FUTURE_MAPS = {92, 93, 94, 96, 97, 98, 99, 100};
   private static final int CAPSULE = 380;
   /**
    * Viên Capsule kì bí (FEATURES.md X22): one open, then the server's reply (the count of 380 in the bag changes),
    * then the next one CAPSULE_MS + 0..CAPSULE_RANDOM_MS later, like a player tapping on (30-40 a minute, not the
    * mod's 300 ms). No reply within CAPSULE_REPLY_MS counts as one, so a lost reply does not stop it for good.
    */
   static final long CAPSULE_MS = 1000L;
   static final long CAPSULE_RANDOM_MS = 1000L;
   static final long CAPSULE_REPLY_MS = 5000L;
   /** When the last capsule open went out (-1 when not waiting for its reply), the 380 count then, the next open. */
   private static long capsuleSentAt = -1L;
   private static int capsuleCountAtSend;
   private static long capsuleNextAt;
   private static final int DETECTOR = 379;

   public static final String[] KEYS = {"itemusems"};
   /** Items whose effect icon is known to be their template icon (features/items.md): retried up to 3 times. */
   private static final int[] KNOWN = {379, 381, 382, 383, 384, 385, 764, 1150, 1151, 1152, 1153, 1154, 1517, 1518};
   /**
    * Items that give one effect between them, as MOD DP 250 (AutoItem.che): while one of a group shows its icon, no
    * other of the group is used. The plain and "2" versions (Cuồng nộ, Bổ huyết, Bổ khí, Giáp Xên, Ẩn danh, Sát thương
    * chuẩn) and the five foods 663-667. DP forgot Bổ khí (383/1151) and used it every second; here it is grouped too.
    */
   static final int[][] GROUPS = {{381, 1150}, {382, 1152}, {383, 1151}, {384, 1153}, {385, 1154}, {1517, 1518},
      {663, 664, 665, 666, 667}};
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

   private BuffScheduler() {
   }

   /** Called every game tick while in game. Every use goes through ItemCore's one clock (FEATURES.md 4.6). */
   public static void tick() {
      long now = System.currentTimeMillis();
      for (int i = 0; i < timers.size(); i++) {
         BuffTimer t = (BuffTimer)timers.elementAt(i);
         int bag = Item.findBagIndexByTemplateId((short)t.itemId);
         if (t.step(now, groupRemaining(t.itemId), bag >= 0, blocked(t.itemId),
            ItemCore.free(ItemCore.BUFF, now), RANDOM.nextDouble())) {
            ItemCore.use(ItemCore.BUFF, t.itemId);
         } else if (t.waitsForSlot()) {
            ItemCore.want(ItemCore.BUFF, now);
         }
      }

      if (openCapsules && !TaiptMod.isMeDead() && !Char.isLoadingMap && ItemCore.free(ItemCore.CAPSULE, now)) {
         int bag = Item.findBagIndexByTemplateId((short)CAPSULE);
         int count = bag != -1 ? Math.max(1, Char.myCharz().arrItemBag[bag].quantity) : 0;
         if (capsuleDue(now, count, Item.getEmptyBagSlotCount() == 0, RANDOM.nextDouble())) {
            ItemCore.use(ItemCore.CAPSULE, CAPSULE);
         }
      }
   }

   /** Effect seconds left of this item or of any item of its group (GROUPS), -1 when no icon of them shows. */
   private static int groupRemaining(int itemId) {
      int[] group = group(itemId);
      int best = -1;
      for (int i = 0; i < group.length; i++) {
         ItemTemplate tpl = ItemTemplates.get((short)group[i]);
         ItemTime it = tpl != null ? ItemTime.getItemById(tpl.iconID) : null;
         if (it != null) {
            best = Math.max(best, Math.max(0, it.coutTime));
         }
      }

      return best;
   }

   /** Whether this item's effect (or its group's) shows now. */
   public static boolean effectOn(int itemId) {
      return groupRemaining(itemId) >= 0;
   }

   /** The items sharing this item's effect, itself included. Pure. */
   static int[] group(int itemId) {
      for (int g = 0; g < GROUPS.length; g++) {
         if (in(GROUPS[g], itemId)) {
            return GROUPS[g];
         }
      }

      return new int[] {itemId};
   }

   /**
    * Whether to open the next Viên Capsule kì bí now.
    * @param count    how many 380 the bag holds (0 none)
    * @param bagFull  no empty bag slot: the gift would not fit, so none is opened
    * @param random01 a random number in [0,1)
    */
   static boolean capsuleDue(long now, int count, boolean bagFull, double random01) {
      if (!openCapsules) {
         return false;
      }

      if (capsuleSentAt >= 0L) {
         if (count == capsuleCountAtSend && now - capsuleSentAt < CAPSULE_REPLY_MS) {
            return false; // no reply yet
         }

         capsuleSentAt = -1L;
         capsuleNextAt = now + CAPSULE_MS + (long)(random01 * CAPSULE_RANDOM_MS);
      }

      if (count <= 0 || bagFull || now < capsuleNextAt) {
         return false;
      }

      capsuleSentAt = now;
      capsuleCountAtSend = count;
      return true;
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
            int buf = colon < 0 ? 5000 : Integer.parseInt(part.substring(colon + 1).trim());
            if (id == CAPSULE) {
               capsule = true;
            } else if (id == 211 || id == 212) {
               grapes = true;
            } else if (!in(NEVER, id)) {
               BuffTimer t = find(id);
               if (t == null) {
                  t = new BuffTimer(id);
               } else {
                  t.revive(); // applied again: an item that had given up gets another go (FEATURES.md X22)
               }

               t.maxMisses = in(KNOWN, id) ? 3 : 1;
               t.bufferMs = Math.max(0, Math.min(3600000, buf));
               next.addElement(t);
            }
         } catch (NumberFormatException e) {
            // a malformed part is skipped
         }
      }

      timers.removeAllElements();
      for (int i = 0; i < next.size(); i++) timers.addElement(next.elementAt(i));
      if (capsule != openCapsules) {
         capsuleSentAt = -1L;
         capsuleNextAt = 0L;
      }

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
