package org.microemu.app.util;

import java.security.Permission;

public class SafeSecurityManager extends SecurityManager {
   public static volatile boolean allowExit = false;

   @Override
   public void checkPermission(Permission perm) {
   }

   @Override
   public void checkExit(int status) {
      if (!allowExit) {
         throw new SecurityException("Mã game đã gọi System.exit(" + status + ") nhưng đã bị chặn an toàn để không đóng ứng dụng.");
      }
   }

   @Override
   public void checkPermission(Permission perm, Object context) {
   }

   public static void setAllowExit(boolean allow) {
      allowExit = allow;
   }

   public static boolean isAllowExit() {
      return allowExit;
   }
}
