package emu;

public final class MethodWriter implements MethodVisitor {
   public ByteVector r = new ByteVector();
   public MethodWriter next;
   public final ClassWriter cw;
   public int c;
   public final int d;
   public final int e;
   public final String f;
   public String g;
   public int j;
   public int[] k;
   public final int M;
   public int t;
   public Label N;
   public Handler lastHandler;
   public int y;
   public int u;
   public int lineNumberCount;
   public int w;
   public int localVarTypeCount;
   public int R;
   public boolean K;
   public ByteVector annd;
   public AnnotationWriter[] panns;
   public ByteVector I;
   public int Q;
   public ByteVector v;
   public AnnotationWriter anns;
   public int L;
   public int s;
   public Label O;
   public Attribute q;
   public ByteVector G;
   public Handler B;
   public int A;
   public ByteVector E;
   public Attribute J;
   public Label P;
   public int S;
   public AnnotationWriter ianns;
   public int localVarCount;
   public int h;
   public int[] x;
   public int i;
   public int[] z;
   public AnnotationWriter[] ipanns;

   public void addSuccessor(int info, Label successor) {
      Edge edge;
      (edge = new Edge()).info = info;
      edge.successor = successor;
      edge.next = this.P.j;
      this.P.j = edge;
   }

   public static int getArgumentsAndReturnSizes(String desc) {
      int ix = 1;
      int jx = 1;

      char c0;
      while ((c0 = desc.charAt(jx++)) != ')') {
         if (c0 == 'L') {
            while (desc.charAt(jx++) != ';') {
            }

            ix++;
         } else if (c0 != '[') {
            if (c0 != 'D' && c0 != 'J') {
               ix++;
            } else {
               ix += 2;
            }
         } else {
            while ((c0 = desc.charAt(jx)) == '[') {
               jx++;
            }

            if (c0 == 'D' || c0 == 'J') {
               ix--;
            }
         }
      }

      c0 = desc.charAt(jx);
      return ix << 2 | (c0 == 86 ? 0 : (c0 != 68 && c0 != 74 ? 1 : 2));
   }

   public void visitSwitchInsn(Label dflt, Label[] labels) {
      if (this.P != null) {
         if (this.M == 0) {
            this.P.h.execute(171, 0, (ClassWriter)null, (Item)null);
            this.addSuccessor(0, dflt);
            Label label = dflt.getFirst();
            label.status |= 16;

            for (int jx = 0; jx < labels.length; jx++) {
               this.addSuccessor(0, labels[jx]);
               label = labels[jx].getFirst();
               label.status |= 16;
            }
         } else {
            this.Q--;
            this.addSuccessor(this.Q, dflt);

            for (int ix = 0; ix < labels.length; ix++) {
               this.addSuccessor(this.Q, labels[ix]);
            }
         }

         this.noSuccessor();
      }
   }

   @Override
   public final AnnotationVisitor visitParameterAnnotation(int parameter, String desc, boolean visible) {
      ByteVector bytevector = new ByteVector();
      if ("Ljava/lang/Synthetic;".equals(desc)) {
         this.S = Math.max(this.S, parameter + 1);
         return new AnnotationWriter(this.cw, false, bytevector, (ByteVector)null, 0);
      }

      bytevector.putShort(this.cw.newUTF8(desc)).putShort(0);
      AnnotationWriter annotationwriter = new AnnotationWriter(this.cw, true, bytevector, bytevector, 2);
      if (visible) {
         if (this.panns == null) {
            this.panns = new AnnotationWriter[Type.getArgumentTypes(this.f).length];
         }

         annotationwriter.g = this.panns[parameter];
         this.panns[parameter] = annotationwriter;
      } else {
         if (this.ipanns == null) {
            this.ipanns = new AnnotationWriter[Type.getArgumentTypes(this.f).length];
         }

         annotationwriter.g = this.ipanns[parameter];
         this.ipanns[parameter] = annotationwriter;
      }

      return annotationwriter;
   }

   @Override
   public final void visitIntInsn(int opcode, int operand) {
      if (this.P != null) {
         if (this.M == 0) {
            this.P.h.execute(opcode, operand, (ClassWriter)null, (Item)null);
         } else if (opcode != 188) {
            int ix;
            if ((ix = this.Q + 1) > this.R) {
               this.R = ix;
            }

            this.Q = ix;
         }
      }

      if (opcode == 17) {
         this.r.put12(opcode, operand);
      } else {
         this.r.put11(opcode, operand);
      }
   }

