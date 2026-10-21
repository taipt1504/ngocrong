package emu;

import java.io.File;
import java.security.PrivilegedAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class FileSystemFileConnectionInitAction implements PrivilegedAction {
   public final FileSystemFileConnection connection;

   @Override
   public final Object run() {
      FileSystemFileConnection.setFsRoot(this.connection, FileSystemFileConnection.getRoot(FileSystemFileConnection.getFsRootConfig(this.connection)));
      FileSystemFileConnection.setFile(
         this.connection, new File(FileSystemFileConnection.getFsRoot(this.connection), FileSystemFileConnection.getFullPath(this.connection))
      );
      FileSystemFileConnection.setIsDirectory(this.connection, FileSystemFileConnection.getFile(this.connection).isDirectory());
      return null;
   }

   public FileSystemFileConnectionInitAction(FileSystemFileConnection fileConnection) {
      this.connection = fileConnection;
   }
}
