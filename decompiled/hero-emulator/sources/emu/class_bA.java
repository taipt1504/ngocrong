package emu;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_bA.class */
public final class class_bA implements PrivilegedExceptionAction {
    public final /* synthetic */ FileSystemFileConnection b;
    public final /* synthetic */ long a;
    private static short[] fD = new short[2];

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
        RandomAccessFile randomAccessFile = new RandomAccessFile(FileSystemFileConnection.d(this.b), mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688164, ((cK968.K[4] + 520) ^ 94) - 903645450));
        try {
            randomAccessFile.setLength(this.a);
            randomAccessFile.close();
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return null;
        } catch (Throwable th) {
            randomAccessFile.close();
            throw th;
        }
    }

    public class_bA(FileSystemFileConnection llllIlIIIIIlIIl, long llllIlIIIIIIlll) {
        this.b = llllIlIIIIIlIIl;
        this.a = llllIlIIIIIIlll;
    }

    static {
        mS_i0(fD);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 30246;
        sArr[1] = -13204;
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
