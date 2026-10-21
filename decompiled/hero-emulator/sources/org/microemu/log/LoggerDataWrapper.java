package org.microemu.log;

import emu.cK968;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/log/LoggerDataWrapper.class */
public class LoggerDataWrapper {
    public /* synthetic */ String a;
    private static short[] fD = new short[1];

    public LoggerDataWrapper(Object llIlIlllIIIlIIl) {
        this.a = String.valueOf(llIlIlllIIIlIIl);
    }

    public LoggerDataWrapper(String llIlIllIllllIIl, String llIlIllIllllIII) {
        this.a = llIlIllIllllIIl + mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688167, ((cK968.K[4] + 520) ^ 94) - 903645469) + llIlIllIllllIII;
    }

    public LoggerDataWrapper(long llIlIlllIIIIIlI, long llIlIlllIIIIIIl) {
        this.a = llIlIlllIIIIIlI + mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688167, ((cK968.K[4] + 520) ^ 94) - 903645469) + llIlIlllIIIIIIl;
    }

    public LoggerDataWrapper(long llIlIlllIIIllIl) {
        this.a = String.valueOf(llIlIlllIIIllIl);
    }

    public LoggerDataWrapper(boolean llIlIlllIIlIlIl) {
        this.a = String.valueOf(llIlIlllIIlIlIl);
    }

    static {
        mS_i0(fD);
    }

    public String toString() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 20005;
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
