package org.microemu.app.util;

import java.security.PrivilegedExceptionAction;

public final class MIDletSystemPropertiesGetPropertyAction implements PrivilegedExceptionAction {
   public final String key;

   @Override
   public final Object run() {
      return System.getProperty(this.key);
   }

   public MIDletSystemPropertiesGetPropertyAction(String propertyKey) {
      this.key = propertyKey;
   }
}
