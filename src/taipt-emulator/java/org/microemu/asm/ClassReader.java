package org.microemu.asm;

import java.io.IOException;
import java.io.InputStream;

public final class ClassReader {
   public final int maxStringLength;
   public final int[] a;
   public final String[] strings;
   public final byte[] b;
   public int header;

   public String readUTF(int index, int utfLen, char[] buf) {
      utfLen += index;
      byte[] abyte = this.b;
      int i = 0;

      while (index < utfLen) {
         int j;
         switch ((j = abyte[index++] & 255) >> 4) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
               buf[i++] = (char)j;
               break;
            case 8:
            case 9:
            case 10:
            case 11:
            default:
               byte b2 = abyte[index++];
               byte b1 = abyte[index++];
               buf[i++] = (char)((j & 15) << 12 | (b2 & 63) << 6 | b1 & 63);
               break;
            case 12:
            case 13:
               byte b0 = abyte[index++];
               buf[i++] = (char)((j & 31) << 6 | b0 & 63);
         }
      }

      return new String(buf, 0, i);
   }

   public static Label readLabel(int offset, Label[] labels) {
      if (labels[offset] == null) {
         labels[offset] = new Label();
      }

      return labels[offset];
   }

   public ClassReader(InputStream is) throws IOException {
      this(readClass(is));
   }

   public int readInt(int index) {
      byte[] abyte = this.b;
      return (this.b[index] & 0xFF) << 24 | (abyte[index + 1] & 0xFF) << 16 | (abyte[index + 2] & 0xFF) << 8 | abyte[index + 3] & 0xFF;
   }

   public static byte[] readClass(InputStream is) throws IOException {
      if (is == null) {
         throw new IOException("Class not found");
      }

      byte[] abyte = new byte[is.available()];
      int i = 0;

      int j;
      while ((j = is.read(abyte, i, abyte.length - i)) != -1) {
         if ((i += j) == abyte.length) {
            byte[] abyte1 = new byte[abyte.length + 1000];
            System.arraycopy(abyte, 0, abyte1, 0, i);
            abyte = abyte1;
         }
      }

      if (i < abyte.length) {
         byte[] abyte2 = new byte[i];
         System.arraycopy(abyte, 0, abyte2, 0, i);
         abyte = abyte2;
      }

      return abyte;
   }

   public final void accept(ClassVisitor classVisitor, int flags) throws Throwable {
      this.accept(classVisitor, new Attribute[0], flags);
   }

   public long readLong(int index) {
      long i = this.readInt(index);
      long j = this.readInt(index + 4) & 4294967295L;
      return i << 32 | j;
   }

   public short readShort(int index) {
      byte[] abyte = this.b;
      return (short)((this.b[index] & 255) << 8 | abyte[index + 1] & 0xFF);
   }

   public int readUnsignedShort(int index) {
      byte[] abyte = this.b;
      return (this.b[index] & 0xFF) << 8 | abyte[index + 1] & 0xFF;
   }

   public void readParameterAnnotations(int v, String desc, char[] buf, boolean visible, MethodVisitor mv) {
      int i = this.b[v++] & 255;
      int j = Type.getArgumentTypes(desc).length - i;

      int k;
      for (k = 0; k < j; k++) {
         AnnotationVisitor annotationvisitor;
         if ((annotationvisitor = mv.visitParameterAnnotation(k, "Ljava/lang/Synthetic;", false)) != null) {
            annotationvisitor.visitEnd();
         }
      }

      while (k < i + j) {
         int l = this.readUnsignedShort(v);
         v += 2;

         while (l > 0) {
            AnnotationVisitor annotationvisitor1 = mv.visitParameterAnnotation(k, this.readUTF8(v, buf), visible);
            v = this.readAnnotationValues(v + 2, buf, true, annotationvisitor1);
            l--;
         }

         k++;
      }
   }

   public void accept(ClassVisitor classVisitor, Attribute[] attrs, int flags) throws Throwable {
      byte[] abyte = this.b;
      char[] achar = new char[this.maxStringLength];
      int i = 0;
      int j = 0;
      Attribute attribute = null;
      int k = this.header;
      int l = this.readUnsignedShort(k);
      String s = this.readClass(k + 2, achar);
      int i1;
      String s1 = (i1 = this.a[this.readUnsignedShort(k + 4)]) == 0 ? null : this.readUTF8(i1, achar);
      String[] astring = new String[this.readUnsignedShort(k + 6)];
      int j1 = 0;
      k += 8;

      for (int k1 = 0; k1 < astring.length; k1++) {
         astring[k1] = this.readClass(k, achar);
         k += 2;
      }

      boolean flag = (flags & 1) != 0;
      boolean flag1 = (flags & 2) != 0;
      boolean flag2 = (flags & 8) != 0;
      int l4 = this.readUnsignedShort(k);
      i1 = k + 2;

      while (l4 > 0) {
         int l1 = this.readUnsignedShort(i1 + 6);
         i1 += 8;

         while (l1 > 0) {
            i1 += 6 + this.readInt(i1 + 2);
            l1--;
         }

         l4--;
      }

      l4 = this.readUnsignedShort(i1);
      i1 += 2;

      while (l4 > 0) {
         int j5 = this.readUnsignedShort(i1 + 6);
         i1 += 8;

         while (j5 > 0) {
            i1 += 6 + this.readInt(i1 + 2);
            j5--;
         }

         l4--;
      }

      String s2 = null;
      String s3 = null;
      String s4 = null;
      String s5 = null;
      String s6 = null;
      String s7 = null;
      l4 = this.readUnsignedShort(i1);
      i1 += 2;

      while (l4 > 0) {
         String s8 = this.readUTF8(i1, achar);
         if ("SourceFile".equals(s8)) {
            s3 = this.readUTF8(i1 + 6, achar);
         } else if ("InnerClasses".equals(s8)) {
            j1 = i1 + 6;
         } else if ("EnclosingMethod".equals(s8)) {
            s5 = this.readClass(i1 + 6, achar);
            int i2;
            if ((i2 = this.readUnsignedShort(i1 + 8)) != 0) {
               s6 = this.readUTF8(this.a[i2], achar);
               s7 = this.readUTF8(this.a[i2] + 2, achar);
            }
         } else if ("Signature".equals(s8)) {
            s2 = this.readUTF8(i1 + 6, achar);
         } else if ("RuntimeVisibleAnnotations".equals(s8)) {
            i = i1 + 6;
         } else if ("Deprecated".equals(s8)) {
            l |= 131072;
         } else if ("Synthetic".equals(s8)) {
            l |= 4096;
         } else if ("SourceDebugExtension".equals(s8)) {
            int k7 = this.readInt(i1 + 2);
            s4 = this.readUTF(i1 + 6, k7, new char[k7]);
         } else if ("RuntimeInvisibleAnnotations".equals(s8)) {
            j = i1 + 6;
         } else {
            Attribute attribute1;
            if ((attribute1 = this.readAttribute(attrs, s8, i1 + 6, this.readInt(i1 + 2), achar, -1, (Label[])null)) != null) {
               attribute1.a = attribute;
               attribute = attribute1;
            }
         }

         i1 += 6 + this.readInt(i1 + 2);
         l4--;
      }

      classVisitor.visit(this.readInt(4), l, s, s2, s1, astring);
      if (!flag1 && (s3 != null || s4 != null)) {
         classVisitor.visitSource(s3, s4);
      }

      if (s5 != null) {
         classVisitor.visitOuterClass(s5, s6, s7);
      }

      for (int i5 = 1; i5 >= 0; i5--) {
         int b0;
         if ((b0 = i5 == 0 ? j : i) != 0) {
            int k5 = this.readUnsignedShort(b0);
            b0 += 2;

            while (k5 > 0) {
               b0 = this.readAnnotationValues(b0 + 2, achar, true, classVisitor.visitAnnotation(this.readUTF8(b0, achar), i5 != 0));
               k5--;
            }
         }
      }

      while (attribute != null) {
         Attribute attribute2 = attribute.a;
         attribute.a = null;
         classVisitor.visitAttribute(attribute);
         attribute = attribute2;
      }

      if (j1 != 0) {
         l4 = this.readUnsignedShort(j1);
         j1 += 2;

         while (l4 > 0) {
            classVisitor.visitInnerClass(
               this.readUnsignedShort(j1) == 0 ? null : this.readClass(j1, achar),
               this.readUnsignedShort(j1 + 2) == 0 ? null : this.readClass(j1 + 2, achar),
               this.readUnsignedShort(j1 + 4) == 0 ? null : this.readUTF8(j1 + 4, achar),
               this.readUnsignedShort(j1 + 6)
            );
            j1 += 8;
            l4--;
         }
      }

      l4 = this.readUnsignedShort(k);
      k += 2;

      while (l4 > 0) {
         l = this.readUnsignedShort(k);
         s = this.readUTF8(k + 2, achar);
         s1 = this.readUTF8(k + 4, achar);
         int l7 = 0;
         s2 = null;
         i = 0;
         j = 0;
         attribute = null;
         int l5 = this.readUnsignedShort(k + 6);
         k += 8;

         while (l5 > 0) {
            String s12 = this.readUTF8(k, achar);
            if ("ConstantValue".equals(s12)) {
               l7 = this.readUnsignedShort(k + 6);
            } else if ("Signature".equals(s12)) {
               s2 = this.readUTF8(k + 6, achar);
            } else if ("Deprecated".equals(s12)) {
               l |= 131072;
            } else if ("Synthetic".equals(s12)) {
               l |= 4096;
            } else if ("RuntimeVisibleAnnotations".equals(s12)) {
               i = k + 6;
            } else if ("RuntimeInvisibleAnnotations".equals(s12)) {
               j = k + 6;
            } else {
               Attribute attribute3;
               if ((attribute3 = this.readAttribute(attrs, s12, k + 6, this.readInt(k + 2), achar, -1, (Label[])null)) != null) {
                  attribute3.a = attribute;
                  attribute = attribute3;
               }
            }

            k += 6 + this.readInt(k + 2);
            l5--;
         }

         FieldVisitor fieldvisitor;
         if ((fieldvisitor = classVisitor.visitField(l, s, s1, s2, l7 == 0 ? null : this.readConst(l7, achar))) != null) {
            for (int i6 = 1; i6 >= 0; i6--) {
               int b1;
               if ((b1 = i6 == 0 ? j : i) != 0) {
                  int j2 = this.readUnsignedShort(b1);
                  b1 += 2;

                  while (j2 > 0) {
                     b1 = this.readAnnotationValues(b1 + 2, achar, true, fieldvisitor.visitAnnotation(this.readUTF8(b1, achar), i6 != 0));
                     j2--;
                  }
               }
            }

            while (attribute != null) {
               Attribute attribute4 = attribute.a;
               attribute.a = null;
               fieldvisitor.visitAttribute(attribute);
               attribute = attribute4;
            }
         }

         l4--;
      }

      l4 = this.readUnsignedShort(k);
      k += 2;

      while (l4 > 0) {
         l = this.readUnsignedShort(k);
         s = this.readUTF8(k + 2, achar);
         s1 = this.readUTF8(k + 4, achar);
         s2 = null;
         i = 0;
         j = 0;
         int i10 = 0;
         int k2 = 0;
         int l2 = 0;
         attribute = null;
         i1 = 0;
         j1 = 0;
         int j6 = this.readUnsignedShort(k + 6);
         k += 8;

         while (j6 > 0) {
            String s13 = this.readUTF8(k, achar);
            int i3 = this.readInt(k + 2);
            k += 6;
            if ("Code".equals(s13)) {
               if (!flag) {
                  i1 = k;
               }
            } else if ("Exceptions".equals(s13)) {
               j1 = k;
            } else if ("Signature".equals(s13)) {
               s2 = this.readUTF8(k, achar);
            } else if ("Deprecated".equals(s13)) {
               l |= 131072;
            } else if ("RuntimeVisibleAnnotations".equals(s13)) {
               i = k;
            } else if ("AnnotationDefault".equals(s13)) {
               i10 = k;
            } else if ("Synthetic".equals(s13)) {
               l |= 4096;
            } else if ("RuntimeInvisibleAnnotations".equals(s13)) {
               j = k;
            } else if ("RuntimeVisibleParameterAnnotations".equals(s13)) {
               k2 = k;
            } else if ("RuntimeInvisibleParameterAnnotations".equals(s13)) {
               l2 = k;
            } else {
               Attribute attribute5;
               if ((attribute5 = this.readAttribute(attrs, s13, k, i3, achar, -1, (Label[])null)) != null) {
                  attribute5.a = attribute;
                  attribute = attribute5;
               }
            }

            k += i3;
            j6--;
         }

         String[] astring1;
         if (j1 == 0) {
            astring1 = null;
         } else {
            astring1 = new String[this.readUnsignedShort(j1)];
            j1 += 2;

            for (int k6 = 0; k6 < astring1.length; k6++) {
               astring1[k6] = this.readClass(j1, achar);
               j1 += 2;
            }
         }

         MethodVisitor methodvisitor;
         if ((methodvisitor = classVisitor.visitMethod(l, s, s1, s2, astring1)) != null) {
            if (i10 != 0) {
               AnnotationVisitor annotationvisitor = methodvisitor.visitAnnotationDefault();
               this.readAnnotationValue(i10, achar, (String)null, annotationvisitor);
               if (annotationvisitor != null) {
                  annotationvisitor.visitEnd();
               }
            }

            for (int l6 = 1; l6 >= 0; l6--) {
               if ((j1 = l6 == 0 ? j : i) != 0) {
                  int j8 = this.readUnsignedShort(j1);
                  j1 += 2;

                  while (j8 > 0) {
                     j1 = this.readAnnotationValues(j1 + 2, achar, true, methodvisitor.visitAnnotation(this.readUTF8(j1, achar), l6 != 0));
                     j8--;
                  }
               }
            }

            if (k2 != 0) {
               this.readParameterAnnotations(k2, s1, achar, true, methodvisitor);
            }

            if (l2 != 0) {
               this.readParameterAnnotations(l2, s1, achar, false, methodvisitor);
            }

            while (attribute != null) {
               Attribute attribute6 = attribute.a;
               attribute.a = null;
               methodvisitor.visitAttribute(attribute);
               attribute = attribute6;
            }
         }

         if (methodvisitor != null && i1 != 0) {
            int j10 = this.readUnsignedShort(i1);
            i = this.readUnsignedShort(i1 + 2);
            j = this.readInt(i1 + 4);
            i1 += 8;
            int j3 = i1;
            i10 = i1 + j;
            methodvisitor.visitCode();
            Label[] alabel = new Label[j + 2];
            readLabel(j + 1, alabel);

            label815:
            while (i1 < i10) {
               j1 = i1 - j3;
               j = abyte[i1] & 255;
               switch (ClassWriter.TYPE[j]) {
                  case 0:
                  case 4:
                     i1++;
                     continue;
                  case 1:
                  case 3:
                  case 10:
                     i1 += 2;
                     continue;
                  case 2:
                  case 5:
                  case 6:
                  case 11:
                  case 12:
                     i1 += 3;
                     continue;
                  case 7:
                     i1 += 5;
                     continue;
                  case 8:
                     readLabel(j1 + this.readShort(i1 + 1), alabel);
                     i1 += 3;
                     continue;
                  case 9:
                     readLabel(j1 + this.readInt(i1 + 1), alabel);
                     i1 += 5;
                     continue;
                  case 13:
                     i1 = i1 + 4 - (j1 & 3);
                     readLabel(j1 + this.readInt(i1), alabel);
                     j6 = this.readInt(i1 + 8) - this.readInt(i1 + 4) + 1;
                     i1 += 12;

                     while (true) {
                        if (j6 <= 0) {
                           continue label815;
                        }

                        readLabel(j1 + this.readInt(i1), alabel);
                        i1 += 4;
                        j6--;
                     }
                  case 14:
                     i1 = i1 + 4 - (j1 & 3);
                     readLabel(j1 + this.readInt(i1), alabel);
                     j6 = this.readInt(i1 + 4);
                     i1 += 8;

                     while (true) {
                        if (j6 <= 0) {
                           continue label815;
                        }

                        readLabel(j1 + this.readInt(i1 + 4), alabel);
                        i1 += 8;
                        j6--;
                     }
                  case 15:
                  default:
                     i1 += 4;
                     continue;
                  case 16:
               }

               if ((abyte[i1 + 1] & 255) == 132) {
                  i1 += 6;
               } else {
                  i1 += 4;
               }
            }

            j6 = this.readUnsignedShort(i1);
            i1 += 2;

            while (j6 > 0) {
               Label label = readLabel(this.readUnsignedShort(i1), alabel);
               Label label1 = readLabel(this.readUnsignedShort(i1 + 2), alabel);
               Label label2 = readLabel(this.readUnsignedShort(i1 + 4), alabel);
               int k3;
               if ((k3 = this.readUnsignedShort(i1 + 6)) == 0) {
                  methodvisitor.visitTryCatchBlock(label, label1, label2, (String)null);
               } else {
                  methodvisitor.visitTryCatchBlock(label, label1, label2, this.readUTF8(this.a[k3], achar));
               }

               i1 += 8;
               j6--;
            }

            j = 0;
            l2 = 0;
            int i8 = 0;
            int k10 = 0;
            byte b2 = 0;
            int l10 = 0;
            int i11 = 0;
            int l3 = 0;
            int i4 = 0;
            Object[] aobject = null;
            Object[] aobject1 = null;
            boolean flag3 = true;
            j6 = this.readUnsignedShort(i1);
            i1 += 2;

            while (j6 > 0) {
               String s14 = this.readUTF8(i1, achar);
               if ("LocalVariableTable".equals(s14)) {
                  if (!flag1) {
                     j = i1 + 6;
                     int l8 = this.readUnsignedShort(i1 + 6);
                     j1 = i1 + 8;

                     while (l8 > 0) {
                        int j11 = this.readUnsignedShort(j1);
                        if (alabel[j11] == null) {
                           Label label5 = readLabel(j11, alabel);
                           label5.status |= 1;
                        }

                        j11 += this.readUnsignedShort(j1 + 2);
                        if (alabel[j11] == null) {
                           Label label6 = readLabel(j11, alabel);
                           label6.status |= 1;
                        }

                        j1 += 10;
                        l8--;
                     }
                  }
               } else if ("LocalVariableTypeTable".equals(s14)) {
                  l2 = i1 + 6;
               } else if ("LineNumberTable".equals(s14)) {
                  if (!flag1) {
                     int k8 = this.readUnsignedShort(i1 + 6);
                     j1 = i1 + 8;

                     while (k8 > 0) {
                        int j4 = this.readUnsignedShort(j1);
                        if (alabel[j4] == null) {
                           Label label3 = readLabel(j4, alabel);
                           label3.status |= 1;
                        }

                        alabel[j4].line = this.readUnsignedShort(j1 + 2);
                        j1 += 4;
                        k8--;
                     }
                  }
               } else if ("StackMapTable".equals(s14)) {
                  if ((flags & 4) == 0) {
                     i8 = i1 + 8;
                     k10 = this.readUnsignedShort(i1 + 6);
                  }
               } else if ("StackMap".equals(s14) && (flags & 4) == 0) {
                  i8 = i1 + 8;
                  k10 = this.readUnsignedShort(i1 + 6);
                  flag3 = false;
               }

               i1 += 6 + this.readInt(i1 + 2);
               j6--;
            }

            if (i8 != 0) {
               aobject = new Object[i];
               aobject1 = new Object[j10];
               if (flag2) {
                  int k11 = 0;
                  if ((l & 8) == 0) {
                     if ("<init>".equals(s)) {
                        k11++;
                        aobject[0] = Opcodes.UNINITIALIZED_THIS;
                     } else {
                        k11++;
                        aobject[0] = this.readClass(this.header + 2, achar);
                     }
                  }

                  j6 = 1;

                  label764:
                  while (true) {
                     int i9 = j6;
                     switch (s1.charAt(j6++)) {
                        case 'B':
                        case 'C':
                        case 'I':
                        case 'S':
                        case 'Z':
                           aobject[k11++] = Opcodes.INTEGER;
                           break;
                        case 'D':
                           aobject[k11++] = Opcodes.DOUBLE;
                           break;
                        case 'E':
                        case 'G':
                        case 'H':
                        case 'K':
                        case 'M':
                        case 'N':
                        case 'O':
                        case 'P':
                        case 'Q':
                        case 'R':
                        case 'T':
                        case 'U':
                        case 'V':
                        case 'W':
                        case 'X':
                        case 'Y':
                        default:
                           i11 = k11;
                           break label764;
                        case 'F':
                           aobject[k11++] = Opcodes.FLOAT;
                           break;
                        case 'J':
                           aobject[k11++] = Opcodes.LONG;
                           break;
                        case 'L':
                           while (s1.charAt(j6) != ';') {
                              j6++;
                           }

                           aobject[k11++] = s1.substring(i9 + 1, j6++);
                           break;
                        case '[':
                           while (s1.charAt(j6) == '[') {
                              j6++;
                           }

                           if (s1.charAt(j6) == 'L') {
                              j6++;

                              while (s1.charAt(j6) != ';') {
                                 j6++;
                              }
                           }

                           int j12 = k11++;
                           aobject[j12] = s1.substring(i9, ++j6);
                     }
                  }
               }

               l10 = -1;
            }

            i1 = j3;

            while (i1 < i10) {
               j1 = i1 - j3;
               Label label4;
               if ((label4 = alabel[j1]) != null) {
                  methodvisitor.visitLabel(label4);
                  if (!flag1 && label4.line > 0) {
                     methodvisitor.visitLineNumber(label4.line, label4);
                  }
               }

               while (aobject != null && (l10 == j1 || l10 == -1)) {
                  if (!flag3 || flag2) {
                     methodvisitor.visitFrame(-1, i11, aobject, i4, aobject1);
                  } else if (l10 != -1) {
                     methodvisitor.visitFrame(b2, l3, aobject, i4, aobject1);
                  }

                  if (k10 > 0) {
                     if (flag3) {
                        l = abyte[i8++] & 255;
                     } else {
                        l = 255;
                        l10 = -1;
                     }

                     l3 = 0;
                     int k12;
                     if (l < 64) {
                        k12 = l;
                        b2 = 3;
                        i4 = 0;
                     } else if (l < 128) {
                        k12 = l - 64;
                        i8 = this.readFrameType(aobject1, 0, i8, achar, alabel);
                        b2 = 4;
                        i4 = 1;
                     } else {
                        k12 = this.readUnsignedShort(i8);
                        i8 += 2;
                        if (l == 247) {
                           i8 = this.readFrameType(aobject1, 0, i8, achar, alabel);
                           b2 = 4;
                           i4 = 1;
                        } else if (l >= 248 && l < 251) {
                           b2 = 2;
                           l3 = 251 - l;
                           i11 -= l3;
                           i4 = 0;
                        } else if (l == 251) {
                           b2 = 3;
                           i4 = 0;
                        } else if (l < 255) {
                           j6 = flag2 ? i11 : 0;

                           for (int j9 = l - 251; j9 > 0; j9--) {
                              i8 = this.readFrameType(aobject, j6++, i8, achar, alabel);
                           }

                           b2 = 1;
                           l3 = l - 251;
                           i11 += l3;
                           i4 = 0;
                        } else {
                           b2 = 0;
                           int k4 = l3 = i11 = this.readUnsignedShort(i8);
                           i8 += 2;
                           j6 = 0;

                           while (k4 > 0) {
                              i8 = this.readFrameType(aobject, j6++, i8, achar, alabel);
                              k4--;
                           }

                           k4 = i4 = this.readUnsignedShort(i8);
                           i8 += 2;
                           j6 = 0;

                           while (k4 > 0) {
                              i8 = this.readFrameType(aobject1, j6++, i8, achar, alabel);
                              k4--;
                           }
                        }
                     }

                     readLabel(l10 += k12 + 1, alabel);
                     k10--;
                  } else {
                     aobject = null;
                  }
               }

               l = abyte[i1] & 255;
               switch (ClassWriter.TYPE[l]) {
                  case 0:
                     methodvisitor.visitInsn(l);
                     i1++;
                     break;
                  case 1:
                     methodvisitor.visitIntInsn(l, abyte[i1 + 1]);
                     i1 += 2;
                     break;
                  case 2:
                     methodvisitor.visitIntInsn(l, this.readShort(i1 + 1));
                     i1 += 3;
                     break;
                  case 3:
                     methodvisitor.visitVarInsn(l, abyte[i1 + 1] & 255);
                     i1 += 2;
                     break;
                  case 4:
                     if (l > 54) {
                        l -= 59;
                        methodvisitor.visitVarInsn(54 + (l >> 2), l & 3);
                     } else {
                        l -= 26;
                        methodvisitor.visitVarInsn(21 + (l >> 2), l & 3);
                     }

                     i1++;
                     break;
                  case 5:
                     methodvisitor.visitTypeInsn(l, this.readClass(i1 + 1, achar));
                     i1 += 3;
                     break;
                  case 6:
                  case 7:
                     int i13 = this.a[this.readUnsignedShort(i1 + 1)];
                     String s9 = this.readClass(i13, achar);
                     i13 = this.a[this.readUnsignedShort(i13 + 2)];
                     String s10 = this.readUTF8(i13, achar);
                     String s11 = this.readUTF8(i13 + 2, achar);
                     if (l < 182) {
                        methodvisitor.visitFieldInsn(l, s9, s10, s11);
                     } else {
                        methodvisitor.visitMethodInsn(l, s9, s10, s11);
                     }

                     if (l == 185) {
                        i1 += 5;
                     } else {
                        i1 += 3;
                     }
                     break;
                  case 8:
                     methodvisitor.visitJumpInsn(l, alabel[j1 + this.readShort(i1 + 1)]);
                     i1 += 3;
                     break;
                  case 9:
                     methodvisitor.visitJumpInsn(l - 33, alabel[j1 + this.readInt(i1 + 1)]);
                     i1 += 5;
                     break;
                  case 10:
                     methodvisitor.visitLdcInsn(this.readConst(abyte[i1 + 1] & 255, achar));
                     i1 += 2;
                     break;
                  case 11:
                     methodvisitor.visitLdcInsn(this.readConst(this.readUnsignedShort(i1 + 1), achar));
                     i1 += 3;
                     break;
                  case 12:
                     methodvisitor.visitIincInsn(abyte[i1 + 1] & 255, abyte[i1 + 2]);
                     i1 += 3;
                     break;
                  case 13:
                     i1 = i1 + 4 - (j1 & 3);
                     int i12 = j1 + this.readInt(i1);
                     int l12 = this.readInt(i1 + 4);
                     int k13 = this.readInt(i1 + 8);
                     i1 += 12;
                     Label[] alabel1 = new Label[k13 - l12 + 1];

                     for (int j7 = 0; j7 < alabel1.length; j7++) {
                        alabel1[j7] = alabel[j1 + this.readInt(i1)];
                        i1 += 4;
                     }

                     methodvisitor.visitTableSwitchInsn(l12, k13, alabel[i12], alabel1);
                     break;
                  case 14:
                     i1 = i1 + 4 - (j1 & 3);
                     int l11 = j1 + this.readInt(i1);
                     j6 = this.readInt(i1 + 4);
                     i1 += 8;
                     int[] aint = new int[j6];
                     Label[] alabel2 = new Label[j6];

                     for (int i7 = 0; i7 < aint.length; i7++) {
                        aint[i7] = this.readInt(i1);
                        alabel2[i7] = alabel[j1 + this.readInt(i1 + 4)];
                        i1 += 8;
                     }

                     methodvisitor.visitLookupSwitchInsn(alabel[l11], aint, alabel2);
                     break;
                  case 15:
                  default:
                     methodvisitor.visitMultiANewArrayInsn(this.readClass(i1 + 1, achar), abyte[i1 + 3] & 255);
                     i1 += 4;
                     break;
                  case 16:
                     if ((l = abyte[i1 + 1] & 255) == 132) {
                        methodvisitor.visitIincInsn(this.readUnsignedShort(i1 + 2), this.readShort(i1 + 4));
                        i1 += 6;
                     } else {
                        methodvisitor.visitVarInsn(l, this.readUnsignedShort(i1 + 2));
                        i1 += 4;
                     }
               }
            }

            Label label7;
            if ((label7 = alabel[i10 - j3]) != null) {
               methodvisitor.visitLabel(label7);
            }

            if (!flag1 && j != 0) {
               int[] aint1 = null;
               if (l2 != 0) {
                  int k9 = this.readUnsignedShort(l2) * 3;
                  j1 = l2 + 2;
                  aint1 = new int[k9];

                  while (k9 > 0) {
                     aint1[--k9] = j1 + 6;
                     aint1[--k9] = this.readUnsignedShort(j1 + 8);
                     aint1[--k9] = this.readUnsignedShort(j1);
                     j1 += 10;
                  }
               }

               int l9 = this.readUnsignedShort(j);
               j1 = j + 2;

               while (l9 > 0) {
                  int j13 = this.readUnsignedShort(j1);
                  int l13 = this.readUnsignedShort(j1 + 2);
                  int i14 = this.readUnsignedShort(j1 + 8);
                  String s15 = null;
                  if (aint1 != null) {
                     for (int b3 = 0; b3 < aint1.length; b3 += 3) {
                        if (aint1[b3] == j13 && aint1[b3 + 1] == i14) {
                           s15 = this.readUTF8(aint1[b3 + 2], achar);
                           break;
                        }
                     }
                  }

                  methodvisitor.visitLocalVariable(this.readUTF8(j1 + 4, achar), this.readUTF8(j1 + 6, achar), s15, alabel[j13], alabel[j13 + l13], i14);
                  j1 += 10;
                  l9--;
               }
            }

            methodvisitor.visitMaxs(j10, i);
         }

         if (methodvisitor != null) {
            methodvisitor.visitEnd();
         }

         l4--;
      }

      classVisitor.visitEnd();
   }

   public int readFrameType(Object[] frame, int index, int v, char[] buf, Label[] labels) {
      switch (this.b[v++] & 0xFF) {
         case 0:
            frame[index] = Opcodes.TOP;
            break;
         case 1:
            frame[index] = Opcodes.INTEGER;
            break;
         case 2:
            frame[index] = Opcodes.FLOAT;
            break;
         case 3:
            frame[index] = Opcodes.DOUBLE;
            break;
         case 4:
            frame[index] = Opcodes.LONG;
            break;
         case 5:
            frame[index] = Opcodes.NULL;
            break;
         case 6:
            frame[index] = Opcodes.UNINITIALIZED_THIS;
            break;
         case 7:
            frame[index] = this.readClass(v, buf);
            v += 2;
            break;
         default:
            frame[index] = readLabel(this.readUnsignedShort(v), labels);
            v += 2;
      }

      return v;
   }

   public int readAnnotationValues(int v, char[] buf, boolean named, AnnotationVisitor av) {
      int i = this.readUnsignedShort(v);
      v += 2;
      if (named) {
         while (i > 0) {
            v = this.readAnnotationValue(v + 2, buf, this.readUTF8(v, buf), av);
            i--;
         }
      } else {
         while (i > 0) {
            v = this.readAnnotationValue(v, buf, (String)null, av);
            i--;
         }
      }

      if (av != null) {
         av.visitEnd();
      }

      return v;
   }

   public Attribute readAttribute(Attribute[] attrs, String type, int off, int len, char[] buf, int codeOff, Label[] labels) {
      for (int i = 0; i < attrs.length; i++) {
         if (attrs[i].type.equals(type)) {
            return attrs[i].read(this, off, len);
         }
      }

      return new Attribute(type).read(this, off, len);
   }

   public ClassReader(byte[] bytes) {
      this(bytes, 0);
   }

   public String readClass(int index, char[] buf) {
      return this.readUTF8(this.a[this.readUnsignedShort(index)], buf);
   }

   public int readAnnotationValue(int v, char[] buf, String name, AnnotationVisitor av) {
      if (av == null) {
         switch (this.b[v] & 0xFF) {
            case 64:
               return this.readAnnotationValues(v + 3, buf, true, (AnnotationVisitor)null);
            case 91:
               return this.readAnnotationValues(v + 1, buf, false, (AnnotationVisitor)null);
            case 101:
               return v + 5;
            default:
               return v + 3;
         }
      } else {
         switch (this.b[v++] & 0xFF) {
            case 64:
               v = this.readAnnotationValues(v + 2, buf, true, av.visitAnnotation(name, this.readUTF8(v, buf)));
            case 65:
            case 69:
            case 71:
            case 72:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 84:
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case 92:
            case 93:
            case 94:
            case 95:
            case 96:
            case 97:
            case 98:
            case 100:
            case 102:
            case 103:
            case 104:
            case 105:
            case 106:
            case 107:
            case 108:
            case 109:
            case 110:
            case 111:
            case 112:
            case 113:
            case 114:
            default:
               break;
            case 66:
               av.visit(name, new Byte((byte)this.readInt(this.a[this.readUnsignedShort(v)])));
               v += 2;
               break;
            case 67:
               av.visit(name, new Character((char)this.readInt(this.a[this.readUnsignedShort(v)])));
               v += 2;
               break;
            case 68:
            case 70:
            case 73:
            case 74:
               av.visit(name, this.readConst(this.readUnsignedShort(v), buf));
               v += 2;
               break;
            case 83:
               av.visit(name, new Short((short)this.readInt(this.a[this.readUnsignedShort(v)])));
               v += 2;
               break;
            case 90:
               av.visit(name, this.readInt(this.a[this.readUnsignedShort(v)]) == 0 ? Boolean.FALSE : Boolean.TRUE);
               v += 2;
               break;
            case 91:
               int i = this.readUnsignedShort(v);
               v += 2;
               if (i == 0) {
                  return this.readAnnotationValues(v - 2, buf, false, av.visitArray(name));
               }

               switch (this.b[v++] & 0xFF) {
                  case 66:
                     byte[] abyte = new byte[i];

                     for (int i2 = 0; i2 < i; i2++) {
                        abyte[i2] = (byte)this.readInt(this.a[this.readUnsignedShort(v)]);
                        v += 3;
                     }

                     av.visit(name, abyte);
                     return v - 1;
                  case 67:
                     buf = new char[i];

                     for (int l1 = 0; l1 < i; l1++) {
                        buf[l1] = (char)this.readInt(this.a[this.readUnsignedShort(v)]);
                        v += 3;
                     }

                     av.visit(name, buf);
                     return v - 1;
                  case 68:
                     double[] adouble = new double[i];

                     for (int k1 = 0; k1 < i; k1++) {
                        adouble[k1] = Double.longBitsToDouble(this.readLong(this.a[this.readUnsignedShort(v)]));
                        v += 3;
                     }

                     av.visit(name, adouble);
                     return v - 1;
                  case 69:
                  case 71:
                  case 72:
                  case 75:
                  case 76:
                  case 77:
                  case 78:
                  case 79:
                  case 80:
                  case 81:
                  case 82:
                  case 84:
                  case 85:
                  case 86:
                  case 87:
                  case 88:
                  case 89:
                  default:
                     return this.readAnnotationValues(v - 3, buf, false, av.visitArray(name));
                  case 70:
                     float[] afloat = new float[i];

                     for (int j1 = 0; j1 < i; j1++) {
                        afloat[j1] = Float.intBitsToFloat(this.readInt(this.a[this.readUnsignedShort(v)]));
                        v += 3;
                     }

                     av.visit(name, afloat);
                     return v - 1;
                  case 73:
                     int[] aint = new int[i];

                     for (int i1 = 0; i1 < i; i1++) {
                        aint[i1] = this.readInt(this.a[this.readUnsignedShort(v)]);
                        v += 3;
                     }

                     av.visit(name, aint);
                     return v - 1;
                  case 74:
                     long[] along = new long[i];

                     for (int l = 0; l < i; l++) {
                        along[l] = this.readLong(this.a[this.readUnsignedShort(v)]);
                        v += 3;
                     }

                     av.visit(name, along);
                     return v - 1;
                  case 83:
                     short[] ashort = new short[i];

                     for (int k = 0; k < i; k++) {
                        ashort[k] = (short)this.readInt(this.a[this.readUnsignedShort(v)]);
                        v += 3;
                     }

                     av.visit(name, ashort);
                     return v - 1;
                  case 90:
                     boolean[] aboolean = new boolean[i];

                     for (int j = 0; j < i; j++) {
                        aboolean[j] = this.readInt(this.a[this.readUnsignedShort(v)]) != 0;
                        v += 3;
                     }

                     av.visit(name, aboolean);
                     return v - 1;
               }
            case 99:
               av.visit(name, Type.getType(this.readUTF8(v, buf)));
               v += 2;
               break;
            case 101:
               av.visitEnum(name, this.readUTF8(v, buf), this.readUTF8(v + 2, buf));
               v += 4;
               break;
            case 115:
               av.visit(name, this.readUTF8(v, buf));
               v += 2;
         }

         return v;
      }
   }

   public String readUTF8(int index, char[] buf) {
      int i = this.readUnsignedShort(index);
      String s;
      if ((s = this.strings[i]) != null) {
         return s;
      }

      index = this.a[i];
      return this.strings[i] = this.readUTF(index + 2, this.readUnsignedShort(index), buf);
   }

   public ClassReader(byte[] bytes, int off) {
      this.b = bytes;
      this.a = new int[this.readUnsignedShort(8)];
      off = this.a.length;
      this.strings = new String[off];
      int i = 0;
      int j = 10;

      for (int k = 1; k < off; k++) {
         this.a[k] = j + 1;
         int l;
         switch (bytes[j]) {
            case 1:
               if ((l = 3 + this.readUnsignedShort(j + 1)) > i) {
                  i = l;
               }
               break;
            case 2:
            case 7:
            case 8:
            default:
               l = 3;
               break;
            case 3:
            case 4:
            case 9:
            case 10:
            case 11:
            case 12:
               l = 5;
               break;
            case 5:
            case 6:
               l = 9;
               k++;
         }

         j += l;
      }

      this.maxStringLength = i;
      this.header = j;
   }

   public Object readConst(int item, char[] buf) {
      item = this.a[item];
      switch (this.b[item - 1]) {
         case 3:
            return new Integer(this.readInt(item));
         case 4:
            return new Float(Float.intBitsToFloat(this.readInt(item)));
         case 5:
            return new Long(this.readLong(item));
         case 6:
            return new Double(Double.longBitsToDouble(this.readLong(item)));
         case 7:
            return Type.getObjectType(this.readUTF8(item, buf));
         default:
            return this.readUTF8(item, buf);
      }
   }
}
