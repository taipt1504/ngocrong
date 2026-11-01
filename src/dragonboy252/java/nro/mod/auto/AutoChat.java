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

   public static void startDelay(long now, int ms) {
      isWaiting = true;
      lastChatTime = now;
      chatDelay = ms;
   }

   /** Game thread (ModControl.tick, every 100 ms as AutoThread did); now is the wall clock. */
   public static void update(long now) {
      try {
         if (!isDue(now)) {
            return;
         }

         String[] astring = NinjaUtil.split(TaiptMod.autoChatContent, ";");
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

         startDelay(now, TaiptMod.autoChatDelay);
      } catch (Exception exception) {
      }
   }

   /** Whether the next line is due: on, and the delay since the last line has passed. */
   public static boolean isDue(long now) {
      return isEnabled && !isDelayRunning(now);
   }

   public static boolean isDelayRunning(long now) {
      boolean flag = isWaiting && now - lastChatTime >= chatDelay;
      if (flag) {
         isWaiting = false;
      }

      return isWaiting;
   }
}
