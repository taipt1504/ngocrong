package org.microemu.app.capture;

import java.io.IOException;
import java.io.OutputStream;

public class LZWEncoder {
   public int maxbits = 12;
   public int maxmaxcode = 4096;
   public int[] htab = new int[5003];
   public int[] codetab = new int[5003];
   public int hsize = 5003;
   public int freeEnt = 0;
   public boolean clearFlg = false;
   public int curAccum = 0;
   public int curBits = 0;
   public int[] masks = new int[]{0, 1, 3, 7, 15, 31, 63, 127, 255, 511, 1023, 2047, 4095, 8191, 16383, 32767, 65535};
   public byte[] accum = new byte[256];
   public int imgW;
   public int imgH;
   public byte[] pixAry;
   public int initCodeSize;
   public int nBits;
   public int gInitBits;
   public int clearCode;
   public int curPixel;
   public int eofCode;
   public int maxcode;
   public int remaining;
   public int aCount;

   public void compress(int initBits, OutputStream outs) throws IOException {
      this.gInitBits = initBits;
      this.clearFlg = false;
      this.nBits = this.gInitBits;
      int i = this.nBits;
      this.maxcode = (1 << i) - 1;
      this.clearCode = 1 << initBits - 1;
      this.eofCode = this.clearCode + 1;
      this.freeEnt = this.clearCode + 2;
      this.aCount = 0;
      int j = this.nextPixel();
      int k = 0;

      for (int k1 = this.hsize; k1 < 65536; k1 <<= 1) {
         k++;
      }

      k = 8 - k;
      int l = this.hsize;
      this.clHash(l);
      this.output(this.clearCode, outs);

      int i1;
      label50:
      while ((i1 = this.nextPixel()) != -1) {
         initBits = (i1 << this.maxbits) + j;
         i = i1 << k ^ j;
         if (this.htab[i] == initBits) {
            j = this.codetab[i];
         } else {
            if (this.htab[i] >= 0) {
               int j1 = l - i;
               if (i == 0) {
                  j1 = 1;
               }

               do {
                  if ((i -= j1) < 0) {
                     i += l;
                  }

                  if (this.htab[i] == initBits) {
                     j = this.codetab[i];
                     continue label50;
                  }
               } while (this.htab[i] >= 0);
            }

            this.output(j, outs);
            j = i1;
            if (this.freeEnt < this.maxmaxcode) {
               this.codetab[i] = this.freeEnt++;
               this.htab[i] = initBits;
            } else {
               this.clBlock(outs);
            }
         }
      }

      this.output(j, outs);
      this.output(this.eofCode, outs);
   }

   public void clBlock(OutputStream outs) throws IOException {
      this.clHash(this.hsize);
      this.freeEnt = this.clearCode + 2;
      this.clearFlg = true;
      this.output(this.clearCode, outs);
   }

   public LZWEncoder(int width, int height, byte[] pixels, int colorDepth) {
      this.imgW = width;
      this.imgH = height;
      this.pixAry = pixels;
      this.initCodeSize = Math.max(2, colorDepth);
   }

   public void flushChar(OutputStream outs) throws IOException {
      if (this.aCount > 0) {
         outs.write(this.aCount);
         outs.write(this.accum, 0, this.aCount);
         this.aCount = 0;
      }
   }

   public void charOut(byte ch, OutputStream outs) throws IOException {
      this.accum[this.aCount++] = ch;
      if (this.aCount >= 254) {
         this.flushChar(outs);
      }
   }

   public void output(int code, OutputStream outs) throws IOException {
      this.curAccum = this.curAccum & this.masks[this.curBits];
      if (this.curBits > 0) {
         this.curAccum = this.curAccum | code << this.curBits;
      } else {
         this.curAccum = code;
      }

      for (this.curBits = this.curBits + this.nBits; this.curBits >= 8; this.curBits -= 8) {
         this.charOut((byte)this.curAccum, outs);
         this.curAccum >>= 8;
      }

      if (this.freeEnt > this.maxcode || this.clearFlg) {
         if (this.clearFlg) {
            int i = this.nBits = this.gInitBits;
            this.maxcode = (1 << i) - 1;
            this.clearFlg = false;
         } else {
            this.nBits++;
            if (this.nBits == this.maxbits) {
               this.maxcode = this.maxmaxcode;
            } else {
               int j = this.nBits;
               this.maxcode = (1 << j) - 1;
            }
         }
      }

      if (code == this.eofCode) {
         while (this.curBits > 0) {
            this.charOut((byte)this.curAccum, outs);
            this.curAccum >>= 8;
            this.curBits -= 8;
         }

         this.flushChar(outs);
      }
   }

   public void encode(OutputStream os) throws IOException {
      os.write(this.initCodeSize);
      this.remaining = this.imgW * this.imgH;
      this.curPixel = 0;
      this.compress(this.initCodeSize + 1, os);
      os.write(0);
   }

   public int nextPixel() {
      if (this.remaining == 0) {
         return -1;
      }

      this.remaining--;
      return this.pixAry[this.curPixel++] & 0xFF;
   }

   public void clHash(int size) {
      for (int i = 0; i < size; i++) {
         this.htab[i] = -1;
      }
   }
}