   @Override
   public final void visitMaxs(int maxStack, int maxLocals) {
      if (this.M == 0) {
         for (Handler handler = this.B; handler != null; handler = handler.next) {
            Label label2 = handler.start.getFirst();
            Label label = handler.handler.getFirst();
            Label label1 = handler.end.getFirst();
            String sx = handler.desc == null ? "java/lang/Throwable" : handler.desc;
            int ix = 24117248 | this.cw.c(sx);

            for (label.status |= 16; label2 != label1; label2 = label2.i) {
               Edge edge;
               (edge = new Edge()).info = ix;
               edge.successor = label;
               edge.next = label2.j;
               label2.j = edge;
            }
         }

         Frame frame2 = this.N.h;
         Type[] atype = Type.getArgumentTypes(this.f);
         frame2.initInputFrame(this.cw, this.c, atype, this.t);
         this.b(frame2);
         int jx = 0;
         Label label3 = this.N;

         while (label3 != null) {
            Label label4 = label3;
            label3 = label3.k;
            label4.k = null;
            frame2 = label4.h;
            if ((label4.status & 16) != 0) {
               label4.status |= 32;
            }

            label4.status |= 64;
            int kx;
            if ((kx = frame2.inputStack.length + label4.g) > jx) {
               jx = kx;
            }

            for (Edge edge1 = label4.j; edge1 != null; edge1 = edge1.next) {
               Label label5 = edge1.successor.getFirst();
               int l = edge1.info;
               Frame frame = label5.h;
               ClassWriter classwriter = this.cw;
               Frame frame1 = frame2;
               boolean flag = false;
               int i1 = frame2.inputLocals.length;
               int j1 = frame2.inputStack.length;
               if (frame.inputLocals == null) {
                  frame.inputLocals = new int[i1];
                  flag = true;
               }

               for (int k1 = 0; k1 < i1; k1++) {
                  int l1;
                  if (frame1.outputLocals != null && k1 < frame1.outputLocals.length && (l1 = frame1.outputLocals[k1]) != 0) {
                     int i2 = l1 & -268435456;
                     int j2;
                     if ((j2 = l1 & 251658240) == 33554432) {
                        l1 = i2 + frame1.inputLocals[l1 & 16777215];
                     } else if (j2 == 50331648) {
                        l1 = i2 + frame1.inputStack[j1 - (l1 & 16777215)];
                     } else {
                        l1 = l1;
                     }
                  } else {
                     l1 = frame1.inputLocals[k1];
                  }

                  if (frame1.initializations != null) {
                     l1 = frame1.init(classwriter, l1);
                  }

                  flag |= Frame.merge(classwriter, l1, frame.inputLocals, k1);
               }

               if (l > 0) {
                  for (int i4 = 0; i4 < i1; i4++) {
                     int l4 = frame1.inputLocals[i4];
                     flag |= Frame.merge(classwriter, l4, frame.inputLocals, i4);
                  }

                  if (frame.inputStack == null) {
                     frame.inputStack = new int[1];
                     flag = true;
                  }

                  flag |= Frame.merge(classwriter, l, frame.inputStack, 0);
               } else {
                  l = frame1.inputStack.length + frame1.owner.f;
                  if (frame.inputStack == null) {
                     frame.inputStack = new int[l + frame1.outputStackTop];
                     flag = true;
                  }

                  for (int k3 = 0; k3 < l; k3++) {
                     int j4 = frame1.inputStack[k3];
                     if (frame1.initializations != null) {
                        j4 = frame1.init(classwriter, j4);
                     }

                     flag |= Frame.merge(classwriter, j4, frame.inputStack, k3);
                  }

                  for (int l3 = 0; l3 < frame1.outputStackTop; l3++) {
                     int k4;
                     int i5 = (k4 = frame1.outputStack[l3]) & -268435456;
                     int j5;
                     if ((j5 = k4 & 251658240) == 33554432) {
                        k4 = i5 + frame1.inputLocals[k4 & 16777215];
                     } else if (j5 == 50331648) {
                        k4 = i5 + frame1.inputStack[j1 - (k4 & 16777215)];
                     } else {
                        k4 = k4;
                     }

                     if (frame1.initializations != null) {
                        k4 = frame1.init(classwriter, k4);
                     }

                     flag |= Frame.merge(classwriter, k4, frame.inputStack, l + l3);
                  }
               }

               if (flag && label5.k == null) {
                  label5.k = label3;
                  label3 = label5;
               }
            }
         }

         this.s = jx;

         for (Label label15 = this.N; label15 != null; label15 = label15.i) {
            frame2 = label15.h;
            if ((label15.status & 32) != 0) {
               this.b(frame2);
            }

            if ((label15.status & 64) == 0) {
               Label label16 = label15.i;
               maxStack = label15.position;
               int j3;
               if ((j3 = (label16 == null ? this.r.length : label16.position) - 1) >= maxStack) {
                  for (int i3 = maxStack; i3 < j3; i3++) {
                     this.r.data[i3] = 0;
                  }

                  this.r.data[j3] = -65;
                  this.startFrame(maxStack, 0, 1);
                  this.z[this.y++] = 24117248 | this.cw.c("java/lang/Throwable");
                  this.b();
               }
            }
         }
      } else if (this.M != 1) {
         this.s = maxStack;
         this.t = maxLocals;
      } else {
         for (Handler handler1 = this.B; handler1 != null; handler1 = handler1.next) {
            Label label14 = handler1.start;
            Label label6 = handler1.handler;

            for (Label label10 = handler1.end; label14 != label10; label14 = label14.i) {
               Edge edge3;
               (edge3 = new Edge()).info = Integer.MAX_VALUE;
               edge3.successor = label6;
               if ((label14.status & 128) == 0) {
                  edge3.next = label14.j;
                  label14.j = edge3;
               } else {
                  edge3.next = label14.j.next.next;
                  label14.j.next.next = edge3;
               }
            }
         }

         if (this.L > 0) {
            maxLocals = 0;
            this.N.b((Label)null, 1L, this.L);

            for (Label label7 = this.N; label7 != null; label7 = label7.i) {
               if ((label7.status & 128) != 0) {
                  Label label11 = label7.j.next.successor;
                  if ((label7.j.next.successor.status & 1024) == 0) {
                     maxLocals++;
                     label11.b((Label)null, maxLocals / 32L << 32 | 1L << maxLocals % 32, this.L);
                  }
               }
            }

            for (Label label8 = this.N; label8 != null; label8 = label8.i) {
               if ((label8.status & 128) != 0) {
                  for (Label label12 = this.N; label12 != null; label12 = label12.i) {
                     label12.status &= -1025;
                  }

                  label8.j.next.successor.b(label8, 0L, this.L);
               }
            }
         }

         maxLocals = 0;
         Label label9 = this.N;

         while (label9 != null) {
            Label label13 = label9;
            label9 = label9.k;
            int l2 = label13.f;
            int k2;
            if ((k2 = label13.f + label13.g) > maxLocals) {
               maxLocals = k2;
            }

            Edge edge2 = label13.j;
            if ((label13.status & 128) != 0) {
               edge2 = edge2.next;
            }

            for (; edge2 != null; edge2 = edge2.next) {
               label13 = edge2.successor;
               if ((edge2.successor.status & 8) == 0) {
                  label13.f = edge2.info == Integer.MAX_VALUE ? 1 : l2 + edge2.info;
                  label13.status |= 8;
                  label13.k = label9;
                  label9 = label13;
               }
            }
         }

         this.s = maxLocals;
      }
   }

   @Override
   public final void visitVarInsn(int opcode, int varIndex) {
      if (this.P != null) {
         if (this.M == 0) {
            this.P.h.execute(opcode, varIndex, (ClassWriter)null, (Item)null);
         } else if (opcode == 169) {
            Label label = this.P;
            label.status |= 256;
            this.P.f = this.Q;
            this.noSuccessor();
         } else {
            int ix;
            if ((ix = this.Q + Frame.SIZE[opcode]) > this.R) {
               this.R = ix;
            }

            this.Q = ix;
         }
      }

      if (this.M != 2) {
         int jx;
         if (opcode != 22 && opcode != 24 && opcode != 55 && opcode != 57) {
            jx = varIndex + 1;
         } else {
            jx = varIndex + 2;
         }

         if (jx > this.t) {
            this.t = jx;
         }
      }

      if (varIndex < 4 && opcode != 169) {
         int kx;
         if (opcode < 54) {
            kx = 26 + (opcode - 21 << 2) + varIndex;
         } else {
            kx = 59 + (opcode - 54 << 2) + varIndex;
         }

         this.r.putByte(kx);
      } else if (varIndex >= 256) {
         this.r.putByte(196).put12(opcode, varIndex);
      } else {
         this.r.put11(opcode, varIndex);
      }

      if (opcode >= 54 && this.M == 0 && this.A > 0) {
         this.visitLabel(new Label());
      }
   }

