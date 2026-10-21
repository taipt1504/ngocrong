package emu;

import org.microemu.cldc.file.FileSystemFileConnection;

public final class FileSystemFileConnectionIsHiddenAction extends FileSystemFileConnectionBooleanAction {
   public final FileSystemFileConnection connection;

   @Override
   public final boolean getBoolean() {
      return FileSystemFileConnection.getFile(this.connection).isHidden();
   }

   public FileSystemFileConnectionIsHiddenAction(FileSystemFileConnection fileConnection) {
      super(fileConnection, (byte)0);
      this.connection = fileConnection;
   }
}
