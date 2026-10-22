package javax.microedition.io.file;

import java.security.PrivilegedAction;
import org.microemu.cldc.file.FileSystemFileConnection;
import org.microemu.cldc.file.FileSystemRegistryImpl;

public final class FileSystemRegistryListRootsAction implements PrivilegedAction {
   public final FileSystemRegistryImpl registry;

   public FileSystemRegistryListRootsAction(FileSystemRegistryImpl registryImpl) {
      this.registry = registryImpl;
   }

   @Override
   public final Object run() {
      return FileSystemFileConnection.listRoots(FileSystemRegistryImpl.getFsRoot(this.registry), FileSystemRegistryImpl.getFsSingle(this.registry));
   }
}
