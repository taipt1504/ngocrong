package emu;

import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class FileSystemFileConnectionFileSizeAction implements PrivilegedExceptionAction {
   public final FileSystemFileConnection connection;

   public FileSystemFileConnectionFileSizeAction(FileSystemFileConnection fileConnection) {
      this.connection = fileConnection;
   }

   @Override
   public final Object run() {
      return new Long(FileSystemFileConnection.getFile(this.connection).length());
   }
}
