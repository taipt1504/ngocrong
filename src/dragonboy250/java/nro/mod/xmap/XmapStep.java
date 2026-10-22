package nro.mod.xmap;

import nro.map.TileMap;
import nro.map.Waypoint;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.net.Service;
import nro.screen.GameScr;
import nro.ui.PopUp;

public class XmapStep {
   public static int[] rightWaypointPos;
   public static int[] leftWaypointPos;
   public static int[] centerWaypointPos;
   public int mapId;
   public long lastMenuTime;
   public int npcId;
   public int[] menuSelects;
   public int waypointDir;
   public int menuIndex = 0;

   public Waypoint findWaypoint() {
      return this.findWaypoint(0);
   }

   public XmapStep(int targetMapId, int targetNpcId, int[] selects) {
      this(targetMapId, targetNpcId, selects, 0);
   }

   public static void goLeft() {
      changeMapByDir(0);
   }

   public static void changeMapByDir(int dir) {
      scanWaypoints();
      switch (dir) {
         case 0:
            if (leftWaypointPos[0] != 0 && leftWaypointPos[1] != 0) {
               TaiptMod.teleportTo(leftWaypointPos[0], leftWaypointPos[1]);
            } else {
               TaiptMod.teleportTo(60, findGroundY(60));
            }
            break;
         case 1:
            if (rightWaypointPos[0] != 0 && rightWaypointPos[1] != 0) {
               TaiptMod.teleportTo(rightWaypointPos[0], rightWaypointPos[1]);
            } else {
               TaiptMod.teleportTo(TileMap.pxw - 60, findGroundY(TileMap.pxw - 60));
            }
            break;
         case 2:
            if (centerWaypointPos[0] != 0 && centerWaypointPos[1] != 0) {
               TaiptMod.teleportTo(centerWaypointPos[0], centerWaypointPos[1]);
            } else {
               TaiptMod.teleportTo(TileMap.pxw / 2, findGroundY(TileMap.pxw / 2));
            }
      }

      if (TileMap.mapID != 7 && TileMap.mapID != 14 && TileMap.mapID != 0) {
         Service.gI().requestChangeMap();
      } else {
         Service.gI().getMapOffline();
      }
   }

   public String getPopupText(PopUp popup) {
      StringBuffer stringbuffer = new StringBuffer();

      for (int i = 0; i < popup.says.length; i++) {
         stringbuffer.append(popup.says[i]).append(" ");
      }

      return stringbuffer.toString().trim();
   }

   public Waypoint findWaypoint(int dir) {
      String s = this.getMapName().toLowerCase().trim();
      Waypoint waypoint = null;
      Waypoint waypoint1 = null;

      for (int i = 0; i < TileMap.vGo.size(); i++) {
         Waypoint waypoint2 = (Waypoint)TileMap.vGo.elementAt(i);
         String s1 = this.getPopupText(waypoint2.popup).toLowerCase().trim();
         boolean flag = s.equals(s1) || s1.indexOf(s) != -1 || s.indexOf(s1) != -1;
         boolean flag1 = dir == 0
            || dir == 1 && waypoint2.maxX < 60
            || dir == 2 && waypoint2.maxX > TileMap.pxw - 60
            || dir == 3 && waypoint2.maxX >= 60 && waypoint2.maxX <= TileMap.pxw - 60;
         if (flag && flag1) {
            return waypoint2;
         }

         if (flag && waypoint == null) {
            waypoint = waypoint2;
         }

         if (flag1 && waypoint1 == null) {
            waypoint1 = waypoint2;
         }
      }

      return waypoint != null ? waypoint : waypoint1;
   }

   public static void goRight() {
      changeMapByDir(1);
   }

   public static void teleportTo(int x, int y) {
      TaiptMod.teleportTo(x, y);
      Char.myCharz().statusMe = 4;
   }

   public void process() {
      if (this.menuSelects == null && this.npcId == -1) {
         Waypoint waypoint = this.findWaypoint(this.waypointDir);
         if (waypoint != null) {
            if (TaiptMod.xmapMoveType == 0) {
               waypoint.popup.doClick(1);
            } else if (TaiptMod.xmapMoveType == 1) {
               this.goThroughWaypoint(waypoint);
            } else {
               AutoMove.moveToWaypoint(waypoint);
               int i = waypoint.maxX < 60 ? waypoint.maxX - 5 : (waypoint.minX > TileMap.pxw - 60 ? waypoint.minX + 5 : (waypoint.minX + waypoint.maxX) / 2);
               short short1 = waypoint.maxY;
               if (Math.abs(Char.myCharz().cx - i) < 60 && Math.abs(Char.myCharz().cy - short1) < 60) {
                  this.goThroughWaypoint(waypoint);
               }
            }
         }
      } else if (this.npcId != -1 && this.menuSelects != null && System.currentTimeMillis() - this.lastMenuTime >= 500L) {
         if (this.menuIndex == 0) {
            Service.gI().openMenu(this.npcId);
         }

         if (this.menuIndex < this.menuSelects.length) {
            Service.gI().confirmMenu((short)this.npcId, (byte)this.menuSelects[this.menuIndex]);
            GameScr.info1.addInfo("Select menu: " + this.menuSelects[this.menuIndex], 0);
            this.menuIndex++;
            this.lastMenuTime = System.currentTimeMillis();
         } else {
            this.menuIndex = 0;
            this.lastMenuTime = System.currentTimeMillis() + 2000L;
         }
      }
   }

