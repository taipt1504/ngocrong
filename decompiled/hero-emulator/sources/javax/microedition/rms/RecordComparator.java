package javax.microedition.rms;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/rms/RecordComparator.class */
public interface RecordComparator {
    public static final /* synthetic */ int PRECEDES = -1;
    public static final /* synthetic */ int EQUIVALENT = 0;
    public static final /* synthetic */ int FOLLOWS = 1;

    int compare(byte[] bArr, byte[] bArr2);
}
