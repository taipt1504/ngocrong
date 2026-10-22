package org.microemu.asm;

public final class ClassWriter implements ClassVisitor {
   public static final byte[] TYPE;
   public int index = 1;
   public ByteVector d = new ByteVector();
   public Item[] e = new Item[256];
   public int f = (int)(0.75 * this.e.length);
   public Item g = new Item();
   public Item h = new Item();
   public final Item key3 = new Item();
   public final boolean computeMaxs;
   public final boolean computeFrames;
   public int n;
   public MethodWriter A;
   public int[] interfaces;
   public MethodWriter B;
   public int name;
   public int enclosingMethod;
   public int superName;
   public int version;
   public ByteVector x;
   public FieldWriter y;
   public FieldWriter z;
   public Item[] E;
   public int j;
   public String thisName;
   public int innerClassesCount;
   public ByteVector q;
   public Attribute v;
   public AnnotationWriter u;
   public boolean I;
   public short typeCount;
   public AnnotationWriter t;
   public int p;
   public int l;
   public int r;

   public final Item newLong(long value) {
      this.g.set(value);
      Item item;
      if ((item = this.get(this.g)) == null) {
         this.d.putByte(5).putLong(value);
         item = new Item(this.index, this.g);
         this.put(item);
         this.index += 2;
      }

      return item;
   }

   public final Item a(String value) {
      this.h.set(7, value, (String)null, (String)null);
      Item item;
      if ((item = this.get(this.h)) == null) {
         this.d.put12(7, this.newUTF8(value));
         item = new Item(this.index++, this.h);
         this.put(item);
      }

      return item;
   }

   @Override
   public final void visitAttribute(Attribute attr) {
      attr.a = this.v;
      this.v = attr;
   }

   @Override
   public final void visitInnerClass(String innerClassName, String outerName, String innerName, int access) {
      if (this.x == null) {
         this.x = new ByteVector();
      }

      this.innerClassesCount++;
      this.x.putShort(innerClassName == null ? 0 : this.newClass(innerClassName));
      this.x.putShort(outerName == null ? 0 : this.newClass(outerName));
      this.x.putShort(innerName == null ? 0 : this.newUTF8(innerName));
      this.x.putShort(access);
   }

   public static String getCommonSuperClass(String type1, String type2) {
      Class oclass;
      Class oclass1;
      try {
         oclass = Class.forName(type1.replace('/', '.'));
         oclass1 = Class.forName(type2.replace('/', '.'));
      } catch (Exception exception) {
         throw new RuntimeException(exception.toString());
      }

      if (oclass.isAssignableFrom(oclass1)) {
         return type1;
      }

      if (oclass1.isAssignableFrom(oclass)) {
         return type2;
      }

      if (!oclass.isInterface() && !oclass1.isInterface()) {
         while (!(oclass = oclass.getSuperclass()).isAssignableFrom(oclass1)) {
         }

         return oclass.getName().replace('.', '/');
      } else {
         return "java/lang/Object";
      }
   }

   public final int newClass(String value) {
      return this.a(value).index;
   }

   public final Item newConstItem(Object cst) {
      if (cst instanceof Integer) {
         int lx = (Integer)cst;
         return this.newInteger(lx);
      } else if (cst instanceof Byte) {
         int k = ((Byte)cst).intValue();
         return this.newInteger(k);
      } else if (cst instanceof Character) {
         char c0 = (Character)cst;
         return this.newInteger(c0);
      } else if (cst instanceof Short) {
         int jx = ((Short)cst).intValue();
         return this.newInteger(jx);
      } else if (cst instanceof Boolean) {
         int i = (Boolean)cst ? 1 : 0;
         return this.newInteger(i);
      } else if (cst instanceof Float) {
         float fx = (Float)cst;
         return this.newFloat(fx);
      } else if (cst instanceof Long) {
         long i1 = (Long)cst;
         return this.newLong(i1);
      } else if (cst instanceof Double) {
         double d0 = (Double)cst;
         return this.newDouble(d0);
      } else if (cst instanceof String) {
         return this.newString((String)cst);
      } else if (cst instanceof Type) {
         Type type = (Type)cst;
         return this.a(type.sort == 10 ? type.getInternalName() : type.getDescriptor());
      } else {
         throw new IllegalArgumentException("value " + cst);
      }
   }

