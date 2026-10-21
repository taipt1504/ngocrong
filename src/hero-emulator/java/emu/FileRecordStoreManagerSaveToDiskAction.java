package emu;

import java.io.File;
import java.security.PrivilegedExceptionAction;
import javax.microedition.rms.RecordStoreException;
import org.microemu.app.util.FileRecordStoreManager;
import org.microemu.util.RecordStoreImpl;

public final class FileRecordStoreManagerSaveToDiskAction implements PrivilegedExceptionAction {
   public final FileRecordStoreManager manager;
   public final File file;
   public final RecordStoreImpl recordStore;

   @Override
   public final Object run() throws RecordStoreException {
      FileRecordStoreManager.callGetParentFile(this.manager, this.file, this.recordStore);
      return null;
   }

   public FileRecordStoreManagerSaveToDiskAction(FileRecordStoreManager storeManager, File storeFile, RecordStoreImpl store) {
      this.manager = storeManager;
      this.file = storeFile;
      this.recordStore = store;
   }
}
