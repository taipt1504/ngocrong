package org.microemu.cldc.file;

import java.io.IOException;
import java.security.PrivilegedExceptionAction;

public final class FileSystemFileConnectionDeleteAction implements PrivilegedExceptionAction {
   public final FileSystemFileConnection connection;

   public FileSystemFileConnectionDeleteAction(FileSystemFileConnection fileConnection) {
      this.connection = fileConnection;
   }

   @Override
   public final Object run() throws IOException {
      if (!FileSystemFileConnection.getFile(this.connection).delete()) {
         throw new IOException("Unable to delete " + FileSystemFileConnection.getFile(this.connection).getAbsolutePath());
      } else {
         return null;
      }
   }
}
