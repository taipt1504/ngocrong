package nro.mod.auto;

import java.util.Hashtable;
import nro.hook.farm.EventHunter;
import nro.hook.farm.FarmEngine;
import nro.map.MovePoint;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.model.Item;
import nro.model.ItemMap;
import nro.net.Service;
import nro.screen.GameScr;

/**
 * Auto nhặt (anhat), FEATURES.md X1, X8 (P0.4): walks to each wanted item in reach and sends one pick when it is in
 * the stock 40 x 40 box (GameScr.pickItem), at most one pick a second (servers drop a second one within 1 000 ms), at
 * most MAX_TRIES per item, never a teleport. Stands back while Tàn sát or Săn boss sự kiện runs (they pick their own
 * drops) without touching isAutoPick, so anhat is on again as set once they stop.
 */
public class AutoPick {
   static final int BOX_DX = 40;
   static final int BOX_DY = 40;
   static final long GAP_MS = 1000L;
   static final int MAX_TRIES = 3;
   /** An item not reached in this long is left (FarmEngine.PICK_GIVE_UP_MS): a ledge the walk never gets onto. */
   static final long GIVE_UP_MS = 5000L;
   static final int WALK = 0;
   static final int PICK = 1;
   static final int WAIT = 2;
   static final int LEAVE = 3;
   public static ItemMap[] items = new ItemMap[100];
   public static boolean isAutoPick;
   public static int itemCount;
   public static int returnY;
   public static int returnX;
   public static boolean isPicking;
   /** itemMapID -> picks sent, for this map (triesMap). */
   private static final Hashtable tries = new Hashtable();
   private static int triesMap = -1;
   private static long lastPickAt;
   private static ItemMap current;
   private static long currentSince;

   /** Tàn sát and Săn boss sự kiện pick their own drops: Auto nhặt waits until they stop. */
   public static boolean standsAside() {
      return FarmEngine.running() || EventHunter.running();
   }

   /**
    * What to do about the item now: LEAVE it (tried MAX_TRIES times, or not reached in GIVE_UP_MS), WALK while it is
    * outside the stock box (|dx| <= 40, |dy| < 40), WAIT for the 1 s gap since the last pick, else PICK. Pure.
    */
   static int step(int dx, int dy, int tried, long walkedMs, long sinceLastPick) {
      if (tried >= MAX_TRIES) {
         return LEAVE;
      }

      if (Math.abs(dx) > BOX_DX || Math.abs(dy) >= BOX_DY) {
         return walkedMs > GIVE_UP_MS ? LEAVE : WALK;
      }

      return sinceLastPick < GAP_MS ? WAIT : PICK;
   }

   public static int countItemInBag(short itemId) {
      int i = 0;
      Item[] aitem = Char.myCharz().arrItemBag;
      if (aitem != null) {
         for (int j = 0; j < aitem.length; j++) {
            if (aitem[j] != null && aitem[j].template.id == itemId) {
               i += aitem[j].quantity;
            }
         }
      }

      return i;
   }

   public static void sortItemsByDistance() {
      for (int i = 0; i < itemCount - 1; i++) {
         for (int j = i + 1; j < itemCount; j++) {
            if (distanceTo(items[i]) < distanceTo(items[j])) {
               ItemMap itemmap = items[i];
               items[i] = items[j];
               items[j] = itemmap;
            }
         }
      }
   }

   public static void update() {
      if (standsAside()) {
         isPicking = false;
         itemCount = 0;
         return;
      }

      if (triesMap != TileMap.mapID) {
         triesMap = TileMap.mapID;
         tries.clear();
      }

      if (!isPicking) {
         itemCount = 0;

         for (int i = 0; i < GameScr.vItemMap.size(); i++) {
            ItemMap itemmap = (ItemMap)GameScr.vItemMap.elementAt(i);
            if (itemmap != null && distanceTo(itemmap) <= TaiptMod.autoPickDistance && triesOf(itemmap) < MAX_TRIES) {
               boolean flag = false;
               if (TaiptMod.autoPickMode == 0) {
                  if ((itemmap.playerId == Char.myCharz().charID || itemmap.playerId == -1) && !Item.isInNoPickList(String.valueOf(itemmap.template.id))) {
                     flag = true;
                  }
               } else if (TaiptMod.autoPickMode == 1
                  && (itemmap.playerId == Char.myCharz().charID || itemmap.playerId == -1)
                  && Item.isInPickList(String.valueOf(itemmap.template.id))
                  && countItemInBag(itemmap.template.id) < 99) {
                  flag = true;
               }

               if (flag) {
                  items[itemCount] = itemmap;
                  itemCount++;
                  if (itemCount >= 100) {
                     break;
                  }
               }
            }
         }

         if (itemCount > 0) {
            returnX = Char.myCharz().cx;
            returnY = Char.myCharz().cy;
            sortItemsByDistance();
            isPicking = true;
         }
      }

      if (isPicking && itemCount > 0) {
         ItemMap itemmap1 = items[itemCount - 1];
         if (!GameScr.vItemMap.contains(itemmap1)) {
            itemCount--;
            return;
         }

         if (TaiptMod.autoPickMode == 1 && Item.isInPickList(String.valueOf(itemmap1.template.id)) && countItemInBag(itemmap1.template.id) >= 99) {
            itemCount--;
            return;
         }

         long now = System.currentTimeMillis();
         if (itemmap1 != current) {
            current = itemmap1;
            currentSince = now;
         }

         Char me = Char.myCharz();
         int k = step(itemmap1.x - me.cx, itemmap1.y - me.cy, triesOf(itemmap1), now - currentSince, now - lastPickAt);
         if (k == LEAVE) {
            tries.put(new Integer(itemmap1.itemMapID), new Integer(MAX_TRIES)); // not again in this map
            itemCount--;
            return;
         }

         if (k == WALK) {
            me.currentMovePoint = new MovePoint(itemmap1.x, itemmap1.y); // the stock walk, as a tap on the ground
         } else if (k == PICK) {
            Service.gI().pickItem(itemmap1.itemMapID);
            lastPickAt = now;
            tries.put(new Integer(itemmap1.itemMapID), new Integer(triesOf(itemmap1) + 1));
         }
      }

      if (isPicking && itemCount <= 0) {
         isPicking = false;
         current = null;
         Char.myCharz().currentMovePoint = new MovePoint(returnX, returnY); // walk back where it started
      }
   }

   private static int triesOf(ItemMap it) {
      Integer n = (Integer)tries.get(new Integer(it.itemMapID));
      return n != null ? n.intValue() : 0;
   }

   public static int distanceTo(ItemMap itemMap) {
      return (int)Math.sqrt(
         (Char.myCharz().cx - itemMap.x) * (Char.myCharz().cx - itemMap.x) + (Char.myCharz().cy - itemMap.y) * (Char.myCharz().cy - itemMap.y)
      );
   }
}
