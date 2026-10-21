package nro;

import java.util.Random;

/* JADX INFO: renamed from: nro.ag, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/ag.class */
public final class C0007ag {
    public static final int dG;
    public static short[] b;
    public static boolean bj;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static Random f153b;
    public static short[] c;
    private static int[] aW;
    public static boolean bk;
    public static int[] aX;

    public static int b(int i, int i2) {
        int i3 = (aW[1] ^ dG) ^ dG;
        for (int i4 = (aW[2] ^ dG) ^ dG; i4 < ((aW[14] ^ dG) ^ dG); i4++) {
            i3 *= i;
        }
        return i3;
    }

    public static final int e(int i) {
        int iH = h(i);
        if (iH >= 0 && iH < ((aW[4] ^ dG) ^ dG)) {
            return b[iH];
        }
        if (iH < ((aW[4] ^ dG) ^ dG) || iH >= ((aW[7] ^ dG) ^ dG)) {
            return (iH < ((aW[7] ^ dG) ^ dG) || iH >= ((aW[8] ^ dG) ^ dG)) ? -b[((aW[9] ^ dG) ^ dG) - iH] : -b[iH - ((aW[7] ^ dG) ^ dG)];
        }
        return b[((aW[7] ^ dG) ^ dG) - iH];
    }

    public static void C(aA aAVar) {
        C0026az.a.b(aAVar, new StringBuffer().append(Y.b("\u000b\u001d\u000b\u0004\u0003E1\u0000\u0006\u0001\u001c\b\u0004\t\u0017\u001dUU")).append(C0014an.Z).toString(), (aW[10] ^ dG) ^ dG, (aW[11] ^ dG) ^ dG, (aW[2] ^ dG) ^ dG);
        C0026az.a.b(aAVar, new StringBuffer().append(Y.b("\u000b\u001d\u000b\u0004\u0003E?\u000e\u0018HN")).append(C0014an.ac).toString(), (aW[10] ^ dG) ^ dG, (aW[12] ^ dG) ^ dG, (aW[2] ^ dG) ^ dG);
    }

    public static int a(int i, int i2) {
        int iNextInt = i + f153b.nextInt(i2 - i);
        if (f153b.nextInt((aW[14] ^ dG) ^ dG) == 0) {
            iNextInt = -iNextInt;
        }
        return iNextInt;
    }

