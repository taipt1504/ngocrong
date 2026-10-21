package org.microemu.app.util;

import emu.cK968;
import java.security.Permission;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/util/SafeSecurityManager.class */
public class SafeSecurityManager extends SecurityManager {
    public static volatile /* synthetic */ boolean allowExit;
    private static short[] fD = new short[77];

    @Override // java.lang.SecurityManager
    public void checkPermission(Permission permission) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    @Override // java.lang.SecurityManager
    public void checkExit(int llllIIIllIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (!allowExit) {
            throw new SecurityException(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688189, ((cK968.K[4] + 520) ^ 94) - 903644975) + llllIIIllIIIl + mS(cK968.K[14] - 586648913, cK968.K[5] - 1168746741, cK968.K[4] - 903643337));
        }
    }

    @Override // java.lang.SecurityManager
    public void checkPermission(Permission permission, Object obj) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    static {
        mS_i0(fD);
        allowExit = false;
    }

    public static void setAllowExit(boolean llllIIIllIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            allowExit = llllIIIllIlIl;
        }
    }

    public static boolean isAllowExit() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return allowExit;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -18890;
        sArr[1] = 17493;
        sArr[2] = -16905;
        sArr[3] = -16306;
        sArr[4] = -11169;
        sArr[5] = -20397;
        sArr[6] = 22066;
        sArr[7] = 14987;
        sArr[8] = -10640;
        sArr[9] = -16150;
        sArr[10] = -17456;
        sArr[11] = 17061;
        sArr[12] = 14136;
        sArr[13] = 4628;
        sArr[14] = -1703;
        sArr[15] = -22668;
        sArr[16] = -27136;
        sArr[17] = 17546;
        sArr[18] = -25079;
        sArr[19] = 20542;
        sArr[20] = 13391;
        sArr[21] = 10337;
        sArr[22] = -10718;
        sArr[23] = 31325;
        sArr[24] = -27061;
        sArr[25] = -1802;
        sArr[26] = 31648;
        sArr[27] = 27226;
        sArr[28] = 6114;
        sArr[29] = 20963;
        sArr[30] = -3782;
        sArr[31] = -6340;
        sArr[32] = 26207;
        sArr[33] = -9035;
        sArr[34] = -2478;
        sArr[35] = 10490;
        sArr[36] = -29434;
        sArr[37] = -24348;
        sArr[38] = 9573;
        sArr[39] = 14925;
        sArr[40] = 5864;
        sArr[41] = 30801;
        sArr[42] = 13257;
        sArr[43] = 6750;
        sArr[44] = -6348;
        sArr[45] = -24235;
        sArr[46] = 14858;
        sArr[47] = -26582;
        sArr[48] = -26835;
        sArr[49] = -15131;
        sArr[50] = 3424;
        sArr[51] = 8421;
        sArr[52] = 25850;
        sArr[53] = 8436;
        sArr[54] = 15692;
        sArr[55] = -1475;
        sArr[56] = -26888;
        sArr[57] = -18338;
        sArr[58] = -19494;
        sArr[59] = -32077;
        sArr[60] = 26435;
        sArr[61] = 6468;
        sArr[62] = -19945;
        sArr[63] = -4066;
        sArr[64] = -28868;
        sArr[65] = -27438;
        sArr[66] = -12945;
        sArr[67] = -24340;
        sArr[68] = -9163;
        sArr[69] = -12027;
        sArr[70] = 3398;
        sArr[71] = 25341;
        sArr[72] = 14021;
        sArr[73] = 18722;
        sArr[74] = 938;
        sArr[75] = -25977;
        sArr[76] = -6383;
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