   @Override
   public final void visitTableSwitchInsn(int min, int max, Label dflt, Label[] labels) {
      int ix = this.r.length;
      this.r.putByte(170);
      ByteVector bytevector = this.r;
      bytevector.length = bytevector.length + (4 - this.r.length % 4) % 4;
      dflt.put(this.r, ix, true);
      this.r.putInt(min).putInt(max);

      for (int jx = 0; jx < labels.length; jx++) {
         labels[jx].put(this.r, ix, true);
      }

      this.visitSwitchInsn(dflt, labels);
   }

   @Override
   public final AnnotationVisitor visitAnnotationDefault() {
      this.annd = new ByteVector();
      return new AnnotationWriter(this.cw, false, this.annd, (ByteVector)null, 0);
   }

   @Override
   public final void visitIincInsn(int varIndex, int increment) {
      if (this.P != null && this.M == 0) {
         this.P.h.execute(132, varIndex, (ClassWriter)null, (Item)null);
      }

      int ix;
      if (this.M != 2 && (ix = varIndex + 1) > this.t) {
         this.t = ix;
      }

      if (varIndex <= 255 && increment <= 127 && increment >= -128) {
         this.r.putByte(132).put11(varIndex, increment);
      } else {
         this.r.putByte(196).put12(132, varIndex).putShort(increment);
      }
   }

   @Override
   public final void visitMultiANewArrayInsn(String desc, int dims) {
      Item item = this.cw.a(desc);
      if (this.P != null) {
         if (this.M == 0) {
            this.P.h.execute(197, dims, this.cw, item);
         } else {
            this.Q += 1 - dims;
         }
      }

      this.r.put12(197, item.index).putByte(dims);
   }

   public void noSuccessor() {
      if (this.M == 0) {
         Label label;
         (label = new Label()).h = new Frame();
         label.h.owner = label;
         label.resolve(this.r.length, this.r.data);
         this.O.i = label;
         this.O = label;
      } else {
         this.P.g = this.R;
      }

      this.P = null;
   }

   public void startFrame(int offset, int nLocal, int nStack) {
      int ix = nLocal + 3 + nStack;
      if (this.z == null || this.z.length < ix) {
         this.z = new int[ix];
      }

      this.z[0] = offset;
      this.z[1] = nLocal;
      this.z[2] = nStack;
      this.y = 3;
   }

   @Override
   public final void visitInsn(int opcode) {
      this.r.putByte(opcode);
      if (this.P != null) {
         if (this.M == 0) {
            this.P.h.execute(opcode, 0, (ClassWriter)null, (Item)null);
         } else {
            int ix;
            if ((ix = this.Q + Frame.SIZE[opcode]) > this.R) {
               this.R = ix;
            }

            this.Q = ix;
         }

         if (opcode >= 172 && opcode <= 177 || opcode == 191) {
            this.noSuccessor();
         }
      }
   }

   @Override
   public final void visitLineNumber(int line, Label start) {
      if (this.I == null) {
         this.I = new ByteVector();
      }

      this.lineNumberCount++;
      this.I.putShort(start.position);
      this.I.putShort(line);
   }

   @Override
   public final void visitTypeInsn(int opcode, String type) {
      Item item = this.cw.a(type);
      if (this.P != null) {
         if (this.M == 0) {
            this.P.h.execute(opcode, this.r.length, this.cw, item);
         } else if (opcode == 187) {
            int ix;
            if ((ix = this.Q + 1) > this.R) {
               this.R = ix;
            }

            this.Q = ix;
         }
      }

      this.r.put12(opcode, item.index);
   }

   public static void writeShort(byte[] b, int index, int value) {
      b[index] = (byte)(value >>> 8);
      b[index + 1] = (byte)value;
   }

   public static int getNewOffset(int[] indexes, int[] sizes, int begin, int end) {
      int ix = end - begin;

      for (int jx = 0; jx < indexes.length; jx++) {
         if (begin < indexes[jx] && indexes[jx] <= end) {
            ix += sizes[jx];
         } else if (end < indexes[jx] && indexes[jx] <= begin) {
            ix -= sizes[jx];
         }
      }

      return ix;
   }

   public static int c(byte[] b, int index) {
      return (b[index] & 0xFF) << 8 | b[index + 1] & 0xFF;
   }

   @Override
   public final void visitCode() {
   }

   @Override
   public final void visitFrame(int type, int nLocal, Object[] local, int nStack, Object[] stack) {
      if (this.M != 0) {
         if (type == -1) {
            this.startFrame(this.r.length, nLocal, nStack);

            for (int ix = 0; ix < nLocal; ix++) {
               if (local[ix] instanceof String) {
                  this.z[this.y++] = 24117248 | this.cw.c((String)local[ix]);
               } else if (local[ix] instanceof Integer) {
                  this.z[this.y++] = (Integer)local[ix];
               } else {
                  this.z[this.y++] = 25165824 | this.cw.addUninitializedType("", ((Label)local[ix]).position);
               }
            }

            for (int i1 = 0; i1 < nStack; i1++) {
               if (stack[i1] instanceof String) {
                  this.z[this.y++] = 24117248 | this.cw.c((String)stack[i1]);
               } else if (stack[i1] instanceof Integer) {
                  this.z[this.y++] = (Integer)stack[i1];
               } else {
                  this.z[this.y++] = 25165824 | this.cw.addUninitializedType("", ((Label)stack[i1]).position);
               }
            }

            this.b();
         } else {
            int j1;
            if (this.v == null) {
               this.v = new ByteVector();
               j1 = this.r.length;
            } else {
               j1 = this.r.length - this.w - 1;
            }

            switch (type) {
               case 0:
                  this.v.putByte(255).putShort(j1).putShort(nLocal);

                  for (int kx = 0; kx < nLocal; kx++) {
                     this.writeFrameType(local[kx]);
                  }

                  this.v.putShort(nStack);

                  for (int l = 0; l < nStack; l++) {
                     this.writeFrameType(stack[l]);
                  }
                  break;
               case 1:
                  this.v.putByte(nLocal + 251).putShort(j1);

                  for (int jx = 0; jx < nLocal; jx++) {
                     this.writeFrameType(local[jx]);
                  }
                  break;
               case 2:
                  this.v.putByte(251 - nLocal).putShort(j1);
                  break;
               case 3:
                  if (j1 < 64) {
                     this.v.putByte(j1);
                  } else {
                     this.v.putByte(251).putShort(j1);
                  }
                  break;
               case 4:
                  if (j1 < 64) {
                     this.v.putByte(j1 + 64);
                  } else {
                     this.v.putByte(247).putShort(j1);
                  }

                  this.writeFrameType(stack[0]);
            }

            this.w = this.r.length;
            this.u++;
         }
      }
   }

