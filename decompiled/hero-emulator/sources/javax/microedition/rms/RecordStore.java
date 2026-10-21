package javax.microedition.rms;

import emu.cK968;
import java.io.IOException;
import org.microemu.MIDletBridge;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/rms/RecordStore.class */
public class RecordStore {
    public static final /* synthetic */ int AUTHMODE_PRIVATE = 0;
    public static final /* synthetic */ int AUTHMODE_ANY = 1;

    public long getLastModified() throws RecordStoreNotOpenException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return -1L;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getNextRecordID() throws RecordStoreNotOpenException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947336;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void deleteRecord(int i) throws RecordStoreException, IOException {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public int addRecord(byte[] bArr, int i, int i2) throws RecordStoreException, IOException {
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947336;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static String[] listRecordStores() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return MIDletBridge.getRecordStoreManager().listRecordStores();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getRecord(int i, byte[] bArr, int i2) throws RecordStoreNotOpenException, InvalidRecordIDException {
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947336;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public RecordEnumeration enumerateRecords(RecordFilter recordFilter, RecordComparator recordComparator, boolean z) throws RecordStoreNotOpenException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return null;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static RecordStore openRecordStore(String lIIlIlllIIIIIll, boolean lIIlIlllIIIIIlI) throws RecordStoreException, IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return MIDletBridge.getRecordStoreManager().openRecordStore(lIIlIlllIIIIIll, lIIlIlllIIIIIlI);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setMode(int i, boolean z) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public void removeRecordListener(RecordListener recordListener) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public int getSizeAvailable() throws RecordStoreNotOpenException, InvalidRecordIDException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947336;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static RecordStore openRecordStore(String lIIlIllIlllllIl, boolean lIIlIllIlllllII, int i, boolean z) throws RecordStoreException, IOException {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) == 0) {
            return openRecordStore(lIIlIllIlllllIl, lIIlIllIlllllII);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getSize() throws RecordStoreNotOpenException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947336;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getVersion() throws RecordStoreNotOpenException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947336;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public byte[] getRecord(int i) throws RecordStoreNotOpenException, InvalidRecordIDException {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) == 0) {
            return null;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getRecordSize(int i) throws RecordStoreNotOpenException, InvalidRecordIDException {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947336;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    public static RecordStore openRecordStore(String lIIlIllIlllIllI, String str, String str2) throws RecordStoreException, IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return openRecordStore(lIIlIllIlllIllI, ((cK968.K[11] + 249) ^ 885) - 790947335);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getNumRecords() throws RecordStoreNotOpenException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947336;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static void deleteRecordStore(String lIIlIlllIIIIlll) throws RecordStoreException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            MIDletBridge.getRecordStoreManager().deleteRecordStore(lIIlIlllIIIIlll);
        }
    }

    public String getName() throws RecordStoreNotOpenException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return null;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void addRecordListener(RecordListener recordListener) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public void setRecord(int i, byte[] bArr, int i2, int i3) throws RecordStoreException, IOException {
        int i4 = cK968.K[0];
        if (((i4 * (i4 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public void closeRecordStore() throws RecordStoreNotOpenException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }
}
