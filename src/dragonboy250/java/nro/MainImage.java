package nro;

import javax.microedition.lcdui.Image;

public final class MainImage {
   public long count = -1L;
   public int timeImageNull = 0;
   public byte nFrame = 1;
   public Image img;

   public MainImage() {
      mSystem.currentTimeMillis();
   }

   public MainImage(Image image, byte frameCount) {
      mSystem.currentTimeMillis();
      this.img = image;
      this.count = 0L;
      this.nFrame = frameCount;
   }
}
