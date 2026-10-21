package emu;

import java.io.File;
import java.io.FileNotFoundException;
import java.security.PrivilegedExceptionAction;
import org.microemu.app.util.FileRecordStoreManager;

public final class FileRecordStoreManagerLoadFromDiskAction implements PrivilegedExceptionAction {
   public final FileRecordStoreManager manager;
   public final File file;

   @Override
   public final Object run() throws FileNotFoundException {
      return FileRecordStoreManager.callB(this.manager, this.file);
   }

   public FileRecordStoreManagerLoadFromDiskAction(FileRecordStoreManager storeManager, File storeFile) {
      this.manager = storeManager;
      this.file = storeFile;
   }
}
