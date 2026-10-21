package org.microemu.midp.media.audio;

import emu.cK968;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/midp/media/audio/ToneInfo.class */
public class ToneInfo {
    public /* synthetic */ int b;
    public /* synthetic */ int c;
    public /* synthetic */ int a;
    public /* synthetic */ int d;
    private static short[] fD = new short[48];

    public String toString() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688173, ((cK968.K[4] + 520) ^ 94) - 903645535) + getFrequency() + mS(cK968.K[14] - 586648929, cK968.K[5] - 1168746776, cK968.K[4] - 903644594) + getLengthOfTime() + mS(cK968.K[7] ^ 249687399, ((cK968.K[12] ^ 401) + 864) ^ 1055414146, ((cK968.K[6] + 244) ^ 242) - 368077825) + getSleepDelay() + mS(((cK968.K[6] + 388) ^ 247) - 368122248, (-1518186682) + cK968.K[9], cK968.K[3] ^ 954794127) + getVolume();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getSleepDelay() {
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

    public void setLengthOfTime(int lIIIlllllIIIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.c = lIIIlllllIIIllI;
        }
    }

    public ToneInfo() {
        setVolume(((cK968.K[11] + 249) ^ 885) - 790947235);
    }

    static {
        mS_i0(fD);
    }

    public void setFrequency(int lIIIlllllIllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.b = lIIIlllllIllIll;
        }
    }

    public void setSleepDelay(int lIIIlllllllIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a = lIIIlllllllIIll;
        }
    }

    public int getFrequency() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.b;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getLengthOfTime() {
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

    public int getVolume() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.d;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setVolume(int lIIIllllIlIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.d = lIIIllllIlIlllI;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 28192;
        sArr[1] = 19559;
        sArr[2] = 5608;
        sArr[3] = -4005;
        sArr[4] = -2962;
        sArr[5] = 28750;
        sArr[6] = -29117;
        sArr[7] = -23940;
        sArr[8] = 5738;
        sArr[9] = -30503;
        sArr[10] = 15297;
        sArr[11] = 27251;
        sArr[12] = 4106;
        sArr[13] = 16890;
        sArr[14] = -26269;
        sArr[15] = 5987;
        sArr[16] = 3702;
        sArr[17] = 27804;
        sArr[18] = 22062;
        sArr[19] = 22568;
        sArr[20] = -13260;
        sArr[21] = 8235;
        sArr[22] = -31224;
        sArr[23] = -32151;
        sArr[24] = 32445;
        sArr[25] = 10534;
        sArr[26] = -13430;
        sArr[27] = -28080;
        sArr[28] = 12263;
        sArr[29] = 25086;
        sArr[30] = -7871;
        sArr[31] = -28835;
        sArr[32] = 28243;
        sArr[33] = -6964;
        sArr[34] = -21021;
        sArr[35] = -32728;
        sArr[36] = -31695;
        sArr[37] = -26549;
        sArr[38] = -12794;
        sArr[39] = -26084;
        sArr[40] = 20067;
        sArr[41] = 279;
        sArr[42] = 15287;
        sArr[43] = 12942;
        sArr[44] = -10218;
        sArr[45] = -28131;
        sArr[46] = -30350;
        sArr[47] = -24826;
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
