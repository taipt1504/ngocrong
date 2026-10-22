package nro.mod.auto;

import nro.model.Char;
import nro.net.Service;
import nro.screen.GameScr;

public class AutoUpPotential extends Thread {
   public static boolean isRunning;
   public static int statType;
   public int upCount;

   public static void checkStopMessage(String text) {
      if (isRunning
         && (
            text.toLowerCase().endsWith("tối đa")
               || text.toLowerCase().startsWith("bạn chỉ có")
               || text.toLowerCase().startsWith("bạn cần thêm")
               || text.startsWith("Vui lòng mở giới hạn sức mạnh")
         )) {
         isRunning = false;
      }
   }

   public void run() {
      while (isRunning) {
         try {
            long i = 0L;
            switch (statType) {
               case 0:
                  i = Char.myCharz().cHPGoc;
                  break;
               case 1:
                  i = Char.myCharz().cMPGoc;
                  break;
               case 2:
                  i = Char.myCharz().cDamGoc;
                  break;
               case 3:
                  i = Char.myCharz().cDefGoc;
            }

            long j = statType != 0 && statType != 1 ? Char.myCharz().expForOneAdd : 1000L;
            long k = Char.myCharz().cTiemNang;
            long l = 0L;
            if (statType == 3) {
               l = i * 1000L + 50000L;
            } else if (statType == 2) {
               l = i * j;
            } else if (statType == 1 || statType == 0) {
               l = i + j;
            }

            if (k < l) {
               isRunning = false;
               GameScr.info1.addInfo("Không đủ tiềm năng", 0);
               break;
            }

            if (statType != 0 && statType != 1) {
               if (statType == 2) {
                  if (k > i && k < 10L * (2L * i + 9L) / 2L * j) {
                     this.upCount = 1;
                  }

                  if (k > 10L * (2L * i + 9L) / 2L * j && k < 100L * (2L * i + 99L) / 2L * j) {
                     this.upCount = 10;
                  }

                  if (k > 100L * (2L * i + 99L) / 2L * j) {
                     this.upCount = 100;
                  }
               } else if (statType == 3) {
                  this.upCount = 1;
               }
            } else {
               if (k > i && k < 10L * (2L * (i + j) + 180L) / 2L) {
                  this.upCount = 1;
               }

               if (k > 10L * (2L * (i + j) + 180L) / 2L && k < 100L * (2L * (i + j) + 1980L) / 2L) {
                  this.upCount = 10;
               }

               if (k > 100L * (2L * (i + j) + 1980L) / 2L) {
                  this.upCount = 100;
               }
            }

            Service.gI().upPotential(statType, this.upCount);
            Thread.sleep(500L);
         } catch (Exception exception) {
         }
      }

      isRunning = false;
      statType = -1;
      this.upCount = -1;
      GameScr.info1.addInfo("Xong", 0);
   }
}
