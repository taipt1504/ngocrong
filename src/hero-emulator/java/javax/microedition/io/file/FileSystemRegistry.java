package javax.microedition.io.file;

import java.util.Enumeration;
import org.microemu.cldc.file.FileSystemRegistryDelegate;
import org.microemu.microedition.ImplFactory;

public class FileSystemRegistry {
   public static Class class$javax$microedition$io$file$FileSystemRegistry;
   public static Class class$org$microemu$cldc$file$FileSystemRegistryDelegate;
   public static FileSystemRegistryDelegate impl;

   static {
      try {
         impl = (FileSystemRegistryDelegate)ImplFactory.getImplementation(
            class$javax$microedition$io$file$FileSystemRegistry == null
               ? (class$javax$microedition$io$file$FileSystemRegistry = class$("javax.microedition.io.file.FileSystemRegistry"))
               : class$javax$microedition$io$file$FileSystemRegistry,
            class$org$microemu$cldc$file$FileSystemRegistryDelegate == null
               ? (class$org$microemu$cldc$file$FileSystemRegistryDelegate = class$("org.microemu.cldc.file.FileSystemRegistryDelegate"))
               : class$org$microemu$cldc$file$FileSystemRegistryDelegate
         );
      } catch (Throwable throwable) {
         throw new RuntimeException(throwable);
      }
   }

   public static boolean removeFileSystemListener(FileSystemListener listener) {
      return impl.removeFileSystemListener(listener);
   }

   public static Enumeration listRoots() {
      return impl.listRoots();
   }

   public static boolean addFileSystemListener(FileSystemListener listener) {
      return impl.addFileSystemListener(listener);
   }

   public static Class class$(String className) throws Throwable {
      try {
         return Class.forName(className);
      } catch (ClassNotFoundException classnotfoundexception) {
         throw new NoClassDefFoundError().initCause(classnotfoundexception);
      }
   }
}
