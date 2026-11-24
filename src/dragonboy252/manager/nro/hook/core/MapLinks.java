package nro.hook.core;

import java.util.Hashtable;
import java.util.Vector;

import nro.map.TileMap;

/**
 * The map links of Auto map (moved here from the mod's XMap, FEATURES.md P1.7, X9, whose own planner is gone): map id
 * -> the steps out of it (MapStep: an exit, or an NPC menu), Travel's routes (MapRoute) and steps; the planet groups of
 * the manager's map picker. Built once, read on the game thread.
 */
public final class MapLinks {
   /** Integer map id -> Vector of MapStep. */
   public static final Hashtable mapLinks = new Hashtable();
   /** Planet name -> int[] map ids (the manager's map picker). */
   public static final Hashtable planetMaps = new Hashtable();
   public static int[] mapsNamek = new int[]{22, 7, 8, 9, 11, 12, 13, 10, 31, 32, 33, 34, 43, 25};
   public static int[] mapsXayda = new int[]{23, 14, 15, 16, 17, 18, 20, 19, 35, 36, 37, 38, 44, 52, 26};
   public static int[] mapsTraiDat = new int[]{21, 0, 1, 2, 3, 4, 5, 6, 27, 28, 29, 30, 42, 47, 46, 45, 48, 50, 24};
   public static int[] mapsTuongLai = new int[]{92, 93, 94, 96, 97, 98, 99, 100, 102, 103};
   public static int[] mapsCold = new int[]{105, 106, 107, 108, 109, 110};
   public static int[] mapsFide = new int[]{63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 79, 80, 81, 82, 83};
   public static int[] mapsNguHanhSon = new int[]{123, 124, 122};
   public static int[] mapsPotaufeu = new int[]{139, 140};
   public static int[] mapsYardart = new int[]{131, 132, 133};
   public static int[] mapsBangHoi = new int[]{153, 156, 157, 158, 159};

   static {
      initWaypointLinks();
      initNpcLinks();
      initPlanets();
   }

   private MapLinks() {
   }

   public static boolean isFutureMap(int mapId) {
      for (int i = 0; i < mapsTuongLai.length; i++) {
         if (mapsTuongLai[i] == mapId) {
            return true;
         }
      }

      return false;
   }

   /** One step from this map toward the next one: into its exit (MoveCore) or its NPC menu. False when none. */
   public static boolean goToNextMap(int mapId) {
      Vector vector = (Vector)mapLinks.get(new Integer(TileMap.mapID));
      if (vector != null) {
         for (int i = 0; i < vector.size(); i++) {
            MapStep step = (MapStep)vector.elementAt(i);
            if (step.mapId == mapId) {
               step.process();
               return true;
            }
         }
      }

      return false;
   }

   private static void initPlanets() {
      planetMaps.put("Trái đất", mapsTraiDat);
      planetMaps.put("Namếc", mapsNamek);
      planetMaps.put("Xayda", mapsXayda);
      planetMaps.put("Fide", mapsFide);
      planetMaps.put("Tương lai", mapsTuongLai);
      planetMaps.put("Cold", mapsCold);
      planetMaps.put("Ngũ Hành Sơn", mapsNguHanhSon);
      planetMaps.put("Potaufeu", mapsPotaufeu);
      planetMaps.put("Yardart", mapsYardart);
      planetMaps.put("Bang hội", mapsBangHoi);
   }

   private static void initWaypointLinks() {
      addWaypointChain(new int[]{21, 0});
      addWaypointChain(new int[]{1, 47});
      addWaypointChain(new int[]{47, 111});
      addWaypointChain(new int[]{2, 24});
      addWaypointChain(new int[]{5, 29});
      addWaypointChain(new int[]{22, 7});
      addWaypointChain(new int[]{9, 25});
      addWaypointChain(new int[]{13, 33});
      addWaypointChain(new int[]{23, 14});
      addWaypointChain(new int[]{16, 26});
      addWaypointChain(new int[]{20, 37});
      addWaypointChain(new int[]{39, 21});
      addWaypointChain(new int[]{40, 22});
      addWaypointChain(new int[]{41, 23});
      addWaypointChain(new int[]{109, 105});
      addWaypointChain(new int[]{109, 106});
      addWaypointChain(new int[]{106, 107});
      addWaypointChain(new int[]{108, 105});
      addWaypointChain(new int[]{80, 105});
      addWaypointChain(new int[]{109, 108, 107, 110, 106});
      addWaypointChain(new int[]{3, 27, 28, 29, 30});
      // up through the exits, down by walking to (100, 576): Thần điện and Tháp Karin have no exit down (MOD DP 250)
      addLink(47, new MapStep(46, -1, null, 2));
      addLink(46, new MapStep(45, -1, null, 2));
      addLink(45, MapStep.toPoint(46, 100, 576));
      addLink(46, MapStep.toPoint(47, 100, 576));
      addWaypointChain(new int[]{42, 0, 1, 2, 3, 4, 5, 6});
      addWaypointChain(new int[]{11, 31, 32, 33, 34});
      addWaypointChain(new int[]{43, 7, 8, 9, 11, 12, 13, 10});
      addWaypointChain(new int[]{17, 35, 36, 37, 38});
      addWaypointChain(new int[]{52, 44, 14, 15, 16, 17, 18, 20, 19});
      addWaypointChain(new int[]{131, 132, 133});
      addWaypointChain(new int[]{53, 58, 59, 60, 61, 62, 55, 56, 54, 57});
      addWaypointChain(new int[]{68, 69, 70, 71, 72, 64, 65, 63, 66, 67, 73, 74, 75, 76, 77, 81, 82, 83, 79, 80});
      addWaypointChain(new int[]{102, 92, 93, 94, 96, 97, 98, 99, 100, 103});
      addWaypointChain(new int[]{123, 124, 122});
      addWaypointChain(new int[]{139, 140});
      addWaypointChain(new int[]{156, 157, 158, 159});
   }

