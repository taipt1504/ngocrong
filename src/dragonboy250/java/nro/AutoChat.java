package nro;

public class AutoChat {
   public static int chatIndex = 0;
   public static long lastChatTime;
   public static boolean isWaiting;
   public static int chatDelay;
   public static boolean isEnabled;

   public static void startDelay(int ms) {
      isWaiting = true;
      lastChatTime = System.currentTimeMillis();
      chatDelay = ms;
   }

   public static void update() {
      try {
         String[] astring = NinjaUtil.split(HeroMod.autoChatContent, ";");
         if (!isEnabled || isDelayRunning()) {
            return;
         }

         if (HeroMod.autoChatType == 0) {
            Service.gI().chat(astring[chatIndex]);
         }

         if (HeroMod.autoChatType == 1 && Char.myCharz().checkLuong() >= 5) {
            Service.gI().chat(astring[chatIndex]);
         }

         chatIndex++;
         if (chatIndex == astring.length) {
            chatIndex = 0;
         }

         startDelay(HeroMod.autoChatDelay);
      } catch (Exception exception) {
      }
   }

   public static boolean isDelayRunning() {
      boolean flag = isWaiting && System.currentTimeMillis() - lastChatTime >= chatDelay;
      if (flag) {
         isWaiting = false;
      }

      return isWaiting;
   }
}
