package nro.mod.xmap;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import nro.GameCanvas;
import nro.map.TileMap;
import nro.mod.TaiptMenu;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.model.Item;
import nro.net.Controller;
import nro.net.Service;
import nro.screen.GameScr;
import nro.ui.Command;
import nro.ui.IActionListener;

public class XMap implements IActionListener {
   public static Hashtable mapLinks = new Hashtable();
   public static Hashtable planetMaps = new Hashtable();
   public static int[] unusedArr1 = new int[2];
   public static int[] unusedArr2 = new int[2];
   public static int[] unusedArr3 = new int[2];
   public static boolean unusedFlag = true;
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
   public static long nextUpdateTime;
   public static boolean isRunning;
   public static long capsuleUseTime;
   public static boolean usedCapsule;
   public static XMap instance;
   public static boolean capsuleMapSelected;
   public static int targetMapId;

   public static boolean containsColdMap(int[] path) {
      for (int i = 0; i < path.length; i++) {
         if (path[i] >= 105 && path[i] <= 110) {
            return true;
         }
      }

      return false;
   }

   public static void initNpcLinks() {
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
      addNpcLink(45, 46, 19, 3);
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

   public static void moveTowardMap(int mapId) {
      Integer integer = new Integer(84);
      if (mapLinks.containsKey(integer)) {
         mapLinks.remove(integer);
      }

      Vector vector = new Vector();
      mapLinks.put(integer, vector);
      int i = 24 + Char.myCharz().cgender;
      vector.addElement(new XmapStep(i, 10, new int[]{Char.myCharz().cgender}));
      int[] aint = findPathFromCurrentMap(mapId);
      if (aint == null) {
         GameScr.info1.addInfo("Không thể tìm thấy đường đi", 0);
      } else {
         if (TaiptMod.quickCapsuleMode == 0) {
            if (!usedCapsule && aint.length > 3) {
               for (int j = 0; j < Char.myCharz().arrItemBag.length; j++) {
                  Item item = Char.myCharz().arrItemBag[j];
                  if (item != null && (item.template.id == 194 || item.template.id == 193 && item.quantity > 1)) {
                     usedCapsule = true;
                     capsuleMapSelected = false;
                     capsuleUseTime = System.currentTimeMillis();
                     GameCanvas.panel.mapNames = null;
                     Service.gI().useItem((byte)0, (byte)1, (byte)-1, item.template.id);
                     return;
                  }
               }
            }

            if (usedCapsule && !capsuleMapSelected && (GameCanvas.panel.mapNames == null || System.currentTimeMillis() - capsuleUseTime < 500L)) {
               return;
            }

            if (usedCapsule && !capsuleMapSelected) {
               for (int k = aint.length - 1; k >= 2; k--) {
                  for (int i1 = 0; i1 < GameCanvas.panel.mapNames.length; i1++) {
                     if (GameCanvas.panel.mapNames[i1].indexOf(TileMap.mapNames[aint[k]]) != -1) {
                        capsuleMapSelected = true;
                        Service.gI().requestMapSelect(i1);
                        return;
                     }
                  }
               }

               capsuleMapSelected = true;
            }
         }

         int l = TileMap.mapID;
         int j1 = aint[1];
         if (l == 45 && j1 == 46) {
            XmapStep.teleportTo(35, 500);
         } else if (l == 46 && j1 == 47) {
            XmapStep.teleportTo(35, 500);
         } else {
            if (l == aint[0] && !Char.ischangingMap && !Controller.isStopReadMessage) {
               goToNextMap(j1);
            }
         }
      }
   }

   public void showPlanetMenu() {
      GameCanvas.panel.vPlayerMenu.removeAllElements();
      GameCanvas.panel.vPlayerMenu.addElement(new Command("< Quay lại", TaiptMenu.gI(), 51, null));
      String[] astring = new String[]{"Trái đất", "Namếc", "Xayda", "Bang hội", "Fide", "Yardart", "Tương lai", "Cold", "Ngũ Hành Sơn", "Potaufeu"};

      for (int i = 0; i < astring.length; i++) {
         String s = astring[i];
         if (planetMaps.containsKey(s)) {
            GameCanvas.panel.vPlayerMenu.addElement(new Command(s, gI(), 1, planetMaps.get(s)));
         }
      }

      TaiptMenu.panelTitle = "XMAP - HÀNH TINH";
      GameCanvas.panel.setTypePlayerMenu((Char)null);
      GameCanvas.panel.type = 51;
      GameCanvas.panel.yScroll = 75;
      GameCanvas.panel.hScroll = GameCanvas.panel.H - (GameCanvas.panel.yScroll + 16);
      GameCanvas.panel.setTabPlayerMenu();
      GameCanvas.panel.show();
   }

   public static void addNpcLinkMenus(int fromMapId, int toMapId, int npcId, int[] menuSelects) {
      Integer integer = new Integer(fromMapId);
      if (!mapLinks.containsKey(integer)) {
         mapLinks.put(integer, new Vector());
      }

      ((Vector)mapLinks.get(integer)).addElement(new XmapStep(toMapId, npcId, menuSelects));
   }

   public void showMapMenu(int[] mapIds) {
      GameCanvas.panel.vPlayerMenu.removeAllElements();

      for (int i = 0; i < mapIds.length; i++) {
         if ((Char.myCharz().cgender != 0 || mapIds[i] != 22 && mapIds[i] != 23)
            && (Char.myCharz().cgender != 1 || mapIds[i] != 21 && mapIds[i] != 23)
            && (Char.myCharz().cgender != 2 || mapIds[i] != 21 && mapIds[i] != 22)) {
            GameCanvas.panel.vPlayerMenu.addElement(new Command(getMapLabel(mapIds[i]), this, 2, new Integer(mapIds[i])));
         }
      }

      GameCanvas.panel.vPlayerMenu.addElement(new Command("< Quay lại", this, 3, null));
      TaiptMenu.panelTitle = "XMAP - BẢN ĐỒ";
      GameCanvas.panel.setTypePlayerMenu((Char)null);
      GameCanvas.panel.type = 51;
      GameCanvas.panel.yScroll = 75;
      GameCanvas.panel.hScroll = GameCanvas.panel.H - (GameCanvas.panel.yScroll + 16);
      GameCanvas.panel.setTabPlayerMenu();
      GameCanvas.panel.show();
   }

   public static int[] findPathSimple(int destMapId, int[] path) {
      Vector vector = new Vector();
      Vector vector1 = new Vector();

      for (int i = 0; i < path.length; i++) {
         vector1.addElement(new Integer(path[i]));
      }

      Integer integer = new Integer(path[path.length - 1]);
      Vector vector2 = (Vector)mapLinks.get(integer);
      if (vector2 != null) {
         for (int j = 0; j < vector2.size(); j++) {
            XmapStep xmapstep = (XmapStep)vector2.elementAt(j);
            if (destMapId == xmapstep.mapId) {
               int[] aint3 = new int[path.length + 1];
               System.arraycopy(path, 0, aint3, 0, path.length);
               aint3[aint3.length - 1] = destMapId;
               return aint3;
            }

            if (!vector1.contains(new Integer(xmapstep.mapId))) {
               int[] aint = new int[path.length + 1];
               System.arraycopy(path, 0, aint, 0, path.length);
               aint[aint.length - 1] = xmapstep.mapId;
               int[] aint1 = findPath(destMapId, aint);
               if (aint1 != null) {
                  vector.addElement(aint1);
               }
            }
         }
      }

      int k = 9999;
      int[] aint2 = null;

      for (int l = 0; l < vector.size(); l++) {
         int[] aint4 = (int[])vector.elementAt(l);
         boolean flag = !isInvalidPath(aint4);
         boolean flag1 = Char.myCharz().taskMaint.taskId > 30 || !containsColdMap(aint4);
         if (flag && flag1 && aint4.length < k) {
            k = aint4.length;
            aint2 = aint4;
         }
      }

      return aint2;
   }

   public void showAllPlanetMenu() {
      GameCanvas.panel.vPlayerMenu.removeAllElements();
      GameCanvas.panel.vPlayerMenu.addElement(new Command("< Quay lại", TaiptMenu.gI(), 51, null));
      Enumeration enumeration = planetMaps.keys();

      while (enumeration.hasMoreElements()) {
         String s = (String)enumeration.nextElement();
         GameCanvas.panel.vPlayerMenu.addElement(new Command(s, gI(), 1, planetMaps.get(s)));
      }

      TaiptMenu.panelTitle = "XMAP - HÀNH TINH";
      GameCanvas.panel.setTypePlayerMenu((Char)null);
      GameCanvas.panel.type = 51;
      GameCanvas.panel.yScroll = 75;
      GameCanvas.panel.hScroll = GameCanvas.panel.H - (GameCanvas.panel.yScroll + 16);
      GameCanvas.panel.setTabPlayerMenu();
      GameCanvas.panel.show();
   }

   public static XMap gI() {
      if (instance == null) {
         instance = new XMap();
      }

      return instance;
   }

   public static boolean hasDuplicateMap(int[] path) {
      for (int i = 0; i < path.length; i++) {
         for (int j = i + 1; j < path.length; j++) {
            if (path[i] == path[j]) {
               return true;
            }
         }
      }

      return false;
   }

   static {
      initWaypointLinks();
      initNpcLinks();
      initPlanets();
   }

   public static boolean isFutureMap(int mapId) {
      for (int i = 0; i < mapsTuongLai.length; i++) {
         if (mapsTuongLai[i] == mapId) {
            return true;
         }
      }

      return false;
   }

   public static int[] findPath(int destMapId, int[] path) {
      Vector vector = new Vector();
      Vector vector1 = new Vector();

      for (int i = 0; i < path.length; i++) {
         vector1.addElement(new Integer(path[i]));
      }

      Integer integer = new Integer(path[path.length - 1]);
      Vector vector2 = (Vector)mapLinks.get(integer);
      if (vector2 != null) {
         for (int j = 0; j < vector2.size(); j++) {
            XmapStep xmapstep = (XmapStep)vector2.elementAt(j);
            if (xmapstep.mapId == destMapId) {
               int[] aint = new int[path.length + 1];
               System.arraycopy(path, 0, aint, 0, path.length);
               aint[aint.length - 1] = destMapId;
               return aint;
            }
         }

         for (int k = 0; k < vector2.size(); k++) {
            XmapStep xmapstep1 = (XmapStep)vector2.elementAt(k);
            if (!vector1.contains(new Integer(xmapstep1.mapId))) {
               int[] aint3 = new int[path.length + 1];
               System.arraycopy(path, 0, aint3, 0, path.length);
               aint3[aint3.length - 1] = xmapstep1.mapId;
               int[] aint1 = findPath(destMapId, aint3);
               if (aint1 != null) {
                  vector.addElement(aint1);
               }
            }
         }
      }

      int l = 9999;
      int[] aint2 = null;

      for (int i1 = 0; i1 < vector.size(); i1++) {
         int[] aint4 = (int[])vector.elementAt(i1);
         if (!hasDuplicateMap(aint4)) {
            boolean flag = !isInvalidPath(aint4);
            boolean flag1 = TileMap.mapID >= 105 && TileMap.mapID <= 110;
            boolean flag2 = destMapId >= 105 && destMapId <= 110;
            boolean flag3 = Char.myCharz().taskMaint.taskId > 30 || !containsColdMap(aint4) || flag1 || flag2;
            if (flag && flag3 && aint4.length < l) {
               l = aint4.length;
               aint2 = aint4;
            }
         }
      }

      return aint2;
   }

   public static void initPlanets() {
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

   public static void reloadCurrentMap() {
      Controller.loadCurrMap((byte)0);
      Service.gI().finishLoadMap();
      Char.isLoadingMap = false;
   }

   public static void update() {
      if (TaiptMod.isMeDead()) {
         nextUpdateTime = System.currentTimeMillis() + 1000L;
      } else {
         if (isRunning) {
            if ((targetMapId == 84 || targetMapId == 104) && Char.myCharz().taskMaint.taskId <= 15
               || targetMapId >= 92 && targetMapId <= 103 && Char.myCharz().taskMaint.taskId <= 21
               || targetMapId >= 105 && targetMapId <= 110 && Char.myCharz().taskMaint.taskId <= 24
               || targetMapId >= 131 && targetMapId <= 133 && Char.myCharz().taskMaint.taskId <= 21) {
               GameScr.info1.addInfo("Hãy hoàn thành nhiệm vụ trước", 0);
               finish();
               return;
            }

            if (TileMap.mapID == targetMapId) {
               GameScr.info1.addInfo("Đã đến: " + TileMap.mapNames[TileMap.mapID], 0);
               finish();
               return;
            }
         }

         if (isRunning && System.currentTimeMillis() >= nextUpdateTime) {
            nextUpdateTime = System.currentTimeMillis() + TaiptMod.xmapDelay;
            boolean flag = false;
            if (isFutureMap(targetMapId) && !isFutureMap(TileMap.mapID) && GameScr.findNPCInMap((short)38) == null) {
               if (TileMap.mapID == 27 || TileMap.mapID == 29) {
                  moveTowardMap(28);
                  flag = true;
               } else if (TileMap.mapID == 28) {
                  if (Char.myCharz().cx < TileMap.pxw / 2) {
                     moveTowardMap(29);
                  } else {
                     moveTowardMap(27);
                  }

                  flag = true;
               } else {
                  moveTowardMap(27);
                  flag = true;
               }
            }

            if (!flag) {
               moveTowardMap(targetMapId);
            }
         }
      }
   }

   public static void goToNextMap(int mapId) {
      Vector vector = (Vector)mapLinks.get(new Integer(TileMap.mapID));
      if (vector != null) {
         for (int i = 0; i < vector.size(); i++) {
            XmapStep xmapstep = (XmapStep)vector.elementAt(i);
            if (xmapstep.mapId == mapId) {
               xmapstep.process();
               return;
            }
         }
      }

      GameScr.info1.addInfo("Không thể thực hiện", 0);
   }

   public static void initWaypointLinks() {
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
      addWaypointChain(new int[]{47, 46, 45});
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

   public static void addWaypointChain(int[] mapIds) {
      for (int i = 0; i < mapIds.length; i++) {
         Integer integer = new Integer(mapIds[i]);
         if (!mapLinks.containsKey(integer)) {
            mapLinks.put(integer, new Vector());
         }

         Vector vector = (Vector)mapLinks.get(integer);
         if (i != 0) {
            vector.addElement(new XmapStep(mapIds[i - 1], -1, null, 1));
         }

         if (i != mapIds.length - 1) {
            vector.addElement(new XmapStep(mapIds[i + 1], -1, null, 2));
         }
      }
   }

   public static String getMapLabel(int mapId) {
      if (mapId == 129) {
         return TileMap.mapNames[mapId] + " 23\n[" + mapId + "]";
      } else {
         return mapId == 113 ? "Siêu hạng\n[" + mapId + "]" : TileMap.mapNames[mapId] + "\n[" + mapId + "]";
      }
   }

   public static void addNpcLink(int fromMapId, int toMapId, int npcId, int menuSelect) {
      addNpcLinkMenus(fromMapId, toMapId, npcId, new int[]{menuSelect});
   }

   public static int[] findPathFromCurrentMap(int destMapId) {
      return findPath(destMapId, new int[]{TileMap.mapID});
   }

   public static void finish() {
      isRunning = false;
      usedCapsule = false;
      capsuleMapSelected = false;
      AutoMove.clearPath();
      Char.myCharz().currentMovePoint = null;
   }

   public static void start(int mapId) {
      isRunning = true;
      targetMapId = mapId;
   }

   public static boolean isInvalidPath(int[] path) {
      for (int i = 1; i < path.length - 1; i++) {
         if (path[i] == 102 && path[i + 1] == 24 && (path[i - 1] == 27 || path[i - 1] == 28 || path[i - 1] == 29)) {
            return true;
         }
      }

      return false;
   }

   public void perform(int idAction, Object p) {
      switch (idAction) {
         case 1:
            this.showMapMenu((int[])p);
            break;
         case 2:
            isRunning = true;
            targetMapId = (Integer)p;
            GameScr.info1.addInfo("Đang đến: " + TileMap.mapNames[targetMapId], 0);
            GameCanvas.panel.hide();
            break;
         case 3:
            this.showPlanetMenu();
      }
   }
}
