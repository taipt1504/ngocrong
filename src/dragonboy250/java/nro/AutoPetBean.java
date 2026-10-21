package nro;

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
         if (HeroMod.petBeanMode == 1 || isDelayRunning()) {
            return;
         }

         if ((
               Char.myPetz().cHP <= HeroMod.petBeanHp
                  || Char.myPetz().cMP <= HeroMod.petBeanKi
                  || Char.myPetz().cStamina * 100 / Char.myPetz().cMaxStamina <= HeroMod.petBeanStamina
            )
            && Char.myPetz().cHP > 0L) {
            GameScr.gI().useHP();
            startDelay(500);
         }
      } catch (Exception exception) {
      }
   }
}
