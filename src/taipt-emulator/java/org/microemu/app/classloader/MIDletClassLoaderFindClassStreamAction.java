package org.microemu.app.classloader;

import java.security.PrivilegedExceptionAction;

public final class MIDletClassLoaderFindClassStreamAction implements PrivilegedExceptionAction {
   public final MIDletClassLoader classLoader;
   public final String className;

   public MIDletClassLoaderFindClassStreamAction(MIDletClassLoader loader, String name) {
      this.classLoader = loader;
      this.className = name;
   }

   @Override
   public final Object run() {
      return this.classLoader.getResourceAsStream(MIDletClassLoader.getClassResourceName(this.className));
   }
}
