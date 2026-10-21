package org.microemu.log;

import emu.cK968;
import java.io.PrintStream;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/log/StdOutAppender.class */
public class StdOutAppender implements LoggerAppender {
    public static /* synthetic */ boolean enabled;
    private static short[] fD = new short[11];

    static {
        mS_i0(fD);
        enabled = true;
    }

    public static String formatLocation(StackTraceElement llllIIIlIlIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llllIIIlIlIIlII != null) {
            return llllIIIlIlIIlII.getClassName() + mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688167, ((cK968.K[4] + 520) ^ 94) - 903645469) + llllIIIlIlIIlII.getMethodName() + mS(cK968.K[14] - 586648939, cK968.K[5] - 1168746790, cK968.K[4] - 903644974) + llllIIIlIlIIlII.getFileName() + mS(cK968.K[7] ^ 249687423, ((cK968.K[12] ^ 401) + 864) ^ 1055414158, ((cK968.K[6] + 244) ^ 242) - 368078685) + llllIIIlIlIIlII.getLineNumber() + mS(((cK968.K[6] + 388) ^ 247) - 368122284, (-1518186690) + cK968.K[9], cK968.K[3] ^ 954795587);
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return "";
    }

    @Override // org.microemu.log.LoggerAppender
    public void append(LoggingEvent llllIIIlIIllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (enabled) {
            PrintStream llllIIIlIIllllI = System.out;
            if (llllIIIlIIllIlI.getLevel() == ((cK968.K[11] + 249) ^ 885) - 790947331) {
                llllIIIlIIllllI = System.err;
            }
            String llllIIIlIIlllIl = llllIIIlIIllIlI.hasData() ? mS(cK968.K[4] ^ 903688162, ((cK968.K[4] + 520) ^ 94) - 903688622, cK968.K[14] - 586605874) + llllIIIlIIllIlI.getFormatedData() + mS(cK968.K[5] - 1168746785, cK968.K[4] - 903688165, cK968.K[7] ^ 249644300) : "";
            String location = formatLocation(llllIIIlIIllIlI.getLocation());
            String llllIIIlIIlllII = location;
            if (location.length() > 0) {
                llllIIIlIIlllII = mS(((cK968.K[12] ^ 401) + 864) ^ 1055414152, ((cK968.K[6] + 244) ^ 242) - 368121910, ((cK968.K[6] + 388) ^ 247) - 368078816) + llllIIIlIIlllII;
            }
            llllIIIlIIllllI.println(llllIIIlIIllIlI.getMessage() + llllIIIlIIlllIl + llllIIIlIIlllII);
            if (llllIIIlIIllIlI.getThrowable() != null) {
                llllIIIlIIllIlI.getThrowable().printStackTrace(llllIIIlIIllllI);
            }
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 15909;
        sArr[1] = -9122;
        sArr[2] = 32206;
        sArr[3] = 20531;
        sArr[4] = -7105;
        sArr[5] = 10262;
        sArr[6] = -14849;
        sArr[7] = -15835;
        sArr[8] = -20871;
        sArr[9] = 28913;
        sArr[10] = 25569;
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
