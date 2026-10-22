package nro.effect;

import nro.gfx.SmallImage;
import nro.gfx.mGraphics;
import nro.model.Char;
import nro.util.Res;

public final class Arrow {
   public static byte[] FRAME = new byte[]{0, 1, 2, 1, 0, 1, 2, 1, 0, 1, 2, 1, 0, 1, 2, 1, 0, 1, 2, 1, 0, 1, 2, 1, 0};
   public static int[] ARROWINDEX = new int[]{0, 15, 37, 52, 75, 105, 127, 142, 165, 195, 217, 232, 255, 285, 307, 322, 345, 370};
   public static int[] TRANSFORM = new int[]{0, 0, 0, 7, 6, 6, 6, 2, 2, 3, 3, 4, 5, 5, 5, 1};
   public int life = 0;
   public Arrowpaint arrp = null;
   public Char owner;
   public int x;
   public int vy;
   public int ax;
   public int adx;
   public int ay;
   public int ady;
   public int targetX;
   public int ayTo;

   public void endArrow() {
      this.owner.arr = null;
      this.x = this.ay = this.targetX = this.ayTo = this.ax = this.vy = this.adx = this.ady = 0;
      this.owner.setAttack();
   }

   public Arrow(Char ownerChar, Arrowpaint arrowPaint) {
      this.owner = ownerChar;
      this.arrp = arrowPaint;
   }

   public final void paint(mGraphics g) {
      int i = this.targetX - this.x;
      int j = this.ayTo - this.ay;
      i = Res.angle(i, -j);
      j = 0;

      int b0;
      while (true) {
         if (j >= ARROWINDEX.length - 1) {
            b0 = 0;
            break;
         }

         if (i >= ARROWINDEX[j] && i <= ARROWINDEX[j + 1]) {
            b0 = (j >= 16 ? 0 : j);
            break;
         }

         j++;
      }

      int b1 = b0;
      SmallImage.drawSmallImage(g, this.arrp.imgId[FRAME[b1]], this.x, this.ay, TRANSFORM[b1], 3);
   }

   public final void update() {
      if (this.owner.mobFocus != null || this.owner.charFocus != null) {
         if (this.owner.mobFocus != null) {
            this.targetX = this.owner.mobFocus.x;
            this.ayTo = this.owner.mobFocus.y - this.owner.mobFocus.h / 4;
         } else if (this.owner.charFocus != null) {
            this.targetX = this.owner.charFocus.cx;
            this.ayTo = this.owner.charFocus.cy - this.owner.charFocus.ch / 4;
         }

         int i = this.targetX - this.x;
         int j = this.ayTo - this.ay;
         int k = 4;
         if (i + j < 60) {
            k = 3;
         } else if (i + j < 30) {
            k = 2;
         }

         if (this.x != this.targetX) {
            if (i > 0 && i < 5) {
               this.x = this.targetX;
            } else if (i < 0 && i > -5) {
               this.x = this.targetX;
            } else {
               this.ax = this.targetX - this.x << 2;
               this.adx = this.adx + this.ax;
               this.x = this.x + (this.adx >> k);
               this.adx &= 15;
            }
         }

         if (this.ay != this.ayTo) {
            if (j > 0 && j < 5) {
               this.ay = this.ayTo;
            } else if (j < 0 && j > -5) {
               this.ay = this.ayTo;
            } else {
               this.vy = this.ayTo - this.ay << 2;
               this.ady = this.ady + this.vy;
               this.ay = this.ay + (this.ady >> k);
               this.ady &= 15;
            }
         }

         i = 0;
         j = 0;
         k = 0;
         int l = 0;
         if (this.owner.mobFocus != null) {
            i = this.targetX - this.owner.mobFocus.w / 4;
            k = this.targetX + this.owner.mobFocus.w / 4;
            j = this.ayTo - this.owner.mobFocus.h / 4;
            l = this.ayTo + this.owner.mobFocus.h / 4;
         } else if (this.owner.charFocus != null) {
            i = this.targetX - this.owner.charFocus.cw / 4;
            k = this.targetX + this.owner.charFocus.cw / 4;
            j = this.ayTo - this.owner.charFocus.ch / 4;
            l = this.ayTo + this.owner.charFocus.ch / 4;
         }

         if (this.life > 0) {
            this.life--;
         }

         if (this.life != 0 && (this.x < i || this.x > k || this.ay < j || this.ay > l)) {
            return;
         }
      }

      this.endArrow();
   }
}
