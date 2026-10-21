package nro;

import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/aK.class */
public final class aK extends cO implements InterfaceC0078cx {
    public int cc;
    public int[] bP;
    public static Image J;
    public int eK;
    public int bH;
    public int cb;
    public static C0070cp c;
    public long[] d;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public C0059ce[] f50c;
    public int[] bQ;
    public int eL;
    public boolean bC;
    private static int[] bR;
    public int[] bS;
    public static final int eM;

    /* JADX INFO: renamed from: bC, reason: collision with other field name */
    public int f51bC;
    public byte Y;
    public int cS;
    public boolean aQ = (bR[0] ^ eM) ^ eM;
    public int[] bT;

    @Override // nro.cO
    public final void dj() {
    }

    @Override // nro.cO
    public final void C(aA aAVar) {
        int i;
        if (c == null || this.dV) {
            return;
        }
        if (this.dZ) {
            if (((cO) this).f207bt) {
                C0020at.b(aAVar, this.n, ((cO) this).bQ, this.cn, this.dO == ((bR[0] ^ eM) ^ eM) ? (bR[1] ^ eM) ^ eM : (bR[3] ^ eM) ^ eM, (bR[33] ^ eM) ^ eM);
                return;
            } else {
                c.c(aAVar, this.eL, ((cO) this).bQ, this.cn, this.dO == ((bR[0] ^ eM) ^ eM) ? (bR[1] ^ eM) ^ eM : (bR[0] ^ eM) ^ eM, (bR[3] ^ eM) ^ eM);
                return;
            }
        }
        if (this.aQ && this.jL != 0) {
            aAVar.a(J, this.cc, ((cO) this).dY, (bR[4] ^ eM) ^ eM);
            aAVar.e(C0075cu.iR, C0075cu.iW - C0073cs.cF, C0075cu.bF, C0075cu.bD + (((bR[3] ^ eM) ^ eM) * C0073cs.cF));
        }
        aAVar.g((bR[1] ^ eM) ^ eM, C0073cs.cF);
        if (((cO) this).f207bt) {
            C0020at.b(aAVar, this.n, this.f205do, this.dq - ((bR[10] ^ eM) ^ eM), this.dO == ((bR[0] ^ eM) ^ eM) ? (bR[1] ^ eM) ^ eM : (bR[3] ^ eM) ^ eM, (bR[33] ^ eM) ^ eM);
        } else {
            c.c(aAVar, this.eL, this.f205do, this.dq, this.dO == ((bR[0] ^ eM) ^ eM) ? (bR[1] ^ eM) ^ eM : (bR[0] ^ eM) ^ eM, (bR[3] ^ eM) ^ eM);
        }
        aAVar.g((bR[1] ^ eM) ^ eM, -C0073cs.cF);
        int iA = aA.a(this.bd);
        int iD = aA.d(this.bd);
        int i2 = iA;
        int i3 = this.f205do - iA;
        int i4 = (this.dq - this.dN) - ((bR[6] ^ eM) ^ eM);
        int i5 = ((iA << ((bR[0] ^ eM) ^ eM)) * this.dv) / ((bR[21] ^ eM) ^ eM);
        if (i5 > iA) {
            int i6 = i5 - iA;
            i = i6;
            if (i6 <= 0) {
                i = (bR[1] ^ eM) ^ eM;
            }
        } else {
            i2 = i5;
            i = (bR[1] ^ eM) ^ eM;
        }
        aAVar.a(C0075cu.au, i3, i4, (bR[19] ^ eM) ^ eM);
        aAVar.a(C0075cu.au, i3 + iA, i4, (bR[19] ^ eM) ^ eM);
        aAVar.b(this.bd, (bR[1] ^ eM) ^ eM, (bR[1] ^ eM) ^ eM, i2, iD, (bR[1] ^ eM) ^ eM, i3, i4, (bR[19] ^ eM) ^ eM);
        aAVar.b(this.bd, (bR[1] ^ eM) ^ eM, (bR[1] ^ eM) ^ eM, i, iD, (bR[1] ^ eM) ^ eM, i3 + iA, i4, (bR[19] ^ eM) ^ eM);
    }

