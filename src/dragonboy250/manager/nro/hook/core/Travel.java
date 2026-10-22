package nro.hook.core;

import nro.map.TileMap;
import nro.mod.TaiptMod;
import nro.mod.xmap.XMap;
import nro.model.Char;

/**
 * Map travel for trips (sell, TDLT refill, return). Uses the mod's Xmap path finder and stepper in walking mode, with
 * a timeout and an explicit "no path" failure instead of the mod's stuck isRunning. Game thread only.
 */
public final class Travel {
   private static final long TIMEOUT_MS = 180000L;
   private static int target = -1;
   private static long startedAt;

   private Travel() {
   }

   /** @return "ok" when in the map, "go" while travelling, or "need:<why>" */
   public static String to(int mapId) {
      long now = System.currentTimeMillis();
      if (TileMap.mapID == mapId && !Char.isLoadingMap) {
         if (XMap.isRunning) {
            XMap.finish();
         }

         target = -1;
         return "ok";
      }

      if (target != mapId) {
         if (XMap.findPathFromCurrentMap(mapId) == null) {
            return "need:không có đường tới map " + mapId;
         }

         target = mapId;
         startedAt = now;
         TaiptMod.xmapMoveType = 0; // walk: waypoints and NPC menus like a player
         XMap.start(mapId);
      } else if (!XMap.isRunning && !Char.isLoadingMap) {
         XMap.start(mapId); // the stepper stopped short (menu closed, blocked): go on
      }

      if (now - startedAt > TIMEOUT_MS) {
         stop();
         return "need:quá thời gian đi tới map " + mapId;
      }

      return "go";
   }

   public static void stop() {
      if (target != -1 && XMap.isRunning) {
         XMap.finish();
      }

      target = -1;
   }
}
