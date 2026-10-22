package nro.mod.auto;

import nro.GameCanvas;
import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.net.Service;
import nro.screen.GameScr;

public class AutoJoinZone {
   public static long startTime;
   public static int targetZoneId;
   public static boolean isActive;
   public static int mapId;

   public static void toggle(int zoneId) {
      if (isActive && zoneId == targetZoneId) {
         isActive = false;
         GameScr.info1.addInfo("Đã hủy auto vào khu", 0);
      } else {
         mapId = TileMap.mapID;
         targetZoneId = zoneId;
         isActive = true;
         startTime = System.currentTimeMillis();
         GameScr.info1.addInfo("Đang auto vào khu: " + targetZoneId, 0);
      }
   }

   public static void update() {
      if (isActive && !TaiptMod.isMeDead()) {
         if (System.currentTimeMillis() - startTime > 15000L) {
            isActive = false;
            GameScr.info1.addInfo("Hết thời gian auto vào khu", 0);
            return;
         }

         if (TileMap.mapID != mapId || TileMap.zoneID == targetZoneId) {
            GameScr.info1.addInfo("Đã vào khu: " + targetZoneId, 0);
            isActive = false;
         } else if (GameCanvas.gameTick % 20 == 0) {
            Service.gI().requestChangeZone(targetZoneId);
         }
      }
   }
}
