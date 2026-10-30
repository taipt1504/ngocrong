package nro.mod.xmap;

public class PathNode {
   public int tileX;
   public int tileY;
   public double hCost;
   public PathNode parent;
   public double gCost;

   public int hashCode() {
      return this.tileX * 10000 + this.tileY;
   }

   public boolean equals(Object obj) {
      if (!(obj instanceof PathNode)) {
         return false;
      }

      PathNode pathnode = (PathNode)obj;
      return this.tileX == pathnode.tileX && this.tileY == pathnode.tileY;
   }

   public double fCost() {
      return this.gCost + this.hCost;
   }

   public PathNode(int tx, int ty) {
      this.tileX = tx;
      this.tileY = ty;
   }
}
