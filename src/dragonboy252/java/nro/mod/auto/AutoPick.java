package nro.mod.auto;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import nro.hook.core.Body;
import nro.map.MovePoint;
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
   /** An own pick the server confirms this soon after an Auto nhặt pick packet is counted as Auto nhặt's (picksGot). */
   static final long GOT_MS = 3000L;
   public static ItemMap[] items = new ItemMap[100];
   public static boolean isAutoPick;
   public static int itemCount;
   public static int returnY;
   public static int returnX;
   public static boolean isPicking;
   /** Pick packets Auto nhặt sent, and own picks the server confirmed for them (bench pick.sent, pick.got). */
   public static int picksSent;
   public static int picksGot;
   /**
    * ItemMap -> picks sent, for the items still on the ground. Keyed by the object, not itemMapID: a new drop (a zone
    * change, an id the server reuses) is a new ItemMap and starts with no tries.
    */
   private static final Hashtable tries = new Hashtable();
   private static long lastPickAt;
   private static ItemMap current;
   private static long currentSince;

   /** Tàn sát and Săn boss sự kiện pick their own drops: Auto nhặt waits until they stop (Body). */
   public static boolean standsAside() {
      return Body.attackOwnerAbove(Body.PICK);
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

   /** Whether an own pick the server confirmed sinceLastPick ms after Auto nhặt's last pick packet is Auto nhặt's. Pure. */
   static boolean isOurs(long sinceLastPick, boolean aside) {
      return !aside && sinceLastPick >= 0L && sinceLastPick <= GOT_MS;
   }

   /** Game thread (EventBus PICKED): counts the confirmed pick when it answers one of Auto nhặt's packets. */
   public static void onPicked() {
      if (lastPickAt > 0L && isOurs(System.currentTimeMillis() - lastPickAt, standsAside())) {
         picksGot++;
      }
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

      if (!isPicking) {
         itemCount = 0;
         Vector gone = new Vector();
         for (Enumeration e = tries.keys(); e.hasMoreElements();) {
            Object it = e.nextElement();
            if (!GameScr.vItemMap.contains(it)) {
               gone.addElement(it); // picked, or left with the map or zone
            }
         }

         for (int i = 0; i < gone.size(); i++) {
            tries.remove(gone.elementAt(i));
         }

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
            tries.put(itemmap1, new Integer(MAX_TRIES)); // not again while it lies there
            itemCount--;
            return;
         }

         if (k == WALK) {
            me.currentMovePoint = new MovePoint(itemmap1.x, itemmap1.y); // the stock walk, as a tap on the ground
         } else if (k == PICK) {
            Service.gI().pickItem(itemmap1.itemMapID);
            picksSent++;
            lastPickAt = now;
            tries.put(itemmap1, new Integer(triesOf(itemmap1) + 1));
         }
      }

      if (isPicking && itemCount <= 0) {
         isPicking = false;
         current = null;
         Char.myCharz().currentMovePoint = new MovePoint(returnX, returnY); // walk back where it started
      }
   }

   private static int triesOf(ItemMap it) {
      Integer n = (Integer)tries.get(it);
      return n != null ? n.intValue() : 0;
   }

   public static int distanceTo(ItemMap itemMap) {
      return (int)Math.sqrt(
         (Char.myCharz().cx - itemMap.x) * (Char.myCharz().cx - itemMap.x) + (Char.myCharz().cy - itemMap.y) * (Char.myCharz().cy - itemMap.y)
      );
   }
}
