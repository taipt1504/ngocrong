package org.microemu.cldc.file;

import emu.cK968;
import emu.class_bK;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.util.Enumeration;
import javax.microedition.io.file.FileSystemListener;
import org.microemu.microedition.Implementation;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/cldc/file/FileSystemRegistryImpl.class */
public class FileSystemRegistryImpl implements Implementation, FileSystemRegistryDelegate {
    public /* synthetic */ String c;
    public /* synthetic */ AccessControlContext a;
    public /* synthetic */ String b;
    private static short[] fD = new short[36];

    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    @Override // org.microemu.cldc.file.FileSystemRegistryDelegate
    public boolean removeFileSystemListener(FileSystemListener fileSystemListener) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static String a(FileSystemRegistryImpl llllIIIlIIlIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llllIIIlIIlIlI.b;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    @Override // org.microemu.cldc.file.FileSystemRegistryDelegate
    public boolean addFileSystemListener(FileSystemListener fileSystemListener) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public FileSystemRegistryImpl(String llllIIIlIlIlll, String llllIIIlIlIllI) {
        this();
        this.b = llllIIIlIlIlll;
        this.c = llllIIIlIlIllI;
    }

    public static String b(FileSystemRegistryImpl llllIIIlIIIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llllIIIlIIIlll.c;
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

    @Override // org.microemu.cldc.file.FileSystemRegistryDelegate
    public Enumeration listRoots() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        switch (Connection.a()) {
            case 0:
                return (Enumeration) AccessController.doPrivileged(new class_bK(this), this.a);
            default:
                throw new RuntimeException(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688130, ((cK968.K[4] + 520) ^ 94) - 903645060));
        }
    }

    public FileSystemRegistryImpl() {
        this.a = AccessController.getContext();
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -461;
        sArr[1] = 29784;
        sArr[2] = -23053;
        sArr[3] = 18508;
        sArr[4] = 5213;
        sArr[5] = 18525;
        sArr[6] = -18888;
        sArr[7] = -15731;
        sArr[8] = -20871;
        sArr[9] = 30956;
        sArr[10] = 25548;
        sArr[11] = -19805;
        sArr[12] = -8153;
        sArr[13] = 6703;
        sArr[14] = 12676;
        sArr[15] = 3968;
        sArr[16] = 19971;
        sArr[17] = -2939;
        sArr[18] = 13827;
        sArr[19] = 2105;
        sArr[20] = 29772;
        sArr[21] = -22416;
        sArr[22] = 5671;
        sArr[23] = 23146;
        sArr[24] = 20040;
        sArr[25] = -3847;
        sArr[26] = -23651;
        sArr[27] = 2674;
        sArr[28] = 20470;
        sArr[29] = 10783;
        sArr[30] = -32428;
        sArr[31] = -12432;
        sArr[32] = 5651;
        sArr[33] = 19573;
        sArr[34] = 28178;
        sArr[35] = 12329;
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
