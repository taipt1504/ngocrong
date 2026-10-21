package emu;

import java.security.PrivilegedExceptionAction;
import org.microemu.app.classloader.MIDletClassLoader;

public final class MIDletClassLoaderFindClassInParentPathAction implements PrivilegedExceptionAction {
   public final MIDletClassLoader classLoader;
   public final String className;

   @Override
   public final Object run() {
      return this.classLoader.getResourceAsStream(MIDletClassLoader.getClassResourceName(this.className));
   }

   public MIDletClassLoaderFindClassInParentPathAction(MIDletClassLoader loader, String name) {
      this.classLoader = loader;
      this.className = name;
   }
}
