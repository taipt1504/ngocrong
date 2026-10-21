package emu;

import java.io.IOException;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class FileSystemFileConnectionMkdirAction implements PrivilegedExceptionAction {
   public final FileSystemFileConnection connection;

   @Override
   public final Object run() throws IOException {
      if (!FileSystemFileConnection.getFile(this.connection).mkdir()) {
         throw new IOException("Can't create directory " + FileSystemFileConnection.getFile(this.connection).getAbsolutePath());
      } else {
         return null;
      }
   }

   public FileSystemFileConnectionMkdirAction(FileSystemFileConnection fileConnection) {
      this.connection = fileConnection;
   }
}
