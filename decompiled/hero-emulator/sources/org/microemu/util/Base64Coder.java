package org.microemu.util;

import emu.cK968;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/util/Base64Coder.class */
public class Base64Coder {
    public static /* synthetic */ byte[] b;
    public static /* synthetic */ char[] a;
    private static short[] fD = new short[102];

    public static byte[] decode(char[] cArr) {
        int i;
        int i2;
        char c;
        char c2;
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int length = cArr.length;
        int i4 = length;
        if (length % (((cK968.K[11] + 249) ^ 885) - 790947331) != 0) {
            throw new IllegalArgumentException(mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688563, cK968.K[14] - 586604901));
        }
        while (i4 > 0 && cArr[i4 - (cK968.K[5] - 1168746790)] == cK968.K[4] - 903688105) {
            i4--;
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        }
        int i6 = (i4 * (cK968.K[7] ^ 249687422)) / (((cK968.K[12] ^ 401) + 864) ^ 1055414155);
        byte[] bArr = new byte[i6];
        int i7 = ((cK968.K[6] + 244) ^ 242) - 368121914;
        int i8 = ((cK968.K[6] + 388) ^ 247) - 368122287;
        while (i7 < i4) {
            int i9 = i7;
            int i10 = i7 + 1;
            char c3 = cArr[i9];
            i7 = i10 + 1;
            char c4 = cArr[i10];
            if (i7 < i4) {
                i7++;
                c2 = cArr[i7];
                int i11 = cK968.K[1];
                if (((i11 * (i11 + 1)) & 1) != 0) {
                    i = c2;
                    throw null;
                }
            } else {
                i = (-1518186626) + cK968.K[9];
            }
            i = c2;
            int i12 = i;
            if (i7 < i4) {
                int i13 = i7;
                i7++;
                c = cArr[i13];
                int i14 = cK968.K[1];
                if (((i14 * (i14 + 1)) & 1) != 0) {
                    i2 = c;
                    throw null;
                }
            } else {
                i2 = cK968.K[3] ^ 954838528;
            }
            i2 = c;
            int i15 = i2;
            if (c3 > cK968.K[13] - 570463648 || c4 > ((cK968.K[2] + 714) ^ 165) - 1318589144 || i12 > (cK968.K[12] ^ 1055413697) || i15 > cK968.K[9] - 1518186564) {
                throw new IllegalArgumentException(mS(((cK968.K[7] + 201) ^ 595) - 249687000, cK968.K[13] - 570463734, ((cK968.K[2] + 110) ^ 745) - 1318547491));
            }
            byte b2 = b[c3];
            byte b3 = b[c4];
            byte b4 = b[i12 == true ? 1 : 0];
            byte b5 = b[i15 == true ? 1 : 0];
            if (b2 < 0 || b3 < 0 || b4 < 0 || b5 < 0) {
                throw new IllegalArgumentException(mS(((cK968.K[10] ^ 391) + 502) ^ 221372032, ((cK968.K[5] ^ 574) + 734) ^ 1168747998, cK968.K[7] ^ 249646625));
            }
            int i16 = (b2 << (((cK968.K[9] ^ 808) + 936) ^ 1518188433)) | (b3 >>> (((cK968.K[0] + 194) ^ 441) - 1240755553));
            int i17 = ((b3 & ((-570463760) + cK968.K[13])) << (cK968.K[6] ^ 368121808)) | (b4 >>> (((cK968.K[15] ^ 262) + 4) ^ 503729717));
            int i18 = ((b4 & (((cK968.K[7] ^ 553) + 602) ^ 249688493)) << (((cK968.K[15] ^ 799) + 720) ^ 503729916)) | b5;
            int i19 = i8;
            i8++;
            bArr[i19] = (byte) i16;
            if (i8 < i6) {
                i8++;
                bArr[i8] = (byte) i17;
            }
            if (i8 < i6) {
                int i20 = i8;
                i8++;
                bArr[i20] = (byte) i18;
                int i21 = cK968.K[1];
                if (((i21 * (i21 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
        return bArr;
    }

    public static String encode(String lllIIIllIIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new String(encode(lllIIIllIIIlII.getBytes()));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    static {
        mS_i0(fD);
        a = new char[64];
        int lllIIIIlllIlIl = 0;
        char lllIIIIlllIlII = 'A';
        while (lllIIIIlllIlII <= 'Z') {
            int i = lllIIIIlllIlIl;
            lllIIIIlllIlIl++;
            char c = lllIIIIlllIlII;
            lllIIIIlllIlII = (char) (lllIIIIlllIlII + 1);
            a[i] = c;
        }
        char lllIIIIlllIlII2 = 'a';
        while (lllIIIIlllIlII2 <= 'z') {
            int i2 = lllIIIIlllIlIl;
            lllIIIIlllIlIl++;
            char c2 = lllIIIIlllIlII2;
            lllIIIIlllIlII2 = (char) (lllIIIIlllIlII2 + 1);
            a[i2] = c2;
        }
        char lllIIIIlllIlII3 = '0';
        while (lllIIIIlllIlII3 <= '9') {
            int i3 = lllIIIIlllIlIl;
            lllIIIIlllIlIl++;
            char c3 = lllIIIIlllIlII3;
            lllIIIIlllIlII3 = (char) (lllIIIIlllIlII3 + 1);
            a[i3] = c3;
        }
        a[lllIIIIlllIlIl] = '+';
        a[lllIIIIlllIlIl + 1] = '/';
        b = new byte[128];
        for (int lllIIIIlllIlIl2 = 0; lllIIIIlllIlIl2 < b.length; lllIIIIlllIlIl2++) {
            b[lllIIIIlllIlIl2] = -1;
        }
        for (int lllIIIIlllIlIl3 = 0; lllIIIIlllIlIl3 < 64; lllIIIIlllIlIl3++) {
            b[a[lllIIIIlllIlIl3]] = (byte) lllIIIIlllIlIl3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static char[] encode(byte[] bArr) {
        int i;
        int i2;
        char c;
        char c2;
        char c3;
        char c4;
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int length = bArr.length;
        int i4 = ((length << (((cK968.K[11] + 249) ^ 885) - 790947333)) + (cK968.K[4] ^ 903688164)) / (((cK968.K[4] + 520) ^ 94) - 903688621);
        char[] cArr = new char[((length + (cK968.K[14] - 586648938)) / (cK968.K[5] - 1168746788)) << (cK968.K[4] - 903688164)];
        int i5 = cK968.K[7] ^ 249687421;
        int i6 = ((cK968.K[12] ^ 401) + 864) ^ 1055414159;
        while (i5 < length) {
            int i7 = i5;
            i5++;
            int i8 = bArr[i7] & (((cK968.K[6] + 244) ^ 242) - 368121659);
            if (i5 < length) {
                i5++;
                i = bArr[i5] & (((cK968.K[6] + 388) ^ 247) - 368122032);
                int i9 = cK968.K[1];
                if (((i9 * (i9 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i = (-1518186691) + cK968.K[9];
            }
            int i10 = i;
            if (i5 < length) {
                int i11 = i5;
                i5++;
                i2 = bArr[i11] & (cK968.K[3] ^ 954838718);
                int i12 = cK968.K[1];
                if (((i12 * (i12 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i2 = cK968.K[13] - 570463775;
            }
            int i13 = i2;
            int i14 = i8 >>> (((cK968.K[2] + 714) ^ 165) - 1318589269);
            int i15 = ((i8 & (cK968.K[12] ^ 1055413693)) << (cK968.K[9] - 1518186687)) | (i10 >>> (((cK968.K[9] ^ 808) + 936) ^ 1518188439));
            int i16 = ((i10 & (((cK968.K[0] + 194) ^ 441) - 1240755542)) << ((-570463773) + cK968.K[13])) | (i13 >>> (cK968.K[6] ^ 368121810));
            int i17 = i13 & (((cK968.K[15] ^ 262) + 4) ^ 503729672);
            int i18 = i6;
            int i19 = i6 + 1;
            cArr[i18] = a[i14];
            int i20 = i19 + 1;
            cArr[i19] = a[i15];
            if (i20 < i4) {
                c4 = a[i16];
                int i21 = cK968.K[1];
                if (((i21 * (i21 + 1)) & 1) != 0) {
                    c = c4;
                    throw null;
                }
            } else {
                c = ((cK968.K[7] ^ 553) + 602) ^ 249688467;
            }
            c = c4;
            cArr[i20] = c;
            int i22 = i20 + 1;
            if (i22 < i4) {
                c3 = a[i17];
                int i23 = cK968.K[1];
                if (((i23 * (i23 + 1)) & 1) != 0) {
                    c2 = c3;
                    throw null;
                }
            } else {
                c2 = ((cK968.K[15] ^ 799) + 720) ^ 503729863;
            }
            c2 = c3;
            cArr[i22] = c2;
            i6 = i22 + 1;
            int i24 = cK968.K[1];
            if (((i24 * (i24 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return cArr;
    }

    public static String decode(String lllIIIlIlIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new String(decode(lllIIIlIlIIIll.toCharArray()));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -29182;
        sArr[1] = 17541;
        sArr[2] = 7682;
        sArr[3] = 4153;
        sArr[4] = -29620;
        sArr[5] = 26736;
        sArr[6] = -20953;
        sArr[7] = -28054;
        sArr[8] = 24135;
        sArr[9] = -5892;
        sArr[10] = -1125;
        sArr[11] = 8817;
        sArr[12] = -18439;
        sArr[13] = 544;
        sArr[14] = 6485;
        sArr[15] = -12431;
        sArr[16] = 28174;
        sArr[17] = -15242;
        sArr[18] = -25067;
        sArr[19] = -20438;
        sArr[20] = -11197;
        sArr[21] = -30593;
        sArr[22] = 1558;
        sArr[23] = 19065;
        sArr[24] = -4523;
        sArr[25] = 8458;
        sArr[26] = 7082;
        sArr[27] = 10881;
        sArr[28] = 2057;
        sArr[29] = 2576;
        sArr[30] = 10597;
        sArr[31] = 30559;
        sArr[32] = 19996;
        sArr[33] = -858;
        sArr[34] = 9509;
        sArr[35] = 22810;
        sArr[36] = 5427;
        sArr[37] = 10509;
        sArr[38] = -6778;
        sArr[39] = 29513;
        sArr[40] = 28324;
        sArr[41] = -26609;
        sArr[42] = -27781;
        sArr[43] = -30000;
        sArr[44] = 12122;
        sArr[45] = 8569;
        sArr[46] = -21964;
        sArr[47] = 2130;
        sArr[48] = -14611;
        sArr[49] = -29533;
        sArr[50] = 19764;
        sArr[51] = -7929;
        sArr[52] = 11554;
        sArr[53] = -14054;
        sArr[54] = 1399;
        sArr[55] = 27482;
        sArr[56] = -26954;
        sArr[57] = 22559;
        sArr[58] = 27533;
        sArr[59] = 2786;
        sArr[60] = -8342;
        sArr[61] = 20904;
        sArr[62] = -9856;
        sArr[63] = 8064;
        sArr[64] = 13989;
        sArr[65] = -23493;
        sArr[66] = -2602;
        sArr[67] = -10081;
        sArr[68] = -25414;
        sArr[69] = -32664;
        sArr[70] = 32171;
        sArr[71] = 29286;
        sArr[72] = -29140;
        sArr[73] = -28457;
        sArr[74] = 25615;
        sArr[75] = 6742;
        sArr[76] = -18462;
        sArr[77] = 2457;
        sArr[78] = 14670;
        sArr[79] = -18576;
        sArr[80] = -4491;
        sArr[81] = 7273;
        sArr[82] = 28133;
        sArr[83] = 12431;
        sArr[84] = -31576;
        sArr[85] = 12408;
        sArr[86] = 3481;
        sArr[87] = 23160;
        sArr[88] = -25026;
        sArr[89] = 12519;
        sArr[90] = -29664;
        sArr[91] = 8805;
        sArr[92] = 26609;
        sArr[93] = 14730;
        sArr[94] = -28321;
        sArr[95] = 24411;
        sArr[96] = 7812;
        sArr[97] = -17320;
        sArr[98] = -2571;
        sArr[99] = 6300;
        sArr[100] = -27497;
        sArr[101] = -6135;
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
