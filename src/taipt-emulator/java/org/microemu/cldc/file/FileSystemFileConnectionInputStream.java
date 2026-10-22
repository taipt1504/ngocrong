package org.microemu.cldc.file;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public final class FileSystemFileConnectionInputStream extends FileInputStream {
   public final FileSystemFileConnectionOpenInputStreamAction openAction;

   public FileSystemFileConnectionInputStream(FileSystemFileConnectionOpenInputStreamAction action, File file) throws FileNotFoundException {
      super(file);
      this.openAction = action;
   }

   @Override
   public final void close() throws IOException {
      FileSystemFileConnection.setOpendInputStream(FileSystemFileConnectionOpenInputStreamAction.getConnection(this.openAction), (InputStream)null);
      super.close();
   }
}
