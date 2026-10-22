package nro.mod.auto;

import nro.mod.TaiptMod;
import nro.model.Char;
import nro.screen.GameScr;

public class AutoMasterBean {
   public static int delayMs;
   public static long lastUseTime;
   public static boolean isDelaying;

   public static boolean checkDelaying() {
      boolean flag = isDelaying && System.currentTimeMillis() - lastUseTime >= delayMs;
      if (flag) {
         isDelaying = false;
      }

      return isDelaying;
   }

   public static void update() {
      try {
         if (TaiptMod.masterBeanMode == 0 || checkDelaying()) {
            return;
         }

         if (TaiptMod.masterBeanMode == 1
            && (Char.myCharz().cHP <= TaiptMod.masterBeanHp || Char.myCharz().cMP <= TaiptMod.masterBeanKi)
            && Char.myCharz().cHP > 0L) {
            GameScr.gI().useHP();
            startDelay(500);
         }

         if (TaiptMod.masterBeanMode == 2) {
            GameScr.gI().useHP();
            startDelay(TaiptMod.masterBeanDelay);
         }
      } catch (Exception exception) {
      }
   }

   public static void startDelay(int ms) {
      isDelaying = true;
      lastUseTime = System.currentTimeMillis();
      delayMs = ms;
   }
}
