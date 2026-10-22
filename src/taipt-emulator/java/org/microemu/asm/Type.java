package org.microemu.asm;

public final class Type {
   public static Type VOID_TYPE = new Type(0);
   public static Type BOOLEAN_TYPE = new Type(1);
   public static Type CHAR_TYPE = new Type(2);
   public static Type BYTE_TYPE = new Type(3);
   public static Type SHORT_TYPE = new Type(4);
   public static Type INT_TYPE = new Type(5);
   public static Type FLOAT_TYPE = new Type(6);
   public static Type LONG_TYPE = new Type(7);
   public static Type DOUBLE_TYPE = new Type(8);
   public final char[] b;
   public final int c;
   public final int d;
   public final int sort;

   public Type(int typeSort) {
      this(typeSort, (char[])null, 0, 1);
   }

   public static Type getType(char[] buf, int off) {
      switch (buf[off]) {
         case 'B':
            return BYTE_TYPE;
         case 'C':
            return CHAR_TYPE;
         case 'D':
            return DOUBLE_TYPE;
         case 'E':
         case 'G':
         case 'H':
         case 'K':
         case 'L':
         case 'M':
         case 'N':
         case 'O':
         case 'P':
         case 'Q':
         case 'R':
         case 'T':
         case 'U':
         case 'W':
         case 'X':
         case 'Y':
         default:
            int j = 1;

            while (buf[off + j] != ';') {
               j++;
            }

            return new Type(10, buf, off + 1, j - 1);
         case 'F':
            return FLOAT_TYPE;
         case 'I':
            return INT_TYPE;
         case 'J':
            return LONG_TYPE;
         case 'S':
            return SHORT_TYPE;
         case 'V':
            return VOID_TYPE;
         case 'Z':
            return BOOLEAN_TYPE;
         case '[':
            int i = 1;

            while (buf[off + i] == '[') {
               i++;
            }

            if (buf[off + i] == 'L') {
               i++;

               while (buf[off + i] != ';') {
                  i++;
               }
            }

            return new Type(9, buf, off, i + 1);
      }
   }

   public static Type[] getArgumentTypes(String methodDescriptor) {
      char[] achar = methodDescriptor.toCharArray();
      int i = 1;
      int j = 0;

      char c0;
      while ((c0 = achar[i++]) != ')') {
         if (c0 == 'L') {
            while (achar[i++] != ';') {
            }

            j++;
         } else if (c0 != '[') {
            j++;
         }
      }

      Type[] atype = new Type[j];
      i = 1;

      for (int k = 0; achar[i] != ')'; k++) {
         atype[k] = getType(achar, i);
         i += atype[k].d + (atype[k].sort == 10 ? 2 : 0);
      }

      return atype;
   }

   public static Type getObjectType(String internalName) {
      char[] achar = internalName.toCharArray();
      return new Type(achar[0] == '[' ? 9 : 10, achar, 0, achar.length);
   }

   @Override
   public final int hashCode() {
      int i = 13 * this.sort;
      if (this.sort == 10 || this.sort == 9) {
         int j = this.c;

         for (int k = this.c + this.d; j < k; j++) {
            i = 17 * (i + this.b[j]);
         }
      }

      return i;
   }

   public final String getInternalName() {
      return new String(this.b, this.c, this.d);
   }

   public final String getDescriptor() {
      StringBuffer stringbuffer = new StringBuffer();
      this.getDescriptor(stringbuffer);
      return stringbuffer.toString();
   }

   public Type(int typeSort, char[] buf, int off, int len) {
      this.sort = typeSort;
      this.b = buf;
      this.c = off;
      this.d = len;
   }

   public static Type getType(String typeDescriptor) {
      return getType(typeDescriptor.toCharArray(), 0);
   }

   @Override
   public final String toString() {
      return this.getDescriptor();
   }

   @Override
   public final boolean equals(Object o) {
      if (this == o) {
         return true;
      }

      if (!(o instanceof Type)) {
         return false;
      }

      Type type = (Type)o;
      if (this.sort != type.sort) {
         return false;
      }

      if (this.sort == 10 || this.sort == 9) {
         if (this.d != type.d) {
            return false;
         }

         int i = this.c;
         int j = type.c;

         for (int k = i + this.d; i < k; j++) {
            if (this.b[i] != type.b[j]) {
               return false;
            }

            i++;
         }
      }

      return true;
   }

   public void getDescriptor(StringBuffer buf) {
      switch (this.sort) {
         case 0:
            buf.append('V');
            return;
         case 1:
            buf.append('Z');
            return;
         case 2:
            buf.append('C');
            return;
         case 3:
            buf.append('B');
            return;
         case 4:
            buf.append('S');
            return;
         case 5:
            buf.append('I');
            return;
         case 6:
            buf.append('F');
            return;
         case 7:
            buf.append('J');
            return;
         case 8:
            buf.append('D');
            return;
         case 9:
            buf.append(this.b, this.c, this.d);
            return;
         default:
            buf.append('L');
            buf.append(this.b, this.c, this.d);
            buf.append(';');
      }
   }
}
