package org.microemu.asm;

public final class FieldWriter implements FieldVisitor {
   public FieldWriter next;
   public final ClassWriter cw;
   public final int access;
   public final int name;
   public final int desc;
   public int signature;
   public int value;
   public Attribute attrs;
   public AnnotationWriter anns;
   public AnnotationWriter ianns;

   @Override
   public final AnnotationVisitor visitAnnotation(String str, boolean visible) {
      ByteVector bytevector;
      (bytevector = new ByteVector()).putShort(this.cw.newUTF8(str)).putShort(0);
      AnnotationWriter annotationwriter = new AnnotationWriter(this.cw, true, bytevector, bytevector, 2);
      if (visible) {
         annotationwriter.g = this.anns;
         this.anns = annotationwriter;
      } else {
         annotationwriter.g = this.ianns;
         this.ianns = annotationwriter;
      }

      return annotationwriter;
   }

   public final void put(ByteVector out) {
      out.putShort(this.access).putShort(this.name).putShort(this.desc);
      int i = 0;
      if (this.value != 0) {
         i++;
      }

      if ((this.access & 4096) != 0 && (this.cw.version & 65535) < 49) {
         i++;
      }

      if ((this.access & 131072) != 0) {
         i++;
      }

      if (this.signature != 0) {
         i++;
      }

      if (this.anns != null) {
         i++;
      }

      if (this.ianns != null) {
         i++;
      }

      if (this.attrs != null) {
         i += this.attrs.getCount();
      }

      out.putShort(i);
      if (this.value != 0) {
         out.putShort(this.cw.newUTF8("ConstantValue"));
         out.putInt(2).putShort(this.value);
      }

      if ((this.access & 4096) != 0 && (this.cw.version & 65535) < 49) {
         out.putShort(this.cw.newUTF8("Synthetic")).putInt(0);
      }

      if ((this.access & 131072) != 0) {
         out.putShort(this.cw.newUTF8("Deprecated")).putInt(0);
      }

      if (this.signature != 0) {
         out.putShort(this.cw.newUTF8("Signature"));
         out.putInt(2).putShort(this.signature);
      }

      if (this.anns != null) {
         out.putShort(this.cw.newUTF8("RuntimeVisibleAnnotations"));
         this.anns.put(out);
      }

      if (this.ianns != null) {
         out.putShort(this.cw.newUTF8("RuntimeInvisibleAnnotations"));
         this.ianns.put(out);
      }

      if (this.attrs != null) {
         this.attrs.put(this.cw, (byte[])null, 0, -1, -1, out);
      }
   }

   public final int getSize() {
      int i = 8;
      if (this.value != 0) {
         this.cw.newUTF8("ConstantValue");
         i += 8;
      }

      if ((this.access & 4096) != 0 && (this.cw.version & 65535) < 49) {
         this.cw.newUTF8("Synthetic");
         i += 6;
      }

      if ((this.access & 131072) != 0) {
         this.cw.newUTF8("Deprecated");
         i += 6;
      }

      if (this.signature != 0) {
         this.cw.newUTF8("Signature");
         i += 8;
      }

      if (this.anns != null) {
         this.cw.newUTF8("RuntimeVisibleAnnotations");
         i += 8 + this.anns.a();
      }

      if (this.ianns != null) {
         this.cw.newUTF8("RuntimeInvisibleAnnotations");
         i += 8 + this.ianns.a();
      }

      if (this.attrs != null) {
         i += this.attrs.getSize(this.cw, (byte[])null, 0, -1, -1);
      }

      return i;
   }

   @Override
   public final void visitAttribute(Attribute attr) {
      attr.a = this.attrs;
      this.attrs = attr;
   }

   public FieldWriter(ClassWriter classWriter, int accessFlags, String fieldName, String fieldDesc, String fieldSignature, Object constantValue) {
      if (classWriter.y == null) {
         classWriter.y = this;
      } else {
         classWriter.z.next = this;
      }

      classWriter.z = this;
      this.cw = classWriter;
      this.access = accessFlags;
      this.name = classWriter.newUTF8(fieldName);
      this.desc = classWriter.newUTF8(fieldDesc);
      if (fieldSignature != null) {
         this.signature = classWriter.newUTF8(fieldSignature);
      }

      if (constantValue != null) {
         this.value = classWriter.newConstItem(constantValue).index;
      }
   }
}
