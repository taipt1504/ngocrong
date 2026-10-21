package emu;

import java.security.PrivilegedAction;
import org.microemu.cldc.file.FileSystemFileConnection;

public abstract class FileSystemFileConnectionBooleanAction implements PrivilegedAction {
   @Override
   public Object run() {
      return new Boolean(this.getBoolean());
   }

   public abstract boolean getBoolean();

   public FileSystemFileConnectionBooleanAction(FileSystemFileConnection fileConnection) {
   }

   public FileSystemFileConnectionBooleanAction(FileSystemFileConnection fileConnection, byte ignored) {
      this(fileConnection);
   }
}
