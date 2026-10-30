package nro.map;

public final class Position {
   public int x;
   public int y;
   public int frame;
   public int delay;
   public int count;

   public Position() {
      this.x = 0;
      this.y = 0;
   }

   public Position(int posX, int posY) {
      this.x = posX;
      this.y = posY;
   }
}
