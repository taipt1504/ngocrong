package nro;

import javax.microedition.lcdui.Image;

/* JADX INFO: renamed from: nro.bg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bg.class */
public final class C0034bg extends cO implements InterfaceC0078cx {
    public int[][] l;
    private static int[] cy;
    public byte ac;
    public int eK;
    public int cF;
    public C0059ce[] e;
    public int cC;
    public int bC;
    public static Image J;
    public int fl;
    public static final int fm;
    public int bH;
    public long[] f;
    public int cc;
    public boolean bF = (cy[0] ^ fm) ^ fm;
    public int fk = (cy[2] ^ fm) ^ fm;
    public int fg = (cy[2] ^ fm) ^ fm;
    public int fe = (cy[2] ^ fm) ^ fm;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    public final boolean r() {
        if (this.f205do >= C0075cu.iR && this.f205do <= C0075cu.iR + C0075cu.bF && this.dq >= C0075cu.iW && this.dq <= C0075cu.iW + C0075cu.bD + ((cy[21] ^ fm) ^ fm) && this.jL != 0) {
            return (cy[0] ^ fm) ^ fm;
        }
        return (cy[1] ^ fm) ^ fm;
    }

    @Override // nro.cO
    public final void cP() {
        ((cO) this).bt = 0L;
        ((cO) this).bt = 0L;
        this.jL = (cy[0] ^ fm) ^ fm;
        this.dJ = (cy[29] ^ fm) ^ fm;
        this.dM = -this.dO;
        this.dL = (cy[1] ^ fm) ^ fm;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0034bg(int i, short s, short s2, int i2, long j, long j2) {
        byte[] bArr = new byte[(cy[3] ^ fm) ^ fm];
        bArr[(cy[1] ^ fm) ^ fm] = ((cy[2] ^ fm) ^ fm) == true ? 1 : 0;
        bArr[(cy[0] ^ fm) ^ fm] = ((cy[0] ^ fm) ^ fm) == true ? 1 : 0;
        int[][] iArr = new int[(cy[4] ^ fm) ^ fm][];
        int i3 = (cy[1] ^ fm) ^ fm;
        int[] iArr2 = new int[(cy[5] ^ fm) ^ fm];
        iArr2[(cy[1] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr2[(cy[0] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr2[(cy[3] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr2[(cy[6] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr2[(cy[7] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr2[(cy[8] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr2[(cy[9] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr2[(cy[10] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr[i3] = iArr2;
        int i4 = (cy[0] ^ fm) ^ fm;
        int[] iArr3 = new int[(cy[5] ^ fm) ^ fm];
        iArr3[(cy[1] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr3[(cy[0] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr3[(cy[3] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr3[(cy[6] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr3[(cy[7] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr3[(cy[8] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr3[(cy[9] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr3[(cy[10] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr[i4] = iArr3;
        int i5 = (cy[3] ^ fm) ^ fm;
        int[] iArr4 = new int[(cy[5] ^ fm) ^ fm];
        iArr4[(cy[1] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr4[(cy[0] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr4[(cy[3] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr4[(cy[6] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr4[(cy[7] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr4[(cy[8] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr4[(cy[9] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr4[(cy[10] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr[i5] = iArr4;
        int i6 = (cy[6] ^ fm) ^ fm;
        int[] iArr5 = new int[(cy[5] ^ fm) ^ fm];
        iArr5[(cy[1] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr5[(cy[0] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr5[(cy[3] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr5[(cy[6] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr5[(cy[7] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr5[(cy[8] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr5[(cy[9] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr5[(cy[10] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr[i6] = iArr5;
        int i7 = (cy[7] ^ fm) ^ fm;
        int[] iArr6 = new int[(cy[5] ^ fm) ^ fm];
        iArr6[(cy[1] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr6[(cy[0] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr6[(cy[3] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr6[(cy[6] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr6[(cy[7] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr6[(cy[8] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr6[(cy[9] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr6[(cy[10] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr[i7] = iArr6;
        int i8 = (cy[8] ^ fm) ^ fm;
        int[] iArr7 = new int[(cy[5] ^ fm) ^ fm];
        iArr7[(cy[1] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr7[(cy[0] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr7[(cy[3] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr7[(cy[6] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr7[(cy[7] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr7[(cy[8] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr7[(cy[9] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr7[(cy[10] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr[i8] = iArr7;
        int i9 = (cy[9] ^ fm) ^ fm;
        int[] iArr8 = new int[(cy[5] ^ fm) ^ fm];
        iArr8[(cy[1] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr8[(cy[0] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr8[(cy[3] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr8[(cy[6] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr8[(cy[7] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr8[(cy[8] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr8[(cy[9] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr8[(cy[10] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr[i9] = iArr8;
        int i10 = (cy[10] ^ fm) ^ fm;
        int[] iArr9 = new int[(cy[5] ^ fm) ^ fm];
        iArr9[(cy[1] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr9[(cy[0] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr9[(cy[3] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr9[(cy[6] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr9[(cy[7] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr9[(cy[8] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr9[(cy[9] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr9[(cy[10] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr[i10] = iArr9;
        int i11 = (cy[5] ^ fm) ^ fm;
        int[] iArr10 = new int[(cy[5] ^ fm) ^ fm];
        iArr10[(cy[1] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr10[(cy[0] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr10[(cy[3] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr10[(cy[6] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr10[(cy[7] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr10[(cy[8] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr10[(cy[9] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr10[(cy[10] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr[i11] = iArr10;
        int i12 = (cy[11] ^ fm) ^ fm;
        int[] iArr11 = new int[(cy[5] ^ fm) ^ fm];
        iArr11[(cy[1] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr11[(cy[0] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr11[(cy[3] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr11[(cy[6] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr11[(cy[7] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr11[(cy[8] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr11[(cy[9] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr11[(cy[10] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr[i12] = iArr11;
        int i13 = (cy[12] ^ fm) ^ fm;
        int[] iArr12 = new int[(cy[5] ^ fm) ^ fm];
        iArr12[(cy[1] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr12[(cy[0] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr12[(cy[3] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr12[(cy[6] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr12[(cy[7] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr12[(cy[8] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr12[(cy[9] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr12[(cy[10] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr[i13] = iArr12;
        int i14 = (cy[13] ^ fm) ^ fm;
        int[] iArr13 = new int[(cy[5] ^ fm) ^ fm];
        iArr13[(cy[1] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr13[(cy[0] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr13[(cy[3] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr13[(cy[6] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr13[(cy[7] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr13[(cy[8] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr13[(cy[9] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr13[(cy[10] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr[i14] = iArr13;
        int i15 = (cy[14] ^ fm) ^ fm;
        int[] iArr14 = new int[(cy[5] ^ fm) ^ fm];
        iArr14[(cy[1] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr14[(cy[0] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr14[(cy[3] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr14[(cy[6] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr14[(cy[7] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr14[(cy[8] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr14[(cy[9] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr14[(cy[10] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr[i15] = iArr14;
        int i16 = (cy[15] ^ fm) ^ fm;
        int[] iArr15 = new int[(cy[5] ^ fm) ^ fm];
        iArr15[(cy[1] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr15[(cy[0] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr15[(cy[3] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr15[(cy[6] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr15[(cy[7] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr15[(cy[8] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr15[(cy[9] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr15[(cy[10] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr[i16] = iArr15;
        int i17 = (cy[16] ^ fm) ^ fm;
        int[] iArr16 = new int[(cy[5] ^ fm) ^ fm];
        iArr16[(cy[1] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr16[(cy[0] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr16[(cy[3] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr16[(cy[6] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr16[(cy[7] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr16[(cy[8] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr16[(cy[9] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr16[(cy[10] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr[i17] = iArr16;
        int i18 = (cy[17] ^ fm) ^ fm;
        int[] iArr17 = new int[(cy[5] ^ fm) ^ fm];
        iArr17[(cy[1] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr17[(cy[0] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr17[(cy[3] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr17[(cy[6] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr17[(cy[7] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr17[(cy[8] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr17[(cy[9] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr17[(cy[10] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr[i18] = iArr17;
        int i19 = (cy[18] ^ fm) ^ fm;
        int[] iArr18 = new int[(cy[5] ^ fm) ^ fm];
        iArr18[(cy[1] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr18[(cy[0] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr18[(cy[3] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr18[(cy[6] ^ fm) ^ fm] = (cy[1] ^ fm) ^ fm;
        iArr18[(cy[7] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr18[(cy[8] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr18[(cy[9] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr18[(cy[10] ^ fm) ^ fm] = (cy[0] ^ fm) ^ fm;
        iArr[i19] = iArr18;
        this.l = iArr;
        this.bi = i;
        int i20 = s + ((cy[19] ^ fm) ^ fm);
        this.dS = i20;
        this.f205do = i20;
        ((cO) this).dY = s2;
        this.dq = s2;
        this.bC = this.f205do;
        this.bH = this.dq;
        this.ae = j2;
        ((cO) this).bt = j;
        this.df = i2;
        this.dB = (cy[20] ^ fm) ^ fm;
        m175if();
        if (cO.a[this.df].d == null) {
            C0014an.a().t(this.df);
        }
        this.jL = (cy[3] ^ fm) ^ fm;
        this.l = (int[][]) null;
    }

    @Override // nro.cO, nro.InterfaceC0078cx
    public final void cj() {
        if (this.jL == ((cy[8] ^ fm) ^ fm)) {
            this.jL = (cy[3] ^ fm) ^ fm;
            int i = (cy[1] ^ fm) ^ fm;
            this.dL = i;
            this.dM = i;
            this.dJ = i;
        }
    }

    @Override // nro.cO
    public final void cn() {
        try {
            this.l = (int[][]) C0064cj.d.get(String.valueOf(this.df));
            this.dI = cO.a[this.df].d.cu;
            this.dN = cO.a[this.df].d.di;
        } catch (Exception e) {
        }
    }

    public final void fi() {
        this.jL = (cy[7] ^ fm) ^ fm;
    }

    @Override // nro.cO
    public final void cv() {
    }

    @Override // nro.cO
    public final void d(C0059ce c0059ce) {
        this.s = c0059ce;
        this.dJ = (cy[1] ^ fm) ^ fm;
        this.dM = (cy[1] ^ fm) ^ fm;
        this.jL = (cy[6] ^ fm) ^ fm;
        this.cC = (cy[1] ^ fm) ^ fm;
        int i = c0059ce.gV;
        int i2 = c0059ce.gq;
        if (C0007ag.j(i - this.f205do) >= (this.dI << ((cy[0] ^ fm) ^ fm)) || C0007ag.j(i2 - this.dq) >= (this.dN << ((cy[0] ^ fm) ^ fm))) {
            this.dL = (cy[0] ^ fm) ^ fm;
            return;
        }
        if (this.f205do < i) {
            this.f205do = i - this.dI;
        } else {
            this.f205do = i + this.dI;
        }
        this.dL = (cy[1] ^ fm) ^ fm;
    }

    @Override // nro.cO
    public final void cu() {
        c(this.l[(cy[0] ^ fm) ^ fm]);
        byte b = cO.a[this.df].M;
        int iJ = b;
        if (C0007ag.j(this.f205do - this.bC) < b) {
            iJ = C0007ag.j(this.f205do - this.bC);
        }
        this.f205do += this.f205do < this.bC ? iJ : -iJ;
        this.dq = this.bH;
        if (this.f205do < this.bC) {
            this.dO = (cy[0] ^ fm) ^ fm;
        } else if (this.f205do > this.bC) {
            this.dO = (cy[2] ^ fm) ^ fm;
        }
        if (C0007ag.j(this.f205do - this.bC) <= ((cy[0] ^ fm) ^ fm)) {
            this.f205do = this.bC;
            this.jL = (cy[3] ^ fm) ^ fm;
        }
    }

    public final void a(short s, short s2) {
        if (s2 == ((cy[2] ^ fm) ^ fm)) {
            this.bC = s;
            this.jL = (cy[8] ^ fm) ^ fm;
        } else if (C0007ag.a(this.f205do, this.dq, this.bC, this.bH) > ((cy[20] ^ fm) ^ fm)) {
            this.f205do = s;
            this.dq = s2;
            this.jL = (cy[3] ^ fm) ^ fm;
        } else {
            this.bC = s;
            this.bH = s2;
            this.jL = (cy[8] ^ fm) ^ fm;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    public final void b(short s) {
        ((cO) this).f207bt = (cy[0] ^ fm) ^ fm;
        this.n = s;
    }

    @Override // nro.cO
    public final void c(int[] iArr) {
        this.cC += (cy[0] ^ fm) ^ fm;
        if (this.cC > iArr.length - ((cy[0] ^ fm) ^ fm)) {
            this.cC = (cy[1] ^ fm) ^ fm;
        }
        this.eK = iArr[this.cC];
    }

    @Override // nro.cO
    public final void cg() {
    }

    @Override // nro.cO, nro.InterfaceC0078cx
    public final int s() {
        return this.dI;
    }

    @Override // nro.cO, nro.InterfaceC0078cx
    /* JADX INFO: renamed from: t */
    public final int mo203t() {
        return this.f205do;
    }

    @Override // nro.cO
    public final void bY() {
    }

    @Override // nro.cO
    public final void d(cO cOVar) {
        this.s = null;
        this.dJ = (cy[1] ^ fm) ^ fm;
        this.dM = (cy[1] ^ fm) ^ fm;
        this.jL = (cy[6] ^ fm) ^ fm;
        this.cC = (cy[1] ^ fm) ^ fm;
        int i = cOVar.f205do;
        int i2 = cOVar.dq;
        if (C0007ag.j(i - this.f205do) >= (this.dI << ((cy[0] ^ fm) ^ fm)) || C0007ag.j(i2 - this.dq) >= (this.dN << ((cy[0] ^ fm) ^ fm))) {
            this.dL = (cy[0] ^ fm) ^ fm;
            return;
        }
        if (this.f205do < i) {
            this.f205do = i - this.dI;
        } else {
            this.f205do = i + this.dI;
        }
        this.dL = (cy[1] ^ fm) ^ fm;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    public final void cE() {
        if (this.cC == this.l[this.ac + ((cy[0] ^ fm) ^ fm)].length - ((cy[0] ^ fm) ^ fm)) {
            this.jL = (cy[3] ^ fm) ^ fm;
        }
        c(this.l[this.ac + ((cy[0] ^ fm) ^ fm)]);
        if (this.cC == this.l[(cy[17] ^ fm) ^ fm][this.ac - ((cy[0] ^ fm) ^ fm)]) {
            for (int i = (cy[1] ^ fm) ^ fm; i < this.e.length; i++) {
                this.e[i].a(this.f[i], 0L, (cy[1] ^ fm) ^ fm, (cy[1] ^ fm) ^ fm);
                C0011ak.b(this.l[(cy[18] ^ fm) ^ fm][this.ac - ((cy[0] ^ fm) ^ fm)], this.e[i].gV, this.e[i].gq, (cy[0] ^ fm) ^ fm);
            }
        }
    }

    @Override // nro.cO
    public final void bZ() {
        if (this.l == null && cO.a[this.df].d != null) {
            cn();
        }
        if (this.l == null || !n()) {
            return;
        }
        int i = (cy[1] ^ fm) ^ fm;
        this.cF = this.f205do;
        if (!C0023aw.a(this.f205do, this.dq, (cy[3] ^ fm) ^ fm)) {
            this.cc = this.dq;
            while (i < ((cy[21] ^ fm) ^ fm)) {
                i++;
                this.cc += (cy[22] ^ fm) ^ fm;
                if (C0023aw.a(this.cF, this.cc, (cy[3] ^ fm) ^ fm)) {
                    if (this.cc % ((cy[22] ^ fm) ^ fm) == 0) {
                        break;
                    }
                    this.cc -= this.cc % ((cy[22] ^ fm) ^ fm);
                    break;
                }
            }
        } else {
            this.cc = this.dq;
        }
        switch (this.jL) {
            case 0:
            case 1:
                this.cC += (cy[0] ^ fm) ^ fm;
                if (this.cC > this.l[(cy[15] ^ fm) ^ fm].length - ((cy[0] ^ fm) ^ fm)) {
                    this.cC = this.l[(cy[15] ^ fm) ^ fm].length - ((cy[0] ^ fm) ^ fm);
                }
                this.eK = this.l[(cy[15] ^ fm) ^ fm][this.cC];
                if (this.f205do != this.bC || this.dq != this.bH) {
                    this.f205do += (this.bC - this.f205do) / ((cy[7] ^ fm) ^ fm);
                    this.dq += (this.bH - this.dq) / ((cy[7] ^ fm) ^ fm);
                }
                break;
            case 2:
                c(this.l[(cy[1] ^ fm) ^ fm]);
                if (this.f205do != this.bC || this.dq != this.bH) {
                    this.f205do += (this.bC - this.f205do) / ((cy[7] ^ fm) ^ fm);
                    this.dq += (this.bH - this.dq) / ((cy[7] ^ fm) ^ fm);
                }
                break;
            case 3:
                cE();
                break;
            case 5:
                this.bg = (cy[1] ^ fm) ^ fm;
                cu();
                break;
            case 6:
                this.bg = (cy[1] ^ fm) ^ fm;
                this.dJ += (cy[0] ^ fm) ^ fm;
                this.dq += this.dJ;
                if (this.dq >= ((cO) this).dY) {
                    this.dq = ((cO) this).dY;
                    this.dJ = (cy[1] ^ fm) ^ fm;
                    this.jL = (cy[8] ^ fm) ^ fm;
                }
                break;
            case 7:
                super.bZ();
                break;
        }
    }

    @Override // nro.cO
    public final void C(aA aAVar) {
        int i;
        int i2;
        if (cO.a[this.df].d == null || this.dV) {
            return;
        }
        if (this.dZ) {
            if (((cO) this).f207bt) {
                C0020at.b(aAVar, this.n, ((cO) this).bQ, this.cn, this.dO == ((cy[0] ^ fm) ^ fm) ? (cy[1] ^ fm) ^ fm : (cy[3] ^ fm) ^ fm, (cy[23] ^ fm) ^ fm);
                return;
            } else {
                cO.a[this.df].d.c(aAVar, this.eK, ((cO) this).bQ, this.cn, this.dO == ((cy[0] ^ fm) ^ fm) ? (cy[1] ^ fm) ^ fm : (cy[0] ^ fm) ^ fm, (cy[3] ^ fm) ^ fm);
                return;
            }
        }
        if (this.bF) {
            byte b = C0023aw.U;
            if ((C0023aw.f175h < ((cy[24] ^ fm) ^ fm) || C0023aw.f175h > ((cy[25] ^ fm) ^ fm)) && C0023aw.f175h != ((cy[26] ^ fm) ^ fm) && C0023aw.f175h != ((cy[27] ^ fm) ^ fm)) {
                if (C0023aw.a(this.cF + (b / ((cy[3] ^ fm) ^ fm)), this.cc + ((cy[0] ^ fm) ^ fm), (cy[7] ^ fm) ^ fm)) {
                    aAVar.e((this.cF / b) * b, ((this.cc - ((cy[21] ^ fm) ^ fm)) / b) * b, b, (cy[20] ^ fm) ^ fm);
                } else if (C0023aw.f((this.cF - (b / ((cy[3] ^ fm) ^ fm))) / b, (this.cc + ((cy[0] ^ fm) ^ fm)) / b) == 0) {
                    aAVar.e((this.cF / b) * b, ((this.cc - ((cy[21] ^ fm) ^ fm)) / b) * b, (cy[20] ^ fm) ^ fm, (cy[20] ^ fm) ^ fm);
                } else if (C0023aw.f((this.cF + (b / ((cy[3] ^ fm) ^ fm))) / b, (this.cc + ((cy[0] ^ fm) ^ fm)) / b) == 0) {
                    aAVar.e((this.cF / b) * b, ((this.cc - ((cy[21] ^ fm) ^ fm)) / b) * b, b, (cy[20] ^ fm) ^ fm);
                } else if (C0023aw.a(this.cF - (b / ((cy[3] ^ fm) ^ fm)), this.cc + ((cy[0] ^ fm) ^ fm), (cy[5] ^ fm) ^ fm)) {
                    aAVar.e((this.cF / ((cy[22] ^ fm) ^ fm)) * b, ((this.cc - ((cy[21] ^ fm) ^ fm)) / b) * b, b, (cy[20] ^ fm) ^ fm);
                }
            }
            aAVar.a(J, this.cF, this.cc - ((cy[8] ^ fm) ^ fm), (cy[6] ^ fm) ^ fm);
            aAVar.e(C0075cu.iR, C0075cu.iW - C0073cs.cF, C0075cu.bF, C0075cu.bD + (((cy[3] ^ fm) ^ fm) * C0073cs.cF));
        }
        aAVar.g((cy[1] ^ fm) ^ fm, C0073cs.cF);
        if (((cO) this).f207bt) {
            C0020at.b(aAVar, this.n, this.f205do, this.dq - ((cy[11] ^ fm) ^ fm), this.dO == ((cy[0] ^ fm) ^ fm) ? (cy[1] ^ fm) ^ fm : (cy[3] ^ fm) ^ fm, (cy[23] ^ fm) ^ fm);
        } else {
            if (this.fe == ((cy[2] ^ fm) ^ fm)) {
                this.fe = this.dq;
            }
            if (C0023aw.a(this.f205do + ((cy[23] ^ fm) ^ fm), this.dq, (cy[7] ^ fm) ^ fm)) {
                this.fg = C0023aw.k(this.f205do + ((cy[23] ^ fm) ^ fm)) - ((cy[23] ^ fm) ^ fm);
                this.fk = C0023aw.k(this.f205do + ((cy[23] ^ fm) ^ fm));
                if (this.f205do > this.fg && this.f205do < this.fk && this.fk != ((cy[2] ^ fm) ^ fm)) {
                    this.f205do = this.fg;
                }
            }
            if (this.dq < this.fe && this.fe != ((cy[2] ^ fm) ^ fm)) {
                this.fe = this.dq;
                this.f205do += (cy[23] ^ fm) ^ fm;
            }
            if (this.dq > this.fe) {
                this.fe = this.dq;
                this.f205do -= (cy[23] ^ fm) ^ fm;
            }
            cO.a[this.df].d.c(aAVar, this.eK, this.f205do, this.dq, this.dO == ((cy[0] ^ fm) ^ fm) ? (cy[1] ^ fm) ^ fm : (cy[0] ^ fm) ^ fm, (cy[3] ^ fm) ^ fm);
        }
        aAVar.g((cy[1] ^ fm) ^ fm, -C0073cs.cF);
        if (((cO) this).bt > 0) {
            int iA = aA.a(this.bd);
            int iD = aA.d(this.bd);
            int i3 = iA;
            int i4 = this.f205do - iA;
            int i5 = (this.dq - this.dN) - ((cy[8] ^ fm) ^ fm);
            int i6 = ((iA << ((cy[0] ^ fm) ^ fm)) * this.dv) / ((cy[20] ^ fm) ^ fm);
            int i7 = i6;
            if (this.dC >= this.dv) {
                int i8 = this.dC;
                if (C0073cs.ih % ((cy[9] ^ fm) ^ fm) > ((cy[6] ^ fm) ^ fm)) {
                    int i9 = this.fl;
                    i2 = i9;
                    this.fl = i9 + ((cy[0] ^ fm) ^ fm);
                } else {
                    i2 = this.fl;
                }
                int i10 = i8 - i2;
                this.dC = i10;
                i7 = (iA * i10) / ((cy[20] ^ fm) ^ fm);
                if (this.dC <= 0) {
                    this.dC = (cy[1] ^ fm) ^ fm;
                }
                if (this.dC < this.dv) {
                    this.dC = this.dv;
                }
                if (this.fl >= ((cy[6] ^ fm) ^ fm)) {
                    this.fl = (cy[6] ^ fm) ^ fm;
                }
            }
            if (i6 > iA) {
                int i11 = i6 - iA;
                i = i11;
                if (i11 <= 0) {
                    i = (cy[1] ^ fm) ^ fm;
                }
            } else {
                i3 = i6;
                i = (cy[1] ^ fm) ^ fm;
            }
            aAVar.a(C0075cu.au, i4, i5, (cy[19] ^ fm) ^ fm);
            aAVar.a(C0075cu.au, i4 + iA, i5, (cy[19] ^ fm) ^ fm);
            aAVar.U((cy[28] ^ fm) ^ fm);
            aAVar.c(i4, i5, i7, (cy[3] ^ fm) ^ fm);
            aAVar.b(this.bd, (cy[1] ^ fm) ^ fm, (cy[1] ^ fm) ^ fm, i3, iD, (cy[1] ^ fm) ^ fm, i4, i5, (cy[19] ^ fm) ^ fm);
            aAVar.b(this.bd, (cy[1] ^ fm) ^ fm, (cy[1] ^ fm) ^ fm, i, iD, (cy[1] ^ fm) ^ fm, i4 + iA, i5, (cy[19] ^ fm) ^ fm);
        }
    }

    @Override // nro.cO
    public final void cY() {
        if (this.hD != 0) {
            this.hD = (cy[1] ^ fm) ^ fm;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    public final boolean n() {
        return this.jL != 0 ? (cy[0] ^ fm) ^ fm : (cy[1] ^ fm) ^ fm;
    }

    static {
        fk();
        J = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\u0014\u0000\u0004\u0016\u0000\u001f7\u0007\u0000F\u0015\u001c\b"));
        bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u001f\u0000\n=>I\u0018\u000b\u0015"));
        fm = cy[30];
    }

    public final void a(C0059ce[] c0059ceArr, long[] jArr, byte b, byte b2) {
        this.e = c0059ceArr;
        this.f = jArr;
        this.ac = b;
        this.dO = b2;
        this.jL = (cy[6] ^ fm) ^ fm;
        if (this.f205do == this.bC && this.dq == this.bH) {
            return;
        }
        this.f205do += (this.bC - this.f205do) / ((cy[7] ^ fm) ^ fm);
        this.dq += (this.bH - this.dq) / ((cy[7] ^ fm) ^ fm);
    }

    public final void fj() {
        this.jL = (cy[1] ^ fm) ^ fm;
    }

    @Override // nro.cO, nro.InterfaceC0078cx
    /* JADX INFO: renamed from: u */
    public final int mo200u() {
        return this.dq;
    }

    @Override // nro.cO, nro.InterfaceC0078cx
    /* JADX INFO: renamed from: r */
    public final int mo44r() {
        return this.dN;
    }

    private static void fk() {
        cy = new int[31];
        cy[0] = " ".length();
        cy[1] = (200 ^ 155) & ((88 ^ 11) ^ (-1));
        cy[2] = -" ".length();
        cy[3] = "  ".length();
        cy[4] = (8 ^ 113) ^ (109 ^ 5);
        cy[5] = 100 ^ 108;
        cy[6] = "   ".length();
        cy[7] = (102 ^ 109) ^ (142 ^ 129);
        cy[8] = 69 ^ 64;
        cy[9] = 93 ^ 91;
        cy[10] = 137 ^ 142;
        cy[11] = 51 ^ 58;
        cy[12] = (214 ^ 199) ^ (181 ^ 174);
        cy[13] = 53 ^ 62;
        cy[14] = (((45 + 127) - 154) + 136) ^ (((102 + 35) - 29) + 42);
        cy[15] = (139 ^ 161) ^ (90 ^ 125);
        cy[16] = 60 ^ 50;
        cy[17] = (173 ^ 176) ^ (7 ^ 21);
        cy[18] = (195 ^ 171) ^ (47 ^ 87);
        cy[19] = 112 ^ 100;
        cy[20] = (154 ^ 129) ^ (((126 + 66) - 67) + 2);
        cy[21] = 33 ^ 63;
        cy[22] = (((104 + 102) - 106) + 58) ^ (((13 + 92) - 28) + 57);
        cy[23] = (((111 + 138) - 168) + 69) ^ (((138 + 28) - 122) + 139);
        cy[24] = 125 ^ 15;
        cy[25] = (((76 + 165) - 206) + 172) ^ (((159 + 59) - 176) + 141);
        cy[26] = ((29 + 70) - 94) + 122;
        cy[27] = ((77 + 125) - 89) + 15;
        cy[28] = (-" ".length()) & (-1) & 16777215;
        cy[29] = -"   ".length();
        cy[30] = (-((-14548) & 32251)) & (-4633) & 574947263;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    public final void Z() {
        ((cO) this).f207bt = (cy[1] ^ fm) ^ fm;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO
    /* JADX INFO: renamed from: s */
    public final boolean mo45s() {
        return (this.bB || this.aK > 0) ? (cy[0] ^ fm) ^ fm : (cy[1] ^ fm) ^ fm;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cO, nro.InterfaceC0078cx
    public final boolean p() {
        return (this.jL == 0 || this.jL == ((cy[0] ^ fm) ^ fm)) ? (cy[0] ^ fm) ^ fm : (cy[1] ^ fm) ^ fm;
    }
}
