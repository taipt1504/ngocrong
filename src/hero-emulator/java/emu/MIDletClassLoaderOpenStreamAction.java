package emu;

import java.io.IOException;
import java.net.URL;
import java.security.PrivilegedExceptionAction;
import org.microemu.app.classloader.MIDletClassLoader;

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
