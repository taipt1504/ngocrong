package javax.microedition.rms;

public interface RecordEnumeration {
   int numRecords();

   void destroy();

   void keepUpdated(boolean enable);

   byte[] previousRecord() throws RecordStoreNotOpenException, InvalidRecordIDException;

   void rebuild();

   boolean isKeptUpdated();

   boolean hasPreviousElement();

   int previousRecordId() throws InvalidRecordIDException;

   int nextRecordId() throws InvalidRecordIDException;

   byte[] nextRecord() throws RecordStoreNotOpenException, InvalidRecordIDException;

   void reset();

   boolean hasNextElement();
}
