package emu;

import java.io.File;
import java.io.IOException;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class FileSystemFileConnectionRenameAction implements PrivilegedExceptionAction {
   public final FileSystemFileConnection connection;
   public final String newName;

   @Override
   public final Object run() throws IOException {
      File file1 = new File(FileSystemFileConnection.getFile(this.connection).getParentFile(), this.newName);
      if (!FileSystemFileConnection.getFile(this.connection).renameTo(file1)) {
         throw new IOException("Unable to rename " + FileSystemFileConnection.getFile(this.connection).getAbsolutePath() + " to " + file1.getAbsolutePath());
      } else {
         return null;
      }
   }

   public FileSystemFileConnectionRenameAction(FileSystemFileConnection fileConnection, String targetName) {
      this.connection = fileConnection;
      this.newName = targetName;
   }
}