   @Override
   public final void visitEnd() {
   }

   @Override
   public final void visitLdcInsn(Object cst) {
      Item item = this.cw.newConstItem(cst);
      if (this.P != null) {
         if (this.M == 0) {
            this.P.h.execute(18, 0, this.cw, item);
         } else {
            int ix;
            if (item.type != 5 && item.type != 6) {
               ix = this.Q + 1;
            } else {
               ix = this.Q + 2;
            }

            if (ix > this.R) {
               this.R = ix;
            }

            this.Q = ix;
         }
      }

      int jx = item.index;
      if (item.type == 5 || item.type == 6) {
         this.r.put12(20, jx);
      } else if (jx >= 256) {
         this.r.put12(19, jx);
      } else {
         this.r.put11(18, jx);
      }
   }

   public void writeFrameType(Object type) {
      if (type instanceof String) {
         this.v.putByte(7).putShort(this.cw.newClass((String)type));
      } else if (type instanceof Integer) {
         this.v.putByte((Integer)type);
      } else {
         this.v.putByte(8).putShort(((Label)type).position);
      }
   }

   @Override
   public final void visitFieldInsn(int opcode, String owner, String name, String desc) {
      ClassWriter classwriter = this.cw;
      String sx = name;
      name = owner;
      ClassWriter classwriter1 = classwriter;
      classwriter.key3.set(9, name, sx, desc);
      Item item;
      if ((item = classwriter1.get(classwriter1.key3)) == null) {
         classwriter1.put122(9, classwriter1.newClass(name), classwriter1.newNameType(sx, desc));
         item = new Item(classwriter1.index++, classwriter1.key3);
         classwriter1.put(item);
      }

      if (this.P != null) {
         if (this.M == 0) {
            this.P.h.execute(opcode, 0, this.cw, item);
         } else {
            int ix;
            label84: {
               char c0 = desc.charAt(0);
               switch (opcode) {
                  case 178:
                     ix = this.Q + (c0 != 'D' && c0 != 'J' ? 1 : 2);
                     break label84;
                  case 179:
                     ix = this.Q + (c0 != 'D' && c0 != 'J' ? -1 : -2);
                     break label84;
                  case 180:
                     ix = this.Q + (c0 != 'D' && c0 != 'J' ? 0 : 1);
                     break label84;
               }

               ix = this.Q + (c0 != 'D' && c0 != 'J' ? -2 : -3);
            }

            if (ix > this.R) {
               this.R = ix;
            }

            this.Q = ix;
         }
      }

      this.r.put12(opcode, item.index);
   }

   @Override
   public final void visitLookupSwitchInsn(Label dflt, int[] keys, Label[] labels) {
      int ix = this.r.length;
      this.r.putByte(171);
      ByteVector bytevector = this.r;
      bytevector.length = bytevector.length + (4 - this.r.length % 4) % 4;
      dflt.put(this.r, ix, true);
      this.r.putInt(labels.length);

      for (int jx = 0; jx < labels.length; jx++) {
         this.r.putInt(keys[jx]);
         labels[jx].put(this.r, ix, true);
      }

      this.visitSwitchInsn(dflt, labels);
   }

   public static void getNewOffset(int[] indexes, int[] sizes, Label label) {
      if ((label.status & 4) == 0) {
         label.position = getNewOffset(indexes, sizes, 0, label.position);
         label.status |= 4;
      }
   }

   @Override
   public final void visitMethodInsn(int opcode, String owner, String name, String desc) {
      boolean flag = opcode == 185;
      String sx = name;
      name = owner;
      ClassWriter classwriter = this.cw;
      int ix = flag ? 11 : 10;
      classwriter.key3.set(ix, name, sx, desc);
      Item item;
      if ((item = classwriter.get(classwriter.key3)) == null) {
         classwriter.put122(ix, classwriter.newClass(name), classwriter.newNameType(sx, desc));
         item = new Item(classwriter.index++, classwriter.key3);
         classwriter.put(item);
      }

      int jx = item.intVal;
      if (this.P != null) {
         if (this.M == 0) {
            this.P.h.execute(opcode, 0, this.cw, item);
         } else {
            if (jx == 0) {
               jx = getArgumentsAndReturnSizes(desc);
               item.intVal = jx;
            }

            int kx;
            if (opcode == 184) {
               kx = this.Q - (jx >> 2) + (jx & 3) + 1;
            } else {
               kx = this.Q - (jx >> 2) + (jx & 3);
            }

            if (kx > this.R) {
               this.R = kx;
            }

            this.Q = kx;
         }
      }

      if (flag) {
         if (jx == 0) {
            jx = getArgumentsAndReturnSizes(desc);
            item.intVal = jx;
         }

         this.r.put12(185, item.index).put11(jx >> 2, 0);
      } else {
         this.r.put12(opcode, item.index);
      }
   }

   @Override
   public final void visitLabel(Label label) {
      this.K = this.K | label.resolve(this.r.length, this.r.data);
      if ((label.status & 1) == 0) {
         if (this.M == 0) {
            if (this.P != null) {
               if (label.position == this.P.position) {
                  Label label1 = this.P;
                  label1.status = label1.status | label.status & 16;
                  label.h = this.P.h;
                  return;
               }

               this.addSuccessor(0, label);
            }

            this.P = label;
            if (label.h == null) {
               label.h = new Frame();
               label.h.owner = label;
            }

            if (this.O != null) {
               if (label.position == this.O.position) {
                  Label label1 = this.O;
                  label1.status = label1.status | label.status & 16;
                  label.h = this.O.h;
                  this.P = this.O;
                  return;
               }

               this.O.i = label;
            }

            this.O = label;
         } else if (this.M == 1) {
            if (this.P != null) {
               this.P.g = this.R;
               this.addSuccessor(this.Q, label);
            }

            this.P = label;
            this.Q = 0;
            this.R = 0;
            if (this.O != null) {
               this.O.i = label;
            }

            this.O = label;
         }
      }
   }

   public void b() {
      if (this.x != null) {
         if (this.v == null) {
            this.v = new ByteVector();
         }

         this.c();
         this.u++;
      }

      this.x = this.z;
      this.z = null;
   }

