package org.microemu.app.classloader;

import java.net.URL;
import java.security.PrivilegedExceptionAction;

public final class MIDletClassLoaderGetResourceAction implements PrivilegedExceptionAction {
   public final MIDletClassLoader classLoader;
   public final String name;

   @Override
   public final Object run() {
      URL url;
      if ((url = this.classLoader.findResource(this.name)) == null
         && MIDletClassLoader.getDelegatingToParent(this.classLoader)
         && this.classLoader.getParent() != null) {
         url = this.classLoader.getParent().getResource(this.name);
      }

      return url;
   }

   public MIDletClassLoaderGetResourceAction(MIDletClassLoader loader, String resourceName) {
      this.classLoader = loader;
      this.name = resourceName;
   }
}
