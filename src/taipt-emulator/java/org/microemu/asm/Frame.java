package org.microemu.asm;

public final class Frame {
   public static final int[] SIZE;
   public int[] inputLocals;
   public int initializationCount;
   public int outputStackTop;
   public Label owner;
   public int[] initializations;
   public int[] inputStack;
   public int[] outputStack;
   public int[] outputLocals;

   public void pop(String desc) {
      char c0;
      if ((c0 = desc.charAt(0)) == '(') {
         this.pop((MethodWriter.getArgumentsAndReturnSizes(desc) >> 2) - 1);
      } else if (c0 != 'J' && c0 != 'D') {
         this.pop(1);
      } else {
         this.pop(2);
      }
   }

   public void push(int type) {
      if (this.outputStack == null) {
         this.outputStack = new int[10];
      }

      int i = this.outputStack.length;
      if (this.outputStackTop >= i) {
         int[] aint = new int[Math.max(this.outputStackTop + 1, 2 * i)];
         System.arraycopy(this.outputStack, 0, aint, 0, i);
         this.outputStack = aint;
      }

      this.outputStack[this.outputStackTop++] = type;
      int j;
      if ((j = this.owner.f + this.outputStackTop) > this.owner.g) {
         this.owner.g = j;
      }
   }

   static {
      int[] aint = new int[202];
      String s = "EFFFFFFFFGGFFFGGFFFEEFGFGFEEEEEEEEEEEEEEEEEEEEDEDEDDDDDCDCDEEEEEEEEEEEEEEEEEEEEBABABBBBDCFFFGGGEDCDCDCDCDCDCDCDCDCDCEEEEDDDDDDDCDCDCEFEFDDEEFFDEDEEEBDDBBDDDDDDCCCCCCCCEFEDDDCDCDEEEEEEEEEEFEEEEEEDDEEDDEE";

      for (int i = 0; i < 202; i++) {
         aint[i] = s.charAt(i) - 'E';
      }

      SIZE = aint;
   }

   public void push(ClassWriter classWriter, String desc) {
      int i;
      if ((i = type(classWriter, desc)) != 0) {
         this.push(i);
         if (i == 16777220 || i == 16777219) {
            this.push(16777216);
         }
      }
   }

   public int get(int local) {
      if (this.outputLocals != null && local < this.outputLocals.length) {
         int i;
         if ((i = this.outputLocals[local]) == 0) {
            i = this.outputLocals[local] = 33554432 | local;
         }

         return i;
      } else {
         return 33554432 | local;
      }
   }

   public int init(ClassWriter classWriter, int type) {
      int i;
      if (type == 16777222) {
         i = 24117248 | classWriter.c(classWriter.thisName);
      } else {
         if ((type & -1048576) != 25165824) {
            return type;
         }

         String s = classWriter.E[type & 1048575].g;
         i = 24117248 | classWriter.c(s);
      }

      for (int i1 = 0; i1 < this.initializationCount; i1++) {
         int j;
         int k = (j = this.initializations[i1]) & -268435456;
         int l;
         if ((l = j & 251658240) == 33554432) {
            j = k + this.inputLocals[j & 16777215];
         } else if (l == 50331648) {
            j = k + this.inputStack[this.inputStack.length - (j & 16777215)];
         }

         if (type == j) {
            return i;
         }
      }

      return type;
   }

   public int pop() {
      return this.outputStackTop > 0 ? this.outputStack[--this.outputStackTop] : 50331648 | -(--this.owner.f);
   }

   public final void initInputFrame(ClassWriter classWriter, int access, Type[] args, int maxLocals) {
      this.inputLocals = new int[maxLocals];
      this.inputStack = new int[0];
      int i = 0;
      if ((access & 8) == 0) {
         if ((access & 262144) == 0) {
            i++;
            this.inputLocals[0] = 24117248 | classWriter.c(classWriter.thisName);
         } else {
            i++;
            this.inputLocals[0] = 16777222;
         }
      }

      for (int k = 0; k < args.length; k++) {
         int j = type(classWriter, args[k].getDescriptor());
         this.inputLocals[i++] = j;
         if (j == 16777220 || j == 16777219) {
            this.inputLocals[i++] = 16777216;
         }
      }

      while (i < maxLocals) {
         this.inputLocals[i++] = 16777216;
      }
   }

