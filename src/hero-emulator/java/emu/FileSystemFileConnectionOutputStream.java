package emu;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.microemu.cldc.file.FileSystemFileConnection;

public final class FileSystemFileConnectionOutputStream extends FileOutputStream {
   public final FileSystemFileConnectionOpenOutputStreamAction openAction;

   public FileSystemFileConnectionOutputStream(FileSystemFileConnectionOpenOutputStreamAction action, File file, boolean append) throws FileNotFoundException {
      super(file, append);
      this.openAction = action;
   }

   @Override
   public final void close() throws IOException {
      FileSystemFileConnection.setOpendOutputStream(FileSystemFileConnectionOpenOutputStreamAction.getConnection(this.openAction), (OutputStream)null);
      super.close();
   }
}
