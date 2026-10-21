package org.microemu.app.capture;

import emu.LZWEncoder;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferByte;
import java.awt.image.ImageObserver;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class AnimatedGifEncoder {
   public Color transparent = null;
   public int repeat = -1;
   public int delay = 0;
   public boolean started = false;
   public boolean[] usedEntry = new boolean[256];
   public int palSize = 7;
   public int dispose = -1;
   public boolean closeStream = false;
   public boolean firstFrame = true;
   public boolean sizeSet = false;
   public int sample = 10;
   public int width;
   public int height;
   public int colorDepth;
   public OutputStream out;
   public byte[] pixels;
   public int transIndex;
   public byte[] colorTab;
   public byte[] indexedPixels;
   public BufferedImage image;

   public boolean addFrame(BufferedImage im) {
      if (im != null && this.started) {
         boolean flag = true;

         try {
            if (!this.sizeSet) {
               this.setSize(im.getWidth(), im.getHeight());
            }

            this.image = im;
            this.getImagePixels();
            this.analyzePixels();
            if (this.firstFrame) {
               this.writeLSD();
               this.writePalette();
               if (this.repeat >= 0) {
                  this.writeNetscapeExt();
               }
            }

            this.writeGraphicCtrlExt();
            this.writeImageDesc();
            if (!this.firstFrame) {
               this.writePalette();
            }

            this.writePixels();
            this.firstFrame = false;
         } catch (IOException ioexception) {
            flag = false;
         }

         return flag;
      } else {
         return false;
      }
   }

   public void writeLSD() throws IOException {
      this.writeShort(this.width);
      this.writeShort(this.height);
      this.out.write(240 | this.palSize);
      this.out.write(0);
      this.out.write(0);
   }

   public void writeNetscapeExt() throws IOException {
      this.out.write(33);
      this.out.write(255);
      this.out.write(11);
      this.writeString("NETSCAPE2.0");
      this.out.write(3);
      this.out.write(1);
      this.writeShort(this.repeat);
      this.out.write(0);
   }

   public void setDispose(int code) {
      if (code >= 0) {
         this.dispose = code;
      }
   }

   public void analyzePixels() {
      int i;
      int j = (i = this.pixels.length) / 3;
      this.indexedPixels = new byte[j];
      NeuQuant neuquant = new NeuQuant(this.pixels, i, this.sample);
      this.colorTab = neuquant.process();

      for (byte b0 = 0; b0 < this.colorTab.length; b0 += 3) {
         byte b1 = this.colorTab[b0];
         byte[] abyte = this.colorTab;
         abyte[b0] = abyte[b0 + 2];
         this.colorTab[b0 + 2] = (byte)b1;
         this.usedEntry[b0 / 3] = false;
      }

      int k = 0;

      for (int l = 0; l < j; l++) {
         int i1 = neuquant.map(this.pixels[k++] & 255, this.pixels[k++] & 255, this.pixels[k++] & 255);
         this.usedEntry[i1] = true;
         this.indexedPixels[l] = (byte)i1;
      }

      this.pixels = null;
      this.colorDepth = 8;
      this.palSize = 7;
      if (this.transparent != null) {
         this.transIndex = this.findClosest(this.transparent);
      }
   }

   public int findClosest(Color c) {
      if (this.colorTab == null) {
         return -1;
      }

      int i = c.getRed();
      int j = c.getGreen();
      int k = c.getBlue();
      int l = 0;
      int i1 = 16777216;
      int j1 = this.colorTab.length;

      for (int k1 = 0; k1 < j1; k1++) {
         int l1 = i - (this.colorTab[k1++] & 255);
         int i2 = j - (this.colorTab[k1++] & 255);
         int j2 = k - (this.colorTab[k1] & 255);
         l1 = l1 * l1 + i2 * i2 + j2 * j2;
         i2 = k1 / 3;
         if (this.usedEntry[i2] && l1 < i1) {
            i1 = l1;
            l = i2;
         }
      }

      return l;
   }

   public void writeImageDesc() throws IOException {
      this.out.write(44);
      this.writeShort(0);
      this.writeShort(0);
      this.writeShort(this.width);
      this.writeShort(this.height);
      if (this.firstFrame) {
         this.out.write(0);
      } else {
         this.out.write(128 | this.palSize);
      }
   }

   public void writeGraphicCtrlExt() throws IOException {
      this.out.write(33);
      this.out.write(249);
      this.out.write(4);
      byte b0;
      int i;
      if (this.transparent == null) {
         b0 = 0;
         i = 0;
      } else {
         b0 = 1;
         i = 2;
      }

      if (this.dispose >= 0) {
         i = this.dispose & 7;
      }

      i <<= 2;
      this.out.write(0 | i | b0);
      this.writeShort(this.delay);
      this.out.write(this.transIndex);
      this.out.write(0);
   }

   public void setFrameRate(float fps) {
      if (fps != 0.0F) {
         this.delay = Math.round(100.0F / fps);
      }
   }

   public boolean start(String file) {
      boolean flag;
      try {
         this.out = new BufferedOutputStream(new FileOutputStream(file));
         flag = this.start(this.out);
         this.closeStream = true;
      } catch (IOException ioexception) {
         flag = false;
      }

      return this.started = flag;
   }

   public void setTransparent(Color c) {
      this.transparent = c;
   }

   public void writeString(String s) throws IOException {
      for (int i = 0; i < s.length(); i++) {
         this.out.write((byte)s.charAt(i));
      }
   }

   public boolean start(OutputStream os) {
      if (os == null) {
         return false;
      }

      boolean flag = true;
      this.closeStream = false;
      this.out = os;

      try {
         this.writeString("GIF89a");
      } catch (IOException ioexception) {
         flag = false;
      }

      return this.started = flag;
   }

   public void setDelay(int ms) {
      this.delay = Math.round(ms / 10.0F);
   }

   public void writeShort(int value) throws IOException {
      this.out.write(value & 0xFF);
      this.out.write(value >> 8 & 0xFF);
   }

   public void writePalette() throws IOException {
      this.out.write(this.colorTab, 0, this.colorTab.length);
      int i = 768 - this.colorTab.length;

      for (int j = 0; j < i; j++) {
         this.out.write(0);
      }
   }

   public void getImagePixels() {
      int i = this.image.getWidth();
      int j = this.image.getHeight();
      int k = this.image.getType();
      if (i != this.width || j != this.height || k != 5) {
         BufferedImage bufferedimage;
         (bufferedimage = new BufferedImage(this.width, this.height, 5)).createGraphics().drawImage(this.image, 0, 0, (ImageObserver)null);
         this.image = bufferedimage;
      }

      this.pixels = ((DataBufferByte)this.image.getRaster().getDataBuffer()).getData();
   }

   public boolean finish() {
      if (!this.started) {
         return false;
      }

      boolean flag = true;
      this.started = false;

      try {
         this.out.write(59);
         this.out.flush();
         if (this.closeStream) {
            this.out.close();
         }
      } catch (IOException ioexception) {
         flag = false;
      }

      this.transIndex = 0;
      this.out = null;
      this.image = null;
      this.pixels = null;
      this.indexedPixels = null;
      this.colorTab = null;
      this.closeStream = false;
      this.firstFrame = true;
      return flag;
   }

   public void setQuality(int quality) {
      if (quality <= 0) {
         quality = 1;
      }

      this.sample = quality;
   }

   public void writePixels() throws IOException {
      new LZWEncoder(this.width, this.height, this.indexedPixels, this.colorDepth).encode(this.out);
   }

   public void setSize(int w, int h) {
      if (!this.started || this.firstFrame) {
         this.width = w;
         this.height = h;
         if (this.width <= 0) {
            this.width = 320;
         }

         if (this.height <= 0) {
            this.height = 240;
         }

         this.sizeSet = true;
      }
   }

   public void setRepeat(int iter) {
      if (iter >= 0) {
         this.repeat = iter;
      }
   }
}
