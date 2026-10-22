package nro.mod.auto;

import nro.map.TileMap;
import nro.model.Char;
import nro.net.Service;
import nro.screen.GameScr;

public class AvoidBoss {
   public static int delayMs;
   public static long delayStart;
   public static boolean isEnabled;
   public static boolean delayActive;

   public static void update() {
      try {
         if (!isEnabled || isDelaying()) {
            return;
         }

         Char c0 = findBossNearby();
         if (c0 != null) {
            int i;
            if ((i = TileMap.zoneID - 1) < 0) {
               i = TileMap.zoneID + 5;
            }

            GameScr.info1.addInfo("Chuyển sang khu " + i + " để tránh " + c0.cName, 0);
            Service.gI().requestChangeZone(i);
         }

         startDelay(1000);
      } catch (Exception exception) {
      }
   }

   public static void startDelay(int ms) {
      delayActive = true;
      delayStart = System.currentTimeMillis();
      delayMs = ms;
   }

   public static Char findBossNearby() {
      for (int i = 0; i < GameScr.vCharInMap.size(); i++) {
         Char c0 = (Char)GameScr.vCharInMap.elementAt(i);
         if (c0 != null) {
            Char c1 = c0;
            if (BossInfo.isBossChar(c0) && Char.myCharz().isMeCanAttackOtherPlayer(c0)) {
               return c1;
            }
         }
      }

      return null;
   }

   public static boolean isDelaying() {
      boolean flag = delayActive && System.currentTimeMillis() - delayStart >= delayMs;
      if (flag) {
         delayActive = false;
      }

      return delayActive;
   }
}
