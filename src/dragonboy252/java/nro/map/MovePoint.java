package nro.map;

public final class MovePoint {
   public int xEnd;
   public int yEnd;
   public int status;

   public MovePoint(int x, int y, int moveStatus, int dir) {
      this.xEnd = x;
      this.yEnd = y;
      this.status = moveStatus;
   }

   public MovePoint(int x, int y) {
      this.xEnd = x;
      this.yEnd = y;
   }
}