   public void writeFrameTypes(int start, int end) {
      for (int kx = start; kx < end; kx++) {
         int ix;
         int jx;
         if ((jx = (ix = this.z[kx]) & -268435456) == 0) {
            int l = ix & 1048575;
            switch (ix & 267386880) {
               case 24117248:
                  this.v.putByte(7).putShort(this.cw.newClass(this.cw.E[l].g));
                  break;
               case 25165824:
                  this.v.putByte(8).putShort(this.cw.E[l].intVal);
                  break;
               default:
                  this.v.putByte(l);
            }
         } else {
            StringBuffer stringbuffer = new StringBuffer();
            jx >>= 28;

            while (jx-- > 0) {
               stringbuffer.append('[');
            }

            if ((ix & 267386880) == 24117248) {
               stringbuffer.append('L');
               stringbuffer.append(this.cw.E[ix & 1048575].g);
               stringbuffer.append(';');
            } else {
               switch (ix & 15) {
                  case 1:
                     stringbuffer.append('I');
                     break;
                  case 2:
                     stringbuffer.append('F');
                     break;
                  case 3:
                     stringbuffer.append('D');
                     break;
                  case 4:
                  case 5:
                  case 6:
                  case 7:
                  case 8:
                  default:
                     stringbuffer.append('J');
                     break;
                  case 9:
                     stringbuffer.append('Z');
                     break;
                  case 10:
                     stringbuffer.append('B');
                     break;
                  case 11:
                     stringbuffer.append('C');
                     break;
                  case 12:
                     stringbuffer.append('S');
               }
            }

            this.v.putByte(7).putShort(this.cw.newClass(stringbuffer.toString()));
         }
      }
   }

   public static short readShort(byte[] b, int index) {
      return (short)((b[index] & 255) << 8 | b[index + 1] & 0xFF);
   }

   public void c() {
      int ix = this.z[1];
      int jx = this.z[2];
      if ((this.cw.version & 65535) < 50) {
         this.v.putShort(this.z[0]).putShort(ix);
         this.writeFrameTypes(3, ix + 3);
         this.v.putShort(jx);
         this.writeFrameTypes(ix + 3, ix + 3 + jx);
      } else {
         int kx = this.x[1];
         short short1 = 255;
         int l = 0;
         int i1;
         if (this.u == 0) {
            i1 = this.z[0];
         } else {
            i1 = this.z[0] - this.x[0] - 1;
         }

         if (jx == 0) {
            switch (l = ix - kx) {
               case -3:
               case -2:
               case -1:
                  short1 = 248;
                  kx = ix;
                  break;
               case 0:
                  short1 = (short)(i1 < 64 ? 0 : 251);
                  break;
               case 1:
               case 2:
               case 3:
                  short1 = 252;
            }
         } else if (ix == kx && jx == 1) {
            short1 = (short)(i1 < 63 ? 64 : 247);
         }

         if (short1 != 255) {
            int j1 = 3;

            for (int k1 = 0; k1 < kx; k1++) {
               if (this.z[j1] != this.x[j1]) {
                  short1 = 255;
                  break;
               }

               j1++;
            }
         }

         switch (short1) {
            case 0:
               this.v.putByte(i1);
               return;
            case 64:
               this.v.putByte(i1 + 64);
               this.writeFrameTypes(ix + 3, ix + 4);
               return;
            case 247:
               this.v.putByte(247).putShort(i1);
               this.writeFrameTypes(ix + 3, ix + 4);
               return;
            case 248:
               this.v.putByte(l + 251).putShort(i1);
               return;
            case 251:
               this.v.putByte(251).putShort(i1);
               return;
            case 252:
               this.v.putByte(l + 251).putShort(i1);
               this.writeFrameTypes(kx + 3, ix + 3);
               return;
            default:
               this.v.putByte(255).putShort(i1).putShort(ix);
               this.writeFrameTypes(3, ix + 3);
               this.v.putShort(jx);
               this.writeFrameTypes(ix + 3, ix + 3 + jx);
         }
      }
   }

   public final void put(ByteVector out) {
      out.putShort(this.c).putShort(this.d).putShort(this.e);
      if (this.h != 0) {
         out.putByteArray(((ClassReader)null).b, this.h, this.i);
      } else {
         int ix = 0;
         if (this.r.length > 0) {
            ix++;
         }

         if (this.j > 0) {
            ix++;
         }

         if ((this.c & 4096) != 0 && (this.cw.version & 65535) < 49) {
            ix++;
         }

         if ((this.c & 131072) != 0) {
            ix++;
         }

         if (this.g != null) {
            ix++;
         }

         if (this.annd != null) {
            ix++;
         }

         if (this.anns != null) {
            ix++;
         }

         if (this.ianns != null) {
            ix++;
         }

         if (this.panns != null) {
            ix++;
         }

         if (this.ipanns != null) {
            ix++;
         }

         if (this.q != null) {
            ix += this.q.getCount();
         }

         out.putShort(ix);
         if (this.r.length > 0) {
            ix = 12 + this.r.length + 8 * this.A;
            if (this.E != null) {
               ix += 8 + this.E.length;
            }

            if (this.G != null) {
               ix += 8 + this.G.length;
            }

            if (this.I != null) {
               ix += 8 + this.I.length;
            }

            if (this.v != null) {
               ix += 8 + this.v.length;
            }

            if (this.J != null) {
               ix += this.J.getSize(this.cw, this.r.data, this.r.length, this.s, this.t);
            }

            out.putShort(this.cw.newUTF8("Code")).putInt(ix);
            out.putShort(this.s).putShort(this.t);
            out.putInt(this.r.length).putByteArray(this.r.data, 0, this.r.length);
            out.putShort(this.A);
            if (this.A > 0) {
               for (Handler handler = this.B; handler != null; handler = handler.next) {
                  out.putShort(handler.start.position).putShort(handler.end.position).putShort(handler.handler.position).putShort(handler.type);
               }
            }

            ix = 0;
            if (this.E != null) {
               ix++;
            }

            if (this.G != null) {
               ix++;
            }

            if (this.I != null) {
               ix++;
            }

            if (this.v != null) {
               ix++;
            }

            if (this.J != null) {
               ix += this.J.getCount();
            }

            out.putShort(ix);
            if (this.E != null) {
               out.putShort(this.cw.newUTF8("LocalVariableTable"));
               out.putInt(this.E.length + 2).putShort(this.localVarCount);
               out.putByteArray(this.E.data, 0, this.E.length);
            }

            if (this.G != null) {
               out.putShort(this.cw.newUTF8("LocalVariableTypeTable"));
               out.putInt(this.G.length + 2).putShort(this.localVarTypeCount);
               out.putByteArray(this.G.data, 0, this.G.length);
            }

            if (this.I != null) {
               out.putShort(this.cw.newUTF8("LineNumberTable"));
               out.putInt(this.I.length + 2).putShort(this.lineNumberCount);
               out.putByteArray(this.I.data, 0, this.I.length);
            }

            if (this.v != null) {
               boolean flag = (this.cw.version & 65535) >= 50;
               out.putShort(this.cw.newUTF8(flag ? "StackMapTable" : "StackMap"));
               out.putInt(this.v.length + 2).putShort(this.u);
               out.putByteArray(this.v.data, 0, this.v.length);
            }

            if (this.J != null) {
               this.J.put(this.cw, this.r.data, this.r.length, this.t, this.s, out);
            }
         }

         if (this.j > 0) {
            out.putShort(this.cw.newUTF8("Exceptions")).putInt(2 * this.j + 2);
            out.putShort(this.j);

            for (int jx = 0; jx < this.j; jx++) {
               out.putShort(this.k[jx]);
            }
         }

         if ((this.c & 4096) != 0 && (this.cw.version & 65535) < 49) {
            out.putShort(this.cw.newUTF8("Synthetic")).putInt(0);
         }

         if ((this.c & 131072) != 0) {
            out.putShort(this.cw.newUTF8("Deprecated")).putInt(0);
         }

         if (this.g != null) {
            out.putShort(this.cw.newUTF8("Signature")).putInt(2).putShort(this.cw.newUTF8(this.g));
         }

         if (this.annd != null) {
            out.putShort(this.cw.newUTF8("AnnotationDefault"));
            out.putInt(this.annd.length);
            out.putByteArray(this.annd.data, 0, this.annd.length);
         }

         if (this.anns != null) {
            out.putShort(this.cw.newUTF8("RuntimeVisibleAnnotations"));
            this.anns.put(out);
         }

         if (this.ianns != null) {
            out.putShort(this.cw.newUTF8("RuntimeInvisibleAnnotations"));
            this.ianns.put(out);
         }

         if (this.panns != null) {
            out.putShort(this.cw.newUTF8("RuntimeVisibleParameterAnnotations"));
            AnnotationWriter.put(this.panns, this.S, out);
         }

         if (this.ipanns != null) {
            out.putShort(this.cw.newUTF8("RuntimeInvisibleParameterAnnotations"));
            AnnotationWriter.put(this.ipanns, this.S, out);
         }

         if (this.q != null) {
            this.q.put(this.cw, (byte[])null, 0, -1, -1, out);
         }
      }
   }

