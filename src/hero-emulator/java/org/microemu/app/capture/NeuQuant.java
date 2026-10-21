package org.microemu.app.capture;

public class NeuQuant {
   public static final int initrad = 32;
   public static final int netbiasshift = 4;
   public static final int betagamma = 65536;
   public static final int maxnetpos = 255;
   public static final int radbiasshift = 8;
   public static final int prime3 = 487;
   public static final int alphabiasshift = 10;
   public static final int prime1 = 499;
   public static final int netsize = 256;
   public static final int intbiasshift = 16;
   public static final int radiusbiasshift = 6;
   public static final int alpharadbias = 262144;
   public static final int gammashift = 10;
   public static final int initradius = 2048;
   public static final int initalpha = 1024;
   public static final int alpharadbshift = 18;
   public static final int prime2 = 491;
   public static final int radiusdec = 30;
   public static final int beta = 64;
   public static final int prime4 = 503;
   public static final int minpicturebytes = 1509;
   public static final int ncycles = 100;
   public static final int radbias = 256;
   public static final int gamma = 1024;
   public static final int radiusbias = 64;
   public static final int intbias = 65536;
   public static final int betashift = 10;
   public int[] netindex = new int[256];
   public int[] bias = new int[256];
   public int[] freq = new int[256];
   public int[] radpower = new int[32];
   public byte[] thepicture;
   public int lengthcount;
   public int samplefac;
   public int[][] network;
   public int alphadec;

   public void inxbuild() {
      int i = 0;
      int j = 0;

      for (int l = 0; l < 256; l++) {
         int[] aint = this.network[l];
         int i1 = l;
         int j1 = aint[1];

         for (int k = l + 1; k < 256; k++) {
            int[] aint1;
            if ((aint1 = this.network[k])[1] < j1) {
               i1 = k;
               j1 = aint1[1];
            }
         }

         int[] aint2 = this.network[i1];
         if (l != i1) {
            int k1 = aint2[0];
            aint2[0] = aint[0];
            aint[0] = k1;
            k1 = aint2[1];
            aint2[1] = aint[1];
            aint[1] = k1;
            k1 = aint2[2];
            aint2[2] = aint[2];
            aint[2] = k1;
            k1 = aint2[3];
            aint2[3] = aint[3];
            aint[3] = k1;
         }

         if (j1 != i) {
            this.netindex[i] = j + l >> 1;

            for (int l1 = i + 1; l1 < j1; l1++) {
               this.netindex[l1] = l;
            }

            i = j1;
            j = l;
         }
      }

      this.netindex[i] = j + 255 >> 1;

      for (int i2 = i + 1; i2 < 256; i2++) {
         this.netindex[i2] = 255;
      }
   }

   public byte[] colorMap() {
      byte[] abyte = new byte[768];
      int[] aint = new int[256];
      int i = 0;

      while (i < 256) {
         aint[this.network[i][3]] = i++;
      }

      i = 0;

      for (int j = 0; j < 256; j++) {
         int k = aint[j];
         abyte[i++] = (byte)this.network[k][0];
         abyte[i++] = (byte)this.network[k][1];
         abyte[i++] = (byte)this.network[k][2];
      }

      return abyte;
   }

   public int map(int b, int g, int r) {
      int i = 1000;
      int j = -1;
      int k;
      int l = (k = this.netindex[g]) - 1;

      while (k < 256 || l >= 0) {
         if (k < 256) {
            int i1;
            int[] aint;
            if ((i1 = (aint = this.network[k])[1] - g) >= i) {
               k = 256;
            } else {
               k++;
               if (i1 < 0) {
                  i1 = -i1;
               }

               int j1;
               if ((j1 = aint[0] - b) < 0) {
                  j1 = -j1;
               }

               if ((i1 = i1 + j1) < i) {
                  if ((j1 = aint[2] - r) < 0) {
                     j1 = -j1;
                  }

                  if ((i1 = i1 + j1) < i) {
                     i = i1;
                     j = aint[3];
                  }
               }
            }
         }

         if (l >= 0) {
            int[] aint1 = this.network[l];
            int k1;
            if ((k1 = g - aint1[1]) >= i) {
               l = -1;
            } else {
               l--;
               if (k1 < 0) {
                  k1 = -k1;
               }

               int l1;
               if ((l1 = aint1[0] - b) < 0) {
                  l1 = -l1;
               }

               if ((k1 = k1 + l1) < i) {
                  if ((l1 = aint1[2] - r) < 0) {
                     l1 = -l1;
                  }

                  if ((k1 = k1 + l1) < i) {
                     i = k1;
                     j = aint1[3];
                  }
               }
            }
         }
      }

      return j;
   }

   public void unbiasnet() {
      int i = 0;

      while (i < 256) {
         int[] aint = this.network[i];
         aint[0] >>= 4;
         aint = this.network[i];
         aint[1] >>= 4;
         aint = this.network[i];
         aint[2] >>= 4;
         this.network[i][3] = i++;
      }
   }

