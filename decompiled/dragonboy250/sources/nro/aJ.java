package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/aJ.class */
public final class aJ extends C0059ce {
    public static final int eH;
    public int[] bN;
    public int eI;
    public int bu;
    public int[] bq;
    public int eJ;
    public int bV;
    public C0059ce[] b;
    public int bF;
    public static C0070cp a;
    public int cJ;
    public boolean bs;
    public C0059ce f;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public C0069co f48a;
    public int[][] k;
    public byte X;
    private static int[] bO;
    public int[] bv;
    public int bB = (bO[9] ^ eH) ^ eH;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static C0070cp f49b;
    public long[] c;
    public int[] aA;

    @Override // nro.C0059ce
    public final void C(aA aAVar) {
        if (this.X == ((bO[4] ^ eH) ^ eH)) {
            super.C(aAVar);
            return;
        }
        aa(aAVar);
        aAVar.g((bO[9] ^ eH) ^ eH, C0073cs.cF);
        c(this.k[this.X]);
        if (this.X == 0 || this.X == ((bO[3] ^ eH) ^ eH)) {
            f49b.c(aAVar, this.eJ, this.gV, this.gq + this.hO, ((C0059ce) this).f275bU == ((bO[3] ^ eH) ^ eH) ? (bO[9] ^ eH) ^ eH : (bO[3] ^ eH) ^ eH, (bO[2] ^ eH) ^ eH);
        } else {
            a.c(aAVar, this.eJ, this.gV, this.gq + this.hO, ((C0059ce) this).f275bU == ((bO[3] ^ eH) ^ eH) ? (bO[9] ^ eH) ^ eH : (bO[3] ^ eH) ^ eH, (bO[2] ^ eH) ^ eH);
        }
        aAVar.g((bO[9] ^ eH) ^ eH, -C0073cs.cF);
    }

    public final void a(byte b, short s, short s2, C0059ce[] c0059ceArr, long[] jArr) {
        this.X = b;
        this.cJ = s;
        this.bu = s2;
        this.bF = ((C0059ce) this).f275bU;
        ((C0059ce) this).f275bU = this.cJ > this.gV ? (bO[3] ^ eH) ^ eH : (bO[4] ^ eH) ^ eH;
        this.b = c0059ceArr;
        this.c = jArr;
    }

