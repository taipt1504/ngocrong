package emu;

import org.microemu.app.ui.Message;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_aZ.class */
public final class class_aZ implements Runnable {
    public final /* synthetic */ String a;
    private static short[] fD = new short[58];

    static {
        mS_i0(fD);
    }

    public class_aZ(class_aY lIIIIlIIIlIllII, String lIIIIlIIIlIlIll) {
        this.a = lIIIIlIIIlIlIll;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            Message.info(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688156, ((cK968.K[4] + 520) ^ 94) - 903644386) + this.a);
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -12796;
        sArr[1] = 31884;
        sArr[2] = 1533;
        sArr[3] = 12351;
        sArr[4] = 19530;
        sArr[5] = -12190;
        sArr[6] = -6623;
        sArr[7] = 16992;
        sArr[8] = -29106;
        sArr[9] = -18185;
        sArr[10] = -29773;
        sArr[11] = -1416;
        sArr[12] = -32752;
        sArr[13] = 20993;
        sArr[14] = -1686;
        sArr[15] = 22375;
        sArr[16] = -31210;
        sArr[17] = -2948;
        sArr[18] = -20969;
        sArr[19] = 28720;
        sArr[20] = -7109;
        sArr[21] = 20593;
        sArr[22] = 9748;
        sArr[23] = 31343;
        sArr[24] = 9823;
        sArr[25] = -28408;
        sArr[26] = -29776;
        sArr[27] = -7481;
        sArr[28] = 12131;
        sArr[29] = 26994;
        sArr[30] = -13767;
        sArr[31] = -10153;
        sArr[32] = -6426;
        sArr[33] = 15532;
        sArr[34] = 21799;
        sArr[35] = 28960;
        sArr[36] = 1321;
        sArr[37] = 22785;
        sArr[38] = -6782;
        sArr[39] = 29503;
        sArr[40] = -6483;
        sArr[41] = 6168;
        sArr[42] = 9086;
        sArr[43] = -7465;
        sArr[44] = -24717;
        sArr[45] = -28318;
        sArr[46] = 585;
        sArr[47] = 12356;
        sArr[48] = -24841;
        sArr[49] = -871;
        sArr[50] = -10954;
        sArr[51] = -5875;
        sArr[52] = -6886;
        sArr[53] = 22803;
        sArr[54] = -2700;
        sArr[55] = 13133;
        sArr[56] = -2370;
        sArr[57] = -20441;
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