   public final Item newDouble(double value) {
      this.g.set(value);
      Item item;
      if ((item = this.get(this.g)) == null) {
         this.d.putByte(6).putLong(this.g.longVal);
         item = new Item(this.index, this.g);
         this.put(item);
         this.index += 2;
      }

      return item;
   }

   @Override
   public final FieldVisitor visitField(int access, String fieldName, String desc, String signature, Object value) {
      return new FieldWriter(this, access, fieldName, desc, signature, value);
   }

   public final Item newFloat(float value) {
      this.g.set(value);
      Item item;
      if ((item = this.get(this.g)) == null) {
         this.d.putByte(4).putInt(this.g.intVal);
         item = new Item(this.index++, this.g);
         this.put(item);
      }

      return item;
   }

   @Override
   public final void visitEnd() {
   }

   public final byte[] toByteArray() throws Throwable {
      while (true) {
         ClassWriter classwriter = this;
         int i = 24 + 2 * classwriter.n;
         int jx = 0;

         for (FieldWriter fieldwriter = classwriter.y; fieldwriter != null; fieldwriter = fieldwriter.next) {
            jx++;
            i += fieldwriter.getSize();
         }

         int lx = 0;

         for (MethodWriter methodwriter = classwriter.A; methodwriter != null; methodwriter = methodwriter.next) {
            lx++;
            i += methodwriter.getSize();
         }

         int i1 = 0;
         if (classwriter.l != 0) {
            i1++;
            i += 8;
            classwriter.newUTF8("Signature");
         }

         if (classwriter.p != 0) {
            i1++;
            i += 8;
            classwriter.newUTF8("SourceFile");
         }

         if (classwriter.q != null) {
            i1++;
            i += classwriter.q.length + 4;
            classwriter.newUTF8("SourceDebugExtension");
         }

         if (classwriter.r != 0) {
            i1++;
            i += 10;
            classwriter.newUTF8("EnclosingMethod");
         }

         if ((classwriter.j & 131072) != 0) {
            i1++;
            i += 6;
            classwriter.newUTF8("Deprecated");
         }

         if ((classwriter.j & 4096) != 0 && (classwriter.version & 65535) < 49) {
            i1++;
            i += 6;
            classwriter.newUTF8("Synthetic");
         }

         if (classwriter.x != null) {
            i1++;
            i += 8 + classwriter.x.length;
            classwriter.newUTF8("InnerClasses");
         }

         if (classwriter.t != null) {
            i1++;
            i += 8 + classwriter.t.a();
            classwriter.newUTF8("RuntimeVisibleAnnotations");
         }

         if (classwriter.u != null) {
            i1++;
            i += 8 + classwriter.u.a();
            classwriter.newUTF8("RuntimeInvisibleAnnotations");
         }

         if (classwriter.v != null) {
            i1 += classwriter.v.getCount();
            i += classwriter.v.getSize(classwriter, null, 0, -1, -1);
         }

         ByteVector bytevector;
         (bytevector = new ByteVector(i + classwriter.d.length)).putInt(-889275714).putInt(classwriter.version);
         bytevector.putShort(classwriter.index).putByteArray(classwriter.d.data, 0, classwriter.d.length);
         bytevector.putShort(classwriter.j).putShort(classwriter.name).putShort(classwriter.superName);
         bytevector.putShort(classwriter.n);

         for (int k = 0; k < classwriter.n; k++) {
            bytevector.putShort(classwriter.interfaces[k]);
         }

         bytevector.putShort(jx);

         for (FieldWriter fieldwriter1 = classwriter.y; fieldwriter1 != null; fieldwriter1 = fieldwriter1.next) {
            fieldwriter1.put(bytevector);
         }

         bytevector.putShort(lx);

         for (MethodWriter methodwriter1 = classwriter.A; methodwriter1 != null; methodwriter1 = methodwriter1.next) {
            methodwriter1.put(bytevector);
         }

         bytevector.putShort(i1);
         if (classwriter.l != 0) {
            bytevector.putShort(classwriter.newUTF8("Signature")).putInt(2).putShort(classwriter.l);
         }

         if (classwriter.p != 0) {
            bytevector.putShort(classwriter.newUTF8("SourceFile")).putInt(2).putShort(classwriter.p);
         }

         if (classwriter.q != null) {
            int j1 = classwriter.q.length - 2;
            bytevector.putShort(classwriter.newUTF8("SourceDebugExtension")).putInt(j1);
            bytevector.putByteArray(classwriter.q.data, 2, j1);
         }

         if (classwriter.r != 0) {
            bytevector.putShort(classwriter.newUTF8("EnclosingMethod")).putInt(4);
            bytevector.putShort(classwriter.r).putShort(classwriter.enclosingMethod);
         }

         if ((classwriter.j & 131072) != 0) {
            bytevector.putShort(classwriter.newUTF8("Deprecated")).putInt(0);
         }

         if ((classwriter.j & 4096) != 0 && (classwriter.version & 65535) < 49) {
            bytevector.putShort(classwriter.newUTF8("Synthetic")).putInt(0);
         }

         if (classwriter.x != null) {
            bytevector.putShort(classwriter.newUTF8("InnerClasses"));
            bytevector.putInt(classwriter.x.length + 2).putShort(classwriter.innerClassesCount);
            bytevector.putByteArray(classwriter.x.data, 0, classwriter.x.length);
         }

         if (classwriter.t != null) {
            bytevector.putShort(classwriter.newUTF8("RuntimeVisibleAnnotations"));
            classwriter.t.put(bytevector);
         }

         if (classwriter.u != null) {
            bytevector.putShort(classwriter.newUTF8("RuntimeInvisibleAnnotations"));
            classwriter.u.put(bytevector);
         }

         if (classwriter.v != null) {
            classwriter.v.put(classwriter, null, 0, -1, -1, bytevector);
         }

         if (!classwriter.I) {
            return bytevector.data;
         }

         ClassWriter classwriter1 = new ClassWriter(2);
         new ClassReader(bytevector.data).accept(classwriter1, 4);
      }
   }