   public static void goCenter() {
      changeMapByDir(2);
   }

   public void goThroughWaypoint(Waypoint waypoint) {
      int i;
      int j;
      if (waypoint.maxX < 60) {
         i = waypoint.maxX - 5;
         j = waypoint.maxX + 40;
      } else if (waypoint.minX > TileMap.pxw - 60) {
         i = waypoint.minX + 5;
         j = waypoint.minX - 40;
      } else {
         i = (waypoint.minX + waypoint.maxX) / 2;
         j = i;
      }

      short short1 = waypoint.maxY;
      if (i != -1 && short1 != -1) {
         if (j != i) {
            TaiptMod.teleportTo(j, short1);
         }

         TaiptMod.teleportTo(i, short1);
         if (waypoint.isOffline) {
            Service.gI().getMapOffline();
         } else {
            Service.gI().requestChangeMap();
         }
      } else {
         GameScr.info1.addInfo("Có lỗi xảy ra", 0);
      }
   }

   public static void resetWaypointPos() {
      leftWaypointPos = new int[2];
      centerWaypointPos = new int[2];
      rightWaypointPos = new int[2];
   }

   public static void scanWaypoints() {
      resetWaypointPos();
      int i = TileMap.vGo.size();
      if (i != 2) {
         for (int j = 0; j < i; j++) {
            Waypoint waypoint2 = (Waypoint)TileMap.vGo.elementAt(j);
            if (waypoint2.maxX < 60) {
               leftWaypointPos[0] = waypoint2.minX + 15;
               leftWaypointPos[1] = waypoint2.maxY;
            } else if (waypoint2.maxX > TileMap.pxw - 60) {
               rightWaypointPos[0] = waypoint2.maxX - 15;
               rightWaypointPos[1] = waypoint2.maxY;
            } else {
               centerWaypointPos[0] = waypoint2.minX + 15;
               centerWaypointPos[1] = waypoint2.maxY;
            }
         }
      } else {
         Waypoint waypoint = (Waypoint)TileMap.vGo.elementAt(0);
         Waypoint waypoint1 = (Waypoint)TileMap.vGo.elementAt(1);
         if ((waypoint.maxX >= 60 || waypoint1.maxX >= 60) && (waypoint.minX <= TileMap.pxw - 60 || waypoint1.minX <= TileMap.pxw - 60)) {
            if (waypoint.maxX < waypoint1.maxX) {
               leftWaypointPos[0] = waypoint.minX + 15;
               leftWaypointPos[1] = waypoint.maxY;
               rightWaypointPos[0] = waypoint1.maxX - 15;
               rightWaypointPos[1] = waypoint1.maxY;
            } else {
               leftWaypointPos[0] = waypoint1.minX + 15;
               leftWaypointPos[1] = waypoint1.maxY;
               rightWaypointPos[0] = waypoint.maxX - 15;
               rightWaypointPos[1] = waypoint.maxY;
            }
         } else {
            leftWaypointPos[0] = waypoint.minX + 15;
            leftWaypointPos[1] = waypoint.maxY;
            rightWaypointPos[0] = waypoint1.maxX - 15;
            rightWaypointPos[1] = waypoint1.maxY;
         }
      }
   }

   public XmapStep(int targetMapId, int targetNpcId, int[] selects, int dir) {
      this.mapId = targetMapId;
      this.npcId = targetNpcId;
      this.menuSelects = selects;
      this.waypointDir = dir;
   }

   public String getMapName() {
      return TileMap.mapNames[this.mapId];
   }

   public static int findGroundY(int x) {
      int i = 50;
      int j = 0;

      while (j < 30) {
         j++;
         i += 24;
         if (TileMap.tileTypeAt(x, i, 2)) {
            if (i % 24 != 0) {
               i -= i % 24;
            }
            break;
         }
      }

      return i;
   }
}
