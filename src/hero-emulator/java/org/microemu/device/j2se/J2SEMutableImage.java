package org.microemu.device.j2se;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.awt.image.PixelGrabber;
import org.microemu.device.MutableImage;
import org.microemu.log.Logger;

public class J2SEMutableImage extends MutableImage {
   public PixelGrabber grabber = null;
   public BufferedImage img;
   public int[] pixels;

   @Override
   public int getWidth() {
      return this.img.getWidth();
   }

   public Image getImage() {
      return this.img;
   }

   @Override
   public void getRGB(int[] argb, int offset, int scanlength, int x, int y, int width, int height) {
      if (width > 0 && height > 0) {
         if (x < 0 || y < 0 || x + width > this.getWidth() || y + height > this.getHeight()) {
            throw new IllegalArgumentException("Specified area exceeds bounds of image");
         }

         if ((scanlength < 0 ? -scanlength : scanlength) < width) {
            throw new IllegalArgumentException("abs value of scanlength is less than width");
         }

         if (argb == null) {
            throw new NullPointerException("null rgbData");
         }

         if (offset < 0 || offset + width > argb.length) {
            throw new ArrayIndexOutOfBoundsException();
         }

         if (scanlength < 0) {
            if (offset + scanlength * (height - 1) < 0) {
               throw new ArrayIndexOutOfBoundsException();
            }
         } else if (offset + scanlength * (height - 1) + width > argb.length) {
            throw new ArrayIndexOutOfBoundsException();
         }

         try {
            new PixelGrabber(this.img, x, y, width, height, argb, offset, scanlength).grabPixels();
         } catch (InterruptedException interruptedexception) {
            Logger.error(interruptedexception);
         }
      }
   }

   public J2SEMutableImage(int width, int height) {
      this.img = new BufferedImage(width, height, 1);
      Graphics graphics;
      (graphics = this.img.getGraphics()).setColor(Color.WHITE);
      graphics.fillRect(0, 0, width, height);
   }

   @Override
   public javax.microedition.lcdui.Graphics getGraphics() {
      Graphics2D graphics2d;
      (graphics2d = (Graphics2D)this.img.getGraphics()).setClip(0, 0, this.getWidth(), this.getHeight());
      J2SEDisplayGraphics j2sedisplaygraphics;
      (j2sedisplaygraphics = new J2SEDisplayGraphics(graphics2d, this)).setColor(0);
      j2sedisplaygraphics.translate(-j2sedisplaygraphics.getTranslateX(), -j2sedisplaygraphics.getTranslateY());
      return j2sedisplaygraphics;
   }

   @Override
   public int[] getData() {
      if (this.grabber == null) {
         this.pixels = new int[this.getWidth() * this.getHeight()];
         this.grabber = new PixelGrabber(this.img, 0, 0, this.getWidth(), this.getHeight(), this.pixels, 0, this.getWidth());
      }

      try {
         this.grabber.grabPixels();
      } catch (InterruptedException interruptedexception) {
         Logger.error(interruptedexception);
      }

      return this.pixels;
   }

   @Override
   public int getHeight() {
      return this.img.getHeight();
   }

   public MutableImage scale(int zoom) {
      BufferedImage bufferedimage;
      Graphics2D graphics2d;
      (graphics2d = (bufferedimage = new BufferedImage(this.img.getWidth() * zoom, this.img.getHeight() * zoom, this.img.getType())).createGraphics())
         .scale(zoom, zoom);
      graphics2d.drawImage(this.img, 0, 0, (ImageObserver)null);
      J2SEMutableImage j2semutableimage;
      (j2semutableimage = new J2SEMutableImage(bufferedimage.getWidth(), bufferedimage.getHeight())).img = bufferedimage;
      return j2semutableimage;
   }

   @Override
   public boolean isMutable() {
      return true;
   }
}
