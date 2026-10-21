package emu;

import java.security.PrivilegedAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class FileSystemFileConnectionLastModifiedAction implements PrivilegedAction {
   public final FileSystemFileConnection connection;

   public FileSystemFileConnectionLastModifiedAction(FileSystemFileConnection fileConnection) {
      this.connection = fileConnection;
   }

   @Override
   public final Object run() {
      return new Long(FileSystemFileConnection.getFile(this.connection).lastModified());
   }
}
