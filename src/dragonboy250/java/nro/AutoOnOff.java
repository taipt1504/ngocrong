package nro;

import java.util.Calendar;

public class AutoOnOff {
   public static void updateAutoOff() {
      if (HeroMod.autoOnOffMode != 1 && AutoReconnect.isAutoReconnect) {
         if (HeroMod.offMode == 1) {
            if (HeroMod.maintenanceReconnectAt != -1L) {
               long i = System.currentTimeMillis();
               if (i >= HeroMod.maintenanceReconnectAt) {
                  HeroMod.maintenanceReconnectAt = -1L;
                  AutoReconnect.resetToLogin();
               }
            }
         } else if (HeroMod.offMode == 0) {
            Calendar calendar = ModInfoOverlay.nowGmt7();
            int j = calendar.get(11) * 60 + calendar.get(12);
            int k = HeroMod.offHour * 60 + HeroMod.offMinute;
            int l = HeroMod.onHour * 60 + HeroMod.onMinute;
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
         if (i != -1 && HeroMod.offMode == 1 && HeroMod.autoOnOffMode == 0) {
            if (i <= 10) {
               HeroMod.maintenanceReconnectAt = System.currentTimeMillis() + 1000L;
            } else {
               long j = (i - 10) * 60L * 1000L;
               HeroMod.maintenanceReconnectAt = System.currentTimeMillis() + j;
            }
         }
      }
   }

   public static void updateAutoOn() {
      if (GameCanvas.currentScreen == GameCanvas.serverScreen) {
         boolean flag = false;
         if (HeroMod.autoOnOffMode == 1) {
            flag = true;
         } else if (HeroMod.autoOnOffMode == 0) {
            Calendar calendar = ModInfoOverlay.nowGmt7();
            int i = calendar.get(11) * 60 + calendar.get(12);
            int j = HeroMod.offHour * 60 + HeroMod.offMinute;
            int k = HeroMod.onHour * 60 + HeroMod.onMinute;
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
