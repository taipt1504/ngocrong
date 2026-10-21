package org.microemu.app.classloader;

import emu.ExtensionsClassLoaderFindResourceAction;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.util.StringTokenizer;
import org.microemu.app.util.IOUtils;

public class ExtensionsClassLoader extends URLClassLoader {
   public AccessControlContext acc = AccessController.getContext();

   public ExtensionsClassLoader(URL[] urls, ClassLoader parentLoader) {
      super(urls, parentLoader);
   }

   @Override
   public void addURL(URL url) {
      super.addURL(url);
   }

   public void addClasspath(String classpath) {
      StringTokenizer stringtokenizer = new StringTokenizer(classpath, ";");

      while (stringtokenizer.hasMoreTokens()) {
         try {
            String s;
            if ((s = stringtokenizer.nextToken()).startsWith("file:")) {
               this.addURL(new URL(s));
            } else {
               this.addURL(new URL(IOUtils.getCanonicalFileURL(new File(s))));
            }
         } catch (MalformedURLException malformedurlexception) {
            throw new Error(malformedurlexception);
         }
      }
   }

   @Override
   public URL getResource(String name) {
      try {
         URL url;
         if ((url = (URL) (AccessController.doPrivileged(new ExtensionsClassLoaderFindResourceAction(this, name), this.acc))) != null) {
            return url;
         }
      } catch (PrivilegedActionException privilegedactionexception) {
      }

      return super.getResource(name);
   }
}
