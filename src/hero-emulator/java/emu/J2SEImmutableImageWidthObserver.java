package emu;

import java.awt.Image;
import java.awt.image.ImageObserver;
import org.microemu.device.j2se.J2SEImmutableImage;

public final class J2SEImmutableImageWidthObserver implements ImageObserver {
   public final J2SEImmutableImage image;

   public J2SEImmutableImageWidthObserver(J2SEImmutableImage targetImage) {
      this.image = targetImage;
   }

   @Override
   public final boolean imageUpdate(Image img, int infoflags, int x, int y, int width, int height) {
      if ((infoflags & 2) != 0) {
         J2SEImmutableImage.setHeight(this.image, height);
      }

      if ((infoflags & 1) != 0) {
         synchronized (this) {
            J2SEImmutableImage.setWidth(this.image, width);
            this.notify();
            return false;
         }
      } else {
         return true;
      }
   }
}
