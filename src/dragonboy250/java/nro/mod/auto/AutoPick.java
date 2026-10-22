package nro.mod.auto;

import nro.map.MovePoint;
import nro.mod.TaiptMod;
import nro.mod.xmap.AutoMove;
import nro.model.Char;
import nro.model.Item;
import nro.model.ItemMap;
import nro.net.Service;
import nro.screen.GameScr;

public class AutoPick {
   public static ItemMap[] items = new ItemMap[100];
   public static int[] pickAttempts = new int[100];
   public static boolean isAutoPick;
   public static int itemCount;
   public static int returnY;
   public static int returnX;
   public static boolean isPicking;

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
      if (!isPicking) {
         itemCount = 0;

         for (int i = 0; i < GameScr.vItemMap.size(); i++) {
            ItemMap itemmap = (ItemMap)GameScr.vItemMap.elementAt(i);
            if (itemmap != null && distanceTo(itemmap) <= TaiptMod.autoPickDistance) {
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
                  pickAttempts[itemCount] = 0;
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
         if (!GameScr.vItemMap.contains(itemmap1) || pickAttempts[itemCount - 1] > 50) {
            itemCount--;
            return;
         }

         if (TaiptMod.autoPickMode == 1 && Item.isInPickList(String.valueOf(itemmap1.template.id)) && countItemInBag(itemmap1.template.id) >= 99) {
            itemCount--;
            return;
         }

         if (distanceTo(itemmap1) > 5) {
            if (TaiptMod.autoPickMoveType == 0) {
               Char.myCharz().currentMovePoint = new MovePoint(itemmap1.x, itemmap1.y);
            } else if (TaiptMod.autoPickMoveType == 1) {
               TaiptMod.teleportTo(itemmap1.x, itemmap1.y);
            } else if (TaiptMod.autoPickMoveType == 2) {
               AutoMove.moveTo(itemmap1.x, itemmap1.y);
            }
         }

         Service.gI().pickItem(itemmap1.itemMapID);
         int[] aint = pickAttempts;
         int j = itemCount - 1;
         aint[j]++;
      }

      if (isPicking && itemCount <= 0) {
         isPicking = false;
         if (!AutoTanSat.isEnabled) {
            if (TaiptMod.autoPickMoveType == 2) {
               AutoMove.moveTo(returnX, returnY);
            } else {
               TaiptMod.teleportTo(returnX, returnY);
            }
         }
      }
   }

   public static int distanceTo(ItemMap itemMap) {
      return (int)Math.sqrt(
         (Char.myCharz().cx - itemMap.x) * (Char.myCharz().cx - itemMap.x) + (Char.myCharz().cy - itemMap.y) * (Char.myCharz().cy - itemMap.y)
      );
   }
}
