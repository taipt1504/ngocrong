package org.microemu.asm;

public final class ByteVector {
   public byte[] data;
   public int length;

   public final ByteVector put12(int b, int s) {
      int i = this.length;
      if (this.length + 3 > this.data.length) {
         this.a(3);
      }

      byte[] abyte = this.data;
      this.data[i++] = (byte)b;
      abyte[i++] = (byte)(s >>> 8);
      abyte[i++] = (byte)s;
      this.length = i;
      return this;
   }

   public final ByteVector putByte(int b) {
      int i = this.length;
      if (this.length + 1 > this.data.length) {
         this.a(1);
      }

      this.data[i++] = (byte)b;
      this.length = i;
      return this;
   }

   public final ByteVector putByteArray(byte[] b, int off, int len) {
      if (this.length + len > this.data.length) {
         this.a(len);
      }

      if (b != null) {
         System.arraycopy(b, off, this.data, this.length, len);
      }

      this.length += len;
      return this;
   }

   public final ByteVector put11(int b1, int b2) {
      int i = this.length;
      if (this.length + 2 > this.data.length) {
         this.a(2);
      }

      byte[] abyte = this.data;
      this.data[i++] = (byte)b1;
      abyte[i++] = (byte)b2;
      this.length = i;
      return this;
   }

   public final ByteVector putInt(int i) {
      int i1 = this.length;
      if (this.length + 4 > this.data.length) {
         this.a(4);
      }

      byte[] abyte = this.data;
      this.data[i1++] = (byte)(i >>> 24);
      abyte[i1++] = (byte)(i >>> 16);
      abyte[i1++] = (byte)(i >>> 8);
      abyte[i1++] = (byte)i;
      this.length = i1;
      return this;
   }

   public void a(int size) {
      int i = 2 * this.data.length;
      size += this.length;
      byte[] abyte = new byte[i > size ? i : size];
      System.arraycopy(this.data, 0, abyte, 0, this.length);
      this.data = abyte;
   }

   public final ByteVector putShort(int s) {
      int i = this.length;
      if (this.length + 2 > this.data.length) {
         this.a(2);
      }

      byte[] abyte = this.data;
      this.data[i++] = (byte)(s >>> 8);
      abyte[i++] = (byte)s;
      this.length = i;
      return this;
   }

   public final ByteVector putUTF8(String s) {
      int i = s.length();
      if (this.length + 2 + i > this.data.length) {
         this.a(i + 2);
      }

      int j = this.length;
      byte[] abyte = this.data;
      this.data[j++] = (byte)(i >>> 8);
      abyte[j++] = (byte)i;

      for (int k = 0; k < i; k++) {
         char c0;
         if ((c0 = s.charAt(k)) <= 0 || c0 > 127) {
            int l = k;

            for (int i1 = k; i1 < i; i1++) {
               if ((c0 = s.charAt(i1)) > 0 && c0 <= 127) {
                  l++;
               } else if (c0 > 2047) {
                  l += 3;
               } else {
                  l += 2;
               }
            }

            abyte[this.length] = (byte)(l >>> 8);
            abyte[this.length + 1] = (byte)l;
            if (this.length + 2 + l > abyte.length) {
               this.length = j;
               this.a(l + 2);
               abyte = this.data;
            }

            for (int j1 = k; j1 < i; j1++) {
               if ((c0 = s.charAt(j1)) > 0 && c0 <= 127) {
                  abyte[j++] = (byte)c0;
               } else if (c0 > 2047) {
                  abyte[j++] = (byte)(224 | c0 >> '\f' & 15);
                  abyte[j++] = (byte)(128 | c0 >> 6 & 63);
                  abyte[j++] = (byte)(128 | c0 & 63);
               } else {
                  abyte[j++] = (byte)(192 | c0 >> 6 & 31);
                  abyte[j++] = (byte)(128 | c0 & 63);
               }
            }
            break;
         }

         abyte[j++] = (byte)c0;
      }

      this.length = j;
      return this;
   }

   public ByteVector() {
      this.data = new byte[64];
   }

   public ByteVector(int initialSize) {
      this.data = new byte[initialSize];
   }

   public final ByteVector putLong(long l) {
      int i = this.length;
      if (this.length + 8 > this.data.length) {
         this.a(8);
      }

      byte[] abyte = this.data;
      int j = (int)(l >>> 32);
      abyte[i++] = (byte)(j >>> 24);
      abyte[i++] = (byte)(j >>> 16);
      abyte[i++] = (byte)(j >>> 8);
      abyte[i++] = (byte)j;
      j = (int)l;
      abyte[i++] = (byte)(j >>> 24);
      abyte[i++] = (byte)(j >>> 16);
      abyte[i++] = (byte)(j >>> 8);
      abyte[i++] = (byte)j;
      this.length = i;
      return this;
   }
}
