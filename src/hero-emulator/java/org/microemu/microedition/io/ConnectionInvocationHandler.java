package org.microemu.microedition.io;

import emu.ConnectionInvocationHandlerInvokeAction;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import javax.microedition.io.Connection;
import org.microemu.log.Logger;

public class ConnectionInvocationHandler implements InvocationHandler {
   public static Class class$org$microemu$microedition$io$ConnectionInvocationHandler;
   public Connection originalConnection;
   public AccessControlContext acc;

   public static Connection getOriginalConnection(ConnectionInvocationHandler handler) {
      return handler.originalConnection;
   }

   public ConnectionInvocationHandler(Connection con, boolean needPrivilegedCalls) {
      this.originalConnection = con;
      if (needPrivilegedCalls) {
         this.acc = AccessController.getContext();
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
   public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
      if (ConnectorImpl.debugConnectionInvocations) {
         Logger.debug("invoke", method);
      }

      try {
         return this.acc != null
            ? AccessController.doPrivileged(new ConnectionInvocationHandlerInvokeAction(this, method, args), this.acc)
            : method.invoke(this.originalConnection, args);
      } catch (PrivilegedActionException privilegedactionexception) {
         if (privilegedactionexception.getCause() instanceof InvocationTargetException) {
            if (ConnectorImpl.debugConnectionInvocations) {
               Logger.error("Connection." + method.getName(), privilegedactionexception.getCause().getCause());
            }

            throw privilegedactionexception.getCause().getCause();
         } else {
            if (ConnectorImpl.debugConnectionInvocations) {
               Logger.error("Connection." + method.getName(), privilegedactionexception.getCause());
            }

            throw privilegedactionexception.getCause();
         }
      } catch (InvocationTargetException invocationtargetexception) {
         if (ConnectorImpl.debugConnectionInvocations) {
            Logger.error("Connection." + method.getName(), invocationtargetexception.getCause());
         }

         throw invocationtargetexception.getCause();
      }
   }

   static {
      try {
         Logger.addLogOrigin(
            class$org$microemu$microedition$io$ConnectionInvocationHandler == null
               ? (class$org$microemu$microedition$io$ConnectionInvocationHandler = class$("org.microemu.microedition.io.ConnectionInvocationHandler"))
               : class$org$microemu$microedition$io$ConnectionInvocationHandler
         );
      } catch (Throwable throwable) {
         throw new RuntimeException(throwable);
      }
   }
}
