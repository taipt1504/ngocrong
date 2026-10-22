package org.microemu.app.util;

import java.security.PrivilegedExceptionAction;

public final class FileRecordStoreManagerListStoresAction implements PrivilegedExceptionAction {
   public final FileRecordStoreManager manager;

   public FileRecordStoreManagerListStoresAction(FileRecordStoreManager recordStoreManager) {
      this.manager = recordStoreManager;
   }

   @Override
   public final Object run() {
      return this.manager.getSuiteFolder().list(FileRecordStoreManager.getFilter(this.manager));
   }
}
