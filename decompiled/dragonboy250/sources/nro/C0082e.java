package nro;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

/* JADX INFO: renamed from: nro.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/e.class */
public class C0082e implements InterfaceC0076cv {
    public static int[] e;
    public static long b;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public static boolean f537e;
    public static int[] f;
    public static int[] g;
    public static int[] h;
    public static Hashtable a;
    public static long c;
    public static int[] i;
    public static int[] j;
    public static int[] k;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public static boolean f538f;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static Hashtable f539b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static C0082e f540a;
    public static int[] l;
    public static int[] m;
    public static int[] n;

    /* JADX INFO: renamed from: g, reason: collision with other field name */
    public static boolean f541g;
    public static int[] o;
    public static int[] p;
    private static int[] q;
    public static int[] r;

    /* JADX INFO: renamed from: i, reason: collision with other field name */
    public static final int f542i;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public static boolean f543h;

    /* JADX INFO: renamed from: j, reason: collision with other field name */
    public static int f544j;

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(int[] iArr) {
        for (int i2 = (q[1] ^ f542i) ^ f542i; i2 < iArr.length; i2++) {
            if (iArr[i2] >= ((q[25] ^ f542i) ^ f542i) && iArr[i2] <= ((q[31] ^ f542i) ^ f542i)) {
                return (q[3] ^ f542i) ^ f542i;
            }
        }
        return (q[1] ^ f542i) ^ f542i;
    }

    private static void j() {
        q = new int[124];
        q[0] = "  ".length();
        q[1] = ((176 ^ 145) ^ (34 ^ 97)) & (((137 ^ 161) ^ (61 ^ 119)) ^ (-" ".length()));
        q[2] = (((45 + 132) - 73) + 30) ^ (((89 + 62) - 17) + 13);
        q[3] = " ".length();
        q[4] = 19 ^ 60;
        q[5] = 84 ^ 59;
        q[6] = 175 ^ 183;
        q[7] = 163 ^ 166;
        q[8] = 30 ^ 3;
        q[9] = (30 ^ 25) ^ (102 ^ 119);
        q[10] = (243 ^ 181) ^ (25 ^ 88);
        q[11] = (193 ^ 166) ^ (45 ^ 67);
        q[12] = 167 ^ 190;
        q[13] = (173 ^ 198) ^ (193 ^ 167);
        q[14] = 159 ^ 190;
        q[15] = (127 ^ 78) ^ (85 ^ 115);
        q[16] = 51 ^ 61;
        q[17] = ((15 ^ 40) & ((161 ^ 134) ^ (-1))) ^ (143 ^ 159);
        q[18] = (217 ^ 155) ^ (66 ^ 26);
        q[19] = (134 ^ 155) ^ (26 ^ 19);
        q[20] = 27 ^ 62;
        q[21] = (((93 + 87) - 35) + 10) ^ (((63 + 134) - 141) + 132);
        q[22] = 165 ^ 141;
        q[23] = 115 ^ 90;
        q[24] = 25 ^ 116;
        q[25] = 50 ^ 91;
        q[26] = 25 ^ 115;
        q[27] = (194 ^ 170) ^ "   ".length();
        q[28] = (((148 + 197) - 178) + 78) ^ (((41 + 75) - (-37)) + 0);
        q[29] = (74 ^ 60) ^ (80 ^ 118);
        q[30] = "   ".length();
        q[31] = 168 ^ 198;
        q[32] = (((78 + 8) - 82) + 156) ^ (((161 + 78) - 114) + 39);
        q[33] = 74 ^ 81;
        q[34] = (184 ^ 134) ^ (1 ^ 35);
        q[35] = (((16 + 116) - 109) + 118) ^ (((85 + 59) - 84) + 87);
        q[36] = 37 ^ 11;
        q[37] = 42 ^ 7;
        q[38] = 132 ^ 140;
        q[39] = 132 ^ 174;
        q[40] = (92 ^ 111) ^ (240 ^ 197);
        q[41] = 147 ^ 152;
        q[42] = (64 ^ 2) ^ (94 ^ 3);
        q[43] = 8 ^ 40;
        q[44] = 182 ^ 148;
        q[45] = (((24 + 122) - (-15)) + 77) ^ (((2 + 109) - 39) + 125);
        q[46] = 107 ^ 103;
        q[47] = (((130 + 22) - 85) + 67) ^ (((3 + 77) - 58) + 118);
        q[48] = 81 ^ 64;
        q[49] = (((63 + 127) - 114) + 53) ^ (((101 + 128) - 148) + 81);
        q[50] = 191 ^ 155;
        q[51] = 62 ^ 24;
        q[52] = (35 ^ 115) ^ (93 ^ 57);
        q[53] = 89 ^ 117;
        q[54] = 63 ^ 48;
        q[55] = (118 ^ 47) ^ (8 ^ 67);
        q[56] = 124 ^ 111;
        q[57] = (((182 ^ 128) + (54 ^ 65)) - (((92 + 140) - 120) + 59)) + ((16 + 113) - 26) + 26;
        q[58] = ((90 + 90) - 104) + 56;
        q[59] = (((35 ^ 0) + (40 ^ 24)) - (-(89 ^ 120))) + (58 ^ 43);
        q[60] = 188 ^ 137;
        q[61] = (95 ^ 47) ^ (102 ^ 44);
        q[62] = (((23 + 91) - 60) + 91) ^ (((68 + 46) - 47) + 103);
        q[63] = (2 ^ 102) ^ (106 ^ 50);
        q[64] = 145 ^ 172;
        q[65] = 188 ^ 130;
        q[66] = 109 ^ 90;
        q[67] = (62 ^ 9) ^ (172 ^ 163);
        q[68] = (((139 + 126) - 207) + 131) ^ (((102 + 57) - 120) + 100);
        q[69] = 82 ^ 107;
        q[70] = 192 ^ 132;
        q[71] = (((47 + 199) - 204) + 199) ^ (((92 + 10) - (-53)) + 25);
        q[72] = (18 ^ 10) ^ (60 ^ 98);
        q[73] = 238 ^ 169;
        q[74] = (254 ^ 162) ^ (79 ^ 91);
        q[75] = 219 ^ 155;
        q[76] = 206 ^ 143;
        q[77] = (19 ^ 122) ^ (229 ^ 179);
        q[78] = (23 ^ 66) ^ (99 ^ 116);
        q[79] = 67 ^ 0;
        q[80] = (((202 + 34) - 96) + 73) ^ (((86 + 64) - 136) + 142);
        q[81] = 16 ^ 90;
        q[82] = 143 ^ 196;
        q[83] = 208 ^ 156;
        q[84] = (236 ^ 189) ^ (75 ^ 87);
        q[85] = 81 ^ 0;
        q[86] = (((115 + 170) - 131) + 67) ^ (((79 + 27) - 99) + 136);
        q[87] = 25 ^ 74;
        q[88] = (140 ^ 151) ^ (81 ^ 5);
        q[89] = (118 ^ 6) ^ (4 ^ 18);
        q[90] = (((86 + 178) - 233) + 224) ^ (((16 + 65) - (-38)) + 44);
        q[91] = 208 ^ 141;
        q[92] = 118 ^ 40;
        q[93] = 103 ^ 7;
        q[94] = (25 ^ 41) ^ (115 ^ 34);
        q[95] = 232 ^ 138;
        q[96] = 108 ^ 15;
        q[97] = (71 ^ 89) ^ (241 ^ 139);
        q[98] = 113 ^ 22;
        q[99] = (102 ^ 125) ^ (10 ^ 106);
        q[100] = (36 ^ 60) ^ (36 ^ 64);
        q[101] = 197 ^ 191;
        q[102] = (((160 ^ 144) + (23 ^ 24)) - (188 ^ 159)) + (211 ^ 188);
        q[103] = (((76 ^ 23) + (178 ^ 130)) - (69 ^ 120)) + (248 ^ 198);
        q[104] = ((76 + 24) - 89) + 145;
        q[105] = ((25 + 86) - 48) + 94;
        q[106] = ((156 + 46) - 69) + 25;
        q[107] = (((118 ^ 92) + (105 ^ 52)) - (-(78 ^ 64))) + (59 ^ 49);
        q[108] = (((162 ^ 199) + (106 ^ 14)) - (59 ^ 84)) + (170 ^ 149);
        q[109] = 111 ^ 95;
        q[110] = 26 ^ 40;
        q[111] = 44 ^ 120;
        q[112] = ((126 + 106) - 217) + 112;
        q[113] = (((97 ^ 42) + (165 ^ 162)) - (-(114 ^ 111))) + (32 ^ 50);
        q[114] = 69 ^ 52;
        q[115] = (((79 + 119) - 140) + 77) ^ (((139 + 172) - 284) + 155);
        q[116] = (139 ^ 169) ^ (107 ^ 122);
        q[117] = 205 ^ 165;
        q[118] = (((202 ^ 130) + (81 ^ 113)) - (-(114 ^ 90))) + (110 ^ 92);
        q[119] = ((150 + 100) - 219) + 162;
        q[120] = -" ".length();
        q[121] = (-16394) & 16893;
        q[122] = (-22705) & 32703;
        q[123] = (-6002) & 574930929;
    }

