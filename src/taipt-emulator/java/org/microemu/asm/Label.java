package org.microemu.asm;

public class Label {
   public Frame h;
   public int g;
   public Edge j;
   public Label i;
   public Label k;
   public int line;
   public int d;
   public int[] e;
   public int f;
   public int position;
   public int status;

   public final void b(Label jsr, long id, int nbSubroutines) {
      if (jsr != null) {
         if ((this.status & 1024) != 0) {
            return;
         }

         this.status |= 1024;
         if ((this.status & 256) != 0) {
            Label label = jsr;
            Label label1 = this;

            boolean flag;
            label62: {
               for (int ix = 0; ix < label1.e.length; ix++) {
                  if ((label1.e[ix] & label.e[ix]) != 0) {
                     flag = true;
                     break label62;
                  }
               }

               flag = false;
            }

            if (!flag) {
               Edge edge;
               (edge = new Edge()).info = this.f;
               edge.successor = jsr.j.successor;
               edge.next = this.j;
               this.j = edge;
            }
         }
      } else {
         if ((this.status & 1024) != 0 && (this.e[(int)(id >>> 32)] & (int)id) != 0) {
            return;
         }

         if ((this.status & 1024) == 0) {
            this.status |= 1024;
            this.e = new int[(nbSubroutines - 1) / 32 + 1];
         }

         int[] aint = this.e;
         aint[(int)(id >>> 32)] = aint[(int)(id >>> 32)] | (int)id;
      }

      for (Edge edge1 = this.j; edge1 != null; edge1 = edge1.next) {
         if ((this.status & 128) == 0 || edge1 != this.j.next) {
            edge1.successor.b(jsr, id, nbSubroutines);
         }
      }
   }

   @Override
   public String toString() {
      return "L" + System.identityHashCode(this);
   }

   public final void put(ByteVector out, int source, boolean wideOffset) {
      if ((this.status & 2) == 0) {
         if (wideOffset) {
            this.addReference(-1 - source, out.length);
            out.putInt(-1);
         } else {
            this.addReference(source, out.length);
            out.putShort(-1);
         }
      } else if (wideOffset) {
         out.putInt(this.position - source);
      } else {
         out.putShort(this.position - source);
      }
   }

   public final Label getFirst() {
      return this.h == null ? this : this.h.owner;
   }

   public void addReference(int sourcePosition, int referencePosition) {
      if (this.e == null) {
         this.e = new int[6];
      }

      if (this.d >= this.e.length) {
         int[] aint = new int[this.e.length + 6];
         System.arraycopy(this.e, 0, aint, 0, this.e.length);
         this.e = aint;
      }

      this.e[this.d++] = sourcePosition;
      this.e[this.d++] = referencePosition;
   }

   public final boolean resolve(int labelPosition, byte[] data) {
      boolean flag = false;
      this.status |= 2;
      this.position = labelPosition;
      int ix = 0;

      while (ix < this.d) {
         int jx = this.e[ix++];
         int kx = this.e[ix++];
         if (jx >= 0) {
            if ((jx = labelPosition - jx) < -32768 || jx > 32767) {
               int l;
               if ((l = data[kx - 1] & 255) <= 168) {
                  data[kx - 1] = (byte)(l + 49);
               } else {
                  data[kx - 1] = (byte)(l + 20);
               }

               flag = true;
            }

            data[kx++] = (byte)(jx >>> 8);
            data[kx] = (byte)jx;
         } else {
            jx = labelPosition + jx + 1;
            data[kx++] = (byte)(jx >>> 24);
            data[kx++] = (byte)(jx >>> 16);
            data[kx++] = (byte)(jx >>> 8);
            data[kx] = (byte)jx;
         }
      }

      return flag;
   }
}
