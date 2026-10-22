package org.microemu.cldc.file;

import java.security.AccessControlContext;
import java.security.AccessController;
import java.util.Enumeration;
import javax.microedition.io.file.FileSystemListener;
import javax.microedition.io.file.FileSystemRegistryListRootsAction;
import org.microemu.microedition.Implementation;

public class FileSystemRegistryImpl implements Implementation, FileSystemRegistryDelegate {
   public String fsRoot;
   public String fsSingle;
   public AccessControlContext acc = AccessController.getContext();

   @Override
   public boolean removeFileSystemListener(FileSystemListener listener) {
      return false;
   }

   public static String getFsRoot(FileSystemRegistryImpl registry) {
      return registry.fsRoot;
   }

   @Override
   public boolean addFileSystemListener(FileSystemListener listener) {
      return false;
   }

   public FileSystemRegistryImpl(String root, String singleRoot) {
      this();
      this.fsRoot = root;
      this.fsSingle = singleRoot;
   }

   public static String getFsSingle(FileSystemRegistryImpl registry) {
      return registry.fsSingle;
   }

   @Override
   public Enumeration listRoots() {
      switch (Connection.getConnectionType()) {
         case 0:
            return (Enumeration) (AccessController.doPrivileged(new FileSystemRegistryListRootsAction(this), this.acc));
         default:
            throw new RuntimeException("Invalid connectionType configuration");
      }
   }

   public FileSystemRegistryImpl() {
   }
}
