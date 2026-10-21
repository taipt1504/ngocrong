package emu;

import org.microemu.cldc.file.FileSystemFileConnection;

public final class FileSystemFileConnectionExistsAction extends FileSystemFileConnectionBooleanAction {
   public final FileSystemFileConnection connection;

   @Override
   public final boolean getBoolean() {
      return FileSystemFileConnection.getFile(this.connection).exists();
   }

   public FileSystemFileConnectionExistsAction(FileSystemFileConnection fileConnection) {
      super(fileConnection, (byte)0);
      this.connection = fileConnection;
   }
}
