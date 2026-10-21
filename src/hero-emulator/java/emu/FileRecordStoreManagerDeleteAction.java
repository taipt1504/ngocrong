package emu;

import java.io.File;
import java.security.PrivilegedExceptionAction;
import org.microemu.app.util.FileRecordStoreManager;

public final class FileRecordStoreManagerDeleteAction implements PrivilegedExceptionAction {
   public final FileRecordStoreManager manager;
   public final File file;
   public final String recordStoreName;

   @Override
   public final Object run() {
      this.file.delete();
      this.manager.fireRecordStoreListener(10, this.recordStoreName);
      return null;
   }

   public FileRecordStoreManagerDeleteAction(FileRecordStoreManager storeManager, File storeFile, String storeName) {
      this.manager = storeManager;
      this.file = storeFile;
      this.recordStoreName = storeName;
   }
}
