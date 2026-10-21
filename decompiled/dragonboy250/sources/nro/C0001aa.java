package nro;

import javax.microedition.lcdui.Image;

/* JADX INFO: renamed from: nro.aa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/aa.class */
public final class C0001aa {
    public static int bC;
    public static final int bG;
    public static Image[] a;
    public static int bF;
    private static int[] ap;
    public static int bH;

    public static void a(int i, int i2, int i3, int i4, aA aAVar) {
        aAVar.U((ap[35] ^ bG) ^ bG);
        aAVar.c(i, i2, i3, i4);
        aAVar.U((ap[33] ^ bG) ^ bG);
        aAVar.c(i + ((ap[3] ^ bG) ^ bG), i2 + ((ap[3] ^ bG) ^ bG), i3 - ((ap[5] ^ bG) ^ bG), i4 - ((ap[5] ^ bG) ^ bG));
    }

    private static void bS() {
        ap = new int[39];
        ap[0] = 166 ^ 161;
        ap[1] = ((((52 + 125) - 155) + 109) ^ (((100 + 111) - 180) + 109)) & (((((157 + 58) - 44) + 7) ^ (((84 + 29) - 0) + 76)) ^ (-" ".length()));
        ap[2] = (-18333) & 15988732;
        ap[3] = " ".length();
        ap[4] = -((-((-2825) & 28505)) & (-907) & 844136447);
        ap[5] = "  ".length();
        ap[6] = (-((-24849) & 27577)) & (-8209) & 2260988;
        ap[7] = "   ".length();
        ap[8] = (-65) & 16374723;
        ap[9] = (((21 + 96) - 19) + 48) ^ (((82 + 4) - 58) + 122);
        ap[10] = (-((-4809) & 23241)) & (-1) & 15925101;
        ap[11] = 143 ^ 138;
        ap[12] = (-11203) & 12942327;
        ap[13] = (((71 + 46) - 112) + 163) ^ (((8 + 138) - 117) + 145);
        ap[14] = (-2981) & 3111934;
        ap[15] = (120 ^ 74) ^ (37 ^ 52);
        ap[16] = (211 ^ 192) ^ (209 ^ 133);
        ap[17] = 43 ^ 110;
        ap[18] = 92 ^ 72;
        ap[19] = (-31265) & 9371515;
        ap[20] = (116 ^ 68) ^ (180 ^ 150);
        ap[21] = 16 ^ 52;
        ap[22] = "  ".length() ^ (64 ^ 98);
        ap[23] = (((67 + 36) - 49) + 132) ^ (((155 + 7) - 75) + 85);
        ap[24] = 67 ^ 75;
        ap[25] = (((24 + 88) - (-7)) + 29) ^ (((31 + 27) - 52) + 127);
        ap[26] = 102 ^ 121;
        ap[27] = (17 ^ 87) ^ (253 ^ 157);
        ap[28] = (157 ^ 187) ^ (83 ^ 126);
        ap[29] = (-((-393) & 3033)) & (-9217) & 14679775;
        ap[30] = 49 ^ 61;
        ap[31] = (-8530) & 13533021;
        ap[32] = 148 ^ 154;
        ap[33] = (-((-18821) & 32135)) & (-521) & 14352318;
        ap[34] = (59 ^ 61) ^ (188 ^ 170);
        ap[35] = (-6741) & 6708820;
        ap[36] = (-4397) & 15792111;
        ap[37] = "   ".length() ^ (112 ^ 107);
        ap[38] = (-((-23596) & 23935)) & (-1037) & 574926303;
    }

    public C0001aa() {
        int[] iArr = new int[(ap[0] ^ bG) ^ bG];
        iArr[(ap[1] ^ bG) ^ bG] = (ap[2] ^ bG) ^ bG;
        iArr[(ap[3] ^ bG) ^ bG] = (ap[4] ^ bG) ^ bG;
        iArr[(ap[5] ^ bG) ^ bG] = (ap[6] ^ bG) ^ bG;
        iArr[(ap[7] ^ bG) ^ bG] = (ap[8] ^ bG) ^ bG;
        iArr[(ap[9] ^ bG) ^ bG] = (ap[10] ^ bG) ^ bG;
        iArr[(ap[11] ^ bG) ^ bG] = (ap[12] ^ bG) ^ bG;
        iArr[(ap[13] ^ bG) ^ bG] = (ap[14] ^ bG) ^ bG;
    }

