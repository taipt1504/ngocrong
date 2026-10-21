package javax.microedition.rms;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/rms/RecordEnumeration.class */
public interface RecordEnumeration {
    int numRecords();

    void destroy();

    void keepUpdated(boolean z);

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
