package emu;

import java.io.IOException;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_bD.class */
public final class class_bD implements PrivilegedExceptionAction {
    public final /* synthetic */ FileSystemFileConnection a;
    private static short[] fD = new short[21];

    public class_bD(FileSystemFileConnection llIlIIlIlIlIlIl) {
        this.a = llIlIIlIlIlIlIl;
    }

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
        if (FileSystemFileConnection.d(this.a).createNewFile()) {
            return null;
        }
        throw new IOException(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688179, ((cK968.K[4] + 520) ^ 94) - 903645345) + FileSystemFileConnection.d(this.a).getAbsolutePath());
    }

    static {
        mS_i0(fD);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -25046;
        sArr[1] = 25693;
        sArr[2] = 19930;
        sArr[3] = 16481;
        sArr[4] = 27750;
        sArr[5] = 24648;
        sArr[6] = -29119;
        sArr[7] = 14978;
        sArr[8] = -31120;
        sArr[9] = 8417;
        sArr[10] = 3029;
        sArr[11] = 8858;
        sArr[12] = -4052;
        sArr[13] = -15833;
        sArr[14] = -22132;
        sArr[15] = -6264;
        sArr[16] = -18892;
        sArr[17] = 3150;
        sArr[18] = 13805;
        sArr[19] = -6064;
        sArr[20] = -5031;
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