    public static void k() {
        a((q[108] ^ f542i) ^ f542i, (q[104] ^ f542i) ^ f542i, (q[4] ^ f542i) ^ f542i, (q[0] ^ f542i) ^ f542i);
        a((q[37] ^ f542i) ^ f542i, (q[109] ^ f542i) ^ f542i, (q[56] ^ f542i) ^ f542i, (q[30] ^ f542i) ^ f542i);
        int i2 = (q[109] ^ f542i) ^ f542i;
        int i3 = (q[37] ^ f542i) ^ f542i;
        int i4 = (q[19] ^ f542i) ^ f542i;
        int[] iArr = new int[(q[0] ^ f542i) ^ f542i];
        iArr[(q[1] ^ f542i) ^ f542i] = (q[30] ^ f542i) ^ f542i;
        iArr[(q[3] ^ f542i) ^ f542i] = (q[1] ^ f542i) ^ f542i;
        a(i2, i3, i4, iArr);
        int i5 = (q[109] ^ f542i) ^ f542i;
        int i6 = (q[110] ^ f542i) ^ f542i;
        int i7 = (q[19] ^ f542i) ^ f542i;
        int[] iArr2 = new int[(q[0] ^ f542i) ^ f542i];
        iArr2[(q[1] ^ f542i) ^ f542i] = (q[30] ^ f542i) ^ f542i;
        iArr2[(q[3] ^ f542i) ^ f542i] = (q[3] ^ f542i) ^ f542i;
        a(i5, i6, i7, iArr2);
        a((q[110] ^ f542i) ^ f542i, (q[109] ^ f542i) ^ f542i, (q[53] ^ f542i) ^ f542i, (q[1] ^ f542i) ^ f542i);
        int i8 = (q[7] ^ f542i) ^ f542i;
        int i9 = (q[108] ^ f542i) ^ f542i;
        int i10 = (q[13] ^ f542i) ^ f542i;
        int[] iArr3 = new int[(q[0] ^ f542i) ^ f542i];
        iArr3[(q[1] ^ f542i) ^ f542i] = (q[1] ^ f542i) ^ f542i;
        iArr3[(q[3] ^ f542i) ^ f542i] = (q[0] ^ f542i) ^ f542i;
        a(i8, i9, i10, iArr3);
        a((q[108] ^ f542i) ^ f542i, (q[7] ^ f542i) ^ f542i, (q[47] ^ f542i) ^ f542i, (q[3] ^ f542i) ^ f542i);
        a((q[6] ^ f542i) ^ f542i, (q[102] ^ f542i) ^ f542i, (q[77] ^ f542i) ^ f542i, (q[1] ^ f542i) ^ f542i);
        a((q[102] ^ f542i) ^ f542i, (q[6] ^ f542i) ^ f542i, (q[77] ^ f542i) ^ f542i, (q[1] ^ f542i) ^ f542i);
        a((q[102] ^ f542i) ^ f542i, (q[12] ^ f542i) ^ f542i, (q[77] ^ f542i) ^ f542i, (q[3] ^ f542i) ^ f542i);
        a((q[102] ^ f542i) ^ f542i, (q[18] ^ f542i) ^ f542i, (q[77] ^ f542i) ^ f542i, (q[0] ^ f542i) ^ f542i);
        a((q[56] ^ f542i) ^ f542i, (q[70] ^ f542i) ^ f542i, (q[46] ^ f542i) ^ f542i, (q[3] ^ f542i) ^ f542i);
        a((q[56] ^ f542i) ^ f542i, (q[24] ^ f542i) ^ f542i, (q[46] ^ f542i) ^ f542i, (q[1] ^ f542i) ^ f542i);
        a((q[6] ^ f542i) ^ f542i, (q[12] ^ f542i) ^ f542i, (q[47] ^ f542i) ^ f542i, (q[1] ^ f542i) ^ f542i);
        a((q[6] ^ f542i) ^ f542i, (q[18] ^ f542i) ^ f542i, (q[47] ^ f542i) ^ f542i, (q[3] ^ f542i) ^ f542i);
        a((q[6] ^ f542i) ^ f542i, (q[111] ^ f542i) ^ f542i, (q[47] ^ f542i) ^ f542i, (q[0] ^ f542i) ^ f542i);
        a((q[12] ^ f542i) ^ f542i, (q[6] ^ f542i) ^ f542i, (q[41] ^ f542i) ^ f542i, (q[1] ^ f542i) ^ f542i);
        a((q[12] ^ f542i) ^ f542i, (q[18] ^ f542i) ^ f542i, (q[41] ^ f542i) ^ f542i, (q[3] ^ f542i) ^ f542i);
        a((q[12] ^ f542i) ^ f542i, (q[111] ^ f542i) ^ f542i, (q[41] ^ f542i) ^ f542i, (q[0] ^ f542i) ^ f542i);
        a((q[18] ^ f542i) ^ f542i, (q[6] ^ f542i) ^ f542i, (q[46] ^ f542i) ^ f542i, (q[1] ^ f542i) ^ f542i);
        a((q[18] ^ f542i) ^ f542i, (q[12] ^ f542i) ^ f542i, (q[46] ^ f542i) ^ f542i, (q[3] ^ f542i) ^ f542i);
        a((q[18] ^ f542i) ^ f542i, (q[111] ^ f542i) ^ f542i, (q[46] ^ f542i) ^ f542i, (q[0] ^ f542i) ^ f542i);
        a((q[33] ^ f542i) ^ f542i, (q[89] ^ f542i) ^ f542i, (q[51] ^ f542i) ^ f542i, (q[3] ^ f542i) ^ f542i);
        a((q[33] ^ f542i) ^ f542i, (q[60] ^ f542i) ^ f542i, (q[12] ^ f542i) ^ f542i, (q[1] ^ f542i) ^ f542i);
        a((q[34] ^ f542i) ^ f542i, (q[89] ^ f542i) ^ f542i, (q[51] ^ f542i) ^ f542i, (q[3] ^ f542i) ^ f542i);
        a((q[8] ^ f542i) ^ f542i, (q[89] ^ f542i) ^ f542i, (q[51] ^ f542i) ^ f542i, (q[3] ^ f542i) ^ f542i);
        a((q[37] ^ f542i) ^ f542i, (q[36] ^ f542i) ^ f542i, (q[56] ^ f542i) ^ f542i, (q[30] ^ f542i) ^ f542i);
        a((q[52] ^ f542i) ^ f542i, (q[112] ^ f542i) ^ f542i, (q[53] ^ f542i) ^ f542i, (q[1] ^ f542i) ^ f542i);
        a((q[52] ^ f542i) ^ f542i, (q[113] ^ f542i) ^ f542i, (q[15] ^ f542i) ^ f542i, (q[30] ^ f542i) ^ f542i);
        a((q[52] ^ f542i) ^ f542i, (q[114] ^ f542i) ^ f542i, (q[15] ^ f542i) ^ f542i, (q[0] ^ f542i) ^ f542i);
        a((q[70] ^ f542i) ^ f542i, (q[56] ^ f542i) ^ f542i, (q[46] ^ f542i) ^ f542i, (q[1] ^ f542i) ^ f542i);
        a((q[29] ^ f542i) ^ f542i, (q[57] ^ f542i) ^ f542i, (q[63] ^ f542i) ^ f542i, (q[1] ^ f542i) ^ f542i);
        a((q[89] ^ f542i) ^ f542i, (q[33] ^ f542i) ^ f542i, (q[51] ^ f542i) ^ f542i, (q[3] ^ f542i) ^ f542i);
        a((q[114] ^ f542i) ^ f542i, (q[52] ^ f542i) ^ f542i, (q[9] ^ f542i) ^ f542i, (q[32] ^ f542i) ^ f542i);
        a((q[112] ^ f542i) ^ f542i, (q[52] ^ f542i) ^ f542i, (q[53] ^ f542i) ^ f542i, (q[0] ^ f542i) ^ f542i);
        a((q[113] ^ f542i) ^ f542i, (q[52] ^ f542i) ^ f542i, (q[15] ^ f542i) ^ f542i, (q[30] ^ f542i) ^ f542i);
        a((q[57] ^ f542i) ^ f542i, (q[29] ^ f542i) ^ f542i, (q[63] ^ f542i) ^ f542i, (q[3] ^ f542i) ^ f542i);
        int i11 = (q[1] ^ f542i) ^ f542i;
        int i12 = (q[99] ^ f542i) ^ f542i;
        int i13 = (q[115] ^ f542i) ^ f542i;
        int[] iArr4 = new int[(q[3] ^ f542i) ^ f542i];
        iArr4[(q[1] ^ f542i) ^ f542i] = (q[1] ^ f542i) ^ f542i;
        a(i11, i12, i13, iArr4);
        int i14 = (q[99] ^ f542i) ^ f542i;
        int i15 = (q[1] ^ f542i) ^ f542i;
        int i16 = (q[115] ^ f542i) ^ f542i;
        int[] iArr5 = new int[(q[3] ^ f542i) ^ f542i];
        iArr5[(q[1] ^ f542i) ^ f542i] = (q[1] ^ f542i) ^ f542i;
        a(i14, i15, i16, iArr5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(int i2) {
        Integer num = new Integer((q[111] ^ f542i) ^ f542i);
        if (f539b.containsKey(num)) {
            f539b.remove(num);
        }
        Vector vector = new Vector();
        f539b.put(num, vector);
        int i3 = ((q[6] ^ f542i) ^ f542i) + C0059ce.m206c().ht;
        int i4 = (q[47] ^ f542i) ^ f542i;
        int[] iArr = new int[(q[3] ^ f542i) ^ f542i];
        iArr[(q[1] ^ f542i) ^ f542i] = C0059ce.m206c().ht;
        vector.addElement(new J(i3, i4, iArr));
        int[] iArrM258a = m258a(i2);
        if (iArrM258a == null) {
            C0075cu.b.e(Y.b("#\u001d\u009a\t\u000fE\u0006\u0007ẫU\u001a\u008b\u0005E\u0006\u0007ọ\fNŶǘẸ\u001c\bHŤ\u0007"), (q[1] ^ f542i) ^ f542i);
            return;
        }
        if (E.d == 0) {
            if (!f538f && iArrM258a.length > ((q[30] ^ f542i) ^ f542i)) {
                for (int i5 = (q[1] ^ f542i) ^ f542i; i5 < C0059ce.m206c().f233a.length; i5++) {
                    cE cEVar = C0059ce.m206c().f233a[i5];
                    if (cEVar != null && (cEVar.a.O == ((q[118] ^ f542i) ^ f542i) || (cEVar.a.O == ((q[119] ^ f542i) ^ f542i) && cEVar.jw > ((q[3] ^ f542i) ^ f542i)))) {
                        f538f = (q[3] ^ f542i) ^ f542i;
                        f543h = (q[1] ^ f542i) ^ f542i;
                        c = System.currentTimeMillis();
                        C0073cs.f345a.f99h = null;
                        C0014an.a().a(((q[1] ^ f542i) ^ f542i) == true ? (byte) 1 : (byte) 0, ((q[3] ^ f542i) ^ f542i) == true ? (byte) 1 : (byte) 0, ((q[120] ^ f542i) ^ f542i) == true ? (byte) 1 : (byte) 0, cEVar.a.O);
                        return;
                    }
                }
            }
            if (f538f && !f543h && (C0073cs.f345a.f99h == null || System.currentTimeMillis() - c < 500)) {
                return;
            }
            if (f538f && !f543h) {
                for (int length = iArrM258a.length - ((q[3] ^ f542i) ^ f542i); length >= ((q[0] ^ f542i) ^ f542i); length--) {
                    for (int i6 = (q[1] ^ f542i) ^ f542i; i6 < C0073cs.f345a.f99h.length; i6++) {
                        if (C0073cs.f345a.f99h[i6].indexOf(C0023aw.h[iArrM258a[length]]) != ((q[120] ^ f542i) ^ f542i)) {
                            f543h = (q[3] ^ f542i) ^ f542i;
                            C0014an.a().E(i6);
                            return;
                        }
                    }
                }
                f543h = (q[3] ^ f542i) ^ f542i;
            }
        }
        int i7 = C0023aw.f175h;
        int i8 = iArrM258a[(q[3] ^ f542i) ^ f542i];
        if (i7 == ((q[37] ^ f542i) ^ f542i) && i8 == ((q[36] ^ f542i) ^ f542i)) {
            J.b((q[49] ^ f542i) ^ f542i, (q[121] ^ f542i) ^ f542i);
            return;
        }
        if (i7 == ((q[36] ^ f542i) ^ f542i) && i8 == ((q[4] ^ f542i) ^ f542i)) {
            J.b((q[49] ^ f542i) ^ f542i, (q[121] ^ f542i) ^ f542i);
        } else {
            if (i7 != iArrM258a[(q[1] ^ f542i) ^ f542i] || C0059ce.ca || C0064cj.bj) {
                return;
            }
            b(i8);
        }
    }

    public void l() {
        C0073cs.f345a.f121m.removeAllElements();
        C0073cs.f345a.f121m.addElement(new C0063ci(Y.b("TU?\u0012\t\u001cR\u0003ỉ\u001c"), F.a(), (q[116] ^ f542i) ^ f542i, (Object) null));
        String[] strArr = new String[(q[47] ^ f542i) ^ f542i];
        strArr[(q[1] ^ f542i) ^ f542i] = Y.b("<\u0007\u008f\u000eHŴỗ\u001b");
        strArr[(q[3] ^ f542i) ^ f542i] = Y.b("&\u0014\u0003Ộ\u000b");
        strArr[(q[0] ^ f542i) ^ f542i] = Y.b("0\u0014\u0017\u0003\t");
        strArr[(q[30] ^ f542i) ^ f542i] = Y.b("*\u0014\u0000\u0000H\rẫ\u0006");
        strArr[(q[32] ^ f542i) ^ f542i] = Y.b(".\u001c\n\u0002");
        strArr[(q[7] ^ f542i) ^ f542i] = Y.b("1\u0014\u001c\u0003\t\u0017\u0006");
        strArr[(q[40] ^ f542i) ^ f542i] = Y.b("<ǅǏ\t\u000fE\u001e\u000e\u0001");
        strArr[(q[10] ^ f542i) ^ f542i] = Y.b("+\u001a\u0002\u0003");
        strArr[(q[38] ^ f542i) ^ f542i] = Y.b("&\u0012ćG \u0085\u001c\u0007H&Ǐ\t");
        strArr[(q[11] ^ f542i) ^ f542i] = Y.b("8\u001a\u001a\u0006\u001d\u0003\u0017\u001a");
        for (int i2 = (q[1] ^ f542i) ^ f542i; i2 < strArr.length; i2++) {
            String str = strArr[i2];
            if (a.containsKey(str)) {
                C0073cs.f345a.f121m.addElement(new C0063ci(str, a(), (q[3] ^ f542i) ^ f542i, a.get(str)));
            }
        }
        F.D = Y.b("08/7HHR'¨;&G<,<'");
        C0073cs.f345a.d((C0059ce) null);
        C0073cs.f345a.cl = (q[116] ^ f542i) ^ f542i;
        C0073cs.f345a.cc = (q[82] ^ f542i) ^ f542i;
        C0073cs.f345a.cC = C0073cs.f345a.bD - (C0073cs.f345a.cc + ((q[17] ^ f542i) ^ f542i));
        C0073cs.f345a.cu();
        C0073cs.f345a.bY();
    }

    public static void a(int i2, int i3, int i4, int[] iArr) {
        Integer num = new Integer(i2);
        if (!f539b.containsKey(num)) {
            f539b.put(num, new Vector());
        }
        ((Vector) f539b.get(num)).addElement(new J(i3, i4, iArr));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m254a(int[] iArr) {
        C0073cs.f345a.f121m.removeAllElements();
        for (int i2 = (q[1] ^ f542i) ^ f542i; i2 < iArr.length; i2++) {
            if ((C0059ce.m206c().ht != 0 || (iArr[i2] != ((q[9] ^ f542i) ^ f542i) && iArr[i2] != ((q[15] ^ f542i) ^ f542i))) && ((C0059ce.m206c().ht != ((q[3] ^ f542i) ^ f542i) || (iArr[i2] != ((q[2] ^ f542i) ^ f542i) && iArr[i2] != ((q[15] ^ f542i) ^ f542i))) && (C0059ce.m206c().ht != ((q[0] ^ f542i) ^ f542i) || (iArr[i2] != ((q[2] ^ f542i) ^ f542i) && iArr[i2] != ((q[9] ^ f542i) ^ f542i))))) {
                C0073cs.f345a.f121m.addElement(new C0063ci(m257a(iArr[i2]), this, (q[0] ^ f542i) ^ f542i, new Integer(iArr[i2])));
            }
        }
        C0073cs.f345a.f121m.addElement(new C0063ci(Y.b("TU?\u0012\t\u001cR\u0003ỉ\u001c"), this, (q[30] ^ f542i) ^ f542i, (Object) null));
        F.D = Y.b("08/7HHR-Ị;NŷẺ");
        C0073cs.f345a.d((C0059ce) null);
        C0073cs.f345a.cl = (q[116] ^ f542i) ^ f542i;
        C0073cs.f345a.cc = (q[82] ^ f542i) ^ f542i;
        C0073cs.f345a.cC = C0073cs.f345a.bD - (C0073cs.f345a.cc + ((q[17] ^ f542i) ^ f542i));
        C0073cs.f345a.cu();
        C0073cs.f345a.bY();
    }

    public static int[] a(int i2, int[] iArr) {
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        for (int i3 = (q[1] ^ f542i) ^ f542i; i3 < iArr.length; i3++) {
            vector2.addElement(new Integer(iArr[i3]));
        }
        Vector vector3 = (Vector) f539b.get(new Integer(iArr[iArr.length - ((q[3] ^ f542i) ^ f542i)]));
        if (vector3 != null) {
            for (int i4 = (q[1] ^ f542i) ^ f542i; i4 < vector3.size(); i4++) {
                J j2 = (J) vector3.elementAt(i4);
                if (i2 == j2.bb) {
                    int[] iArr2 = new int[iArr.length + ((q[3] ^ f542i) ^ f542i)];
                    System.arraycopy(iArr, (q[1] ^ f542i) ^ f542i, iArr2, (q[1] ^ f542i) ^ f542i, iArr.length);
                    iArr2[iArr2.length - ((q[3] ^ f542i) ^ f542i)] = i2;
                    return iArr2;
                }
                if (!vector2.contains(new Integer(j2.bb))) {
                    int[] iArr3 = new int[iArr.length + ((q[3] ^ f542i) ^ f542i)];
                    System.arraycopy(iArr, (q[1] ^ f542i) ^ f542i, iArr3, (q[1] ^ f542i) ^ f542i, iArr.length);
                    iArr3[iArr3.length - ((q[3] ^ f542i) ^ f542i)] = j2.bb;
                    int[] iArrB = b(i2, iArr3);
                    if (iArrB != null) {
                        vector.addElement(iArrB);
                    }
                }
            }
        }
        int length = (q[122] ^ f542i) ^ f542i;
        int[] iArr4 = null;
        for (int i5 = (q[1] ^ f542i) ^ f542i; i5 < vector.size(); i5++) {
            int[] iArr5 = (int[]) vector.elementAt(i5);
            int i6 = !c(iArr5) ? (q[3] ^ f542i) ^ f542i : (q[1] ^ f542i) ^ f542i;
            int i7 = (C0059ce.m206c().f287a.i > ((q[35] ^ f542i) ^ f542i) || !a(iArr5)) ? (q[3] ^ f542i) ^ f542i : (q[1] ^ f542i) ^ f542i;
            if (i6 != 0 && i7 != 0 && iArr5.length < length) {
                length = iArr5.length;
                iArr4 = iArr5;
            }
        }
        return iArr4;
    }

    public void m() {
        C0073cs.f345a.f121m.removeAllElements();
        C0073cs.f345a.f121m.addElement(new C0063ci(Y.b("TU?\u0012\t\u001cR\u0003ỉ\u001c"), F.a(), (q[116] ^ f542i) ^ f542i, (Object) null));
        Enumeration enumerationKeys = a.keys();
        while (enumerationKeys.hasMoreElements()) {
            String str = (String) enumerationKeys.nextElement();
            C0073cs.f345a.f121m.addElement(new C0063ci(str, a(), (q[3] ^ f542i) ^ f542i, a.get(str)));
        }
        F.D = Y.b("08/7HHR'¨;&G<,<'");
        C0073cs.f345a.d((C0059ce) null);
        C0073cs.f345a.cl = (q[116] ^ f542i) ^ f542i;
        C0073cs.f345a.cc = (q[82] ^ f542i) ^ f542i;
        C0073cs.f345a.cC = C0073cs.f345a.bD - (C0073cs.f345a.cc + ((q[17] ^ f542i) ^ f542i));
        C0073cs.f345a.cu();
        C0073cs.f345a.bY();
    }

    public static C0082e a() {
        if (f540a == null) {
            f540a = new C0082e();
        }
        return f540a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean b(int[] iArr) {
        for (int i2 = (q[1] ^ f542i) ^ f542i; i2 < iArr.length; i2++) {
            for (int i3 = i2 + ((q[3] ^ f542i) ^ f542i); i3 < iArr.length; i3++) {
                if (iArr[i2] == iArr[i3]) {
                    return (q[3] ^ f542i) ^ f542i;
                }
            }
        }
        return (q[1] ^ f542i) ^ f542i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [boolean] */
    static {
        j();
        f539b = new Hashtable();
        a = new Hashtable();
        i = new int[q[0]];
        r = new int[q[0]];
        o = new int[q[0]];
        f541g = q[3];
        int[] iArr = new int[q[16]];
        iArr[q[1]] = q[9];
        iArr[q[3]] = q[10];
        iArr[q[0]] = q[38];
        iArr[q[30]] = q[11];
        iArr[q[32]] = q[41];
        iArr[q[7]] = q[46];
        iArr[q[40]] = q[13];
        iArr[q[10]] = q[47];
        iArr[q[38]] = q[42];
        iArr[q[11]] = q[43];
        iArr[q[47]] = q[14];
        iArr[q[41]] = q[44];
        iArr[q[46]] = q[45];
        iArr[q[13]] = q[12];
        e = iArr;
        int[] iArr2 = new int[q[54]];
        iArr2[q[1]] = q[15];
        iArr2[q[3]] = q[16];
        iArr2[q[0]] = q[54];
        iArr2[q[30]] = q[17];
        iArr2[q[32]] = q[48];
        iArr2[q[7]] = q[55];
        iArr2[q[40]] = q[19];
        iArr2[q[10]] = q[56];
        iArr2[q[38]] = q[49];
        iArr2[q[11]] = q[50];
        iArr2[q[47]] = q[20];
        iArr2[q[41]] = q[51];
        iArr2[q[46]] = q[53];
        iArr2[q[13]] = q[52];
        iArr2[q[16]] = q[18];
        j = iArr2;
        int[] iArr3 = new int[q[56]];
        iArr3[q[1]] = q[2];
        iArr3[q[3]] = q[1];
        iArr3[q[0]] = q[3];
        iArr3[q[30]] = q[0];
        iArr3[q[32]] = q[30];
        iArr3[q[7]] = q[32];
        iArr3[q[40]] = q[7];
        iArr3[q[10]] = q[40];
        iArr3[q[38]] = q[33];
        iArr3[q[11]] = q[34];
        iArr3[q[47]] = q[8];
        iArr3[q[41]] = q[35];
        iArr3[q[46]] = q[39];
        iArr3[q[13]] = q[4];
        iArr3[q[16]] = q[36];
        iArr3[q[54]] = q[37];
        iArr3[q[17]] = q[109];
        iArr3[q[48]] = q[110];
        iArr3[q[55]] = q[6];
        l = iArr3;
        int[] iArr4 = new int[q[47]];
        iArr4[q[1]] = q[90];
        iArr4[q[3]] = q[91];
        iArr4[q[0]] = q[92];
        iArr4[q[30]] = q[93];
        iArr4[q[32]] = q[94];
        iArr4[q[7]] = q[95];
        iArr4[q[40]] = q[96];
        iArr4[q[10]] = q[97];
        iArr4[q[38]] = q[89];
        iArr4[q[11]] = q[98];
        k = iArr4;
        int[] iArr5 = new int[q[40]];
        iArr5[q[1]] = q[25];
        iArr5[q[3]] = q[26];
        iArr5[q[0]] = q[27];
        iArr5[q[30]] = q[28];
        iArr5[q[32]] = q[24];
        iArr5[q[7]] = q[31];
        p = iArr5;
        int[] iArr6 = new int[q[19]];
        iArr6[q[1]] = q[77];
        iArr6[q[3]] = q[75];
        iArr6[q[0]] = q[76];
        iArr6[q[30]] = q[78];
        iArr6[q[32]] = q[79];
        iArr6[q[7]] = q[70];
        iArr6[q[40]] = q[71];
        iArr6[q[10]] = q[72];
        iArr6[q[38]] = q[73];
        iArr6[q[11]] = q[74];
        iArr6[q[47]] = q[80];
        iArr6[q[41]] = q[81];
        iArr6[q[46]] = q[82];
        iArr6[q[13]] = q[83];
        iArr6[q[16]] = q[84];
        iArr6[q[54]] = q[88];
        iArr6[q[17]] = q[29];
        iArr6[q[48]] = q[85];
        iArr6[q[55]] = q[86];
        iArr6[q[56]] = q[87];
        m = iArr6;
        int[] iArr7 = new int[q[30]];
        iArr7[q[1]] = q[99];
        iArr7[q[3]] = q[100];
        iArr7[q[0]] = q[101];
        n = iArr7;
        int[] iArr8 = new int[q[0]];
        iArr8[q[1]] = q[102];
        iArr8[q[3]] = q[103];
        h = iArr8;
        int[] iArr9 = new int[q[30]];
        iArr9[q[1]] = q[57];
        iArr9[q[3]] = q[58];
        iArr9[q[0]] = q[59];
        g = iArr9;
        int[] iArr10 = new int[q[7]];
        iArr10[q[1]] = q[108];
        iArr10[q[3]] = q[104];
        iArr10[q[0]] = q[105];
        iArr10[q[30]] = q[106];
        iArr10[q[32]] = q[107];
        f = iArr10;
        q();
        k();
        n();
        f542i = q[123];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m255a(int i2) {
        for (int i3 = (q[1] ^ f542i) ^ f542i; i3 < k.length; i3++) {
            if (k[i3] == i2) {
                return (q[3] ^ f542i) ^ f542i;
            }
        }
        return (q[1] ^ f542i) ^ f542i;
    }

    public static int[] b(int i2, int[] iArr) {
        Vector vector = new Vector();
        Vector vector2 = new Vector();
        for (int i3 = (q[1] ^ f542i) ^ f542i; i3 < iArr.length; i3++) {
            vector2.addElement(new Integer(iArr[i3]));
        }
        Vector vector3 = (Vector) f539b.get(new Integer(iArr[iArr.length - ((q[3] ^ f542i) ^ f542i)]));
        if (vector3 != null) {
            for (int i4 = (q[1] ^ f542i) ^ f542i; i4 < vector3.size(); i4++) {
                if (((J) vector3.elementAt(i4)).bb == i2) {
                    int[] iArr2 = new int[iArr.length + ((q[3] ^ f542i) ^ f542i)];
                    System.arraycopy(iArr, (q[1] ^ f542i) ^ f542i, iArr2, (q[1] ^ f542i) ^ f542i, iArr.length);
                    iArr2[iArr2.length - ((q[3] ^ f542i) ^ f542i)] = i2;
                    return iArr2;
                }
            }
            for (int i5 = (q[1] ^ f542i) ^ f542i; i5 < vector3.size(); i5++) {
                J j2 = (J) vector3.elementAt(i5);
                if (!vector2.contains(new Integer(j2.bb))) {
                    int[] iArr3 = new int[iArr.length + ((q[3] ^ f542i) ^ f542i)];
                    System.arraycopy(iArr, (q[1] ^ f542i) ^ f542i, iArr3, (q[1] ^ f542i) ^ f542i, iArr.length);
                    iArr3[iArr3.length - ((q[3] ^ f542i) ^ f542i)] = j2.bb;
                    int[] iArrB = b(i2, iArr3);
                    if (iArrB != null) {
                        vector.addElement(iArrB);
                    }
                }
            }
        }
        int length = (q[122] ^ f542i) ^ f542i;
        int[] iArr4 = null;
        for (int i6 = (q[1] ^ f542i) ^ f542i; i6 < vector.size(); i6++) {
            int[] iArr5 = (int[]) vector.elementAt(i6);
            if (!b(iArr5)) {
                int i7 = !c(iArr5) ? (q[3] ^ f542i) ^ f542i : (q[1] ^ f542i) ^ f542i;
                int i8 = (C0059ce.m206c().f287a.i <= ((q[35] ^ f542i) ^ f542i) && a(iArr5) && ((C0023aw.f175h < ((q[25] ^ f542i) ^ f542i) || C0023aw.f175h > ((q[31] ^ f542i) ^ f542i)) ? (q[1] ^ f542i) ^ f542i : (q[3] ^ f542i) ^ f542i) == 0 && ((i2 < ((q[25] ^ f542i) ^ f542i) || i2 > ((q[31] ^ f542i) ^ f542i)) ? (q[1] ^ f542i) ^ f542i : (q[3] ^ f542i) ^ f542i) == 0) ? (q[1] ^ f542i) ^ f542i : (q[3] ^ f542i) ^ f542i;
                if (i7 != 0 && i8 != 0 && iArr5.length < length) {
                    length = iArr5.length;
                    iArr4 = iArr5;
                }
            }
        }
        return iArr4;
    }

    public static void n() {
        a.put(Y.b("<\u0007\u008f\u000eHŴỗ\u001b"), l);
        a.put(Y.b("&\u0014\u0003Ộ\u000b"), e);
        a.put(Y.b("0\u0014\u0017\u0003\t"), j);
        a.put(Y.b(".\u001c\n\u0002"), m);
        a.put(Y.b("<ǅǏ\t\u000fE\u001e\u000e\u0001"), k);
        a.put(Y.b("+\u001a\u0002\u0003"), p);
        a.put(Y.b("&\u0012ćG \u0085\u001c\u0007H&Ǐ\t"), n);
        a.put(Y.b("8\u001a\u001a\u0006\u001d\u0003\u0017\u001a"), h);
        a.put(Y.b("1\u0014\u001c\u0003\t\u0017\u0006"), g);
        a.put(Y.b("*\u0014\u0000\u0000H\rẫ\u0006"), f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void o() {
        C0064cj.a(((q[1] ^ f542i) ^ f542i) == true ? (byte) 1 : (byte) 0);
        C0014an.a().dS();
        C0059ce.aU = (q[1] ^ f542i) ^ f542i;
    }

    public static void p() {
        if (E.d()) {
            b = System.currentTimeMillis() + 1000;
            return;
        }
        if (f537e) {
            if (((f544j == ((q[111] ^ f542i) ^ f542i) || f544j == ((q[117] ^ f542i) ^ f542i)) && C0059ce.m206c().f287a.i <= ((q[54] ^ f542i) ^ f542i)) || ((f544j >= ((q[90] ^ f542i) ^ f542i) && f544j <= ((q[98] ^ f542i) ^ f542i) && C0059ce.m206c().f287a.i <= ((q[2] ^ f542i) ^ f542i)) || ((f544j >= ((q[25] ^ f542i) ^ f542i) && f544j <= ((q[31] ^ f542i) ^ f542i) && C0059ce.m206c().f287a.i <= ((q[6] ^ f542i) ^ f542i)) || (f544j >= ((q[57] ^ f542i) ^ f542i) && f544j <= ((q[59] ^ f542i) ^ f542i) && C0059ce.m206c().f287a.i <= ((q[2] ^ f542i) ^ f542i))))) {
                C0075cu.b.e(Y.b(" \u0096\u0017G\u0000\n\u0092\u0001H\u0001\u0006\u0087\u0006\rR\u0001\u0000\u001cẩ\nH\u0013ẗO\u001c\u0007ǞẼ\u000b"), (q[1] ^ f542i) ^ f542i);
                r();
                return;
            } else if (C0023aw.f175h == f544j) {
                C0075cu.b.e(new StringBuffer().append(Y.b("Ÿ\u0096NŶỗ\u000bHO")).append(C0023aw.h[C0023aw.f175h]).toString(), (q[1] ^ f542i) ^ f542i);
                r();
                return;
            }
        }
        if (!f537e || System.currentTimeMillis() < b) {
            return;
        }
        b = System.currentTimeMillis() + E.I;
        int i2 = (q[1] ^ f542i) ^ f542i;
        if (m255a(f544j) && !m255a(C0023aw.f175h) && C0075cu.a(((q[51] ^ f542i) ^ f542i) == true ? (short) 1 : (short) 0) == null) {
            if (C0023aw.f175h == ((q[33] ^ f542i) ^ f542i) || C0023aw.f175h == ((q[8] ^ f542i) ^ f542i)) {
                a((q[34] ^ f542i) ^ f542i);
                i2 = (q[3] ^ f542i) ^ f542i;
            } else if (C0023aw.f175h == ((q[34] ^ f542i) ^ f542i)) {
                if (C0059ce.m206c().gV < C0023aw.eq / ((q[0] ^ f542i) ^ f542i)) {
                    a((q[8] ^ f542i) ^ f542i);
                } else {
                    a((q[33] ^ f542i) ^ f542i);
                }
                i2 = (q[3] ^ f542i) ^ f542i;
            } else {
                a((q[33] ^ f542i) ^ f542i);
                i2 = (q[3] ^ f542i) ^ f542i;
            }
        }
        if (i2 == 0) {
            a(f544j);
        }
    }

    public static void b(int i2) {
        Vector vector = (Vector) f539b.get(new Integer(C0023aw.f175h));
        if (vector != null) {
            for (int i3 = (q[1] ^ f542i) ^ f542i; i3 < vector.size(); i3++) {
                J j2 = (J) vector.elementAt(i3);
                if (j2.bb == i2) {
                    j2.bh();
                    return;
                }
            }
        }
        C0075cu.b.e(Y.b("#\u001d\u009a\t\u000fE\u0006\u0007ẫU\u001a\u000fẙ\u0006R\u0007\u0001Ẳ\u0000"), (q[1] ^ f542i) ^ f542i);
    }

    public static void q() {
        int[] iArr = new int[(q[0] ^ f542i) ^ f542i];
        iArr[(q[1] ^ f542i) ^ f542i] = (q[2] ^ f542i) ^ f542i;
        iArr[(q[3] ^ f542i) ^ f542i] = (q[1] ^ f542i) ^ f542i;
        m256b(iArr);
        int[] iArr2 = new int[(q[0] ^ f542i) ^ f542i];
        iArr2[(q[1] ^ f542i) ^ f542i] = (q[3] ^ f542i) ^ f542i;
        iArr2[(q[3] ^ f542i) ^ f542i] = (q[4] ^ f542i) ^ f542i;
        m256b(iArr2);
        int[] iArr3 = new int[(q[0] ^ f542i) ^ f542i];
        iArr3[(q[1] ^ f542i) ^ f542i] = (q[4] ^ f542i) ^ f542i;
        iArr3[(q[3] ^ f542i) ^ f542i] = (q[5] ^ f542i) ^ f542i;
        m256b(iArr3);
        int[] iArr4 = new int[(q[0] ^ f542i) ^ f542i];
        iArr4[(q[1] ^ f542i) ^ f542i] = (q[0] ^ f542i) ^ f542i;
        iArr4[(q[3] ^ f542i) ^ f542i] = (q[6] ^ f542i) ^ f542i;
        m256b(iArr4);
        int[] iArr5 = new int[(q[0] ^ f542i) ^ f542i];
        iArr5[(q[1] ^ f542i) ^ f542i] = (q[7] ^ f542i) ^ f542i;
        iArr5[(q[3] ^ f542i) ^ f542i] = (q[8] ^ f542i) ^ f542i;
        m256b(iArr5);
        int[] iArr6 = new int[(q[0] ^ f542i) ^ f542i];
        iArr6[(q[1] ^ f542i) ^ f542i] = (q[9] ^ f542i) ^ f542i;
        iArr6[(q[3] ^ f542i) ^ f542i] = (q[10] ^ f542i) ^ f542i;
        m256b(iArr6);
        int[] iArr7 = new int[(q[0] ^ f542i) ^ f542i];
        iArr7[(q[1] ^ f542i) ^ f542i] = (q[11] ^ f542i) ^ f542i;
        iArr7[(q[3] ^ f542i) ^ f542i] = (q[12] ^ f542i) ^ f542i;
        m256b(iArr7);
        int[] iArr8 = new int[(q[0] ^ f542i) ^ f542i];
        iArr8[(q[1] ^ f542i) ^ f542i] = (q[13] ^ f542i) ^ f542i;
        iArr8[(q[3] ^ f542i) ^ f542i] = (q[14] ^ f542i) ^ f542i;
        m256b(iArr8);
        int[] iArr9 = new int[(q[0] ^ f542i) ^ f542i];
        iArr9[(q[1] ^ f542i) ^ f542i] = (q[15] ^ f542i) ^ f542i;
        iArr9[(q[3] ^ f542i) ^ f542i] = (q[16] ^ f542i) ^ f542i;
        m256b(iArr9);
        int[] iArr10 = new int[(q[0] ^ f542i) ^ f542i];
        iArr10[(q[1] ^ f542i) ^ f542i] = (q[17] ^ f542i) ^ f542i;
        iArr10[(q[3] ^ f542i) ^ f542i] = (q[18] ^ f542i) ^ f542i;
        m256b(iArr10);
        int[] iArr11 = new int[(q[0] ^ f542i) ^ f542i];
        iArr11[(q[1] ^ f542i) ^ f542i] = (q[19] ^ f542i) ^ f542i;
        iArr11[(q[3] ^ f542i) ^ f542i] = (q[20] ^ f542i) ^ f542i;
        m256b(iArr11);
        int[] iArr12 = new int[(q[0] ^ f542i) ^ f542i];
        iArr12[(q[1] ^ f542i) ^ f542i] = (q[21] ^ f542i) ^ f542i;
        iArr12[(q[3] ^ f542i) ^ f542i] = (q[2] ^ f542i) ^ f542i;
        m256b(iArr12);
        int[] iArr13 = new int[(q[0] ^ f542i) ^ f542i];
        iArr13[(q[1] ^ f542i) ^ f542i] = (q[22] ^ f542i) ^ f542i;
        iArr13[(q[3] ^ f542i) ^ f542i] = (q[9] ^ f542i) ^ f542i;
        m256b(iArr13);
        int[] iArr14 = new int[(q[0] ^ f542i) ^ f542i];
        iArr14[(q[1] ^ f542i) ^ f542i] = (q[23] ^ f542i) ^ f542i;
        iArr14[(q[3] ^ f542i) ^ f542i] = (q[15] ^ f542i) ^ f542i;
        m256b(iArr14);
        int[] iArr15 = new int[(q[0] ^ f542i) ^ f542i];
        iArr15[(q[1] ^ f542i) ^ f542i] = (q[24] ^ f542i) ^ f542i;
        iArr15[(q[3] ^ f542i) ^ f542i] = (q[25] ^ f542i) ^ f542i;
        m256b(iArr15);
        int[] iArr16 = new int[(q[0] ^ f542i) ^ f542i];
        iArr16[(q[1] ^ f542i) ^ f542i] = (q[24] ^ f542i) ^ f542i;
        iArr16[(q[3] ^ f542i) ^ f542i] = (q[26] ^ f542i) ^ f542i;
        m256b(iArr16);
        int[] iArr17 = new int[(q[0] ^ f542i) ^ f542i];
        iArr17[(q[1] ^ f542i) ^ f542i] = (q[26] ^ f542i) ^ f542i;
        iArr17[(q[3] ^ f542i) ^ f542i] = (q[27] ^ f542i) ^ f542i;
        m256b(iArr17);
        int[] iArr18 = new int[(q[0] ^ f542i) ^ f542i];
        iArr18[(q[1] ^ f542i) ^ f542i] = (q[28] ^ f542i) ^ f542i;
        iArr18[(q[3] ^ f542i) ^ f542i] = (q[25] ^ f542i) ^ f542i;
        m256b(iArr18);
        int[] iArr19 = new int[(q[0] ^ f542i) ^ f542i];
        iArr19[(q[1] ^ f542i) ^ f542i] = (q[29] ^ f542i) ^ f542i;
        iArr19[(q[3] ^ f542i) ^ f542i] = (q[25] ^ f542i) ^ f542i;
        m256b(iArr19);
        int[] iArr20 = new int[(q[7] ^ f542i) ^ f542i];
        iArr20[(q[1] ^ f542i) ^ f542i] = (q[24] ^ f542i) ^ f542i;
        iArr20[(q[3] ^ f542i) ^ f542i] = (q[28] ^ f542i) ^ f542i;
        iArr20[(q[0] ^ f542i) ^ f542i] = (q[27] ^ f542i) ^ f542i;
        iArr20[(q[30] ^ f542i) ^ f542i] = (q[31] ^ f542i) ^ f542i;
        iArr20[(q[32] ^ f542i) ^ f542i] = (q[26] ^ f542i) ^ f542i;
        m256b(iArr20);
        int[] iArr21 = new int[(q[7] ^ f542i) ^ f542i];
        iArr21[(q[1] ^ f542i) ^ f542i] = (q[30] ^ f542i) ^ f542i;
        iArr21[(q[3] ^ f542i) ^ f542i] = (q[33] ^ f542i) ^ f542i;
        iArr21[(q[0] ^ f542i) ^ f542i] = (q[34] ^ f542i) ^ f542i;
        iArr21[(q[30] ^ f542i) ^ f542i] = (q[8] ^ f542i) ^ f542i;
        iArr21[(q[32] ^ f542i) ^ f542i] = (q[35] ^ f542i) ^ f542i;
        m256b(iArr21);
        int[] iArr22 = new int[(q[30] ^ f542i) ^ f542i];
        iArr22[(q[1] ^ f542i) ^ f542i] = (q[4] ^ f542i) ^ f542i;
        iArr22[(q[3] ^ f542i) ^ f542i] = (q[36] ^ f542i) ^ f542i;
        iArr22[(q[0] ^ f542i) ^ f542i] = (q[37] ^ f542i) ^ f542i;
        m256b(iArr22);
        int[] iArr23 = new int[(q[38] ^ f542i) ^ f542i];
        iArr23[(q[1] ^ f542i) ^ f542i] = (q[39] ^ f542i) ^ f542i;
        iArr23[(q[3] ^ f542i) ^ f542i] = (q[1] ^ f542i) ^ f542i;
        iArr23[(q[0] ^ f542i) ^ f542i] = (q[3] ^ f542i) ^ f542i;
        iArr23[(q[30] ^ f542i) ^ f542i] = (q[0] ^ f542i) ^ f542i;
        iArr23[(q[32] ^ f542i) ^ f542i] = (q[30] ^ f542i) ^ f542i;
        iArr23[(q[7] ^ f542i) ^ f542i] = (q[32] ^ f542i) ^ f542i;
        iArr23[(q[40] ^ f542i) ^ f542i] = (q[7] ^ f542i) ^ f542i;
        iArr23[(q[10] ^ f542i) ^ f542i] = (q[40] ^ f542i) ^ f542i;
        m256b(iArr23);
        int[] iArr24 = new int[(q[7] ^ f542i) ^ f542i];
        iArr24[(q[1] ^ f542i) ^ f542i] = (q[41] ^ f542i) ^ f542i;
        iArr24[(q[3] ^ f542i) ^ f542i] = (q[42] ^ f542i) ^ f542i;
        iArr24[(q[0] ^ f542i) ^ f542i] = (q[43] ^ f542i) ^ f542i;
        iArr24[(q[30] ^ f542i) ^ f542i] = (q[14] ^ f542i) ^ f542i;
        iArr24[(q[32] ^ f542i) ^ f542i] = (q[44] ^ f542i) ^ f542i;
        m256b(iArr24);
        int[] iArr25 = new int[(q[38] ^ f542i) ^ f542i];
        iArr25[(q[1] ^ f542i) ^ f542i] = (q[45] ^ f542i) ^ f542i;
        iArr25[(q[3] ^ f542i) ^ f542i] = (q[10] ^ f542i) ^ f542i;
        iArr25[(q[0] ^ f542i) ^ f542i] = (q[38] ^ f542i) ^ f542i;
        iArr25[(q[30] ^ f542i) ^ f542i] = (q[11] ^ f542i) ^ f542i;
        iArr25[(q[32] ^ f542i) ^ f542i] = (q[41] ^ f542i) ^ f542i;
        iArr25[(q[7] ^ f542i) ^ f542i] = (q[46] ^ f542i) ^ f542i;
        iArr25[(q[40] ^ f542i) ^ f542i] = (q[13] ^ f542i) ^ f542i;
        iArr25[(q[10] ^ f542i) ^ f542i] = (q[47] ^ f542i) ^ f542i;
        m256b(iArr25);
        int[] iArr26 = new int[(q[7] ^ f542i) ^ f542i];
        iArr26[(q[1] ^ f542i) ^ f542i] = (q[48] ^ f542i) ^ f542i;
        iArr26[(q[3] ^ f542i) ^ f542i] = (q[49] ^ f542i) ^ f542i;
        iArr26[(q[0] ^ f542i) ^ f542i] = (q[50] ^ f542i) ^ f542i;
        iArr26[(q[30] ^ f542i) ^ f542i] = (q[20] ^ f542i) ^ f542i;
        iArr26[(q[32] ^ f542i) ^ f542i] = (q[51] ^ f542i) ^ f542i;
        m256b(iArr26);
        int[] iArr27 = new int[(q[11] ^ f542i) ^ f542i];
        iArr27[(q[1] ^ f542i) ^ f542i] = (q[52] ^ f542i) ^ f542i;
        iArr27[(q[3] ^ f542i) ^ f542i] = (q[53] ^ f542i) ^ f542i;
        iArr27[(q[0] ^ f542i) ^ f542i] = (q[16] ^ f542i) ^ f542i;
        iArr27[(q[30] ^ f542i) ^ f542i] = (q[54] ^ f542i) ^ f542i;
        iArr27[(q[32] ^ f542i) ^ f542i] = (q[17] ^ f542i) ^ f542i;
        iArr27[(q[7] ^ f542i) ^ f542i] = (q[48] ^ f542i) ^ f542i;
        iArr27[(q[40] ^ f542i) ^ f542i] = (q[55] ^ f542i) ^ f542i;
        iArr27[(q[10] ^ f542i) ^ f542i] = (q[19] ^ f542i) ^ f542i;
        iArr27[(q[38] ^ f542i) ^ f542i] = (q[56] ^ f542i) ^ f542i;
        m256b(iArr27);
        int[] iArr28 = new int[(q[30] ^ f542i) ^ f542i];
        iArr28[(q[1] ^ f542i) ^ f542i] = (q[57] ^ f542i) ^ f542i;
        iArr28[(q[3] ^ f542i) ^ f542i] = (q[58] ^ f542i) ^ f542i;
        iArr28[(q[0] ^ f542i) ^ f542i] = (q[59] ^ f542i) ^ f542i;
        m256b(iArr28);
        int[] iArr29 = new int[(q[47] ^ f542i) ^ f542i];
        iArr29[(q[1] ^ f542i) ^ f542i] = (q[60] ^ f542i) ^ f542i;
        iArr29[(q[3] ^ f542i) ^ f542i] = (q[61] ^ f542i) ^ f542i;
        iArr29[(q[0] ^ f542i) ^ f542i] = (q[62] ^ f542i) ^ f542i;
        iArr29[(q[30] ^ f542i) ^ f542i] = (q[63] ^ f542i) ^ f542i;
        iArr29[(q[32] ^ f542i) ^ f542i] = (q[64] ^ f542i) ^ f542i;
        iArr29[(q[7] ^ f542i) ^ f542i] = (q[65] ^ f542i) ^ f542i;
        iArr29[(q[40] ^ f542i) ^ f542i] = (q[66] ^ f542i) ^ f542i;
        iArr29[(q[10] ^ f542i) ^ f542i] = (q[67] ^ f542i) ^ f542i;
        iArr29[(q[38] ^ f542i) ^ f542i] = (q[68] ^ f542i) ^ f542i;
        iArr29[(q[11] ^ f542i) ^ f542i] = (q[69] ^ f542i) ^ f542i;
        m256b(iArr29);
        int[] iArr30 = new int[(q[19] ^ f542i) ^ f542i];
        iArr30[(q[1] ^ f542i) ^ f542i] = (q[70] ^ f542i) ^ f542i;
        iArr30[(q[3] ^ f542i) ^ f542i] = (q[71] ^ f542i) ^ f542i;
        iArr30[(q[0] ^ f542i) ^ f542i] = (q[72] ^ f542i) ^ f542i;
        iArr30[(q[30] ^ f542i) ^ f542i] = (q[73] ^ f542i) ^ f542i;
        iArr30[(q[32] ^ f542i) ^ f542i] = (q[74] ^ f542i) ^ f542i;
        iArr30[(q[7] ^ f542i) ^ f542i] = (q[75] ^ f542i) ^ f542i;
        iArr30[(q[40] ^ f542i) ^ f542i] = (q[76] ^ f542i) ^ f542i;
        iArr30[(q[10] ^ f542i) ^ f542i] = (q[77] ^ f542i) ^ f542i;
        iArr30[(q[38] ^ f542i) ^ f542i] = (q[78] ^ f542i) ^ f542i;
        iArr30[(q[11] ^ f542i) ^ f542i] = (q[79] ^ f542i) ^ f542i;
        iArr30[(q[47] ^ f542i) ^ f542i] = (q[80] ^ f542i) ^ f542i;
        iArr30[(q[41] ^ f542i) ^ f542i] = (q[81] ^ f542i) ^ f542i;
        iArr30[(q[46] ^ f542i) ^ f542i] = (q[82] ^ f542i) ^ f542i;
        iArr30[(q[13] ^ f542i) ^ f542i] = (q[83] ^ f542i) ^ f542i;
        iArr30[(q[16] ^ f542i) ^ f542i] = (q[84] ^ f542i) ^ f542i;
        iArr30[(q[54] ^ f542i) ^ f542i] = (q[85] ^ f542i) ^ f542i;
        iArr30[(q[17] ^ f542i) ^ f542i] = (q[86] ^ f542i) ^ f542i;
        iArr30[(q[48] ^ f542i) ^ f542i] = (q[87] ^ f542i) ^ f542i;
        iArr30[(q[55] ^ f542i) ^ f542i] = (q[88] ^ f542i) ^ f542i;
        iArr30[(q[56] ^ f542i) ^ f542i] = (q[29] ^ f542i) ^ f542i;
        m256b(iArr30);
        int[] iArr31 = new int[(q[47] ^ f542i) ^ f542i];
        iArr31[(q[1] ^ f542i) ^ f542i] = (q[89] ^ f542i) ^ f542i;
        iArr31[(q[3] ^ f542i) ^ f542i] = (q[90] ^ f542i) ^ f542i;
        iArr31[(q[0] ^ f542i) ^ f542i] = (q[91] ^ f542i) ^ f542i;
        iArr31[(q[30] ^ f542i) ^ f542i] = (q[92] ^ f542i) ^ f542i;
        iArr31[(q[32] ^ f542i) ^ f542i] = (q[93] ^ f542i) ^ f542i;
        iArr31[(q[7] ^ f542i) ^ f542i] = (q[94] ^ f542i) ^ f542i;
        iArr31[(q[40] ^ f542i) ^ f542i] = (q[95] ^ f542i) ^ f542i;
        iArr31[(q[10] ^ f542i) ^ f542i] = (q[96] ^ f542i) ^ f542i;
        iArr31[(q[38] ^ f542i) ^ f542i] = (q[97] ^ f542i) ^ f542i;
        iArr31[(q[11] ^ f542i) ^ f542i] = (q[98] ^ f542i) ^ f542i;
        m256b(iArr31);
        int[] iArr32 = new int[(q[30] ^ f542i) ^ f542i];
        iArr32[(q[1] ^ f542i) ^ f542i] = (q[99] ^ f542i) ^ f542i;
        iArr32[(q[3] ^ f542i) ^ f542i] = (q[100] ^ f542i) ^ f542i;
        iArr32[(q[0] ^ f542i) ^ f542i] = (q[101] ^ f542i) ^ f542i;
        m256b(iArr32);
        int[] iArr33 = new int[(q[0] ^ f542i) ^ f542i];
        iArr33[(q[1] ^ f542i) ^ f542i] = (q[102] ^ f542i) ^ f542i;
        iArr33[(q[3] ^ f542i) ^ f542i] = (q[103] ^ f542i) ^ f542i;
        m256b(iArr33);
        int[] iArr34 = new int[(q[32] ^ f542i) ^ f542i];
        iArr34[(q[1] ^ f542i) ^ f542i] = (q[104] ^ f542i) ^ f542i;
        iArr34[(q[3] ^ f542i) ^ f542i] = (q[105] ^ f542i) ^ f542i;
        iArr34[(q[0] ^ f542i) ^ f542i] = (q[106] ^ f542i) ^ f542i;
        iArr34[(q[30] ^ f542i) ^ f542i] = (q[107] ^ f542i) ^ f542i;
        m256b(iArr34);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static void m256b(int[] iArr) {
        for (int i2 = (q[1] ^ f542i) ^ f542i; i2 < iArr.length; i2++) {
            Integer num = new Integer(iArr[i2]);
            if (!f539b.containsKey(num)) {
                f539b.put(num, new Vector());
            }
            Vector vector = (Vector) f539b.get(num);
            if (i2 != 0) {
                vector.addElement(new J(iArr[i2 - ((q[3] ^ f542i) ^ f542i)], (q[120] ^ f542i) ^ f542i, null, (q[3] ^ f542i) ^ f542i));
            }
            if (i2 != iArr.length - ((q[3] ^ f542i) ^ f542i)) {
                vector.addElement(new J(iArr[i2 + ((q[3] ^ f542i) ^ f542i)], (q[120] ^ f542i) ^ f542i, null, (q[0] ^ f542i) ^ f542i));
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static String m257a(int i2) {
        if (i2 == ((q[113] ^ f542i) ^ f542i)) {
            return new StringBuffer().append(C0023aw.h[i2]).append(Y.b("HG]m3")).append(i2).append(Y.b("5")).toString();
        }
        return i2 == ((q[114] ^ f542i) ^ f542i) ? new StringBuffer().append(Y.b(";\u001c\u0084\u0012H\rồ\u0001\u000f\u007f5")).append(i2).append(Y.b("5")).toString() : new StringBuffer().append(C0023aw.h[i2]).append(Y.b("b.")).append(i2).append(Y.b("5")).toString();
    }

    public static void a(int i2, int i3, int i4, int i5) {
        int[] iArr = new int[(q[3] ^ f542i) ^ f542i];
        iArr[(q[1] ^ f542i) ^ f542i] = i5;
        a(i2, i3, i4, iArr);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static int[] m258a(int i2) {
        int[] iArr = new int[(q[3] ^ f542i) ^ f542i];
        iArr[(q[1] ^ f542i) ^ f542i] = C0023aw.f175h;
        return b(i2, iArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void r() {
        f537e = (q[1] ^ f542i) ^ f542i;
        f538f = (q[1] ^ f542i) ^ f542i;
        f543h = (q[1] ^ f542i) ^ f542i;
        Q.bo();
        C0059ce.m206c().f232a = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void c(int i2) {
        f537e = (q[3] ^ f542i) ^ f542i;
        f544j = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean c(int[] iArr) {
        for (int i2 = (q[3] ^ f542i) ^ f542i; i2 < iArr.length - ((q[3] ^ f542i) ^ f542i); i2++) {
            if (iArr[i2] == ((q[89] ^ f542i) ^ f542i) && iArr[i2 + ((q[3] ^ f542i) ^ f542i)] == ((q[6] ^ f542i) ^ f542i) && (iArr[i2 - ((q[3] ^ f542i) ^ f542i)] == ((q[33] ^ f542i) ^ f542i) || iArr[i2 - ((q[3] ^ f542i) ^ f542i)] == ((q[34] ^ f542i) ^ f542i) || iArr[i2 - ((q[3] ^ f542i) ^ f542i)] == ((q[8] ^ f542i) ^ f542i))) {
                return (q[3] ^ f542i) ^ f542i;
            }
        }
        return (q[1] ^ f542i) ^ f542i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.InterfaceC0076cv
    public void a(int i2, Object obj) {
        switch (i2) {
            case 1:
                m254a((int[]) obj);
                break;
            case 2:
                f537e = (q[3] ^ f542i) ^ f542i;
                f544j = ((Integer) obj).intValue();
                C0075cu.b.e(new StringBuffer().append(Y.b("Ÿ\u0014\u0000\u0000HŴọ\u0001RU")).append(C0023aw.h[f544j]).toString(), (q[1] ^ f542i) ^ f542i);
                C0073cs.f345a.cx();
                break;
            case 3:
                l();
                break;
        }
    }
}