   public void pop(int elements) {
      if (this.outputStackTop >= elements) {
         this.outputStackTop -= elements;
      } else {
         Label label = this.owner;
         label.f = label.f - (elements - this.outputStackTop);
         this.outputStackTop = 0;
      }
   }

   public static int type(ClassWriter classWriter, String desc) {
      int i = desc.charAt(0) == '(' ? desc.indexOf(41) + 1 : 0;
      switch (desc.charAt(i)) {
         case 'B':
         case 'C':
         case 'I':
         case 'S':
         case 'Z':
            return 16777217;
         case 'D':
            return 16777219;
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
         case 'W':
         case 'X':
         case 'Y':
         default:
            int j = i + 1;

            while (desc.charAt(j) == '[') {
               j++;
            }

            int k;
            switch (desc.charAt(j)) {
               case 'B':
                  k = 16777226;
                  break;
               case 'C':
                  k = 16777227;
                  break;
               case 'D':
                  k = 16777219;
                  break;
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
               case 'V':
               case 'W':
               case 'X':
               case 'Y':
               default:
                  desc = desc.substring(j + 1, desc.length() - 1);
                  k = 24117248 | classWriter.c(desc);
                  break;
               case 'F':
                  k = 16777218;
                  break;
               case 'I':
                  k = 16777217;
                  break;
               case 'J':
                  k = 16777220;
                  break;
               case 'S':
                  k = 16777228;
                  break;
               case 'Z':
                  k = 16777225;
            }

            return j - i << 28 | k;
         case 'F':
            return 16777218;
         case 'J':
            return 16777220;
         case 'L':
            desc = desc.substring(i + 1, desc.length() - 1);
            return 24117248 | classWriter.c(desc);
         case 'V':
            return 0;
      }
   }

   public void set(int local, int type) {
      if (this.outputLocals == null) {
         this.outputLocals = new int[10];
      }

      int i = this.outputLocals.length;
      if (local >= i) {
         int[] aint = new int[Math.max(local + 1, 2 * i)];
         System.arraycopy(this.outputLocals, 0, aint, 0, i);
         this.outputLocals = aint;
      }

      this.outputLocals[local] = type;
   }

