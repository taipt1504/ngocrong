package org.microemu.app.util;

import java.io.InputStream;
import org.microemu.log.Logger;

public class MIDletResourceLoader {
   public static boolean traceResourceLoading = false;
   public static InheritableThreadLocal threadClassLoader = new InheritableThreadLocal();
   public static Class class$org$microemu$Injected;
   public static final String FQCN;
   public static ClassLoader classLoader;

   public static InputStream getResourceAsStream(Class origClass, String resourceName) {
      if (traceResourceLoading) {
         Logger.debug("Loading MIDlet resource", resourceName);
      }

      resourceName = resourceName;
      origClass = origClass;
      if (resourceName != null) {
         resourceName = resourceName.replace('\\', '/');
         if (resourceName.startsWith("/")) {
            resourceName = resourceName.substring(1);
         } else if (origClass != null) {
            while (origClass.isArray()) {
               origClass = origClass.getComponentType();
            }

            int i;
            String s;
            if ((i = (s = origClass.getName()).lastIndexOf(46)) != -1) {
               resourceName = s.substring(0, i).replace('.', '/') + "/" + resourceName;
            }
         }
      }

      ClassLoader classloader = (ClassLoader)threadClassLoader.get();
      if (classloader == null && origClass != null && origClass.getClassLoader() != null) {
         classloader = origClass.getClassLoader();
      }

      if (classloader == null) {
         classloader = classLoader;
      }

      if (classloader == null) {
         classloader = Thread.currentThread().getContextClassLoader();
      }

      InputStream inputstream = null;
      if (classloader != null) {
         inputstream = classloader.getResourceAsStream(resourceName);
      }

      if (inputstream == null) {
         Logger.debug("Resource not found ", resourceName);
         return null;
      } else {
         return new MIDletResourceInputStream(inputstream);
      }
   }

   static {
      try {
         FQCN = (class$org$microemu$Injected == null ? (class$org$microemu$Injected = class$("org.microemu.Injected")) : class$org$microemu$Injected).getName();
      } catch (Throwable throwable) {
         throw new RuntimeException(throwable);
      }
   }

   public static void setThreadClassLoader(ClassLoader loader) {
      threadClassLoader.set(loader);
   }

   public static Class class$(String x0) throws Throwable {
      try {
         return Class.forName(x0);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }
}
