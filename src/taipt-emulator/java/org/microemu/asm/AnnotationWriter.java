package org.microemu.asm;

public final class AnnotationWriter implements AnnotationVisitor {
   public final ClassWriter a;
   public final boolean c;
   public final ByteVector d;
   public final ByteVector e;
   public final int f;
   public AnnotationWriter prev;
   public int b;
   public AnnotationWriter g;

   @Override
   public final void visit(String name, Object value) {
      this.b++;
      if (this.c) {
         this.d.putShort(this.a.newUTF8(name));
      }

      if (value instanceof String) {
         this.d.put12(115, this.a.newUTF8((String)value));
      } else if (value instanceof Byte) {
         this.d.put12(66, this.a.newConstItem((Byte)value).index);
      } else if (value instanceof Boolean) {
         int i = (Boolean)value ? 1 : 0;
         this.d.put12(90, this.a.newInteger(i).index);
      } else if (value instanceof Character) {
         this.d.put12(67, this.a.newConstItem((Character)value).index);
      } else if (value instanceof Short) {
         this.d.put12(83, this.a.newConstItem((Short)value).index);
      } else if (value instanceof Type) {
         this.d.put12(99, this.a.newUTF8(((Type)value).getDescriptor()));
      } else if (value instanceof byte[]) {
         byte[] abyte = (byte[])value;
         this.d.put12(91, abyte.length);

         for (int j = 0; j < abyte.length; j++) {
            this.d.put12(66, this.a.newInteger(abyte[j]).index);
         }
      } else if (value instanceof boolean[]) {
         boolean[] aboolean = (boolean[])value;
         this.d.put12(91, aboolean.length);

         for (int k = 0; k < aboolean.length; k++) {
            this.d.put12(90, this.a.newInteger(aboolean[k] ? 1 : 0).index);
         }
      } else if (value instanceof short[]) {
         short[] ashort = (short[])value;
         this.d.put12(91, ashort.length);

         for (int l = 0; l < ashort.length; l++) {
            this.d.put12(83, this.a.newInteger(ashort[l]).index);
         }
      } else if (value instanceof char[]) {
         char[] achar = (char[])value;
         this.d.put12(91, achar.length);

         for (int i1 = 0; i1 < achar.length; i1++) {
            this.d.put12(67, this.a.newInteger(achar[i1]).index);
         }
      } else if (value instanceof int[]) {
         int[] aint = (int[])value;
         this.d.put12(91, aint.length);

         for (int j1 = 0; j1 < aint.length; j1++) {
            this.d.put12(73, this.a.newInteger(aint[j1]).index);
         }
      } else if (value instanceof long[]) {
         long[] along = (long[])value;
         this.d.put12(91, along.length);

         for (int k1 = 0; k1 < along.length; k1++) {
            this.d.put12(74, this.a.newLong(along[k1]).index);
         }
      } else if (value instanceof float[]) {
         float[] afloat = (float[])value;
         this.d.put12(91, afloat.length);

         for (int l1 = 0; l1 < afloat.length; l1++) {
            this.d.put12(70, this.a.newFloat(afloat[l1]).index);
         }
      } else if (!(value instanceof double[])) {
         Item item = this.a.newConstItem(value);
         this.d.put12(".s.IFJDCS".charAt(item.type), item.index);
      } else {
         double[] adouble = (double[])value;
         this.d.put12(91, adouble.length);

         for (int i2 = 0; i2 < adouble.length; i2++) {
            this.d.put12(68, this.a.newDouble(adouble[i2]).index);
         }
      }
   }

   public AnnotationWriter(ClassWriter cw, boolean named, ByteVector bv, ByteVector parent, int offset) {
      this.a = cw;
      this.c = named;
      this.d = bv;
      this.e = parent;
      this.f = offset;
   }

   @Override
   public final AnnotationVisitor visitAnnotation(String name, String desc) {
      this.b++;
      if (this.c) {
         this.d.putShort(this.a.newUTF8(name));
      }

      this.d.put12(64, this.a.newUTF8(desc)).putShort(0);
      return new AnnotationWriter(this.a, true, this.d, this.d, this.d.length - 2);
   }

   @Override
   public final void visitEnd() {
      if (this.e != null) {
         byte[] abyte = this.e.data;
         this.e.data[this.f] = (byte)(this.b >>> 8);
         abyte[this.f + 1] = (byte)this.b;
      }
   }

   public final int a() {
      int i = 0;

      for (AnnotationWriter annotationwriter = this; annotationwriter != null; annotationwriter = annotationwriter.g) {
         i += annotationwriter.d.length;
      }

      return i;
   }

   public final void put(ByteVector out) {
      int i = 0;
      int j = 2;
      AnnotationWriter annotationwriter = this;
      AnnotationWriter annotationwriter1 = null;

      while (annotationwriter != null) {
         i++;
         j += annotationwriter.d.length;
         annotationwriter.visitEnd();
         annotationwriter.prev = annotationwriter1;
         annotationwriter1 = annotationwriter;
         annotationwriter = annotationwriter.g;
      }

      out.putInt(j);
      out.putShort(i);

      for (AnnotationWriter annotationwriter2 = annotationwriter1; annotationwriter2 != null; annotationwriter2 = annotationwriter2.prev) {
         out.putByteArray(annotationwriter2.d.data, 0, annotationwriter2.d.length);
      }
   }

   public static void put(AnnotationWriter[] panns, int off, ByteVector out) {
      int i = 1 + 2 * (panns.length - off);

      for (int j = off; j < panns.length; j++) {
         i += panns[j] == null ? 0 : panns[j].a();
      }

      out.putInt(i).putByte(panns.length - off);

      for (int l = off; l < panns.length; l++) {
         AnnotationWriter annotationwriter = panns[l];
         AnnotationWriter annotationwriter1 = null;
         int k = 0;

         while (annotationwriter != null) {
            k++;
            annotationwriter.visitEnd();
            annotationwriter.prev = annotationwriter1;
            annotationwriter1 = annotationwriter;
            annotationwriter = annotationwriter.g;
         }

         out.putShort(k);

         for (AnnotationWriter annotationwriter2 = annotationwriter1; annotationwriter2 != null; annotationwriter2 = annotationwriter2.prev) {
            out.putByteArray(annotationwriter2.d.data, 0, annotationwriter2.d.length);
         }
      }
   }

   @Override
   public final AnnotationVisitor visitArray(String name) {
      this.b++;
      if (this.c) {
         this.d.putShort(this.a.newUTF8(name));
      }

      this.d.put12(91, 0);
      return new AnnotationWriter(this.a, false, this.d, this.d, this.d.length - 2);
   }

   @Override
   public final void visitEnum(String name, String desc, String value) {
      this.b++;
      if (this.c) {
         this.d.putShort(this.a.newUTF8(name));
      }

      this.d.put12(101, this.a.newUTF8(desc)).putShort(this.a.newUTF8(value));
   }
}
