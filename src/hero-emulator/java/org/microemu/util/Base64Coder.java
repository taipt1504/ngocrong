package org.microemu.util;

public class Base64Coder {
   public static char[] map1 = new char[64];
   public static byte[] map2;

   public static byte[] decode(char[] in) {
      int i;
      if ((i = in.length) % 4 != 0) {
         throw new IllegalArgumentException("Length of Base64 encoded input string is not a multiple of 4.");
      }

      while (i > 0 && in[i - 1] == '=') {
         i--;
      }

      int j;
      byte[] abyte = new byte[j = i * 3 / 4];
      int k = 0;
      int l = 0;

      while (k < i) {
         int i1 = in[k++];
         int j1 = in[k++];
         int k1 = k < i ? in[k++] : 'A';
         char c0 = k < i ? in[k++] : 'A';
         if (i1 <= 127 && j1 <= 127 && k1 <= 127 && c0 <= 127) {
            byte b0 = map2[i1];
            byte b1 = map2[j1];
            byte b2 = map2[k1];
            byte b3 = map2[c0];
            if (b0 >= 0 && b1 >= 0 && b2 >= 0 && b3 >= 0) {
               i1 = b0 << 2 | b1 >>> 4;
               j1 = (b1 & 15) << 4 | b2 >>> 2;
               k1 = (b2 & 3) << 6 | b3;
               abyte[l++] = (byte)i1;
               if (l < j) {
                  abyte[l++] = (byte)j1;
               }

               if (l < j) {
                  abyte[l++] = (byte)k1;
               }
               continue;
            }

            throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
         }

         throw new IllegalArgumentException("Illegal character in Base64 encoded data.");
      }

      return abyte;
   }

   public static String encode(String s) {
      return new String(encode(s.getBytes()));
   }

   static {
      int i = 0;
      char c0 = 'A';

      while (c0 <= 'Z') {
         map1[i++] = c0++;
      }

      c0 = 'a';

      while (c0 <= 'z') {
         map1[i++] = c0++;
      }

      c0 = '0';

      while (c0 <= '9') {
         map1[i++] = c0++;
      }

      map1[i++] = '+';
      map1[i] = '/';
      map2 = new byte[128];

      for (int j = 0; j < map2.length; j++) {
         map2[j] = -1;
      }

      for (int k = 0; k < 64; k++) {
         map2[map1[k]] = (byte)k;
      }
   }

   public static char[] encode(byte[] in) {
      int i;
      int j = (((i = in.length) << 2) + 2) / 3;
      char[] achar = new char[(i + 2) / 3 << 2];
      int k = 0;

      for (int l = 0; k < i; l++) {
         int i1 = in[k++] & 255;
         int j1 = k < i ? in[k++] & 0xFF : 0;
         int k1 = k < i ? in[k++] & 0xFF : 0;
         int l1 = i1 >>> 2;
         i1 = (i1 & 3) << 4 | j1 >>> 4;
         j1 = (j1 & 15) << 2 | k1 >>> 6;
         k1 &= 63;
         achar[l++] = map1[l1];
         achar[l++] = map1[i1];
         achar[l] = l < j ? map1[j1] : '=';
         achar[++l] = l < j ? map1[k1] : '=';
      }

      return achar;
   }

   public static String decode(String s) {
      return new String(decode(s.toCharArray()));
   }
}
