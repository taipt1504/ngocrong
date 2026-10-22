package org.microemu.util;

import java.util.Enumeration;
import java.util.Hashtable;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.RecordStoreNotFoundException;
import org.microemu.MicroEmulator;
import org.microemu.RecordStoreManager;

public class MemoryRecordStoreManager implements RecordStoreManager {
   public Hashtable recordStores = new Hashtable();
   public ExtendedRecordListener recordListener = null;

   public void init() {
      this.deleteStores();
   }

   @Override
   public void init(MicroEmulator emulator) {
   }

   @Override
   public RecordStore openRecordStore(String recordStoreName, boolean createIfNecessary) throws RecordStoreNotFoundException {
      RecordStoreImpl recordstoreimpl;
      if ((recordstoreimpl = (RecordStoreImpl)this.recordStores.get(recordStoreName)) == null) {
         if (!createIfNecessary) {
            throw new RecordStoreNotFoundException(recordStoreName);
         }

         recordstoreimpl = new RecordStoreImpl(this, recordStoreName);
         this.recordStores.put(recordStoreName, recordstoreimpl);
      }

      recordstoreimpl.setOpen(true);
      if (this.recordListener != null) {
         recordstoreimpl.addRecordListener(this.recordListener);
      }

      this.fireRecordStoreListener(8, recordStoreName);
      return recordstoreimpl;
   }

   @Override
   public void deleteRecordStore(String recordStoreName) throws RecordStoreException {
      RecordStoreImpl recordstoreimpl;
      if ((recordstoreimpl = (RecordStoreImpl)this.recordStores.get(recordStoreName)) == null) {
         throw new RecordStoreNotFoundException(recordStoreName);
      }

      if (recordstoreimpl.isOpen()) {
         throw new RecordStoreException();
      }

      this.recordStores.remove(recordStoreName);
      this.fireRecordStoreListener(10, recordStoreName);
   }

   @Override
   public void deleteStores() {
      if (this.recordStores != null) {
         this.recordStores.clear();
      }
   }

   @Override
   public void setRecordListener(ExtendedRecordListener listener) {
      this.recordListener = listener;
   }

   @Override
   public void saveChanges(RecordStoreImpl recordStoreImpl) {
   }

   @Override
   public void fireRecordStoreListener(int type, String recordStoreName) {
      if (this.recordListener != null) {
         this.recordListener.recordStoreEvent(type, System.currentTimeMillis(), recordStoreName);
      }
   }

   @Override
   public String[] listRecordStores() {
      String[] astring = null;
      int i = 0;

      for (Enumeration enumeration = this.recordStores.keys(); enumeration.hasMoreElements(); i++) {
         if (astring == null) {
            astring = new String[this.recordStores.size()];
         }

         astring[i] = (String)enumeration.nextElement();
      }

      return astring;
   }

   @Override
   public int getSizeAvailable(RecordStoreImpl recordStoreImpl) {
      return (int)Runtime.getRuntime().freeMemory();
   }

   @Override
   public String getName() {
      return "Memory record store";
   }
}
