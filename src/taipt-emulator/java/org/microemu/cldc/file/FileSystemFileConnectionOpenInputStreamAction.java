package org.microemu.cldc.file;

import java.io.FileNotFoundException;
import java.security.PrivilegedExceptionAction;

public final class FileSystemFileConnectionOpenInputStreamAction implements PrivilegedExceptionAction {
   public final FileSystemFileConnection connection;

   public static FileSystemFileConnection getConnection(FileSystemFileConnectionOpenInputStreamAction action) {
      return action.connection;
   }

   public FileSystemFileConnectionOpenInputStreamAction(FileSystemFileConnection fileConnection) {
      this.connection = fileConnection;
   }

   @Override
   public final Object run() throws FileNotFoundException {
      return new FileSystemFileConnectionInputStream(this, FileSystemFileConnection.getFile(this.connection));
   }
}
