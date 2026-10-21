package org.microemu.app.classloader;

import emu.MethodVisitor;
import emu.cK968;
import emu.cj;
import emu.cl;
import java.util.HashMap;
import java.util.Map;
import org.microemu.log.Logger;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/classloader/ChangeCallsClassVisitor.class */
public class ChangeCallsClassVisitor extends cj {
    public static /* synthetic */ Class d;
    public /* synthetic */ InstrumentationConfig a;
    public static /* synthetic */ Class c;
    public static /* synthetic */ Map b;
    public static /* synthetic */ Class e;
    private static short[] fD = new short[206];

    public ChangeCallsClassVisitor(cl lllIIIlIlIIlIll, InstrumentationConfig lllIIIlIlIIlIlI) {
        super(lllIIIlIlIIlIll);
        this.a = lllIIIlIlIIlIlI;
    }

    static {
        mS_i0(fD);
        HashMap map = new HashMap();
        b = map;
        map.put(196653, mS(0, 3, 43193));
        b.put(196654, mS(3, 3, 43048));
        b.put(47, mS(6, 3, 43415));
        b.put(48, mS(9, 3, 43270));
        b.put(49, mS(12, 3, 43381));
        b.put(50, mS(15, 3, 43748));
    }

    public static Class a(String lllIIIlIIIllIIl) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(lllIIIlIIIllIIl);
        } catch (ClassNotFoundException lllIIIlIIIllIlI) {
            throw new NoClassDefFoundError().initCause(lllIIIlIIIllIlI);
        }
    }

    @Override // emu.cj, emu.cl
    public MethodVisitor visitMethod(int lllIIIlIIlIIlll, String lllIIIlIIlIIllI, String lllIIIlIIlIIlIl, String lllIIIlIIlIIlII, String[] lllIIIlIIlIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new ChangeCallsMethodVisitor(super.visitMethod(lllIIIlIIlIIlll, lllIIIlIIlIIllI, lllIIIlIIlIIlIl, lllIIIlIIlIIlII, lllIIIlIIlIIIll), this.a);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // emu.cj, emu.cl
    public void visit(int lllIIIlIIllllII, int lllIIIlIIlllIll, String lllIIIlIIlllIlI, String lllIIIlIIlllIIl, String lllIIIlIIlllIII, String[] lllIIIlIIllIlll) throws Throwable {
        Class clsA;
        Class clsA2;
        Class clsA3;
        String str;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (((((cK968.K[11] + 249) ^ 885) - 790947080) & lllIIIlIIllllII) >= (cK968.K[4] ^ 903688151)) {
            String str2 = (String) b.get(Integer.valueOf(lllIIIlIIllllII));
            StringBuilder sbAppend = new StringBuilder().append(mS(((cK968.K[4] + 520) ^ 94) - 903688606, cK968.K[14] - 586648919, cK968.K[5] - 1168702590)).append(lllIIIlIIlllIlI).append(mS(cK968.K[4] - 903688127, cK968.K[7] ^ 249687409, ((cK968.K[12] ^ 401) + 864) ^ 1055455624)).append(lllIIIlIIllllII);
            if (str2 == null) {
                str = "";
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                str = mS(((cK968.K[6] + 244) ^ 242) - 368121863, ((cK968.K[6] + 388) ^ 247) - 368122286, (-1518141649) + cK968.K[9]) + str2;
            }
            Logger.warn(sbAppend.append(str).toString());
        }
        if (this.a.isEnhanceThreadCreation()) {
            if (lllIIIlIIlllIII.equals(mS(cK968.K[3] ^ 954838645, cK968.K[13] - 570463759, ((cK968.K[2] + 714) ^ 165) - 1318548259))) {
                if (c == null) {
                    clsA3 = a(mS(cK968.K[12] ^ 1055413754, cK968.K[9] - 1518186657, ((cK968.K[9] ^ 808) + 936) ^ 1518146377));
                    c = clsA3;
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    clsA3 = c;
                }
                lllIIIlIIlllIII = ChangeCallsMethodVisitor.codeName(clsA3);
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (lllIIIlIIlllIII.equals(mS(((cK968.K[0] + 194) ^ 441) - 1240755455, (-570463760) + cK968.K[13], cK968.K[6] ^ 368160911))) {
                if (d == null) {
                    clsA2 = a(mS(((cK968.K[15] ^ 262) + 4) ^ 503729730, ((cK968.K[7] ^ 553) + 602) ^ 249688463, ((cK968.K[15] ^ 799) + 720) ^ 503772454));
                    d = clsA2;
                    int i5 = cK968.K[1];
                    if (((i5 * (i5 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    clsA2 = d;
                }
                lllIIIlIIlllIII = ChangeCallsMethodVisitor.codeName(clsA2);
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (lllIIIlIIlllIII.equals(mS(((cK968.K[10] ^ 391) + 502) ^ 221371947, ((cK968.K[5] ^ 574) + 734) ^ 1168748004, cK968.K[7] ^ 249647850))) {
                if (e == null) {
                    clsA = a(mS(((cK968.K[7] + 201) ^ 595) - 249686892, cK968.K[13] - 570463738, ((cK968.K[2] + 110) ^ 745) - 1318543315));
                    e = clsA;
                    int i7 = cK968.K[1];
                    if (((i7 * (i7 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    clsA = e;
                }
                lllIIIlIIlllIII = ChangeCallsMethodVisitor.codeName(clsA);
            }
        }
        super.visit(lllIIIlIIllllII, lllIIIlIIlllIll, lllIIIlIIlllIlI, lllIIIlIIlllIIl, lllIIIlIIlllIII, lllIIIlIIllIlll);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -27100;
        sArr[1] = -5014;
        sArr[2] = 30185;
        sArr[3] = -16334;
        sArr[4] = 31817;
        sArr[5] = -26587;
        sArr[6] = -27149;
        sArr[7] = 10804;
        sArr[8] = -22906;
        sArr[9] = -24369;
        sArr[10] = 23471;
        sArr[11] = 19074;
        sArr[12] = -10265;
        sArr[13] = 10762;
        sArr[14] = 20801;
        sArr[15] = 1839;
        sArr[16] = -16826;
        sArr[17] = -932;
        sArr[18] = 28142;
        sArr[19] = 12324;
        sArr[20] = 1077;
        sArr[21] = 10313;
        sArr[22] = -14840;
        sArr[23] = -17853;
        sArr[24] = -18791;
        sArr[25] = 2374;
        sArr[26] = 25477;
        sArr[27] = -32164;
        sArr[28] = 12251;
        sArr[29] = 27139;
        sArr[30] = -24244;
        sArr[31] = -4276;
        sArr[32] = 3681;
        sArr[33] = -27451;
        sArr[34] = -4610;
        sArr[35] = -16367;
        sArr[36] = 5156;
        sArr[37] = 4196;
        sArr[38] = 3579;
        sArr[39] = -11750;
        sArr[40] = -8610;
        sArr[41] = 273;
        sArr[42] = 9151;
        sArr[43] = 25224;
        sArr[44] = -12260;
        sArr[45] = 25107;
        sArr[46] = -1670;
        sArr[47] = 7949;
        sArr[48] = 24104;
        sArr[49] = -15238;
        sArr[50] = -23015;
        sArr[51] = -26612;
        sArr[52] = -15235;
        sArr[53] = -22443;
        sArr[54] = -31272;
        sArr[55] = 27283;
        sArr[56] = 28251;
        sArr[57] = 196;
        sArr[58] = 31804;
        sArr[59] = -11645;
        sArr[60] = -20569;
        sArr[61] = -9784;
        sArr[62] = -28292;
        sArr[63] = -22627;
        sArr[64] = 1698;
        sArr[65] = 19544;
        sArr[66] = 32211;
        sArr[67] = 188;
        sArr[68] = -25510;
        sArr[69] = 24698;
        sArr[70] = 23983;
        sArr[71] = 8810;
        sArr[72] = 20030;
        sArr[73] = -1809;
        sArr[74] = -17389;
        sArr[75] = -15768;
        sArr[76] = 8064;
        sArr[77] = 22953;
        sArr[78] = -30350;
        sArr[79] = 32626;
        sArr[80] = -10617;
        sArr[81] = 15467;
        sArr[82] = -23028;
        sArr[83] = -12129;
        sArr[84] = 5192;
        sArr[85] = -10102;
        sArr[86] = 17823;
        sArr[87] = -25992;
        sArr[88] = -14770;
        sArr[89] = 16637;
        sArr[90] = 19490;
        sArr[91] = -25993;
        sArr[92] = -14447;
        sArr[93] = -28263;
        sArr[94] = 18754;
        sArr[95] = -2207;
        sArr[96] = -31145;
        sArr[97] = -2916;
        sArr[98] = 13847;
        sArr[99] = -1904;
        sArr[100] = -5063;
        sArr[101] = -12263;
        sArr[102] = 11655;
        sArr[103] = 12896;
        sArr[104] = -4554;
        sArr[105] = -12065;
        sArr[106] = -15351;
        sArr[107] = -11680;
        sArr[108] = 60;
        sArr[109] = 4685;
        sArr[110] = -26326;
        sArr[111] = 18248;
        sArr[112] = -448;
        sArr[113] = -27517;
        sArr[114] = 22016;
        sArr[115] = 20599;
        sArr[116] = -13182;
        sArr[117] = -24428;
        sArr[118] = -4753;
        sArr[119] = 674;
        sArr[120] = 12010;
        sArr[121] = -20325;
        sArr[122] = -3253;
        sArr[123] = 25362;
        sArr[124] = -12378;
        sArr[125] = 8533;
        sArr[126] = -11876;
        sArr[127] = 22444;
        sArr[128] = -2383;
        sArr[129] = -21211;
        sArr[130] = 13730;
        sArr[131] = -1813;
        sArr[132] = -8980;
        sArr[133] = 10406;
        sArr[134] = 21855;
        sArr[135] = 6834;
        sArr[136] = -26888;
        sArr[137] = 14507;
        sArr[138] = 19289;
        sArr[139] = -27869;
        sArr[140] = -26699;
        sArr[141] = -1724;
        sArr[142] = 6572;
        sArr[143] = -26724;
        sArr[144] = 32449;
        sArr[145] = -746;
        sArr[146] = -2639;
        sArr[147] = -28456;
        sArr[148] = -2853;
        sArr[149] = 18615;
        sArr[150] = 19777;
        sArr[151] = 21154;
        sArr[152] = -28936;
        sArr[153] = -20319;
        sArr[154] = -7905;
        sArr[155] = -3742;
        sArr[156] = -8966;
        sArr[157] = 13067;
        sArr[158] = 31340;
        sArr[159] = -23414;
        sArr[160] = 7550;
        sArr[161] = 30533;
        sArr[162] = 30390;
        sArr[163] = 29625;
        sArr[164] = -4156;
        sArr[165] = -9317;
        sArr[166] = -26959;
        sArr[167] = 16754;
        sArr[168] = -6840;
        sArr[169] = 24;
        sArr[170] = -13436;
        sArr[171] = -23847;
        sArr[172] = -12493;
        sArr[173] = -11962;
        sArr[174] = 4619;
        sArr[175] = -30681;
        sArr[176] = 28450;
        sArr[177] = 1212;
        sArr[178] = 30009;
        sArr[179] = 28912;
        sArr[180] = -27397;
        sArr[181] = 18709;
        sArr[182] = 21845;
        sArr[183] = -25840;
        sArr[184] = -282;
        sArr[185] = -30677;
        sArr[186] = 29521;
        sArr[187] = -17752;
        sArr[188] = 30504;
        sArr[189] = 22839;
        sArr[190] = -21988;
        sArr[191] = 30743;
        sArr[192] = 14124;
        sArr[193] = -9044;
        sArr[194] = -17076;
        sArr[195] = -20255;
        sArr[196] = 7410;
        sArr[197] = 6439;
        sArr[198] = -27323;
        sArr[199] = -3296;
        sArr[200] = -10506;
        sArr[201] = -6087;
        sArr[202] = -1182;
        sArr[203] = -27976;
        sArr[204] = 10040;
        sArr[205] = -7769;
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