    @Override // nro.cO
    public final void c(int[] iArr) {
        this.cS += (bR[0] ^ eM) ^ eM;
        if (this.cS > iArr.length - ((bR[0] ^ eM) ^ eM)) {
            this.cS = (bR[1] ^ eM) ^ eM;
        }
        this.eL = iArr[this.cS];
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    public final void b(short s) {
        ((cO) this).f207bt = (bR[0] ^ eM) ^ eM;
        this.n = s;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public aK(int i, short s, short s2, int i2, long j, long j2) {
        int[] iArr = new int[(bR[2] ^ eM) ^ eM];
        iArr[(bR[1] ^ eM) ^ eM] = (bR[1] ^ eM) ^ eM;
        iArr[(bR[0] ^ eM) ^ eM] = (bR[1] ^ eM) ^ eM;
        iArr[(bR[3] ^ eM) ^ eM] = (bR[1] ^ eM) ^ eM;
        iArr[(bR[4] ^ eM) ^ eM] = (bR[1] ^ eM) ^ eM;
        iArr[(bR[5] ^ eM) ^ eM] = (bR[1] ^ eM) ^ eM;
        iArr[(bR[6] ^ eM) ^ eM] = (bR[1] ^ eM) ^ eM;
        iArr[(bR[7] ^ eM) ^ eM] = (bR[0] ^ eM) ^ eM;
        iArr[(bR[8] ^ eM) ^ eM] = (bR[0] ^ eM) ^ eM;
        iArr[(bR[9] ^ eM) ^ eM] = (bR[0] ^ eM) ^ eM;
        iArr[(bR[10] ^ eM) ^ eM] = (bR[0] ^ eM) ^ eM;
        iArr[(bR[11] ^ eM) ^ eM] = (bR[0] ^ eM) ^ eM;
        iArr[(bR[12] ^ eM) ^ eM] = (bR[0] ^ eM) ^ eM;
        this.bT = iArr;
        int[] iArr2 = new int[(bR[2] ^ eM) ^ eM];
        iArr2[(bR[1] ^ eM) ^ eM] = (bR[1] ^ eM) ^ eM;
        iArr2[(bR[0] ^ eM) ^ eM] = (bR[1] ^ eM) ^ eM;
        iArr2[(bR[3] ^ eM) ^ eM] = (bR[1] ^ eM) ^ eM;
        iArr2[(bR[4] ^ eM) ^ eM] = (bR[3] ^ eM) ^ eM;
        iArr2[(bR[5] ^ eM) ^ eM] = (bR[3] ^ eM) ^ eM;
        iArr2[(bR[6] ^ eM) ^ eM] = (bR[3] ^ eM) ^ eM;
        iArr2[(bR[7] ^ eM) ^ eM] = (bR[4] ^ eM) ^ eM;
        iArr2[(bR[8] ^ eM) ^ eM] = (bR[4] ^ eM) ^ eM;
        iArr2[(bR[9] ^ eM) ^ eM] = (bR[4] ^ eM) ^ eM;
        iArr2[(bR[10] ^ eM) ^ eM] = (bR[5] ^ eM) ^ eM;
        iArr2[(bR[11] ^ eM) ^ eM] = (bR[5] ^ eM) ^ eM;
        iArr2[(bR[12] ^ eM) ^ eM] = (bR[5] ^ eM) ^ eM;
        this.bP = iArr2;
        int[] iArr3 = new int[(bR[2] ^ eM) ^ eM];
        iArr3[(bR[1] ^ eM) ^ eM] = (bR[1] ^ eM) ^ eM;
        iArr3[(bR[0] ^ eM) ^ eM] = (bR[1] ^ eM) ^ eM;
        iArr3[(bR[3] ^ eM) ^ eM] = (bR[1] ^ eM) ^ eM;
        iArr3[(bR[4] ^ eM) ^ eM] = (bR[5] ^ eM) ^ eM;
        iArr3[(bR[5] ^ eM) ^ eM] = (bR[5] ^ eM) ^ eM;
        iArr3[(bR[6] ^ eM) ^ eM] = (bR[5] ^ eM) ^ eM;
        iArr3[(bR[7] ^ eM) ^ eM] = (bR[6] ^ eM) ^ eM;
        iArr3[(bR[8] ^ eM) ^ eM] = (bR[6] ^ eM) ^ eM;
        iArr3[(bR[9] ^ eM) ^ eM] = (bR[6] ^ eM) ^ eM;
        iArr3[(bR[10] ^ eM) ^ eM] = (bR[7] ^ eM) ^ eM;
        iArr3[(bR[11] ^ eM) ^ eM] = (bR[7] ^ eM) ^ eM;
        iArr3[(bR[12] ^ eM) ^ eM] = (bR[7] ^ eM) ^ eM;
        this.bS = iArr3;
        int[] iArr4 = new int[(bR[13] ^ eM) ^ eM];
        iArr4[(bR[1] ^ eM) ^ eM] = (bR[1] ^ eM) ^ eM;
        iArr4[(bR[0] ^ eM) ^ eM] = (bR[1] ^ eM) ^ eM;
        iArr4[(bR[3] ^ eM) ^ eM] = (bR[1] ^ eM) ^ eM;
        iArr4[(bR[4] ^ eM) ^ eM] = (bR[8] ^ eM) ^ eM;
        iArr4[(bR[5] ^ eM) ^ eM] = (bR[8] ^ eM) ^ eM;
        iArr4[(bR[6] ^ eM) ^ eM] = (bR[8] ^ eM) ^ eM;
        iArr4[(bR[7] ^ eM) ^ eM] = (bR[9] ^ eM) ^ eM;
        iArr4[(bR[8] ^ eM) ^ eM] = (bR[9] ^ eM) ^ eM;
        iArr4[(bR[9] ^ eM) ^ eM] = (bR[9] ^ eM) ^ eM;
        iArr4[(bR[10] ^ eM) ^ eM] = (bR[10] ^ eM) ^ eM;
        iArr4[(bR[11] ^ eM) ^ eM] = (bR[10] ^ eM) ^ eM;
        iArr4[(bR[12] ^ eM) ^ eM] = (bR[10] ^ eM) ^ eM;
        iArr4[(bR[2] ^ eM) ^ eM] = (bR[11] ^ eM) ^ eM;
        iArr4[(bR[14] ^ eM) ^ eM] = (bR[11] ^ eM) ^ eM;
        iArr4[(bR[15] ^ eM) ^ eM] = (bR[11] ^ eM) ^ eM;
        iArr4[(bR[16] ^ eM) ^ eM] = (bR[12] ^ eM) ^ eM;
        iArr4[(bR[17] ^ eM) ^ eM] = (bR[12] ^ eM) ^ eM;
        this.bQ = iArr4;
        int[] iArr5 = new int[(bR[5] ^ eM) ^ eM];
        iArr5[(bR[1] ^ eM) ^ eM] = (bR[0] ^ eM) ^ eM;
        iArr5[(bR[0] ^ eM) ^ eM] = (bR[0] ^ eM) ^ eM;
        iArr5[(bR[3] ^ eM) ^ eM] = (bR[8] ^ eM) ^ eM;
        iArr5[(bR[4] ^ eM) ^ eM] = (bR[8] ^ eM) ^ eM;
        byte[] bArr = new byte[(bR[3] ^ eM) ^ eM];
        bArr[(bR[1] ^ eM) ^ eM] = ((bR[18] ^ eM) ^ eM) == true ? 1 : 0;
        bArr[(bR[0] ^ eM) ^ eM] = ((bR[0] ^ eM) ^ eM) == true ? 1 : 0;
        this.bi = i;
        this.f205do = s + ((bR[19] ^ eM) ^ eM);
        this.dq = s2;
        this.f51bC = this.f205do;
        this.bH = this.dq;
        this.ae = j2;
        ((cO) this).bt = j;
        this.df = (bR[20] ^ eM) ^ eM;
        this.dB = (bR[21] ^ eM) ^ eM;
        m175if();
        c = null;
        c = new C0070cp();
        try {
            c.x(new StringBuffer().append(Y.b("G\r")).append(aA.bH).append(Y.b("G\u0010\b\u0001\r\u0006\u0006\u000b\t\u0001\u000fH")).append((bR[22] ^ eM) ^ eM).append(Y.b("G\u0011\u000f\u0013\t")).toString());
            c.K = bQ.c(Y.b("G\u0010\b\u0001\r\u0006\u0006\u000b\t\u0001\u000fHYUJ@\u0001\u0018\tI\u0018\u000b\u0015"));
        } catch (Exception e) {
            C0014an.a().t(this.df);
        }
        this.dI = c.cu;
        this.dN = c.di;
        this.jL = (bR[3] ^ eM) ^ eM;
    }

    @Override // nro.cO
    public final void d(cO cOVar) {
        this.s = null;
        this.dJ = (bR[1] ^ eM) ^ eM;
        this.dM = (bR[1] ^ eM) ^ eM;
        this.jL = (bR[4] ^ eM) ^ eM;
        this.cS = (bR[1] ^ eM) ^ eM;
        this.dO = cOVar.f205do > this.f205do ? (bR[0] ^ eM) ^ eM : (bR[18] ^ eM) ^ eM;
        int i = cOVar.f205do;
        int i2 = cOVar.dq;
        if (C0007ag.j(i - this.f205do) >= (this.dI << ((bR[0] ^ eM) ^ eM)) || C0007ag.j(i2 - this.dq) >= (this.dN << ((bR[0] ^ eM) ^ eM))) {
            this.dL = (bR[0] ^ eM) ^ eM;
            return;
        }
        if (this.f205do < i) {
            this.f205do = i - this.dI;
        } else {
            this.f205do = i + this.dI;
        }
        this.dL = (bR[1] ^ eM) ^ eM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO, nro.InterfaceC0078cx
    public final boolean p() {
        return (this.jL == 0 || this.jL == ((bR[0] ^ eM) ^ eM)) ? (bR[0] ^ eM) ^ eM : (bR[1] ^ eM) ^ eM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    public final boolean q() {
        return ((this.df >= ((bR[26] ^ eM) ^ eM) && this.df <= ((bR[27] ^ eM) ^ eM)) || this.df == ((bR[28] ^ eM) ^ eM) || this.df == ((bR[29] ^ eM) ^ eM)) ? (bR[0] ^ eM) ^ eM : (bR[1] ^ eM) ^ eM;
    }

    @Override // nro.cO
    public final void cv() {
    }

    @Override // nro.cO, nro.InterfaceC0078cx
    public final void cj() {
        if (this.jL == ((bR[6] ^ eM) ^ eM)) {
            this.jL = (bR[3] ^ eM) ^ eM;
            int i = (bR[1] ^ eM) ^ eM;
            this.dL = i;
            this.dM = i;
            this.dJ = i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    public final void bZ() {
        if (n()) {
            byte b = C0023aw.U;
            this.cc = this.f205do;
            this.eK = (bR[1] ^ eM) ^ eM;
            if (this.cb > 0 && !C0023aw.a(this.cc, this.cb, (bR[3] ^ eM) ^ eM)) {
                if (C0023aw.f(this.cc / b, this.cb / b) == 0) {
                    this.bC = (bR[0] ^ eM) ^ eM;
                } else if (C0023aw.f(this.cc / b, this.cb / b) != 0 && !C0023aw.a(this.cc, this.cb, (bR[3] ^ eM) ^ eM)) {
                    this.cc = this.f205do;
                    this.cb = this.dq;
                    this.bC = (bR[1] ^ eM) ^ eM;
                }
                while (this.bC && this.eK < ((bR[11] ^ eM) ^ eM)) {
                    this.eK += (bR[0] ^ eM) ^ eM;
                    this.cb += (bR[23] ^ eM) ^ eM;
                    if (C0023aw.a(this.cc, this.cb, (bR[3] ^ eM) ^ eM)) {
                        if (this.cb % ((bR[23] ^ eM) ^ eM) == 0) {
                            break;
                        }
                        this.cb -= this.cb % ((bR[23] ^ eM) ^ eM);
                        break;
                    }
                }
            }
            switch (this.jL) {
                case 0:
                case 1:
                    c(this.bT);
                    if (C0073cs.ih % ((bR[6] ^ eM) ^ eM) == 0) {
                        C0011ak.b((bR[24] ^ eM) ^ eM, C0007ag.e(this.f205do - ((bR[19] ^ eM) ^ eM), this.f205do + ((bR[19] ^ eM) ^ eM)), C0007ag.e((this.dq - ((bR[25] ^ eM) ^ eM)) + ((bR[19] ^ eM) ^ eM), (this.dq - ((bR[25] ^ eM) ^ eM)) + ((bR[25] ^ eM) ^ eM)), (bR[0] ^ eM) ^ eM);
                    }
                    if (this.f205do != this.f51bC || this.dq != this.bH) {
                        this.f205do += (this.f51bC - this.f205do) / ((bR[5] ^ eM) ^ eM);
                        this.dq += (this.bH - this.dq) / ((bR[5] ^ eM) ^ eM);
                    }
                    break;
                case 2:
                    c(this.bT);
                    if (this.f205do != this.f51bC || this.dq != this.bH) {
                        this.f205do += (this.f51bC - this.f205do) / ((bR[5] ^ eM) ^ eM);
                        this.dq += (this.bH - this.dq) / ((bR[5] ^ eM) ^ eM);
                    }
                    break;
                case 3:
                    cE();
                    break;
                case 5:
                    this.bg = (bR[1] ^ eM) ^ eM;
                    cu();
                    break;
                case 6:
                    this.bg = (bR[1] ^ eM) ^ eM;
                    this.dJ += (bR[0] ^ eM) ^ eM;
                    this.dq += this.dJ;
                    if (this.dq >= ((cO) this).dY) {
                        this.dq = ((cO) this).dY;
                        this.dJ = (bR[1] ^ eM) ^ eM;
                        this.jL = (bR[6] ^ eM) ^ eM;
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    public final boolean r() {
        if (this.f205do >= C0075cu.iR && this.f205do <= C0075cu.iR + C0075cu.bF && this.dq >= C0075cu.iW && this.dq <= C0075cu.iW + C0075cu.bD + ((bR[32] ^ eM) ^ eM) && this.jL != 0) {
            return (bR[0] ^ eM) ^ eM;
        }
        return (bR[1] ^ eM) ^ eM;
    }

    @Override // nro.cO
    public final void d(C0059ce c0059ce) {
        this.s = c0059ce;
        this.dJ = (bR[1] ^ eM) ^ eM;
        this.dM = (bR[1] ^ eM) ^ eM;
        this.jL = (bR[4] ^ eM) ^ eM;
        this.cS = (bR[1] ^ eM) ^ eM;
        this.dO = c0059ce.gV > this.f205do ? (bR[0] ^ eM) ^ eM : (bR[18] ^ eM) ^ eM;
        int i = c0059ce.gV;
        int i2 = c0059ce.gq;
        if (C0007ag.j(i - this.f205do) >= (this.dI << ((bR[0] ^ eM) ^ eM)) || C0007ag.j(i2 - this.dq) >= (this.dN << ((bR[0] ^ eM) ^ eM))) {
            this.dL = (bR[0] ^ eM) ^ eM;
            return;
        }
        if (this.f205do < i) {
            this.f205do = i - this.dI;
        } else {
            this.f205do = i + this.dI;
        }
        this.dL = (bR[1] ^ eM) ^ eM;
    }

    @Override // nro.cO
    public final void cu() {
        c(this.bP);
        this.f205do += this.f205do < this.f51bC ? (bR[3] ^ eM) ^ eM : (bR[31] ^ eM) ^ eM;
        this.dq = this.bH;
        this.dO = this.f205do < this.f51bC ? (bR[0] ^ eM) ^ eM : (bR[18] ^ eM) ^ eM;
        if (C0007ag.j(this.f205do - this.f51bC) <= ((bR[0] ^ eM) ^ eM)) {
            this.f205do = this.f51bC;
            this.jL = (bR[3] ^ eM) ^ eM;
        }
    }

    static {
        eB();
        J = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\u0014\u0000\u0004\u0016\u0000\u001f7\u0007\u0000F\u0015\u001c\b"));
        bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u001f\u0000\n=>I\u0018\u000b\u0015"));
        eM = bR[35];
    }

    @Override // nro.cO, nro.InterfaceC0078cx
    /* JADX INFO: renamed from: r, reason: collision with other method in class */
    public final int mo44r() {
        return (bR[25] ^ eM) ^ eM;
    }

    @Override // nro.cO
    public final void cY() {
        if (this.hD != 0) {
            this.hD = (bR[1] ^ eM) ^ eM;
        }
    }

    @Override // nro.cO
    public final void bY() {
    }

    @Override // nro.cO
    public final void cg() {
    }

    public final void a(C0059ce[] c0059ceArr, long[] jArr, byte b) {
        this.f50c = c0059ceArr;
        this.d = jArr;
        this.Y = b;
        this.jL = (bR[4] ^ eM) ^ eM;
    }

    @Override // nro.cO
    public final void cP() {
        ((cO) this).bt = 0L;
        ((cO) this).bt = 0L;
        this.jL = (bR[0] ^ eM) ^ eM;
        this.dJ = (bR[34] ^ eM) ^ eM;
        this.dM = -this.dO;
        this.dL = (bR[1] ^ eM) ^ eM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    public final void Z() {
        ((cO) this).f207bt = (bR[1] ^ eM) ^ eM;
    }

    @Override // nro.cO, nro.InterfaceC0078cx
    public final int s() {
        return (bR[25] ^ eM) ^ eM;
    }

    public final void d(short s) {
        this.f51bC = s;
        this.jL = (bR[6] ^ eM) ^ eM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    public final void cE() {
        if (this.Y == ((bR[4] ^ eM) ^ eM)) {
            if (this.cS == this.bS.length - ((bR[0] ^ eM) ^ eM)) {
                this.jL = (bR[3] ^ eM) ^ eM;
            }
            this.dO = this.f205do < this.f50c[(bR[1] ^ eM) ^ eM].gV ? (bR[0] ^ eM) ^ eM : (bR[18] ^ eM) ^ eM;
            c(this.bS);
            this.f205do += (this.f50c[(bR[1] ^ eM) ^ eM].gV - this.f205do) / ((bR[5] ^ eM) ^ eM);
            this.dq += (this.f50c[(bR[1] ^ eM) ^ eM].gq - this.dq) / ((bR[5] ^ eM) ^ eM);
            this.f51bC = this.f205do;
            if (this.cS == ((bR[9] ^ eM) ^ eM)) {
                for (int i = (bR[1] ^ eM) ^ eM; i < this.f50c.length; i++) {
                    this.f50c[i].a(this.d[i], 0L, (bR[1] ^ eM) ^ eM, (bR[1] ^ eM) ^ eM);
                    C0011ak.b((bR[30] ^ eM) ^ eM, this.f50c[i].gV, this.f50c[i].gq, (bR[0] ^ eM) ^ eM);
                }
            }
        }
        if (this.Y == ((bR[5] ^ eM) ^ eM)) {
            if (this.cS == this.bQ.length - ((bR[0] ^ eM) ^ eM)) {
                this.jL = (bR[3] ^ eM) ^ eM;
            }
            this.dO = this.f205do < this.f50c[(bR[1] ^ eM) ^ eM].gV ? (bR[0] ^ eM) ^ eM : (bR[18] ^ eM) ^ eM;
            c(this.bQ);
            if (this.cS == ((bR[9] ^ eM) ^ eM)) {
                for (int i2 = (bR[1] ^ eM) ^ eM; i2 < this.f50c.length; i2++) {
                    this.f50c[i2].a(this.d[i2], 0L, (bR[1] ^ eM) ^ eM, (bR[1] ^ eM) ^ eM);
                    C0011ak.b((bR[30] ^ eM) ^ eM, this.f50c[i2].gV, this.f50c[i2].gq, (bR[0] ^ eM) ^ eM);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    /* JADX INFO: renamed from: s, reason: collision with other method in class */
    public final boolean mo45s() {
        return (this.bB || this.aK > 0) ? (bR[0] ^ eM) ^ eM : (bR[1] ^ eM) ^ eM;
    }

    @Override // nro.cO, nro.InterfaceC0078cx
    /* JADX INFO: renamed from: t */
    public final int mo203t() {
        return this.f205do;
    }

    @Override // nro.cO, nro.InterfaceC0078cx
    /* JADX INFO: renamed from: u */
    public final int mo200u() {
        return this.dq - ((bR[25] ^ eM) ^ eM);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    public final boolean n() {
        return this.jL != 0 ? (bR[0] ^ eM) ^ eM : (bR[1] ^ eM) ^ eM;
    }

    private static void eB() {
        bR = new int[36];
        bR[0] = " ".length();
        bR[1] = ((((74 + 39) - 91) + 161) ^ (((30 + 79) - 35) + 81)) & (((((126 + 40) - 101) + 94) ^ (((136 + 48) - 119) + 114)) ^ (-" ".length()));
        bR[2] = 3 ^ 15;
        bR[3] = "  ".length();
        bR[4] = "   ".length();
        bR[5] = 67 ^ 71;
        bR[6] = (((128 + 107) - 218) + 144) ^ (((157 + 155) - 280) + 132);
        bR[7] = 29 ^ 27;
        bR[8] = (((95 + 75) - 53) + 63) ^ (((131 + 31) - 139) + 156);
        bR[9] = (41 ^ 81) ^ (12 ^ 124);
        bR[10] = (223 ^ 176) ^ (88 ^ 62);
        bR[11] = " ".length() ^ (207 ^ 196);
        bR[12] = (160 ^ 185) ^ (189 ^ 175);
        bR[13] = 24 ^ 9;
        bR[14] = 33 ^ 44;
        bR[15] = 127 ^ 113;
        bR[16] = (((126 + 88) - 99) + 59) ^ (((157 + 93) - 149) + 60);
        bR[17] = 80 ^ 64;
        bR[18] = -" ".length();
        bR[19] = 64 ^ 84;
        bR[20] = 100 ^ 35;
        bR[21] = 56 ^ 92;
        bR[22] = (22 ^ 47) ^ (229 ^ 176);
        bR[23] = (((68 + 8) - (-54)) + 45) ^ (((125 + 142) - 95) + 11);
        bR[24] = ((32 + 38) - (-46)) + 51;
        bR[25] = 38 ^ 14;
        bR[26] = 11 ^ 49;
        bR[27] = 77 ^ 12;
        bR[28] = (((130 + 84) - 139) + 142) ^ (((55 + 144) - 161) + 116);
        bR[29] = (245 ^ 165) ^ (210 ^ 198);
        bR[30] = (221 ^ 170) ^ (1 ^ 16);
        bR[31] = -"  ".length();
        bR[32] = (((58 + 114) - 165) + 182) ^ (((88 + 22) - 99) + 152);
        bR[33] = 51 ^ 18;
        bR[34] = -"   ".length();
        bR[35] = (-((-27273) & 28600)) & (-21073) & 574947327;
    }
}
