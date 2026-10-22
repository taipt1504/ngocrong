package org.microemu.app.classloader;

import java.io.IOException;
import java.net.URL;
import java.security.PrivilegedExceptionAction;

public final class MIDletClassLoaderOpenStreamAction implements PrivilegedExceptionAction {
   public final URL url;

   @Override
   public final Object run() throws IOException {
      return this.url.openStream();
   }

   public MIDletClassLoaderOpenStreamAction(MIDletClassLoader loader, URL resourceUrl) {
      this.url = resourceUrl;
   }
}
