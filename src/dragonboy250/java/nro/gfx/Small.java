package nro.gfx;

import javax.microedition.lcdui.Image;
import nro.GameCanvas;

public final class Small {
   public Image img;
   public int id;
   public int timePaint;
   public int timeUpdate;

   public final void paint(mGraphics g, int transform, int f, int x, int y, int w, int h, int anchor) {
      mGraphics mgraphicsx = g;
      boolean flag = false;
      int i = anchor;
      anchor = h;
      h = w;
      w = y;
      y = x;
      x = f;
      f = transform;
      mGraphics mgraphicsx2 = mgraphicsx;
      if (mGraphics.getImageWidth(this.img) != 1) {
         mgraphicsx2._drawRegion(this.img, 0, x * h, h, anchor, f, y, w, i);
         if (GameCanvas.gameTick % 1000 == 0) {
            this.timePaint++;
            this.timeUpdate = this.timePaint;
         }
      }
   }

   public Small(Image image, int smallId) {
      this.img = image;
      this.id = smallId;
      this.timePaint = 0;
      this.timeUpdate = 0;
   }

   public final void paint(mGraphics g, int transform, int x, int y, int anchor) {
      mGraphics mgraphicsx = g;
      boolean flag = false;
      int i = anchor;
      anchor = y;
      y = x;
      x = transform;
      mGraphics mgraphicsx3 = mgraphicsx;
      mgraphicsx3._drawRegion(this.img, 0, 0, mGraphics.getImageWidth(this.img), mGraphics.getImageHeight(this.img), x, y, anchor, i);
      if (GameCanvas.gameTick % 1000 == 0) {
         this.timePaint++;
         this.timeUpdate = this.timePaint;
      }
   }
}
