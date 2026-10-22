package org.microemu.app.ui;

import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import org.microemu.log.Logger;

public class Message {
   public static final int WARN = 2;
   public static final int INFO = 1;
   public static final int ERROR = 0;
   public static List listeners = new Vector();
   public static Class class$org$microemu$app$ui$Message;

   public static void error(String text) {
      Logger.error("Message: Error: " + text);
      callListeners(0, "Error", text, (Throwable)null);
   }

   static {
      try {
         Logger.addLogOrigin(
            class$org$microemu$app$ui$Message == null
               ? (class$org$microemu$app$ui$Message = class$("org.microemu.app.ui.Message"))
               : class$org$microemu$app$ui$Message
         );
      } catch (Throwable throwable) {
         throw new RuntimeException(throwable);
      }
   }

   public static void error(String title, String text, Throwable throwable) {
      Logger.error("Message: " + title + ": " + text, throwable);
      callListeners(0, title, text, throwable);
   }

   public static void warn(String text) {
      Logger.warn("Message: warn: " + text);
      callListeners(1, "Warning", text, (Throwable)null);
   }

   public static void info(String text) {
      Logger.info("Message: info: " + text);
      callListeners(1, "Info", text, (Throwable)null);
   }

   public static void error(String text, Throwable throwable) {
      Logger.error("Message: Error : " + text, throwable);
      callListeners(0, "Error", text, throwable);
   }

   public static Class class$(String x0) throws Throwable {
      try {
         return Class.forName(x0);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }

   public static void addListener(MessageListener newListener) {
      listeners.add(newListener);
   }

   public static void callListeners(int level, String title, String text, Throwable throwable) {
      Iterator iterator = listeners.iterator();

      while (iterator.hasNext()) {
         ((MessageListener)iterator.next()).showMessage(level, title, text, throwable);
      }
   }

   public static String getCauseMessage(Throwable throwable) {
      while (throwable.getCause() != null) {
         throwable = throwable.getCause();
      }

      return throwable.toString();
   }

   public static void error(String title, String text) {
      Logger.error("Message: " + title + ": " + text);
      callListeners(0, title, text, (Throwable)null);
   }
}
