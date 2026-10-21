package javax.microedition.io.file;

import emu.cK968;
import java.util.Enumeration;
import org.microemu.cldc.file.FileSystemRegistryDelegate;
import org.microemu.microedition.ImplFactory;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/io/file/FileSystemRegistry.class */
public class FileSystemRegistry {
    public static /* synthetic */ FileSystemRegistryDelegate impl;
    public static /* synthetic */ Class class$javax$microedition$io$file$FileSystemRegistry;
    public static /* synthetic */ Class class$org$microemu$cldc$file$FileSystemRegistryDelegate;
    private static short[] fD = new short[94];

    static {
        Class clsClass$;
        Class clsClass$2;
        mS_i0(fD);
        try {
            if (class$javax$microedition$io$file$FileSystemRegistry == null) {
                clsClass$ = class$(mS(0, 45, 43991));
                class$javax$microedition$io$file$FileSystemRegistry = clsClass$;
            } else {
                clsClass$ = class$javax$microedition$io$file$FileSystemRegistry;
            }
            if (class$org$microemu$cldc$file$FileSystemRegistryDelegate == null) {
                clsClass$2 = class$(mS(45, 49, 41636));
                class$org$microemu$cldc$file$FileSystemRegistryDelegate = clsClass$2;
            } else {
                clsClass$2 = class$org$microemu$cldc$file$FileSystemRegistryDelegate;
            }
            impl = (FileSystemRegistryDelegate) ImplFactory.getImplementation(clsClass$, clsClass$2);
        } catch (Throwable lIllIllllIlIIlI) {
            throw new RuntimeException(lIllIllllIlIIlI);
        }
    }

    public static boolean removeFileSystemListener(FileSystemListener lIllIllllIllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return impl.removeFileSystemListener(lIllIllllIllIll);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static Enumeration listRoots() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return impl.listRoots();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static boolean addFileSystemListener(FileSystemListener lIllIllllIllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return impl.addFileSystemListener(lIllIllllIllllI);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static Class class$(String lIllIllllIlIllI) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(lIllIllllIlIllI);
        } catch (ClassNotFoundException lIllIllllIlIlll) {
            throw new NoClassDefFoundError().initCause(lIllIllllIlIlll);
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 15933;
        sArr[1] = -7085;
        sArr[2] = 24068;
        sArr[3] = -24521;
        sArr[4] = 27730;
        sArr[5] = -10132;
        sArr[6] = 17959;
        sArr[7] = 8808;
        sArr[8] = -2490;
        sArr[9] = -1809;
        sArr[10] = 5019;
        sArr[11] = -32144;
        sArr[12] = -28680;
        sArr[13] = -7655;
        sArr[14] = -30382;
        sArr[15] = -22670;
        sArr[16] = -27123;
        sArr[17] = 7299;
        sArr[18] = 7698;
        sArr[19] = 24615;
        sArr[20] = 21570;
        sArr[21] = 22652;
        sArr[22] = -25065;
        sArr[23] = -23944;
        sArr[24] = 3669;
        sArr[25] = -16128;
        sArr[26] = -25674;
        sArr[27] = 6784;
        sArr[28] = 26635;
        sArr[29] = 18954;
        sArr[30] = -32415;
        sArr[31] = -2206;
        sArr[32] = -23010;
        sArr[33] = 29812;
        sArr[34] = 19983;
        sArr[35] = -32488;
        sArr[36] = -15055;
        sArr[37] = 14602;
        sArr[38] = 1420;
        sArr[39] = 21319;
        sArr[40] = -22875;
        sArr[41] = -4080;
        sArr[42] = -13432;
        sArr[43] = 15055;
        sArr[44] = 26459;
        sArr[45] = -24154;
        sArr[46] = -5749;
        sArr[47] = -30841;
        sArr[48] = -20832;
        sArr[49] = 13364;
        sArr[50] = -2604;
        sArr[51] = -8007;
        sArr[52] = 19650;
        sArr[53] = -24490;
        sArr[54] = 21933;
        sArr[55] = 21136;
        sArr[56] = -2458;
        sArr[57] = -22309;
        sArr[58] = -23543;
        sArr[59] = 6736;
        sArr[60] = 32744;
        sArr[61] = 16791;
        sArr[62] = -30372;
        sArr[63] = 3958;
        sArr[64] = 5739;
        sArr[65] = -17307;
        sArr[66] = 5604;
        sArr[67] = 2215;
        sArr[68] = 27825;
        sArr[69] = 4198;
        sArr[70] = -25187;
        sArr[71] = -28064;
        sArr[72] = 17973;
        sArr[73] = -28439;
        sArr[74] = -23527;
        sArr[75] = 23136;
        sArr[76] = -2056;
        sArr[77] = -20089;
        sArr[78] = -5783;
        sArr[79] = -26778;
        sArr[80] = -6533;
        sArr[81] = 5205;
        sArr[82] = 9715;
        sArr[83] = 22678;
        sArr[84] = 19617;
        sArr[85] = 4209;
        sArr[86] = 23949;
        sArr[87] = 4719;
        sArr[88] = 15941;
        sArr[89] = -3858;
        sArr[90] = -31766;
        sArr[91] = 29359;
        sArr[92] = 71;
        sArr[93] = 29168;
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
