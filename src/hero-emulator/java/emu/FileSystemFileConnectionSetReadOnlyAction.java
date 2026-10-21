package emu;

import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class FileSystemFileConnectionSetReadOnlyAction implements PrivilegedExceptionAction {
   public final FileSystemFileConnection connection;

   @Override
   public final Object run() {
      FileSystemFileConnection.getFile(this.connection).setReadOnly();
      return null;
   }

   public FileSystemFileConnectionSetReadOnlyAction(FileSystemFileConnection fileConnection) {
      this.connection = fileConnection;
   }
}
