package nro.mod.auto;

import nro.mod.TaiptMod;
import nro.model.Char;
import nro.screen.GameScr;

public class AutoPetBean {
   public static int delayMs;
   public static boolean isDelaying;
   public static long delayStartTime;

   public static void startDelay(int delay) {
      isDelaying = true;
      delayStartTime = System.currentTimeMillis();
      delayMs = delay;
   }

   public static boolean isDelayRunning() {
      boolean flag = isDelaying && System.currentTimeMillis() - delayStartTime >= delayMs;
      if (flag) {
         isDelaying = false;
      }

      return isDelaying;
   }

   public static void update() {
      try {
         if (TaiptMod.petBeanMode == 1 || isDelayRunning()) {
            return;
         }

         if ((
               Char.myPetz().cHP <= TaiptMod.petBeanHp
                  || Char.myPetz().cMP <= TaiptMod.petBeanKi
                  || Char.myPetz().cStamina * 100 / Char.myPetz().cMaxStamina <= TaiptMod.petBeanStamina
            )
            && Char.myPetz().cHP > 0L) {
            GameScr.gI().useHP();
            startDelay(500);
         }
      } catch (Exception exception) {
      }
   }
}
