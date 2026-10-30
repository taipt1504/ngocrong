package nro.effect;

import nro.GameCanvas;
import nro.gfx.SmallImage;
import nro.gfx.mGraphics;
import nro.model.Char;
import nro.model.Mob;
import nro.screen.GameScr;

public final class ServerEffect extends Effect2 {
   public short loopCount = 0;
   public long endTime = 0L;
   public int y;
   public int i0;
   public Mob m;
   public EffectCharPaint eff;
   public int x;
   public int trans;
   public Char c;

   public final void paint(mGraphics g) {
      if (mGraphics.zoomLevel == 1) {
         GameScr.countEff++;
      }

      if (GameScr.countEff < 11) {
         if (this.c != null) {
            this.x = this.c.cx;
            this.y = this.c.cy + GameCanvas.transY;
         }

         if (this.m != null) {
            this.x = this.m.x;
            this.y = this.m.y + GameCanvas.transY;
         }

         int i = this.x + this.eff.arrEfInfo[this.i0].dx;
         int j = this.y + this.eff.arrEfInfo[this.i0].dy;
         if (GameCanvas.isPaint(i, j)) {
            SmallImage.drawSmallImage(g, this.eff.arrEfInfo[this.i0].idImg, i, j, this.trans, 3);
         }
      }
   }

   public static void addServerEffect(int id, Char character, int loops) {
      ServerEffect servereffect;
      (servereffect = new ServerEffect()).eff = GameScr.efs[id - 1];
      servereffect.c = character;
      servereffect.loopCount = (short)loops;
      Effect2.vEffect2.addElement(servereffect);
   }

   public static void addServerEffect(int id, Mob mob, int loops) {
      ServerEffect servereffect;
      (servereffect = new ServerEffect()).eff = GameScr.efs[id - 1];
      servereffect.m = mob;
      servereffect.loopCount = 1;
      Effect2.vEffect2.addElement(servereffect);
   }

   public static void addServerEffect(int id, int cx, int cy, int loops, int transform) {
      ServerEffect servereffect;
      (servereffect = new ServerEffect()).eff = GameScr.efs[id - 1];
      servereffect.x = cx;
      servereffect.y = cy;
      servereffect.loopCount = 1;
      servereffect.trans = transform;
      Effect2.vEffect2.addElement(servereffect);
   }

   public final void update() {
      this.i0++;
      if (this.i0 >= this.eff.arrEfInfo.length) {
         this.loopCount--;
         if (this.loopCount <= 0) {
            Effect2.vEffect2.removeElement(this);
         } else {
            this.i0 = 0;
         }
      }

      if (GameCanvas.gameTick % 11 == 0 && this.c != null && this.c != Char.myCharz() && !GameScr.vCharInMap.contains(this.c)) {
         Effect2.vEffect2.removeElement(this);
      }
   }

   public static void addServerEffect(int id, int cx, int cy, int loops) {
      ServerEffect servereffect;
      (servereffect = new ServerEffect()).eff = GameScr.efs[id - 1];
      servereffect.x = cx;
      servereffect.y = cy;
      servereffect.loopCount = (short)loops;
      Effect2.vEffect2.addElement(servereffect);
   }
}
