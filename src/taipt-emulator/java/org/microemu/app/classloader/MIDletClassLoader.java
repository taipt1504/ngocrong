package org.microemu.app.classloader;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.StringTokenizer;
import org.microemu.app.util.IOUtils;
import org.microemu.log.Logger;

public class MIDletClassLoader extends URLClassLoader {
   public static final boolean debug = false;
   public static boolean instrumentMIDletClasses = true;
   public static boolean traceClassLoading = false;
   public static boolean traceSystemClassLoading = false;
   public static boolean enhanceCatchBlock = false;
   public boolean delegatingToParent = false;
   public boolean findPathInParent = false;
   public InstrumentationConfig config = new InstrumentationConfig();
   public Set noPreporcessingNames = new HashSet();
   public AccessControlContext acc = AccessController.getContext();

   @Override
   public Class findClass(String name) throws ClassNotFoundException {
      if (this.classLoadByParent(name)) {
         throw new MIDletClassLoader_LoadClassByParentException(name);
      }

      InputStream inputstream;
      try {
         if ((inputstream = (InputStream) (AccessController.doPrivileged(new MIDletClassLoaderFindClassStreamAction(this, name), this.acc))) == null && this.findPathInParent) {
            boolean flag;
            try {
               this.addClassURL(name);
               flag = true;
            } catch (MalformedURLException malformedurlexception) {
               flag = false;
            }

            if (flag) {
               inputstream = (InputStream) (AccessController.doPrivileged(new MIDletClassLoaderFindClassInParentPathAction(this, name), this.acc));
            }
         }
      } catch (PrivilegedActionException privilegedactionexception) {
         throw new ClassNotFoundException(name, privilegedactionexception.getCause());
      }

      if (inputstream == null) {
         throw new ClassNotFoundException(name);
      }

      int i;
      byte[] abyte1;
      try {
         if (traceClassLoading) {
            Logger.info("Load MIDlet class", name);
         }

         if (instrumentMIDletClasses) {
            i = (abyte1 = ClassPreprocessor.instrument(inputstream, this.config)).length;
         } else {
            abyte1 = new byte[2048];
            i = 0;

            while (true) {
               int j;
               try {
                  j = inputstream.read(abyte1, i, abyte1.length - i);
               } catch (IOException ioexception1) {
                  throw new ClassNotFoundException(name, ioexception1);
               }

               if (j == -1) {
                  break;
               }

               if (abyte1.length + 2048 > 16384) {
                  throw new ClassNotFoundException(name, new ClassFormatError("Class object is bigger than 16 Kilobyte"));
               }

               i += j;
               if (abyte1.length == i) {
                  byte[] abyte = new byte[abyte1.length + 2048];
                  System.arraycopy(abyte1, 0, abyte, 0, abyte1.length);
                  abyte1 = abyte;
               } else if (abyte1.length < i) {
                  throw new ClassNotFoundException(name, new ClassFormatError("Internal read error"));
               }
            }
         }
      } catch (IOException ioexception2) {
         throw new RuntimeException(ioexception2);
      } catch (Throwable throwable) {
         throw new RuntimeException(throwable);
      } finally {
         try {
            inputstream.close();
         } catch (IOException ioexception) {
         }
      }

      return this.defineClass(name, abyte1, 0, i);
   }

   public void setDelegatingToParent(boolean delegate) {
      this.delegatingToParent = delegate;
   }

   @Override
   public URL getResource(String name) {
      try {
         return (URL) (AccessController.doPrivileged(new MIDletClassLoaderGetResourceAction(this, name), this.acc));
      } catch (PrivilegedActionException privilegedactionexception) {
         return null;
      }
   }

   public MIDletClassLoader(ClassLoader parentLoader) {
      super(new URL[0], parentLoader);
      this.config.setEnhanceCatchBlock(enhanceCatchBlock);
      this.config.setEnhanceThreadCreation(true);
   }

   @Override
   public InputStream getResourceAsStream(String name) {
      URL url;
      if ((url = this.getResource(name)) == null) {
         return null;
      }

      try {
         return (InputStream) (AccessController.doPrivileged(new MIDletClassLoaderOpenStreamAction(this, url), this.acc));
      } catch (PrivilegedActionException privilegedactionexception) {
         return null;
      }
   }

   @Override
   public void addURL(URL url) {
      super.addURL(url);
   }

   @Override
   public synchronized Class loadClass(String name, boolean resolve) throws ClassNotFoundException {
      Class oclass;
      if ((oclass = this.findLoadedClass(name)) == null) {
         try {
            oclass = this.findClass(name);
         } catch (ClassNotFoundException classnotfoundexception) {
            if (classnotfoundexception instanceof MIDletClassLoader_LoadClassByParentException || this.delegatingToParent) {
               if (traceSystemClassLoading) {
                  Logger.info("Load system class", name);
               }

               if ((oclass = super.loadClass(name, false)) == null) {
                  throw new ClassNotFoundException(name);
               }
            }
         }
      }

      if (resolve) {
         this.resolveClass(oclass);
      }

      return oclass;
   }

   public void configure(MIDletClassLoaderConfig clConfig, boolean forJad) throws MalformedURLException {
      for (String s : (Iterable<String>) (Object) (clConfig.appclasspath)) {
         StringTokenizer stringtokenizer = new StringTokenizer(s, File.pathSeparator);

         while (stringtokenizer.hasMoreTokens()) {
            this.addURL(new URL(IOUtils.getCanonicalFileClassLoaderURL(new File(stringtokenizer.nextToken()))));
         }
      }

      Iterator iterator = clConfig.appclasses.iterator();

      while (iterator.hasNext()) {
         this.addClassURL((String)iterator.next());
      }

      int i = clConfig.getDelegationType(forJad);
      this.delegatingToParent = i == 2;
      this.findPathInParent = i == 1;
   }

   public static boolean getDelegatingToParent(MIDletClassLoader loader) {
      return loader.delegatingToParent;
   }

   public void disableClassPreporcessing(String className) {
      this.noPreporcessingNames.add(className);
   }

   public boolean isDelegatingToParent() {
      return this.delegatingToParent;
   }

   public void disableClassPreporcessing(Class klass) {
      this.disableClassPreporcessing(klass.getName());
   }

   public static String getClassResourceName(String className) {
      return className.replace('.', '/').concat(".class");
   }

   public void addClassURL(String className) throws MalformedURLException {
      String s = getClassResourceName(className);
      URL url;
      if ((url = this.getParent().getResource(s)) == null) {
         url = this.getResource(s);
      }

      if (url == null) {
         throw new MalformedURLException("Unable to find class " + className + " URL");
      }

      className = url.toExternalForm();
      this.addURL(new URL(className.substring(0, className.length() - s.length())));
   }

   public boolean classLoadByParent(String className) {
      if (className.startsWith("java.")) {
         return true;
      } else if (className.startsWith("sun.reflect.")) {
         return true;
      } else if (className.startsWith("jdk.internal.")) {
         // Java 9-17 reflection: after 15 calls Method.invoke defines an accessor whose superclass
         // jdk.internal.reflect.MethodAccessorImpl must be the JDK's, or the manager's calls into a slot fail (IllegalAccessError)
         return true;
      } else if (className.startsWith("javax.microedition.")) {
         return true;
      } else if (className.startsWith("javax.")) {
         return true;
      } else {
         return !className.startsWith("org.microemu.") && !className.startsWith("emu.") ? this.noPreporcessingNames.contains(className) : true;
      }
   }
}
