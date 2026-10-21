package org.microemu.microedition.io;

import emu.ConnectorImplOpenAction;
import emu.ProtocolConnectionFactory;
import java.io.IOException;
import java.lang.reflect.Proxy;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.util.Vector;
import javax.microedition.io.Connection;
import javax.microedition.io.ConnectionNotFoundException;
import org.microemu.cldc.ClosedConnection;
import org.microemu.log.Logger;

public class ConnectorImpl extends ConnectorAdapter {
   public static boolean debugConnectionInvocations = false;
   public static Class class$javax$microedition$io$Connection;
   public static Class class$org$microemu$microedition$io$ConnectorImpl;
   public AccessControlContext acc = AccessController.getContext();
   public final boolean needPrivilegedCalls = isWebstart();

   public static Connection openSecure(String name, int mode, boolean timeouts) throws ConnectionNotFoundException {
      Object object = null;
      String s = null;

      try {
         try {
            s = name.substring(0, name.indexOf(58));
            Object object1;
            return (object1 = Class.forName("org.microemu.cldc." + s + ".Connection").newInstance()) instanceof ConnectionImplementation
               ? ((ConnectionImplementation)object1).openConnection(name, mode, timeouts)
               : ((ClosedConnection)object1).open(name);
         } catch (ClassNotFoundException classnotfoundexception1) {
            try {
               ProtocolConnectionFactory protocolconnectionfactory = (ProtocolConnectionFactory)Class.forName("com.sun.cdc.io.j2me." + s + ".Protocol")
                  .newInstance();
               name.substring(name.indexOf(58) + 1);
               return protocolconnectionfactory.openConnection();
            } catch (ClassNotFoundException classnotfoundexception) {
               Logger.debug("connection [" + s + "] class not found", classnotfoundexception1);
               Logger.debug("connection [" + s + "] class not found", classnotfoundexception);
               throw new ConnectionNotFoundException("connection [" + s + "] class not found");
            }
         } catch (IOException ioexception) {
            throw new RuntimeException(ioexception);
         }
      } catch (InstantiationException instantiationexception) {
         Logger.error("Unable to create", (String)object, instantiationexception);
         throw new ConnectionNotFoundException();
      } catch (IllegalAccessException illegalaccessexception) {
         Logger.error("Unable to create", (String)object, illegalaccessexception);
         throw new ConnectionNotFoundException();
      }
   }

   public static Class class$(String x0) throws Throwable {
      try {
         return Class.forName(x0);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }

   @Override
   public Connection open(String name, int mode, boolean timeouts) throws IOException {
      try {
         return (Connection) (AccessController.doPrivileged(new ConnectorImplOpenAction(this, name, mode, timeouts), this.acc));
      } catch (PrivilegedActionException privilegedactionexception) {
         if (privilegedactionexception.getCause() instanceof IOException) {
            throw (IOException)privilegedactionexception.getCause();
         } else {
            throw new IOException(privilegedactionexception.toString());
         }
      }
   }

   public static boolean isWebstart() {
      try {
         return System.getProperty("javawebstart.version") != null;
      } catch (SecurityException securityexception) {
         return false;
      }
   }

   public static Connection callA(ConnectorImpl connector, String name, int mode, boolean timeouts, boolean privileged) throws Throwable {
      name = name;
      Connection connection = openSecure(name, mode, timeouts);
      Class oclass = null;
      Class oclass1 = connection.getClass();
      Vector vector = new Vector();

      for (Class oclass2 = oclass1; oclass2 != null; oclass2 = oclass2.getSuperclass()) {
         Class[] aclass = oclass2.getInterfaces();

         for (int i = 0; i < aclass.length; i++) {
            vector.add(aclass[i]);
         }
      }

      Class[] aclass1 = (Class[]) (vector.toArray(new Class[vector.size()]));

      for (int j = 0; j < aclass1.length; j++) {
         if ((class$javax$microedition$io$Connection == null
               ? (class$javax$microedition$io$Connection = class$("javax.microedition.io.Connection"))
               : class$javax$microedition$io$Connection)
            .isAssignableFrom(aclass1[j])) {
            oclass = aclass1[j];
            break;
         }

         if (aclass1[j]
            .getClass()
            .getName()
            .equals(
               (class$javax$microedition$io$Connection == null
                     ? (class$javax$microedition$io$Connection = class$("javax.microedition.io.Connection"))
                     : class$javax$microedition$io$Connection)
                  .getName()
            )) {
            Logger.debugClassLoader(
               "ME2 Connection.class",
               class$javax$microedition$io$Connection == null
                  ? (class$javax$microedition$io$Connection = class$("javax.microedition.io.Connection"))
                  : class$javax$microedition$io$Connection
            );
            Logger.debugClassLoader(name + " Connection.class", aclass1[j]);
            Logger.error("Connection interface loaded emu.by different ClassLoader");
         }
      }

      if (oclass == null) {
         throw new ClassCastException(connection.getClass().getName() + " Connection expected");
      } else {
         return (Connection)Proxy.newProxyInstance(
            (class$org$microemu$microedition$io$ConnectorImpl == null
                  ? (class$org$microemu$microedition$io$ConnectorImpl = class$("org.microemu.microedition.io.ConnectorImpl"))
                  : class$org$microemu$microedition$io$ConnectorImpl)
               .getClassLoader(),
            aclass1,
            new ConnectionInvocationHandler(connection, privileged)
         );
      }
   }

   public static Connection callA(ConnectorImpl connector, String name, int mode, boolean timeouts) throws ConnectionNotFoundException {
      return openSecure(name, mode, timeouts);
   }

   public static boolean getNeedPrivilegedCalls(ConnectorImpl connector) {
      return connector.needPrivilegedCalls;
   }
}
