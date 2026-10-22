package nro.mod;

import nro.mod.auto.AutoReconnect;
import nro.model.Char;

public class LagChecker {
   public static boolean enabled;
   public static long lastCheckTime;
   public static long curTiemNang;
   public static long lastTiemNang;

   public static void update() {
      try {
         curTiemNang = Char.myCharz().cTiemNang;
         if (System.currentTimeMillis() - lastCheckTime >= 60000L) {
            if (curTiemNang == lastTiemNang) {
               AutoReconnect.resetToLogin();
            } else {
               lastTiemNang = curTiemNang;
            }

            lastCheckTime = System.currentTimeMillis();
         }
      } catch (Exception exception) {
      }
   }
}