   private static void addWaypointChain(int[] mapIds) {
      for (int i = 0; i < mapIds.length; i++) {
         Integer integer = new Integer(mapIds[i]);
         if (!mapLinks.containsKey(integer)) {
            mapLinks.put(integer, new Vector());
         }

         Vector vector = (Vector)mapLinks.get(integer);
         if (i != 0) {
            vector.addElement(new MapStep(mapIds[i - 1], -1, null, 1));
         }

         if (i != mapIds.length - 1) {
            vector.addElement(new MapStep(mapIds[i + 1], -1, null, 2));
         }
      }
   }

   private static void initNpcLinks() {
      addNpcLink(153, 156, 47, 2);
      addNpcLink(45, 48, 19, 3);
      addNpcLinkMenus(48, 45, 20, new int[]{3, 0});
      addNpcLinkMenus(48, 50, 20, new int[]{3, 1});
      addNpcLink(50, 48, 44, 0);
      addNpcLinkMenus(5, 153, 13, new int[]{0, 2});
      addNpcLink(153, 5, 10, 1);
      addNpcLink(24, 139, 63, 0);
      addNpcLink(139, 24, 63, 0);
      addNpcLink(139, 25, 63, 1);
      addNpcLink(139, 26, 63, 2);
      addNpcLink(19, 68, 12, 1);
      addNpcLink(19, 109, 12, 0);
      addNpcLink(24, 25, 10, 0);
      addNpcLink(24, 26, 10, 1);
      addNpcLink(24, 84, 10, 2);
      addNpcLink(25, 24, 11, 0);
      addNpcLink(25, 26, 11, 1);
      addNpcLink(25, 84, 11, 2);
      addNpcLink(26, 24, 12, 0);
      addNpcLink(26, 25, 12, 1);
      addNpcLink(26, 84, 12, 2);
      addNpcLink(27, 102, 38, 1);
      addNpcLink(27, 53, 25, 0);
      addNpcLink(28, 102, 38, 1);
      addNpcLink(29, 102, 38, 1);
      addNpcLink(52, 127, 44, 0);
      addNpcLink(52, 129, 23, 3);
      addNpcLink(52, 113, 23, 2);
      addNpcLink(68, 19, 12, 0);
      addNpcLink(80, 131, 60, 0);
      addNpcLink(102, 27, 38, 1);
      addNpcLink(113, 52, 22, 4);
      addNpcLink(127, 52, 44, 2);
      addNpcLink(129, 52, 23, 3);
      addNpcLink(131, 80, 60, 1);
      addNpcLinkMenus(0, 123, 49, new int[]{0});
      addNpcLinkMenus(123, 0, 49, new int[]{0});
   }

   private static void addLink(int fromMapId, MapStep step) {
      Integer integer = new Integer(fromMapId);
      if (!mapLinks.containsKey(integer)) {
         mapLinks.put(integer, new Vector());
      }

      ((Vector)mapLinks.get(integer)).addElement(step);
   }

   private static void addNpcLink(int fromMapId, int toMapId, int npcId, int menuSelect) {
      addNpcLinkMenus(fromMapId, toMapId, npcId, new int[]{menuSelect});
   }

   private static void addNpcLinkMenus(int fromMapId, int toMapId, int npcId, int[] menuSelects) {
      Integer integer = new Integer(fromMapId);
      if (!mapLinks.containsKey(integer)) {
         mapLinks.put(integer, new Vector());
      }

      ((Vector)mapLinks.get(integer)).addElement(new MapStep(toMapId, npcId, menuSelects));
   }
}
