package emu;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/XMLParseException.class */
public final class XMLParseException extends RuntimeException {
    private static short[] fD = new short[81];

    static {
        mS_i0(fD);
    }

    public XMLParseException(String llIIIllIIlIlIII, int llIIIllIIlIIlll, String llIIIllIIlIIllI) {
        super(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688128, ((cK968.K[4] + 520) ^ 94) - 903645022) + (llIIIllIIlIlIII == null ? mS(cK968.K[14] - 586648902, cK968.K[5] - 1168746773, cK968.K[4] - 903643538) : mS(cK968.K[7] ^ 249687365, ((cK968.K[12] ^ 401) + 864) ^ 1055414157, ((cK968.K[6] + 244) ^ 242) - 368080764) + llIIIllIIlIlIII + mS(((cK968.K[6] + 388) ^ 247) - 368122229, (-1518186683) + cK968.K[9], cK968.K[3] ^ 954797627)) + mS(cK968.K[13] - 570463709, ((cK968.K[2] + 714) ^ 165) - 1318589258, cK968.K[12] ^ 1055455167) + llIIIllIIlIIlll + mS(cK968.K[9] - 1518186612, ((cK968.K[9] ^ 808) + 936) ^ 1518188433, ((cK968.K[0] + 194) ^ 441) - 1240713812) + llIIIllIIlIIllI);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -31184;
        sArr[1] = -17320;
        sArr[2] = -23047;
        sArr[3] = 28749;
        sArr[4] = -15265;
        sArr[5] = 22622;
        sArr[6] = 22067;
        sArr[7] = 10892;
        sArr[8] = -4486;
        sArr[9] = 20713;
        sArr[10] = 27598;
        sArr[11] = 12964;
        sArr[12] = -8156;
        sArr[13] = -1491;
        sArr[14] = -16042;
        sArr[15] = 6006;
        sArr[16] = -29183;
        sArr[17] = 11399;
        sArr[18] = 13832;
        sArr[19] = -4034;
        sArr[20] = -7091;
        sArr[21] = 30829;
        sArr[22] = -10712;
        sArr[23] = 31323;
        sArr[24] = 13897;
        sArr[25] = -5892;
        sArr[26] = -15462;
        sArr[27] = -3469;
        sArr[28] = 20471;
        sArr[29] = -15842;
        sArr[30] = 22869;
        sArr[31] = 32613;
        sArr[32] = 13842;
        sArr[33] = -5000;
        sArr[34] = -14827;
        sArr[35] = 2092;
        sArr[36] = 29757;
        sArr[37] = 20607;
        sArr[38] = -23089;
        sArr[39] = 12840;
        sArr[40] = 11886;
        sArr[41] = -28391;
        sArr[42] = 17362;
        sArr[43] = -9577;
        sArr[44] = -6107;
        sArr[45] = -28125;
        sArr[46] = 8466;
        sArr[47] = -8434;
        sArr[48] = -18887;
        sArr[49] = 23691;
        sArr[50] = 30248;
        sArr[51] = 30799;
        sArr[52] = -23222;
        sArr[53] = 22822;
        sArr[54] = -705;
        sArr[55] = -32008;
        sArr[56] = 28197;
        sArr[57] = -3954;
        sArr[58] = -11288;
        sArr[59] = 10801;
        sArr[60] = 22469;
        sArr[61] = 27100;
        sArr[62] = -18013;
        sArr[63] = 12211;
        sArr[64] = 1720;
        sArr[65] = 25710;
        sArr[66] = 19864;
        sArr[67] = 8301;
        sArr[68] = -23417;
        sArr[69] = 24703;
        sArr[70] = 15840;
        sArr[71] = 701;
        sArr[72] = -4477;
        sArr[73] = -14100;
        sArr[74] = -21506;
        sArr[75] = 16965;
        sArr[76] = 16337;
        sArr[77] = 25040;
        sArr[78] = -13915;
        sArr[79] = -2208;
        sArr[80] = 22149;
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
