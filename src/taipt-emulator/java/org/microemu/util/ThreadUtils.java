package org.microemu.util;

import java.util.Timer;

public class ThreadUtils {
   public static boolean java13 = false;
   public static boolean java14 = false;
   public static Class class$java$util$Timer;
   public static Class class$java$lang$String;

   public static Class class$(String x0) throws Throwable {
      try {
         return Class.forName(x0);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }

   public static String getTreadStackTrace(Thread t) {
      if (java14) {
         return "";
      }

      try {
         StackTraceElement[] astacktraceelement = (StackTraceElement[])t.getClass().getMethod("getStackTrace", (Class<?>[])null).invoke(t, (Object[])null);
         StringBuffer stringbuffer = new StringBuffer();

         for (int i = 0; i < astacktraceelement.length; i++) {
            stringbuffer.append("\n\temu.at ").append(astacktraceelement[i]);
         }

         return stringbuffer.toString();
      } catch (Throwable throwable) {
         java14 = true;
         return "";
      }
   }

   public static Timer createTimer(String name) {
      try {
         return (Timer)(class$java$util$Timer == null ? (class$java$util$Timer = class$("java.util.Timer")) : class$java$util$Timer)
            .getConstructor(class$java$lang$String == null ? (class$java$lang$String = class$("java.lang.String")) : class$java$lang$String)
            .newInstance(name);
      } catch (Throwable throwable) {
         return new Timer();
      }
   }

   public static String getCallLocation(String fqn) {
      if (!java13) {
         label44: {
            StackTraceElement[] astacktraceelement;
            int i;
            try {
               astacktraceelement = new Throwable().getStackTrace();
               i = 0;
            } catch (Throwable throwable1) {
               boolean flag = false;
               break label44;
            }

            while (true) {
               try {
                  if (i >= astacktraceelement.length - 1) {
                     return null;
                  }

                  StackTraceElement stacktraceelement;
                  if (fqn.equals(astacktraceelement[i].getClassName()) && !(stacktraceelement = astacktraceelement[i + 1]).getClassName().equals(fqn)) {
                     return stacktraceelement.toString();
                  }
               } catch (Throwable throwable) {
                  boolean flag1 = false;
                  break;
               }

               i++;
            }
         }

         java13 = true;
      }

      return null;
   }
}