   public final Item newInteger(int value) {
      this.g.set(value);
      Item item;
      if ((item = this.get(this.g)) == null) {
         this.d.putByte(3).putInt(value);
         item = new Item(this.index++, this.g);
         this.put(item);
      }

      return item;
   }

   @Override
   public final void visitSource(String file, String debug) {
      if (file != null) {
         this.p = this.newUTF8(file);
      }

      if (debug != null) {
         this.q = new ByteVector().putUTF8(debug);
      }
   }

   @Override
   public final AnnotationVisitor visitAnnotation(String desc, boolean visible) {
      ByteVector bytevector;
      (bytevector = new ByteVector()).putShort(this.newUTF8(desc)).putShort(0);
      AnnotationWriter annotationwriter = new AnnotationWriter(this, true, bytevector, bytevector, 2);
      if (visible) {
         annotationwriter.g = this.t;
         this.t = annotationwriter;
      } else {
         annotationwriter.g = this.u;
         this.u = annotationwriter;
      }

      return annotationwriter;
   }

   public Item newString(String value) {
      this.h.set(8, value, (String)null, (String)null);
      Item item;
      if ((item = this.get(this.h)) == null) {
         this.d.put12(8, this.newUTF8(value));
         item = new Item(this.index++, this.h);
         this.put(item);
      }

      return item;
   }

   public Item addType() {
      this.typeCount++;
      Item item = new Item(this.typeCount, this.g);
      this.put(item);
      if (this.E == null) {
         this.E = new Item[16];
      }

      if (this.typeCount == this.E.length) {
         Item[] aitem = new Item[2 * this.E.length];
         System.arraycopy(this.E, 0, aitem, 0, this.E.length);
         this.E = aitem;
      }

      this.E[this.typeCount] = item;
      return item;
   }

   @Override
   public final void visit(int classVersion, int access, String className, String signature, String superClassName, String[] interfaceNames) {
      this.version = classVersion;
      this.j = access;
      this.name = this.newClass(className);
      this.thisName = className;
      if (signature != null) {
         this.l = this.newUTF8(signature);
      }

      this.superName = superClassName == null ? 0 : this.newClass(superClassName);
      if (interfaceNames != null && interfaceNames.length > 0) {
         this.n = interfaceNames.length;
         this.interfaces = new int[this.n];

         for (int i = 0; i < this.n; i++) {
            this.interfaces[i] = this.newClass(interfaceNames[i]);
         }
      }
   }

