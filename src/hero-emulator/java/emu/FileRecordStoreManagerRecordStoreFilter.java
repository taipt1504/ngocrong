package emu;

import java.io.File;
import java.io.FilenameFilter;
import org.microemu.app.util.FileRecordStoreManager;

public final class FileRecordStoreManagerRecordStoreFilter implements FilenameFilter {
   public FileRecordStoreManagerRecordStoreFilter(FileRecordStoreManager manager) {
   }

   @Override
   public final boolean accept(File dir, String name) {
      return name.endsWith(".rs");
   }
}
