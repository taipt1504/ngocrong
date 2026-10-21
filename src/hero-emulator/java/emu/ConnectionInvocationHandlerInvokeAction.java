package emu;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.PrivilegedExceptionAction;
import org.microemu.microedition.io.ConnectionInvocationHandler;

public final class ConnectionInvocationHandlerInvokeAction implements PrivilegedExceptionAction {
   public final ConnectionInvocationHandler handler;
   public final Method method;
   public final Object[] args;

   @Override
   public final Object run() throws InvocationTargetException, IllegalAccessException {
      return this.method.invoke(ConnectionInvocationHandler.getOriginalConnection(this.handler), this.args);
   }

   public ConnectionInvocationHandlerInvokeAction(ConnectionInvocationHandler invocationHandler, Method targetMethod, Object[] methodArgs) {
      this.handler = invocationHandler;
      this.method = targetMethod;
      this.args = methodArgs;
   }
}