   public final void execute(int opcode, int arg, ClassWriter classWriter, Item item) {
      switch (opcode) {
         case 0:
         case 116:
         case 117:
         case 118:
         case 119:
         case 145:
         case 146:
         case 147:
         case 167:
         case 177:
            return;
         case 1:
            this.push(16777221);
            return;
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 16:
         case 17:
         case 21:
            this.push(16777217);
            return;
         case 9:
         case 10:
         case 22:
            this.push(16777220);
            this.push(16777216);
            return;
         case 11:
         case 12:
         case 13:
         case 23:
            this.push(16777218);
            return;
         case 14:
         case 15:
         case 24:
            this.push(16777219);
            this.push(16777216);
            return;
         case 18:
            switch (item.type) {
               case 3:
                  this.push(16777217);
                  return;
               case 4:
                  this.push(16777218);
                  return;
               case 5:
                  this.push(16777220);
                  this.push(16777216);
                  return;
               case 6:
                  this.push(16777219);
                  this.push(16777216);
                  return;
               case 7:
                  this.push(24117248 | classWriter.c("java/lang/Class"));
                  return;
               default:
                  this.push(24117248 | classWriter.c("java/lang/String"));
                  return;
            }
         case 19:
         case 20:
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 35:
         case 36:
         case 37:
         case 38:
         case 39:
         case 40:
         case 41:
         case 42:
         case 43:
         case 44:
         case 45:
         case 59:
         case 60:
         case 61:
         case 62:
         case 63:
         case 64:
         case 65:
         case 66:
         case 67:
         case 68:
         case 69:
         case 70:
         case 71:
         case 72:
         case 73:
         case 74:
         case 75:
         case 76:
         case 77:
         case 78:
         case 186:
         case 196:
         case 197:
         default:
            this.pop(arg);
            this.push(classWriter, item.g);
            break;
         case 25:
            this.push(this.get(arg));
            return;
         case 46:
         case 51:
         case 52:
         case 53:
            this.pop(2);
            this.push(16777217);
            return;
         case 47:
         case 143:
            this.pop(2);
            this.push(16777220);
            this.push(16777216);
            return;
         case 48:
            this.pop(2);
            this.push(16777218);
            return;
         case 49:
         case 138:
            this.pop(2);
            this.push(16777219);
            this.push(16777216);
            return;
         case 50:
            this.pop(1);
            int l2 = this.pop();
            this.push(l2 + -268435456);
            return;
         case 54:
         case 56:
         case 58:
            int k2 = this.pop();
            this.set(arg, k2);
            if (arg > 0 && ((opcode = this.get(arg - 1)) == 16777220 || opcode == 16777219)) {
               this.set(arg - 1, 16777216);
               return;
            }
            break;
         case 55:
         case 57:
            this.pop(1);
            int j2 = this.pop();
            this.set(arg, j2);
            this.set(arg + 1, 16777216);
            if (arg > 0 && ((opcode = this.get(arg - 1)) == 16777220 || opcode == 16777219)) {
               this.set(arg - 1, 16777216);
               return;
            }
            break;
         case 79:
         case 81:
         case 83:
         case 84:
         case 85:
         case 86:
            this.pop(3);
            return;
         case 80:
         case 82:
            this.pop(4);
            return;
         case 87:
         case 153:
         case 154:
         case 155:
         case 156:
         case 157:
         case 158:
         case 170:
         case 171:
         case 172:
         case 174:
         case 176:
         case 191:
         case 194:
         case 195:
         case 198:
         case 199:
            this.pop(1);
            return;
         case 88:
         case 159:
         case 160:
         case 161:
         case 162:
         case 163:
         case 164:
         case 165:
         case 166:
         case 173:
         case 175:
            this.pop(2);
            return;
         case 89:
            int i2 = this.pop();
            this.push(i2);
            this.push(i2);
            return;
         case 90:
            int l1 = this.pop();
            opcode = this.pop();
            this.push(l1);
            this.push(opcode);
            this.push(l1);
            return;
         case 91:
            int k1 = this.pop();
            opcode = this.pop();
            arg = this.pop();
            this.push(k1);
            this.push(arg);
            this.push(opcode);
            this.push(k1);
            return;
         case 92:
            int j1 = this.pop();
            opcode = this.pop();
            this.push(opcode);
            this.push(j1);
            this.push(opcode);
            this.push(j1);
            return;
         case 93:
            int i1 = this.pop();
            opcode = this.pop();
            arg = this.pop();
            this.push(opcode);
            this.push(i1);
            this.push(arg);
            this.push(opcode);
            this.push(i1);
            return;
         case 94:
            int l = this.pop();
            opcode = this.pop();
            arg = this.pop();
            int j = this.pop();
            this.push(opcode);
            this.push(l);
            this.push(j);
            this.push(arg);
            this.push(opcode);
            this.push(l);
            return;
         case 95:
            int k = this.pop();
            opcode = this.pop();
            this.push(k);
            this.push(opcode);
            return;
         case 96:
         case 100:
         case 104:
         case 108:
         case 112:
         case 120:
         case 122:
         case 124:
         case 126:
         case 128:
         case 130:
         case 136:
         case 142:
         case 149:
         case 150:
            this.pop(2);
            this.push(16777217);
            return;
         case 97:
         case 101:
         case 105:
         case 109:
         case 113:
         case 127:
         case 129:
         case 131:
            this.pop(4);
            this.push(16777220);
            this.push(16777216);
            return;
         case 98:
         case 102:
         case 106:
         case 110:
         case 114:
         case 137:
         case 144:
            this.pop(2);
            this.push(16777218);
            return;
         case 99:
         case 103:
         case 107:
         case 111:
         case 115:
            this.pop(4);
            this.push(16777219);
            this.push(16777216);
            return;
         case 121:
         case 123:
         case 125:
            this.pop(3);
            this.push(16777220);
            this.push(16777216);
            return;
         case 132:
            this.set(arg, 16777217);
            return;
         case 133:
         case 140:
            this.pop(1);
            this.push(16777220);
            this.push(16777216);
            return;
         case 134:
            this.pop(1);
            this.push(16777218);
            return;
         case 135:
         case 141:
            this.pop(1);
            this.push(16777219);
            this.push(16777216);
            return;
         case 139:
         case 190:
         case 193:
            this.pop(1);
            this.push(16777217);
            return;
         case 148:
         case 151:
         case 152:
            this.pop(4);
            this.push(16777217);
            return;
         case 168:
         case 169:
            throw new RuntimeException("JSR/RET are not supported with computeFrames option");
         case 178:
            this.push(classWriter, item.i);
            return;
         case 179:
            this.pop(item.i);
            return;
         case 180:
            this.pop(1);
            this.push(classWriter, item.i);
            return;
         case 181:
            this.pop(item.i);
            this.pop();
            return;
         case 182:
         case 183:
         case 184:
         case 185:
            this.pop(item.i);
            if (opcode != 184) {
               int i = this.pop();
               if (opcode == 183 && item.h.charAt(0) == '<') {
                  arg = i;
                  if (this.initializations == null) {
                     this.initializations = new int[2];
                  }

                  i = this.initializations.length;
                  if (this.initializationCount >= i) {
                     int[] aint = new int[Math.max(this.initializationCount + 1, 2 * i)];
                     System.arraycopy(this.initializations, 0, aint, 0, i);
                     this.initializations = aint;
                  }

                  this.initializations[this.initializationCount++] = arg;
               }
            }

            this.push(classWriter, item.i);
            return;
         case 187:
            this.push(25165824 | classWriter.addUninitializedType(item.g, arg));
            return;
         case 188:
            this.pop();
            switch (arg) {
               case 4:
                  this.push(285212681);
                  return;
               case 5:
                  this.push(285212683);
                  return;
               case 6:
                  this.push(285212674);
                  return;
               case 7:
                  this.push(285212675);
                  return;
               case 8:
                  this.push(285212682);
                  return;
               case 9:
                  this.push(285212684);
                  return;
               case 10:
                  this.push(285212673);
                  return;
               default:
                  this.push(285212676);
                  return;
            }
         case 189:
            String s1 = item.g;
            this.pop();
            if (s1.charAt(0) == '[') {
               this.push(classWriter, "[" + s1);
               return;
            }

            this.push(292552704 | classWriter.c(s1));
            return;
         case 192:
            String s = item.g;
            this.pop();
            if (s.charAt(0) == '[') {
               this.push(classWriter, s);
               return;
            }

            this.push(24117248 | classWriter.c(s));
            return;
      }
   }

   public static boolean merge(ClassWriter classWriter, int type, int[] types, int index) {
      int i;
      if ((i = types[index]) == type) {
         return false;
      }

      if ((type & 268435455) == 16777221) {
         if (i == 16777221) {
            return false;
         }

         type = 16777221;
      }

      if (i == 0) {
         types[index] = type;
         return true;
      }

      int j;
      if ((i & 267386880) != 24117248 && (i & -268435456) == 0) {
         if (i == 16777221) {
            j = (type & 267386880) != 24117248 && (type & -268435456) == 0 ? 16777216 : type;
         } else {
            j = 16777216;
         }
      } else {
         if (type == 16777221) {
            return false;
         }

         if ((type & -1048576) == (i & -1048576)) {
            if ((i & 267386880) == 24117248) {
               j = type & -268435456 | 24117248 | classWriter.getMergedType(type & 1048575, i & 1048575);
            } else {
               j = 24117248 | classWriter.c("java/lang/Object");
            }
         } else if ((type & 267386880) != 24117248 && (type & -268435456) == 0) {
            j = 16777216;
         } else {
            j = 24117248 | classWriter.c("java/lang/Object");
         }
      }

      if (i != j) {
         types[index] = j;
         return true;
      } else {
         return false;
      }
   }
}
