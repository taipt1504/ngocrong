package nro;

import javax.microedition.lcdui.Image;

/* JADX INFO: renamed from: nro.ck, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/ck.class */
public final class C0065ck extends aB implements InterfaceC0076cv {
    public int bi;
    public int bu;
    public boolean bB;
    public static Image I;
    public int cJ;
    public long aR;
    public static int ea;
    public int dM;
    public boolean cM;
    public int dO;
    public short[] l;

    /* JADX INFO: renamed from: M, reason: collision with other field name */
    public static Image f329M;

    /* JADX INFO: renamed from: dO, reason: collision with other field name */
    public int[] f330dO;
    public byte[] q;
    public int[] dP;
    private static int[] dQ;
    public int dU;
    public byte ae;
    public int[] dR;
    public int dS;
    public int dY;
    public static C0065ck b;
    public int dL;
    public long aS;

    /* JADX INFO: renamed from: bB, reason: collision with other field name */
    public int f331bB;
    public int dn;
    public static boolean bt;
    public byte[] r;
    public int[] dy;

    /* JADX INFO: renamed from: dP, reason: collision with other field name */
    public int f332dP;
    public boolean bv;
    public static final int hX;
    public static C0072cr n;
    public int dJ;
    public C0057cc[] a;
    public short J;

    /* JADX INFO: renamed from: aS, reason: collision with other field name */
    public static int[] f333aS;
    public int bV;
    public static C0072cr o;
    public int dm;

    /* JADX INFO: renamed from: do, reason: not valid java name */
    public int f334do;
    public int dI;
    public int dq;
    public static boolean bs;
    public byte M = ((dQ[0] ^ hX) ^ hX) == true ? 1 : 0;
    public int dN = (dQ[0] ^ hX) ^ hX;
    public int bg = (dQ[0] ^ hX) ^ hX;

    public C0065ck() {
        byte[] bArr = new byte[(dQ[1] ^ hX) ^ hX];
        bArr[(dQ[0] ^ hX) ^ hX] = ((dQ[2] ^ hX) ^ hX) == true ? 1 : 0;
        bArr[(dQ[3] ^ hX) ^ hX] = ((dQ[2] ^ hX) ^ hX) == true ? 1 : 0;
        bArr[(dQ[4] ^ hX) ^ hX] = ((dQ[2] ^ hX) ^ hX) == true ? 1 : 0;
        bArr[(dQ[5] ^ hX) ^ hX] = ((dQ[2] ^ hX) ^ hX) == true ? 1 : 0;
        bArr[(dQ[6] ^ hX) ^ hX] = ((dQ[2] ^ hX) ^ hX) == true ? 1 : 0;
        bArr[(dQ[7] ^ hX) ^ hX] = ((dQ[2] ^ hX) ^ hX) == true ? 1 : 0;
        bArr[(dQ[8] ^ hX) ^ hX] = ((dQ[2] ^ hX) ^ hX) == true ? 1 : 0;
        bArr[(dQ[9] ^ hX) ^ hX] = ((dQ[2] ^ hX) ^ hX) == true ? 1 : 0;
        bArr[(dQ[10] ^ hX) ^ hX] = ((dQ[2] ^ hX) ^ hX) == true ? 1 : 0;
        bArr[(dQ[11] ^ hX) ^ hX] = ((dQ[2] ^ hX) ^ hX) == true ? 1 : 0;
        bArr[(dQ[12] ^ hX) ^ hX] = ((dQ[2] ^ hX) ^ hX) == true ? 1 : 0;
        bArr[(dQ[13] ^ hX) ^ hX] = ((dQ[2] ^ hX) ^ hX) == true ? 1 : 0;
        bArr[(dQ[14] ^ hX) ^ hX] = ((dQ[2] ^ hX) ^ hX) == true ? 1 : 0;
        bArr[(dQ[15] ^ hX) ^ hX] = ((dQ[2] ^ hX) ^ hX) == true ? 1 : 0;
        bArr[(dQ[16] ^ hX) ^ hX] = ((dQ[2] ^ hX) ^ hX) == true ? 1 : 0;
        bArr[(dQ[17] ^ hX) ^ hX] = ((dQ[2] ^ hX) ^ hX) == true ? 1 : 0;
        bArr[(dQ[18] ^ hX) ^ hX] = ((dQ[2] ^ hX) ^ hX) == true ? 1 : 0;
        bArr[(dQ[19] ^ hX) ^ hX] = ((dQ[2] ^ hX) ^ hX) == true ? 1 : 0;
        bArr[(dQ[20] ^ hX) ^ hX] = ((dQ[2] ^ hX) ^ hX) == true ? 1 : 0;
        bArr[(dQ[2] ^ hX) ^ hX] = ((dQ[2] ^ hX) ^ hX) == true ? 1 : 0;
        bArr[(dQ[21] ^ hX) ^ hX] = ((dQ[21] ^ hX) ^ hX) == true ? 1 : 0;
        this.q = bArr;
        byte[] bArr2 = new byte[(dQ[14] ^ hX) ^ hX];
        bArr2[(dQ[0] ^ hX) ^ hX] = ((dQ[0] ^ hX) ^ hX) == true ? 1 : 0;
        bArr2[(dQ[3] ^ hX) ^ hX] = ((dQ[0] ^ hX) ^ hX) == true ? 1 : 0;
        bArr2[(dQ[4] ^ hX) ^ hX] = ((dQ[0] ^ hX) ^ hX) == true ? 1 : 0;
        bArr2[(dQ[5] ^ hX) ^ hX] = ((dQ[3] ^ hX) ^ hX) == true ? 1 : 0;
        bArr2[(dQ[6] ^ hX) ^ hX] = ((dQ[3] ^ hX) ^ hX) == true ? 1 : 0;
        bArr2[(dQ[7] ^ hX) ^ hX] = ((dQ[3] ^ hX) ^ hX) == true ? 1 : 0;
        bArr2[(dQ[8] ^ hX) ^ hX] = ((dQ[4] ^ hX) ^ hX) == true ? 1 : 0;
        bArr2[(dQ[9] ^ hX) ^ hX] = ((dQ[4] ^ hX) ^ hX) == true ? 1 : 0;
        bArr2[(dQ[10] ^ hX) ^ hX] = ((dQ[4] ^ hX) ^ hX) == true ? 1 : 0;
        bArr2[(dQ[11] ^ hX) ^ hX] = ((dQ[5] ^ hX) ^ hX) == true ? 1 : 0;
        bArr2[(dQ[12] ^ hX) ^ hX] = ((dQ[5] ^ hX) ^ hX) == true ? 1 : 0;
        bArr2[(dQ[13] ^ hX) ^ hX] = ((dQ[5] ^ hX) ^ hX) == true ? 1 : 0;
        this.r = bArr2;
        int[] iArr = new int[(dQ[5] ^ hX) ^ hX];
        f333aS = iArr;
        iArr[(dQ[0] ^ hX) ^ hX] = (dQ[18] ^ hX) ^ hX;
        ea = C0073cs.dj - ((dQ[22] ^ hX) ^ hX);
        f333aS[(dQ[3] ^ hX) ^ hX] = C0073cs.cl - ((dQ[23] ^ hX) ^ hX);
        f333aS[(dQ[4] ^ hX) ^ hX] = (f333aS[(dQ[0] ^ hX) ^ hX] + f333aS[(dQ[3] ^ hX) ^ hX]) / ((dQ[4] ^ hX) ^ hX);
        n = new C0072cr(bQ.b(Y.b("G\u0010A\u00027T\\\u001f\u0006\u0012")), (dQ[24] ^ hX) ^ hX, (dQ[24] ^ hX) ^ hX);
        o = new C0072cr(bQ.b(Y.b("G\u0010A\u00027U\\\u001f\u0006\u0012")), (dQ[25] ^ hX) ^ hX, (dQ[26] ^ hX) ^ hX);
        new C0072cr(bQ.b(Y.b("G\u0010A\u00027W\\\u001f\u0006\u0012")), (dQ[27] ^ hX) ^ hX, (dQ[28] ^ hX) ^ hX);
        f329M = bQ.b(Y.b("G\u0010A\t\u001d\u0011@A\u0018\u001b\t"));
        I = bQ.b(Y.b("G\u0010A\t\u001d\u0011AA\u0018\u001b\t"));
        this.dL = (dQ[29] ^ hX) ^ hX;
        this.dJ = C0073cs.df - (this.dL / ((dQ[4] ^ hX) ^ hX));
        this.dS = (dQ[23] ^ hX) ^ hX;
        this.dM = -this.dS;
    }

