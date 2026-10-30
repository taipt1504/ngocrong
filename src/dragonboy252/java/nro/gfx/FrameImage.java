package nro.gfx;

import javax.microedition.lcdui.Image;
import nro.effect.Effect_End;

public final class FrameImage {
   public Image imgFrame;
   public int frameWidth;
   public int frameHeight;
   public int nFrame;

   public final void drawFrame(int idx, int x, int y, int trans, int anchor, mGraphics g) {
      try {
         if (this.imgFrame != null) {
            if (idx > this.nFrame) {
               idx = this.nFrame;
            }

            g.drawRegion(this.imgFrame, 0, idx * this.frameHeight, this.frameWidth, this.frameHeight, trans, x, y, anchor);
            return;
         }
      } catch (Exception exception) {
      }
   }

   public FrameImage(Image img, int width, int height) {
      if (img != null) {
         this.imgFrame = img;
         this.frameWidth = width;
         this.frameHeight = height;
         this.nFrame = img.getHeight() / height;
         if (this.nFrame <= 0) {
            this.nFrame = 1;
         }
      }
   }

   public FrameImage(int effId) {
      Image image;
      if ((image = Effect_End.getImage(effId)) != null) {
         this.imgFrame = image;
         this.frameWidth = Effect_End.arrInfoEff[effId][0];
         this.frameHeight = Effect_End.arrInfoEff[effId][1] / Effect_End.arrInfoEff[effId][2];
         this.nFrame = Effect_End.arrInfoEff[effId][2];
      }
   }
}
