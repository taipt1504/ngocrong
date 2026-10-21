package emu;

import java.io.IOException;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/bq.class */
public final class bq implements PrivilegedExceptionAction {
    public final /* synthetic */ FileSystemFileConnection a;
    private static short[] fD = new short[23];

    @Override // java.security.PrivilegedExceptionAction
    public final Object run() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (FileSystemFileConnection.d(this.a).mkdir()) {
            return null;
        }
        throw new IOException(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688177, ((cK968.K[4] + 520) ^ 94) - 903645307) + FileSystemFileConnection.d(this.a).getAbsolutePath());
    }

    public bq(FileSystemFileConnection lllIIIlIllIlIll) {
        this.a = lllIIIlIllIlIll;
    }

    static {
        mS_i0(fD);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 26155;
        sArr[1] = -2976;
        sArr[2] = -21029;
        sArr[3] = -24474;
        sArr[4] = 7269;
        sArr[5] = -18361;
        sArr[6] = -14784;
        sArr[7] = 2707;
        sArr[8] = -10639;
        sArr[9] = 28900;
        sArr[10] = -1068;
        sArr[11] = -19813;
        sArr[12] = -16339;
        sArr[13] = -26074;
        sArr[14] = 4493;
        sArr[15] = 3965;
        sArr[16] = -10694;
        sArr[17] = 25680;
        sArr[18] = -533;
        sArr[19] = 24660;
        sArr[20] = -21419;
        sArr[21] = -4011;
        sArr[22] = 24111;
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
