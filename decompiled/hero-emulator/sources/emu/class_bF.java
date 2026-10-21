package emu;

import java.io.IOException;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_bF.class */
public final class class_bF implements PrivilegedExceptionAction {
    public final /* synthetic */ FileSystemFileConnection b;
    public final /* synthetic */ boolean a;
    private static short[] fD = new short[16];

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
        if (FileSystemFileConnection.d(this.b).isDirectory()) {
            return new Long(FileSystemFileConnection.a(FileSystemFileConnection.d(this.b), this.a));
        }
        throw new IOException(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688182, ((cK968.K[4] + 520) ^ 94) - 903645184) + FileSystemFileConnection.d(this.b).getAbsolutePath());
    }

    public class_bF(FileSystemFileConnection llllllllllIlIIl, boolean llllllllllIlIII) {
        this.b = llllllllllIlIIl;
        this.a = llllllllllIlIII;
    }

    static {
        mS_i0(fD);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 9775;
        sArr[1] = 23652;
        sArr[2] = -27169;
        sArr[3] = 24650;
        sArr[4] = 23649;
        sArr[5] = 24667;
        sArr[6] = -10692;
        sArr[7] = -5481;
        sArr[8] = 18037;
        sArr[9] = 2272;
        sArr[10] = 11224;
        sArr[11] = 17055;
        sArr[12] = -20437;
        sArr[13] = 29226;
        sArr[14] = -18047;
        sArr[15] = -22657;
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
