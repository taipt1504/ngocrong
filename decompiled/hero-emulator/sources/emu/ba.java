package emu;

import java.io.File;
import java.io.FilenameFilter;
import org.microemu.app.util.FileRecordStoreManager;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/ba.class */
public final class ba implements FilenameFilter {
    private static short[] fD = new short[3];

    public ba(FileRecordStoreManager lIIllIlIllIIIll) {
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String lIIllIlIlIllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIllIlIlIllllI.endsWith(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688165, ((cK968.K[4] + 520) ^ 94) - 903645431));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    static {
        mS_i0(fD);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 28196;
        sArr[1] = 3180;
        sArr[2] = 26087;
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
