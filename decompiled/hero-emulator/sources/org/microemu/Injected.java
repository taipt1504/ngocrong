package org.microemu;

import emu.cK968;
import java.io.InputStream;
import java.io.PrintStream;
import java.io.Serializable;
import org.microemu.app.util.MIDletOutputStreamRedirector;
import org.microemu.app.util.MIDletResourceLoader;
import org.microemu.app.util.MIDletSystemProperties;
import org.microemu.log.Logger;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/Injected.class */
public final class Injected implements Serializable {
    public static /* synthetic */ Class a;
    public static final /* synthetic */ PrintStream err;
    public static final /* synthetic */ PrintStream out;
    private static short[] fD = new short[34];

    public static InputStream getResourceAsStream(Class lIIllllIIIlIlII, String lIIllllIIIlIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return MIDletResourceLoader.getResourceAsStream(lIIllllIIIlIlII, lIIllllIIIlIIIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static String getProperty(String lIIllllIIIllIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return MIDletSystemProperties.getProperty(lIIllllIIIllIII);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static void printStackTrace(Throwable lIIllllIIIllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            Logger.error(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688171, ((cK968.K[4] + 520) ^ 94) - 903645497), lIIllllIIIllIll);
        }
    }

    static {
        Class clsA;
        mS_i0(fD);
        out = MIDletOutputStreamRedirector.out;
        err = MIDletOutputStreamRedirector.err;
        try {
            if (a == null) {
                clsA = a(mS(13, 21, 44016));
                a = clsA;
            } else {
                clsA = a;
            }
            Logger.addLogOrigin(clsA);
        } catch (Throwable lIIllllIIIIIllI) {
            throw new RuntimeException(lIIllllIIIIIllI);
        }
    }

    public static Throwable handleCatchThrowable(Throwable lIIllllIIIIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Logger.error(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688171, ((cK968.K[4] + 520) ^ 94) - 903645497), lIIllllIIIIllll);
        return lIIllllIIIIllll;
    }

    public static Class a(String lIIllllIIIIlIlI) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(lIIllllIIIIlIlI);
        } catch (ClassNotFoundException lIIllllIIIIlIII) {
            throw new NoClassDefFoundError().initCause(lIIllllIIIIlIII);
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 1569;
        sArr[1] = -23447;
        sArr[2] = -12824;
        sArr[3] = -14242;
        sArr[4] = -31633;
        sArr[5] = 2115;
        sArr[6] = 11844;
        sArr[7] = 29309;
        sArr[8] = -6549;
        sArr[9] = -16170;
        sArr[10] = 21438;
        sArr[11] = -5483;
        sArr[12] = 4117;
        sArr[13] = 492;
        sArr[14] = -30443;
        sArr[15] = -6347;
        sArr[16] = -12758;
        sArr[17] = 21678;
        sArr[18] = 22063;
        sArr[19] = 16482;
        sArr[20] = -5003;
        sArr[21] = 45;
        sArr[22] = -18974;
        sArr[23] = -19941;
        sArr[24] = 5745;
        sArr[25] = 18720;
        sArr[26] = 21445;
        sArr[27] = -21861;
        sArr[28] = -20453;
        sArr[29] = -11812;
        sArr[30] = -32492;
        sArr[31] = -220;
        sArr[32] = 5689;
        sArr[33] = -25441;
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
