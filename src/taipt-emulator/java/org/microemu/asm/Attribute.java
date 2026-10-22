package org.microemu.asm;

public class Attribute {
   public final String type;
   public Attribute a;
   public byte[] value;

   public final void put(ClassWriter cw, byte[] code, int len, int maxStack, int maxLocals, ByteVector out) {
      for (Attribute attribute = this; attribute != null; attribute = attribute.a) {
         ByteVector bytevector = attribute.write();
         out.putShort(cw.newUTF8(attribute.type)).putInt(bytevector.length);
         out.putByteArray(bytevector.data, 0, bytevector.length);
      }
   }

   public ByteVector write() {
      ByteVector bytevector;
      (bytevector = new ByteVector()).data = this.value;
      bytevector.length = this.value.length;
      return bytevector;
   }

   public Attribute(String attrType) {
      this.type = attrType;
   }

   public final int getCount() {
      int i = 0;

      for (Attribute attribute = this; attribute != null; attribute = attribute.a) {
         i++;
      }

      return i;
   }

   public final int getSize(ClassWriter cw, byte[] code, int len, int maxStack, int maxLocals) {
      Attribute attribute = this;
      len = 0;

      while (attribute != null) {
         cw.newUTF8(attribute.type);
         len += attribute.write().length + 6;
         attribute = attribute.a;
      }

      return len;
   }

   public final Attribute read(ClassReader cr, int off, int len) {
      Attribute attribute;
      (attribute = new Attribute(this.type)).value = new byte[len];
      System.arraycopy(cr.b, off, attribute.value, 0, len);
      return attribute;
   }
}