    private static void dp() {
        aW = new int[181];
        aW[0] = -" ".length();
        aW[1] = " ".length();
        aW[2] = ((((8 + 77) - 33) + 186) ^ (((40 + 166) - 199) + 169)) & (((130 ^ 167) ^ (67 ^ 56)) ^ (-" ".length()));
        aW[3] = (112 ^ 98) ^ (96 ^ 41);
        aW[4] = 214 ^ 140;
        aW[5] = (-" ".length()) & (-1) & Integer.MAX_VALUE;
        aW[6] = (111 ^ 39) ^ (40 ^ 106);
        aW[7] = ((52 + 96) - 102) + 134;
        aW[8] = (-3713) & 3982;
        aW[9] = (-((-19489) & 28341)) & (-23556) & 32767;
        aW[10] = "   ".length();
        aW[11] = (((11 + 148) - 130) + 213) ^ (((26 + 8) - (-10)) + 153);
        aW[12] = (14 ^ 91) ^ (46 ^ 48);
        aW[13] = 152 ^ 159;
        aW[14] = "  ".length();
        aW[15] = 80 ^ 66;
        aW[16] = 44 ^ 8;
        aW[17] = (149 ^ 198) ^ (250 ^ 159);
        aW[18] = (((76 + 25) - (-3)) + 54) ^ (((24 + 72) - 74) + 132);
        aW[19] = (((182 + 112) - 176) + 110) ^ (((74 + 73) - 142) + 158);
        aW[20] = 16 ^ 21;
        aW[21] = (49 ^ 46) ^ (113 ^ 55);
        aW[22] = (((37 + 178) - 158) + 125) ^ (((45 + 132) - 154) + 153);
        aW[23] = 96 ^ 11;
        aW[24] = 212 ^ 169;
        aW[25] = (57 ^ 6) ^ (34 ^ 21);
        aW[26] = ((99 + 117) - 96) + 23;
        aW[27] = (36 ^ 32) ^ (57 ^ 52);
        aW[28] = (((((55 + 102) - 83) + 54) + (76 ^ 50)) - (((129 + 38) - 164) + 137)) + (131 ^ 173);
        aW[29] = (((11 ^ 85) + (((3 + 159) - 45) + 58)) - (((62 + 124) - 94) + 73)) + (46 ^ 100);
        aW[30] = (103 ^ 11) ^ (217 ^ 190);
        aW[31] = (((225 ^ 129) + (((132 + 179) - 251) + 123)) - (((49 + 220) - 168) + 124)) + ((31 + 52) - (-2)) + 56;
        aW[32] = (39 ^ 111) ^ (210 ^ 150);
        aW[33] = ((26 + 195) - 79) + 71;
        aW[34] = 179 ^ 190;
        aW[35] = (((174 ^ 153) + (((83 + 37) - 67) + 110)) - (55 ^ 7)) + (166 ^ 154);
        aW[36] = 166 ^ 168;
        aW[37] = (((232 ^ 174) + (((31 + 104) - 86) + 91)) - (((130 + 93) - 105) + 24)) + ((173 + 155) - 165) + 17;
        aW[38] = 176 ^ 191;
        aW[39] = (-3189) & 3453;
        aW[40] = 122 ^ 106;
        aW[41] = (-((-8219) & 28923)) & (-5) & 20990;
        aW[42] = 213 ^ 196;
        aW[43] = (-1157) & 1455;
        aW[44] = (-((-5033) & 29673)) & (-1028) & 25983;
        aW[45] = (((28 + 110) - 10) + 39) ^ (((24 + 79) - 7) + 84);
        aW[46] = (-((-321) & 28659)) & (-1) & 28671;
        aW[47] = (((115 + 73) - 125) + 81) ^ (((41 + 11) - (-45)) + 35);
        aW[48] = (-((-8021) & 24565)) & (-9729) & 26622;
        aW[49] = (76 ^ 8) ^ (203 ^ 154);
        aW[50] = (-((-10845) & 15965)) & (-8849) & 14335;
        aW[51] = (116 ^ 1) ^ (81 ^ 50);
        aW[52] = (-((-10293) & 15999)) & (-18454) & 24543;
        aW[53] = 24 ^ 15;
        aW[54] = (-((-16785) & 24063)) & (-8194) & 15871;
        aW[55] = 58 ^ 34;
        aW[56] = (-((-2419) & 19323)) & (-9220) & 26539;
        aW[57] = 107 ^ 114;
        aW[58] = (-7171) & 7603;
        aW[59] = (238 ^ 128) ^ (111 ^ 27);
        aW[60] = (-((-145) & 24247)) & (-8193) & 32743;
        aW[61] = (((63 + 75) - 27) + 46) ^ (((132 + 7) - 116) + 111);
        aW[62] = (-((-17349) & 20421)) & (-8227) & 11763;
        aW[63] = (83 ^ 103) ^ (52 ^ 28);
        aW[64] = (-((-3617) & 11835)) & (-5633) & 14331;
        aW[65] = (105 ^ 25) ^ (81 ^ 60);
        aW[66] = (-((-1523) & 24575)) & (-9217) & 32764;
        aW[67] = (119 ^ 124) ^ (166 ^ 179);
        aW[68] = (-10670) & 11181;
        aW[69] = (((94 + 112) - 115) + 36) ^ (68 ^ 36);
        aW[70] = (-((-2587) & 32443)) & (-2065) & 32447;
        aW[71] = 81 ^ 113;
        aW[72] = (-((-3149) & 24013)) & (-2049) & 23455;
        aW[73] = 92 ^ 125;
        aW[74] = (-((-4133) & 31909)) & (-4098) & 32431;
        aW[75] = 74 ^ 104;
        aW[76] = (-((-28201) & 32747)) & (-24577) & 29695;
        aW[77] = 18 ^ 49;
        aW[78] = (-((-6401) & 14737)) & (-3073) & 11995;
        aW[79] = (-17666) & 18267;
        aW[80] = 1 ^ 36;
        aW[81] = (-30099) & 30714;
        aW[82] = (162 ^ 132) ^ ((29 ^ 71) & ((47 ^ 117) ^ (-1)));
        aW[83] = (-((-3123) & 15803)) & (-2050) & 15359;
        aW[84] = 16 ^ 55;
        aW[85] = (-((-26769) & 27898)) & (-12561) & 14333;
        aW[86] = (((142 + 139) - 242) + 109) ^ (((79 + 52) - (-24)) + 33);
        aW[87] = (-((-8834) & 11247)) & (-9217) & 12287;
        aW[88] = (188 ^ 160) ^ (178 ^ 135);
        aW[89] = (-21782) & 22453;
        aW[90] = (124 ^ 67) ^ (86 ^ 67);
        aW[91] = (-3345) & 4029;
        aW[92] = (29 ^ 46) ^ (111 ^ 119);
        aW[93] = (-25669) & 26366;
        aW[94] = (((1 + 94) - (-5)) + 80) ^ (((100 + 0) - (-8)) + 44);
        aW[95] = (-14353) & 15063;
        aW[96] = (240 ^ 136) ^ (147 ^ 198);
        aW[97] = (-18441) & 19164;
        aW[98] = 160 ^ 142;
        aW[99] = (-18713) & 19449;
        aW[100] = (35 ^ 69) ^ (245 ^ 188);
        aW[101] = (-17667) & 18415;
        aW[102] = (90 ^ 63) ^ (1 ^ 84);
        aW[103] = (-9477) & 10237;
        aW[104] = 131 ^ 178;
        aW[105] = (-31763) & 32535;
        aW[106] = (((15 + 105) - 19) + 47) ^ (((125 + 56) - 109) + 94);
        aW[107] = (-((-257) & 14625)) & (-17539) & 32690;
        aW[108] = 130 ^ 177;
        aW[109] = (-3108) & 3903;
        aW[110] = 43 ^ 31;
        aW[111] = (-25601) & 26407;
        aW[112] = 38 ^ 19;
        aW[113] = (-((-6697) & 15017)) & (-22530) & 31667;
        aW[114] = (-4162) & 4989;
        aW[115] = (-10425) & 11263;
        aW[116] = 108 ^ 84;
        aW[117] = (-2211) & 3059;
        aW[118] = (((152 + 100) - 143) + 66) ^ (((31 + 57) - 62) + 124);
        aW[119] = (-((-597) & 24149)) & (-8193) & 32603;
        aW[120] = (((97 + 171) - 116) + 30) ^ (((110 + 16) - (-7)) + 7);
        aW[121] = (-((-16996) & 29311)) & (-129) & 13311;
        aW[122] = (((94 + 88) - 87) + 81) ^ (((111 + 87) - 71) + 12);
        aW[123] = (-((-847) & 16207)) & (-16514) & 32751;
        aW[124] = (203 ^ 135) ^ (43 ^ 91);
        aW[125] = (-((-885) & 26613)) & (-6145) & 32759;
        aW[126] = 28 ^ 33;
        aW[127] = (-21518) & 22413;
        aW[128] = (233 ^ 159) ^ (4 ^ 76);
        aW[129] = (-18519) & 19422;
        aW[130] = 60 ^ 3;
        aW[131] = (-((-169) & 15599)) & (-34) & 16375;
        aW[132] = 27 ^ 91;
        aW[133] = (-23559) & 24478;
        aW[134] = 87 ^ 22;
        aW[135] = (-30743) & 31670;
        aW[136] = 36 ^ 102;
        aW[137] = (-19465) & 20399;
        aW[138] = 37 ^ 102;
        aW[139] = (-12289) & 13231;
        aW[140] = (8 ^ 89) ^ (5 ^ 16);
        aW[141] = (-19523) & 20471;
        aW[142] = (81 ^ 51) ^ (139 ^ 172);
        aW[143] = (-28740) & 29695;
        aW[144] = 230 ^ 160;
        aW[145] = (-((-6854) & 31479)) & (-4097) & 29683;
        aW[146] = (-((-15083) & 32491)) & (-2050) & 20425;
        aW[147] = 104 ^ 32;
        aW[148] = (-11298) & 12271;
        aW[149] = 210 ^ 155;
        aW[150] = (-9225) & 10203;
        aW[151] = 229 ^ 175;
        aW[152] = (-((-8297) & 15471)) & (-24577) & 32734;
        aW[153] = (-3073) & 4061;
        aW[154] = (31 ^ 79) ^ (191 ^ 163);
        aW[155] = (-26629) & 27622;
        aW[156] = 29 ^ 80;
        aW[157] = (-((-5070) & 32735)) & (-9) & 28671;
        aW[158] = 74 ^ 4;
        aW[159] = (-29702) & 30703;
        aW[160] = 233 ^ 166;
        aW[161] = (-29697) & 30701;
        aW[162] = 37 ^ 117;
        aW[163] = (-((-1201) & 13502)) & (-19457) & 32765;
        aW[164] = 10 ^ 91;
        aW[165] = (-20481) & 21491;
        aW[166] = (((14 + 143) - 7) + 67) ^ (((112 + 55) - 85) + 57);
        aW[167] = (-14346) & 15359;
        aW[168] = 78 ^ 29;
        aW[169] = (-21509) & 22524;
        aW[170] = (((195 + 126) - 182) + 116) ^ (((17 + 92) - (-2)) + 60);
        aW[171] = (-((-24227) & 32423)) & (-2050) & 11263;
        aW[172] = 38 ^ 115;
        aW[173] = (-((-11159) & 12183)) & (-26625) & 28668;
        aW[174] = (((90 + 38) - (-37)) + 68) ^ (((175 + 28) - 90) + 78);
        aW[175] = (-17410) & 18431;
        aW[176] = 12 ^ 91;
        aW[177] = (-13313) & 14335;
        aW[178] = 79 ^ 23;
        aW[179] = (-19183) & 20206;
        aW[180] = (-((-1155) & 6138)) & (-16393) & 574946303;
    }

