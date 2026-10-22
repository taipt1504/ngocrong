package nro.mod.xmap;

import java.util.Hashtable;
import java.util.Vector;
import nro.map.MovePoint;
import nro.map.TileMap;
import nro.util.MyVector;

public class PathFinder {
   public static MyVector buildPath(PathNode endNode, int targetX, int targetY) {
      MyVector myvector = new MyVector("path");

      for (PathNode pathnode = endNode; pathnode != null; pathnode = pathnode.parent) {
         myvector.addElement(new MovePoint(pathnode.tileX * 24 + 12, (pathnode.tileY + 1) * 24 - 2));
      }

      MyVector myvector1 = new MyVector("path");

      for (int i = myvector.size() - 1; i >= 0; i--) {
         myvector1.addElement(myvector.elementAt(i));
      }

      if (myvector1.size() > 0) {
         myvector1.removeElementAt(myvector1.size() - 1);
      }

      myvector1.addElement(new MovePoint(targetX, targetY));
      return myvector1;
   }

   public static boolean isWalkableTile(int tileX, int tileY) {
      if (tileX >= 0 && tileX < TileMap.tmw && tileY >= 1 && tileY < TileMap.tmh) {
         int i = tileY * 24 + 12;
         int j = (tileY - 1) * 24 + 12;
         int k = tileX * 24 + 6;
         int l = tileX * 24 + 12;
         int i1 = tileX * 24 + 18;
         return !isSolidAt(k, i) && !isSolidAt(l, i) && !isSolidAt(i1, i) && !isSolidAt(k, j) && !isSolidAt(l, j) && !isSolidAt(i1, j);
      } else {
         return false;
      }
   }

   public static boolean hasLineOfSight(int x1, int y1, int x2, int y2) {
      int i = x1 / 24;
      int j = (y1 - 1) / 24;
      int k = x2 / 24;
      int l = (y2 - 1) / 24;
      int i1 = Math.abs(k - i);
      int j1 = Math.abs(l - j);
      int k1 = i < k ? 1 : -1;
      int l1 = j < l ? 1 : -1;
      int i2 = i1 - j1;
      int j2 = i;
      int k2 = j;

      while (isWalkableTile(j2, k2)) {
         if (j2 == k && k2 == l) {
            return true;
         }

         int l2 = 2 * i2;
         if (l2 > -j1) {
            i2 -= j1;
            j2 += k1;
         }

         if (l2 < i1) {
            i2 += i1;
            k2 += l1;
         }
      }

      return false;
   }

   public static double distance(int x1, int y1, int x2, int y2) {
      return Math.sqrt((x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2));
   }

   public static MyVector findPath(int startX, int startY, int targetX, int targetY) {
      int i = startX / 24;
      int j = (startY - 1) / 24;
      int k = targetX / 24;
      int l = (targetY - 1) / 24;
      if (!isWalkableTile(k, l)) {
         boolean flag = false;

         for (int i1 = 1; i1 <= 5; i1++) {
            for (int j1 = -i1; j1 <= i1; j1++) {
               for (int k1 = -i1; k1 <= i1; k1++) {
                  if ((Math.abs(j1) == i1 || Math.abs(k1) == i1) && isWalkableTile(k + j1, l + k1)) {
                     k += j1;
                     l += k1;
                     flag = true;
                     break;
                  }
               }

               if (flag) {
                  break;
               }
            }

            if (flag) {
               break;
            }
         }
      }

      if (i == k && j == l) {
         MyVector myvector = new MyVector("path");
         myvector.addElement(new MovePoint(targetX, targetY));
         return myvector;
      }

      Vector vector = new Vector();
      Hashtable hashtable = new Hashtable();
      PathNode pathnode3 = new PathNode(i, j);
      pathnode3.gCost = 0.0;
      pathnode3.hCost = distance(i, j, k, l);
      vector.addElement(pathnode3);
      hashtable.put(new Integer(i * 10000 + j), pathnode3);
      int l2 = 0;

      while (!vector.isEmpty() && l2 < 1500) {
         l2++;
         int l1 = 0;
         PathNode pathnode = (PathNode)vector.elementAt(0);

         for (int i2 = 1; i2 < vector.size(); i2++) {
            PathNode pathnode1 = (PathNode)vector.elementAt(i2);
            if (pathnode1.fCost() < pathnode.fCost()) {
               pathnode = pathnode1;
               l1 = i2;
            }
         }

         vector.removeElementAt(l1);
         if (pathnode.tileX == k && pathnode.tileY == l) {
            return buildPath(pathnode, targetX, targetY);
         }

         for (int i3 = -1; i3 <= 1; i3++) {
            for (int j3 = -1; j3 <= 1; j3++) {
               if (i3 != 0 || j3 != 0) {
                  int j2 = pathnode.tileX + i3;
                  int k2 = pathnode.tileY + j3;
                  if (isWalkableTile(j2, k2)
                     && (i3 == 0 || j3 == 0 || isWalkableTile(pathnode.tileX + i3, pathnode.tileY) && isWalkableTile(pathnode.tileX, pathnode.tileY + j3))) {
                     Integer integer = new Integer(j2 * 10000 + k2);
                     PathNode pathnode2 = (PathNode)hashtable.get(integer);
                     double d0 = i3 != 0 && j3 != 0 ? 1.414 : 1.0;
                     double d1 = pathnode.gCost + d0;
                     if (pathnode2 == null) {
                        pathnode2 = new PathNode(j2, k2);
                        pathnode2.gCost = d1;
                        pathnode2.hCost = distance(j2, k2, k, l);
                        pathnode2.parent = pathnode;
                        hashtable.put(integer, pathnode2);
                        vector.addElement(pathnode2);
                     } else if (d1 < pathnode2.gCost) {
                        pathnode2.gCost = d1;
                        pathnode2.parent = pathnode;
                     }
                  }
               }
            }
         }
      }

      return null;
   }

   public static boolean isSolidAt(int x, int y) {
      return TileMap.tileTypeAt(x, y, 2) || TileMap.tileTypeAt(x, y, 4) || TileMap.tileTypeAt(x, y, 8);
   }
}
