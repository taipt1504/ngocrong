package javax.microedition.lcdui;

import emu.cK968;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/Spacer.class */
public class Spacer extends Item {
    private static short[] fD = new short[62];

    @Override // javax.microedition.lcdui.Item
    public void addCommand(Command command) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            throw new IllegalStateException(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688134, ((cK968.K[4] + 520) ^ 94) - 903644880));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    static {
        mS_i0(fD);
    }

    public void setMinimumSize(int lllIllIllllll, int lllIllIlllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (lllIllIllllll < 0 || lllIllIlllllI < 0) {
            throw new IllegalArgumentException();
        }
    }

    public Spacer(int lllIlllIIllIl, int lllIlllIIllII) {
        super((String) null);
        setMinimumSize(lllIlllIIllIl, lllIlllIIllII);
    }

    @Override // javax.microedition.lcdui.Item
    public void setLabel(String str) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            throw new IllegalStateException(mS(((cK968.K[11] + 249) ^ 885) - 790947303, cK968.K[4] ^ 903688184, ((cK968.K[4] + 520) ^ 94) - 903643990));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Item
    public void setDefaultCommand(Command command) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            throw new IllegalStateException(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688134, ((cK968.K[4] + 520) ^ 94) - 903644880));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Item
    public int paint(Graphics graphics) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 20021;
        sArr[1] = 9307;
        sArr[2] = -16916;
        sArr[3] = -1969;
        sArr[4] = -934;
        sArr[5] = 28754;
        sArr[6] = 30257;
        sArr[7] = 27280;
        sArr[8] = -2434;
        sArr[9] = -30489;
        sArr[10] = -9309;
        sArr[11] = -1432;
        sArr[12] = 22530;
        sArr[13] = 31249;
        sArr[14] = -1702;
        sArr[15] = 22394;
        sArr[16] = 28167;
        sArr[17] = -31605;
        sArr[18] = 13818;
        sArr[19] = 8255;
        sArr[20] = 23626;
        sArr[21] = -12190;
        sArr[22] = -8673;
        sArr[23] = -23966;
        sArr[24] = -12722;
        sArr[25] = 22775;
        sArr[26] = 23475;
        sArr[27] = -30088;
        sArr[28] = -8176;
        sArr[29] = -28159;
        sArr[30] = 20842;
        sArr[31] = 16234;
        sArr[32] = -25072;
        sArr[33] = 5239;
        sArr[34] = -29160;
        sArr[35] = -22485;
        sArr[36] = -21442;
        sArr[37] = 126;
        sArr[38] = 1557;
        sArr[39] = 14956;
        sArr[40] = -22950;
        sArr[41] = -18165;
        sArr[42] = -5201;
        sArr[43] = 10884;
        sArr[44] = -30714;
        sArr[45] = -30195;
        sArr[46] = 2614;
        sArr[47] = -30634;
        sArr[48] = -16669;
        sArr[49] = -19289;
        sArr[50] = 1318;
        sArr[51] = 28955;
        sArr[52] = 3374;
        sArr[53] = -24306;
        sArr[54] = -21117;
        sArr[55] = -3266;
        sArr[56] = -6486;
        sArr[57] = 6171;
        sArr[58] = 4991;
        sArr[59] = 6867;
        sArr[60] = 26455;
        sArr[61] = -30338;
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
