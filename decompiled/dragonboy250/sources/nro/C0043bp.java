package nro;

import javax.microedition.lcdui.Image;

/* JADX INFO: renamed from: nro.bp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bp.class */
public final class C0043bp extends cO implements InterfaceC0078cx {
    public byte ad;
    public int[] bQ;
    public int fk;
    public long[] g;
    public C0059ce[] f;
    public boolean aQ = (cH[0] ^ fv) ^ fv;
    public static C0070cp c;
    public int cc;
    public static Image J;
    public static final int fv;
    public int bC;

    /* JADX INFO: renamed from: bC, reason: collision with other field name */
    public boolean f188bC;
    public int fg;
    public int[] ct;
    public boolean bH;
    private static int[] cH;
    public int[] cp;
    public int eL;
    public int[] cs;

    /* JADX INFO: renamed from: bH, reason: collision with other field name */
    public int f189bH;
    public int eK;
    public int cb;
    public int[] ck;
    public boolean ba;
    public int cS;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    public final void cE() {
        int i;
        int i2;
        if (this.ad == 0) {
            if (this.cS == this.ct.length - ((cH[0] ^ fv) ^ fv)) {
                this.jL = (cH[3] ^ fv) ^ fv;
            }
            this.dO = this.f205do < this.f[(cH[1] ^ fv) ^ fv].gV ? (cH[0] ^ fv) ^ fv : (cH[30] ^ fv) ^ fv;
            c(this.ct);
            this.f205do += (this.f[(cH[1] ^ fv) ^ fv].gV - this.f205do) / ((cH[5] ^ fv) ^ fv);
            this.dq += (this.f[(cH[1] ^ fv) ^ fv].gq - this.dq) / ((cH[5] ^ fv) ^ fv);
            this.bC = this.f205do;
            if (this.cS == ((cH[9] ^ fv) ^ fv)) {
                for (int i3 = (cH[1] ^ fv) ^ fv; i3 < this.f.length; i3++) {
                    this.f[i3].a(this.g[i3], 0L, (cH[1] ^ fv) ^ fv, (cH[1] ^ fv) ^ fv);
                    C0011ak.b((cH[41] ^ fv) ^ fv, this.f[i3].gV, this.f[i3].gq, (cH[0] ^ fv) ^ fv);
                }
            }
        }
        if (this.ad == ((cH[0] ^ fv) ^ fv)) {
            if (this.cS == this.cs.length - ((cH[0] ^ fv) ^ fv)) {
                this.jL = (cH[3] ^ fv) ^ fv;
            }
            this.dO = this.f205do < this.f[(cH[1] ^ fv) ^ fv].gV ? (cH[0] ^ fv) ^ fv : (cH[30] ^ fv) ^ fv;
            c(this.cs);
            if (this.cS == ((cH[9] ^ fv) ^ fv)) {
                for (int i4 = (cH[1] ^ fv) ^ fv; i4 < this.f.length; i4++) {
                    int i5 = this.f205do;
                    if (this.dO == ((cH[0] ^ fv) ^ fv)) {
                        i = cH[42] ^ fv;
                        i2 = fv;
                    } else {
                        i = cH[43] ^ fv;
                        i2 = fv;
                    }
                    aG.a(i5 + (i ^ i2), this.dq - ((cH[17] ^ fv) ^ fv), (cH[0] ^ fv) ^ fv, this.g[i4], 0L, this.f[i4], (cH[16] ^ fv) ^ fv);
                }
            }
        }
        if (this.ad == ((cH[3] ^ fv) ^ fv)) {
            if (this.cS == this.cp.length - ((cH[0] ^ fv) ^ fv)) {
                this.jL = (cH[3] ^ fv) ^ fv;
            }
            this.dO = this.f205do < this.f[(cH[1] ^ fv) ^ fv].gV ? (cH[0] ^ fv) ^ fv : (cH[30] ^ fv) ^ fv;
            c(this.cp);
            this.f205do += (this.f[(cH[1] ^ fv) ^ fv].gV - this.f205do) / ((cH[5] ^ fv) ^ fv);
            this.bC = this.f205do;
            this.f189bH = this.dq;
            if (this.cS == ((cH[2] ^ fv) ^ fv)) {
                for (int i6 = (cH[1] ^ fv) ^ fv; i6 < this.f.length; i6++) {
                    this.f[i6].a(this.g[i6], 0L, (cH[1] ^ fv) ^ fv, (cH[1] ^ fv) ^ fv);
                    C0011ak.b((cH[41] ^ fv) ^ fv, this.f[i6].gV, this.f[i6].gq, (cH[0] ^ fv) ^ fv);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    public final boolean r() {
        if (this.f205do >= C0075cu.iR && this.f205do <= C0075cu.iR + C0075cu.bF && this.dq >= C0075cu.iW && this.dq <= C0075cu.iW + C0075cu.bD + ((cH[21] ^ fv) ^ fv) && this.jL != 0) {
            return (cH[0] ^ fv) ^ fv;
        }
        return (cH[1] ^ fv) ^ fv;
    }

    @Override // nro.cO
    public final void d(C0059ce c0059ce) {
        this.s = c0059ce;
        this.dJ = (cH[1] ^ fv) ^ fv;
        this.dM = (cH[1] ^ fv) ^ fv;
        this.jL = (cH[4] ^ fv) ^ fv;
        this.cS = (cH[1] ^ fv) ^ fv;
        this.dO = c0059ce.gV > this.f205do ? (cH[0] ^ fv) ^ fv : (cH[30] ^ fv) ^ fv;
        int i = c0059ce.gV;
        int i2 = c0059ce.gq;
        if (C0007ag.j(i - this.f205do) >= (this.dI << ((cH[0] ^ fv) ^ fv)) || C0007ag.j(i2 - this.dq) >= (this.dN << ((cH[0] ^ fv) ^ fv))) {
            this.dL = (cH[0] ^ fv) ^ fv;
            return;
        }
        if (this.f205do < i) {
            this.f205do = i - this.dI;
        } else {
            this.f205do = i + this.dI;
        }
        this.dL = (cH[1] ^ fv) ^ fv;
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
                C0020at.b(aAVar, this.n, ((cO) this).bQ, this.cn, this.dO == ((cH[0] ^ fv) ^ fv) ? (cH[1] ^ fv) ^ fv : (cH[3] ^ fv) ^ fv, (cH[44] ^ fv) ^ fv);
                return;
            } else {
                c.c(aAVar, this.eL, ((cO) this).bQ, this.cn, this.dO == ((cH[0] ^ fv) ^ fv) ? (cH[1] ^ fv) ^ fv : (cH[0] ^ fv) ^ fv, (cH[3] ^ fv) ^ fv);
                return;
            }
        }
        if (this.aQ && this.jL != 0) {
            aAVar.a(J, this.cc, ((cO) this).dY, (cH[4] ^ fv) ^ fv);
            aAVar.e(C0075cu.iR, C0075cu.iW - C0073cs.cF, C0075cu.bF, C0075cu.bD + (((cH[3] ^ fv) ^ fv) * C0073cs.cF));
        }
        aAVar.g((cH[1] ^ fv) ^ fv, C0073cs.cF);
        if (((cO) this).f207bt) {
            C0020at.b(aAVar, this.n, this.f205do, this.dq - ((cH[10] ^ fv) ^ fv), this.dO == ((cH[0] ^ fv) ^ fv) ? (cH[1] ^ fv) ^ fv : (cH[3] ^ fv) ^ fv, (cH[44] ^ fv) ^ fv);
        } else {
            c.c(aAVar, this.eL, this.f205do, this.dq, this.dO == ((cH[0] ^ fv) ^ fv) ? (cH[1] ^ fv) ^ fv : (cH[0] ^ fv) ^ fv, (cH[3] ^ fv) ^ fv);
        }
        aAVar.g((cH[1] ^ fv) ^ fv, -C0073cs.cF);
        int iA = aA.a(this.bd);
        int iD = aA.d(this.bd);
        int i2 = iA;
        int i3 = this.f205do - iA;
        int i4 = (this.dq - this.dN) - ((cH[6] ^ fv) ^ fv);
        int i5 = ((iA << ((cH[0] ^ fv) ^ fv)) * this.dv) / ((cH[32] ^ fv) ^ fv);
        if (i5 > iA) {
            int i6 = i5 - iA;
            i = i6;
            if (i6 <= 0) {
                i = (cH[1] ^ fv) ^ fv;
            }
        } else {
            i2 = i5;
            i = (cH[1] ^ fv) ^ fv;
        }
        aAVar.a(C0075cu.au, i3, i4, (cH[26] ^ fv) ^ fv);
        aAVar.a(C0075cu.au, i3 + iA, i4, (cH[26] ^ fv) ^ fv);
        aAVar.b(this.bd, (cH[1] ^ fv) ^ fv, (cH[1] ^ fv) ^ fv, i2, iD, (cH[1] ^ fv) ^ fv, i3, i4, (cH[26] ^ fv) ^ fv);
        aAVar.b(this.bd, (cH[1] ^ fv) ^ fv, (cH[1] ^ fv) ^ fv, i, iD, (cH[1] ^ fv) ^ fv, i3 + iA, i4, (cH[26] ^ fv) ^ fv);
        if (this.bH) {
            this.fg += (cH[0] ^ fv) ^ fv;
            C0068cn.a(new C0069co(this.ad == ((cH[3] ^ fv) ^ fv) ? (cH[25] ^ fv) ^ fv : (cH[28] ^ fv) ^ fv, this.f205do + (this.fg * ((cH[35] ^ fv) ^ fv)), this.dq + ((cH[17] ^ fv) ^ fv), (cH[3] ^ fv) ^ fv, (cH[0] ^ fv) ^ fv, (cH[30] ^ fv) ^ fv));
            C0068cn.a(new C0069co(this.ad == ((cH[3] ^ fv) ^ fv) ? (cH[25] ^ fv) ^ fv : (cH[28] ^ fv) ^ fv, this.f205do - (this.fg * ((cH[35] ^ fv) ^ fv)), this.dq + ((cH[17] ^ fv) ^ fv), (cH[3] ^ fv) ^ fv, (cH[0] ^ fv) ^ fv, (cH[30] ^ fv) ^ fv));
            if (this.fg == ((cH[35] ^ fv) ^ fv)) {
                this.fg = (cH[1] ^ fv) ^ fv;
                this.bH = (cH[1] ^ fv) ^ fv;
            }
        }
    }

    static {
        fu();
        J = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\u0014\u0000\u0004\u0016\u0000\u001f7\u0007\u0000F\u0015\u001c\b"));
        bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u001f\u0000\n=>I\u0018\u000b\u0015"));
        fv = cH[46];
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    public final boolean n() {
        return this.jL != 0 ? (cH[0] ^ fv) ^ fv : (cH[1] ^ fv) ^ fv;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0043bp(int i, short s, short s2, int i2, long j, long j2) {
        int[] iArr = new int[(cH[2] ^ fv) ^ fv];
        iArr[(cH[1] ^ fv) ^ fv] = (cH[1] ^ fv) ^ fv;
        iArr[(cH[0] ^ fv) ^ fv] = (cH[1] ^ fv) ^ fv;
        iArr[(cH[3] ^ fv) ^ fv] = (cH[1] ^ fv) ^ fv;
        iArr[(cH[4] ^ fv) ^ fv] = (cH[1] ^ fv) ^ fv;
        iArr[(cH[5] ^ fv) ^ fv] = (cH[1] ^ fv) ^ fv;
        iArr[(cH[6] ^ fv) ^ fv] = (cH[1] ^ fv) ^ fv;
        iArr[(cH[7] ^ fv) ^ fv] = (cH[0] ^ fv) ^ fv;
        iArr[(cH[8] ^ fv) ^ fv] = (cH[0] ^ fv) ^ fv;
        iArr[(cH[9] ^ fv) ^ fv] = (cH[0] ^ fv) ^ fv;
        iArr[(cH[10] ^ fv) ^ fv] = (cH[0] ^ fv) ^ fv;
        iArr[(cH[11] ^ fv) ^ fv] = (cH[0] ^ fv) ^ fv;
        iArr[(cH[12] ^ fv) ^ fv] = (cH[0] ^ fv) ^ fv;
        this.bQ = iArr;
        int[] iArr2 = new int[(cH[13] ^ fv) ^ fv];
        iArr2[(cH[1] ^ fv) ^ fv] = (cH[0] ^ fv) ^ fv;
        iArr2[(cH[0] ^ fv) ^ fv] = (cH[0] ^ fv) ^ fv;
        iArr2[(cH[3] ^ fv) ^ fv] = (cH[0] ^ fv) ^ fv;
        iArr2[(cH[4] ^ fv) ^ fv] = (cH[0] ^ fv) ^ fv;
        iArr2[(cH[5] ^ fv) ^ fv] = (cH[3] ^ fv) ^ fv;
        iArr2[(cH[6] ^ fv) ^ fv] = (cH[3] ^ fv) ^ fv;
        iArr2[(cH[7] ^ fv) ^ fv] = (cH[3] ^ fv) ^ fv;
        iArr2[(cH[8] ^ fv) ^ fv] = (cH[3] ^ fv) ^ fv;
        iArr2[(cH[9] ^ fv) ^ fv] = (cH[4] ^ fv) ^ fv;
        iArr2[(cH[10] ^ fv) ^ fv] = (cH[4] ^ fv) ^ fv;
        iArr2[(cH[11] ^ fv) ^ fv] = (cH[4] ^ fv) ^ fv;
        iArr2[(cH[12] ^ fv) ^ fv] = (cH[4] ^ fv) ^ fv;
        iArr2[(cH[2] ^ fv) ^ fv] = (cH[3] ^ fv) ^ fv;
        iArr2[(cH[14] ^ fv) ^ fv] = (cH[3] ^ fv) ^ fv;
        iArr2[(cH[15] ^ fv) ^ fv] = (cH[3] ^ fv) ^ fv;
        int[] iArr3 = new int[(cH[8] ^ fv) ^ fv];
        iArr3[(cH[1] ^ fv) ^ fv] = (cH[0] ^ fv) ^ fv;
        iArr3[(cH[0] ^ fv) ^ fv] = (cH[0] ^ fv) ^ fv;
        iArr3[(cH[3] ^ fv) ^ fv] = (cH[3] ^ fv) ^ fv;
        iArr3[(cH[4] ^ fv) ^ fv] = (cH[3] ^ fv) ^ fv;
        iArr3[(cH[5] ^ fv) ^ fv] = (cH[4] ^ fv) ^ fv;
        iArr3[(cH[6] ^ fv) ^ fv] = (cH[4] ^ fv) ^ fv;
        iArr3[(cH[7] ^ fv) ^ fv] = (cH[3] ^ fv) ^ fv;
        int[] iArr4 = new int[(cH[2] ^ fv) ^ fv];
        iArr4[(cH[1] ^ fv) ^ fv] = (cH[1] ^ fv) ^ fv;
        iArr4[(cH[0] ^ fv) ^ fv] = (cH[1] ^ fv) ^ fv;
        iArr4[(cH[3] ^ fv) ^ fv] = (cH[1] ^ fv) ^ fv;
        iArr4[(cH[4] ^ fv) ^ fv] = (cH[8] ^ fv) ^ fv;
        iArr4[(cH[5] ^ fv) ^ fv] = (cH[8] ^ fv) ^ fv;
        iArr4[(cH[6] ^ fv) ^ fv] = (cH[8] ^ fv) ^ fv;
        iArr4[(cH[7] ^ fv) ^ fv] = (cH[9] ^ fv) ^ fv;
        iArr4[(cH[8] ^ fv) ^ fv] = (cH[9] ^ fv) ^ fv;
        iArr4[(cH[9] ^ fv) ^ fv] = (cH[9] ^ fv) ^ fv;
        iArr4[(cH[10] ^ fv) ^ fv] = (cH[10] ^ fv) ^ fv;
        iArr4[(cH[11] ^ fv) ^ fv] = (cH[10] ^ fv) ^ fv;
        iArr4[(cH[12] ^ fv) ^ fv] = (cH[10] ^ fv) ^ fv;
        this.ct = iArr4;
        int[] iArr5 = new int[(cH[2] ^ fv) ^ fv];
        iArr5[(cH[1] ^ fv) ^ fv] = (cH[1] ^ fv) ^ fv;
        iArr5[(cH[0] ^ fv) ^ fv] = (cH[1] ^ fv) ^ fv;
        iArr5[(cH[3] ^ fv) ^ fv] = (cH[1] ^ fv) ^ fv;
        iArr5[(cH[4] ^ fv) ^ fv] = (cH[11] ^ fv) ^ fv;
        iArr5[(cH[5] ^ fv) ^ fv] = (cH[11] ^ fv) ^ fv;
        iArr5[(cH[6] ^ fv) ^ fv] = (cH[11] ^ fv) ^ fv;
        iArr5[(cH[7] ^ fv) ^ fv] = (cH[12] ^ fv) ^ fv;
        iArr5[(cH[8] ^ fv) ^ fv] = (cH[12] ^ fv) ^ fv;
        iArr5[(cH[9] ^ fv) ^ fv] = (cH[12] ^ fv) ^ fv;
        iArr5[(cH[10] ^ fv) ^ fv] = (cH[2] ^ fv) ^ fv;
        iArr5[(cH[11] ^ fv) ^ fv] = (cH[2] ^ fv) ^ fv;
        iArr5[(cH[12] ^ fv) ^ fv] = (cH[2] ^ fv) ^ fv;
        this.cs = iArr5;
        int[] iArr6 = new int[(cH[16] ^ fv) ^ fv];
        iArr6[(cH[1] ^ fv) ^ fv] = (cH[1] ^ fv) ^ fv;
        iArr6[(cH[0] ^ fv) ^ fv] = (cH[1] ^ fv) ^ fv;
        iArr6[(cH[3] ^ fv) ^ fv] = (cH[0] ^ fv) ^ fv;
        iArr6[(cH[4] ^ fv) ^ fv] = (cH[0] ^ fv) ^ fv;
        iArr6[(cH[5] ^ fv) ^ fv] = (cH[5] ^ fv) ^ fv;
        iArr6[(cH[6] ^ fv) ^ fv] = (cH[5] ^ fv) ^ fv;
        iArr6[(cH[7] ^ fv) ^ fv] = (cH[7] ^ fv) ^ fv;
        iArr6[(cH[8] ^ fv) ^ fv] = (cH[7] ^ fv) ^ fv;
        iArr6[(cH[9] ^ fv) ^ fv] = (cH[9] ^ fv) ^ fv;
        iArr6[(cH[10] ^ fv) ^ fv] = (cH[9] ^ fv) ^ fv;
        iArr6[(cH[11] ^ fv) ^ fv] = (cH[17] ^ fv) ^ fv;
        iArr6[(cH[12] ^ fv) ^ fv] = (cH[17] ^ fv) ^ fv;
        iArr6[(cH[2] ^ fv) ^ fv] = (cH[18] ^ fv) ^ fv;
        iArr6[(cH[14] ^ fv) ^ fv] = (cH[18] ^ fv) ^ fv;
        iArr6[(cH[15] ^ fv) ^ fv] = (cH[19] ^ fv) ^ fv;
        iArr6[(cH[13] ^ fv) ^ fv] = (cH[19] ^ fv) ^ fv;
        iArr6[(cH[20] ^ fv) ^ fv] = (cH[21] ^ fv) ^ fv;
        iArr6[(cH[22] ^ fv) ^ fv] = (cH[21] ^ fv) ^ fv;
        iArr6[(cH[23] ^ fv) ^ fv] = (cH[24] ^ fv) ^ fv;
        iArr6[(cH[25] ^ fv) ^ fv] = (cH[24] ^ fv) ^ fv;
        iArr6[(cH[26] ^ fv) ^ fv] = (cH[3] ^ fv) ^ fv;
        iArr6[(cH[27] ^ fv) ^ fv] = (cH[3] ^ fv) ^ fv;
        iArr6[(cH[28] ^ fv) ^ fv] = (cH[0] ^ fv) ^ fv;
        iArr6[(cH[29] ^ fv) ^ fv] = (cH[0] ^ fv) ^ fv;
        int[] iArr7 = new int[(cH[27] ^ fv) ^ fv];
        iArr7[(cH[1] ^ fv) ^ fv] = (cH[5] ^ fv) ^ fv;
        iArr7[(cH[0] ^ fv) ^ fv] = (cH[5] ^ fv) ^ fv;
        iArr7[(cH[3] ^ fv) ^ fv] = (cH[5] ^ fv) ^ fv;
        iArr7[(cH[4] ^ fv) ^ fv] = (cH[6] ^ fv) ^ fv;
        iArr7[(cH[5] ^ fv) ^ fv] = (cH[6] ^ fv) ^ fv;
        iArr7[(cH[6] ^ fv) ^ fv] = (cH[6] ^ fv) ^ fv;
        iArr7[(cH[7] ^ fv) ^ fv] = (cH[7] ^ fv) ^ fv;
        iArr7[(cH[8] ^ fv) ^ fv] = (cH[7] ^ fv) ^ fv;
        iArr7[(cH[9] ^ fv) ^ fv] = (cH[7] ^ fv) ^ fv;
        iArr7[(cH[10] ^ fv) ^ fv] = (cH[7] ^ fv) ^ fv;
        iArr7[(cH[11] ^ fv) ^ fv] = (cH[7] ^ fv) ^ fv;
        iArr7[(cH[12] ^ fv) ^ fv] = (cH[7] ^ fv) ^ fv;
        iArr7[(cH[2] ^ fv) ^ fv] = (cH[4] ^ fv) ^ fv;
        iArr7[(cH[14] ^ fv) ^ fv] = (cH[4] ^ fv) ^ fv;
        iArr7[(cH[15] ^ fv) ^ fv] = (cH[4] ^ fv) ^ fv;
        iArr7[(cH[13] ^ fv) ^ fv] = (cH[3] ^ fv) ^ fv;
        iArr7[(cH[20] ^ fv) ^ fv] = (cH[3] ^ fv) ^ fv;
        iArr7[(cH[22] ^ fv) ^ fv] = (cH[3] ^ fv) ^ fv;
        iArr7[(cH[23] ^ fv) ^ fv] = (cH[0] ^ fv) ^ fv;
        iArr7[(cH[25] ^ fv) ^ fv] = (cH[0] ^ fv) ^ fv;
        iArr7[(cH[26] ^ fv) ^ fv] = (cH[0] ^ fv) ^ fv;
        this.cp = iArr7;
        int[] iArr8 = new int[(cH[2] ^ fv) ^ fv];
        iArr8[(cH[1] ^ fv) ^ fv] = (cH[7] ^ fv) ^ fv;
        iArr8[(cH[0] ^ fv) ^ fv] = (cH[7] ^ fv) ^ fv;
        iArr8[(cH[3] ^ fv) ^ fv] = (cH[7] ^ fv) ^ fv;
        iArr8[(cH[4] ^ fv) ^ fv] = (cH[4] ^ fv) ^ fv;
        iArr8[(cH[5] ^ fv) ^ fv] = (cH[4] ^ fv) ^ fv;
        iArr8[(cH[6] ^ fv) ^ fv] = (cH[4] ^ fv) ^ fv;
        iArr8[(cH[7] ^ fv) ^ fv] = (cH[3] ^ fv) ^ fv;
        iArr8[(cH[8] ^ fv) ^ fv] = (cH[3] ^ fv) ^ fv;
        iArr8[(cH[9] ^ fv) ^ fv] = (cH[3] ^ fv) ^ fv;
        iArr8[(cH[10] ^ fv) ^ fv] = (cH[0] ^ fv) ^ fv;
        iArr8[(cH[11] ^ fv) ^ fv] = (cH[0] ^ fv) ^ fv;
        iArr8[(cH[12] ^ fv) ^ fv] = (cH[0] ^ fv) ^ fv;
        this.ck = iArr8;
        byte[] bArr = new byte[(cH[3] ^ fv) ^ fv];
        bArr[(cH[1] ^ fv) ^ fv] = ((cH[30] ^ fv) ^ fv) == true ? 1 : 0;
        bArr[(cH[0] ^ fv) ^ fv] = ((cH[0] ^ fv) ^ fv) == true ? 1 : 0;
        this.bi = i;
        int i3 = s + ((cH[26] ^ fv) ^ fv);
        this.f205do = i3;
        this.bC = i3;
        this.dq = s2;
        this.f189bH = s2;
        ((cO) this).dY = s2;
        ((cO) this).bt = j;
        this.ae = j2;
        this.df = (cH[31] ^ fv) ^ fv;
        this.dB = (cH[32] ^ fv) ^ fv;
        m175if();
        c = null;
        c = new C0070cp();
        try {
            c.x(new StringBuffer().append(Y.b("G\r")).append(aA.bH).append(Y.b("G\u0010\b\u0001\r\u0006\u0006\u000b\t\u0001\u000fH")).append((cH[33] ^ fv) ^ fv).append(Y.b("G\u0011\u000f\u0013\t")).toString());
            c.K = bQ.c(Y.b("G\u0010\b\u0001\r\u0006\u0006\u000b\t\u0001\u000fHYUK@\u0001\u0018\tI\u0018\u000b\u0015"));
        } catch (Exception e) {
            C0014an.a().t(this.df);
        }
        this.dI = c.cu;
        this.dN = c.di;
        this.jL = (cH[3] ^ fv) ^ fv;
    }

    @Override // nro.cO
    public final void d(cO cOVar) {
        this.s = null;
        this.dJ = (cH[1] ^ fv) ^ fv;
        this.dM = (cH[1] ^ fv) ^ fv;
        this.jL = (cH[4] ^ fv) ^ fv;
        this.cS = (cH[1] ^ fv) ^ fv;
        this.dO = cOVar.f205do > this.f205do ? (cH[0] ^ fv) ^ fv : (cH[30] ^ fv) ^ fv;
        int i = cOVar.f205do;
        int i2 = cOVar.dq;
        if (C0007ag.j(i - this.f205do) >= (this.dI << ((cH[0] ^ fv) ^ fv)) || C0007ag.j(i2 - this.dq) >= (this.dN << ((cH[0] ^ fv) ^ fv))) {
            this.dL = (cH[0] ^ fv) ^ fv;
            return;
        }
        if (this.f205do < i) {
            this.f205do = i - this.dI;
        } else {
            this.f205do = i + this.dI;
        }
        this.dL = (cH[1] ^ fv) ^ fv;
    }

    @Override // nro.cO
    public final void cY() {
        if (this.hD != 0) {
            this.hD = (cH[1] ^ fv) ^ fv;
        }
    }

    @Override // nro.cO
    public final void cu() {
    }

    @Override // nro.cO
    public final void c(int[] iArr) {
        this.cS += (cH[0] ^ fv) ^ fv;
        if (this.cS > iArr.length - ((cH[0] ^ fv) ^ fv)) {
            this.cS = (cH[1] ^ fv) ^ fv;
        }
        this.eL = iArr[this.cS];
    }

    @Override // nro.cO, nro.InterfaceC0078cx
    /* JADX INFO: renamed from: u */
    public final int mo200u() {
        return this.dq - ((cH[35] ^ fv) ^ fv);
    }

    @Override // nro.cO
    public final void cg() {
    }

    private static void fu() {
        cH = new int[47];
        cH[0] = " ".length();
        cH[1] = ((((169 + 13) - 135) + 178) ^ (((132 + 173) - 212) + 106)) & (((((92 + 31) - 49) + 62) ^ (((88 + 145) - 74) + 15)) ^ (-" ".length()));
        cH[2] = 137 ^ 133;
        cH[3] = "  ".length();
        cH[4] = "   ".length();
        cH[5] = 7 ^ 3;
        cH[6] = 148 ^ 145;
        cH[7] = (192 ^ 197) ^ "   ".length();
        cH[8] = 131 ^ 132;
        cH[9] = (123 ^ 1) ^ (198 ^ 180);
        cH[10] = 87 ^ 94;
        cH[11] = 111 ^ 101;
        cH[12] = 105 ^ 98;
        cH[13] = (((120 + 103) - 104) + 36) ^ (((120 + 132) - 195) + 91);
        cH[14] = (((7 + 139) - (-23)) + 21) ^ (((83 + 140) - 54) + 10);
        cH[15] = 95 ^ 81;
        cH[16] = (((189 + 121) - 258) + 164) ^ (((151 + 19) - (-1)) + 21);
        cH[17] = 54 ^ 47;
        cH[18] = (220 ^ 169) ^ (118 ^ 25);
        cH[19] = (((7 + 147) - 7) + 29) ^ (((169 + 131) - 223) + 95);
        cH[20] = (207 ^ 164) ^ (57 ^ 66);
        cH[21] = (11 ^ 6) ^ (126 ^ 109);
        cH[22] = 126 ^ 111;
        cH[23] = (51 ^ 1) ^ (30 ^ 62);
        cH[24] = 2 ^ 34;
        cH[25] = (46 ^ 89) ^ (73 ^ 45);
        cH[26] = (((126 + 23) - 24) + 26) ^ (((10 + 78) - 69) + 112);
        cH[27] = 173 ^ 184;
        cH[28] = 144 ^ 134;
        cH[29] = (181 ^ 139) ^ (28 ^ 53);
        cH[30] = -" ".length();
        cH[31] = (81 ^ 51) ^ (65 ^ 107);
        cH[32] = (11 ^ 73) ^ (41 ^ 15);
        cH[33] = 85 ^ 56;
        cH[34] = ((29 + 16) - (-5)) + 117;
        cH[35] = (((144 + 150) - 146) + 25) ^ (((70 + 92) - 83) + 80);
        cH[36] = 93 ^ 117;
        cH[37] = (13 ^ 24) ^ (163 ^ 140);
        cH[38] = (36 ^ 109) ^ (11 ^ 3);
        cH[39] = 252 ^ 191;
        cH[40] = (((83 + 99) - 33) + 84) ^ (((124 + 31) - 101) + 119);
        cH[41] = (147 ^ 143) ^ (3 ^ 121);
        cH[42] = (127 ^ 23) ^ (73 ^ 12);
        cH[43] = -(180 ^ 153);
        cH[44] = (200 ^ 160) ^ (205 ^ 132);
        cH[45] = -"   ".length();
        cH[46] = (-1334) & 574926261;
    }

    @Override // nro.cO
    public final void cv() {
    }

    @Override // nro.cO, nro.InterfaceC0078cx
    /* JADX INFO: renamed from: t */
    public final int mo203t() {
        return this.f205do;
    }

    @Override // nro.cO
    public final void dj() {
    }

    @Override // nro.cO, nro.InterfaceC0078cx
    public final void cj() {
        if (this.jL == ((cH[6] ^ fv) ^ fv)) {
            this.jL = (cH[3] ^ fv) ^ fv;
            int i = (cH[1] ^ fv) ^ fv;
            this.dL = i;
            this.dM = i;
            this.dJ = i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO, nro.InterfaceC0078cx
    public final boolean p() {
        return (this.jL == 0 || this.jL == ((cH[0] ^ fv) ^ fv)) ? (cH[0] ^ fv) ^ fv : (cH[1] ^ fv) ^ fv;
    }

    @Override // nro.cO, nro.InterfaceC0078cx
    /* JADX INFO: renamed from: r */
    public final int mo44r() {
        return (cH[36] ^ fv) ^ fv;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    public final void Z() {
        ((cO) this).f207bt = (cH[1] ^ fv) ^ fv;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    public final boolean q() {
        return ((this.df >= ((cH[37] ^ fv) ^ fv) && this.df <= ((cH[38] ^ fv) ^ fv)) || this.df == ((cH[39] ^ fv) ^ fv) || this.df == ((cH[40] ^ fv) ^ fv)) ? (cH[0] ^ fv) ^ fv : (cH[1] ^ fv) ^ fv;
    }

    @Override // nro.cO, nro.InterfaceC0078cx
    public final int s() {
        return (cH[35] ^ fv) ^ fv;
    }

    @Override // nro.cO
    public final void bY() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    public final void bZ() {
        if (n()) {
            byte b = C0023aw.U;
            this.cc = this.f205do;
            this.eK = (cH[1] ^ fv) ^ fv;
            if (this.cb > 0 && !C0023aw.a(this.cc, this.cb, (cH[3] ^ fv) ^ fv)) {
                if (C0023aw.f(this.cc / b, this.cb / b) == 0) {
                    this.f188bC = (cH[0] ^ fv) ^ fv;
                } else if (C0023aw.f(this.cc / b, this.cb / b) != 0 && !C0023aw.a(this.cc, this.cb, (cH[3] ^ fv) ^ fv)) {
                    this.cc = this.f205do;
                    this.cb = this.dq;
                    this.f188bC = (cH[1] ^ fv) ^ fv;
                }
                while (this.f188bC && this.eK < ((cH[11] ^ fv) ^ fv)) {
                    this.eK += (cH[0] ^ fv) ^ fv;
                    this.cb += (cH[16] ^ fv) ^ fv;
                    if (C0023aw.a(this.cc, this.cb, (cH[3] ^ fv) ^ fv)) {
                        if (this.cb % ((cH[16] ^ fv) ^ fv) == 0) {
                            break;
                        }
                        this.cb -= this.cb % ((cH[16] ^ fv) ^ fv);
                        break;
                    }
                }
            }
            switch (this.jL) {
                case 0:
                case 1:
                    c(this.bQ);
                    if (C0073cs.ih % ((cH[6] ^ fv) ^ fv) == 0) {
                        C0011ak.b((cH[34] ^ fv) ^ fv, C0007ag.e(this.f205do - ((cH[17] ^ fv) ^ fv), this.f205do + ((cH[17] ^ fv) ^ fv)), C0007ag.e((this.dq - ((cH[35] ^ fv) ^ fv)) + ((cH[26] ^ fv) ^ fv), (this.dq - ((cH[35] ^ fv) ^ fv)) + ((cH[36] ^ fv) ^ fv)), (cH[0] ^ fv) ^ fv);
                    }
                    if (this.f205do != this.bC || this.dq != this.f189bH) {
                        this.f205do += (this.bC - this.f205do) / ((cH[5] ^ fv) ^ fv);
                        this.dq += (this.f189bH - this.dq) / ((cH[5] ^ fv) ^ fv);
                    }
                    break;
                case 2:
                    c(this.bQ);
                    if (this.f205do != this.bC || this.dq != this.f189bH) {
                        this.f205do += (this.bC - this.f205do) / ((cH[5] ^ fv) ^ fv);
                        this.dq += (this.f189bH - this.dq) / ((cH[5] ^ fv) ^ fv);
                    }
                    break;
                case 3:
                    cE();
                    break;
                case 4:
                    this.bg = (cH[1] ^ fv) ^ fv;
                    if (this.ba) {
                        this.f205do = this.bC;
                        this.fk += (cH[3] ^ fv) ^ fv;
                        this.dq += this.fk;
                        c(this.ck);
                        if (this.dq > ((cO) this).dY) {
                            this.dq = ((cO) this).dY;
                            this.ba = (cH[1] ^ fv) ^ fv;
                            this.fk = (cH[1] ^ fv) ^ fv;
                            this.jL = (cH[3] ^ fv) ^ fv;
                            C0075cu.iK = (cH[11] ^ fv) ^ fv;
                            this.bH = (cH[0] ^ fv) ^ fv;
                        }
                    }
                    break;
                case 5:
                    this.bg = (cH[1] ^ fv) ^ fv;
                    break;
                case 6:
                    this.bg = (cH[1] ^ fv) ^ fv;
                    this.dJ += (cH[0] ^ fv) ^ fv;
                    this.dq += this.dJ;
                    if (this.dq >= ((cO) this).dY) {
                        this.dq = ((cO) this).dY;
                        this.dJ = (cH[1] ^ fv) ^ fv;
                        this.jL = (cH[6] ^ fv) ^ fv;
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    /* JADX INFO: renamed from: s */
    public final boolean mo45s() {
        return (this.bB || this.aK > 0) ? (cH[0] ^ fv) ^ fv : (cH[1] ^ fv) ^ fv;
    }

    @Override // nro.cO
    public final void cP() {
        ((cO) this).bt = 0L;
        ((cO) this).bt = 0L;
        this.jL = (cH[0] ^ fv) ^ fv;
        this.dJ = (cH[45] ^ fv) ^ fv;
        this.dM = -this.dO;
        this.dL = (cH[1] ^ fv) ^ fv;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    public final void b(short s) {
        ((cO) this).f207bt = (cH[0] ^ fv) ^ fv;
        this.n = s;
    }

    public final void c(C0059ce[] c0059ceArr, long[] jArr, byte b) {
        this.jL = (cH[4] ^ fv) ^ fv;
        this.f = c0059ceArr;
        this.g = jArr;
        this.ad = b;
        this.cS = (cH[1] ^ fv) ^ fv;
    }
}
