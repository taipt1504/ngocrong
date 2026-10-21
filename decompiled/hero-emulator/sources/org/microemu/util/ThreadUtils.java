package org.microemu.util;

import emu.cK968;
import java.lang.reflect.Constructor;
import java.util.Timer;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/util/ThreadUtils.class */
public class ThreadUtils {
    public static /* synthetic */ boolean b;
    public static /* synthetic */ boolean a;
    public static /* synthetic */ Class d;
    public static /* synthetic */ Class c;
    private static short[] fD = new short[53];

    public static Class a(String lIllllllIlllIl) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(lIllllllIlllIl);
        } catch (ClassNotFoundException lIllllllIllllI) {
            throw new NoClassDefFoundError().initCause(lIllllllIllllI);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String getTreadStackTrace(Thread lIlllllllIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (b) {
            return "";
        }
        try {
            StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) lIlllllllIIlIl.getClass().getMethod(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688171, ((cK968.K[4] + 520) ^ 94) - 903645497), (Class[]) null).invoke(lIlllllllIIlIl, (Object[]) null);
            StringBuffer stringBuffer = new StringBuffer();
            int lIlllllllIlIIl = cK968.K[14] - 586648940;
            while (lIlllllllIlIIl < stackTraceElementArr.length) {
                stringBuffer.append(mS(cK968.K[5] - 1168746778, cK968.K[4] - 903688157, cK968.K[7] ^ 249644913)).append(stackTraceElementArr[lIlllllllIlIIl]);
                lIlllllllIlIIl++;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            return stringBuffer.toString();
        } catch (Throwable th) {
            b = ((cK968.K[12] ^ 401) + 864) ^ 1055414158;
            return "";
        }
    }

    public static Timer createTimer(String llIIIIIIIIIlII) {
        Class clsA;
        Class<?> clsA2;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            if (d == null) {
                clsA = a(mS(((cK968.K[11] + 249) ^ 885) - 790947313, cK968.K[4] ^ 903688169, ((cK968.K[4] + 520) ^ 94) - 903644389));
                d = clsA;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                clsA = d;
            }
            Class<?>[] clsArr = new Class[cK968.K[14] - 586648939];
            int i3 = cK968.K[5] - 1168746791;
            if (c == null) {
                clsA2 = a(mS(cK968.K[4] - 903688129, cK968.K[7] ^ 249687405, ((cK968.K[12] ^ 401) + 864) ^ 1055455622));
                c = clsA2;
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                clsA2 = c;
            }
            clsArr[i3] = clsA2;
            Constructor constructor = clsA.getConstructor(clsArr);
            Object[] objArr = new Object[((cK968.K[6] + 244) ^ 242) - 368121913];
            objArr[((cK968.K[6] + 388) ^ 247) - 368122287] = llIIIIIIIIIlII;
            return (Timer) constructor.newInstance(objArr);
        } catch (Throwable th) {
            return new Timer();
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [boolean, int] */
    public static String getCallLocation(String lIllllllllIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (a) {
            return null;
        }
        try {
            StackTraceElement[] lIllllllllIlIl = new Throwable().getStackTrace();
            int lIllllllllIlII = ((cK968.K[11] + 249) ^ 885) - 790947335;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            while (lIllllllllIlII < lIllllllllIlIl.length - (((cK968.K[4] + 520) ^ 94) - 903688623)) {
                try {
                    if (lIllllllllIIlI.equals(lIllllllllIlIl[lIllllllllIlII].getClassName())) {
                        StackTraceElement stackTraceElement = lIllllllllIlIl[lIllllllllIlII + (cK968.K[14] - 586648939)];
                        if (!stackTraceElement.getClassName().equals(lIllllllllIIlI)) {
                            return stackTraceElement.toString();
                        }
                    }
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                    lIllllllllIlII++;
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (Throwable th) {
                    int i5 = cK968.K[5] - 1168746791;
                    int i6 = cK968.K[1];
                    if (((i6 * (i6 + 1)) & 1) != 0) {
                        throw null;
                    }
                    a = cK968.K[4] - 903688165;
                    return null;
                }
            }
            return null;
        } catch (Throwable th2) {
            int i7 = cK968.K[4] ^ 903688166;
            int i8 = cK968.K[1];
            if (((i8 * (i8 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    static {
        mS_i0(fD);
        a = false;
        b = false;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 22048;
        sArr[1] = -15254;
        sArr[2] = 19945;
        sArr[3] = 12381;
        sArr[4] = 3183;
        sArr[5] = -24509;
        sArr[6] = 13890;
        sArr[7] = 12925;
        sArr[8] = 20074;
        sArr[9] = -1834;
        sArr[10] = 25534;
        sArr[11] = -19819;
        sArr[12] = -30699;
        sArr[13] = -13856;
        sArr[14] = 28999;
        sArr[15] = -10430;
        sArr[16] = -2473;
        sArr[17] = -19327;
        sArr[18] = 3614;
        sArr[19] = 12405;
        sArr[20] = -17274;
        sArr[21] = 6160;
        sArr[22] = -21029;
        sArr[23] = -19940;
        sArr[24] = 28258;
        sArr[25] = 20755;
        sArr[26] = 19381;
        sArr[27] = 21132;
        sArr[28] = -32752;
        sArr[29] = -28103;
        sArr[30] = 6406;
        sArr[31] = -12508;
        sArr[32] = 32300;
        sArr[33] = 5263;
        sArr[34] = -10705;
        sArr[35] = -12220;
        sArr[36] = 19549;
        sArr[37] = 8250;
        sArr[38] = -4647;
        sArr[39] = 25140;
        sArr[40] = -20870;
        sArr[41] = 16679;
        sArr[42] = 17373;
        sArr[43] = -9564;
        sArr[44] = -26572;
        sArr[45] = -13877;
        sArr[46] = 4384;
        sArr[47] = -12516;
        sArr[48] = -31168;
        sArr[49] = 9366;
        sArr[50] = -4553;
        sArr[51] = -24486;
        sArr[52] = -9123;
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
