package org.microemu.app.ui;

import emu.cK968;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import org.microemu.log.Logger;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/Message.class */
public class Message {
    public static /* synthetic */ Class b;
    public static /* synthetic */ List a;
    public static final /* synthetic */ int INFO;
    public static final /* synthetic */ int ERROR;
    public static final /* synthetic */ int WARN;
    private static short[] fD = new short[117];

    public static void error(String lIlIlllllIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            Logger.error(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688182, ((cK968.K[4] + 520) ^ 94) - 903645184) + lIlIlllllIllll);
            a(cK968.K[14] - 586648940, mS(cK968.K[5] - 1168746775, cK968.K[4] - 903688161, cK968.K[7] ^ 249644882), lIlIlllllIllll, (Throwable) null);
        }
    }

    static {
        Class clsA;
        mS_i0(fD);
        WARN = 2;
        INFO = 1;
        ERROR = 0;
        a = new Vector();
        try {
            if (b == null) {
                clsA = a(mS(21, 27, 44426));
                b = clsA;
            } else {
                clsA = b;
            }
            Logger.addLogOrigin(clsA);
        } catch (Throwable lIlIlllIllllII) {
            throw new RuntimeException(lIlIlllIllllII);
        }
    }

    public static void error(String lIlIlllllIlIlI, String lIlIlllllIlIIl, Throwable lIlIlllllIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            Logger.error(mS(((cK968.K[11] + 249) ^ 885) - 790947287, cK968.K[4] ^ 903688175, ((cK968.K[4] + 520) ^ 94) - 903643797) + lIlIlllllIlIlI + mS(cK968.K[14] - 586648883, cK968.K[5] - 1168746789, cK968.K[4] - 903646979) + lIlIlllllIlIIl, lIlIlllllIlIII);
            a(cK968.K[7] ^ 249687421, lIlIlllllIlIlI, lIlIlllllIlIIl, lIlIlllllIlIII);
        }
    }

    public static void warn(String lIlIllllIllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            Logger.warn(mS(((cK968.K[11] + 249) ^ 885) - 790947276, cK968.K[4] ^ 903688169, ((cK968.K[4] + 520) ^ 94) - 903647372) + lIlIllllIllIlI);
            a(cK968.K[14] - 586648939, mS(cK968.K[5] - 1168746717, cK968.K[4] - 903688159, cK968.K[7] ^ 249646794), lIlIllllIllIlI, (Throwable) null);
        }
    }

    public static void info(String lIlIllllIlllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            Logger.info(mS(((cK968.K[11] + 249) ^ 885) - 790947254, cK968.K[4] ^ 903688169, ((cK968.K[4] + 520) ^ 94) - 903646558) + lIlIllllIlllIl);
            a(cK968.K[14] - 586648939, mS(cK968.K[5] - 1168746695, cK968.K[4] - 903688162, cK968.K[7] ^ 249646033), lIlIllllIlllIl, (Throwable) null);
        }
    }

    public static void error(String lIlIlllllIIIlI, Throwable lIlIlllllIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            Logger.error(mS(((cK968.K[11] + 249) ^ 885) - 790947235, cK968.K[4] ^ 903688183, ((cK968.K[4] + 520) ^ 94) - 903645817) + lIlIlllllIIIlI, lIlIlllllIIIIl);
            a(cK968.K[14] - 586648940, mS(cK968.K[5] - 1168746775, cK968.K[4] - 903688161, cK968.K[7] ^ 249644882), lIlIlllllIIIlI, lIlIlllllIIIIl);
        }
    }

    public static Class a(String lIlIllllIIIIII) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(lIlIllllIIIIII);
        } catch (ClassNotFoundException lIlIllllIIIIIl) {
            throw new NoClassDefFoundError().initCause(lIlIllllIIIIIl);
        }
    }

    public static void addListener(MessageListener lIlIllllIIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            a.add(lIlIllllIIIlIl);
        }
    }

    public static void a(int lIlIllllIlIIII, String lIlIllllIIllll, String lIlIllllIIlllI, Throwable lIlIllllIIllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Iterator lIlIllllIIllII = a.iterator();
        while (lIlIllllIIllII.hasNext()) {
            ((MessageListener) lIlIllllIIllII.next()).showMessage(lIlIllllIlIIII, lIlIllllIIllll, lIlIllllIIlllI, lIlIllllIIllIl);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public static String getCauseMessage(Throwable lIlIllllIlIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        while (lIlIllllIlIlll.getCause() != null) {
            lIlIllllIlIlll = lIlIllllIlIlll.getCause();
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return lIlIllllIlIlll.toString();
    }

    public static void error(String lIlIllllllIlII, String lIlIllllllIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            Logger.error(mS(((cK968.K[11] + 249) ^ 885) - 790947287, cK968.K[4] ^ 903688175, ((cK968.K[4] + 520) ^ 94) - 903643797) + lIlIllllllIlII + mS(cK968.K[14] - 586648883, cK968.K[5] - 1168746789, cK968.K[4] - 903646979) + lIlIllllllIIll);
            a(cK968.K[7] ^ 249687421, lIlIllllllIlII, lIlIllllllIIll, (Throwable) null);
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 15919;
        sArr[1] = 3172;
        sArr[2] = -21025;
        sArr[3] = -1976;
        sArr[4] = 23649;
        sArr[5] = 22617;
        sArr[6] = -8644;
        sArr[7] = 29337;
        sArr[8] = -10633;
        sArr[9] = 2271;
        sArr[10] = -23592;
        sArr[11] = 29343;
        sArr[12] = -20437;
        sArr[13] = 29226;
        sArr[14] = -24193;
        sArr[15] = -22657;
        sArr[16] = -31181;
        sArr[17] = -17320;
        sArr[18] = -16909;
        sArr[19] = 4172;
        sArr[20] = -931;
        sArr[21] = 4134;
        sArr[22] = 32221;
        sArr[23] = -28128;
        sArr[24] = -8588;
        sArr[25] = 16681;
        sArr[26] = 25561;
        sArr[27] = -3424;
        sArr[28] = -32712;
        sArr[29] = -28217;
        sArr[30] = 16682;
        sArr[31] = -14554;
        sArr[32] = -31172;
        sArr[33] = -9056;
        sArr[34] = -22989;
        sArr[35] = 26710;
        sArr[36] = 27745;
        sArr[37] = -26573;
        sArr[38] = -14898;
        sArr[39] = 25135;
        sArr[40] = 24195;
        sArr[41] = -16081;
        sArr[42] = -31830;
        sArr[43] = -3345;
        sArr[44] = -2169;
        sArr[45] = 24880;
        sArr[46] = -11783;
        sArr[47] = 2073;
        sArr[48] = 26138;
        sArr[49] = -23443;
        sArr[50] = 5642;
        sArr[51] = 20529;
        sArr[52] = -31692;
        sArr[53] = -20360;
        sArr[54] = 9745;
        sArr[55] = -26000;
        sArr[56] = 3746;
        sArr[57] = -12160;
        sArr[58] = 5104;
        sArr[59] = -32216;
        sArr[60] = -14415;
        sArr[61] = 29138;
        sArr[62] = -3701;
        sArr[63] = -22613;
        sArr[64] = 5807;
        sArr[65] = -31643;
        sArr[66] = 32226;
        sArr[67] = -6045;
        sArr[68] = 21626;
        sArr[69] = -8078;
        sArr[70] = -555;
        sArr[71] = 23216;
        sArr[72] = -392;
        sArr[73] = -22305;
        sArr[74] = 1013;
        sArr[75] = 29259;
        sArr[76] = -12341;
        sArr[77] = 10682;
        sArr[78] = -20099;
        sArr[79] = 20377;
        sArr[80] = 26254;
        sArr[81] = -23494;
        sArr[82] = -6730;
        sArr[83] = 4207;
        sArr[84] = -11136;
        sArr[85] = 16544;
        sArr[86] = -2597;
        sArr[87] = -23922;
        sArr[88] = 7782;
        sArr[89] = 18605;
        sArr[90] = 975;
        sArr[91] = -1498;
        sArr[92] = -86;
        sArr[93] = -20015;
        sArr[94] = -26234;
        sArr[95] = -28778;
        sArr[96] = -425;
        sArr[97] = 29756;
        sArr[98] = 9687;
        sArr[99] = 14448;
        sArr[100] = -7100;
        sArr[101] = -24451;
        sArr[102] = -27232;
        sArr[103] = -11653;
        sArr[104] = 1617;
        sArr[105] = -20228;
        sArr[106] = -23516;
        sArr[107] = -25923;
        sArr[108] = -28691;
        sArr[109] = -24067;
        sArr[110] = -26299;
        sArr[111] = 24421;
        sArr[112] = -2470;
        sArr[113] = -25440;
        sArr[114] = 3613;
        sArr[115] = -26474;
        sArr[116] = 3127;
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
