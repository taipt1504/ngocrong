package nro.mod.auto;

import nro.GameCanvas;
import nro.effect.ServerEffect;
import nro.ui.Info;
import nro.util.Res;

public final class PetFollow {
   public int fimg;
   public int wimg;
   public int himg;
   public int[] frame;
   public int f;
   public int cmdx;
   public int cmtoX;
   public int count;
   public int cmvx;
   public int cmx;
   public int cmy;
   public int dir;
   public int cmvy;
   public int cmdy;
   public short smallID;
   public int cmtoY;

   public PetFollow() {
      new Info();
      this.fimg = -1;
      this.wimg = 0;
      this.himg = 0;
      this.frame = new int[]{0, 1, 2, 1};
      this.f = Res.random(0, 3);
   }

   public final void remove() {
      ServerEffect.addServerEffect(60, this.cmx, this.cmy + 3 + (GameCanvas.gameTick % 10 > 5 ? 1 : 0), 1);
   }

   public final void SetImg(int imgId, int[] frames, int imgW, int imgH) {
      if (imgId > 0) {
         this.fimg = imgId;
         this.frame = frames;
         this.wimg = imgW;
         this.himg = imgH;
      }
   }
}
