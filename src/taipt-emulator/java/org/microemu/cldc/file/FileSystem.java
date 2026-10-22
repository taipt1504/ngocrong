package org.microemu.cldc.file;

import java.util.Map;
import org.microemu.app.util.MIDletSystemProperties;
import org.microemu.log.Logger;
import org.microemu.microedition.ImplFactory;
import org.microemu.microedition.ImplementationInitialization;

public class FileSystem implements ImplementationInitialization {
   public static final String fsRootConfigProperty = "fsRoot";
   public static final String detectionProperty = "microedition.io.file.FileConnection.version";
   public static final String fsSingleConfigProperty = "fsSingle";
   public static Class class$org$microemu$cldc$file$FileSystemRegistryImpl;
   public static Class class$org$microemu$cldc$file$FileSystemRegistryDelegate;
   public FileSystemConnectorImpl impl;

   public static void unregisterImplementation(FileSystemConnectorImpl connector) throws Throwable {
      MIDletSystemProperties.clearProperty("microedition.io.file.FileConnection.version");
      ImplFactory.unregistedGCF("file", connector);
      ImplFactory.unregister(
         class$org$microemu$cldc$file$FileSystemRegistryDelegate == null
            ? (class$org$microemu$cldc$file$FileSystemRegistryDelegate = class$("org.microemu.cldc.file.FileSystemRegistryDelegate"))
            : class$org$microemu$cldc$file$FileSystemRegistryDelegate,
         class$org$microemu$cldc$file$FileSystemRegistryImpl == null
            ? (class$org$microemu$cldc$file$FileSystemRegistryImpl = class$("org.microemu.cldc.file.FileSystemRegistryImpl"))
            : class$org$microemu$cldc$file$FileSystemRegistryImpl
      );
   }

   @Override
   public void notifyMIDletDestroyed() {
      FileSystemConnectorImpl filesystemconnectorimpl = this.impl;
      if (this.impl.openConnection.size() > 0) {
         Logger.warn("Still has " + filesystemconnectorimpl.openConnection.size() + " open file connections");
      }
   }

   public static Class class$(String className) throws Throwable {
      try {
         return Class.forName(className);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }

   @Override
   public void registerImplementation(Map parameters) throws Throwable {
      String s = (String)parameters.get("fsRoot");
      String s1 = (String)parameters.get("fsSingle");
      this.impl = new FileSystemConnectorImpl(s);
      ImplFactory.registerGCF("file", this.impl);
      ImplFactory.register(
         class$org$microemu$cldc$file$FileSystemRegistryDelegate == null
            ? (class$org$microemu$cldc$file$FileSystemRegistryDelegate = class$("org.microemu.cldc.file.FileSystemRegistryDelegate"))
            : class$org$microemu$cldc$file$FileSystemRegistryDelegate,
         new FileSystemRegistryImpl(s, s1)
      );
      MIDletSystemProperties.setProperty("microedition.io.file.FileConnection.version", "1.0");
   }

   @Override
   public void notifyMIDletStart() {
   }
}
