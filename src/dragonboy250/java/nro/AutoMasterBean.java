package nro;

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
         if (HeroMod.masterBeanMode == 0 || checkDelaying()) {
            return;
         }

         if (HeroMod.masterBeanMode == 1
            && (Char.myCharz().cHP <= HeroMod.masterBeanHp || Char.myCharz().cMP <= HeroMod.masterBeanKi)
            && Char.myCharz().cHP > 0L) {
            GameScr.gI().useHP();
            startDelay(500);
         }

         if (HeroMod.masterBeanMode == 2) {
            GameScr.gI().useHP();
            startDelay(HeroMod.masterBeanDelay);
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
