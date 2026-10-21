package emu;

import java.io.IOException;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class FileSystemFileConnectionListAction implements PrivilegedExceptionAction {
   public final FileSystemFileConnection connection;
   public final String filter;
   public final boolean includeHidden;

   public FileSystemFileConnectionListAction(FileSystemFileConnection fileConnection, String nameFilter, boolean showHidden) {
      this.connection = fileConnection;
      this.filter = nameFilter;
      this.includeHidden = showHidden;
   }

   @Override
   public final Object run() throws IOException {
      return FileSystemFileConnection.listPrivileged(this.connection, this.filter, this.includeHidden);
   }
}