   public void d() {
      byte[] abyte = this.r.data;
      int[] aint = new int[0];
      int[] aint1 = new int[0];
      boolean[] aboolean = new boolean[this.r.length];
      int ix = 3;

      do {
         if (ix == 3) {
            ix = 2;
         }

         int jx = 0;

         while (jx < abyte.length) {
            int j1 = abyte[jx] & 255;
            int kx = 0;
            switch (ClassWriter.TYPE[j1]) {
               case 0:
               case 4:
                  jx++;
                  break;
               case 1:
               case 3:
               case 10:
                  jx += 2;
                  break;
               case 2:
               case 5:
               case 6:
               case 11:
               case 12:
                  jx += 3;
                  break;
               case 7:
                  jx += 5;
                  break;
               case 8:
                  int l;
                  if (j1 > 201) {
                     j1 = j1 < 218 ? j1 - 49 : j1 - 20;
                     l = jx + c(abyte, jx + 1);
                  } else {
                     l = jx + readShort(abyte, jx + 1);
                  }

                  int i1;
                  if (((i1 = getNewOffset(aint, aint1, jx, l)) < -32768 || i1 > 32767) && !aboolean[jx]) {
                     if (j1 != 167 && j1 != 168) {
                        kx = 5;
                     } else {
                        kx = 2;
                     }

                     aboolean[jx] = true;
                  }

                  jx += 3;
                  break;
               case 9:
                  jx += 5;
                  break;
               case 13:
                  if (ix == 1) {
                     kx = -(getNewOffset(aint, aint1, 0, jx) & 3);
                  } else if (!aboolean[jx]) {
                     kx = jx & 3;
                     aboolean[jx] = true;
                  }

                  int l1;
                  jx = (l1 = jx + 4 - (jx & 3)) + 4 * (a(abyte, l1 + 8) - a(abyte, l1 + 4) + 1) + 12;
                  break;
               case 14:
                  if (ix == 1) {
                     kx = -(getNewOffset(aint, aint1, 0, jx) & 3);
                  } else if (!aboolean[jx]) {
                     kx = jx & 3;
                     aboolean[jx] = true;
                  }

                  int k1;
                  jx = (k1 = jx + 4 - (jx & 3)) + 8 * a(abyte, k1 + 4) + 8;
                  break;
               case 15:
               default:
                  jx += 4;
                  break;
               case 16:
                  if ((abyte[jx + 1] & 255) == 132) {
                     jx += 6;
                  } else {
                     jx += 4;
                  }
            }

            if (kx != 0) {
               int[] aint2 = new int[aint.length + 1];
               int[] aint3 = new int[aint1.length + 1];
               System.arraycopy(aint, 0, aint2, 0, aint.length);
               System.arraycopy(aint1, 0, aint3, 0, aint1.length);
               aint2[aint.length] = jx;
               aint3[aint1.length] = kx;
               aint = aint2;
               aint1 = aint3;
               if (kx > 0) {
                  ix = 3;
               }
            }
         }

         if (ix < 3) {
            ix--;
         }
      } while (ix != 0);

      ByteVector bytevector = new ByteVector(this.r.length);
      int i2 = 0;

      label249:
      while (i2 < this.r.length) {
         int i3 = abyte[i2] & 255;
         switch (ClassWriter.TYPE[i3]) {
            case 0:
            case 4:
               bytevector.putByte(i3);
               i2++;
               continue;
            case 1:
            case 3:
            case 10:
               bytevector.putByteArray(abyte, i2, 2);
               i2 += 2;
               continue;
            case 2:
            case 5:
            case 6:
            case 11:
            case 12:
               bytevector.putByteArray(abyte, i2, 3);
               i2 += 3;
               continue;
            case 7:
               bytevector.putByteArray(abyte, i2, 5);
               i2 += 5;
               continue;
            case 8:
               int i4;
               if (i3 > 201) {
                  i3 = i3 < 218 ? i3 - 49 : i3 - 20;
                  i4 = i2 + c(abyte, i2 + 1);
               } else {
                  i4 = i2 + readShort(abyte, i2 + 1);
               }

               int j5 = getNewOffset(aint, aint1, i2, i4);
               if (aboolean[i2]) {
                  if (i3 == 167) {
                     bytevector.putByte(200);
                  } else if (i3 == 168) {
                     bytevector.putByte(201);
                  } else {
                     bytevector.putByte(i3 <= 166 ? (i3 + 1 ^ 1) - 1 : i3 ^ 1);
                     bytevector.putShort(8);
                     bytevector.putByte(200);
                     j5 -= 3;
                  }

                  bytevector.putInt(j5);
               } else {
                  bytevector.putByte(i3);
                  bytevector.putShort(j5);
               }

               i2 += 3;
               continue;
            case 9:
               int l3 = i2 + a(abyte, i2 + 1);
               int i5 = getNewOffset(aint, aint1, i2, l3);
               bytevector.putByte(i3);
               bytevector.putInt(i5);
               i2 += 5;
               continue;
            case 13:
               ix = i2;
               int j2 = i2 + 4 - (i2 & 3);
               bytevector.putByte(170);
               bytevector.length = bytevector.length + (4 - bytevector.length % 4) % 4;
               int k3 = ix + a(abyte, j2);
               int k2 = j2 + 4;
               int l4 = getNewOffset(aint, aint1, ix, k3);
               bytevector.putInt(l4);
               i3 = a(abyte, k2);
               int l2 = k2 + 4;
               bytevector.putInt(i3);
               i3 = a(abyte, l2) - i3 + 1;
               i2 = l2 + 4;
               bytevector.putInt(a(abyte, i2 - 4));

               while (true) {
                  if (i3 <= 0) {
                     continue label249;
                  }

                  k3 = ix + a(abyte, i2);
                  i2 += 4;
                  l4 = getNewOffset(aint, aint1, ix, k3);
                  bytevector.putInt(l4);
                  i3--;
               }
            case 14:
               ix = i2;
               i2 = i2 + 4 - (i2 & 3);
               bytevector.putByte(171);
               bytevector.length = bytevector.length + (4 - bytevector.length % 4) % 4;
               int j3 = ix + a(abyte, i2);
               i2 += 4;
               int k4 = getNewOffset(aint, aint1, ix, j3);
               bytevector.putInt(k4);
               i3 = a(abyte, i2);
               i2 += 4;
               bytevector.putInt(i3);

               while (true) {
                  if (i3 <= 0) {
                     continue label249;
                  }

                  bytevector.putInt(a(abyte, i2));
                  i2 += 4;
                  j3 = ix + a(abyte, i2);
                  i2 += 4;
                  k4 = getNewOffset(aint, aint1, ix, j3);
                  bytevector.putInt(k4);
                  i3--;
               }
            case 15:
            default:
               bytevector.putByteArray(abyte, i2, 4);
               i2 += 4;
               continue;
            case 16:
         }

         if ((abyte[i2 + 1] & 255) == 132) {
            bytevector.putByteArray(abyte, i2, 6);
            i2 += 6;
         } else {
            bytevector.putByteArray(abyte, i2, 4);
            i2 += 4;
         }
      }

      if (this.u > 0) {
         if (this.M == 0) {
            this.u = 0;
            this.v = null;
            this.x = null;
            this.z = null;
            Frame frame;
            (frame = new Frame()).owner = this.N;
            Type[] atype = Type.getArgumentTypes(this.f);
            frame.initInputFrame(this.cw, this.c, atype, this.t);
            this.b(frame);

            for (Label label = this.N; label != null; label = label.i) {
               i2 = label.position - 3;
               if ((label.status & 32) != 0 || i2 >= 0 && aboolean[i2]) {
                  getNewOffset(aint, aint1, label);
                  this.b(label.h);
               }
            }
         } else {
            this.cw.I = true;
         }
      }

      for (Handler handler = this.B; handler != null; handler = handler.next) {
         getNewOffset(aint, aint1, handler.start);
         getNewOffset(aint, aint1, handler.end);
         getNewOffset(aint, aint1, handler.handler);
      }

      for (int l5 = 0; l5 < 2; l5++) {
         ByteVector bytevector1;
         if ((bytevector1 = l5 == 0 ? this.E : this.G) != null) {
            abyte = bytevector1.data;

            for (byte b0 = 0; b0 < bytevector1.length; b0 += 10) {
               int j4 = c(abyte, b0);
               int k5 = getNewOffset(aint, aint1, 0, j4);
               writeShort(abyte, b0, k5);
               j4 += c(abyte, b0 + 2);
               k5 = getNewOffset(aint, aint1, 0, j4) - k5;
               writeShort(abyte, b0 + 2, k5);
            }
         }
      }

      if (this.I != null) {
         abyte = this.I.data;

         for (byte b1 = 0; b1 < this.I.length; b1 += 4) {
            writeShort(abyte, b1, getNewOffset(aint, aint1, 0, c(abyte, b1)));
         }
      }

      this.r = bytevector;
   }

