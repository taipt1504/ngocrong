package org.microemu.util;

import javax.microedition.rms.RecordListener;
import javax.microedition.rms.RecordStore;

public interface ExtendedRecordListener extends RecordListener {
   int RECORDSTORE_CLOSE = 9;
   int RECORDSTORE_OPEN = 8;
   int RECORD_READ = 2;
   int RECORD_CHANGE = 3;
   int RECORD_DELETE = 4;
   int RECORD_ADD = 1;
   int RECORDSTORE_DELETE = 10;

   void recordStoreEvent(int type, long timestamp, String recordStoreName);

   void recordEvent(int type, long timestamp, RecordStore recordStore, int recordId);
}
