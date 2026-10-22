package nro.effect;

import nro.gfx.SmallImage;
import nro.gfx.mGraphics;
import nro.screen.GameScr;

public final class ServerEffect2 extends Effect2 {
   public short loopCount = 0;
   public long endTime = 0L;
   public EffectCharPaint eff;
   public int y;
   public int x;
   public int i0;

   public final void update() {
      this.i0++;
      if (this.i0 >= this.eff.arrEfInfo.length) {
         this.loopCount--;
         if (this.loopCount <= 0) {
            Effect2.vEffect3.removeElement(this);
            return;
         }

         this.i0 = 0;
      }
   }

   public static void addServerEffect(int effId, int posX, int posY, int loops) {
      ServerEffect2 servereffect2;
      (servereffect2 = new ServerEffect2()).eff = GameScr.efs[effId - 1];
      servereffect2.x = posX;
      servereffect2.y = posY;
      servereffect2.loopCount = 2;
      Effect2.vEffect3.addElement(servereffect2);
   }

   public final void paint(mGraphics g) {
      if (mGraphics.zoomLevel == 1) {
         GameScr.countEff++;
      }

      if (GameScr.countEff < 8) {
         int i = this.x + this.eff.arrEfInfo[this.i0].dx;
         int j = this.y + this.eff.arrEfInfo[this.i0].dy;
         SmallImage.drawSmallImage(g, this.eff.arrEfInfo[this.i0].idImg, i, j, 0, 3);
      }
   }
}
