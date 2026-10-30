package nro.mod;

import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.model.Char;
import nro.util.NinjaUtil;

public class FarmStats {
   public static long startPower = -1L;
   public static long startPetPower = -1L;
   public static long startGold = -1L;
   public static long startTime = -1L;

   public static String formatDuration(long seconds) {
      long i = seconds / 3600L;
      long j = seconds % 3600L / 60L;
      long k = seconds % 60L;
      return (i > 0L ? i + "h" : "") + j + "m" + k + "s";
   }

   public static void reset() {
      if (Char.myCharz().cPower > 0L) {
         startPower = Char.myCharz().cPower;
         startGold = Char.myCharz().xu;
         if (Char.myCharz().havePet && Char.myPetz() != null) {
            startPetPower = Char.myPetz().cPower;
         } else {
            startPetPower = 0L;
         }

         startTime = System.currentTimeMillis();
      }
   }

   public static int paint(mGraphics g, int x, int y) {
      if (startTime > 0L && startPower != -1L && startGold != -1L) {
         long i = System.currentTimeMillis();
         long j = (i - startTime) / 1000L;
         if (j <= 0L) {
            j = 1L;
         }

         long k = Char.myCharz().cPower - startPower;
         if (k < 0L) {
            reset();
            return y;
         }

         long l = Char.myCharz().xu - startGold;
         if (l < 0L) {
            startGold = Char.myCharz().xu;
         }

         long i1 = k * 3600L / j;
         long j1 = l * 3600L / j;
         mFont.tahoma_7_yellow.drawString(g, "TimeUp: " + formatDuration(j), x, y, 0, mFont.tahoma_7_grey);
         mFont.tahoma_7_yellow
            .drawString(g, "SM Sư phụ: +" + NinjaUtil.getMoneys(k) + " (Avg/h: " + NinjaUtil.getMoneys(i1) + ")", x, y + 10, 0, mFont.tahoma_7_grey);
         mFont.tahoma_7_yellow
            .drawString(g, "Vàng nhặt: +" + NinjaUtil.getMoneys(l) + " (Avg/h: " + NinjaUtil.getMoneys(j1) + ")", x, y + 20, 0, mFont.tahoma_7_grey);
         if (Char.myCharz().havePet && Char.myPetz() != null) {
            if (startPetPower == -1L || startPetPower == 0L) {
               startPetPower = Char.myPetz().cPower;
            }

            long k1 = Char.myPetz().cPower - startPetPower;
            if (k1 < 0L) {
               startPetPower = Char.myPetz().cPower;
            }

            long l1 = k1 * 3600L / j;
            mFont.tahoma_7_yellow
               .drawString(g, "SM Đệ tử: +" + NinjaUtil.getMoneys(k1) + " (Avg/h: " + NinjaUtil.getMoneys(l1) + ")", x, y + 30, 0, mFont.tahoma_7_grey);
            return y + 40;
         } else {
            return y + 30;
         }
      } else {
         reset();
         return y;
      }
   }
}
