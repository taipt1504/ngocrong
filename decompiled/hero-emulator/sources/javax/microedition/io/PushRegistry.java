package javax.microedition.io;

import emu.cK968;
import org.microemu.microedition.ImplFactory;
import org.microemu.microedition.io.PushRegistryDelegate;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/io/PushRegistry.class */
public class PushRegistry {
    public static /* synthetic */ PushRegistryDelegate impl;
    public static /* synthetic */ Class class$javax$microedition$io$PushRegistry;
    public static /* synthetic */ Class class$org$microemu$microedition$io$PushRegistryDelegate;
    private static short[] fD = new short[83];

    static {
        Class clsClass$;
        Class clsClass$2;
        mS_i0(fD);
        try {
            if (class$javax$microedition$io$PushRegistry == null) {
                clsClass$ = class$(mS(0, 34, 43526));
                class$javax$microedition$io$PushRegistry = clsClass$;
            } else {
                clsClass$ = class$javax$microedition$io$PushRegistry;
            }
            if (class$org$microemu$microedition$io$PushRegistryDelegate == null) {
                clsClass$2 = class$(mS(34, 49, 40973));
                class$org$microemu$microedition$io$PushRegistryDelegate = clsClass$2;
            } else {
                clsClass$2 = class$org$microemu$microedition$io$PushRegistryDelegate;
            }
            impl = (PushRegistryDelegate) ImplFactory.getImplementation(clsClass$, clsClass$2);
        } catch (Throwable lIllIIlIIllIIll) {
            throw new RuntimeException(lIllIIlIIllIIll);
        }
    }

    public static String getFilter(String lIllIIlIlIIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return impl.getFilter(lIllIIlIlIIIIlI);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static Class class$(String lIllIIlIIllIlll) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(lIllIIlIIllIlll);
        } catch (ClassNotFoundException lIllIIlIIlllIII) {
            throw new NoClassDefFoundError().initCause(lIllIIlIIlllIII);
        }
    }

    public static boolean unregisterConnection(String lIllIIlIlIIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return impl.unregisterConnection(lIllIIlIlIIlIll);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static long registerAlarm(String lIllIIlIIlllllI, long lIllIIlIIllllIl) throws ConnectionNotFoundException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return impl.registerAlarm(lIllIIlIIlllllI, lIllIIlIIllllIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static void registerConnection(String lIllIIlIlIlIIlI, String lIllIIlIlIlIIIl, String lIllIIlIlIlIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            impl.registerConnection(lIllIIlIlIlIIlI, lIllIIlIlIlIIIl, lIllIIlIlIlIIII);
        }
    }

    public static String[] listConnections(boolean lIllIIlIlIIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return impl.listConnections(lIllIIlIlIIlIII);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static String getMIDlet(String lIllIIlIlIIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return impl.getMIDlet(lIllIIlIlIIIlIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -18893;
        sArr[1] = 31829;
        sArr[2] = -10766;
        sArr[3] = 6217;
        sArr[4] = -7076;
        sArr[5] = 16478;
        sArr[6] = -12743;
        sArr[7] = 23193;
        sArr[8] = 32375;
        sArr[9] = 24810;
        sArr[10] = -25654;
        sArr[11] = 15009;
        sArr[12] = 2089;
        sArr[13] = 31280;
        sArr[14] = 387;
        sArr[15] = 24447;
        sArr[16] = 7740;
        sArr[17] = -31610;
        sArr[18] = -27133;
        sArr[19] = -10182;
        sArr[20] = -9133;
        sArr[21] = -16275;
        sArr[22] = -23001;
        sArr[23] = 14953;
        sArr[24] = 32327;
        sArr[25] = 12538;
        sArr[26] = -3173;
        sArr[27] = -17807;
        sArr[28] = -24583;
        sArr[29] = -1504;
        sArr[30] = -18093;
        sArr[31] = 14191;
        sArr[32] = 30220;
        sArr[33] = -17290;
        sArr[34] = 21898;
        sArr[35] = -1923;
        sArr[36] = 21656;
        sArr[37] = 6258;
        sArr[38] = -31251;
        sArr[39] = -7506;
        sArr[40] = -18828;
        sArr[41] = -18211;
        sArr[42] = 21473;
        sArr[43] = -15818;
        sArr[44] = -30786;
        sArr[45] = 16863;
        sArr[46] = 6554;
        sArr[47] = -14408;
        sArr[48] = 26300;
        sArr[49] = -19342;
        sArr[50] = 15749;
        sArr[51] = -28562;
        sArr[52] = -15225;
        sArr[53] = -14209;
        sArr[54] = 9698;
        sArr[55] = -30019;
        sArr[56] = 26243;
        sArr[57] = -12050;
        sArr[58] = -9218;
        sArr[59] = 6727;
        sArr[60] = 10193;
        sArr[61] = 4560;
        sArr[62] = -26203;
        sArr[63] = -20568;
        sArr[64] = 1740;
        sArr[65] = -19358;
        sArr[66] = 28053;
        sArr[67] = -1955;
        sArr[68] = 17527;
        sArr[69] = 20623;
        sArr[70] = -23086;
        sArr[71] = 12941;
        sArr[72] = 3667;
        sArr[73] = -18178;
        sArr[74] = -7218;
        sArr[75] = -13802;
        sArr[76] = -14431;
        sArr[77] = -30272;
        sArr[78] = 16759;
        sArr[79] = -26729;
        sArr[80] = 9885;
        sArr[81] = 3215;
        sArr[82] = -31324;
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