   public int contest(int b, int g, int r) {
      int i = Integer.MAX_VALUE;
      int j = Integer.MAX_VALUE;
      int k = -1;
      int l = -1;

      for (int i1 = 0; i1 < 256; i1++) {
         int j1;
         int[] aint1;
         if ((j1 = (aint1 = this.network[i1])[0] - b) < 0) {
            j1 = -j1;
         }

         int k1;
         if ((k1 = aint1[1] - g) < 0) {
            k1 = -k1;
         }

         j1 += k1;
         if ((k1 = aint1[2] - r) < 0) {
            k1 = -k1;
         }

         if ((j1 = j1 + k1) < i) {
            i = j1;
            k = i1;
         }

         if ((j1 = j1 - (this.bias[i1] >> 12)) < j) {
            j = j1;
            l = i1;
         }

         j1 = this.freq[i1] >> 10;
         int[] aint = this.freq;
         aint[i1] -= j1;
         aint = this.bias;
         aint[i1] += j1 << 10;
      }

      int[] aint2 = this.freq;
      aint2[k] += 64;
      aint2 = this.bias;
      aint2[k] -= 65536;
      return l;
   }

   public byte[] process() {
      this.learn();
      this.unbiasnet();
      this.inxbuild();
      return this.colorMap();
   }

   public NeuQuant(byte[] thepic, int len, int sample) {
      this.thepicture = thepic;
      this.lengthcount = len;
      this.samplefac = sample;
      this.network = new int[256][];

      for (int i = 0; i < 256; i++) {
         this.network[i] = new int[4];
         int[] aint;
         (aint = this.network[i])[0] = aint[1] = aint[2] = (i << 12) / 256;
         this.freq[i] = 256;
         this.bias[i] = 0;
      }
   }

   public void alterneigh(int rad, int i, int b, int g, int r) {
      int i1;
      if ((i1 = i - rad) < -1) {
         i1 = -1;
      }

      int j;
      if ((j = i + rad) > 256) {
         j = 256;
      }

      rad = i + 1;
      i--;
      int k = 1;

      while (rad < j || i > i1) {
         int l = this.radpower[k++];
         if (rad < j) {
            int[] aint = this.network[rad++];

            try {
               aint[0] -= l * (aint[0] - b) / 262144;
               aint[1] -= l * (aint[1] - g) / 262144;
               aint[2] -= l * (aint[2] - r) / 262144;
            } catch (Exception exception) {
            }
         }

         if (i > i1) {
            int[] aint1 = this.network[i--];

            try {
               aint1[0] -= l * (aint1[0] - b) / 262144;
               aint1[1] -= l * (aint1[1] - g) / 262144;
               aint1[2] -= l * (aint1[2] - r) / 262144;
            } catch (Exception exception1) {
            }
         }
      }
   }

   public void altersingle(int alpha, int i, int b, int g, int r) {
      int[] aint;
      int[] aint1 = aint = this.network[i];
      aint1[0] -= alpha * (aint[0] - b) / 1024;
      aint[1] -= alpha * (aint[1] - g) / 1024;
      aint[2] -= alpha * (aint[2] - r) / 1024;
   }

   public void learn() {
      if (this.lengthcount < 1509) {
         this.samplefac = 1;
      }

      this.alphadec = 30 + (this.samplefac - 1) / 3;
      byte[] abyte = this.thepicture;
      int i = 0;
      int j = this.lengthcount;
      int k;
      int l = (k = this.lengthcount / (3 * this.samplefac)) / 100;
      int i1 = 1024;
      int j1 = 2048;
      int k1 = 32;

      for (int l1 = 0; l1 < 32; l1++) {
         this.radpower[l1] = 1024 * ((1024 - l1 * l1 << 8) / 1024);
      }

      short short1;
      if (this.lengthcount < 1509) {
         short1 = 3;
      } else if (this.lengthcount % 499 != 0) {
         short1 = 1497;
      } else if (this.lengthcount % 491 != 0) {
         short1 = 1473;
      } else if (this.lengthcount % 487 != 0) {
         short1 = 1461;
      } else {
         short1 = 1509;
      }

      int i3 = 0;

      while (i3 < k) {
         int j2 = (abyte[i] & 255) << 4;
         int k2 = (abyte[i + 1] & 255) << 4;
         int l2 = (abyte[i + 2] & 255) << 4;
         int i2 = this.contest(j2, k2, l2);
         this.altersingle(i1, i2, j2, k2, l2);
         if (k1 != 0) {
            this.alterneigh(k1, i2, j2, k2, l2);
         }

         if ((i += short1) >= j) {
            i -= this.lengthcount;
         }

         i3++;
         if (l == 0) {
            l = 1;
         }

         if (i3 % l == 0) {
            i1 -= i1 / this.alphadec;
            if ((k1 = (j1 -= j1 / 30) >> 6) <= 1) {
               k1 = 0;
            }

            for (int j3 = 0; j3 < k1; j3++) {
               this.radpower[j3] = i1 * ((k1 * k1 - j3 * j3 << 8) / (k1 * k1));
            }
         }
      }
   }
}
