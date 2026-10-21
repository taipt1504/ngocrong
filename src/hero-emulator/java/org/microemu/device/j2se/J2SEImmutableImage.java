package org.microemu.device.j2se;

import emu.J2SEImmutableImageHeightObserver;
import emu.J2SEImmutableImageWidthObserver;
import java.awt.Toolkit;
import java.awt.image.PixelGrabber;
import javax.microedition.lcdui.Image;
import org.microemu.log.Logger;

public class J2SEImmutableImage extends Image {
   public java.awt.Image img;
   public int width;
   public int height;

   public J2SEImmutableImage(J2SEMutableImage mutableImage) {
      this.img = Toolkit.getDefaultToolkit().createImage(mutableImage.getImage().getSource());
      this.width = -1;
      this.height = -1;
   }

   @Override
   public int getWidth() {
      if (this.width == -1) {
         J2SEImmutableImageWidthObserver j2seimmutableimagewidthobserver;
         synchronized (j2seimmutableimagewidthobserver = new J2SEImmutableImageWidthObserver(this)) {
            try {
               this.width = this.img.getWidth(j2seimmutableimagewidthobserver);
            } catch (NullPointerException nullpointerexception) {
            }

            if (this.width == -1) {
               try {
                  j2seimmutableimagewidthobserver.wait();
               } catch (InterruptedException interruptedexception) {
               }
            }
         }
      }

      return this.width;
   }

   @Override
   public int getHeight() {
      if (this.height == -1) {
         J2SEImmutableImageHeightObserver j2seimmutableimageheightobserver;
         synchronized (j2seimmutableimageheightobserver = new J2SEImmutableImageHeightObserver(this)) {
            try {
               this.height = this.img.getHeight(j2seimmutableimageheightobserver);
            } catch (NullPointerException nullpointerexception) {
            }

            if (this.height == -1) {
               try {
                  j2seimmutableimageheightobserver.wait();
               } catch (InterruptedException interruptedexception) {
               }
            }
         }
      }

      return this.height;
   }

   public static int setWidth(J2SEImmutableImage image, int newWidth) {
      return image.width = newWidth;
   }

   @Override
   public void getRGB(int[] argb, int offset, int scanlength, int x, int y, int regionWidth, int regionHeight) {
      if (regionWidth > 0 && regionHeight > 0) {
         if (x < 0 || y < 0 || x + regionWidth > this.getWidth() || y + regionHeight > this.getHeight()) {
            throw new IllegalArgumentException("Specified area exceeds bounds of image");
         }

         if ((scanlength < 0 ? -scanlength : scanlength) < regionWidth) {
            throw new IllegalArgumentException("abs value of scanlength is less than width");
         }

         if (argb == null) {
            throw new NullPointerException("null rgbData");
         }

         if (offset < 0 || offset + regionWidth > argb.length) {
            throw new ArrayIndexOutOfBoundsException();
         }

         if (scanlength < 0) {
            if (offset + scanlength * (regionHeight - 1) < 0) {
               throw new ArrayIndexOutOfBoundsException();
            }
         } else if (offset + scanlength * (regionHeight - 1) + regionWidth > argb.length) {
            throw new ArrayIndexOutOfBoundsException();
         }

         try {
            new PixelGrabber(this.img, x, y, regionWidth, regionHeight, argb, offset, scanlength).grabPixels();
         } catch (InterruptedException interruptedexception) {
            Logger.error(interruptedexception);
         }
      }
   }

   public static int setHeight(J2SEImmutableImage image, int newHeight) {
      return image.height = newHeight;
   }

   public java.awt.Image getImage() {
      return this.img;
   }

   public J2SEImmutableImage(java.awt.Image awtImage) {
      this.img = awtImage;
      this.width = -1;
      this.height = -1;
   }
}
