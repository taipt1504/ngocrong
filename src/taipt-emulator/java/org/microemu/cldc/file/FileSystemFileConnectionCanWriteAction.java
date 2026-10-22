package org.microemu.cldc.file;

public final class FileSystemFileConnectionCanWriteAction extends FileSystemFileConnectionBooleanAction {
   public final FileSystemFileConnection connection;

   public FileSystemFileConnectionCanWriteAction(FileSystemFileConnection fileConnection) {
      super(fileConnection, (byte)0);
      this.connection = fileConnection;
   }

   @Override
   public final boolean getBoolean() {
      return FileSystemFileConnection.getFile(this.connection).canWrite();
   }
}
