package emu;

import java.io.File;
import java.io.IOException;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/bw.class */
public final class bw implements PrivilegedExceptionAction {
    public final /* synthetic */ FileSystemFileConnection b;
    public final /* synthetic */ String a;
    private static short[] fD = new short[21];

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
        File file = new File(FileSystemFileConnection.d(this.b).getParentFile(), this.a);
        if (FileSystemFileConnection.d(this.b).renameTo(file)) {
            return null;
        }
        throw new IOException(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688183, ((cK968.K[4] + 520) ^ 94) - 903645165) + FileSystemFileConnection.d(this.b).getAbsolutePath() + mS(cK968.K[14] - 586648923, cK968.K[5] - 1168746787, cK968.K[4] - 903644581) + file.getAbsolutePath());
    }

    public bw(FileSystemFileConnection lIIIlllIIllIllI, String lIIIlllIIllIlIl) {
        this.b = lIIIlllIIllIllI;
        this.a = lIIIlllIIllIlIl;
    }

    static {
        mS_i0(fD);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 26156;
        sArr[1] = 15459;
        sArr[2] = 17908;
        sArr[3] = 6215;
        sArr[4] = -21407;
        sArr[5] = -8103;
        sArr[6] = 20026;
        sArr[7] = -21865;
        sArr[8] = 13941;
        sArr[9] = -14114;
        sArr[10] = 23512;
        sArr[11] = 8863;
        sArr[12] = 16427;
        sArr[13] = 16938;
        sArr[14] = -24191;
        sArr[15] = 10113;
        sArr[16] = 20028;
        sArr[17] = 21577;
        sArr[18] = -6682;
        sArr[19] = -30660;
        sArr[20] = -15279;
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
