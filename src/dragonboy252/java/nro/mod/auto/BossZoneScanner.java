package nro.mod.auto;

import java.util.Random;
import nro.GameCanvas;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.net.Service;
import nro.screen.GameScr;

public class BossZoneScanner {
   public static boolean isFirstRun = true;
   public static final Random random = new Random();
   public static int currentZone = -1;
   public static int targetZone = -1;
   public static int lastMapId = -1;
   public static long delayStart;
   public static long zoneChangeTime;
   public static boolean isEnabled;
   public static int delayMs;
   public static long zoneEnterTime;
   public static boolean delayActive;

   public static void startDelay(int delay) {
      delayActive = true;
      delayStart = System.currentTimeMillis();
      delayMs = delay;
   }

   public static void update() {
      try {
         if (!isEnabled) {
            isFirstRun = true;
            return;
         }

         if (isDelaying()) {
            return;
         }

         if (isFirstRun) {
            isFirstRun = false;
            currentZone = -1;
            lastMapId = TileMap.mapID;
            zoneEnterTime = System.currentTimeMillis();
            targetZone = -1;
         }

         if (TileMap.mapID != lastMapId) {
            lastMapId = TileMap.mapID;
            currentZone = -1;
            targetZone = -1;
            zoneEnterTime = System.currentTimeMillis();
            return;
         }

         if (targetZone != -1) {
            if (TileMap.zoneID == targetZone) {
               targetZone = -1;
               currentZone = TileMap.zoneID;
               zoneEnterTime = System.currentTimeMillis();
               startDelay(500);
               return;
            }

            if (System.currentTimeMillis() - zoneChangeTime > 12000L) {
               GameScr.info1.addInfo("Không vào được khu " + targetZone + ", bỏ qua", 0);
               targetZone = -1;
            }

            startDelay(500);
            return;
         }

         if (TileMap.zoneID != currentZone) {
            currentZone = TileMap.zoneID;
            zoneEnterTime = System.currentTimeMillis();
            startDelay(500);
            return;
         }

         Char c0 = findTargetBoss();
         if (c0 == null) {
            long i = System.currentTimeMillis() - zoneEnterTime;
            if (i < 12000L) {
               int l = 12 - (int)(i / 1000L);
               if (GameCanvas.gameTick % 5 == 0) {
                  GameScr.info1.addInfo("Đang ở khu " + TileMap.zoneID + ", đợi " + (l > 0 ? l : 0) + "s nữa", 0);
               }

               return;
            }

            int j = GameScr.gI().rankName2.length;
            if (j <= 1) {
               return;
            }

            int k = TileMap.zoneID;
            switch (TaiptMod.bossZoneOrder) {
               case 0:
                  k = (TileMap.zoneID + 1) % j;
                  break;
               case 1:
                  k = TileMap.zoneID - 1;
                  if (k < 0) {
                     k = j - 1;
                  }
                  break;
               case 2:
                  k = random.nextInt(j);
                  if (k == TileMap.zoneID) {
                     k = (TileMap.zoneID + 1) % j;
                  }
            }

            if (k == TileMap.zoneID) {
               return;
            }

            targetZone = k;
            zoneChangeTime = System.currentTimeMillis();
            GameScr.info1.addInfo("Chuyển sang khu: " + k, 0);
            Service.gI().requestChangeZone(k);
            startDelay(2000);
         } else {
            isEnabled = false;
            currentZone = -1;
            targetZone = -1;
            GameScr.info1.addInfo("Đã thấy boss: " + c0.cName, 0);
         }
      } catch (Exception exception) {
      }
   }

   public static boolean isDelaying() {
      if (delayActive && System.currentTimeMillis() - delayStart >= delayMs) {
         delayActive = false;
      }

      return delayActive;
   }

   public static Char findTargetBoss() {
      for (int i = 0; i < GameScr.vCharInMap.size(); i++) {
         Char c0 = (Char)GameScr.vCharInMap.elementAt(i);
         if (c0 != null && BossInfo.isBossChar(c0) && Char.myCharz().isMeCanAttackOtherPlayer(c0) && BossInfo.isWatchedBoss(c0.cName)) {
            return c0;
         }
      }

      return null;
   }
}
