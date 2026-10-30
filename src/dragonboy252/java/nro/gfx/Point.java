package nro.gfx;

public final class Point {
   public boolean isRemove = false;
   public boolean isStarted = false;
   public boolean isArrived = false;
   public byte[] dirIndexByAngle = new byte[]{12, 11, 10, 9, 8, 7, 6, 5, 4, 3, 2, 1, 0, 23, 22, 21, 20, 19, 18, 17, 16, 15, 14, 13};
   public byte[] frameRowByDir = new byte[]{0, 0, 2, 1, 1, 2, 0, 0, 2, 1, 1, 2, 0, 0, 2, 1, 1, 2, 0, 0, 2, 1, 1, 2};
   public byte[] transformByDir = new byte[]{2, 2, 3, 3, 3, 4, 5, 5, 5, 5, 5, 1, 0, 0, 0, 0, 0, 7, 6, 6, 6, 6, 6, 2};
   public FrameImage fraImgSubEff;
   public int f;
   public int id;
   public int y;
   public int vy;
   public byte type;
   public int speed;
   public int toX;
   public FrameImage fraImgEff;
   public int vx;
   public int toY;
   public int x;
   public int delay;
   public int dir;

   public final void paint_Arrow(mGraphics g, FrameImage frm, int anchor, boolean isCountFr) {
      if (frm != null) {
         if ((anchor = frm.nFrame / 3) <= 0) {
            anchor = 1;
         }

         int i;
         if (frm.nFrame > 3) {
            i = this.f / 3 % 2 == 0 ? 0 : 3;
         } else {
            i = this.f % anchor;
         }

         anchor = anchor * this.frameRowByDir[this.dir] + i;
         if (frm.nFrame < 3) {
            anchor = this.f / 3 % frm.nFrame;
         }

         frm.drawFrame(anchor, this.x, this.y, this.transformByDir[this.dir], 3, g);
      }
   }

   public final void update() {
      this.f++;
      this.x = this.x + this.vx;
      this.y = this.y + this.vy;
   }

   public final int setFrameAngle(int goc) {
      int b0;
      if (goc > 15 && goc <= 345) {
         if ((b0 = (goc - 15) / 15 + 1) > 24) {
            b0 = 24;
         }

         b0 = this.dirIndexByAngle[b0];
      } else {
         b0 = 12;
      }

      return b0;
   }
}