   @Override
   public final void visitOuterClass(String owner, String methodName, String desc) {
      this.r = this.newClass(owner);
      if (methodName != null && desc != null) {
         this.enclosingMethod = this.newNameType(methodName, desc);
      }
   }

   public final int getMergedType(int type1, int type2) {
      this.h.type = 15;
      this.h.longVal = type1 | (long)type2 << 32;
      this.h.j = 2147483647 & type1 + 15 + type2;
      Item item;
      if ((item = this.get(this.h)) == null) {
         String s = this.E[type1].g;
         String s1 = this.E[type2].g;
         this.h.intVal = this.c(getCommonSuperClass(s, s1));
         item = new Item(0, this.h);
         this.put(item);
      }

      return item.intVal;
   }

   public void put(Item item) {
      if (this.index > this.f) {
         int i;
         int jx;
         Item[] aitem = new Item[jx = ((i = this.e.length) << 1) + 1];
         i--;

         while (i >= 0) {
            Item item1 = this.e[i];

            while (item1 != null) {
               int k = item1.j % jx;
               Item item1x = item1.k;
               item1.k = aitem[k];
               aitem[k] = item1;
               item1 = item1x;
            }

            i--;
         }

         this.e = aitem;
         this.f = (int)(jx * 0.75);
      }

      int lx = item.j % this.e.length;
      item.k = this.e[lx];
      this.e[lx] = item;
   }

   public ClassWriter(int flags) {
      this.computeMaxs = (flags & 1) != 0;
      this.computeFrames = (flags & 2) != 0;
   }

   @Override
   public final MethodVisitor visitMethod(int access, String methodName, String desc, String signature, String[] exceptions) {
      return new MethodWriter(this, access, methodName, desc, signature, exceptions, this.computeMaxs, this.computeFrames);
   }

   public final int addUninitializedType(String type, int offset) {
      this.g.type = 14;
      this.g.intVal = offset;
      this.g.g = type;
      this.g.j = 2147483647 & 14 + type.hashCode() + offset;
      Item item;
      if ((item = this.get(this.g)) == null) {
         item = this.addType();
      }

      return item.index;
   }

   public Item get(Item key) {
      Item item = this.e[key.j % this.e.length];

      while (item != null && !key.isEqualTo(item)) {
         item = item.k;
      }

      return item;
   }

   public final int newNameType(String memberName, String desc) {
      this.h.set(12, memberName, desc, (String)null);
      Item item;
      if ((item = this.get(this.h)) == null) {
         this.put122(12, this.newUTF8(memberName), this.newUTF8(desc));
         item = new Item(this.index++, this.h);
         this.put(item);
      }

      return item.index;
   }

   public final int newUTF8(String value) {
      this.g.set(1, value, (String)null, (String)null);
      Item item;
      if ((item = this.get(this.g)) == null) {
         this.d.putByte(1).putUTF8(value);
         item = new Item(this.index++, this.g);
         this.put(item);
      }

      return item.index;
   }

   public final int c(String type) {
      this.g.set(13, type, (String)null, (String)null);
      Item item;
      if ((item = this.get(this.g)) == null) {
         item = this.addType();
      }

      return item.index;
   }

   public void put122(int tag, int value1, int value2) {
      this.d.put12(tag, value1).putShort(value2);
   }

   static {
      byte[] abyte = new byte[220];
      String s = "AAAAAAAAAAAAAAAABCKLLDDDDDEEEEEEEEEEEEEEEEEEEEAAAAAAAADDDDDEEEEEEEEEEEEEEEEEEEEAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAMAAAAAAAAAAAAAAAAAAAAIIIIIIIIIIIIIIIIDNOAAAAAAGGGGGGGHAFBFAAFFAAQPIIJJIIIIIIIIIIIIIIIIII";

      for (int i = 0; i < 220; i++) {
         abyte[i] = (byte)(s.charAt(i) - 'A');
      }

      TYPE = abyte;
   }
}
