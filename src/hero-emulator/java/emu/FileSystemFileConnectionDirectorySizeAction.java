package emu;

import java.io.IOException;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class FileSystemFileConnectionDirectorySizeAction implements PrivilegedExceptionAction {
   public final FileSystemFileConnection connection;
   public final boolean includeSubDirs;

   @Override
   public final Object run() throws IOException {
      if (!FileSystemFileConnection.getFile(this.connection).isDirectory()) {
         throw new IOException("Not a directory " + FileSystemFileConnection.getFile(this.connection).getAbsolutePath());
      } else {
         return new Long(FileSystemFileConnection.callDirectorySize(FileSystemFileConnection.getFile(this.connection), this.includeSubDirs));
      }
   }

   public FileSystemFileConnectionDirectorySizeAction(FileSystemFileConnection fileConnection, boolean includeSubDirectories) {
      this.connection = fileConnection;
      this.includeSubDirs = includeSubDirectories;
   }
}
