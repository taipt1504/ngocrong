package nro;

public class AutoExitOnPetPower {
   public static long delayStart;
   public static boolean delayActive;
   public static int delayMs;
   public static boolean isEnabled;

   public static void update() {
      try {
         if (!isEnabled || isDelaying()) {
            return;
         }

         if (Char.myPetz().cPower >= HeroMod.petPowerExitLimit) {
            hero69.instance.exit();
            startDelay(1000);
         }
      } catch (Exception exception) {
      }
   }

   public static boolean isDelaying() {
      boolean flag = delayActive && System.currentTimeMillis() - delayStart >= delayMs;
      if (flag) {
         delayActive = false;
      }

      return delayActive;
   }

   public static void startDelay(int delay) {
      delayActive = true;
      delayStart = System.currentTimeMillis();
      delayMs = delay;
   }
}
