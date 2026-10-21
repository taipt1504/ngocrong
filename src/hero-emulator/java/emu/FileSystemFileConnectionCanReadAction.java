package emu;

import org.microemu.cldc.file.FileSystemFileConnection;

public final class FileSystemFileConnectionCanReadAction extends FileSystemFileConnectionBooleanAction {
   public final FileSystemFileConnection connection;

   public FileSystemFileConnectionCanReadAction(FileSystemFileConnection fileConnection) {
      super(fileConnection, (byte)0);
      this.connection = fileConnection;
   }

   @Override
   public final boolean getBoolean() {
      return FileSystemFileConnection.getFile(this.connection).canRead();
   }
}
