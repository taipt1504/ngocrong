package emu;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class FileSystemFileConnectionTruncateAction implements PrivilegedExceptionAction {
   public final FileSystemFileConnection connection;
   public final long length;

   @Override
   public final Object run() throws IOException {
      RandomAccessFile randomaccessfile = new RandomAccessFile(FileSystemFileConnection.getFile(this.connection), "rw");

      try {
         randomaccessfile.setLength(this.length);
      } finally {
         randomaccessfile.close();
      }

      return null;
   }

   public FileSystemFileConnectionTruncateAction(FileSystemFileConnection fileConnection, long byteOffset) {
      this.connection = fileConnection;
      this.length = byteOffset;
   }
}