   @Override
   public final void visitTryCatchBlock(Label start, Label end, Label handler, String type) {
      this.A++;
      Handler handler1;
      (handler1 = new Handler()).start = start;
      handler1.end = end;
      handler1.handler = handler;
      handler1.desc = type;
      handler1.type = type != null ? this.cw.newClass(type) : 0;
      if (this.lastHandler == null) {
         this.B = handler1;
      } else {
         this.lastHandler.next = handler1;
      }

      this.lastHandler = handler1;
   }

   public MethodWriter(
      ClassWriter classWriter, int access, String name, String desc, String signature, String[] exceptions, boolean computeMaxs, boolean computeFrames
   ) {
      if (classWriter.A == null) {
         classWriter.A = this;
      } else {
         classWriter.B.next = this;
      }

      classWriter.B = this;
      this.cw = classWriter;
      this.c = access;
      this.d = classWriter.newUTF8(name);
      this.e = classWriter.newUTF8(desc);
      this.f = desc;
      this.g = signature;
      if (exceptions != null && exceptions.length > 0) {
         this.j = exceptions.length;
         this.k = new int[this.j];

         for (int ix = 0; ix < this.j; ix++) {
            this.k[ix] = classWriter.newClass(exceptions[ix]);
         }
      }

      this.M = computeFrames ? 0 : (computeMaxs ? 1 : 2);
      if (computeMaxs || computeFrames) {
         if (computeFrames && "<init>".equals(name)) {
            this.c |= 262144;
         }

         int jx = getArgumentsAndReturnSizes(this.f) >> 2;
         if ((access & 8) != 0) {
            jx--;
         }

         this.t = jx;
         this.N = new Label();
         Label label = this.N;
         label.status |= 8;
         this.visitLabel(this.N);
      }
   }

   @Override
   public final void visitLocalVariable(String name, String desc, String signature, Label start, Label end, int index) {
      if (signature != null) {
         if (this.G == null) {
            this.G = new ByteVector();
         }

         this.localVarTypeCount++;
         this.G
            .putShort(start.position)
            .putShort(end.position - start.position)
            .putShort(this.cw.newUTF8(name))
            .putShort(this.cw.newUTF8(signature))
            .putShort(index);
      }

      if (this.E == null) {
         this.E = new ByteVector();
      }

      this.localVarCount++;
      this.E.putShort(start.position).putShort(end.position - start.position).putShort(this.cw.newUTF8(name)).putShort(this.cw.newUTF8(desc)).putShort(index);
      if (this.M != 2) {
         int ix = desc.charAt(0);
         int jx = ix != 74 && ix != 68 ? 1 : 2;
         int kx = index + (ix != 74 && ix != 68 ? 1 : 2);
         ix = index + jx;
         if (kx > this.t) {
            this.t = ix;
         }
      }
   }

