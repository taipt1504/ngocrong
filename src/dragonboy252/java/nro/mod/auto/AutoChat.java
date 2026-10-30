package nro.mod.auto;

import nro.mod.TaiptMod;
import nro.model.Char;
import nro.net.Service;
import nro.util.NinjaUtil;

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
         String[] astring = NinjaUtil.split(TaiptMod.autoChatContent, ";");
         if (!isEnabled || isDelayRunning()) {
            return;
         }

         if (TaiptMod.autoChatType == 0) {
            Service.gI().chat(astring[chatIndex]);
         }

         if (TaiptMod.autoChatType == 1 && Char.myCharz().checkLuong() >= 5) {
            Service.gI().chat(astring[chatIndex]);
         }

         chatIndex++;
         if (chatIndex == astring.length) {
            chatIndex = 0;
         }

         startDelay(TaiptMod.autoChatDelay);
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
