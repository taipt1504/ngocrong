package org.microemu.app.util;

import java.io.File;
import java.io.FilenameFilter;

public final class FileRecordStoreManagerRecordStoreFilter implements FilenameFilter {
   public FileRecordStoreManagerRecordStoreFilter(FileRecordStoreManager manager) {
   }

   @Override
   public final boolean accept(File dir, String name) {
      return name.endsWith(".rs");
   }
}
