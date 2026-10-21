package nro;

import java.io.DataInputStream;
import javax.microedition.lcdui.Image;

/* JADX INFO: renamed from: nro.aw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/aw.class */
public final class C0023aw {
    public static String al;
    public static int df;
    public static int eq;
    public static String[] h;
    public static int dt;
    public static Image C;
    public static cT w;
    public static int er;
    public static int bU;
    public static boolean bf;
    public static int dF;
    public static int[] br;
    public static Image D;
    public static int dy;
    public static Image y;
    public static Image E;
    public static int bD;
    public static byte U;
    public static int dO;
    public static final int es;
    public static int bC;
    public static int[][] i;
    public static cT x;
    public static int dJ;

    /* JADX INFO: renamed from: do, reason: not valid java name */
    public static int f173do;
    public static int dj;
    public static int dr;
    public static int dP;
    public static Image F;
    public static byte V;
    public static int[] aX;
    public static Image G;
    public static int dD;
    public static int f;
    public static int[] bs;

    /* JADX INFO: renamed from: y, reason: collision with other field name */
    public static cT f174y;
    public static int dA;
    public static Image p;
    private static int[] bt;
    public static int ds;
    public static Image[] e;
    public static int bH;
    public static int[][][] a;
    public static byte N;

    /* JADX INFO: renamed from: h, reason: collision with other field name */
    public static int f175h;
    public static int cn;
    public static int dz;

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean k() {
        return (C0075cu.f368a == null || f175h != C0075cu.f368a.p) ? (bt[7] ^ es) ^ es : (bt[6] ^ es) ^ es;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean m() {
        return (bf || f175h == ((bt[22] ^ es) ^ es) || f175h == ((bt[23] ^ es) ^ es) || f175h == ((bt[24] ^ es) ^ es) || f175h == ((bt[0] ^ es) ^ es) || f175h == ((bt[25] ^ es) ^ es) || f175h == ((bt[1] ^ es) ^ es) || f175h == ((bt[2] ^ es) ^ es) || f175h == ((bt[3] ^ es) ^ es) || f175h == ((bt[26] ^ es) ^ es) || f175h == ((bt[27] ^ es) ^ es) || f175h == ((bt[28] ^ es) ^ es) || f175h == ((bt[29] ^ es) ^ es) || f175h == ((bt[30] ^ es) ^ es) || f175h == ((bt[31] ^ es) ^ es) || f175h == ((bt[32] ^ es) ^ es) || f175h == ((bt[4] ^ es) ^ es) || f175h == ((bt[5] ^ es) ^ es)) ? (bt[6] ^ es) ^ es : (bt[7] ^ es) ^ es;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean i() {
        for (int i2 = (bt[7] ^ es) ^ es; i2 < br.length; i2++) {
            if (f175h == br[i2]) {
                return (bt[6] ^ es) ^ es;
            }
        }
        return (bt[7] ^ es) ^ es;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean n() {
        return (f175h == ((bt[15] ^ es) ^ es) || f175h == ((bt[16] ^ es) ^ es) || f175h == ((bt[17] ^ es) ^ es) || f175h == ((bt[18] ^ es) ^ es) || f175h == ((bt[42] ^ es) ^ es) || f175h == ((bt[43] ^ es) ^ es)) ? (bt[7] ^ es) ^ es : (bt[6] ^ es) ^ es;
    }

    public static final int k(int i2) {
        return (i2 / U) * U;
    }

    public static void dg() {
        System.gc();
        if (D.N || bU == bD) {
            return;
        }
        if (bQ.bB == ((bt[45] ^ es) ^ es) || bQ.bB == ((bt[46] ^ es) ^ es) || bQ.bB == ((bt[36] ^ es) ^ es)) {
            if (aA.bH == ((bt[6] ^ es) ^ es)) {
                Image[] imageArr = new Image[(bt[6] ^ es) ^ es];
                e = imageArr;
                imageArr[(bt[7] ^ es) ^ es] = bQ.c(new StringBuffer().append(Y.b("G\u0001A")).append(bD).append(Y.b("F\u0005\u0000\u0000")).toString());
            } else {
                e = new Image[(bt[59] ^ es) ^ es];
                for (int i2 = (bt[7] ^ es) ^ es; i2 < e.length; i2++) {
                    e[i2] = bQ.c(new StringBuffer().append(Y.b("G\u0001A")).append(bD).append(Y.b("G")).append(i2 + ((bt[6] ^ es) ^ es)).append(Y.b("F\u0005\u0000\u0000")).toString());
                }
            }
        } else if (bQ.a(new StringBuffer().append(Y.b("G\u0001A")).append(bD).append(Y.b("LD@\u0017\u0006\u0002")).toString()) != null) {
            C0008ah.l(new StringBuffer().append(Y.b("\u0010")).append(aA.bH).append(Y.b("\u001c")).append(bD).toString());
            e = new Image[(bt[59] ^ es) ^ es];
            for (int i3 = (bt[7] ^ es) ^ es; i3 < e.length; i3++) {
                e[i3] = bQ.a(new StringBuffer().append(Y.b("G\u0001A")).append(bD).append(Y.b("L")).append(i3 + ((bt[6] ^ es) ^ es)).append(Y.b("F\u0005\u0000\u0000")).toString());
            }
        } else {
            Image imageA = bQ.a(new StringBuffer().append(Y.b("G\u0001A")).append(bD).append(Y.b("F\u0005\u0000\u0000")).toString());
            if (imageA != null) {
                Image[] imageArr2 = new Image[(bt[6] ^ es) ^ es];
                e = imageArr2;
                imageArr2[(bt[7] ^ es) ^ es] = imageA;
            }
        }
        bU = bD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean] */
    static {
        em();
        bU = bt[39];
        U = bt[33];
        bf = bt[7];
        al = "";
        f173do = bt[39];
        dJ = bt[39];
        V = bt[39];
        w = new cT(Y.b("\u001e2!"));
        x = new cT(Y.b("\u001e<\u001a\u0002\u0005'\u0015"));
        f174y = new cT(Y.b("\u001e6\u001b\u0015\u001a,\u0006\n\u0005"));
        p = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u0010\u0000\u0006\u0012@\u0017\u0006\u0002"));
        new cT(Y.b("\u001e:\f\r\r\u0006\u0006"));
        int[] iArr = new int[bt[60]];
        iArr[bt[7]] = bt[61];
        iArr[bt[6]] = bt[62];
        iArr[bt[21]] = bt[63];
        iArr[bt[46]] = bt[8];
        iArr[bt[50]] = bt[9];
        iArr[bt[45]] = bt[10];
        br = iArr;
        int[] iArr2 = new int[bt[60]];
        iArr2[bt[7]] = bt[61];
        iArr2[bt[6]] = bt[62];
        iArr2[bt[21]] = bt[63];
        iArr2[bt[46]] = bt[33];
        iArr2[bt[50]] = bt[64];
        iArr2[bt[45]] = bt[65];
        int[] iArr3 = new int[bt[46]];
        iArr3[bt[7]] = bt[7];
        iArr3[bt[6]] = bt[52];
        iArr3[bt[21]] = bt[66];
        G = bQ.b(Y.b("G\u0017\tH\u0004\f\u0015\u0007\u001c[\u001e\t\u000f"));
        int[] iArr4 = new int[bt[21]];
        iArr4[bt[7]] = bt[67];
        iArr4[bt[6]] = bt[68];
        ds = bt[7];
        es = bt[69];
    }

    public static final void b(int i2, int i3, int i4) {
        int[] iArr = bs;
        int i5 = ((i3 / U) * bC) + (i2 / U);
        iArr[i5] = iArr[i5] | ((bt[40] ^ es) ^ es);
    }

    public static void a(aA aAVar, int i2, int i3, int i4) {
        try {
            if (e == null) {
                return;
            }
            if (e.length != ((bt[6] ^ es) ^ es)) {
                aAVar.a(e[i2], i3 * U, i4 * U, (bt[7] ^ es) ^ es);
            } else {
                aAVar.b(e[(bt[7] ^ es) ^ es], (bt[7] ^ es) ^ es, i2 * U, U, U, (bt[7] ^ es) ^ es, i3 * U, i4 * U, (bt[7] ^ es) ^ es);
            }
        } catch (Exception e2) {
        }
    }

    public static void o(int i2) {
        er = bH * U;
        eq = bC * U;
        int i3 = i2 - 1;
        try {
            for (int i4 = (bt[7] ^ es) ^ es; i4 < bC * bH; i4++) {
                for (int i5 = (bt[7] ^ es) ^ es; i5 < i[i3].length; i5++) {
                    int[] iArr = a[i3][i5];
                    int i6 = i[i3][i5];
                    int i7 = i4;
                    for (int i8 = (bt[7] ^ es) ^ es; i8 < iArr.length; i8++) {
                        if (aX[i7] == iArr[i8]) {
                            int[] iArr2 = bs;
                            iArr2[i7] = iArr2[i7] | i6;
                            break;
                        }
                    }
                }
            }
        } catch (Exception e2) {
            System.out.println(Y.b("-\u0007\u001c\b\u001aE>\u0000\t\u0011N*\t\u0015"));
            e2.printStackTrace();
            hero69.f545a.ho();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean o() {
        return (f175h == ((bt[22] ^ es) ^ es) || f175h == ((bt[23] ^ es) ^ es) || f175h == ((bt[24] ^ es) ^ es)) ? (bt[6] ^ es) ^ es : (bt[7] ^ es) ^ es;
    }

    public static void m(int i2) {
        DataInputStream dataInputStream = new DataInputStream(aD.b(new StringBuffer().append(Y.b("G\u0018\u0017\n\t\u0015]")).append(i2).toString()));
        bC = (char) dataInputStream.read();
        bH = (char) dataInputStream.read();
        aX = new int[dataInputStream.available()];
        for (int i3 = (bt[7] ^ es) ^ es; i3 < bC * bH; i3++) {
            aX[i3] = (char) dataInputStream.read();
        }
        bs = new int[aX.length];
    }

    public static final void c(int i2, int i3, int i4) {
        int[] iArr = bs;
        int i5 = ((i3 / U) * bC) + (i2 / U);
        iArr[i5] = iArr[i5] & ((bt[58] ^ es) ^ es);
    }

    public static final void el() {
        if (D.N) {
            return;
        }
        if (E == null) {
            E = bQ.a(Y.b("G\u00019\u0006\u001c\u0000\u0000@\u001f\u0001\bI\u0018\u000b\u0015"));
        }
        if (D == null) {
            D = bQ.a(Y.b("G\u00019\u0006\u001c\u0000\u0000@\u001c\u0002\u001a\u0001F\u0015\u001c\b"));
        }
        if (y == null) {
            y = bQ.a(Y.b("G\u00019\u0006\u001c\u0000\u0000@\u001f\u0001\u001dI\u0018\u000b\u0015"));
        }
        if (F == null) {
            F = bQ.a(Y.b("G\u00019\u0006\u001c\u0000\u0000@\u001f\u0001\u001d)F\u0015\u001c\b"));
        }
        if (C == null) {
            C = bQ.a(Y.b("G\u00019\u0006\u001c\u0000\u0000@\u001f\u0001\u001d)ZK\u0002\u0001\u000f"));
        }
        System.gc();
    }

    public static final void Q(aA aAVar) {
        if (C0073cs.aJ) {
            return;
        }
        try {
            for (int i2 = C0075cu.dO; i2 < C0075cu.dJ; i2++) {
                for (int i3 = C0075cu.dP; i3 < C0075cu.dM; i3++) {
                    if ((f(i2, i3) & ((bt[44] ^ es) ^ es)) == ((bt[44] ^ es) ^ es)) {
                        Image image = bD == ((bt[45] ^ es) ^ es) ? F : bD == ((bt[36] ^ es) ^ es) ? C : y;
                        if (!n()) {
                            aAVar.b(image, (bt[7] ^ es) ^ es, (bt[7] ^ es) ^ es, (bt[33] ^ es) ^ es, (bt[33] ^ es) ^ es, (bt[7] ^ es) ^ es, i2 * U, (i3 * U) - ((bt[6] ^ es) ^ es), (bt[7] ^ es) ^ es);
                            aAVar.b(image, (bt[7] ^ es) ^ es, (bt[7] ^ es) ^ es, (bt[33] ^ es) ^ es, (bt[33] ^ es) ^ es, (bt[7] ^ es) ^ es, i2 * U, (i3 * U) - ((bt[46] ^ es) ^ es), (bt[7] ^ es) ^ es);
                        }
                        aAVar.b(image, (bt[7] ^ es) ^ es, ((C0073cs.ih % ((bt[36] ^ es) ^ es)) >> ((bt[21] ^ es) ^ es)) * ((bt[33] ^ es) ^ es), (bt[33] ^ es) ^ es, (bt[33] ^ es) ^ es, (bt[7] ^ es) ^ es, i2 * U, (i3 * U) - ((bt[47] ^ es) ^ es), (bt[7] ^ es) ^ es);
                        if (ds == 0 && n()) {
                            ds = (i3 * U) - ((bt[47] ^ es) ^ es);
                            int i4 = (bt[48] ^ es) ^ es;
                            if (C0073cs.ik == ((bt[21] ^ es) ^ es)) {
                                i4 = (bt[49] ^ es) ^ es;
                            } else if (C0073cs.ik == ((bt[50] ^ es) ^ es)) {
                                i4 = (bt[51] ^ es) ^ es;
                            } else if (C0073cs.ik == ((bt[52] ^ es) ^ es)) {
                                i4 = (bt[53] ^ es) ^ es;
                            } else if (C0073cs.ik == ((bt[54] ^ es) ^ es)) {
                                i4 = (bt[55] ^ es) ^ es;
                            }
                            C0056cb.d(i4, ds + ((bt[56] ^ es) ^ es));
                        }
                    }
                }
            }
            C0056cb.A(aAVar);
        } catch (Exception e2) {
        }
    }

    public static final int f(int i2, int i3) {
        try {
            return bs[(i3 * bC) + i2];
        } catch (Exception e2) {
            return (bt[57] ^ es) ^ es;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean a(int i2, int i3, int i4) {
        try {
            return (bs[((i3 / U) * bC) + (i2 / U)] & i4) == i4 ? (bt[6] ^ es) ^ es : (bt[7] ^ es) ^ es;
        } catch (Exception e2) {
            return (bt[7] ^ es) ^ es;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean l() {
        return (f175h == ((bt[0] ^ es) ^ es) || f175h == ((bt[1] ^ es) ^ es) || f175h == ((bt[2] ^ es) ^ es) || f175h == ((bt[3] ^ es) ^ es) || f175h == ((bt[4] ^ es) ^ es) || f175h == ((bt[5] ^ es) ^ es)) ? (bt[6] ^ es) ^ es : (bt[7] ^ es) ^ es;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean j() {
        return (f175h == ((bt[8] ^ es) ^ es) || f175h == ((bt[9] ^ es) ^ es) || f175h == ((bt[10] ^ es) ^ es)) ? (bt[6] ^ es) ^ es : (bt[7] ^ es) ^ es;
    }

    public static void a(aA aAVar, int i2, int i3, int i4, int i5) {
        try {
            if (e != null) {
                if (e.length == ((bt[6] ^ es) ^ es)) {
                    aAVar.b(e[(bt[7] ^ es) ^ es], (bt[7] ^ es) ^ es, i2 * ((bt[33] ^ es) ^ es), (bt[33] ^ es) ^ es, (bt[33] ^ es) ^ es, (bt[7] ^ es) ^ es, i3, i4, (bt[7] ^ es) ^ es);
                } else {
                    aAVar.a(e[i2], i3, i4, (bt[7] ^ es) ^ es);
                }
            }
        } catch (Exception e2) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean e(int i2) {
        if (i2 == ((bt[11] ^ es) ^ es) || i2 == ((bt[12] ^ es) ^ es) || i2 == ((bt[13] ^ es) ^ es) || i2 == ((bt[14] ^ es) ^ es)) {
            return (bt[7] ^ es) ^ es;
        }
        if (f175h == ((bt[15] ^ es) ^ es) || f175h == ((bt[16] ^ es) ^ es) || f175h == ((bt[17] ^ es) ^ es) || f175h == ((bt[18] ^ es) ^ es) || f175h == ((bt[19] ^ es) ^ es) || f175h == ((bt[20] ^ es) ^ es) || f175h == ((bt[1] ^ es) ^ es)) {
            return (bt[7] ^ es) ^ es;
        }
        int i3 = (bt[7] ^ es) ^ es;
        for (int i4 = (bt[7] ^ es) ^ es; i4 < f174y.size(); i4++) {
            if (((C0058cd) f174y.elementAt(i4)).bC == i2) {
                i3++;
            }
        }
        return i3 > ((bt[21] ^ es) ^ es) ? (bt[6] ^ es) ^ es : (bt[7] ^ es) ^ es;
    }

    private static void em() {
        bt = new int[70];
        bt[0] = 117 ^ 70;
        bt[1] = 33 ^ 70;
        bt[2] = (((24 + 83) - (-57)) + 15) ^ (((22 + 89) - 106) + 190);
        bt[3] = (68 ^ 88) ^ (108 ^ 1);
        bt[4] = (((5 ^ 83) + (44 ^ 49)) - "   ".length()) + (167 ^ 182);
        bt[5] = (((164 ^ 179) + (71 ^ 17)) - (195 ^ 164)) + (77 ^ 49);
        bt[6] = " ".length();
        bt[7] = (42 ^ 33) & ((93 ^ 86) ^ (-1));
        bt[8] = (213 ^ 193) ^ (127 ^ 76);
        bt[9] = 0 ^ 40;
        bt[10] = 14 ^ 39;
        bt[11] = ((134 + 16) - 79) + 85;
        bt[12] = (-662) & 991;
        bt[13] = (-15873) & 16217;
        bt[14] = (-((-10054) & 30695)) & (-1537) & 22511;
        bt[15] = 146 ^ 164;
        bt[16] = (211 ^ 173) ^ (51 ^ 122);
        bt[17] = (((107 + 168) - 188) + 104) ^ (((55 + 1) - 52) + 131);
        bt[18] = (((47 + 130) - 20) + 5) ^ (((116 + 10) - 4) + 33);
        bt[19] = (((182 + 160) - 158) + 66) ^ (((52 + 66) - 40) + 114);
        bt[20] = 24 ^ 35;
        bt[21] = "  ".length();
        bt[22] = (((54 + 164) - 104) + 57) ^ (((9 + 99) - 96) + 122);
        bt[23] = 8 ^ 38;
        bt[24] = (59 ^ 101) ^ (205 ^ 163);
        bt[25] = 92 ^ 104;
        bt[26] = (((70 + 138) - (-15)) + 2) ^ (((135 + 110) - 203) + 104);
        bt[27] = (((96 + 63) - (-17)) + 50) ^ (((148 + 63) - 185) + 125);
        bt[28] = (45 ^ 32) ^ (84 ^ 47);
        bt[29] = (152 ^ 129) ^ (239 ^ 129);
        bt[30] = 6 ^ 126;
        bt[31] = 25 ^ 96;
        bt[32] = (126 ^ 9) ^ (190 ^ 180);
        bt[33] = 53 ^ 45;
        bt[34] = (-23712) & 23967;
        bt[35] = (243 ^ 196) ^ (13 ^ 26);
        bt[36] = 122 ^ 114;
        bt[37] = (((49 ^ 57) + (229 ^ 171)) - (24 ^ 10)) + (33 ^ 29);
        bt[38] = (((60 + 25) - (-69)) + 14) ^ (((156 + 93) - 187) + 103);
        bt[39] = -" ".length();
        bt[40] = (-13435) & 13946;
        bt[41] = (73 ^ 9) ^ (20 ^ 68);
        bt[42] = ((133 + 61) - 127) + 71;
        bt[43] = (((32 ^ 70) + (((124 + 6) - 114) + 114)) - (((109 + 29) - 97) + 87)) + (123 ^ 68);
        bt[44] = (31 ^ 124) ^ (76 ^ 111);
        bt[45] = 20 ^ 17;
        bt[46] = "   ".length();
        bt[47] = 27 ^ 23;
        bt[48] = (-1) & 16777215;
        bt[49] = (-((-875) & 8043)) & (-521) & 10878975;
        bt[50] = 25 ^ 29;
        bt[51] = (-8322) & 8119791;
        bt[52] = 141 ^ 138;
        bt[53] = (-8227) & 5701351;
        bt[54] = (((22 + 166) - 144) + 137) ^ (((155 + 14) - 151) + 148);
        bt[55] = (-((-19649) & 32754)) & (-2255) & 16727039;
        bt[56] = 133 ^ 138;
        bt[57] = (-13320) & 14319;
        bt[58] = -((-((-175) & 24063)) & (-8361) & 32761);
        bt[59] = 254 ^ 154;
        bt[60] = 53 ^ 51;
        bt[61] = (182 ^ 161) ^ "  ".length();
        bt[62] = 14 ^ 24;
        bt[63] = (16 ^ 80) ^ (1 ^ 86);
        bt[64] = 133 ^ 156;
        bt[65] = (((214 + 48) - 118) + 74) ^ (((160 + 44) - 61) + 49);
        bt[66] = 99 ^ 109;
        bt[67] = (-((-335) & 17919)) & (-261) & 5275582;
        bt[68] = (-((-57) & 7418)) & (-1) & 8814553;
        bt[69] = (-17705) & 574942632;
    }

    public static final int l(int i2) {
        return (i2 / U) * U;
    }

    public static final void R(aA aAVar) {
        try {
            if (D.N) {
                D.c(aAVar);
            } else {
                if (C0059ce.aU) {
                    return;
                }
                C0075cu.m227a();
                C0075cu.a(aAVar, (bt[6] ^ es) ^ es);
                for (int i2 = C0075cu.dO; i2 < C0075cu.dJ; i2++) {
                    for (int i3 = C0075cu.dP; i3 < C0075cu.dM; i3++) {
                        if (i2 != 0 && i2 != bC - ((bt[6] ^ es) ^ es)) {
                            int i4 = aX[(i3 * bC) + i2] - ((bt[6] ^ es) ^ es);
                            if ((f(i2, i3) & ((bt[34] ^ es) ^ es)) != ((bt[34] ^ es) ^ es)) {
                                if ((f(i2, i3) & ((bt[35] ^ es) ^ es)) == ((bt[35] ^ es) ^ es)) {
                                    aAVar.b(E, (bt[7] ^ es) ^ es, ((bt[33] ^ es) ^ es) * ((C0073cs.ih % ((bt[36] ^ es) ^ es)) >> ((bt[6] ^ es) ^ es)), (bt[33] ^ es) ^ es, (bt[33] ^ es) ^ es, (bt[7] ^ es) ^ es, i2 * U, i3 * U, (bt[7] ^ es) ^ es);
                                } else if ((f(i2, i3) & ((bt[37] ^ es) ^ es)) == ((bt[37] ^ es) ^ es)) {
                                    aAVar.b(D, (bt[7] ^ es) ^ es, ((bt[33] ^ es) ^ es) * ((C0073cs.ih % ((bt[36] ^ es) ^ es)) >> ((bt[6] ^ es) ^ es)), (bt[33] ^ es) ^ es, (bt[33] ^ es) ^ es, (bt[7] ^ es) ^ es, i2 * U, i3 * U, (bt[7] ^ es) ^ es);
                                } else if (bD != ((bt[38] ^ es) ^ es) || i4 == ((bt[39] ^ es) ^ es)) {
                                    if (bD == ((bt[21] ^ es) ^ es) && (f(i2, i3) & ((bt[40] ^ es) ^ es)) == ((bt[40] ^ es) ^ es) && i4 != ((bt[39] ^ es) ^ es)) {
                                        a(aAVar, i4, i2 * U, i3 * U, (bt[33] ^ es) ^ es);
                                        a(aAVar, i4, i2 * U, (i3 * U) + ((bt[6] ^ es) ^ es), (bt[33] ^ es) ^ es);
                                    }
                                    if ((f(i2, i3) & ((bt[41] ^ es) ^ es)) == ((bt[41] ^ es) ^ es)) {
                                        int i5 = (i2 * U) - C0075cu.iR;
                                        cn = i5;
                                        dr = i5 - C0075cu.cu;
                                        int i6 = ((U - ((bt[21] ^ es) ^ es)) * dr) / U;
                                        dz = i6;
                                        dt = i6 + C0075cu.cu;
                                        a(aAVar, i4, dt + C0075cu.iR, i3 * U, (bt[33] ^ es) ^ es);
                                    } else if ((f(i2, i3) & ((bt[40] ^ es) ^ es)) == ((bt[40] ^ es) ^ es)) {
                                        if (i4 != ((bt[39] ^ es) ^ es)) {
                                            a(aAVar, i4, i2 * U, i3 * U, (bt[33] ^ es) ^ es);
                                            a(aAVar, i4, i2 * U, (i3 * U) + ((bt[6] ^ es) ^ es), (bt[33] ^ es) ^ es);
                                        }
                                    } else if (i4 != ((bt[39] ^ es) ^ es)) {
                                        a(aAVar, i4, i2, i3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (C0075cu.iR < ((bt[33] ^ es) ^ es)) {
                for (int i7 = C0075cu.dP; i7 < C0075cu.dM; i7++) {
                    int i8 = aX[(i7 * bC) + ((bt[6] ^ es) ^ es)] - ((bt[6] ^ es) ^ es);
                    if (i8 != ((bt[39] ^ es) ^ es)) {
                        a(aAVar, i8, (bt[7] ^ es) ^ es, i7);
                    }
                }
            }
            if (C0075cu.iR > C0075cu.f388dq) {
                int i9 = bC - ((bt[21] ^ es) ^ es);
                for (int i10 = C0075cu.dP; i10 < C0075cu.dM; i10++) {
                    int i11 = aX[(i10 * bC) + i9] - ((bt[6] ^ es) ^ es);
                    if (i11 != ((bt[39] ^ es) ^ es)) {
                        a(aAVar, i11, i9 + ((bt[6] ^ es) ^ es), i10);
                    }
                }
            }
        } catch (Exception e2) {
        }
    }

    public static final int g(int i2, int i3) {
        try {
            return bs[((i3 / U) * bC) + (i2 / U)];
        } catch (Exception e2) {
            return (bt[57] ^ es) ^ es;
        }
    }

    public static C0058cd a(int i2) {
        for (int i3 = (bt[7] ^ es) ^ es; i3 < x.size(); i3++) {
            C0058cd c0058cd = (C0058cd) x.elementAt(i3);
            if (c0058cd.bC == i2) {
                return c0058cd;
            }
        }
        return null;
    }
}
