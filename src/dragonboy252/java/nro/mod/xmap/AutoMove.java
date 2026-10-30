package nro.mod.xmap;

import nro.map.MovePoint;
import nro.map.TileMap;
import nro.map.Waypoint;
import nro.mod.TaiptMod;
import nro.model.Char;
import nro.model.Mob;
import nro.net.Service;
import nro.screen.GameScr;
import nro.util.MyVector;

public class AutoMove {
   public static MyVector drawPath = new MyVector("drawPath");
   public static MyVector startPath = new MyVector("startPath");
   public static boolean isMoving = false;
   public static long lastStepTime;
   public static int targetX;
   public static int targetY;

   public static void moveToWaypoint(Waypoint waypoint) {
      if (waypoint != null) {
         int i = waypoint.maxX < 60 ? 15 : (waypoint.minX <= TileMap.pxw - 60 ? (waypoint.minX + waypoint.maxX) / 2 : TileMap.pxw - 15);
         int j = waypoint.maxY;

         for (int k = j; k < j + 48; k++) {
            if (PathFinder.isSolidAt(i, k + 1)) {
               j = k;
               break;
            }
         }

         moveTo(i, j);
      }
   }

   public static void update() {
      if (!TaiptMod.isMeDead()) {
         Char c0 = Char.myCharz();
         if (startPath.size() > 0 && Math.abs(c0.cx - targetX) < 15 && Math.abs(c0.cy - targetY) < 15) {
            clearPath();
         }

         if (c0.vMovePoints.size() > 0 && System.currentTimeMillis() - lastStepTime >= 150L) {
            MovePoint movepoint = (MovePoint)c0.vMovePoints.elementAt(0);
            int i = movepoint.xEnd - c0.cx;
            int j = movepoint.yEnd - c0.cy;
            int k = (int)Math.sqrt(i * i + j * j);
            byte b0 = 48;
            if (k <= b0) {
               c0.cx = movepoint.xEnd;
               c0.cy = movepoint.yEnd;
               c0.vMovePoints.removeElementAt(0);
               if (drawPath.size() > 0) {
                  drawPath.removeElementAt(0);
               }
            } else {
               c0.cx += i * b0 / k;
               c0.cy += j * b0 / k;
            }

            Service.gI().charMove();
            lastStepTime = System.currentTimeMillis();
            c0.currentMovePoint = null;
            if (c0.statusMe != 1 && c0.statusMe != 6) {
               c0.statusMe = 1;
            }
         }
      }
   }

   public static void moveToMob(Mob mob) {
      if (mob != null) {
         moveTo(mob.xFirst, mob.yFirst);
      }
   }

   public static void moveTo(int x, int y) {
      Char c0 = Char.myCharz();
      if (x != targetX || y != targetY || c0.vMovePoints.size() <= 0) {
         MyVector myvector = PathFinder.findPath(c0.cx, c0.cy, x, y);
         if (myvector != null && myvector.size() > 0) {
            targetX = x;
            targetY = y;
            clearPath();
            if (myvector.size() > 2) {
               int i = 0;

               while (i < myvector.size() - 2) {
                  MovePoint movepoint = (MovePoint)myvector.elementAt(i);
                  MovePoint movepoint1 = (MovePoint)myvector.elementAt(i + 2);
                  if (PathFinder.hasLineOfSight(movepoint.xEnd, movepoint.yEnd, movepoint1.xEnd, movepoint1.yEnd)) {
                     myvector.removeElementAt(i + 1);
                  } else {
                     i++;
                  }
               }
            }

            for (int j = 0; j < myvector.size(); j++) {
               MovePoint movepoint2 = (MovePoint)myvector.elementAt(j);
               c0.vMovePoints.addElement(movepoint2);
               drawPath.addElement(movepoint2);
               startPath.addElement(movepoint2);
            }

            if (c0.statusMe == 1 || c0.statusMe == 5 || c0.statusMe == 4) {
               c0.statusMe = 2;
            }

            isMoving = true;
         } else {
            GameScr.info1.addInfo("Không tìm thấy đường đi!", 0);
            c0.currentMovePoint = new MovePoint(x, y);
            isMoving = false;
         }
      }
   }

   public static void clearPath() {
      targetX = -1;
      targetY = -1;
      drawPath.removeAllElements();
      startPath.removeAllElements();
      Char.myCharz().vMovePoints.removeAllElements();
      isMoving = false;
   }
}
