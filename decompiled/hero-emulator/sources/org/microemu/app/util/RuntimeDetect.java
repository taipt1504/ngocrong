package org.microemu.app.util;

import emu.cK968;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/util/RuntimeDetect.class */
public class RuntimeDetect {
    public static /* synthetic */ boolean e;
    public static /* synthetic */ boolean a;
    public static /* synthetic */ boolean d;
    public static /* synthetic */ boolean c;
    public static /* synthetic */ boolean b;
    private static short[] fD = new short[42];

    static {
        mS_i0(fD);
        a = false;
        b = false;
        c = false;
        d = false;
        e = false;
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    public static synchronized void a() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (e) {
            return;
        }
        if (b()) {
            c();
            StackTraceElement[] llllIlIlIIlIlll = new Throwable().getStackTrace();
            int llllIlIlIIllIII = ((cK968.K[11] + 249) ^ 885) - 790947335;
            while (llllIlIlIIllIII < llllIlIlIIlIlll.length) {
                if (llllIlIlIIlIlll[llllIlIlIIllIII].getClassName().startsWith(mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688609, cK968.K[14] - 586605519))) {
                    d = cK968.K[5] - 1168746790;
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) == 0) {
                        break;
                    } else {
                        throw null;
                    }
                }
                llllIlIlIIllIII++;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        e = cK968.K[4] - 903688165;
    }

    public static boolean isJava15() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        a();
        return c;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [boolean, int] */
    public static synchronized boolean b() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            Class.forName(mS(((cK968.K[11] + 249) ^ 885) - 790947320, cK968.K[4] ^ 903688189, ((cK968.K[4] + 520) ^ 94) - 903644420));
            b = cK968.K[14] - 586648939;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Throwable th) {
        }
        return b;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    public static boolean isJava13() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        a();
        return ((cK968.K[11] + 249) ^ 885) - 790947335;
    }

    public static boolean isInEclipseUnitTests() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        a();
        return d;
    }

    public static boolean isJava14() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        a();
        return b;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [boolean, int] */
    public static boolean c() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            if (Thread.currentThread().getStackTrace() != null) {
                int i2 = ((cK968.K[11] + 249) ^ 885) - 790947334;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                int i4 = cK968.K[4] ^ 903688166;
            }
            c = ((cK968.K[4] + 520) ^ 94) - 903688623;
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Throwable th) {
        }
        return c;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 17967;
        sArr[1] = 11361;
        sArr[2] = -23074;
        sArr[3] = -22429;
        sArr[4] = -11168;
        sArr[5] = -8100;
        sArr[6] = 32317;
        sArr[7] = 4758;
        sArr[8] = -16780;
        sArr[9] = 8413;
        sArr[10] = -19495;
        sArr[11] = 10908;
        sArr[12] = 12330;
        sArr[13] = 23083;
        sArr[14] = -18048;
        sArr[15] = -24801;
        sArr[16] = -31214;
        sArr[17] = -17256;
        sArr[18] = 1545;
        sArr[19] = 14414;
        sArr[20] = 27735;
        sArr[21] = 111;
        sArr[22] = -468;
        sArr[23] = -3579;
        sArr[24] = -423;
        sArr[25] = -28411;
        sArr[26] = -21568;
        sArr[27] = -15739;
        sArr[28] = 6176;
        sArr[29] = 21007;
        sArr[30] = 10613;
        sArr[31] = -8434;
        sArr[32] = 1571;
        sArr[33] = -27511;
        sArr[34] = -23004;
        sArr[35] = -8132;
        sArr[36] = -5050;
        sArr[37] = -24450;
        sArr[38] = 26145;
        sArr[39] = 25108;
        sArr[40] = 32362;
        sArr[41] = 10517;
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
