package emu;

import java.security.PrivilegedExceptionAction;
import org.microemu.app.classloader.ExtensionsClassLoader;

public final class ExtensionsClassLoaderFindResourceAction implements PrivilegedExceptionAction {
   public final ExtensionsClassLoader classLoader;
   public final String name;

   @Override
   public final Object run() {
      return this.classLoader.findResource(this.name);
   }

   public ExtensionsClassLoaderFindResourceAction(ExtensionsClassLoader loader, String resourceName) {
      this.classLoader = loader;
      this.name = resourceName;
   }
}
