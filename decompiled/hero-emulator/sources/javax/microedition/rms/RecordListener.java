package javax.microedition.rms;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/rms/RecordListener.class */
public interface RecordListener {
    void recordDeleted(RecordStore recordStore, int i);

    void recordAdded(RecordStore recordStore, int i);

    void recordChanged(RecordStore recordStore, int i);
}
