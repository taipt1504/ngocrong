package org.microemu.util;

import emu.cK968;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/util/JadMidletEntry.class */
public class JadMidletEntry {
    public /* synthetic */ String b;
    public /* synthetic */ String c;
    public /* synthetic */ String a;
    private static short[] fD = new short[1];

    static {
        mS_i0(fD);
    }

    public JadMidletEntry(String lIllIIIlIlIlIlI, String lIllIIIlIlIlIIl, String lIllIIIlIlIlIII) {
        this.a = lIllIIIlIlIlIlI;
        this.b = lIllIIIlIlIlIIl;
        this.c = lIllIIIlIlIlIII;
    }

    public String getClassName() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.c;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public String toString() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a + mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688167, ((cK968.K[4] + 520) ^ 94) - 903645469) + this.b + mS(cK968.K[14] - 586648940, cK968.K[5] - 1168746790, cK968.K[4] - 903645011) + this.c;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public String getName() {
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
        sArr[0] = 5669;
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
