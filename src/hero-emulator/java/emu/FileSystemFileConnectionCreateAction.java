package emu;

import java.io.IOException;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class FileSystemFileConnectionCreateAction implements PrivilegedExceptionAction {
   public final FileSystemFileConnection connection;

   public FileSystemFileConnectionCreateAction(FileSystemFileConnection fileConnection) {
      this.connection = fileConnection;
   }

   @Override
   public final Object run() throws IOException {
      if (!FileSystemFileConnection.getFile(this.connection).createNewFile()) {
         throw new IOException("File already exists  " + FileSystemFileConnection.getFile(this.connection).getAbsolutePath());
      } else {
         return null;
      }
   }
}
