package nro.mod.auto;

import java.util.Calendar;
import nro.GameCanvas;
import nro.mod.ModInfoOverlay;
import nro.mod.TaiptMod;
import nro.screen.GameScr;
import nro.util.Res;

public class AutoOnOff {
   public static void updateAutoOff() {
      if (TaiptMod.autoOnOffMode != 1 && AutoReconnect.isAutoReconnect) {
         if (TaiptMod.offMode == 1) {
            if (TaiptMod.maintenanceReconnectAt != -1L) {
               long i = System.currentTimeMillis();
               if (i >= TaiptMod.maintenanceReconnectAt) {
                  TaiptMod.maintenanceReconnectAt = -1L;
                  AutoReconnect.resetToLogin();
               }
            }
         } else if (TaiptMod.offMode == 0) {
            Calendar calendar = ModInfoOverlay.nowGmt7();
            int j = calendar.get(11) * 60 + calendar.get(12);
            int k = TaiptMod.offHour * 60 + TaiptMod.offMinute;
            int l = TaiptMod.onHour * 60 + TaiptMod.onMinute;
            boolean flag;
            if (k > l) {
               flag = j >= k || j < l;
            } else {
               flag = j >= k && j < l;
            }

            if (flag) {
               AutoReconnect.resetToLogin();
            }
         }
      }
   }

   public static int extractNumber(String str) {
      String s = "";

      for (int i = 0; i < str.length(); i++) {
         char c0 = str.charAt(i);
         if (c0 >= '0' && c0 <= '9') {
            s = s + c0;
         }
      }

      try {
         if (!s.equals("")) {
            return Integer.parseInt(s);
         }
      } catch (Exception exception) {
      }

      return -1;
   }

   public static void checkMaintenanceNotice(String chat) {
      if (Res.containsIgnoreCase(chat, "bảo trì") && Res.containsIgnoreCase(chat, "phút")) {
         int i = extractNumber(chat);
         GameScr.info1.addInfo(String.valueOf(i), 0);
         if (i != -1 && TaiptMod.offMode == 1 && TaiptMod.autoOnOffMode == 0) {
            if (i <= 10) {
               TaiptMod.maintenanceReconnectAt = System.currentTimeMillis() + 1000L;
            } else {
               long j = (i - 10) * 60L * 1000L;
               TaiptMod.maintenanceReconnectAt = System.currentTimeMillis() + j;
            }
         }
      }
   }

   public static void updateAutoOn() {
      if (GameCanvas.currentScreen == GameCanvas.serverScreen) {
         boolean flag = false;
         if (TaiptMod.autoOnOffMode == 1) {
            flag = true;
         } else if (TaiptMod.autoOnOffMode == 0) {
            Calendar calendar = ModInfoOverlay.nowGmt7();
            int i = calendar.get(11) * 60 + calendar.get(12);
            int j = TaiptMod.offHour * 60 + TaiptMod.offMinute;
            int k = TaiptMod.onHour * 60 + TaiptMod.onMinute;
            boolean flag1;
            if (j > k) {
               flag1 = i >= j || i < k;
            } else {
               flag1 = i >= j && i < k;
            }

            if (!flag1) {
               flag = true;
            }
         }

         if (flag) {
            AutoReconnect.waitCount++;
            if (AutoReconnect.waitCount >= AutoReconnect.delayLogin / 20) {
               GameCanvas.serverScreen.perform(3, null);
               AutoReconnect.waitCount = 0;
            }
         }
      }
   }
}
