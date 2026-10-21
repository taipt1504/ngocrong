package org.microemu.app.util;

import emu.cK968;
import java.io.InputStream;
import org.microemu.log.Logger;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/util/MIDletResourceLoader.class */
public class MIDletResourceLoader {
    public static /* synthetic */ boolean traceResourceLoading;
    public static /* synthetic */ InheritableThreadLocal threadClassLoader;
    public static /* synthetic */ Class b;
    public static final /* synthetic */ String a;
    public static /* synthetic */ ClassLoader classLoader;
    private static short[] fD = new short[64];

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.lang.ClassLoader] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v15, types: [char, int] */
    /* JADX WARN: Type inference failed for: r1v31, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v11, types: [char, int] */
    /* JADX WARN: Type inference failed for: r2v28, types: [char, int] */
    /* JADX WARN: Type inference failed for: r3v22, types: [char, int] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    public static InputStream getResourceAsStream(Class cls, String str) {
        String strReplace;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (traceResourceLoading) {
            Logger.debug(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688177, ((cK968.K[4] + 520) ^ 94) - 903645307), str);
        }
        ?? r7 = str;
        Class componentType = cls;
        ?? Substring = r7;
        if (r7 != 0) {
            strReplace = r7.replace(cK968.K[14] - 586648848, cK968.K[5] - 1168746744);
            if (!strReplace.startsWith(mS(cK968.K[4] - 903688143, cK968.K[7] ^ 249687420, ((cK968.K[12] ^ 401) + 864) ^ 1055456361))) {
                if (componentType != null) {
                    while (true) {
                        Substring = strReplace;
                        if (!componentType.isArray()) {
                            String name = componentType.getName();
                            int iLastIndexOf = name.lastIndexOf(((cK968.K[6] + 388) ^ 247) - 368122241);
                            Substring = strReplace;
                            if (iLastIndexOf == (-1518186692) + cK968.K[9]) {
                                break;
                            }
                            Substring = name.substring(cK968.K[3] ^ 954838593, iLastIndexOf).replace(cK968.K[13] - 570463729, ((cK968.K[2] + 714) ^ 165) - 1318589224) + mS(cK968.K[12] ^ 1055413673, cK968.K[9] - 1518186690, ((cK968.K[9] ^ 808) + 936) ^ 1518148725) + strReplace;
                            break;
                        }
                        componentType = componentType.getComponentType();
                        int i2 = cK968.K[1];
                        if (((i2 * (i2 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                }
            } else {
                Substring = strReplace.substring(((cK968.K[6] + 244) ^ 242) - 368121913);
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        Substring = strReplace;
        ClassLoader contextClassLoader = (ClassLoader) threadClassLoader.get();
        if (contextClassLoader == null && componentType != null && componentType.getClassLoader() != null) {
            contextClassLoader = componentType.getClassLoader();
        }
        if (contextClassLoader == null) {
            contextClassLoader = classLoader;
        }
        if (contextClassLoader == null) {
            contextClassLoader = Thread.currentThread().getContextClassLoader();
        }
        InputStream resourceAsStream = null;
        if (contextClassLoader != null) {
            resourceAsStream = contextClassLoader.getResourceAsStream(Substring);
        }
        if (resourceAsStream != null) {
            return new MIDletResourceInputStream(resourceAsStream);
        }
        Logger.debug(mS(((cK968.K[0] + 194) ^ 441) - 1240755533, (-570463756) + cK968.K[13], cK968.K[6] ^ 368163765), (String) Substring);
        return null;
    }

    static {
        Class clsA;
        mS_i0(fD);
        traceResourceLoading = false;
        threadClassLoader = new InheritableThreadLocal();
        try {
            if (b == null) {
                clsA = a(mS(43, 21, 44870));
                b = clsA;
            } else {
                clsA = b;
            }
            a = clsA.getName();
        } catch (Throwable lllIIIIIIIIIlll) {
            throw new RuntimeException(lllIIIIIIIIIlll);
        }
    }

    public static void setThreadClassLoader(ClassLoader lllIIIIIIIllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            threadClassLoader.set(lllIIIIIIIllllI);
        }
    }

    public static Class a(String lllIIIIIIIIlIll) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(lllIIIIIIIIlIll);
        } catch (ClassNotFoundException lllIIIIIIIIllII) {
            throw new NoClassDefFoundError().initCause(lllIIIIIIIIllII);
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 7723;
        sArr[1] = -31648;
        sArr[2] = -10789;
        sArr[3] = -18332;
        sArr[4] = -2971;
        sArr[5] = -14267;
        sArr[6] = -6592;
        sArr[7] = -25963;
        sArr[8] = -27024;
        sArr[9] = 12515;
        sArr[10] = 31701;
        sArr[11] = -1381;
        sArr[12] = -26577;
        sArr[13] = 6694;
        sArr[14] = 22923;
        sArr[15] = 3965;
        sArr[16] = -10694;
        sArr[17] = -7088;
        sArr[18] = 9707;
        sArr[19] = -20396;
        sArr[20] = -21419;
        sArr[21] = 8277;
        sArr[22] = 30257;
        sArr[23] = -24011;
        sArr[24] = 3650;
        sArr[25] = 12526;
        sArr[26] = 25511;
        sArr[27] = 17004;
        sArr[28] = -18436;
        sArr[29] = -30187;
        sArr[30] = -24242;
        sArr[31] = 22382;
        sArr[32] = 7691;
        sArr[33] = -4993;
        sArr[34] = -31232;
        sArr[35] = 6211;
        sArr[36] = -25532;
        sArr[37] = -22426;
        sArr[38] = 17947;
        sArr[39] = -11660;
        sArr[40] = 28242;
        sArr[41] = -18173;
        sArr[42] = 31673;
        sArr[43] = -32166;
        sArr[44] = 20450;
        sArr[45] = -7703;
        sArr[46] = 2366;
        sArr[47] = -10440;
        sArr[48] = -27043;
        sArr[49] = 17639;
        sArr[50] = 11621;
        sArr[51] = -32528;
        sArr[52] = -2805;
        sArr[53] = -20253;
        sArr[54] = -10912;
        sArr[55] = 19235;
        sArr[56] = 5864;
        sArr[57] = -22448;
        sArr[58] = -5188;
        sArr[59] = 21161;
        sArr[60] = 18225;
        sArr[61] = -1710;
        sArr[62] = -11765;
        sArr[63] = 8235;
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
