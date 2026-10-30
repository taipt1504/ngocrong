package nro.gfx;

public final class Line {
   public boolean is2Line = false;
   public int y0;
   public int x1;
   public int x0;
   public int vx;
   public int vy;
   public int f;
   public int y1;

   public final void setLine(int startX, int startY, int endX, int endY, int velX, int velY, boolean isDoubleLine) {
      this.x0 = startX;
      this.y0 = startY;
      this.x1 = endX;
      this.y1 = endY;
      this.vx = velX;
      this.vy = velY;
      this.is2Line = isDoubleLine;
   }
}
