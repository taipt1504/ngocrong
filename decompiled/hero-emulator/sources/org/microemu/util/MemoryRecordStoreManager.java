package org.microemu.util;

import emu.cK968;
import java.util.Enumeration;
import java.util.Hashtable;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;
import javax.microedition.rms.RecordStoreNotFoundException;
import org.microemu.MicroEmulator;
import org.microemu.RecordStoreManager;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/util/MemoryRecordStoreManager.class */
public class MemoryRecordStoreManager implements RecordStoreManager {
    private static short[] fD = new short[19];
    public /* synthetic */ Hashtable a = new Hashtable();
    public /* synthetic */ ExtendedRecordListener b = null;

    public void init() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            deleteStores();
        }
    }

    @Override // org.microemu.RecordStoreManager
    public void init(MicroEmulator microEmulator) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    static {
        mS_i0(fD);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [boolean, int] */
    @Override // org.microemu.RecordStoreManager
    public RecordStore openRecordStore(String lIlllIIllIllII, boolean lIlllIIllIlIll) throws RecordStoreNotFoundException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        RecordStoreImpl recordStoreImpl = (RecordStoreImpl) this.a.get(lIlllIIllIllII);
        RecordStoreImpl lIlllIIllIlIlI = recordStoreImpl;
        if (recordStoreImpl == null) {
            if (!lIlllIIllIlIll) {
                throw new RecordStoreNotFoundException(lIlllIIllIllII);
            }
            lIlllIIllIlIlI = new RecordStoreImpl(this, lIlllIIllIllII);
            this.a.put(lIlllIIllIllII, lIlllIIllIlIlI);
        }
        lIlllIIllIlIlI.setOpen(((cK968.K[11] + 249) ^ 885) - 790947334);
        if (this.b != null) {
            lIlllIIllIlIlI.addRecordListener(this.b);
        }
        fireRecordStoreListener(cK968.K[4] ^ 903688174, lIlllIIllIllII);
        return lIlllIIllIlIlI;
    }

    @Override // org.microemu.RecordStoreManager
    public void deleteRecordStore(String lIlllIIlllIllI) throws RecordStoreException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        RecordStoreImpl lIlllIIlllIlIl = (RecordStoreImpl) this.a.get(lIlllIIlllIllI);
        if (lIlllIIlllIlIl == null) {
            throw new RecordStoreNotFoundException(lIlllIIlllIllI);
        }
        if (lIlllIIlllIlIl.isOpen()) {
            throw new RecordStoreException();
        }
        this.a.remove(lIlllIIlllIllI);
        fireRecordStoreListener(((cK968.K[11] + 249) ^ 885) - 790947325, lIlllIIlllIllI);
    }

    @Override // org.microemu.RecordStoreManager
    public void deleteStores() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.a != null) {
            this.a.clear();
        }
    }

    @Override // org.microemu.RecordStoreManager
    public void setRecordListener(ExtendedRecordListener lIlllIIlIIllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.b = lIlllIIlIIllII;
        }
    }

    @Override // org.microemu.RecordStoreManager
    public void saveChanges(RecordStoreImpl recordStoreImpl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    @Override // org.microemu.RecordStoreManager
    public void fireRecordStoreListener(int lIlllIIlIIIlIl, String lIlllIIlIIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.b != null) {
            this.b.recordStoreEvent(lIlllIIlIIIlIl, System.currentTimeMillis(), lIlllIIlIIIlII);
        }
    }

    @Override // org.microemu.RecordStoreManager
    public String[] listRecordStores() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        String[] lIlllIIlIlllll = null;
        int lIlllIIlIllllI = ((cK968.K[11] + 249) ^ 885) - 790947335;
        Enumeration lIlllIIllIIIIl = this.a.keys();
        while (lIlllIIllIIIIl.hasMoreElements()) {
            if (lIlllIIlIlllll == null) {
                lIlllIIlIlllll = new String[this.a.size()];
            }
            lIlllIIlIlllll[lIlllIIlIllllI] = (String) lIlllIIllIIIIl.nextElement();
            lIlllIIlIllllI++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return lIlllIIlIlllll;
    }

    @Override // org.microemu.RecordStoreManager
    public int getSizeAvailable(RecordStoreImpl recordStoreImpl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return (int) Runtime.getRuntime().freeMemory();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.RecordStoreManager
    public String getName() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688181, ((cK968.K[4] + 520) ^ 94) - 903645127);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -2515;
        sArr[1] = 13398;
        sArr[2] = 5621;
        sArr[3] = 16458;
        sArr[4] = -29597;
        sArr[5] = -12193;
        sArr[6] = -16840;
        sArr[7] = 27289;
        sArr[8] = -18825;
        sArr[9] = 234;
        sArr[10] = -31797;
        sArr[11] = -21856;
        sArr[12] = 16424;
        sArr[13] = 6699;
        sArr[14] = 8578;
        sArr[15] = -8318;
        sArr[16] = 26173;
        sArr[17] = 3155;
        sArr[18] = -10748;
    }

    private static String mS(int i, int i2, int i3) {
        char[] cArr = new char[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = (cK968.K[(i + i4) & 15] ^ (i3 + (i4 * 31))) & 65535;
            int i6 = (fD[i + i4] - ((i4 & 7) * 13)) & 65535;
            cArr[i4] = (char) ((((i6 << 5) | (i6 >>> 11)) & 65535) ^ i5);
        }
        return new String(cArr);
    }
}
