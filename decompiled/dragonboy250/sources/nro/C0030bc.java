package nro;

import javax.microedition.lcdui.Image;

/* JADX INFO: renamed from: nro.bc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bc.class */
public final class C0030bc extends cO implements InterfaceC0078cx {
    public int cb;
    public boolean aQ = (cn[2] ^ ff) ^ ff;
    public static C0070cp c;
    public int[] ck;
    public int fe;
    public boolean ba;
    public int[] cl;
    public int cc;
    public long[] e;
    public boolean bj;
    public int[] cm;
    private static int[] cn;
    public boolean bC;
    public int[] co;
    public C0059ce[] d;
    public int eK;

    /* JADX INFO: renamed from: bC, reason: collision with other field name */
    public int f186bC;
    public int[] cp;
    public byte ab;
    public static final int ff;
    public int[] cq;
    public int fg;
    public int eL;
    public int[] cr;
    public boolean bE;
    public static Image J;
    public int[] cs;
    public int[] ct;
    public int cS;
    public boolean bb;

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(C0059ce[] c0059ceArr, long[] jArr, byte b) {
        this.d = c0059ceArr;
        this.e = jArr;
        this.ab = b;
        this.cS = (cn[3] ^ ff) ^ ff;
        if (b < ((cn[5] ^ ff) ^ ff)) {
            this.jL = (cn[5] ^ ff) ^ ff;
        }
        if (b == ((cn[5] ^ ff) ^ ff)) {
            this.ba = (cn[2] ^ ff) ^ ff;
            this.jL = (cn[6] ^ ff) ^ ff;
        }
        if (b == ((cn[6] ^ ff) ^ ff)) {
            for (int i = (cn[3] ^ ff) ^ ff; i < this.d.length; i++) {
                this.d[i].a(this.e[i], 0L, (cn[3] ^ ff) ^ ff, (cn[3] ^ ff) ^ ff);
            }
        }
        if (b == ((cn[9] ^ ff) ^ ff)) {
            this.jL = (cn[5] ^ ff) ^ ff;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    public final boolean n() {
        return this.jL != 0 ? (cn[2] ^ ff) ^ ff : (cn[3] ^ ff) ^ ff;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    public final void C(aA aAVar) {
        int i;
        if (c == null || this.dV) {
            return;
        }
        if (this.dZ) {
            if (((cO) this).f207bt) {
                C0020at.b(aAVar, this.n, ((cO) this).bQ, this.cn, this.dO == ((cn[2] ^ ff) ^ ff) ? (cn[3] ^ ff) ^ ff : (cn[1] ^ ff) ^ ff, (cn[41] ^ ff) ^ ff);
                return;
            } else {
                c.c(aAVar, this.eL, ((cO) this).bQ, this.cn, this.dO == ((cn[2] ^ ff) ^ ff) ? (cn[3] ^ ff) ^ ff : (cn[2] ^ ff) ^ ff, (cn[1] ^ ff) ^ ff);
                return;
            }
        }
        if (this.aQ && this.jL != 0) {
            aAVar.a(J, this.cc, ((cO) this).dY, (cn[5] ^ ff) ^ ff);
            aAVar.e(C0075cu.iR, C0075cu.iW - C0073cs.cF, C0075cu.bF, C0075cu.bD + (((cn[1] ^ ff) ^ ff) * C0073cs.cF));
        }
        aAVar.g((cn[3] ^ ff) ^ ff, C0073cs.cF);
        if (((cO) this).f207bt) {
            C0020at.b(aAVar, this.n, this.f205do, this.dq - ((cn[11] ^ ff) ^ ff), this.dO == ((cn[2] ^ ff) ^ ff) ? (cn[3] ^ ff) ^ ff : (cn[1] ^ ff) ^ ff, (cn[41] ^ ff) ^ ff);
        } else {
            c.c(aAVar, this.eL, this.f205do, this.dq, this.dO == ((cn[2] ^ ff) ^ ff) ? (cn[3] ^ ff) ^ ff : (cn[2] ^ ff) ^ ff, (cn[1] ^ ff) ^ ff);
        }
        aAVar.g((cn[3] ^ ff) ^ ff, -C0073cs.cF);
        int iA = aA.a(this.bd);
        int iD = aA.d(this.bd);
        int i2 = iA;
        int i3 = this.f205do - iA;
        int i4 = (this.dq - this.dN) - ((cn[7] ^ ff) ^ ff);
        int i5 = ((iA << ((cn[2] ^ ff) ^ ff)) * this.dv) / ((cn[0] ^ ff) ^ ff);
        if (i5 > iA) {
            int i6 = i5 - iA;
            i = i6;
            if (i6 <= 0) {
                i = (cn[3] ^ ff) ^ ff;
            }
        } else {
            i2 = i5;
            i = (cn[3] ^ ff) ^ ff;
        }
        aAVar.a(C0075cu.au, i3, i4, (cn[30] ^ ff) ^ ff);
        aAVar.a(C0075cu.au, i3 + iA, i4, (cn[30] ^ ff) ^ ff);
        aAVar.b(this.bd, (cn[3] ^ ff) ^ ff, (cn[3] ^ ff) ^ ff, i2, iD, (cn[3] ^ ff) ^ ff, i3, i4, (cn[30] ^ ff) ^ ff);
        aAVar.b(this.bd, (cn[3] ^ ff) ^ ff, (cn[3] ^ ff) ^ ff, i, iD, (cn[3] ^ ff) ^ ff, i3 + iA, i4, (cn[30] ^ ff) ^ ff);
        if (this.bE) {
            this.fe += (cn[2] ^ ff) ^ ff;
            C0068cn.a(new C0069co(this.ab == ((cn[1] ^ ff) ^ ff) ? (cn[27] ^ ff) ^ ff : (cn[31] ^ ff) ^ ff, this.f205do + (this.fe * ((cn[55] ^ ff) ^ ff)), this.dq + ((cn[33] ^ ff) ^ ff), (cn[1] ^ ff) ^ ff, (cn[2] ^ ff) ^ ff, (cn[42] ^ ff) ^ ff));
            C0068cn.a(new C0069co(this.ab == ((cn[1] ^ ff) ^ ff) ? (cn[27] ^ ff) ^ ff : (cn[31] ^ ff) ^ ff, this.f205do - (this.fe * ((cn[55] ^ ff) ^ ff)), this.dq + ((cn[33] ^ ff) ^ ff), (cn[1] ^ ff) ^ ff, (cn[2] ^ ff) ^ ff, (cn[42] ^ ff) ^ ff));
            if (this.fe == ((cn[55] ^ ff) ^ ff)) {
                this.fe = (cn[3] ^ ff) ^ ff;
                this.bE = (cn[3] ^ ff) ^ ff;
            }
        }
    }

    @Override // nro.cO
    public final void cg() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    public final void cE() {
        int i;
        int i2;
        if (this.ab == ((cn[9] ^ ff) ^ ff)) {
            if (this.cS > ((cn[10] ^ ff) ^ ff)) {
                this.cS = (cn[10] ^ ff) ^ ff;
            }
            c(this.cp);
            if (C0073cs.ih % ((cn[6] ^ ff) ^ ff) == 0) {
                C0011ak.b((cn[43] ^ ff) ^ ff, this.f205do + (this.dO == ((cn[2] ^ ff) ^ ff) ? (cn[21] ^ ff) ^ ff : (cn[51] ^ ff) ^ ff), this.dq - ((cn[18] ^ ff) ^ ff), (cn[2] ^ ff) ^ ff);
            }
        }
        if (this.ab == 0) {
            if (this.cS == this.cp.length - ((cn[2] ^ ff) ^ ff)) {
                this.jL = (cn[1] ^ ff) ^ ff;
            }
            this.dO = this.f205do < this.d[(cn[3] ^ ff) ^ ff].gV ? (cn[2] ^ ff) ^ ff : (cn[42] ^ ff) ^ ff;
            c(this.cp);
            if (this.cS == ((cn[10] ^ ff) ^ ff)) {
                for (int i3 = (cn[3] ^ ff) ^ ff; i3 < this.d.length; i3++) {
                    int i4 = this.f205do;
                    if (this.dO == ((cn[2] ^ ff) ^ ff)) {
                        i = cn[52] ^ ff;
                        i2 = ff;
                    } else {
                        i = cn[53] ^ ff;
                        i2 = ff;
                    }
                    aG.a(i4 + (i ^ i2), this.dq - ((cn[36] ^ ff) ^ ff), (cn[2] ^ ff) ^ ff, this.e[i3], 0L, this.d[i3], (cn[32] ^ ff) ^ ff);
                }
            }
        }
        if (this.ab == ((cn[2] ^ ff) ^ ff)) {
            if (this.cS == (this.bj ? this.co.length - ((cn[2] ^ ff) ^ ff) : this.ck.length - ((cn[2] ^ ff) ^ ff))) {
                this.jL = (cn[1] ^ ff) ^ ff;
            }
            this.dO = this.f205do < this.d[(cn[3] ^ ff) ^ ff].gV ? (cn[2] ^ ff) ^ ff : (cn[42] ^ ff) ^ ff;
            c(this.bj ? this.co : this.ck);
            this.f205do += (this.d[(cn[3] ^ ff) ^ ff].gV - this.f205do) / ((cn[6] ^ ff) ^ ff);
            this.dq += (this.d[(cn[3] ^ ff) ^ ff].gq - this.dq) / ((cn[6] ^ ff) ^ ff);
            if (this.cS == ((cn[28] ^ ff) ^ ff)) {
                for (int i5 = (cn[3] ^ ff) ^ ff; i5 < this.d.length; i5++) {
                    this.d[i5].a(this.e[i5], 0L, (cn[3] ^ ff) ^ ff, (cn[3] ^ ff) ^ ff);
                    C0011ak.b((cn[54] ^ ff) ^ ff, this.d[i5].gV, this.d[i5].gq, (cn[2] ^ ff) ^ ff);
                }
            }
        }
        if (this.ab == ((cn[1] ^ ff) ^ ff)) {
            if (this.cS == (this.bj ? this.cl.length - ((cn[2] ^ ff) ^ ff) : this.cm.length - ((cn[2] ^ ff) ^ ff))) {
                this.jL = (cn[1] ^ ff) ^ ff;
            }
            this.dO = this.f205do < this.d[(cn[3] ^ ff) ^ ff].gV ? (cn[2] ^ ff) ^ ff : (cn[42] ^ ff) ^ ff;
            c(this.bj ? this.cl : this.cm);
            if (this.cS == ((cn[19] ^ ff) ^ ff)) {
                C0075cu.iK = (cn[12] ^ ff) ^ ff;
                this.bE = (cn[2] ^ ff) ^ ff;
                for (int i6 = (cn[3] ^ ff) ^ ff; i6 < this.d.length; i6++) {
                    this.d[i6].a(this.e[i6], 0L, (cn[3] ^ ff) ^ ff, (cn[3] ^ ff) ^ ff);
                }
            }
        }
    }

    @Override // nro.cO
    public final void cP() {
        ((cO) this).bt = 0L;
        ((cO) this).bt = 0L;
        this.jL = (cn[2] ^ ff) ^ ff;
        this.dJ = (cn[56] ^ ff) ^ ff;
        this.dM = -this.dO;
        this.dL = (cn[3] ^ ff) ^ ff;
    }

    @Override // nro.cO
    public final void cu() {
    }

    static {
        fd();
        J = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\u0014\u0000\u0004\u0016\u0000\u001f7\u0007\u0000F\u0015\u001c\b"));
        ff = cn[58];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void fc() {
        this.jL = (cn[6] ^ ff) ^ ff;
        this.ba = (cn[2] ^ ff) ^ ff;
    }

    @Override // nro.cO
    public final void cY() {
        if (this.hD != 0) {
            this.hD = (cn[3] ^ ff) ^ ff;
        }
    }

    @Override // nro.cO, nro.InterfaceC0078cx
    public final int s() {
        return (cn[57] ^ ff) ^ ff;
    }

    @Override // nro.cO, nro.InterfaceC0078cx
    public final void cj() {
        if (this.jL == ((cn[7] ^ ff) ^ ff)) {
            this.jL = (cn[1] ^ ff) ^ ff;
            int i = (cn[3] ^ ff) ^ ff;
            this.dL = i;
            this.dM = i;
            this.dJ = i;
        }
    }

    @Override // nro.cO
    public final void d(cO cOVar) {
        this.s = null;
        this.dJ = (cn[3] ^ ff) ^ ff;
        this.dM = (cn[3] ^ ff) ^ ff;
        this.jL = (cn[5] ^ ff) ^ ff;
        this.cS = (cn[3] ^ ff) ^ ff;
        this.dO = cOVar.f205do > this.f205do ? (cn[2] ^ ff) ^ ff : (cn[42] ^ ff) ^ ff;
        int i = cOVar.f205do;
        int i2 = cOVar.dq;
        if (C0007ag.j(i - this.f205do) >= (this.dI << ((cn[2] ^ ff) ^ ff)) || C0007ag.j(i2 - this.dq) >= (this.dN << ((cn[2] ^ ff) ^ ff))) {
            this.dL = (cn[2] ^ ff) ^ ff;
            return;
        }
        if (this.f205do < i) {
            this.f205do = i - this.dI;
        } else {
            this.f205do = i + this.dI;
        }
        this.dL = (cn[3] ^ ff) ^ ff;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    public final boolean q() {
        return ((this.df >= ((cn[47] ^ ff) ^ ff) && this.df <= ((cn[48] ^ ff) ^ ff)) || this.df == ((cn[49] ^ ff) ^ ff) || this.df == ((cn[50] ^ ff) ^ ff)) ? (cn[2] ^ ff) ^ ff : (cn[3] ^ ff) ^ ff;
    }

    @Override // nro.cO
    public final void d(C0059ce c0059ce) {
        this.s = c0059ce;
        this.dJ = (cn[3] ^ ff) ^ ff;
        this.dM = (cn[3] ^ ff) ^ ff;
        this.jL = (cn[5] ^ ff) ^ ff;
        this.cS = (cn[3] ^ ff) ^ ff;
        this.dO = c0059ce.gV > this.f205do ? (cn[2] ^ ff) ^ ff : (cn[42] ^ ff) ^ ff;
        int i = c0059ce.gV;
        int i2 = c0059ce.gq;
        if (C0007ag.j(i - this.f205do) >= (this.dI << ((cn[2] ^ ff) ^ ff)) || C0007ag.j(i2 - this.dq) >= (this.dN << ((cn[2] ^ ff) ^ ff))) {
            this.dL = (cn[2] ^ ff) ^ ff;
            return;
        }
        if (this.f205do < i) {
            this.f205do = i - this.dI;
        } else {
            this.f205do = i + this.dI;
        }
        this.dL = (cn[3] ^ ff) ^ ff;
    }

    private static void fd() {
        cn = new int[59];
        cn[0] = 127 ^ 27;
        cn[1] = "  ".length();
        cn[2] = " ".length();
        cn[3] = ((2 ^ 101) ^ (112 ^ 18)) & (((209 ^ 188) ^ (11 ^ 99)) ^ (-" ".length()));
        cn[4] = "   ".length() ^ (173 ^ 162);
        cn[5] = "   ".length();
        cn[6] = (((14 + 59) - 57) + 117) ^ (((47 + 83) - 63) + 62);
        cn[7] = (11 ^ 61) ^ (55 ^ 4);
        cn[8] = 70 ^ 64;
        cn[9] = (56 ^ 72) ^ (208 ^ 167);
        cn[10] = 28 ^ 20;
        cn[11] = 37 ^ 44;
        cn[12] = 167 ^ 173;
        cn[13] = 6 ^ 13;
        cn[14] = (10 ^ 44) ^ (58 ^ 13);
        cn[15] = (126 ^ 14) ^ (120 ^ 45);
        cn[16] = (121 ^ 125) ^ (43 ^ 9);
        cn[17] = (90 ^ 54) ^ (22 ^ 93);
        cn[18] = 110 ^ 70;
        cn[19] = (((162 + 38) - 29) + 36) ^ (((129 + 137) - 88) + 16);
        cn[20] = (86 ^ 115) ^ (181 ^ 158);
        cn[21] = 68 ^ 75;
        cn[22] = 117 ^ 101;
        cn[23] = (75 ^ 105) ^ ((118 ^ 74) & ((102 ^ 90) ^ (-1)));
        cn[24] = 144 ^ 179;
        cn[25] = 68 ^ 96;
        cn[26] = 53 ^ 34;
        cn[27] = 167 ^ 180;
        cn[28] = (62 ^ 82) ^ (106 ^ 20);
        cn[29] = 94 ^ 75;
        cn[30] = (204 ^ 150) ^ (245 ^ 187);
        cn[31] = (((156 + 147) - 271) + 137) ^ (((20 + 45) - (-90)) + 36);
        cn[32] = 165 ^ 189;
        cn[33] = (((21 + 117) - 76) + 69) ^ (((152 + 23) - 79) + 58);
        cn[34] = (((54 + 24) - (-36)) + 76) ^ (((120 + 54) - 15) + 5);
        cn[35] = (42 ^ 109) ^ (75 ^ 16);
        cn[36] = ((71 ^ 3) & ((255 ^ 187) ^ (-1))) ^ (145 ^ 143);
        cn[37] = (0 ^ 16) ^ (53 ^ 5);
        cn[38] = (200 ^ 147) ^ (25 ^ 89);
        cn[39] = 169 ^ 180;
        cn[40] = (((98 + 35) - 92) + 96) ^ (((69 + 134) - 82) + 29);
        cn[41] = (241 ^ 143) ^ (193 ^ 158);
        cn[42] = -" ".length();
        cn[43] = (241 ^ 141) ^ (186 ^ 128);
        cn[44] = 109 ^ 8;
        cn[45] = ((71 + 0) - (-79)) + 17;
        cn[46] = -((-15874) & 16373);
        cn[47] = (((104 + 92) - 87) + 55) ^ (((55 + 133) - 46) + 16);
        cn[48] = 99 ^ 34;
        cn[49] = (217 ^ 153) ^ "   ".length();
        cn[50] = 132 ^ 192;
        cn[51] = -((((133 + 151) - 146) + 14) ^ (((53 + 37) - 64) + 125));
        cn[52] = (63 ^ 93) ^ (233 ^ 166);
        cn[53] = -(177 ^ 156);
        cn[54] = (53 ^ 114) ^ (114 ^ 83);
        cn[55] = 60 ^ 14;
        cn[56] = -"   ".length();
        cn[57] = (((112 + 97) - 203) + 167) ^ (((65 + 59) - 1) + 22);
        cn[58] = (-((-18570) & 19197)) & (-265) & 574925819;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    public final void b(short s) {
        ((cO) this).f207bt = (cn[2] ^ ff) ^ ff;
        this.n = s;
    }

    @Override // nro.cO, nro.InterfaceC0078cx
    /* JADX INFO: renamed from: u */
    public final int mo200u() {
        return this.bj ? this.dq - ((cn[30] ^ ff) ^ ff) : this.dq - ((cn[57] ^ ff) ^ ff);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO, nro.InterfaceC0078cx
    public final boolean p() {
        return (this.jL == 0 || this.jL == ((cn[2] ^ ff) ^ ff)) ? (cn[2] ^ ff) ^ ff : (cn[3] ^ ff) ^ ff;
    }

    @Override // nro.cO
    public final void dj() {
    }

    @Override // nro.cO, nro.InterfaceC0078cx
    /* JADX INFO: renamed from: t */
    public final int mo203t() {
        return this.f205do;
    }

    @Override // nro.cO
    public final void c(int[] iArr) {
        this.cS += (cn[2] ^ ff) ^ ff;
        if (this.cS > iArr.length - ((cn[2] ^ ff) ^ ff)) {
            this.cS = (cn[3] ^ ff) ^ ff;
        }
        this.eL = iArr[this.cS];
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    /* JADX INFO: renamed from: s */
    public final boolean mo45s() {
        return (this.bB || this.aK > 0) ? (cn[2] ^ ff) ^ ff : (cn[3] ^ ff) ^ ff;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0030bc(int i, short s, short s2, int i2, long j, long j2, int i3) {
        int[] iArr = new int[(cn[4] ^ ff) ^ ff];
        iArr[(cn[3] ^ ff) ^ ff] = (cn[3] ^ ff) ^ ff;
        iArr[(cn[2] ^ ff) ^ ff] = (cn[3] ^ ff) ^ ff;
        iArr[(cn[1] ^ ff) ^ ff] = (cn[3] ^ ff) ^ ff;
        iArr[(cn[5] ^ ff) ^ ff] = (cn[3] ^ ff) ^ ff;
        iArr[(cn[6] ^ ff) ^ ff] = (cn[3] ^ ff) ^ ff;
        iArr[(cn[7] ^ ff) ^ ff] = (cn[3] ^ ff) ^ ff;
        iArr[(cn[8] ^ ff) ^ ff] = (cn[3] ^ ff) ^ ff;
        iArr[(cn[9] ^ ff) ^ ff] = (cn[3] ^ ff) ^ ff;
        iArr[(cn[10] ^ ff) ^ ff] = (cn[2] ^ ff) ^ ff;
        iArr[(cn[11] ^ ff) ^ ff] = (cn[2] ^ ff) ^ ff;
        iArr[(cn[12] ^ ff) ^ ff] = (cn[2] ^ ff) ^ ff;
        iArr[(cn[13] ^ ff) ^ ff] = (cn[2] ^ ff) ^ ff;
        this.ct = iArr;
        int[] iArr2 = new int[(cn[14] ^ ff) ^ ff];
        iArr2[(cn[3] ^ ff) ^ ff] = (cn[15] ^ ff) ^ ff;
        iArr2[(cn[2] ^ ff) ^ ff] = (cn[15] ^ ff) ^ ff;
        iArr2[(cn[1] ^ ff) ^ ff] = (cn[15] ^ ff) ^ ff;
        iArr2[(cn[5] ^ ff) ^ ff] = (cn[16] ^ ff) ^ ff;
        iArr2[(cn[6] ^ ff) ^ ff] = (cn[16] ^ ff) ^ ff;
        iArr2[(cn[7] ^ ff) ^ ff] = (cn[16] ^ ff) ^ ff;
        iArr2[(cn[8] ^ ff) ^ ff] = (cn[17] ^ ff) ^ ff;
        iArr2[(cn[9] ^ ff) ^ ff] = (cn[17] ^ ff) ^ ff;
        iArr2[(cn[10] ^ ff) ^ ff] = (cn[18] ^ ff) ^ ff;
        iArr2[(cn[11] ^ ff) ^ ff] = (cn[18] ^ ff) ^ ff;
        iArr2[(cn[12] ^ ff) ^ ff] = (cn[18] ^ ff) ^ ff;
        iArr2[(cn[13] ^ ff) ^ ff] = (cn[17] ^ ff) ^ ff;
        iArr2[(cn[4] ^ ff) ^ ff] = (cn[17] ^ ff) ^ ff;
        iArr2[(cn[19] ^ ff) ^ ff] = (cn[17] ^ ff) ^ ff;
        iArr2[(cn[20] ^ ff) ^ ff] = (cn[16] ^ ff) ^ ff;
        iArr2[(cn[21] ^ ff) ^ ff] = (cn[16] ^ ff) ^ ff;
        iArr2[(cn[22] ^ ff) ^ ff] = (cn[16] ^ ff) ^ ff;
        this.cs = iArr2;
        int[] iArr3 = new int[(cn[21] ^ ff) ^ ff];
        iArr3[(cn[3] ^ ff) ^ ff] = (cn[2] ^ ff) ^ ff;
        iArr3[(cn[2] ^ ff) ^ ff] = (cn[2] ^ ff) ^ ff;
        iArr3[(cn[1] ^ ff) ^ ff] = (cn[2] ^ ff) ^ ff;
        iArr3[(cn[5] ^ ff) ^ ff] = (cn[2] ^ ff) ^ ff;
        iArr3[(cn[6] ^ ff) ^ ff] = (cn[1] ^ ff) ^ ff;
        iArr3[(cn[7] ^ ff) ^ ff] = (cn[1] ^ ff) ^ ff;
        iArr3[(cn[8] ^ ff) ^ ff] = (cn[1] ^ ff) ^ ff;
        iArr3[(cn[9] ^ ff) ^ ff] = (cn[1] ^ ff) ^ ff;
        iArr3[(cn[10] ^ ff) ^ ff] = (cn[5] ^ ff) ^ ff;
        iArr3[(cn[11] ^ ff) ^ ff] = (cn[5] ^ ff) ^ ff;
        iArr3[(cn[12] ^ ff) ^ ff] = (cn[5] ^ ff) ^ ff;
        iArr3[(cn[13] ^ ff) ^ ff] = (cn[5] ^ ff) ^ ff;
        iArr3[(cn[4] ^ ff) ^ ff] = (cn[1] ^ ff) ^ ff;
        iArr3[(cn[19] ^ ff) ^ ff] = (cn[1] ^ ff) ^ ff;
        iArr3[(cn[20] ^ ff) ^ ff] = (cn[1] ^ ff) ^ ff;
        int[] iArr4 = new int[(cn[9] ^ ff) ^ ff];
        iArr4[(cn[3] ^ ff) ^ ff] = (cn[2] ^ ff) ^ ff;
        iArr4[(cn[2] ^ ff) ^ ff] = (cn[2] ^ ff) ^ ff;
        iArr4[(cn[1] ^ ff) ^ ff] = (cn[1] ^ ff) ^ ff;
        iArr4[(cn[5] ^ ff) ^ ff] = (cn[1] ^ ff) ^ ff;
        iArr4[(cn[6] ^ ff) ^ ff] = (cn[5] ^ ff) ^ ff;
        iArr4[(cn[7] ^ ff) ^ ff] = (cn[5] ^ ff) ^ ff;
        iArr4[(cn[8] ^ ff) ^ ff] = (cn[1] ^ ff) ^ ff;
        int[] iArr5 = new int[(cn[4] ^ ff) ^ ff];
        iArr5[(cn[3] ^ ff) ^ ff] = (cn[3] ^ ff) ^ ff;
        iArr5[(cn[2] ^ ff) ^ ff] = (cn[3] ^ ff) ^ ff;
        iArr5[(cn[1] ^ ff) ^ ff] = (cn[23] ^ ff) ^ ff;
        iArr5[(cn[5] ^ ff) ^ ff] = (cn[23] ^ ff) ^ ff;
        iArr5[(cn[6] ^ ff) ^ ff] = (cn[24] ^ ff) ^ ff;
        iArr5[(cn[7] ^ ff) ^ ff] = (cn[24] ^ ff) ^ ff;
        iArr5[(cn[8] ^ ff) ^ ff] = (cn[25] ^ ff) ^ ff;
        iArr5[(cn[9] ^ ff) ^ ff] = (cn[25] ^ ff) ^ ff;
        iArr5[(cn[10] ^ ff) ^ ff] = (cn[1] ^ ff) ^ ff;
        iArr5[(cn[11] ^ ff) ^ ff] = (cn[1] ^ ff) ^ ff;
        iArr5[(cn[12] ^ ff) ^ ff] = (cn[2] ^ ff) ^ ff;
        iArr5[(cn[13] ^ ff) ^ ff] = (cn[2] ^ ff) ^ ff;
        this.cp = iArr5;
        int[] iArr6 = new int[(cn[26] ^ ff) ^ ff];
        iArr6[(cn[3] ^ ff) ^ ff] = (cn[3] ^ ff) ^ ff;
        iArr6[(cn[2] ^ ff) ^ ff] = (cn[3] ^ ff) ^ ff;
        iArr6[(cn[1] ^ ff) ^ ff] = (cn[3] ^ ff) ^ ff;
        iArr6[(cn[5] ^ ff) ^ ff] = (cn[6] ^ ff) ^ ff;
        iArr6[(cn[6] ^ ff) ^ ff] = (cn[6] ^ ff) ^ ff;
        iArr6[(cn[7] ^ ff) ^ ff] = (cn[8] ^ ff) ^ ff;
        iArr6[(cn[8] ^ ff) ^ ff] = (cn[8] ^ ff) ^ ff;
        iArr6[(cn[9] ^ ff) ^ ff] = (cn[11] ^ ff) ^ ff;
        iArr6[(cn[10] ^ ff) ^ ff] = (cn[11] ^ ff) ^ ff;
        iArr6[(cn[11] ^ ff) ^ ff] = (cn[12] ^ ff) ^ ff;
        iArr6[(cn[12] ^ ff) ^ ff] = (cn[12] ^ ff) ^ ff;
        iArr6[(cn[13] ^ ff) ^ ff] = (cn[19] ^ ff) ^ ff;
        iArr6[(cn[4] ^ ff) ^ ff] = (cn[19] ^ ff) ^ ff;
        iArr6[(cn[19] ^ ff) ^ ff] = (cn[21] ^ ff) ^ ff;
        iArr6[(cn[20] ^ ff) ^ ff] = (cn[21] ^ ff) ^ ff;
        iArr6[(cn[21] ^ ff) ^ ff] = (cn[14] ^ ff) ^ ff;
        iArr6[(cn[22] ^ ff) ^ ff] = (cn[14] ^ ff) ^ ff;
        iArr6[(cn[14] ^ ff) ^ ff] = (cn[27] ^ ff) ^ ff;
        iArr6[(cn[28] ^ ff) ^ ff] = (cn[27] ^ ff) ^ ff;
        iArr6[(cn[27] ^ ff) ^ ff] = (cn[29] ^ ff) ^ ff;
        iArr6[(cn[30] ^ ff) ^ ff] = (cn[29] ^ ff) ^ ff;
        iArr6[(cn[29] ^ ff) ^ ff] = (cn[26] ^ ff) ^ ff;
        iArr6[(cn[31] ^ ff) ^ ff] = (cn[26] ^ ff) ^ ff;
        this.ck = iArr6;
        int[] iArr7 = new int[(cn[32] ^ ff) ^ ff];
        iArr7[(cn[3] ^ ff) ^ ff] = (cn[3] ^ ff) ^ ff;
        iArr7[(cn[2] ^ ff) ^ ff] = (cn[3] ^ ff) ^ ff;
        iArr7[(cn[1] ^ ff) ^ ff] = (cn[2] ^ ff) ^ ff;
        iArr7[(cn[5] ^ ff) ^ ff] = (cn[2] ^ ff) ^ ff;
        iArr7[(cn[6] ^ ff) ^ ff] = (cn[6] ^ ff) ^ ff;
        iArr7[(cn[7] ^ ff) ^ ff] = (cn[6] ^ ff) ^ ff;
        iArr7[(cn[8] ^ ff) ^ ff] = (cn[8] ^ ff) ^ ff;
        iArr7[(cn[9] ^ ff) ^ ff] = (cn[8] ^ ff) ^ ff;
        iArr7[(cn[10] ^ ff) ^ ff] = (cn[10] ^ ff) ^ ff;
        iArr7[(cn[11] ^ ff) ^ ff] = (cn[10] ^ ff) ^ ff;
        iArr7[(cn[12] ^ ff) ^ ff] = (cn[33] ^ ff) ^ ff;
        iArr7[(cn[13] ^ ff) ^ ff] = (cn[33] ^ ff) ^ ff;
        iArr7[(cn[4] ^ ff) ^ ff] = (cn[34] ^ ff) ^ ff;
        iArr7[(cn[19] ^ ff) ^ ff] = (cn[34] ^ ff) ^ ff;
        iArr7[(cn[20] ^ ff) ^ ff] = (cn[35] ^ ff) ^ ff;
        iArr7[(cn[21] ^ ff) ^ ff] = (cn[35] ^ ff) ^ ff;
        iArr7[(cn[22] ^ ff) ^ ff] = (cn[36] ^ ff) ^ ff;
        iArr7[(cn[14] ^ ff) ^ ff] = (cn[36] ^ ff) ^ ff;
        iArr7[(cn[28] ^ ff) ^ ff] = (cn[37] ^ ff) ^ ff;
        iArr7[(cn[27] ^ ff) ^ ff] = (cn[37] ^ ff) ^ ff;
        iArr7[(cn[30] ^ ff) ^ ff] = (cn[1] ^ ff) ^ ff;
        iArr7[(cn[29] ^ ff) ^ ff] = (cn[1] ^ ff) ^ ff;
        iArr7[(cn[31] ^ ff) ^ ff] = (cn[2] ^ ff) ^ ff;
        iArr7[(cn[26] ^ ff) ^ ff] = (cn[2] ^ ff) ^ ff;
        this.cm = iArr7;
        int[] iArr8 = new int[(cn[30] ^ ff) ^ ff];
        iArr8[(cn[3] ^ ff) ^ ff] = (cn[15] ^ ff) ^ ff;
        iArr8[(cn[2] ^ ff) ^ ff] = (cn[15] ^ ff) ^ ff;
        iArr8[(cn[1] ^ ff) ^ ff] = (cn[7] ^ ff) ^ ff;
        iArr8[(cn[5] ^ ff) ^ ff] = (cn[7] ^ ff) ^ ff;
        iArr8[(cn[6] ^ ff) ^ ff] = (cn[9] ^ ff) ^ ff;
        iArr8[(cn[7] ^ ff) ^ ff] = (cn[9] ^ ff) ^ ff;
        iArr8[(cn[8] ^ ff) ^ ff] = (cn[13] ^ ff) ^ ff;
        iArr8[(cn[9] ^ ff) ^ ff] = (cn[13] ^ ff) ^ ff;
        iArr8[(cn[10] ^ ff) ^ ff] = (cn[20] ^ ff) ^ ff;
        iArr8[(cn[11] ^ ff) ^ ff] = (cn[20] ^ ff) ^ ff;
        iArr8[(cn[12] ^ ff) ^ ff] = (cn[22] ^ ff) ^ ff;
        iArr8[(cn[13] ^ ff) ^ ff] = (cn[22] ^ ff) ^ ff;
        iArr8[(cn[4] ^ ff) ^ ff] = (cn[28] ^ ff) ^ ff;
        iArr8[(cn[19] ^ ff) ^ ff] = (cn[28] ^ ff) ^ ff;
        iArr8[(cn[20] ^ ff) ^ ff] = (cn[30] ^ ff) ^ ff;
        iArr8[(cn[21] ^ ff) ^ ff] = (cn[30] ^ ff) ^ ff;
        iArr8[(cn[22] ^ ff) ^ ff] = (cn[31] ^ ff) ^ ff;
        iArr8[(cn[14] ^ ff) ^ ff] = (cn[31] ^ ff) ^ ff;
        iArr8[(cn[28] ^ ff) ^ ff] = (cn[32] ^ ff) ^ ff;
        iArr8[(cn[27] ^ ff) ^ ff] = (cn[32] ^ ff) ^ ff;
        this.co = iArr8;
        int[] iArr9 = new int[(cn[29] ^ ff) ^ ff];
        iArr9[(cn[3] ^ ff) ^ ff] = (cn[15] ^ ff) ^ ff;
        iArr9[(cn[2] ^ ff) ^ ff] = (cn[15] ^ ff) ^ ff;
        iArr9[(cn[1] ^ ff) ^ ff] = (cn[15] ^ ff) ^ ff;
        iArr9[(cn[5] ^ ff) ^ ff] = (cn[16] ^ ff) ^ ff;
        iArr9[(cn[6] ^ ff) ^ ff] = (cn[16] ^ ff) ^ ff;
        iArr9[(cn[7] ^ ff) ^ ff] = (cn[7] ^ ff) ^ ff;
        iArr9[(cn[8] ^ ff) ^ ff] = (cn[7] ^ ff) ^ ff;
        iArr9[(cn[9] ^ ff) ^ ff] = (cn[9] ^ ff) ^ ff;
        iArr9[(cn[10] ^ ff) ^ ff] = (cn[9] ^ ff) ^ ff;
        iArr9[(cn[11] ^ ff) ^ ff] = (cn[13] ^ ff) ^ ff;
        iArr9[(cn[12] ^ ff) ^ ff] = (cn[13] ^ ff) ^ ff;
        iArr9[(cn[13] ^ ff) ^ ff] = (cn[38] ^ ff) ^ ff;
        iArr9[(cn[4] ^ ff) ^ ff] = (cn[38] ^ ff) ^ ff;
        iArr9[(cn[19] ^ ff) ^ ff] = (cn[39] ^ ff) ^ ff;
        iArr9[(cn[20] ^ ff) ^ ff] = (cn[39] ^ ff) ^ ff;
        iArr9[(cn[21] ^ ff) ^ ff] = (cn[40] ^ ff) ^ ff;
        iArr9[(cn[22] ^ ff) ^ ff] = (cn[40] ^ ff) ^ ff;
        iArr9[(cn[14] ^ ff) ^ ff] = (cn[41] ^ ff) ^ ff;
        iArr9[(cn[28] ^ ff) ^ ff] = (cn[41] ^ ff) ^ ff;
        iArr9[(cn[27] ^ ff) ^ ff] = (cn[16] ^ ff) ^ ff;
        iArr9[(cn[30] ^ ff) ^ ff] = (cn[16] ^ ff) ^ ff;
        this.cl = iArr9;
        int[] iArr10 = new int[(cn[10] ^ ff) ^ ff];
        iArr10[(cn[3] ^ ff) ^ ff] = (cn[10] ^ ff) ^ ff;
        iArr10[(cn[2] ^ ff) ^ ff] = (cn[10] ^ ff) ^ ff;
        iArr10[(cn[1] ^ ff) ^ ff] = (cn[11] ^ ff) ^ ff;
        iArr10[(cn[5] ^ ff) ^ ff] = (cn[11] ^ ff) ^ ff;
        iArr10[(cn[6] ^ ff) ^ ff] = (cn[12] ^ ff) ^ ff;
        iArr10[(cn[7] ^ ff) ^ ff] = (cn[12] ^ ff) ^ ff;
        iArr10[(cn[8] ^ ff) ^ ff] = (cn[4] ^ ff) ^ ff;
        iArr10[(cn[9] ^ ff) ^ ff] = (cn[4] ^ ff) ^ ff;
        this.cr = iArr10;
        int[] iArr11 = new int[(cn[32] ^ ff) ^ ff];
        iArr11[(cn[3] ^ ff) ^ ff] = (cn[3] ^ ff) ^ ff;
        iArr11[(cn[2] ^ ff) ^ ff] = (cn[3] ^ ff) ^ ff;
        iArr11[(cn[1] ^ ff) ^ ff] = (cn[2] ^ ff) ^ ff;
        iArr11[(cn[5] ^ ff) ^ ff] = (cn[2] ^ ff) ^ ff;
        iArr11[(cn[6] ^ ff) ^ ff] = (cn[6] ^ ff) ^ ff;
        iArr11[(cn[7] ^ ff) ^ ff] = (cn[6] ^ ff) ^ ff;
        iArr11[(cn[8] ^ ff) ^ ff] = (cn[8] ^ ff) ^ ff;
        iArr11[(cn[9] ^ ff) ^ ff] = (cn[8] ^ ff) ^ ff;
        iArr11[(cn[10] ^ ff) ^ ff] = (cn[10] ^ ff) ^ ff;
        iArr11[(cn[11] ^ ff) ^ ff] = (cn[10] ^ ff) ^ ff;
        iArr11[(cn[12] ^ ff) ^ ff] = (cn[33] ^ ff) ^ ff;
        iArr11[(cn[13] ^ ff) ^ ff] = (cn[33] ^ ff) ^ ff;
        iArr11[(cn[4] ^ ff) ^ ff] = (cn[34] ^ ff) ^ ff;
        iArr11[(cn[19] ^ ff) ^ ff] = (cn[34] ^ ff) ^ ff;
        iArr11[(cn[20] ^ ff) ^ ff] = (cn[35] ^ ff) ^ ff;
        iArr11[(cn[21] ^ ff) ^ ff] = (cn[35] ^ ff) ^ ff;
        iArr11[(cn[22] ^ ff) ^ ff] = (cn[36] ^ ff) ^ ff;
        iArr11[(cn[14] ^ ff) ^ ff] = (cn[36] ^ ff) ^ ff;
        iArr11[(cn[28] ^ ff) ^ ff] = (cn[37] ^ ff) ^ ff;
        iArr11[(cn[27] ^ ff) ^ ff] = (cn[37] ^ ff) ^ ff;
        iArr11[(cn[30] ^ ff) ^ ff] = (cn[1] ^ ff) ^ ff;
        iArr11[(cn[29] ^ ff) ^ ff] = (cn[1] ^ ff) ^ ff;
        iArr11[(cn[31] ^ ff) ^ ff] = (cn[2] ^ ff) ^ ff;
        iArr11[(cn[26] ^ ff) ^ ff] = (cn[2] ^ ff) ^ ff;
        this.cq = iArr11;
        byte[] bArr = new byte[(cn[1] ^ ff) ^ ff];
        bArr[(cn[3] ^ ff) ^ ff] = ((cn[42] ^ ff) ^ ff) == true ? 1 : 0;
        bArr[(cn[2] ^ ff) ^ ff] = ((cn[2] ^ ff) ^ ff) == true ? 1 : 0;
        int i4 = s + ((cn[30] ^ ff) ^ ff);
        this.f205do = i4;
        this.dS = i4;
        this.dq = s2;
        ((cO) this).dY = s2;
        this.bi = i;
        ((cO) this).bt = j;
        this.ae = j2;
        this.df = (cn[43] ^ ff) ^ ff;
        this.dB = (cn[0] ^ ff) ^ ff;
        m175if();
        if (i3 == 0) {
            c = null;
            c = new C0070cp();
            try {
                c.x(new StringBuffer().append(Y.b("G\r")).append(aA.bH).append(Y.b("G\u0010\b\u0001\r\u0006\u0006\u000b\t\u0001\u000fH")).append((cn[44] ^ ff) ^ ff).append(Y.b("G\u0011\u000f\u0013\t")).toString());
                c.K = bQ.c(Y.b("G\u0010\b\u0001\r\u0006\u0006\u000b\t\u0001\u000fHYUC@\u0001\u0018\tI\u0018\u000b\u0015"));
            } catch (Exception e) {
                C0014an.a().t(this.df);
            }
            this.dI = c.cu;
            this.dN = c.di;
        }
        if (i3 == ((cn[2] ^ ff) ^ ff)) {
            fe();
        }
        if (i3 == ((cn[1] ^ ff) ^ ff)) {
            fe();
            this.bj = (cn[2] ^ ff) ^ ff;
        }
        this.jL = (cn[1] ^ ff) ^ ff;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    public final void bZ() {
        if (n()) {
            byte b = C0023aw.U;
            this.cc = this.f205do;
            this.eK = (cn[3] ^ ff) ^ ff;
            if (this.cb > 0 && !C0023aw.a(this.cc, this.cb, (cn[1] ^ ff) ^ ff)) {
                if (C0023aw.f(this.cc / b, this.cb / b) == 0) {
                    this.bC = (cn[2] ^ ff) ^ ff;
                } else if (C0023aw.f(this.cc / b, this.cb / b) != 0 && !C0023aw.a(this.cc, this.cb, (cn[1] ^ ff) ^ ff)) {
                    this.cc = this.f205do;
                    this.cb = this.dq;
                    this.bC = (cn[3] ^ ff) ^ ff;
                }
                while (this.bC && this.eK < ((cn[12] ^ ff) ^ ff)) {
                    this.eK += (cn[2] ^ ff) ^ ff;
                    this.cb += (cn[32] ^ ff) ^ ff;
                    if (C0023aw.a(this.cc, this.cb, (cn[1] ^ ff) ^ ff)) {
                        if (this.cb % ((cn[32] ^ ff) ^ ff) == 0) {
                            break;
                        }
                        this.cb -= this.cb % ((cn[32] ^ ff) ^ ff);
                        break;
                    }
                }
            }
            switch (this.jL) {
                case 0:
                case 1:
                    c(this.bj ? this.cs : this.ct);
                    if (C0073cs.ih % ((cn[7] ^ ff) ^ ff) == 0) {
                        C0011ak.b((cn[45] ^ ff) ^ ff, C0007ag.e(this.f205do - ((cn[36] ^ ff) ^ ff), this.f205do + ((cn[36] ^ ff) ^ ff)), C0007ag.e(mo200u() + ((cn[30] ^ ff) ^ ff), mo200u() + ((cn[18] ^ ff) ^ ff)), (cn[2] ^ ff) ^ ff);
                    }
                    if (this.f205do != this.dS || this.dq != ((cO) this).dY) {
                        this.f205do += (this.dS - this.f205do) / ((cn[6] ^ ff) ^ ff);
                        this.dq += (((cO) this).dY - this.dq) / ((cn[6] ^ ff) ^ ff);
                    }
                    break;
                case 2:
                    c(this.bj ? this.cs : this.ct);
                    if (this.f205do != this.dS || this.dq != ((cO) this).dY) {
                        this.f205do += (this.dS - this.f205do) / ((cn[6] ^ ff) ^ ff);
                        this.dq += (((cO) this).dY - this.dq) / ((cn[6] ^ ff) ^ ff);
                    }
                    break;
                case 3:
                    cE();
                    break;
                case 4:
                    this.bg = (cn[3] ^ ff) ^ ff;
                    if (this.ba) {
                        this.fg += (cn[2] ^ ff) ^ ff;
                        this.dq -= this.fg;
                        c(this.cr);
                        if (this.dq <= ((cn[46] ^ ff) ^ ff)) {
                            this.ba = (cn[3] ^ ff) ^ ff;
                            this.bb = (cn[2] ^ ff) ^ ff;
                            this.fg = (cn[3] ^ ff) ^ ff;
                        }
                    }
                    if (this.bb) {
                        this.f205do = this.f186bC;
                        this.fg += (cn[1] ^ ff) ^ ff;
                        this.dq += this.fg;
                        c(this.cq);
                        if (this.dq > ((cO) this).dY) {
                            this.dq = ((cO) this).dY;
                            this.bb = (cn[3] ^ ff) ^ ff;
                            this.fg = (cn[3] ^ ff) ^ ff;
                            this.jL = (cn[1] ^ ff) ^ ff;
                            C0075cu.iK = (cn[12] ^ ff) ^ ff;
                            this.bE = (cn[2] ^ ff) ^ ff;
                        }
                    }
                    break;
                case 5:
                    this.bg = (cn[3] ^ ff) ^ ff;
                    break;
                case 6:
                    this.bg = (cn[3] ^ ff) ^ ff;
                    this.dJ += (cn[2] ^ ff) ^ ff;
                    this.dq += this.dJ;
                    if (this.dq >= ((cO) this).dY) {
                        this.dq = ((cO) this).dY;
                        this.dJ = (cn[3] ^ ff) ^ ff;
                        this.jL = (cn[7] ^ ff) ^ ff;
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    public final void Z() {
        ((cO) this).f207bt = (cn[3] ^ ff) ^ ff;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    public final boolean r() {
        if (this.f205do >= C0075cu.iR && this.f205do <= C0075cu.iR + C0075cu.bF && this.dq >= C0075cu.iW && this.dq <= C0075cu.iW + C0075cu.bD + ((cn[36] ^ ff) ^ ff) && this.jL != 0) {
            return (cn[2] ^ ff) ^ ff;
        }
        return (cn[3] ^ ff) ^ ff;
    }

    @Override // nro.cO
    public final void cv() {
    }

    public final void fe() {
        c = null;
        c = new C0070cp();
        try {
            c.x(new StringBuffer().append(Y.b("G\r")).append(aA.bH).append(Y.b("G\u0010\b\u0001\r\u0006\u0006\u000b\t\u0001\u000fH")).append((cn[0] ^ ff) ^ ff).append(Y.b("G\u0011\u000f\u0013\t")).toString());
            c.K = bQ.c(Y.b("G\u0010\b\u0001\r\u0006\u0006\u000b\t\u0001\u000fHYUB@\u0001\u0018\tI\u0018\u000b\u0015"));
        } catch (Exception e) {
            C0014an.a().t(this.df);
        }
        this.jL = (cn[1] ^ ff) ^ ff;
        this.dI = c.cu;
        this.dN = c.di;
    }

    @Override // nro.cO, nro.InterfaceC0078cx
    /* JADX INFO: renamed from: r */
    public final int mo44r() {
        return (cn[18] ^ ff) ^ ff;
    }

    @Override // nro.cO
    public final void bY() {
    }
}
