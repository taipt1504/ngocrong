package javax.microedition.rms;

import java.io.IOException;
import org.microemu.MIDletBridge;

public class RecordStore {
   public static final int AUTHMODE_PRIVATE = 0;
   public static final int AUTHMODE_ANY = 1;

   public long getLastModified() throws RecordStoreNotOpenException {
      return -1L;
   }

   public int getNextRecordID() throws RecordStoreNotOpenException {
      return -1;
   }

   public void deleteRecord(int recordId) throws IOException, RecordStoreException {
   }

   public int addRecord(byte[] data, int offset, int numBytes) throws IOException, RecordStoreException {
      return -1;
   }

   public static String[] listRecordStores() {
      return MIDletBridge.getRecordStoreManager().listRecordStores();
   }

   public int getRecord(int recordId, byte[] buffer, int offset) throws InvalidRecordIDException, RecordStoreNotOpenException {
      return -1;
   }

   public RecordEnumeration enumerateRecords(RecordFilter filter, RecordComparator comparator, boolean keepUpdated) throws RecordStoreNotOpenException {
      return null;
   }

   public static RecordStore openRecordStore(String recordStoreName, boolean createIfNecessary) throws IOException, RecordStoreException {
      return MIDletBridge.getRecordStoreManager().openRecordStore(recordStoreName, createIfNecessary);
   }

   public void setMode(int authmode, boolean writable) {
   }

   public void removeRecordListener(RecordListener listener) {
   }

   public int getSizeAvailable() throws RecordStoreNotOpenException, InvalidRecordIDException {
      return -1;
   }

   public static RecordStore openRecordStore(String recordStoreName, boolean createIfNecessary, int authmode, boolean writable) throws RecordStoreException, IOException {
      return openRecordStore(recordStoreName, createIfNecessary);
   }

   public int getSize() throws RecordStoreNotOpenException {
      return -1;
   }

   public int getVersion() throws RecordStoreNotOpenException {
      return -1;
   }

   public byte[] getRecord(int recordId) throws RecordStoreNotOpenException, InvalidRecordIDException {
      return null;
   }

   public int getRecordSize(int recordId) throws RecordStoreNotOpenException, InvalidRecordIDException {
      return -1;
   }

   public static RecordStore openRecordStore(String recordStoreName, String vendorName, String suiteName) throws IOException, RecordStoreException {
      return openRecordStore(recordStoreName, false);
   }

   public int getNumRecords() throws RecordStoreNotOpenException {
      return -1;
   }

   public static void deleteRecordStore(String recordStoreName) throws RecordStoreException {
      MIDletBridge.getRecordStoreManager().deleteRecordStore(recordStoreName);
   }

   public String getName() throws RecordStoreNotOpenException {
      return null;
   }

   public void addRecordListener(RecordListener listener) {
   }

   public void setRecord(int recordId, byte[] newData, int offset, int numBytes) throws RecordStoreException, IOException {
   }

   public void closeRecordStore() throws RecordStoreNotOpenException {
   }
}
