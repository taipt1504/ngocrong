package org.microemu.app.classloader;

import emu.cK968;
import java.util.List;
import java.util.Vector;
import org.microemu.app.ConfigurationException;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/classloader/MIDletClassLoaderConfig.class */
public class MIDletClassLoaderConfig {
    public static final /* synthetic */ int DELEGATION_RELAXED;
    public static final /* synthetic */ int DELEGATION_STRICT;
    public static final /* synthetic */ int DELEGATION_DELEGATING;
    public static final /* synthetic */ int DELEGATION_SYSTEM;
    private static short[] fD = new short[83];
    public /* synthetic */ int c = ((cK968.K[11] + 249) ^ 885) - 790947335;
    public /* synthetic */ boolean d = cK968.K[4] ^ 903688166;
    public /* synthetic */ List a = new Vector();
    public /* synthetic */ List b = new Vector();

    public void addAppClass(String lIllIIIIllIlII) throws ConfigurationException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            if (this.c == ((cK968.K[11] + 249) ^ 885) - 790947332) {
                throw new ConfigurationException(mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688595, cK968.K[14] - 586605253));
            }
            this.a.add(lIllIIIIllIlII);
        }
    }

    public int getDelegationType(boolean lIllIIIlIIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.d || lIllIIIlIIIIll) {
            return this.c;
        }
        int i2 = ((cK968.K[11] + 249) ^ 885) - 790947334;
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
        return i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDelegationType(String lIllIIIlIIlIIl) throws ConfigurationException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (mS(((cK968.K[11] + 249) ^ 885) - 790947306, cK968.K[4] ^ 903688160, ((cK968.K[4] + 520) ^ 94) - 903644557).equalsIgnoreCase(lIllIIIlIIlIIl)) {
            this.c = cK968.K[14] - 586648940;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (mS(cK968.K[5] - 1168746756, cK968.K[4] - 903688159, cK968.K[7] ^ 249643113).equalsIgnoreCase(lIllIIIlIIlIIl)) {
            this.c = ((cK968.K[12] ^ 401) + 864) ^ 1055414158;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (mS(((cK968.K[6] + 244) ^ 242) - 368121872, ((cK968.K[6] + 388) ^ 247) - 368122277, (-1518142067) + cK968.K[9]).equalsIgnoreCase(lIllIIIlIIlIIl)) {
            this.c = cK968.K[3] ^ 954838595;
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            if (!mS(cK968.K[13] - 570463723, ((cK968.K[2] + 714) ^ 165) - 1318589265, cK968.K[12] ^ 1055455944).equalsIgnoreCase(lIllIIIlIIlIIl)) {
                throw new ConfigurationException(mS(cK968.K[9] - 1518186633, ((cK968.K[9] ^ 808) + 936) ^ 1518188427, ((cK968.K[0] + 194) ^ 441) - 1240713915) + lIllIIIlIIlIIl + mS((-570463693) + cK968.K[13], cK968.K[6] ^ 368121813, ((cK968.K[15] ^ 262) + 4) ^ 503770458));
            }
            if (this.a.size() != 0 || this.b.size() != 0) {
                throw new ConfigurationException(mS(((cK968.K[7] ^ 553) + 602) ^ 249688494, ((cK968.K[15] ^ 799) + 720) ^ 503729895, ((cK968.K[10] ^ 391) + 502) ^ 221344794));
            }
            this.c = ((cK968.K[5] ^ 574) + 734) ^ 1168748020;
        }
        this.d = cK968.K[7] ^ 249687420;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [boolean, int] */
    public boolean isClassLoaderDisabled() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.c != ((cK968.K[11] + 249) ^ 885) - 790947332) {
            return ((cK968.K[4] + 520) ^ 94) - 903688624;
        }
        boolean z = cK968.K[4] ^ 903688167;
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return z;
    }

    public void addAppClassPath(String lIllIIIIlllIlI) throws ConfigurationException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            if (this.c == ((cK968.K[11] + 249) ^ 885) - 790947332) {
                throw new ConfigurationException(mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688595, cK968.K[14] - 586605253));
            }
            this.b.add(lIllIIIIlllIlI);
        }
    }

    static {
        mS_i0(fD);
        DELEGATION_SYSTEM = 3;
        DELEGATION_STRICT = 0;
        DELEGATION_RELAXED = 1;
        DELEGATION_DELEGATING = 2;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -2505;
        sArr[1] = 25692;
        sArr[2] = 7671;
        sArr[3] = 4178;
        sArr[4] = -29607;
        sArr[5] = 10323;
        sArr[6] = -31180;
        sArr[7] = 10895;
        sArr[8] = -12676;
        sArr[9] = -16155;
        sArr[10] = -25647;
        sArr[11] = 2726;
        sArr[12] = 12288;
        sArr[13] = -19949;
        sArr[14] = 24920;
        sArr[15] = -2188;
        sArr[16] = -12793;
        sArr[17] = -15223;
        sArr[18] = -31226;
        sArr[19] = -22469;
        sArr[20] = -19383;
        sArr[21] = -14237;
        sArr[22] = 9764;
        sArr[23] = -3491;
        sArr[24] = 30285;
        sArr[25] = -5898;
        sArr[26] = 25504;
        sArr[27] = 2677;
        sArr[28] = -4077;
        sArr[29] = 31186;
        sArr[30] = -12009;
        sArr[31] = 14131;
        sArr[32] = -25042;
        sArr[33] = -17231;
        sArr[34] = 5680;
        sArr[35] = 14361;
        sArr[36] = -31710;
        sArr[37] = -14278;
        sArr[38] = 9725;
        sArr[39] = -21960;
        sArr[40] = -14706;
        sArr[41] = 18745;
        sArr[42] = -23653;
        sArr[43] = -26016;
        sArr[44] = -6156;
        sArr[45] = -17939;
        sArr[46] = 14674;
        sArr[47] = -178;
        sArr[48] = 9833;
        sArr[49] = 23739;
        sArr[50] = 30192;
        sArr[51] = 2071;
        sArr[52] = 7175;
        sArr[53] = 22595;
        sArr[54] = -25126;
        sArr[55] = -11715;
        sArr[56] = 11923;
        sArr[57] = -1978;
        sArr[58] = -1027;
        sArr[59] = -3517;
        sArr[60] = -4141;
        sArr[61] = -20014;
        sArr[62] = 10661;
        sArr[63] = 16289;
        sArr[64] = -31034;
        sArr[65] = 17506;
        sArr[66] = 30103;
        sArr[67] = 10364;
        sArr[68] = 21629;
        sArr[69] = -6020;
        sArr[70] = 28113;
        sArr[71] = 2698;
        sArr[72] = -10672;
        sArr[73] = -30463;
        sArr[74] = -21555;
        sArr[75] = 29202;
        sArr[76] = -26717;
        sArr[77] = -30277;
        sArr[78] = 20852;
        sArr[79] = 12180;
        sArr[80] = 30361;
        sArr[81] = 7310;
        sArr[82] = -14960;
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