    public static int f(int i) {
        int iNextInt = (aW[2] ^ dG) ^ dG;
        while (true) {
            int i2 = iNextInt;
            if (i2 != 0) {
                return i2;
            }
            iNextInt = f153b.nextInt() % i;
        }
    }

    public static int a(int i, int i2, int i3, int i4) {
        return b(((i - i3) * (i - i3)) + ((i2 - i4) * (i2 - i4)));
    }

    public static int g(int i) {
        return f153b.nextInt(i);
    }

    public static void Z() {
        c = new short[(aW[3] ^ dG) ^ dG];
        aX = new int[(aW[3] ^ dG) ^ dG];
        for (int i = (aW[2] ^ dG) ^ dG; i <= ((aW[4] ^ dG) ^ dG); i++) {
            c[i] = b[((aW[4] ^ dG) ^ dG) - i];
            if (c[i] == 0) {
                aX[i] = (aW[5] ^ dG) ^ dG;
            } else {
                aX[i] = (b[i] << ((aW[6] ^ dG) ^ dG)) / c[i];
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        dp();
        short[] sArr = new short[aW[3]];
        sArr[aW[2]] = aW[2];
        sArr[aW[1]] = aW[15];
        sArr[aW[14]] = aW[16];
        sArr[aW[10]] = aW[17];
        sArr[aW[18]] = aW[19];
        sArr[aW[20]] = aW[21];
        sArr[aW[22]] = aW[23];
        sArr[aW[13]] = aW[24];
        sArr[aW[25]] = aW[26];
        sArr[aW[27]] = aW[28];
        sArr[aW[6]] = aW[29];
        sArr[aW[30]] = aW[31];
        sArr[aW[32]] = aW[33];
        sArr[aW[34]] = aW[35];
        sArr[aW[36]] = aW[37];
        sArr[aW[38]] = aW[39];
        sArr[aW[40]] = aW[41];
        sArr[aW[42]] = aW[43];
        sArr[aW[15]] = aW[44];
        sArr[aW[45]] = aW[46];
        sArr[aW[47]] = aW[48];
        sArr[aW[49]] = aW[50];
        sArr[aW[51]] = aW[52];
        sArr[aW[53]] = aW[54];
        sArr[aW[55]] = aW[56];
        sArr[aW[57]] = aW[58];
        sArr[aW[59]] = aW[60];
        sArr[aW[61]] = aW[62];
        sArr[aW[63]] = aW[64];
        sArr[aW[65]] = aW[66];
        sArr[aW[67]] = aW[68];
        sArr[aW[69]] = aW[70];
        sArr[aW[71]] = aW[72];
        sArr[aW[73]] = aW[74];
        sArr[aW[75]] = aW[76];
        sArr[aW[77]] = aW[78];
        sArr[aW[16]] = aW[79];
        sArr[aW[80]] = aW[81];
        sArr[aW[82]] = aW[83];
        sArr[aW[84]] = aW[85];
        sArr[aW[86]] = aW[87];
        sArr[aW[88]] = aW[89];
        sArr[aW[90]] = aW[91];
        sArr[aW[92]] = aW[93];
        sArr[aW[94]] = aW[95];
        sArr[aW[96]] = aW[97];
        sArr[aW[98]] = aW[99];
        sArr[aW[100]] = aW[101];
        sArr[aW[102]] = aW[103];
        sArr[aW[104]] = aW[105];
        sArr[aW[106]] = aW[107];
        sArr[aW[108]] = aW[109];
        sArr[aW[110]] = aW[111];
        sArr[aW[112]] = aW[113];
        sArr[aW[17]] = aW[114];
        sArr[aW[11]] = aW[115];
        sArr[aW[116]] = aW[117];
        sArr[aW[118]] = aW[119];
        sArr[aW[120]] = aW[121];
        sArr[aW[122]] = aW[123];
        sArr[aW[124]] = aW[125];
        sArr[aW[126]] = aW[127];
        sArr[aW[128]] = aW[129];
        sArr[aW[130]] = aW[131];
        sArr[aW[132]] = aW[133];
        sArr[aW[134]] = aW[135];
        sArr[aW[136]] = aW[137];
        sArr[aW[138]] = aW[139];
        sArr[aW[140]] = aW[141];
        sArr[aW[142]] = aW[143];
        sArr[aW[144]] = aW[145];
        sArr[aW[19]] = aW[146];
        sArr[aW[147]] = aW[148];
        sArr[aW[149]] = aW[150];
        sArr[aW[151]] = aW[152];
        sArr[aW[12]] = aW[153];
        sArr[aW[154]] = aW[155];
        sArr[aW[156]] = aW[157];
        sArr[aW[158]] = aW[159];
        sArr[aW[160]] = aW[161];
        sArr[aW[162]] = aW[163];
        sArr[aW[164]] = aW[165];
        sArr[aW[166]] = aW[167];
        sArr[aW[168]] = aW[169];
        sArr[aW[170]] = aW[171];
        sArr[aW[172]] = aW[173];
        sArr[aW[174]] = aW[175];
        sArr[aW[176]] = aW[177];
        sArr[aW[178]] = aW[177];
        sArr[aW[21]] = aW[179];
        sArr[aW[4]] = aW[179];
        b = sArr;
        String[] strArr = new String[aW[20]];
        strArr[aW[2]] = Y.b("T\u0016\u0001\u000b\u0007\u0017OL\u000e\u0013^WXU\u0014\tV.NG$*50+4:GH8N@\u000b\u001a\u0002\b\u001a[");
        strArr[aW[1]] = Y.b("T\u0016\u0001\u000b\u0007\u0017OL\u000e\u0013^WXU\u0014\tV.\"(/:!*;&'(&8N@\u000b\u001a\u0002\b\u001a[");
        strArr[aW[14]] = Y.b("T\u0016\u0001\u000b\u0007\u0017OL\u000e\u0013\b\u0001XU\u0014\tV.\"(/:!*;&'(&8N@\u000b\u001a\u0002\b\u001a[");
        strArr[aW[10]] = Y.b("T\u0016\u0001\u000b\u0007\u0017OL\u000e\u0013^WXU\u0014\tV.\"(/:? *<\"\"H8N@\u000b\u001a\u0002\b\u001a[");
        strArr[aW[18]] = "";
        f153b = new Random();
        new cT("");
        dG = aW[180];
    }

    public static final int c(int i, int i2) {
        int i3;
        int i4;
        if (i != 0) {
            int iAbs = Math.abs((i2 << ((aW[6] ^ dG) ^ dG)) / i);
            int i5 = (aW[2] ^ dG) ^ dG;
            while (true) {
                if (i5 > ((aW[4] ^ dG) ^ dG)) {
                    i4 = (aW[2] ^ dG) ^ dG;
                    break;
                }
                if (aX[i5] >= iAbs) {
                    i4 = i5;
                    break;
                }
                i5++;
            }
            int i6 = i4;
            if (i2 >= 0 && i < 0) {
                i6 = ((aW[7] ^ dG) ^ dG) - i6;
            }
            if (i2 < 0 && i < 0) {
                i6 += 180;
            }
            if (i2 >= 0 || i < 0) {
                return i6;
            }
            i3 = ((aW[9] ^ dG) ^ dG) - i6;
        } else {
            i3 = i2 > 0 ? (aW[4] ^ dG) ^ dG : (aW[8] ^ dG) ^ dG;
        }
        return i3;
    }

    public static final int h(int i) {
        if (i >= ((aW[9] ^ dG) ^ dG)) {
            i -= 360;
        }
        if (i < 0) {
            i += 360;
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(String str, String str2) {
        return str.toLowerCase().indexOf(str2.toLowerCase()) != ((aW[0] ^ dG) ^ dG) ? (aW[1] ^ dG) ^ dG : (aW[2] ^ dG) ^ dG;
    }

    public static void j(String str) {
    }

    public static int b(int i) {
        int i2;
        if (i <= 0) {
            return (aW[2] ^ dG) ^ dG;
        }
        int i3 = (i + ((aW[1] ^ dG) ^ dG)) / ((aW[14] ^ dG) ^ dG);
        do {
            i2 = i3;
            i3 = (i3 / ((aW[14] ^ dG) ^ dG)) + (i / (i3 * ((aW[14] ^ dG) ^ dG)));
        } while (Math.abs(i2 - i3) > ((aW[1] ^ dG) ^ dG));
        return i3;
    }

    public static String c(String str) {
        if (bQ.bB != ((aW[13] ^ dG) ^ dG)) {
            return str;
        }
        if (C0059ce.m206c() != null && C0059ce.m206c().f287a != null && C0059ce.m206c().f287a.i >= ((aW[6] ^ dG) ^ dG)) {
            return str;
        }
        if (str.indexOf(Y.b("/\u001a\u0006\u0006\u0006")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("/\u001a\u0006\u0006\u0006"), Y.b(" \u0014\u0000\u0000\u0007"));
        }
        if (str.indexOf(Y.b("/\u0081\u0006\u0006\u0006")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("/\u0081\u0006\u0006\u0006"), Y.b(" \u0014\u0000\u0000\u0007"));
        }
        if (str.indexOf(Y.b("*\u0000\u0000\n\t")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("*\u0000\u0000\n\t"), Y.b("%\u0014\f\u0012\u0006"));
        }
        if (str.indexOf(Y.b("*\u0000\u0000\n\t\u000b")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("*\u0000\u0000\n\t\u000b"), Y.b("%\u0014\f\u0012\u0006"));
        }
        if (str.indexOf(Y.b("*\u0000\u0000G\u0005\u0004")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("*\u0000\u0000G\u0005\u0004"), Y.b("%\u0014\f\u0012\u0006"));
        }
        if (str.indexOf(Y.b("ŸỘ\u001bG\u001c\rổ\u0001")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("ŸỘ\u001bG\u001c\rổ\u0001"), Y.b("+\u0097\u0017G\u001c\rổ\u0001"));
        }
        if (str.indexOf(Y.b("%\u0014\f\u0012")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("%\u0014\f\u0012"), Y.b("*\u0000\u0003\u0006"));
        }
        if (str.indexOf(Y.b("%\u0014N\u0005ǘ")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("%\u0014N\u0005ǘ"), Y.b("*\u0000\u0003\u0006"));
        }
        if (str.indexOf(Y.b("0\u0014\u0017\u0003\t")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("0\u0014\u0017\u0003\t"), Y.b(",\u0014\u001d\u0006\u0011"));
        }
        if (str.indexOf(Y.b("0\u0014\u0017G\f\u0004")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("0\u0014\u0017G\f\u0004"), Y.b(",\u0014\u001d\u0006\u0011"));
        }
        if (str.indexOf(Y.b("&\u0014\u0003Ộ\u000b")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("&\u0014\u0003Ộ\u000b"), Y.b("%\u0010\r\u0003\t"));
        }
        if (str.indexOf(Y.b("&\u0014N\nỗ\u0006")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("&\u0014N\nỗ\u0006"), Y.b("%\u0010\r\u0003\t"));
        }
        if (str.indexOf(Y.b("&\u0014\u0003\u0002\u0003")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("&\u0014\u0003\u0002\u0003"), Y.b("%\u0010\r\u0003\t"));
        }
        if (str.indexOf(Y.b(":Ầ\u0000\u0000H\u0011\u001aỈ\u0006")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b(":Ầ\u0000\u0000H\u0011\u001aỈ\u0006"), Y.b(":Ầ\u0000\u0000HŴỗ\u001b"));
        }
        if (str.indexOf(Y.b("#\u0014\u0003\u0002")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("#\u0014\u0003\u0002"), Y.b("%\u0010\u0005\u0006"));
        }
        if (str.indexOf(Y.b(">\u0010\t\u0002\u001c\u0004")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b(">\u0010\t\u0002\u001c\u0004"), Y.b("<\u0014\t\u0002\u001e\u0000"));
        }
        if (str.indexOf(Y.b("#\u0014\u0005\u0006\u0004\n\u0006")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("#\u0014\u0005\u0006\u0004\n\u0006"), Y.b("$\u001a\u001a\f\t\u000e\u0013"));
        }
        if (str.indexOf(Y.b("*\u0007\u0001\u000b\u0011")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("*\u0007\u0001\u000b\u0011"), Y.b("$\f\f\u0015\u0007"));
        }
        if (str.indexOf(Y.b("&\u0012ả\u0004H\u0017ạ\u0001\u000f")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("&\u0012ả\u0004H\u0017ạ\u0001\u000f"), Y.b("&\u0012ả\u0004H\u0011\u001aỈ\u0006"));
        }
        if (str.indexOf(Y.b("\u0006\u0012ả\u0004H\u0017ạ\u0001\u000f")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("\u0006\u0012ả\u0004H\u0017ạ\u0001\u000f"), Y.b("&\u0012ả\u0004H\u0011\u001aỈ\u0006"));
        }
        if (str.indexOf(Y.b(":\u0014\n\u000e\u000b")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b(":\u0014\n\u000e\u000b"), Y.b(",\u001c\r\u0015\t"));
        }
        if (str.indexOf(Y.b(":\u0014N\u0003\u0001\u0006")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b(":\u0014N\u0003\u0001\u0006"), Y.b(",\u001c\r\u0015\t"));
        }
        if (str.indexOf(Y.b(":\u0014NŶ\u0085\u0006")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b(":\u0014NŶ\u0085\u0006"), Y.b(",\u001c\r\u0015\t"));
        }
        if (str.indexOf(Y.b("+\u0014\n\u000e\u000b")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("+\u0014\n\u000e\u000b"), Y.b(",\u001c\r\u0004\t"));
        }
        if (str.indexOf(Y.b("+\u0014N\u0003\u0001\u0006")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("+\u0014N\u0003\u0001\u0006"), Y.b(",\u001c\r\u0004\t"));
        }
        if (str.indexOf(Y.b("+\u0014NŶ\u0085\u0006")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("+\u0014NŶ\u0085\u0006"), Y.b(",\u001c\r\u0004\t"));
        }
        if (str.indexOf(Y.b("9\u0000\u0017G\u0004\u0086\u001d")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("9\u0000\u0017G\u0004\u0086\u001d"), Y.b("$\u0096\u0001"));
        }
        if (str.indexOf(Y.b("\u0019\u0000\u0017G\u0004\u0086\u001d")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("\u0019\u0000\u0017G\u0004\u0086\u001d"), Y.b("\u0004\u0096\u0001"));
        }
        if (str.indexOf(Y.b("9\u0000\u0017+\u008b\n")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("9\u0000\u0017G$\u0086\u001d"), Y.b("$\u0096\u0001"));
        }
        if (str.indexOf(Y.b(";\u0014\u0000\u0013\t")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b(";\u0014\u0000\u0013\t"), Y.b("<\u0014\u001d\u0006\u0006"));
        }
        if (str.indexOf(Y.b(" Ổ\u001aG%\u0088\u0006")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b(" Ổ\u001aG%\u0088\u0006"), Y.b(" Ổ\u001aG,Ở"));
        }
        if (str.indexOf(Y.b(" Ổ\u001aG\u0005\u0088\u0006")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b(" Ổ\u001aG\u0005\u0088\u0006"), Y.b(" Ổ\u001aG\fỞ"));
        }
        if (str.indexOf(Y.b("<\u0095\u001bG\nỆ\u000bO\nỖ\u0017")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("<\u0095\u001bG\nỆ\u000bO\nỖ\u0017"), Y.b("<\u0095\u001bG\u001c\u0085\u0007"));
        }
        if (str.indexOf(Y.b("=\u0007\u0001\t")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("=\u0007\u0001\t"), Y.b("'\u001b\u001c\u0012"));
        }
        if (str.indexOf(Y.b("=U\u001c\b\u0006")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("=U\u001c\b\u0006"), Y.b("'\u001b\u001c\u0012"));
        }
        if (str.indexOf(Y.b("=\u0007\u009a\t")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("=\u0007\u009a\t"), Y.b("'\u001b\u001c\u0012"));
        }
        if (str.indexOf(Y.b("&\u0012ả\u0004H7ạ\u0001\u000f")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("&\u0012ả\u0004H7ạ\u0001\u000f"), Y.b("&\u0012ả\u0004H\u0011\u001aỈ\u0006"));
        }
        if (str.indexOf(Y.b("&\u0012ả\u0004H\u0017ạ\u0001\u000f")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("&\u0012ả\u0004H\u0017ạ\u0001\u000f"), Y.b("&\u0012ả\u0004H\u0011\u001aỈ\u0006"));
        }
        if (str.indexOf(Y.b(".\u001c\n\u0002")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b(".\u001c\n\u0002"), Y.b(",\u0010\b\u000e"));
        }
        if (str.indexOf(Y.b(">\u0010\t\u0002\u001c\u0004")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b(">\u0010\t\u0002\u001c\u0004"), Y.b("<\u0014\t\u0002\u001e\u0000"));
        }
        if (str.indexOf(Y.b("%\u001a\u0001\u0015\u0001")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("%\u001a\u0001\u0015\u0001"), Y.b(":\u001c\u0003\b\u0007"));
        }
        if (str.indexOf(Y.b(")\u0007\u001b")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b(")\u0007\u001b"), Y.b("=\u0007\u000f"));
        }
        if (str.indexOf(Y.b("#\u0014\u0003\u0002\u0002\n\u0019\u0000")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("#\u0014\u0003\u0002\u0002\n\u0019\u0000"), Y.b("#\u001a\u0004\b\u0005\u0000\u0019\u000e"));
        }
        if (str.indexOf(Y.b("\u0003\u0014\u0003\u0002\u0002\n\u0019\u0000")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("\u0003\u0014\u0003\u0002\u0002\n\u0019\u0000"), Y.b("\u0003\u001a\u0004\b\u0005\u0000\u0019\u000e"));
        }
        if (str.indexOf(Y.b("#\u0014\u0003\u0002")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("#\u0014\u0003\u0002"), Y.b("%\u0010\u0005\u0006"));
        }
        if (str.indexOf(Y.b("\u0003\u0014\u0003\u0002")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("\u0003\u0014\u0003\u0002"), Y.b("\u0005\u0010\u0005\u0006"));
        }
        if (str.indexOf(Y.b("%\u0014\u001d\u0002\u0006\u000e\u001d")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("%\u0014\u001d\u0002\u0006\u000e\u001d"), Y.b("#\u001a\u001d\u0002\u0006\b\u0013"));
        }
        if (str.indexOf(Y.b("<\u001d\u008f\u000eH!ǂǎ\u0006\u0012N/ỉE!\u000e\u0006")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("<\u001d\u008f\u000eH!ǂǎ\u0006\u0012N/ỉE!\u000e\u0006"), Y.b(" ỔN#ǘǄ\u001c\b"));
        }
        if (str.indexOf(Y.b(";\u001a\u0002\u0006\u001aE\u0014\u0003\t\u0007\u000b")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b(";\u001a\u0002\u0006\u001aE\u0014\u0003\t\u0007\u000b"), Y.b(";\u001a\u0002\u0006\u001a"));
        }
        if (str.indexOf(Y.b("9\u0000ọG\u000bỂ\u0007O\u0003\u009f\u0000\u000fH\u000e\u001a\u0006")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("9\u0000ọG\u000bỂ\u0007O\u0003\u009f\u0000\u000fH\u000e\u001a\u0006"), Y.b("9\u0000ọG\u000bỂ\u0007"));
        }
        if (str.indexOf(Y.b("/\u0010\u0000\f\u0001H6\u000e\u0005\u0014")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("/\u0010\u0000\f\u0001H6\u000e\u0005\u0014"), Y.b(",\u0014\u0003\u0006"));
        }
        if (str.indexOf(Y.b("/\u0010\u0000\f\u0001H6\u000e\u0005\u0014")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("/\u0010\u0000\f\u0001H6\u000e\u0005\u0014"), Y.b(",\u0014\u0003\u0006"));
        }
        if (str.indexOf(Y.b("%\u0014\u0005\u0006\u0006\u000e\u001d\u001c\t\u0005\u001e\b")) != ((aW[0] ^ dG) ^ dG)) {
            str = a(str, Y.b("%\u0014\u0005\u0006\u0006\u000e\u001d\u001c\t\u0005\u001e\b"), Y.b("'\u0005\u001e\u0006\u001b\n\u0019\u0001\t\u001e\u000f\n"));
        }
        return str;
    }

    public static int d(int i, int i2) {
        return b((i * i) + (i2 * i2));
    }

    public static void k(String str) {
    }

    public static int e(int i, int i2) {
        return i == i2 ? i : i + f153b.nextInt(i2 - i);
    }

    public static String c(long j) {
        String strValueOf;
        if (j >= 1000000000) {
            String str = aM.eS;
            long j2 = (j % 1000000000) / 10000000;
            String strValueOf2 = String.valueOf(j / 1000000000);
            if (j2 >= 10) {
                if (j2 % 10 == 0) {
                    j2 /= 10;
                }
                strValueOf = new StringBuffer().append(strValueOf2).append(Y.b("D")).append(j2).append(str).toString();
            } else {
                strValueOf = j2 > 0 ? new StringBuffer().append(strValueOf2).append(Y.b("DE")).append(j2).append(str).toString() : new StringBuffer().append(strValueOf2).append(str).toString();
            }
        } else if (j >= 1000000) {
            String str2 = aM.eQ;
            long j3 = (j % 1000000) / 10000;
            String strValueOf3 = String.valueOf(j / 1000000);
            if (j3 >= 10) {
                if (j3 % 10 == 0) {
                    j3 /= 10;
                }
                strValueOf = new StringBuffer().append(strValueOf3).append(Y.b("D")).append(j3).append(str2).toString();
            } else {
                strValueOf = j3 > 0 ? new StringBuffer().append(strValueOf3).append(Y.b("DE")).append(j3).append(str2).toString() : new StringBuffer().append(strValueOf3).append(str2).toString();
            }
        } else if (j >= 10000) {
            String strB = Y.b("\u0003");
            long j4 = (j % 1000) / 10;
            String strValueOf4 = String.valueOf(j / 1000);
            if (j4 >= 10) {
                if (j4 % 10 == 0) {
                    j4 /= 10;
                }
                strValueOf = new StringBuffer().append(strValueOf4).append(Y.b("D")).append(j4).append(strB).toString();
            } else {
                strValueOf = j4 > 0 ? new StringBuffer().append(strValueOf4).append(Y.b("DE")).append(j4).append(strB).toString() : new StringBuffer().append(strValueOf4).append(strB).toString();
            }
        } else {
            strValueOf = String.valueOf(j);
        }
        return strValueOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(int i, int i2, int i3, int i4, int i5, int i6) {
        return (i5 < i || i5 > i + i3 || i6 < i2 || i6 > i2 + i4) ? (aW[2] ^ dG) ^ dG : (aW[1] ^ dG) ^ dG;
    }

    public static String a(String str, String str2, String str3) {
        StringBuffer stringBuffer = new StringBuffer();
        int iIndexOf = str.indexOf(str2);
        int i = (aW[2] ^ dG) ^ dG;
        int length = str2.length();
        while (iIndexOf != ((aW[0] ^ dG) ^ dG)) {
            stringBuffer.append(str.substring(i, iIndexOf)).append(str3);
            i = iIndexOf + length;
            iIndexOf = str.indexOf(str2, i);
        }
        stringBuffer.append(str.substring(i, str.length()));
        return stringBuffer.toString();
    }

    public static void cv() {
        long jA = bQ.a();
        if (C0014an.ab - jA > 5000) {
            C0014an.a().dE();
        }
        if (C0014an.aa - jA > 5000) {
            C0014an.a().dO();
        }
    }

    public static final int i(int i) {
        int iH = h(i);
        if (iH >= 0 && iH < ((aW[4] ^ dG) ^ dG)) {
            return c[iH];
        }
        if (iH < ((aW[4] ^ dG) ^ dG) || iH >= ((aW[7] ^ dG) ^ dG)) {
            return (iH < ((aW[7] ^ dG) ^ dG) || iH >= ((aW[8] ^ dG) ^ dG)) ? c[((aW[9] ^ dG) ^ dG) - iH] : -c[iH - ((aW[7] ^ dG) ^ dG)];
        }
        return -c[((aW[7] ^ dG) ^ dG) - iH];
    }

    public static int j(int i) {
        return i > 0 ? i : -i;
    }

    public static String[] a(String str, String str2, int i) {
        String[] strArrA;
        int iIndexOf = str.indexOf(str2);
        int length = iIndexOf;
        if (iIndexOf >= 0) {
            strArrA = a(str.substring(length + str2.length()), str2, i + ((aW[1] ^ dG) ^ dG));
        } else {
            strArrA = new String[i + ((aW[1] ^ dG) ^ dG)];
            length = str.length();
        }
        strArrA[i] = str.substring((aW[2] ^ dG) ^ dG, length);
        return strArrA;
    }

    public static String d(long j) {
        String strValueOf;
        if (j >= 1000000000) {
            String str = aM.eS;
            long j2 = (j % 1000000000) / 100000000;
            String strValueOf2 = String.valueOf(j / 1000000000);
            strValueOf = j2 > 0 ? new StringBuffer().append(strValueOf2).append(Y.b("D")).append(j2).append(str).toString() : new StringBuffer().append(strValueOf2).append(str).toString();
        } else if (j >= 1000000) {
            String str2 = aM.eQ;
            long j3 = (j % 1000000) / 100000;
            String strValueOf3 = String.valueOf(j / 1000000);
            strValueOf = j3 > 0 ? new StringBuffer().append(strValueOf3).append(Y.b("D")).append(j3).append(str2).toString() : new StringBuffer().append(strValueOf3).append(str2).toString();
        } else {
            strValueOf = String.valueOf(j);
        }
        return strValueOf;
    }
}
