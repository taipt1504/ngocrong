package org.microemu.cldc.file;

import java.security.PrivilegedAction;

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
