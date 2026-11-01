package nro.mod.auto;

import nro.map.MovePoint;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.model.Item;
import nro.model.Mob;
import nro.net.Service;
import nro.screen.GameScr;
import nro.util.Res;

public class LockPlayer {
   public static int lockedCharId = -1;
   public static int targetMobId = -1;
   public static int lastMapId = -1;
   public static boolean isDelaying;
   public static long delayStartTime;
   public static int delayDuration;
   public static boolean enabled;

   public static Mob findNearestMob() {
      Mob mob = null;
      int i = 9999;

      for (int j = 0; j < GameScr.vMob.size(); j++) {
         Mob mob1 = (Mob)GameScr.vMob.elementAt(j);
         if (mob1 != null && mob1.status != 0 && mob1.status != 1 && mob1.hp > 0L && !mob1.isMobMe) {
            int k = Res.distance(mob1.x, mob1.y, Char.myCharz().cx, Char.myCharz().cy);
            if (i > k) {
               i = k;
               mob = mob1;
            }
         }
      }

      return mob;
   }

   public static void update() {
      try {
         if (!enabled || isDelaying()) {
            return;
         }

         if (TaiptMod.isMeDead()) {
            Service.gI().returnTownFromDead();
            delay(1000);
            return;
         }

         if (lockedCharId == -1) {
            return;
         }

         if (TileMap.mapID != lastMapId) {
            lastMapId = TileMap.mapID;
            targetMobId = -1;
         }

         if (hasOtherPlayerInMap()) {
            if (targetMobId == -1) {
               Mob mob = findNearestMob();
               if (mob != null) {
                  targetMobId = mob.mobId;
               }
            }

            if (targetMobId != -1) {
               Mob mob1 = findMobById(targetMobId);
               if (mob1 != null && mob1.status != 0 && mob1.status != 1 && mob1.hp > 0L) {
                  if (Res.distance(mob1.x, mob1.y, Char.myCharz().cx, Char.myCharz().cy) > 60) {
                     Char.myCharz().currentMovePoint = new MovePoint(mob1.x, mob1.y); // the stock walk
                     delay(2000);
                  } else {
                     delay(500);
                  }
               } else {
                  delay(1000);
               }
            }

            return;
         }

         targetMobId = -1;
         Char c0 = GameScr.findCharInMap(lockedCharId);
         if (c0 == null) {
            teleportToChar(lockedCharId);
         } else if (Char.myCharz().charFocus == null || Char.myCharz().charFocus.charID != lockedCharId) {
            Char.myCharz().charFocus = c0;
         }

         delay(1000);
      } catch (Exception exception) {
      }
   }

   public static void delay(int durationMs) {
      isDelaying = true;
      delayStartTime = System.currentTimeMillis();
      delayDuration = durationMs;
   }

   public static int findYardratInBag() {
      Item[] aitem = Char.myCharz().arrItemBag;
      if (aitem == null) {
         return -1;
      }

      for (int i = 0; i < aitem.length; i++) {
         if (aitem[i] != null && aitem[i].template != null && aitem[i].template.name.indexOf("Yardrat") != -1) {
            return i;
         }
      }

      return -1;
   }

   public static boolean hasOtherPlayerInMap() {
      for (int i = 0; i < GameScr.vCharInMap.size(); i++) {
         Char c0 = (Char)GameScr.vCharInMap.elementAt(i);
         if (c0 != null && c0.charID != Char.myCharz().charID && c0.charID != lockedCharId && (c0.charID > 0 || c0.charID < -100)) {
            return true;
         }
      }

      return false;
   }

   public static boolean isDelaying() {
      if (isDelaying && System.currentTimeMillis() - delayStartTime >= delayDuration) {
         isDelaying = false;
      }

      return isDelaying;
   }

   public static Mob findMobById(int mobId) {
      for (int i = 0; i < GameScr.vMob.size(); i++) {
         Mob mob = (Mob)GameScr.vMob.elementAt(i);
         if (mob != null && mob.mobId == mobId) {
            return mob;
         }
      }

      return null;
   }

   public static void lockFocusedChar() {
      Char c0 = Char.myCharz().charFocus;
      if (c0 != null) {
         lockedCharId = c0.charID;
         enabled = true;
         GameScr.info1.addInfo("Đã khóa ID: " + lockedCharId, 0);
      } else {
         GameScr.info1.addInfo("Hãy trỏ vào người", 0);
      }
   }

   public static void teleportToChar(int charId) {
      Item item = Char.myCharz().arrItemBody[5];
      boolean flag = item != null && item.template.name.indexOf("Yardrat") != -1;
      if (!flag) {
         int i = findYardratInBag();
         if (i != -1) {
            GameScr.info1.addInfo("Đang mặc Yardrat...", 0);
            Service.gI().getItem((byte)4, (byte)i);
            delay(1500);
         } else {
            enabled = false;
            GameScr.info1.addInfo("Không có Yardrat", 0);
            delay(4000);
         }
      } else {
         GameScr.info1.addInfo("Teleport tới ID: " + charId, 0);
         Service.gI().gotoPlayer(charId);
         delay(3000);
      }
   }
}