    public aJ() {
        int[] iArr = new int[(bO[10] ^ eH) ^ eH];
        iArr[(bO[9] ^ eH) ^ eH] = (bO[9] ^ eH) ^ eH;
        iArr[(bO[3] ^ eH) ^ eH] = (bO[9] ^ eH) ^ eH;
        iArr[(bO[2] ^ eH) ^ eH] = (bO[3] ^ eH) ^ eH;
        iArr[(bO[7] ^ eH) ^ eH] = (bO[3] ^ eH) ^ eH;
        iArr[(bO[11] ^ eH) ^ eH] = (bO[2] ^ eH) ^ eH;
        iArr[(bO[12] ^ eH) ^ eH] = (bO[2] ^ eH) ^ eH;
        iArr[(bO[13] ^ eH) ^ eH] = (bO[7] ^ eH) ^ eH;
        iArr[(bO[14] ^ eH) ^ eH] = (bO[7] ^ eH) ^ eH;
        iArr[(bO[15] ^ eH) ^ eH] = (bO[11] ^ eH) ^ eH;
        iArr[(bO[16] ^ eH) ^ eH] = (bO[11] ^ eH) ^ eH;
        iArr[(bO[17] ^ eH) ^ eH] = (bO[12] ^ eH) ^ eH;
        iArr[(bO[5] ^ eH) ^ eH] = (bO[12] ^ eH) ^ eH;
        iArr[(bO[18] ^ eH) ^ eH] = (bO[12] ^ eH) ^ eH;
        iArr[(bO[19] ^ eH) ^ eH] = (bO[12] ^ eH) ^ eH;
        iArr[(bO[20] ^ eH) ^ eH] = (bO[12] ^ eH) ^ eH;
        iArr[(bO[8] ^ eH) ^ eH] = (bO[12] ^ eH) ^ eH;
        iArr[(bO[21] ^ eH) ^ eH] = (bO[12] ^ eH) ^ eH;
        iArr[(bO[22] ^ eH) ^ eH] = (bO[12] ^ eH) ^ eH;
        iArr[(bO[23] ^ eH) ^ eH] = (bO[12] ^ eH) ^ eH;
        iArr[(bO[6] ^ eH) ^ eH] = (bO[12] ^ eH) ^ eH;
        iArr[(bO[1] ^ eH) ^ eH] = (bO[12] ^ eH) ^ eH;
        iArr[(bO[24] ^ eH) ^ eH] = (bO[12] ^ eH) ^ eH;
        iArr[(bO[25] ^ eH) ^ eH] = (bO[12] ^ eH) ^ eH;
        iArr[(bO[26] ^ eH) ^ eH] = (bO[12] ^ eH) ^ eH;
        iArr[(bO[27] ^ eH) ^ eH] = (bO[12] ^ eH) ^ eH;
        iArr[(bO[28] ^ eH) ^ eH] = (bO[12] ^ eH) ^ eH;
        iArr[(bO[29] ^ eH) ^ eH] = (bO[12] ^ eH) ^ eH;
        iArr[(bO[30] ^ eH) ^ eH] = (bO[12] ^ eH) ^ eH;
        iArr[(bO[31] ^ eH) ^ eH] = (bO[12] ^ eH) ^ eH;
        iArr[(bO[32] ^ eH) ^ eH] = (bO[12] ^ eH) ^ eH;
        this.bv = iArr;
        int[] iArr2 = new int[(bO[8] ^ eH) ^ eH];
        iArr2[(bO[9] ^ eH) ^ eH] = (bO[9] ^ eH) ^ eH;
        iArr2[(bO[3] ^ eH) ^ eH] = (bO[9] ^ eH) ^ eH;
        iArr2[(bO[2] ^ eH) ^ eH] = (bO[13] ^ eH) ^ eH;
        iArr2[(bO[7] ^ eH) ^ eH] = (bO[13] ^ eH) ^ eH;
        iArr2[(bO[11] ^ eH) ^ eH] = (bO[14] ^ eH) ^ eH;
        iArr2[(bO[12] ^ eH) ^ eH] = (bO[14] ^ eH) ^ eH;
        iArr2[(bO[13] ^ eH) ^ eH] = (bO[15] ^ eH) ^ eH;
        iArr2[(bO[14] ^ eH) ^ eH] = (bO[15] ^ eH) ^ eH;
        iArr2[(bO[15] ^ eH) ^ eH] = (bO[16] ^ eH) ^ eH;
        iArr2[(bO[16] ^ eH) ^ eH] = (bO[16] ^ eH) ^ eH;
        iArr2[(bO[17] ^ eH) ^ eH] = (bO[16] ^ eH) ^ eH;
        iArr2[(bO[5] ^ eH) ^ eH] = (bO[16] ^ eH) ^ eH;
        iArr2[(bO[18] ^ eH) ^ eH] = (bO[16] ^ eH) ^ eH;
        iArr2[(bO[19] ^ eH) ^ eH] = (bO[17] ^ eH) ^ eH;
        iArr2[(bO[20] ^ eH) ^ eH] = (bO[17] ^ eH) ^ eH;
        this.bq = iArr2;
        int[] iArr3 = new int[(bO[29] ^ eH) ^ eH];
        iArr3[(bO[9] ^ eH) ^ eH] = (bO[9] ^ eH) ^ eH;
        iArr3[(bO[3] ^ eH) ^ eH] = (bO[9] ^ eH) ^ eH;
        iArr3[(bO[2] ^ eH) ^ eH] = (bO[3] ^ eH) ^ eH;
        iArr3[(bO[7] ^ eH) ^ eH] = (bO[3] ^ eH) ^ eH;
        iArr3[(bO[11] ^ eH) ^ eH] = (bO[2] ^ eH) ^ eH;
        iArr3[(bO[12] ^ eH) ^ eH] = (bO[2] ^ eH) ^ eH;
        iArr3[(bO[13] ^ eH) ^ eH] = (bO[7] ^ eH) ^ eH;
        iArr3[(bO[14] ^ eH) ^ eH] = (bO[7] ^ eH) ^ eH;
        iArr3[(bO[15] ^ eH) ^ eH] = (bO[11] ^ eH) ^ eH;
        iArr3[(bO[16] ^ eH) ^ eH] = (bO[11] ^ eH) ^ eH;
        iArr3[(bO[17] ^ eH) ^ eH] = (bO[12] ^ eH) ^ eH;
        iArr3[(bO[5] ^ eH) ^ eH] = (bO[12] ^ eH) ^ eH;
        iArr3[(bO[18] ^ eH) ^ eH] = (bO[13] ^ eH) ^ eH;
        iArr3[(bO[19] ^ eH) ^ eH] = (bO[13] ^ eH) ^ eH;
        iArr3[(bO[20] ^ eH) ^ eH] = (bO[14] ^ eH) ^ eH;
        iArr3[(bO[8] ^ eH) ^ eH] = (bO[14] ^ eH) ^ eH;
        iArr3[(bO[21] ^ eH) ^ eH] = (bO[15] ^ eH) ^ eH;
        iArr3[(bO[22] ^ eH) ^ eH] = (bO[15] ^ eH) ^ eH;
        iArr3[(bO[23] ^ eH) ^ eH] = (bO[16] ^ eH) ^ eH;
        iArr3[(bO[6] ^ eH) ^ eH] = (bO[16] ^ eH) ^ eH;
        iArr3[(bO[1] ^ eH) ^ eH] = (bO[17] ^ eH) ^ eH;
        iArr3[(bO[24] ^ eH) ^ eH] = (bO[17] ^ eH) ^ eH;
        iArr3[(bO[25] ^ eH) ^ eH] = (bO[5] ^ eH) ^ eH;
        iArr3[(bO[26] ^ eH) ^ eH] = (bO[5] ^ eH) ^ eH;
        iArr3[(bO[27] ^ eH) ^ eH] = (bO[18] ^ eH) ^ eH;
        iArr3[(bO[28] ^ eH) ^ eH] = (bO[18] ^ eH) ^ eH;
        this.bN = iArr3;
        int[] iArr4 = new int[(bO[15] ^ eH) ^ eH];
        iArr4[(bO[9] ^ eH) ^ eH] = (bO[19] ^ eH) ^ eH;
        iArr4[(bO[3] ^ eH) ^ eH] = (bO[19] ^ eH) ^ eH;
        iArr4[(bO[2] ^ eH) ^ eH] = (bO[20] ^ eH) ^ eH;
        iArr4[(bO[7] ^ eH) ^ eH] = (bO[20] ^ eH) ^ eH;
        iArr4[(bO[11] ^ eH) ^ eH] = (bO[8] ^ eH) ^ eH;
        iArr4[(bO[12] ^ eH) ^ eH] = (bO[8] ^ eH) ^ eH;
        iArr4[(bO[13] ^ eH) ^ eH] = (bO[21] ^ eH) ^ eH;
        iArr4[(bO[14] ^ eH) ^ eH] = (bO[21] ^ eH) ^ eH;
        this.aA = iArr4;
        int[][] iArr5 = new int[(bO[11] ^ eH) ^ eH][];
        iArr5[(bO[9] ^ eH) ^ eH] = this.bv;
        iArr5[(bO[3] ^ eH) ^ eH] = this.bq;
        iArr5[(bO[2] ^ eH) ^ eH] = this.bN;
        iArr5[(bO[7] ^ eH) ^ eH] = this.aA;
        this.k = iArr5;
        this.X = ((bO[4] ^ eH) ^ eH) == true ? (byte) 1 : (byte) 0;
        f49b = null;
        f49b = new C0070cp();
        try {
            f49b.x(new StringBuffer().append(Y.b("G\r")).append(aA.bH).append(Y.b("G\u0010\b\u0001\r\u0006\u0006\u000b\t\u0001\u000fH")).append((bO[33] ^ eH) ^ eH).append(Y.b("G\u0011\u000f\u0013\t")).toString());
            f49b.K = bQ.c(Y.b("G\u0010\b\u0001\r\u0006\u0006\u000b\t\u0001\u000fHYU@@\u0001\u0018\tI\u0018\u000b\u0015"));
        } catch (Exception e) {
        }
        a = null;
        a = new C0070cp();
        try {
            a.x(new StringBuffer().append(Y.b("G\r")).append(aA.bH).append(Y.b("G\u0010\b\u0001\r\u0006\u0006\u000b\t\u0001\u000fH")).append((bO[34] ^ eH) ^ eH).append(Y.b("G\u0011\u000f\u0013\t")).toString());
            a.K = bQ.c(Y.b("G\u0010\b\u0001\r\u0006\u0006\u000b\t\u0001\u000fHYUA@\u0001\u0018\tI\u0018\u000b\u0015"));
        } catch (Exception e2) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.C0059ce
    public final void c(int[] iArr) {
        if (this.X == 0) {
            if (this.bB == ((bO[5] ^ eH) ^ eH)) {
                this.bs = (bO[3] ^ eH) ^ eH;
                C0068cn.a(new C0069co((bO[6] ^ eH) ^ eH, this.gV, this.gq + ((bO[1] ^ eH) ^ eH), (bO[2] ^ eH) ^ eH, (bO[3] ^ eH) ^ eH, (bO[4] ^ eH) ^ eH));
            }
            if (this.bB >= iArr.length - ((bO[3] ^ eH) ^ eH)) {
                this.X = ((bO[2] ^ eH) ^ eH) == true ? (byte) 1 : (byte) 0;
                return;
            }
        }
        if (this.X == ((bO[3] ^ eH) ^ eH) && this.bB == iArr.length - ((bO[3] ^ eH) ^ eH)) {
            this.X = ((bO[7] ^ eH) ^ eH) == true ? (byte) 1 : (byte) 0;
            this.gq -= (bO[8] ^ eH) ^ eH;
        } else {
            this.bB += (bO[3] ^ eH) ^ eH;
            if (this.bB > iArr.length - ((bO[3] ^ eH) ^ eH)) {
                this.bB = (bO[9] ^ eH) ^ eH;
            }
            this.eJ = iArr[this.bB];
        }
    }

    private static void eA() {
        bO = new int[37];
        bO[0] = 202 ^ 163;
        bO[1] = (((84 + 101) - 105) + 66) ^ (((109 + 74) - 65) + 16);
        bO[2] = "  ".length();
        bO[3] = " ".length();
        bO[4] = -" ".length();
        bO[5] = (((139 + 22) - 122) + 122) ^ (((167 + 26) - 34) + 11);
        bO[6] = 147 ^ 128;
        bO[7] = "   ".length();
        bO[8] = 97 ^ 110;
        bO[9] = ((226 ^ 166) ^ (171 ^ 184)) & (((132 ^ 194) ^ (179 ^ 162)) ^ (-" ".length()));
        bO[10] = (159 ^ 129) ^ ((85 ^ 24) & ((47 ^ 98) ^ (-1)));
        bO[11] = (((67 + 165) - 169) + 106) ^ (((86 + 66) - 146) + 167);
        bO[12] = (((166 + 15) - 110) + 108) ^ (((101 + 127) - 88) + 42);
        bO[13] = 119 ^ 113;
        bO[14] = (65 ^ 1) ^ (108 ^ 43);
        bO[15] = 11 ^ 3;
        bO[16] = (5 ^ 103) ^ (51 ^ 88);
        bO[17] = (((30 + 136) - 65) + 72) ^ (((85 + 81) - 10) + 11);
        bO[18] = 168 ^ 164;
        bO[19] = (((163 + 201) - 223) + 65) ^ (((175 + 5) - 99) + 114);
        bO[20] = 49 ^ 63;
        bO[21] = (6 ^ 3) ^ (144 ^ 133);
        bO[22] = (((106 + 48) - 50) + 25) ^ (((129 + 108) - 103) + 10);
        bO[23] = (((44 + 102) - 88) + 86) ^ (((33 + 91) - 66) + 72);
        bO[24] = (63 ^ 13) ^ (185 ^ 158);
        bO[25] = 121 ^ 111;
        bO[26] = 96 ^ 119;
        bO[27] = 117 ^ 109;
        bO[28] = (((106 + 205) - 181) + 90) ^ (((67 + 65) - (-27)) + 38);
        bO[29] = (90 ^ 14) ^ (198 ^ 136);
        bO[30] = (45 ^ 12) ^ (106 ^ 80);
        bO[31] = (((111 + 139) - 117) + 39) ^ (((102 + 153) - 145) + 66);
        bO[32] = 86 ^ 75;
        bO[33] = 29 ^ 123;
        bO[34] = 18 ^ 117;
        bO[35] = -(143 ^ 145);
        bO[36] = (-590) & 574925517;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.C0059ce
    public final void Z() {
        if (this.f != null) {
            if (this.f48a.bD >= ((bO[10] ^ eH) ^ eH)) {
                this.f48a.cu += (this.gV - this.f48a.cu) / ((bO[11] ^ eH) ^ eH);
                this.f48a.di += (this.gq - this.f48a.di) / ((bO[11] ^ eH) ^ eH);
                this.f.gV = this.f48a.cu;
                this.f.gq = this.f48a.di;
                this.f.bQ = (bO[3] ^ eH) ^ eH;
            } else {
                this.f48a.dn = this.f48a.cu > this.f.gV ? (bO[3] ^ eH) ^ eH : (bO[9] ^ eH) ^ eH;
                this.f48a.cu += (this.f.gV - this.f48a.cu) / ((bO[7] ^ eH) ^ eH);
                this.f48a.di += (this.f.gq - this.f48a.di) / ((bO[7] ^ eH) ^ eH);
            }
        }
        if (this.X == ((bO[4] ^ eH) ^ eH)) {
            super.Z();
            return;
        }
        if (this.X == 0 && this.bs && C0073cs.ih % ((bO[2] ^ eH) ^ eH) == 0) {
            this.bV += this.cJ > this.gV ? (bO[10] ^ eH) ^ eH : (bO[35] ^ eH) ^ eH;
            C0069co c0069co = new C0069co((bO[34] ^ eH) ^ eH, this.gV + this.bV, this.gq + ((bO[1] ^ eH) ^ eH), (bO[2] ^ eH) ^ eH, (bO[3] ^ eH) ^ eH, (bO[4] ^ eH) ^ eH);
            c0069co.dn = this.cJ > this.gV ? (bO[9] ^ eH) ^ eH : (bO[3] ^ eH) ^ eH;
            C0068cn.a(c0069co);
            if ((((C0059ce) this).f275bU == ((bO[3] ^ eH) ^ eH) && this.gV + this.bV >= this.cJ) || (((C0059ce) this).f275bU == ((bO[4] ^ eH) ^ eH) && this.gV + this.bV <= this.cJ)) {
                this.bs = (bO[9] ^ eH) ^ eH;
                this.X = ((bO[4] ^ eH) ^ eH) == true ? (byte) 1 : (byte) 0;
                this.bV = (bO[9] ^ eH) ^ eH;
                this.bB = (bO[9] ^ eH) ^ eH;
                ((C0059ce) this).f275bU = this.bF;
                for (int i = (bO[9] ^ eH) ^ eH; i < this.b.length; i++) {
                    this.b[i].a(this.c[i], 0L, (bO[9] ^ eH) ^ eH, (bO[9] ^ eH) ^ eH);
                }
            }
        }
        if (this.X == ((bO[7] ^ eH) ^ eH)) {
            this.cJ = this.b[this.eI].gV;
            this.bu = this.b[this.eI].gq;
            this.gV += (this.cJ - this.gV) / ((bO[7] ^ eH) ^ eH);
            this.gq += (this.bu - this.gq) / ((bO[7] ^ eH) ^ eH);
            if (C0073cs.ih % ((bO[12] ^ eH) ^ eH) == 0) {
                C0068cn.a(new C0069co((bO[6] ^ eH) ^ eH, this.gV, this.gq, (bO[2] ^ eH) ^ eH, (bO[3] ^ eH) ^ eH, (bO[4] ^ eH) ^ eH));
            }
            if (C0007ag.j(this.gV - this.cJ) > ((bO[1] ^ eH) ^ eH) || C0007ag.j(this.gq - this.bu) > ((bO[1] ^ eH) ^ eH)) {
                return;
            }
            this.gV = this.cJ;
            this.gq = this.bu;
            this.b[this.eI].a(this.c[this.eI], 0L, (bO[9] ^ eH) ^ eH, (bO[9] ^ eH) ^ eH);
            this.eI += (bO[3] ^ eH) ^ eH;
            if (this.eI == this.b.length) {
                this.X = ((bO[4] ^ eH) ^ eH) == true ? (byte) 1 : (byte) 0;
                this.eI = (bO[9] ^ eH) ^ eH;
            }
        }
    }

    static {
        eA();
        eH = bO[36];
    }

    public final void W(int i) {
        this.f48a = new C0069co((bO[0] ^ eH) ^ eH, this.gV, this.gq + ((bO[1] ^ eH) ^ eH), (bO[2] ^ eH) ^ eH, (bO[3] ^ eH) ^ eH, (bO[4] ^ eH) ^ eH);
        C0068cn.a(this.f48a);
        if (i == C0059ce.m206c().hf) {
            this.f = C0059ce.m206c();
        } else {
            this.f = C0075cu.a(i);
        }
    }
}
