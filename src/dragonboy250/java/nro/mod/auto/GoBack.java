package nro.mod.auto;

import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.mod.xmap.XMap;
import nro.net.Service;

public class GoBack {
   public static int savedMapId = -1;
   public static int savedZoneId = -1;
   public static long unusedTime1;
   public static boolean unusedFlag;
   public static long lastActionTime;
   public static boolean isGoingBack;
   public static long unusedTime2;
   public static long unusedTime3;
   public static int unusedInt;
   public static long lastXmapTime;
   public static boolean isEnabled;

   public static void update() {
      if (TaiptMod.isMeDead()) {
         if (System.currentTimeMillis() - lastActionTime >= 5000L) {
            if (savedMapId == -1) {
               savedMapId = TileMap.mapID;
               savedZoneId = TileMap.zoneID;
            }

            Service.gI().returnTownFromDead();
            isGoingBack = true;
            lastActionTime = System.currentTimeMillis();
         }
      } else if (!XMap.isRunning) {
         if (savedMapId != -1
            && TileMap.mapID != savedMapId
            && !AutoSellItems.isActive
            && !AutoTDLT.isRefilling
            && System.currentTimeMillis() - lastXmapTime > 5000L) {
            isGoingBack = true;
            XMap.start(savedMapId);
            lastXmapTime = System.currentTimeMillis();
         }

         if (!isGoingBack && !AutoSellItems.isDone && !AutoTDLT.refillDone) {
            if (!AutoSellItems.isActive && !isGoingBack && !AutoTDLT.isRefilling) {
               if (savedMapId == -1) {
                  savedMapId = TileMap.mapID;
                  savedZoneId = TileMap.zoneID;
                  lastXmapTime = System.currentTimeMillis();
               } else if (TileMap.mapID == savedMapId) {
                  savedZoneId = TileMap.zoneID;
                  lastXmapTime = System.currentTimeMillis();
               }
            }
         } else {
            if (TileMap.mapID == savedMapId) {
               if (System.currentTimeMillis() - lastActionTime >= 1000L) {
                  if (TileMap.zoneID != savedZoneId) {
                     Service.gI().requestChangeZone(savedZoneId);
                  } else {
                     isGoingBack = false;
                     AutoSellItems.isDone = false;
                     AutoSellItems.isActive = false;
                     AutoTDLT.refillDone = false;
                  }

                  lastActionTime = System.currentTimeMillis();
               }
            } else if (!XMap.isRunning && System.currentTimeMillis() - lastActionTime >= 2000L) {
               XMap.start(savedMapId);
               lastActionTime = System.currentTimeMillis();
            }
         }
      }
   }
}