   public static int a(byte[] b, int index) {
      return (b[index] & 0xFF) << 24 | (b[index + 1] & 0xFF) << 16 | (b[index + 2] & 0xFF) << 8 | b[index + 3] & 0xFF;
   }

   @Override
   public final void visitAttribute(Attribute attr) {
      attr.a = this.q;
      this.q = attr;
   }

   @Override
   public final AnnotationVisitor visitAnnotation(String desc, boolean visible) {
      ByteVector bytevector;
      (bytevector = new ByteVector()).putShort(this.cw.newUTF8(desc)).putShort(0);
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

   @Override
   public final void visitJumpInsn(int opcode, Label label) {
      Label label1 = null;
      if (this.P != null) {
         if (this.M == 0) {
            this.P.h.execute(opcode, 0, (ClassWriter)null, (Item)null);
            Label label1x = label.getFirst();
            label1x.status |= 16;
            this.addSuccessor(0, label);
            if (opcode != 167) {
               label1 = new Label();
            }
         } else if (opcode == 168) {
            if ((label.status & 512) == 0) {
               label.status |= 512;
               this.L++;
            }

            Label label2 = this.P;
            label2.status |= 128;
            this.addSuccessor(this.Q + 1, label);
            label1 = new Label();
         } else {
            this.Q = this.Q + Frame.SIZE[opcode];
            this.addSuccessor(this.Q, label);
         }
      }

      if ((label.status & 2) != 0 && label.position - this.r.length < -32768) {
         if (opcode == 167) {
            this.r.putByte(200);
         } else if (opcode == 168) {
            this.r.putByte(201);
         } else {
            if (label1 != null) {
               label1.status |= 16;
            }

            this.r.putByte(opcode <= 166 ? (opcode + 1 ^ 1) - 1 : opcode ^ 1);
            this.r.putShort(8);
            this.r.putByte(200);
         }

         label.put(this.r, this.r.length - 1, true);
      } else {
         this.r.putByte(opcode);
         label.put(this.r, this.r.length - 1, false);
      }

      if (this.P != null) {
         if (label1 != null) {
            this.visitLabel(label1);
         }

         if (opcode == 167) {
            this.noSuccessor();
         }
      }
   }

   public final int getSize() {
      if (this.h != 0) {
         return 6 + this.i;
      }

      if (this.K) {
         this.d();
      }

      int ix = 8;
      if (this.r.length > 0) {
         this.cw.newUTF8("Code");
         ix = 26 + this.r.length + 8 * this.A;
         if (this.E != null) {
            this.cw.newUTF8("LocalVariableTable");
            ix += 8 + this.E.length;
         }

         if (this.G != null) {
            this.cw.newUTF8("LocalVariableTypeTable");
            ix += 8 + this.G.length;
         }

         if (this.I != null) {
            this.cw.newUTF8("LineNumberTable");
            ix += 8 + this.I.length;
         }

         if (this.v != null) {
            boolean flag = (this.cw.version & 65535) >= 50;
            this.cw.newUTF8(flag ? "StackMapTable" : "StackMap");
            ix += 8 + this.v.length;
         }

         if (this.J != null) {
            ix += this.J.getSize(this.cw, this.r.data, this.r.length, this.s, this.t);
         }
      }

      if (this.j > 0) {
         this.cw.newUTF8("Exceptions");
         ix += 8 + 2 * this.j;
      }

      if ((this.c & 4096) != 0 && (this.cw.version & 65535) < 49) {
         this.cw.newUTF8("Synthetic");
         ix += 6;
      }

      if ((this.c & 131072) != 0) {
         this.cw.newUTF8("Deprecated");
         ix += 6;
      }

      if (this.g != null) {
         this.cw.newUTF8("Signature");
         this.cw.newUTF8(this.g);
         ix += 8;
      }

      if (this.annd != null) {
         this.cw.newUTF8("AnnotationDefault");
         ix += 6 + this.annd.length;
      }

      if (this.anns != null) {
         this.cw.newUTF8("RuntimeVisibleAnnotations");
         ix += 8 + this.anns.a();
      }

      if (this.ianns != null) {
         this.cw.newUTF8("RuntimeInvisibleAnnotations");
         ix += 8 + this.ianns.a();
      }

      if (this.panns != null) {
         this.cw.newUTF8("RuntimeVisibleParameterAnnotations");
         ix += 7 + 2 * (this.panns.length - this.S);

         for (int jx = this.panns.length - 1; jx >= this.S; jx--) {
            ix += this.panns[jx] == null ? 0 : this.panns[jx].a();
         }
      }

      if (this.ipanns != null) {
         this.cw.newUTF8("RuntimeInvisibleParameterAnnotations");
         ix += 7 + 2 * (this.ipanns.length - this.S);

         for (int kx = this.ipanns.length - 1; kx >= this.S; kx--) {
            ix += this.ipanns[kx] == null ? 0 : this.ipanns[kx].a();
         }
      }

      if (this.q != null) {
         ix += this.q.getSize(this.cw, (byte[])null, 0, -1, -1);
      }

      return ix;
   }

   public void b(Frame frame) {
      int ix = 0;
      int jx = 0;
      int kx = 0;
      int[] aint = frame.inputLocals;
      int[] aint1 = frame.inputStack;

      for (int l = 0; l < aint.length; l++) {
         int i1;
         if ((i1 = aint[l]) == 16777216) {
            ix++;
         } else {
            jx += ix + 1;
            ix = 0;
         }

         if (i1 == 16777220 || i1 == 16777219) {
            l++;
         }
      }

      for (int j1 = 0; j1 < aint1.length; j1++) {
         int i2 = aint1[j1];
         kx++;
         if (i2 == 16777220 || i2 == 16777219) {
            j1++;
         }
      }

      this.startFrame(frame.owner.position, jx, kx);
      int k1 = 0;

      while (jx > 0) {
         int j2 = aint[k1];
         this.z[this.y++] = j2;
         if (j2 == 16777220 || j2 == 16777219) {
            k1++;
         }

         k1++;
         jx--;
      }

      for (int l1 = 0; l1 < aint1.length; l1++) {
         int k2 = aint1[l1];
         this.z[this.y++] = k2;
         if (k2 == 16777220 || k2 == 16777219) {
            l1++;
         }
      }

      this.b();
   }
}
