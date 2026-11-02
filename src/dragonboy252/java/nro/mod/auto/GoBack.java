package nro.mod.auto;

import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.mod.xmap.XMap;
import nro.model.Char;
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
   /** "Trở lại đúng vị trí": also walk back to where the character last stood in the saved map (x, y). */
   public static boolean exactPosition;
   /** "Trở lại map": back to the saved map only; the zone is left to the zone hop (Tự đổi khu khi hết quái). */
   public static boolean mapOnly;
   public static int savedX = -1;
   public static int savedY = -1;
   /** Our way back to the saved point (MoveCore: a teleport or the stock walk, as mapmove says) is under way. */
   private static boolean walkBack;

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
      } else if (nro.hook.core.Body.takenAbove(nro.hook.core.Body.TRIP)) { // HomeHeal picking the chicken
         lastXmapTime = System.currentTimeMillis(); // the chicken at home first, then the walk back
      } else if (walkBack) {
         walkBackStep(System.currentTimeMillis());
      } else if (!XMap.isRunning) {
         if (savedMapId != -1
            && TileMap.mapID != savedMapId
            && System.currentTimeMillis() - lastXmapTime > 5000L) {
            isGoingBack = true;
            XMap.start(savedMapId);
            lastXmapTime = System.currentTimeMillis();
         }

         if (!isGoingBack) {
            if (savedMapId == -1) {
               savedMapId = TileMap.mapID;
               savedZoneId = TileMap.zoneID;
               lastXmapTime = System.currentTimeMillis();
               savePosition();
            } else if (TileMap.mapID == savedMapId) {
               savedZoneId = TileMap.zoneID;
               lastXmapTime = System.currentTimeMillis();
               savePosition();
            }
         } else {
            if (TileMap.mapID == savedMapId) {
               if (System.currentTimeMillis() - lastActionTime >= 1000L) {
                  if (!zoneDone(TileMap.zoneID, savedZoneId, mapOnly)) {
                     if (!nro.hook.core.ZoneCore.busy()) { // one request, 5 s after any zone change, as an asker
                        nro.hook.core.ZoneCore.join(savedZoneId, nro.hook.core.ZoneCore.ASK);
                     }
                  } else {
                     isGoingBack = false;
                     walkToSavedPosition();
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

   /** In the saved map: the walk back ends in the saved zone, or in any zone under "Trở lại map". */
   static boolean zoneDone(int zone, int savedZone, boolean mapOnly) {
      return mapOnly || zone == savedZone;
   }

   private static void savePosition() {
      if (!walkBack) { // not halfway along our own way back
         savedX = Char.myCharz().cx;
         savedY = Char.myCharz().cy;
      }
   }

   /**
    * Back in the saved map and zone: to the saved point by MoveCore (one teleport onto its ground, or the stock walk
    * with the stuck recovery, as mapmove says); MoveCore goes on every frame, update asks again until it is there.
    */
   public static void walkToSavedPosition() {
      Char me = Char.myCharz();
      if (exactPosition && savedX >= 0 && (Math.abs(me.cx - savedX) > 24 || Math.abs(me.cy - savedY) > 24)) {
         walkBack = true;
         walkBackStep(System.currentTimeMillis());
      }
   }

   private static void walkBackStep(long now) {
      if (TileMap.mapID != savedMapId || savedX < 0) {
         walkBack = false; // taken away again: the next update goes back from the start
         return;
      }

      int r = nro.hook.core.MoveCore.go(savedX, savedY, 24, now);
      if (r != nro.hook.core.MoveCore.MOVING) {
         walkBack = false; // there, or no way there: it stands where it got to (the stuck walk is left alone)
         nro.hook.core.MoveCore.reset();
      }
   }
}
