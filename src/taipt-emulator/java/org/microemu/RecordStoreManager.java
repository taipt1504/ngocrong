package org.microemu;

import java.io.IOException;
import javax.microedition.rms.InvalidRecordIDException;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.RecordStoreNotOpenException;
import org.microemu.util.ExtendedRecordListener;
import org.microemu.util.RecordStoreImpl;

public interface RecordStoreManager {
   RecordStore openRecordStore(String recordStoreName, boolean createIfNecessary) throws RecordStoreException, IOException;

   String getName();

   void fireRecordStoreListener(int type, String recordStoreName);

   void deleteRecordStore(String recordStoreName) throws RecordStoreException;

   int getSizeAvailable(RecordStoreImpl recordStoreImpl) throws RecordStoreNotOpenException, InvalidRecordIDException;

   void deleteStores();

   void init(MicroEmulator microEmulator);

   void saveChanges(RecordStoreImpl recordStoreImpl) throws RecordStoreException, IOException;

   void setRecordListener(ExtendedRecordListener listener);

   String[] listRecordStores();
}
