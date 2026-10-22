package org.microemu.microedition;

import java.security.PrivilegedExceptionAction;

public final class ImplFactoryNewInstanceAction implements PrivilegedExceptionAction {
   public final Class clazz;

   @Override
   public final Object run() throws InstantiationException, IllegalAccessException {
      return this.clazz.newInstance();
   }

   public ImplFactoryNewInstanceAction(ImplFactory factory, Class implClass) {
      this.clazz = implClass;
   }
}
