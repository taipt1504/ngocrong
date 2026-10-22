package org.microemu.asm;

public final class Item {
   public int index;
   public int type;
   public int intVal;
   public long longVal;
   public String g;
   public String h;
   public String i;
   public int j;
   public Item k;

   public final void set(long longValue) {
      this.type = 5;
      this.longVal = longValue;
      this.j = 2147483647 & this.type + (int)longValue;
   }

   public final void set(double doubleValue) {
      this.type = 6;
      this.longVal = Double.doubleToRawLongBits(doubleValue);
      this.j = 2147483647 & this.type + (int)doubleValue;
   }

   public Item(int itemIndex, Item source) {
      this.index = itemIndex;
      this.type = source.type;
      this.intVal = source.intVal;
      this.longVal = source.longVal;
      this.g = source.g;
      this.h = source.h;
      this.i = source.i;
      this.j = source.j;
   }

   public final void set(int itemType, String strVal1, String strVal2, String strVal3) {
      this.type = itemType;
      this.g = strVal1;
      this.h = strVal2;
      this.i = strVal3;
      switch (itemType) {
         case 1:
         case 7:
         case 8:
         case 13:
            this.j = 2147483647 & itemType + strVal1.hashCode();
            return;
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 9:
         case 10:
         case 11:
         default:
            this.j = 2147483647 & itemType + strVal1.hashCode() * strVal2.hashCode() * strVal3.hashCode();
            return;
         case 12:
            this.j = 2147483647 & itemType + strVal1.hashCode() * strVal2.hashCode();
      }
   }

   public Item() {
   }

   public final boolean isEqualTo(Item other) {
      if (other.type == this.type) {
         switch (this.type) {
            case 1:
            case 7:
            case 8:
            case 13:
               return other.g.equals(this.g);
            case 2:
            case 9:
            case 10:
            case 11:
            default:
               if (other.g.equals(this.g) && other.h.equals(this.h) && other.i.equals(this.i)) {
                  return true;
               }

               return false;
            case 3:
            case 4:
               if (other.intVal == this.intVal) {
                  return true;
               }

               return false;
            case 5:
            case 6:
            case 15:
               if (other.longVal == this.longVal) {
                  return true;
               }

               return false;
            case 12:
               if (other.g.equals(this.g) && other.h.equals(this.h)) {
                  return true;
               }

               return false;
            case 14:
               return other.intVal == this.intVal && other.g.equals(this.g);
         }
      } else {
         return false;
      }
   }

   public final void set(float floatValue) {
      this.type = 4;
      this.intVal = Float.floatToRawIntBits(floatValue);
      this.j = 2147483647 & this.type + (int)floatValue;
   }

   public final void set(int intValue) {
      this.type = 3;
      this.intVal = intValue;
      this.j = 2147483647 & this.type + intValue;
   }
}
