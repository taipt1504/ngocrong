package org.microemu.app.util;

public class RuntimeDetect {
   public static boolean java13 = false;
   public static boolean java14 = false;
   public static boolean java15 = false;
   public static boolean inEclipseUnitTests = false;
   public static boolean runtimeDetected = false;

   public static synchronized void detect() {
      if (!runtimeDetected) {
         if (detectJava14()) {
            detectJava15();
            StackTraceElement[] astacktraceelement = new Throwable().getStackTrace();

            for (int i = 0; i < astacktraceelement.length; i++) {
               if (astacktraceelement[i].getClassName().startsWith("org.eclipse.jdt")) {
                  inEclipseUnitTests = true;
                  break;
               }
            }
         }

         runtimeDetected = true;
      }
   }

   public static boolean isJava15() {
      detect();
      return java15;
   }

   public static synchronized boolean detectJava14() {
      try {
         Class.forName("java.lang.StackTraceElement");
         java14 = true;
      } catch (Throwable throwable) {
      }

      return java14;
   }

   public static boolean isJava13() {
      detect();
      return false;
   }

   public static boolean isInEclipseUnitTests() {
      detect();
      return inEclipseUnitTests;
   }

   public static boolean isJava14() {
      detect();
      return java14;
   }

   public static boolean detectJava15() {
      try {
         if (Thread.currentThread().getStackTrace() != null) {
            boolean flag = true;
         } else {
            boolean flag1 = false;
         }

         java15 = true;
      } catch (Throwable throwable) {
      }

      return java15;
   }
}