    @Override // nro.aB
    public final void dj() {
        if (cB.bj) {
            return;
        }
        if (C0073cs.cS && !C0060cf.a().bj && !C0073cs.f350a.aJ) {
            if (this.M == ((dQ[3] ^ hX) ^ hX) && C0073cs.bw) {
                for (int i = (dQ[0] ^ hX) ^ hX; i < this.a.length; i++) {
                    if (C0073cs.c((this.a[i].bC - ((dQ[21] ^ hX) ^ hX)) - C0075cu.iR, (this.a[i].bH - ((dQ[12] ^ hX) ^ hX)) - C0075cu.iW, (dQ[24] ^ hX) ^ hX, (dQ[24] ^ hX) ^ hX) && C0073cs.bw && C0073cs.aC) {
                        p(i);
                    }
                }
            }
            if (C0073cs.bw) {
                for (int i2 = (dQ[0] ^ hX) ^ hX; i2 < f333aS.length; i2++) {
                    if (C0073cs.c(f333aS[i2], ea, (dQ[46] ^ hX) ^ hX, (dQ[46] ^ hX) ^ hX) && C0073cs.bw && C0073cs.aC) {
                        if (bt && i2 != ((dQ[4] ^ hX) ^ hX)) {
                            break;
                        } else {
                            o(i2);
                        }
                    }
                }
            }
        }
        if (bt && !C0073cs.e[(dQ[0] ^ hX) ^ hX]) {
            C0073cs.cu();
            C0073cs.cE();
        }
        if (C0073cs.e[(dQ[0] ^ hX) ^ hX]) {
            o((dQ[4] ^ hX) ^ hX);
        }
        for (int i3 = (dQ[3] ^ hX) ^ hX; i3 < ((dQ[10] ^ hX) ^ hX); i3++) {
            if (C0073cs.e[i3]) {
                C0073cs.e[i3] = ((dQ[0] ^ hX) ^ hX) == true ? 1 : 0;
                p(i3 - ((dQ[3] ^ hX) ^ hX));
            }
        }
        if (C0073cs.e[(dQ[14] ^ hX) ^ hX]) {
            C0073cs.e[(dQ[14] ^ hX) ^ hX] = ((dQ[0] ^ hX) ^ hX) == true ? 1 : 0;
            o((dQ[0] ^ hX) ^ hX);
        }
        if (C0073cs.e[(dQ[15] ^ hX) ^ hX]) {
            C0073cs.e[(dQ[15] ^ hX) ^ hX] = ((dQ[0] ^ hX) ^ hX) == true ? 1 : 0;
            o((dQ[3] ^ hX) ^ hX);
        }
        C0073cs.cE();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void gZ() {
        bt = (dQ[0] ^ hX) ^ hX;
        this.f331bB = (dQ[39] ^ hX) ^ hX;
        bs = (dQ[0] ^ hX) ^ hX;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean] */
    static {
        ha();
        bt = dQ[0];
        bs = dQ[0];
        hX = dQ[65];
    }

    private static void ha() {
        dQ = new int[66];
        dQ[0] = ((1 ^ 44) ^ (167 ^ 132)) & (((49 ^ 37) ^ (106 ^ 112)) ^ (-" ".length()));
        dQ[1] = (127 ^ 13) ^ (107 ^ 12);
        dQ[2] = (31 ^ 90) ^ (5 ^ 83);
        dQ[3] = " ".length();
        dQ[4] = "  ".length();
        dQ[5] = "   ".length();
        dQ[6] = (((11 + 28) - 6) + 122) ^ (((146 + 19) - 120) + 114);
        dQ[7] = (119 ^ 54) ^ (116 ^ 48);
        dQ[8] = 9 ^ 15;
        dQ[9] = 36 ^ 35;
        dQ[10] = 20 ^ 28;
        dQ[11] = (136 ^ 193) ^ (24 ^ 88);
        dQ[12] = 37 ^ 47;
        dQ[13] = (76 ^ 26) ^ (38 ^ 123);
        dQ[14] = (31 ^ 20) ^ (69 ^ 66);
        dQ[15] = (70 ^ 29) ^ (42 ^ 124);
        dQ[16] = 135 ^ 137;
        dQ[17] = (98 ^ 23) ^ (57 ^ 67);
        dQ[18] = (97 ^ 21) ^ (217 ^ 189);
        dQ[19] = 215 ^ 198;
        dQ[20] = (72 ^ 2) ^ (104 ^ 48);
        dQ[21] = 153 ^ 141;
        dQ[22] = 56 ^ 17;
        dQ[23] = (((60 + 55) - (-1)) + 71) ^ (((106 + 74) - 130) + 97);
        dQ[24] = (161 ^ 180) ^ (48 ^ 59);
        dQ[25] = 130 ^ 198;
        dQ[26] = 122 ^ 59;
        dQ[27] = 87 ^ 21;
        dQ[28] = (17 ^ 42) ^ (241 ^ 140);
        dQ[29] = ((220 + 92) - 283) + 201;
        dQ[30] = 104 ^ 90;
        dQ[31] = (-((-2088) & 16063)) & (-1) & 14335;
        dQ[32] = (((241 ^ 195) + (212 ^ 162)) - (59 ^ 44)) + (221 ^ 195);
        dQ[33] = (-((-14337) & 30975)) & (-258) & 17919;
        dQ[34] = (28 ^ 53) ^ (49 ^ 66);
        dQ[35] = (((50 ^ 15) + (108 ^ 64)) - (160 ^ 147)) + (99 ^ 29);
        dQ[36] = (-26738) & 27007;
        dQ[37] = (230 ^ 149) ^ (94 ^ 52);
        dQ[38] = -((-19481) & 20479);
        dQ[39] = -" ".length();
        dQ[40] = -((-((-545) & 20077)) & (-4100) & 24431);
        dQ[41] = (-12290) & 13289;
        dQ[42] = (-((-354) & 31079)) & (-11) & 32735;
        dQ[43] = (-((-18261) & 32638)) & (-1537) & 16383;
        dQ[44] = (-((-19634) & 24245)) & (-11297) & 16315;
        dQ[45] = -((96 ^ 117) ^ (35 ^ 60));
        dQ[46] = (68 ^ 104) ^ (19 ^ 27);
        dQ[47] = -"   ".length();
        dQ[48] = (-16451) & 19450;
        dQ[49] = (64 ^ 51) ^ (209 ^ 190);
        dQ[50] = (((((109 + 183) - 109) + 44) + (111 ^ 67)) - ((-31900) & 32155)) + ((148 + 58) - 73) + 92;
        dQ[51] = (-((-13826) & 14245)) & (-8257) & 13533167;
        dQ[52] = 139 ^ 147;
        dQ[53] = (215 ^ 180) ^ (30 ^ 25);
        dQ[54] = (((132 ^ 155) + (208 ^ 130)) - (189 ^ 180)) + (71 ^ 105);
        dQ[55] = (((39 ^ 73) + (37 ^ 105)) - (252 ^ 192)) + (27 ^ 57);
        dQ[56] = ((102 + 16) - 40) + 122;
        dQ[57] = (((76 ^ 121) + (((157 + 28) - 174) + 156)) - (((32 + 82) - 78) + 106)) + ((19 + 72) - 29) + 70;
        dQ[58] = ((71 + 66) - 81) + 84;
        dQ[59] = (-24700) & 11862015;
        dQ[60] = (96 ^ 13) ^ (5 ^ 127);
        dQ[61] = 66 ^ 84;
        dQ[62] = 11 ^ 91;
        dQ[63] = (-26946) & 27485;
        dQ[64] = (-3673) & 8059;
        dQ[65] = (-16420) & 574941347;
    }

    @Override // nro.InterfaceC0076cv
    public final void a(int i, Object obj) {
    }

    @Override // nro.aB
    public final void C(aA aAVar) {
        try {
            C0075cu.m227a().C(aAVar);
            aAVar.g(-C0075cu.iR, -C0075cu.iW);
            aAVar.g((dQ[0] ^ hX) ^ hX, C0073cs.cF);
            for (int i = (dQ[0] ^ hX) ^ hX; i < this.a.length; i++) {
                if (this.a[i].bf && this.a[i].bH > this.a[i].bF - ((dQ[21] ^ hX) ^ hX)) {
                    aAVar.a(C0023aw.p, this.a[i].bC, this.a[i].bF + ((dQ[9] ^ hX) ^ hX), (dQ[5] ^ hX) ^ hX);
                }
            }
            for (int i2 = (dQ[0] ^ hX) ^ hX; i2 < this.a.length; i2++) {
                if (this.a[i2].bf) {
                    C0020at.b(aAVar, this.a[i2].bu, this.a[i2].bC, this.a[i2].bH, (dQ[0] ^ hX) ^ hX, (dQ[5] ^ hX) ^ hX);
                }
            }
            if (this.bv) {
                if (n != null) {
                    int i3 = (C0059ce.m206c().gV - n.bC) - ((dQ[49] ^ hX) ^ hX);
                    for (int i4 = (dQ[0] ^ hX) ^ hX; i4 < (C0073cs.cl / n.bC) + ((dQ[3] ^ hX) ^ hX); i4++) {
                        n.a(this.bi, i3 - (i4 * (n.bC - ((dQ[3] ^ hX) ^ hX))), ((C0059ce.m206c().gq - (n.bH / ((dQ[4] ^ hX) ^ hX))) - ((dQ[14] ^ hX) ^ hX)) + ((dQ[4] ^ hX) ^ hX), (dQ[0] ^ hX) ^ hX, (dQ[0] ^ hX) ^ hX, aAVar);
                    }
                }
                if (o != null) {
                    o.a(this.bi, ((C0059ce.m206c().gV - o.bC) - ((dQ[12] ^ hX) ^ hX)) - ((dQ[7] ^ hX) ^ hX), (C0059ce.m206c().gq - (o.bH / ((dQ[4] ^ hX) ^ hX))) - ((dQ[14] ^ hX) ^ hX), (dQ[0] ^ hX) ^ hX, (dQ[0] ^ hX) ^ hX, aAVar);
                }
            }
            C0075cu.n(aAVar);
            int i5 = C0073cs.cl - ((dQ[50] ^ hX) ^ hX);
            aAVar.U((dQ[51] ^ hX) ^ hX);
            aAVar.c(i5, (dQ[0] ^ hX) ^ hX, (dQ[50] ^ hX) ^ hX, (dQ[17] ^ hX) ^ hX);
            aAVar.a(C0002ab.f73f, i5 + ((dQ[13] ^ hX) ^ hX), (dQ[10] ^ hX) ^ hX, (dQ[5] ^ hX) ^ hX);
            aAVar.a(C0002ab.f142r, i5 + ((dQ[34] ^ hX) ^ hX), (dQ[9] ^ hX) ^ hX, (dQ[5] ^ hX) ^ hX);
            C0026az.N.b(aAVar, C0059ce.m206c().f306cp, i5 + ((dQ[52] ^ hX) ^ hX), (dQ[4] ^ hX) ^ hX, (dQ[0] ^ hX) ^ hX, C0026az.A);
            C0026az.N.b(aAVar, C0059ce.m206c().f239M, i5 + ((dQ[53] ^ hX) ^ hX), (dQ[4] ^ hX) ^ hX, (dQ[0] ^ hX) ^ hX, C0026az.A);
            aAVar.a(C0002ab.f124m, i5 + ((dQ[54] ^ hX) ^ hX), (dQ[10] ^ hX) ^ hX, (dQ[5] ^ hX) ^ hX);
            C0026az.N.b(aAVar, C0059ce.m206c().dP, i5 + ((dQ[55] ^ hX) ^ hX), (dQ[4] ^ hX) ^ hX, (dQ[0] ^ hX) ^ hX, C0026az.A);
            aAVar.a(C0002ab.f136p, i5 + ((dQ[56] ^ hX) ^ hX), (dQ[10] ^ hX) ^ hX, (dQ[5] ^ hX) ^ hX);
            C0026az.N.b(aAVar, String.valueOf(this.f332dP), i5 + ((dQ[57] ^ hX) ^ hX), (dQ[4] ^ hX) ^ hX, (dQ[0] ^ hX) ^ hX, C0026az.A);
            if (this.M < ((dQ[6] ^ hX) ^ hX)) {
                int i6 = C0073cs.cl - ((dQ[58] ^ hX) ^ hX);
                aAVar.U((dQ[59] ^ hX) ^ hX);
                aAVar.c(i6, (dQ[17] ^ hX) ^ hX, (dQ[58] ^ hX) ^ hX, (dQ[17] ^ hX) ^ hX);
                if (this.ae == 0) {
                    aAVar.a(C0002ab.f73f, i6 + ((dQ[1] ^ hX) ^ hX), (dQ[60] ^ hX) ^ hX, (dQ[5] ^ hX) ^ hX);
                } else {
                    aAVar.a(C0002ab.f124m, i6 + ((dQ[1] ^ hX) ^ hX), (dQ[61] ^ hX) ^ hX, (dQ[5] ^ hX) ^ hX);
                    aAVar.a(C0002ab.f142r, i6 + ((dQ[20] ^ hX) ^ hX), (dQ[61] ^ hX) ^ hX, (dQ[5] ^ hX) ^ hX);
                }
                C0026az.e.b(aAVar, new StringBuffer().append(Y.b("E")).append(this.dI).toString(), i6 + ((dQ[24] ^ hX) ^ hX), (dQ[19] ^ hX) ^ hX, (dQ[0] ^ hX) ^ hX, C0026az.A);
                aAVar.a(C0002ab.f136p, i6 + ((dQ[62] ^ hX) ^ hX), (dQ[61] ^ hX) ^ hX, (dQ[5] ^ hX) ^ hX);
                C0026az.e.b(aAVar, new StringBuffer().append(Y.b("E")).append((int) a()).toString(), i6 + ((dQ[34] ^ hX) ^ hX), (dQ[19] ^ hX) ^ hX, (dQ[0] ^ hX) ^ hX, C0026az.A);
            }
            aAVar.a(C0075cu.aH, f333aS[(dQ[0] ^ hX) ^ hX], ea, (dQ[0] ^ hX) ^ hX);
            if (this.f331bB == 0) {
                aAVar.a(C0075cu.f428aX, f333aS[(dQ[0] ^ hX) ^ hX], ea, (dQ[0] ^ hX) ^ hX);
            }
            if (this.M < ((dQ[5] ^ hX) ^ hX)) {
                C0020at.b(aAVar, (dQ[63] ^ hX) ^ hX, f333aS[(dQ[0] ^ hX) ^ hX] + ((dQ[16] ^ hX) ^ hX), ea + ((dQ[16] ^ hX) ^ hX), (dQ[0] ^ hX) ^ hX, C0033bf.cu);
            } else {
                aAVar.a(f329M, (f333aS[(dQ[0] ^ hX) ^ hX] + ((dQ[16] ^ hX) ^ hX)) - ((dQ[12] ^ hX) ^ hX), (ea + ((dQ[16] ^ hX) ^ hX)) - ((dQ[12] ^ hX) ^ hX), (dQ[0] ^ hX) ^ hX);
            }
            aAVar.a(C0075cu.aH, f333aS[(dQ[3] ^ hX) ^ hX], ea, (dQ[0] ^ hX) ^ hX);
            if (this.f331bB == ((dQ[3] ^ hX) ^ hX)) {
                aAVar.a(C0075cu.f428aX, f333aS[(dQ[3] ^ hX) ^ hX], ea, (dQ[0] ^ hX) ^ hX);
            }
            aAVar.a(I, (f333aS[(dQ[3] ^ hX) ^ hX] + ((dQ[16] ^ hX) ^ hX)) - ((dQ[12] ^ hX) ^ hX), (ea + ((dQ[16] ^ hX) ^ hX)) - ((dQ[12] ^ hX) ^ hX), (dQ[0] ^ hX) ^ hX);
            if (this.M > ((dQ[5] ^ hX) ^ hX)) {
                C0001aa.a(this.dJ, this.dM, this.dL, this.dS, aAVar);
                int length = C0073cs.df - ((this.l.length * ((dQ[24] ^ hX) ^ hX)) / ((dQ[4] ^ hX) ^ hX));
                for (int i7 = (dQ[0] ^ hX) ^ hX; i7 < this.l.length; i7++) {
                    C0020at.b(aAVar, this.l[i7], length + ((dQ[7] ^ hX) ^ hX) + (i7 * ((dQ[24] ^ hX) ^ hX)), this.dM + ((dQ[12] ^ hX) ^ hX), (dQ[0] ^ hX) ^ hX, (dQ[0] ^ hX) ^ hX);
                }
            }
            if (bt) {
                aAVar.a(C0075cu.f428aX, (f333aS[(dQ[0] ^ hX) ^ hX] + f333aS[(dQ[3] ^ hX) ^ hX]) / ((dQ[4] ^ hX) ^ hX), ea, (dQ[0] ^ hX) ^ hX);
            } else {
                aAVar.a(C0075cu.aH, (f333aS[(dQ[0] ^ hX) ^ hX] + f333aS[(dQ[3] ^ hX) ^ hX]) / ((dQ[4] ^ hX) ^ hX), ea, (dQ[0] ^ hX) ^ hX);
            }
            C0020at.b(aAVar, (dQ[64] ^ hX) ^ hX, ((f333aS[(dQ[0] ^ hX) ^ hX] + f333aS[(dQ[3] ^ hX) ^ hX]) / ((dQ[4] ^ hX) ^ hX)) + ((dQ[16] ^ hX) ^ hX), ea + ((dQ[16] ^ hX) ^ hX), (dQ[0] ^ hX) ^ hX, C0033bf.cu);
        } catch (Exception e) {
            System.out.println(new StringBuffer().append(Y.b("E\u0005\u000f\u000e\u0006\u0011_B\u0006\u0000\u0002\u000bRE")).append(e.toString()).toString());
        }
    }

    public void dg() {
        for (int i = (dQ[0] ^ hX) ^ hX; i < C0059ce.m206c().f233a.length; i++) {
            if (C0059ce.m206c().f233a[i] != null && C0059ce.m206c().f233a[i].a.O == this.J) {
                this.f332dP = C0059ce.m206c().f233a[i].jw;
                return;
            }
        }
    }

    public final void a(short[] sArr) {
        this.M = ((dQ[5] ^ hX) ^ hX) == true ? (byte) 1 : (byte) 0;
        this.l = sArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.aB
    public final void cv() {
        C0075cu.aJ = (dQ[3] ^ hX) ^ hX;
        C0075cu.m227a().dl = (dQ[3] ^ hX) ^ hX;
        super.cv();
    }

    public static void a(C0065ck c0065ck) {
        if (c0065ck.M >= ((dQ[4] ^ hX) ^ hX)) {
            if (c0065ck.dM == C0073cs.dA / ((dQ[5] ^ hX) ^ hX)) {
                C0014an.a().b(c0065ck.ae, ((dQ[0] ^ hX) ^ hX) == true ? (byte) 1 : (byte) 0);
            }
        } else if (c0065ck.a() + c0065ck.b() > 0) {
            c0065ck.M = ((dQ[4] ^ hX) ^ hX) == true ? (byte) 1 : (byte) 0;
            aY.a();
            C0059ce.m206c().a(C0075cu.f404a[(dQ[15] ^ hX) ^ hX], (dQ[0] ^ hX) ^ hX);
            c0065ck.aS = C0073cs.ab + ((long) C0007ag.e((dQ[42] ^ hX) ^ hX, (dQ[48] ^ hX) ^ hX));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.aB
    public final void bZ() {
        try {
            this.dI = this.dY * b();
            dg();
            C0075cu.m227a().bZ();
            if (this.aR - C0073cs.ab > 0) {
                for (int i = (dQ[0] ^ hX) ^ hX; i < this.a.length; i++) {
                    this.a[i].bD += (dQ[4] ^ hX) ^ hX;
                    if (this.a[i].bD >= this.f334do) {
                        this.a[i].bD = (dQ[0] ^ hX) ^ hX;
                    }
                    this.a[i].bC = this.dR[this.a[i].bD];
                    this.a[i].bH = this.dy[this.a[i].bD];
                }
                return;
            }
            if (this.M == 0) {
                this.M = ((dQ[3] ^ hX) ^ hX) == true ? (byte) 1 : (byte) 0;
            }
            if (this.M == ((dQ[3] ^ hX) ^ hX)) {
                for (int i2 = (dQ[0] ^ hX) ^ hX; i2 < this.a.length; i2++) {
                    if (this.a[i2].bF != ((dQ[38] ^ hX) ^ hX) && !this.a[i2].bg) {
                        if (this.a[i2].bH < this.a[i2].bF) {
                            if (this.a[i2].cu < 0) {
                                this.a[i2].cu = (dQ[0] ^ hX) ^ hX;
                            }
                            if (this.a[i2].bH + this.a[i2].cu > this.a[i2].bF) {
                                this.a[i2].bH = this.a[i2].bF;
                            } else {
                                this.a[i2].bH += this.a[i2].cu;
                            }
                            this.a[i2].cu += (dQ[3] ^ hX) ^ hX;
                        } else {
                            if (this.a[i2].cu > 0) {
                                this.a[i2].cu = (dQ[0] ^ hX) ^ hX;
                            }
                            this.a[i2].bH += this.a[i2].cu;
                            this.a[i2].cu -= (dQ[3] ^ hX) ^ hX;
                        }
                        if (this.a[i2].bH == this.a[i2].bF) {
                            C0068cn.a(new C0069co((dQ[2] ^ hX) ^ hX, this.a[i2].bC - ((dQ[7] ^ hX) ^ hX), this.a[i2].bH + ((dQ[37] ^ hX) ^ hX), (dQ[4] ^ hX) ^ hX, (dQ[3] ^ hX) ^ hX, (dQ[39] ^ hX) ^ hX));
                            aY.a();
                            this.a[i2].bg = (dQ[3] ^ hX) ^ hX;
                            if (!this.bB) {
                                this.bB = (dQ[3] ^ hX) ^ hX;
                            }
                        }
                    }
                }
            }
            if (this.M == ((dQ[4] ^ hX) ^ hX)) {
                for (int i3 = (dQ[0] ^ hX) ^ hX; i3 < this.a.length; i3++) {
                    if (!this.a[i3].bg) {
                        if (this.a[i3].bH > ((dQ[45] ^ hX) ^ hX)) {
                            if (this.a[i3].cu > 0) {
                                this.a[i3].cu = (dQ[0] ^ hX) ^ hX;
                            }
                            this.a[i3].bH += this.a[i3].cu;
                            this.a[i3].cu -= (dQ[3] ^ hX) ^ hX;
                            this.a[i3].bC += this.a[i3].di * this.a[i3].cJ;
                            this.a[i3].di -= (dQ[5] ^ hX) ^ hX;
                        }
                        if (this.a[i3].bH == ((dQ[45] ^ hX) ^ hX)) {
                            this.a[i3].bf = (dQ[0] ^ hX) ^ hX;
                        }
                    }
                }
                this.dN += (dQ[3] ^ hX) ^ hX;
                if (this.dN > this.q.length - ((dQ[3] ^ hX) ^ hX)) {
                    this.dN = this.q.length - ((dQ[3] ^ hX) ^ hX);
                    this.bv = (dQ[3] ^ hX) ^ hX;
                    aY.a();
                    if (!this.cM && this.aS - C0073cs.ab < 0) {
                        C0014an.a().b(((dQ[4] ^ hX) ^ hX) == true ? (byte) 1 : (byte) 0, (byte) (a() + b()));
                        this.cM = (dQ[3] ^ hX) ^ hX;
                    }
                }
                C0059ce.m206c().gE = this.q[this.dN];
                this.bg += (dQ[3] ^ hX) ^ hX;
                if (this.bg > ((dQ[7] ^ hX) ^ hX)) {
                    this.bg = (dQ[0] ^ hX) ^ hX;
                }
                this.bi = this.r[this.bg];
            }
            if (this.M == ((dQ[5] ^ hX) ^ hX)) {
                if (this.bg <= ((dQ[7] ^ hX) ^ hX)) {
                    this.bg = (dQ[7] ^ hX) ^ hX;
                }
                this.bg += (dQ[3] ^ hX) ^ hX;
                if (this.bg > this.r.length - ((dQ[3] ^ hX) ^ hX)) {
                    this.bg = this.r.length - ((dQ[3] ^ hX) ^ hX);
                    this.M = ((dQ[6] ^ hX) ^ hX) == true ? (byte) 1 : (byte) 0;
                    this.bv = (dQ[0] ^ hX) ^ hX;
                    int i4 = (dQ[0] ^ hX) ^ hX;
                    for (int i5 = (dQ[0] ^ hX) ^ hX; i5 < this.a.length; i5++) {
                        if (this.a[i5].bg && !this.a[i5].bw) {
                            this.a[i5].bu = this.l[i4];
                            this.a[i5].bw = (dQ[3] ^ hX) ^ hX;
                            i4++;
                        }
                    }
                }
                this.bi = this.r[this.bg];
            }
            if (this.M == ((dQ[6] ^ hX) ^ hX)) {
                for (int i6 = (dQ[0] ^ hX) ^ hX; i6 < this.a.length; i6++) {
                    if (this.a[i6].bf) {
                        this.a[i6].bB = C0059ce.m206c().gV;
                    }
                }
                this.M = ((dQ[7] ^ hX) ^ hX) == true ? (byte) 1 : (byte) 0;
            }
            if (this.M == ((dQ[7] ^ hX) ^ hX)) {
                this.dU += (dQ[3] ^ hX) ^ hX;
                if (this.dM < C0073cs.dA / ((dQ[5] ^ hX) ^ hX)) {
                    if (this.dM + this.dU > C0073cs.dA / ((dQ[5] ^ hX) ^ hX)) {
                        this.dM = C0073cs.dA / ((dQ[5] ^ hX) ^ hX);
                    } else {
                        this.dM += this.dU;
                    }
                }
                for (int i7 = (dQ[0] ^ hX) ^ hX; i7 < this.a.length; i7++) {
                    if (this.a[i7].bf) {
                        if (this.a[i7].bC < this.a[i7].bB) {
                            if (this.a[i7].di < 0) {
                                this.a[i7].di = (dQ[0] ^ hX) ^ hX;
                            }
                            if (this.a[i7].bC + this.a[i7].di > this.a[i7].bB) {
                                this.a[i7].bC = this.a[i7].bB;
                            } else {
                                this.a[i7].bC += this.a[i7].di;
                            }
                            this.a[i7].di += (dQ[3] ^ hX) ^ hX;
                        } else {
                            if (this.a[i7].di > 0) {
                                this.a[i7].di = (dQ[0] ^ hX) ^ hX;
                            }
                            this.a[i7].bC += this.a[i7].di;
                            this.a[i7].di -= (dQ[3] ^ hX) ^ hX;
                        }
                        if (this.a[i7].bC == this.a[i7].bB) {
                            this.a[i7].bf = (dQ[0] ^ hX) ^ hX;
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.out.println(new StringBuffer().append(Y.b("E\u0000\u001e\u0003EH\u001c\u001a\u0004\u0019TG")).append(e.toString()).toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void o(int i) {
        this.f331bB = i;
        if (this.f331bB == ((dQ[4] ^ hX) ^ hX)) {
            int i2 = !bt ? (dQ[3] ^ hX) ^ hX : (dQ[0] ^ hX) ^ hX;
            bt = i2;
            if (i2 != 0) {
                new Thread(new RunnableC0048bu(this)).start();
                return;
            } else {
                bs = (dQ[3] ^ hX) ^ hX;
                return;
            }
        }
        if (i != 0) {
            if (bt) {
                gZ();
            }
            C0075cu.m227a().dl = (dQ[0] ^ hX) ^ hX;
            C0075cu.m227a().cv();
            return;
        }
        if (this.M >= ((dQ[4] ^ hX) ^ hX)) {
            if (this.dM == C0073cs.dA / ((dQ[5] ^ hX) ^ hX)) {
                C0014an.a().b(this.ae, ((dQ[0] ^ hX) ^ hX) == true ? (byte) 1 : (byte) 0);
            }
        } else if (a() + b() > 0) {
            this.M = ((dQ[4] ^ hX) ^ hX) == true ? (byte) 1 : (byte) 0;
            aY.a();
            C0059ce.m206c().a(C0075cu.f404a[(dQ[15] ^ hX) ^ hX], (dQ[0] ^ hX) ^ hX);
            this.aS = C0073cs.ab + ((long) C0007ag.e((dQ[42] ^ hX) ^ hX, (dQ[48] ^ hX) ^ hX));
        }
    }

    public byte a() {
        int i = (dQ[0] ^ hX) ^ hX;
        for (int i2 = (dQ[0] ^ hX) ^ hX; i2 < this.a.length; i2++) {
            if (this.a[i2].bg) {
                i = (byte) (i + ((dQ[3] ^ hX) ^ hX));
            }
        }
        if (i > this.f332dP) {
            i = (byte) this.f332dP;
        }
        return i == true ? (byte) 1 : (byte) 0;
    }

    public void p(int i) {
        if (this.a[i].bg) {
            return;
        }
        aY.a();
        long jE = this.ae == 0 ? C0059ce.m206c().aI : C0059ce.m206c().E();
        if (a() >= this.f332dP && jE < this.dI + this.dY) {
            C0075cu.b.e(new StringBuffer().append(aM.W).append(Y.b("H")).append(this.ae == 0 ? aM.eI : aM.fH).toString(), (dQ[0] ^ hX) ^ hX);
        } else {
            this.dO = i;
            this.a[this.dO].bF = this.dq + C0007ag.e((dQ[47] ^ hX) ^ hX, (dQ[5] ^ hX) ^ hX);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static C0065ck m215a() {
        if (b == null) {
            b = new C0065ck();
        }
        return b;
    }

    public static void a(C0065ck c0065ck, int i) {
        c0065ck.p(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(short[] sArr, byte b2, int i, short s) {
        if (sArr == null || sArr.length <= 0) {
            return;
        }
        this.dq = C0059ce.m206c().gq - ((dQ[12] ^ hX) ^ hX);
        this.cJ = (C0073cs.dA / ((dQ[5] ^ hX) ^ hX)) + ((dQ[12] ^ hX) ^ hX);
        if (this.cJ > ((dQ[30] ^ hX) ^ hX)) {
            this.cJ = (dQ[30] ^ hX) ^ hX;
        }
        this.bu = (dQ[31] ^ hX) ^ hX;
        C0075cu.iR = C0075cu.f388dq / ((dQ[4] ^ hX) ^ hX);
        this.dm = C0075cu.iW + (C0073cs.dA / ((dQ[5] ^ hX) ^ hX)) + ((dQ[24] ^ hX) ^ hX);
        this.f334do = (dQ[32] ^ hX) ^ hX;
        this.dn = (dQ[0] ^ hX) ^ hX;
        this.bV = ((dQ[31] ^ hX) ^ hX) / this.f334do;
        this.dP = new int[this.f334do];
        this.f330dO = new int[this.f334do];
        this.dR = new int[this.f334do];
        this.dy = new int[this.f334do];
        if (!C0073cs.aJ) {
            for (int i2 = (dQ[0] ^ hX) ^ hX; i2 < this.f330dO.length; i2++) {
                this.f330dO[i2] = C0007ag.j((this.cJ * C0007ag.e(this.dn)) / ((dQ[33] ^ hX) ^ hX));
                this.dP[i2] = C0007ag.j((this.cJ * C0007ag.i(this.dn)) / ((dQ[33] ^ hX) ^ hX));
                if (this.dn < ((dQ[34] ^ hX) ^ hX)) {
                    this.dR[i2] = this.bu + this.dP[i2];
                    this.dy[i2] = this.dm - this.f330dO[i2];
                } else if (this.dn >= ((dQ[34] ^ hX) ^ hX) && this.dn < ((dQ[35] ^ hX) ^ hX)) {
                    this.dR[i2] = this.bu - this.dP[i2];
                    this.dy[i2] = this.dm - this.f330dO[i2];
                } else if (this.dn < ((dQ[35] ^ hX) ^ hX) || this.dn >= ((dQ[36] ^ hX) ^ hX)) {
                    this.dR[i2] = this.bu + this.dP[i2];
                    this.dy[i2] = this.dm + this.f330dO[i2];
                } else {
                    this.dR[i2] = this.bu - this.dP[i2];
                    this.dy[i2] = this.dm + this.f330dO[i2];
                }
                this.dn += this.bV;
            }
        }
        this.a = new C0057cc[sArr.length];
        for (int i3 = (dQ[0] ^ hX) ^ hX; i3 < this.a.length; i3++) {
            this.a[i3] = new C0057cc();
            this.a[i3].bu = sArr[i3];
            this.a[i3].bD = i3 * ((dQ[37] ^ hX) ^ hX);
            this.a[i3].bF = (dQ[38] ^ hX) ^ hX;
            this.a[i3].di = C0007ag.e((dQ[4] ^ hX) ^ hX, (dQ[7] ^ hX) ^ hX);
            this.a[i3].cJ = C0007ag.e((dQ[39] ^ hX) ^ hX, (dQ[4] ^ hX) ^ hX);
            C0057cc c0057cc = this.a[i3];
            c0057cc.k = new C0059ce();
            c0057cc.k.hf = C0007ag.e((dQ[38] ^ hX) ^ hX, (dQ[40] ^ hX) ^ hX);
            c0057cc.k.gD = (dQ[39] ^ hX) ^ hX;
            c0057cc.k.cg = (dQ[39] ^ hX) ^ hX;
            c0057cc.k.cv = (dQ[39] ^ hX) ^ hX;
            c0057cc.k.f261bY = (dQ[39] ^ hX) ^ hX;
            c0057cc.k.f304gu = "";
            C0059ce c0059ce = c0057cc.k;
            c0057cc.k.ar = 20L;
            c0059ce.aN = 20L;
        }
        this.bB = (dQ[0] ^ hX) ^ hX;
        this.bv = (dQ[0] ^ hX) ^ hX;
        this.cM = (dQ[0] ^ hX) ^ hX;
        this.aR = C0073cs.ab + ((long) C0007ag.e((dQ[41] ^ hX) ^ hX, (dQ[42] ^ hX) ^ hX));
        this.M = ((dQ[0] ^ hX) ^ hX) == true ? (byte) 1 : (byte) 0;
        this.dO = (dQ[39] ^ hX) ^ hX;
        this.f331bB = (dQ[39] ^ hX) ^ hX;
        this.ae = b2;
        this.dY = i;
        this.dI = (dQ[0] ^ hX) ^ hX;
        C0059ce.m206c().f((dQ[43] ^ hX) ^ hX, (dQ[44] ^ hX) ^ hX, (dQ[3] ^ hX) ^ hX);
        C0059ce.m206c().f275bU = (dQ[39] ^ hX) ^ hX;
        C0059ce.m206c().hw = (dQ[3] ^ hX) ^ hX;
        this.dN = (dQ[0] ^ hX) ^ hX;
        this.bg = (dQ[0] ^ hX) ^ hX;
        this.bi = (dQ[0] ^ hX) ^ hX;
        this.dU = (dQ[0] ^ hX) ^ hX;
        this.dM = -this.dS;
        this.J = s;
        this.f332dP = (dQ[0] ^ hX) ^ hX;
        dg();
        cv();
        aY.a();
    }

    public byte b() {
        int i = (dQ[0] ^ hX) ^ hX;
        for (int i2 = (dQ[0] ^ hX) ^ hX; i2 < this.a.length; i2++) {
            if (this.a[i2].bg) {
                i = (byte) (i + ((dQ[3] ^ hX) ^ hX));
            }
        }
        byte bA = (byte) (i - a());
        int i3 = bA;
        if (bA <= 0) {
            i3 = (dQ[0] ^ hX) ^ hX;
        }
        return i3 == true ? (byte) 1 : (byte) 0;
    }
}
