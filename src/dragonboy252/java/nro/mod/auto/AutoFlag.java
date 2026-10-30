package nro.mod.auto;

import nro.model.Char;
import nro.net.Service;
import nro.screen.GameScr;

public class AutoFlag {
   public static long delayStartTime;
   public static boolean isDelaying;
   public static boolean isEnabled;
   public static int delayMs;

   public static boolean hasFlaggedPlayerInMap() {
      for (int i = 0; i < GameScr.vCharInMap.size(); i++) {
         Char c0 = (Char)GameScr.vCharInMap.elementAt(i);
         if (c0 != null && c0.cFlag != 0 && c0.charID > 0 && c0.cName.toLowerCase().indexOf("đệ") == -1 && c0.charID != -Char.myCharz().charID) {
            return true;
         }
      }

      return false;
   }

   public static void startDelay(int ms) {
      isDelaying = true;
      delayStartTime = System.currentTimeMillis();
      delayMs = ms;
   }

   public static void update() {
      try {
         if (!isEnabled || PetHelper.isPetCalled || isDelayRunning()) {
            return;
         }

         if (!hasFlaggedPlayerInMap() && Char.myCharz().cFlag == 0) {
            Service.gI().getFlag((byte)1, (byte)8);
            startDelay(1000);
         }

         if (hasFlaggedPlayerInMap() && Char.myCharz().cFlag != 0) {
            Service.gI().getFlag((byte)1, (byte)0);
            startDelay(1000);
         }
      } catch (Exception exception) {
      }
   }

   public static boolean isDelayRunning() {
      boolean flag = isDelaying && System.currentTimeMillis() - delayStartTime >= delayMs;
      if (flag) {
         isDelaying = false;
      }

      return isDelaying;
   }
}
