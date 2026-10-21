package org.microemu;

import java.io.IOException;
import javax.microedition.rms.InvalidRecordIDException;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.RecordStoreNotOpenException;
import org.microemu.util.ExtendedRecordListener;
import org.microemu.util.RecordStoreImpl;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/RecordStoreManager.class */
public interface RecordStoreManager {
    RecordStore openRecordStore(String str, boolean z) throws RecordStoreException, IOException;

    String getName();

    void fireRecordStoreListener(int i, String str);

    void deleteRecordStore(String str) throws RecordStoreException;

    int getSizeAvailable(RecordStoreImpl recordStoreImpl) throws RecordStoreNotOpenException, InvalidRecordIDException;

    void deleteStores();

    void init(MicroEmulator microEmulator);

    void saveChanges(RecordStoreImpl recordStoreImpl) throws RecordStoreException, IOException;

    void setRecordListener(ExtendedRecordListener extendedRecordListener);

    String[] listRecordStores();
}
