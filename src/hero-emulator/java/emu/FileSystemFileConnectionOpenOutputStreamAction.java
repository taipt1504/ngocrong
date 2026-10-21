package emu;

import java.io.FileNotFoundException;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class FileSystemFileConnectionOpenOutputStreamAction implements PrivilegedExceptionAction {
   public final FileSystemFileConnection connection;
   public final boolean append;

   public static FileSystemFileConnection getConnection(FileSystemFileConnectionOpenOutputStreamAction action) {
      return action.connection;
   }

   public FileSystemFileConnectionOpenOutputStreamAction(FileSystemFileConnection fileConnection, boolean appendMode) {
      this.connection = fileConnection;
      this.append = appendMode;
   }

   @Override
   public final Object run() throws FileNotFoundException {
      return new FileSystemFileConnectionOutputStream(this, FileSystemFileConnection.getFile(this.connection), this.append);
   }
}
