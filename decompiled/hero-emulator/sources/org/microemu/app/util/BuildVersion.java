package org.microemu.app.util;

import emu.cK968;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/util/BuildVersion.class */
public class BuildVersion {
    public static /* synthetic */ Class a;
    private static short[] fD = new short[168];

    static {
        mS_i0(fD);
    }

    public static String getVersion() throws Throwable {
        Class clsA;
        Class clsA2;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (a == null) {
            clsA = a(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688132, ((cK968.K[4] + 520) ^ 94) - 903645098));
            a = clsA;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            clsA = a;
        }
        InputStream llIllIlllIIIllI = clsA.getResourceAsStream(mS(cK968.K[14] - 586648906, cK968.K[5] - 1168746754, cK968.K[4] - 903643325));
        if (llIllIlllIIIllI != null) {
            Properties properties = new Properties();
            try {
                properties.load(llIllIlllIIIllI);
                String property = properties.getProperty(mS(cK968.K[7] ^ 249687354, ((cK968.K[12] ^ 401) + 864) ^ 1055414146, ((cK968.K[6] + 244) ^ 242) - 368080000));
                String llIllIlllIIlIll = property;
                if (property != null) {
                    String property2 = properties.getProperty(mS(((cK968.K[6] + 388) ^ 247) - 368122203, (-1518186677) + cK968.K[9], cK968.K[3] ^ 954797039));
                    if (property2 != null) {
                        llIllIlllIIlIll = llIllIlllIIlIll + mS(cK968.K[13] - 570463677, ((cK968.K[2] + 714) ^ 165) - 1318589270, cK968.K[12] ^ 1055453955) + property2;
                    }
                    String llIllIlllIIlIll2 = llIllIlllIIlIll;
                    IOUtils.closeQuietly(llIllIlllIIIllI);
                    return llIllIlllIIlIll2;
                }
                IOUtils.closeQuietly(llIllIlllIIIllI);
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (IOException e) {
                IOUtils.closeQuietly(llIllIlllIIIllI);
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (Throwable th) {
                IOUtils.closeQuietly(llIllIlllIIIllI);
                throw th;
            }
        }
        if (a == null) {
            clsA2 = a(mS(cK968.K[9] - 1518186691, ((cK968.K[9] ^ 808) + 936) ^ 1518188465, ((cK968.K[0] + 194) ^ 441) - 1240712031));
            a = clsA2;
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            clsA2 = a;
        }
        InputStream resourceAsStream = clsA2.getResourceAsStream(mS((-570463676) + cK968.K[13], cK968.K[6] ^ 368121839, ((cK968.K[15] ^ 262) + 4) ^ 503772167));
        if (resourceAsStream != null) {
            Properties llIllIlllIIIlll = new Properties();
            try {
                llIllIlllIIIlll.load(resourceAsStream);
                String llIllIlllIIlIII = llIllIlllIIIlll.getProperty(mS(((cK968.K[7] ^ 553) + 602) ^ 249688368, ((cK968.K[15] ^ 799) + 720) ^ 503729917, ((cK968.K[10] ^ 391) + 502) ^ 221340006));
                if (llIllIlllIIlIII != null) {
                    IOUtils.closeQuietly(resourceAsStream);
                    return llIllIlllIIlIII;
                }
                IOUtils.closeQuietly(resourceAsStream);
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (IOException e2) {
                IOUtils.closeQuietly(resourceAsStream);
                int i7 = cK968.K[1];
                if (((i7 * (i7 + 1)) & 1) != 0) {
                    throw null;
                }
            } catch (Throwable th2) {
                IOUtils.closeQuietly(resourceAsStream);
                throw th2;
            }
        }
        return mS(((cK968.K[5] ^ 574) + 734) ^ 1168747858, cK968.K[7] ^ 249687422, ((cK968.K[7] + 201) ^ 595) - 249641859);
    }

    public static Class a(String llIllIllIlllIlI) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(llIllIllIlllIlI);
        } catch (ClassNotFoundException llIllIllIlllIll) {
            throw new NoClassDefFoundError().initCause(llIllIllIlllIll);
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -25037;
        sArr[1] = -7083;
        sArr[2] = 24050;
        sArr[3] = 24647;
        sArr[4] = 19548;
        sArr[5] = 30816;
        sArr[6] = -16839;
        sArr[7] = -32103;
        sArr[8] = 7799;
        sArr[9] = -10006;
        sArr[10] = -29750;
        sArr[11] = -17759;
        sArr[12] = 22571;
        sArr[13] = 14896;
        sArr[14] = 8579;
        sArr[15] = -26753;
        sArr[16] = 5694;
        sArr[17] = 23686;
        sArr[18] = 17925;
        sArr[19] = -10182;
        sArr[20] = -15277;
        sArr[21] = -16275;
        sArr[22] = 13863;
        sArr[23] = 14953;
        sArr[24] = -20921;
        sArr[25] = 4346;
        sArr[26] = 17306;
        sArr[27] = 8818;
        sArr[28] = -28679;
        sArr[29] = 8736;
        sArr[30] = -18093;
        sArr[31] = -8337;
        sArr[32] = -25076;
        sArr[33] = 1142;
        sArr[34] = 30193;
        sArr[35] = 8215;
        sArr[36] = 9248;
        sArr[37] = -22434;
        sArr[38] = -31243;
        sArr[39] = -23979;
        sArr[40] = -14676;
        sArr[41] = 30815;
        sArr[42] = 15209;
        sArr[43] = -19795;
        sArr[44] = 26438;
        sArr[45] = 16727;
        sArr[46] = -28128;
        sArr[47] = -8128;
        sArr[48] = 30515;
        sArr[49] = -23303;
        sArr[50] = -6910;
        sArr[51] = 24837;
        sArr[52] = -4848;
        sArr[53] = -32536;
        sArr[54] = -21147;
        sArr[55] = 13094;
        sArr[56] = -24836;
        sArr[57] = -8093;
        sArr[58] = -25735;
        sArr[59] = -7490;
        sArr[60] = -14506;
        sArr[61] = -5817;
        sArr[62] = 10800;
        sArr[63] = -16338;
        sArr[64] = 16195;
        sArr[65] = 9449;
        sArr[66] = -25326;
        sArr[67] = -12043;
        sArr[68] = 17664;
        sArr[69] = 28920;
        sArr[70] = -683;
        sArr[71] = 10869;
        sArr[72] = -2485;
        sArr[73] = -28492;
        sArr[74] = -9232;
        sArr[75] = 23093;
        sArr[76] = 12239;
        sArr[77] = -5666;
        sArr[78] = -11865;
        sArr[79] = -20641;
        sArr[80] = -14766;
        sArr[81] = -27560;
        sArr[82] = 17865;
        sArr[83] = 2188;
        sArr[84] = 21585;
        sArr[85] = -1935;
        sArr[86] = -29268;
        sArr[87] = -11649;
        sArr[88] = -6587;
        sArr[89] = 8438;
        sArr[90] = 21544;
        sArr[91] = 23151;
        sArr[92] = -28773;
        sArr[93] = -20078;
        sArr[94] = 24953;
        sArr[95] = -14486;
        sArr[96] = 28302;
        sArr[97] = 15460;
        sArr[98] = -8771;
        sArr[99] = -3934;
        sArr[100] = 9404;
        sArr[101] = 24754;
        sArr[102] = 28047;
        sArr[103] = -32016;
        sArr[104] = -22731;
        sArr[105] = 161;
        sArr[106] = 15243;
        sArr[107] = -17672;
        sArr[108] = -18557;
        sArr[109] = -24190;
        sArr[110] = 16859;
        sArr[111] = 16347;
        sArr[112] = -6402;
        sArr[113] = 15636;
        sArr[114] = 13763;
        sArr[115] = 28816;
        sArr[116] = 23722;
        sArr[117] = -3902;
        sArr[118] = 15747;
        sArr[119] = 25280;
        sArr[120] = 1798;
        sArr[121] = -12111;
        sArr[122] = 23401;
        sArr[123] = 29384;
        sArr[124] = 26452;
        sArr[125] = 8563;
        sArr[126] = 25002;
        sArr[127] = 30664;
        sArr[128] = 9935;
        sArr[129] = -31419;
        sArr[130] = -10816;
        sArr[131] = 6273;
        sArr[132] = 13466;
        sArr[133] = 24786;
        sArr[134] = -23179;
        sArr[135] = 8912;
        sArr[136] = -22760;
        sArr[137] = 6337;
        sArr[138] = 17273;
        sArr[139] = 15064;
        sArr[140] = -14492;
        sArr[141] = 20835;
        sArr[142] = 25018;
        sArr[143] = -2120;
        sArr[144] = 20191;
        sArr[145] = 13621;
        sArr[146] = 9680;
        sArr[147] = 31603;
        sArr[148] = 20361;
        sArr[149] = 23397;
        sArr[150] = 14054;
        sArr[151] = -30305;
        sArr[152] = 25957;
        sArr[153] = 23502;
        sArr[154] = 26954;
        sArr[155] = 16679;
        sArr[156] = 25779;
        sArr[157] = -11564;
        sArr[158] = 2454;
        sArr[159] = 22418;
        sArr[160] = -29315;
        sArr[161] = 1855;
        sArr[162] = -18756;
        sArr[163] = -15437;
        sArr[164] = -4154;
        sArr[165] = -10034;
        sArr[166] = 21831;
        sArr[167] = 25352;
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