    static {
        bS();
        bH = ap[36];
        a = new Image[ap[13]];
        for (int i = ap[1]; i < a.length; i++) {
            a[i] = bQ.b(new StringBuffer().append(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u0015\u0000\u000b")).append(i + ap[3]).append(Y.b("F\u0005\u0000\u0000")).toString());
        }
        bC = ap[37];
        bF = ap[1];
        bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u0011\u0007\r\u0016\u0005I\u0018\u000b\u0015"));
        bG = ap[38];
    }

    public final void a(aA aAVar, int i, int i2, int i3, int i4, String[] strArr) {
        b(i, i2, i3, (ap[17] ^ bG) ^ bG, aAVar);
        int iK = (i2 + ((ap[18] ^ bG) ^ bG)) - C0026az.p.k();
        int i5 = (ap[1] ^ bG) ^ bG;
        int iK2 = iK;
        while (true) {
            int i6 = iK2;
            if (i5 >= strArr.length) {
                return;
            }
            C0026az.p.b(aAVar, strArr[i5], i + (i3 / ((ap[5] ^ bG) ^ bG)), i6, (ap[5] ^ bG) ^ bG);
            i5++;
            iK2 = i6 + C0026az.p.k();
        }
    }

    public static void b(int i, int i2, int i3, int i4, aA aAVar) {
        aAVar.U((ap[31] ^ bG) ^ bG);
        aAVar.g(i + ((ap[13] ^ bG) ^ bG), i2, i3 - ((ap[30] ^ bG) ^ bG), i4);
        aAVar.g(i, i2 + ((ap[13] ^ bG) ^ bG), i3, i4 - ((ap[30] ^ bG) ^ bG));
        aAVar.g(i + ((ap[0] ^ bG) ^ bG), i2 + ((ap[3] ^ bG) ^ bG), i3 - ((ap[32] ^ bG) ^ bG), i4 - ((ap[5] ^ bG) ^ bG));
        aAVar.g(i + ((ap[3] ^ bG) ^ bG), i2 + ((ap[0] ^ bG) ^ bG), i3 - ((ap[5] ^ bG) ^ bG), i4 - ((ap[32] ^ bG) ^ bG));
        aAVar.U((ap[33] ^ bG) ^ bG);
        aAVar.c(i + ((ap[24] ^ bG) ^ bG), i2 + ((ap[5] ^ bG) ^ bG), i3 - ((ap[34] ^ bG) ^ bG), i4 - ((ap[7] ^ bG) ^ bG));
        aAVar.c(i + ((ap[5] ^ bG) ^ bG), i2 + ((ap[24] ^ bG) ^ bG), i3 - ((ap[7] ^ bG) ^ bG), i4 - ((ap[32] ^ bG) ^ bG));
        aAVar.a(C0073cs.l[(ap[5] ^ bG) ^ bG], i, i2, (ap[18] ^ bG) ^ bG);
        aAVar.b(C0073cs.l[(ap[5] ^ bG) ^ bG], (ap[1] ^ bG) ^ bG, (ap[1] ^ bG) ^ bG, (ap[34] ^ bG) ^ bG, (ap[34] ^ bG) ^ bG, (ap[5] ^ bG) ^ bG, i + i3 + ((ap[3] ^ bG) ^ bG), i2, C0033bf.bH);
        aAVar.b(C0073cs.l[(ap[5] ^ bG) ^ bG], (ap[1] ^ bG) ^ bG, (ap[1] ^ bG) ^ bG, (ap[34] ^ bG) ^ bG, (ap[34] ^ bG) ^ bG, (ap[3] ^ bG) ^ bG, i, i2 + i4 + ((ap[3] ^ bG) ^ bG), C0033bf.bF);
        aAVar.b(C0073cs.l[(ap[5] ^ bG) ^ bG], (ap[1] ^ bG) ^ bG, (ap[1] ^ bG) ^ bG, (ap[34] ^ bG) ^ bG, (ap[34] ^ bG) ^ bG, (ap[7] ^ bG) ^ bG, i + i3 + ((ap[3] ^ bG) ^ bG), i2 + i4 + ((ap[3] ^ bG) ^ bG), C0033bf.bD);
    }

    public static void c(int i, int i2, int i3, int i4, aA aAVar) {
        aAVar.U((ap[19] ^ bG) ^ bG);
        aAVar.g(i + ((ap[20] ^ bG) ^ bG), i2, ((i3 - ((ap[21] ^ bG) ^ bG)) / ((ap[5] ^ bG) ^ bG)) - ((ap[22] ^ bG) ^ bG), i4);
        aAVar.g(i + ((ap[20] ^ bG) ^ bG) + ((i3 - ((ap[21] ^ bG) ^ bG)) / ((ap[5] ^ bG) ^ bG)) + ((ap[22] ^ bG) ^ bG), i2, ((i3 - ((ap[21] ^ bG) ^ bG)) / ((ap[5] ^ bG) ^ bG)) - ((ap[23] ^ bG) ^ bG), i4);
        aAVar.g(i, i2 + ((ap[24] ^ bG) ^ bG), i3, i4 - ((ap[25] ^ bG) ^ bG));
        aAVar.U(bH);
        aAVar.c(i + ((ap[20] ^ bG) ^ bG), i2 + ((ap[7] ^ bG) ^ bG), ((i3 - ((ap[21] ^ bG) ^ bG)) / ((ap[5] ^ bG) ^ bG)) - ((ap[22] ^ bG) ^ bG), i4 - ((ap[9] ^ bG) ^ bG));
        aAVar.c(i + ((ap[20] ^ bG) ^ bG) + ((i3 - ((ap[21] ^ bG) ^ bG)) / ((ap[5] ^ bG) ^ bG)) + ((ap[26] ^ bG) ^ bG), i2 + ((ap[7] ^ bG) ^ bG), ((i3 - ((ap[27] ^ bG) ^ bG)) / ((ap[5] ^ bG) ^ bG)) - ((ap[23] ^ bG) ^ bG), i4 - ((ap[9] ^ bG) ^ bG));
        aAVar.c(i + ((ap[3] ^ bG) ^ bG), i2 + ((ap[13] ^ bG) ^ bG), i3 - ((ap[3] ^ bG) ^ bG), i4 - ((ap[28] ^ bG) ^ bG));
        aAVar.U((ap[29] ^ bG) ^ bG);
        aAVar.c(i + ((ap[20] ^ bG) ^ bG), i2 + ((ap[3] ^ bG) ^ bG), ((i3 - ((ap[21] ^ bG) ^ bG)) / ((ap[5] ^ bG) ^ bG)) - ((ap[22] ^ bG) ^ bG), (ap[5] ^ bG) ^ bG);
        aAVar.c(i + ((ap[20] ^ bG) ^ bG) + ((i3 - ((ap[21] ^ bG) ^ bG)) / ((ap[5] ^ bG) ^ bG)) + ((ap[22] ^ bG) ^ bG), i2 + ((ap[3] ^ bG) ^ bG), ((i3 - ((ap[21] ^ bG) ^ bG)) / ((ap[5] ^ bG) ^ bG)) - ((ap[30] ^ bG) ^ bG), (ap[5] ^ bG) ^ bG);
        aAVar.c(i + ((ap[20] ^ bG) ^ bG), (i2 + i4) - ((ap[5] ^ bG) ^ bG), ((i3 - ((ap[21] ^ bG) ^ bG)) / ((ap[5] ^ bG) ^ bG)) - ((ap[26] ^ bG) ^ bG), (ap[5] ^ bG) ^ bG);
        aAVar.c(i + ((ap[20] ^ bG) ^ bG) + ((i3 - ((ap[21] ^ bG) ^ bG)) / ((ap[5] ^ bG) ^ bG)) + ((ap[22] ^ bG) ^ bG), (i2 + i4) - ((ap[5] ^ bG) ^ bG), ((i3 - ((ap[21] ^ bG) ^ bG)) / ((ap[5] ^ bG) ^ bG)) - ((ap[26] ^ bG) ^ bG), (ap[5] ^ bG) ^ bG);
        aAVar.c(i + ((ap[3] ^ bG) ^ bG), i2 + ((ap[28] ^ bG) ^ bG), (ap[5] ^ bG) ^ bG, i4 - ((ap[20] ^ bG) ^ bG));
        aAVar.c((i + i3) - ((ap[5] ^ bG) ^ bG), i2 + ((ap[28] ^ bG) ^ bG), (ap[5] ^ bG) ^ bG, i4 - ((ap[20] ^ bG) ^ bG));
        aAVar.a(a[(ap[1] ^ bG) ^ bG], i - ((ap[7] ^ bG) ^ bG), i2 - ((ap[5] ^ bG) ^ bG), (ap[18] ^ bG) ^ bG);
        aAVar.a(a[(ap[5] ^ bG) ^ bG], i + i3 + ((ap[7] ^ bG) ^ bG), i2 - ((ap[5] ^ bG) ^ bG), C0033bf.bH);
        aAVar.a(a[(ap[3] ^ bG) ^ bG], i - ((ap[7] ^ bG) ^ bG), i2 + i4 + ((ap[7] ^ bG) ^ bG), C0033bf.bF);
        aAVar.a(a[(ap[7] ^ bG) ^ bG], i + i3 + ((ap[9] ^ bG) ^ bG), i2 + i4 + ((ap[5] ^ bG) ^ bG), C0033bf.bD);
        aAVar.a(a[(ap[9] ^ bG) ^ bG], i + (i3 / ((ap[5] ^ bG) ^ bG)), i2, C0033bf.bC);
        aAVar.a(a[(ap[11] ^ bG) ^ bG], i + (i3 / ((ap[5] ^ bG) ^ bG)), i2 + i4 + ((ap[3] ^ bG) ^ bG), C0033bf.bB);
    }

    public static void a(aA aAVar, C0063ci c0063ci, C0063ci c0063ci2, C0063ci c0063ci3) {
        boolean z = C0073cs.cS;
        C0026az c0026az = C0026az.a;
        if (c0063ci != null) {
            int iD = c0026az.d(c0063ci.f326a);
            bF = iD;
            if (iD > 0) {
                if (c0063ci.dm < 0 || c0063ci.dn <= 0) {
                    aAVar.a(aB.bP == 0 ? C0075cu.aw : C0075cu.aU, (ap[3] ^ bG) ^ bG, (C0073cs.dj - aB.ey) - ((ap[3] ^ bG) ^ bG), (ap[1] ^ bG) ^ bG);
                    c0026az.b(aAVar, c0063ci.f326a, (ap[15] ^ bG) ^ bG, (C0073cs.dj - aB.ey) + ((ap[7] ^ bG) ^ bG) + ((ap[7] ^ bG) ^ bG), (ap[5] ^ bG) ^ bG);
                } else {
                    c0063ci.ae(aAVar);
                }
            }
        }
        if (c0063ci2 != null) {
            int iD2 = c0026az.d(c0063ci2.f326a);
            bF = iD2;
            if (iD2 > 0) {
                if (c0063ci2.dm <= 0 || c0063ci2.dn <= 0) {
                    aAVar.a(aB.bP == ((ap[3] ^ bG) ^ bG) ? C0075cu.aw : C0075cu.aU, C0073cs.df - ((ap[15] ^ bG) ^ bG), (C0073cs.dj - aB.ey) - ((ap[3] ^ bG) ^ bG), (ap[1] ^ bG) ^ bG);
                    c0026az.b(aAVar, c0063ci2.f326a, C0073cs.df, (C0073cs.dj - aB.ey) + ((ap[7] ^ bG) ^ bG) + ((ap[7] ^ bG) ^ bG), (ap[5] ^ bG) ^ bG);
                } else {
                    c0063ci2.ae(aAVar);
                }
            }
        }
        if (c0063ci3 != null) {
            int iD3 = c0026az.d(c0063ci3.f326a);
            bF = iD3;
            if (iD3 > 0) {
                if (c0063ci3.dm > 0 && c0063ci3.dn > 0) {
                    c0063ci3.ae(aAVar);
                } else {
                    aAVar.a(aB.bP == ((ap[5] ^ bG) ^ bG) ? C0075cu.aw : C0075cu.aU, C0073cs.cl - ((ap[16] ^ bG) ^ bG), (C0073cs.dj - aB.ey) - ((ap[3] ^ bG) ^ bG), (ap[1] ^ bG) ^ bG);
                    c0026az.b(aAVar, c0063ci3.f326a, C0073cs.cl - ((ap[15] ^ bG) ^ bG), (C0073cs.dj - aB.ey) + ((ap[7] ^ bG) ^ bG) + ((ap[7] ^ bG) ^ bG), (ap[5] ^ bG) ^ bG);
                }
            }
        }
    }
}
