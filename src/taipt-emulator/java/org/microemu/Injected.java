package org.microemu;

import java.io.InputStream;
import java.io.PrintStream;
import java.io.Serializable;
import org.microemu.app.util.MIDletOutputStreamRedirector;
import org.microemu.app.util.MIDletResourceLoader;
import org.microemu.app.util.MIDletSystemProperties;
import org.microemu.log.Logger;

public final class Injected implements Serializable {
   public static final PrintStream out = MIDletOutputStreamRedirector.out;
   public static final PrintStream err = MIDletOutputStreamRedirector.err;
   public static Class class$org$microemu$Injected;

   public static InputStream getResourceAsStream(Class origClass, String name) {
      return MIDletResourceLoader.getResourceAsStream(origClass, name);
   }

   public static String getProperty(String key) {
      return MIDletSystemProperties.getProperty(key);
   }

   public static void printStackTrace(Throwable t) {
      Logger.error("MIDlet caught", t);
   }

   static {
      try {
         Logger.addLogOrigin(
            class$org$microemu$Injected == null ? (class$org$microemu$Injected = class$("org.microemu.Injected")) : class$org$microemu$Injected
         );
      } catch (Throwable throwable) {
         throw new RuntimeException(throwable);
      }
   }

   public static Throwable handleCatchThrowable(Throwable t) {
      Logger.error("MIDlet caught", t);
      return t;
   }

   public static Class class$(String x0) throws Throwable {
      try {
         return Class.forName(x0);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }
}
