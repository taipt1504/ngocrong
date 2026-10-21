package javax.microedition.io;

import org.microemu.microedition.ImplFactory;
import org.microemu.microedition.io.PushRegistryDelegate;

public class PushRegistry {
   public static Class class$javax$microedition$io$PushRegistry;
   public static Class class$org$microemu$microedition$io$PushRegistryDelegate;
   public static PushRegistryDelegate impl;

   static {
      try {
         impl = (PushRegistryDelegate)ImplFactory.getImplementation(
            class$javax$microedition$io$PushRegistry == null
               ? (class$javax$microedition$io$PushRegistry = class$("javax.microedition.io.PushRegistry"))
               : class$javax$microedition$io$PushRegistry,
            class$org$microemu$microedition$io$PushRegistryDelegate == null
               ? (class$org$microemu$microedition$io$PushRegistryDelegate = class$("org.microemu.microedition.io.PushRegistryDelegate"))
               : class$org$microemu$microedition$io$PushRegistryDelegate
         );
      } catch (Throwable throwable) {
         throw new RuntimeException(throwable);
      }
   }

   public static String getFilter(String connection) {
      return impl.getFilter(connection);
   }

   public static Class class$(String x0) throws Throwable {
      try {
         return Class.forName(x0);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }

   public static boolean unregisterConnection(String connection) {
      return impl.unregisterConnection(connection);
   }

   public static long registerAlarm(String midlet, long time) throws ConnectionNotFoundException {
      return impl.registerAlarm(midlet, time);
   }

   public static void registerConnection(String connection, String midlet, String filter) {
      impl.registerConnection(connection, midlet, filter);
   }

   public static String[] listConnections(boolean available) {
      return impl.listConnections(available);
   }

   public static String getMIDlet(String connection) {
      return impl.getMIDlet(connection);
   }
}
