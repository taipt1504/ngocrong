package nro;

import java.io.InputStream;

/* JADX INFO: renamed from: nro.co, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/co.class */
public final class C0069co {
    public int[] dP;
    public static final int ib;
    public int[] dV;
    public int dn;
    public int bF;
    public static cT y;
    public int bu;
    public C0059ce p;
    public int bH;
    public int[] dW;
    public int bB;
    public int bC;
    public int bD;
    public int di;
    public boolean bm;
    public static cT J;
    public int cJ;
    public boolean cN;
    public static cT T;
    public boolean be;
    public int dS;
    private static int[] dX;
    public int[] dY;
    public int dJ;
    public long ae;
    public int cu;
    public int dM;
    public int[] dZ;
    public short[] n;
    public int dL;
    public static cT U;

    public static C0070cp a(int i) {
        for (int i2 = (dX[0] ^ ib) ^ ib; i2 < U.size(); i2++) {
            C0070cp c0070cp = (C0070cp) U.elementAt(i2);
            if (c0070cp.bF == i) {
                return c0070cp;
            }
        }
        return null;
    }

    public final void g(aA aAVar, int i, int i2) {
        if (!j() || a(this.bC).K == null) {
            return;
        }
        a(this.bC).c(aAVar, this.dJ, this.cu + i, this.di + i2, this.dn, this.cJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void he() {
        try {
            if (this.bC >= ((dX[15] ^ ib) ^ ib) && this.bC <= ((dX[16] ^ ib) ^ ib)) {
                if (this.bC == ((dX[15] ^ ib) ^ ib)) {
                    this.dJ = this.dY[this.bD];
                }
                if (this.bC == ((dX[22] ^ ib) ^ ib)) {
                    this.dJ = this.dV[this.bD];
                }
                if (this.bC == ((dX[23] ^ ib) ^ ib)) {
                    this.dJ = this.dZ[this.bD];
                }
                if (this.bC == ((dX[24] ^ ib) ^ ib)) {
                    this.dJ = this.dW[this.bD];
                }
                if (this.bC == ((dX[16] ^ ib) ^ ib)) {
                    this.dJ = this.dP[this.bD];
                }
                this.bD += (dX[7] ^ ib) ^ ib;
                if (this.bD > this.dY.length - ((dX[7] ^ ib) ^ ib)) {
                    this.bD = (dX[0] ^ ib) ^ ib;
                    return;
                }
                return;
            }
            if (a(this.bC) == null || a(this.bC).K == null) {
                return;
            }
            if (this.bH == ((dX[8] ^ ib) ^ ib)) {
                C0070cp c0070cpA = a(this.bC);
                int i = this.p.hw;
                if (i >= c0070cpA.d.length) {
                    i = (dX[0] ^ ib) ^ ib;
                }
                this.n = c0070cpA.d[i] == null ? new short[(dX[7] ^ ib) ^ ib] : c0070cpA.d[i];
            } else {
                this.n = a(this.bC).g;
            }
            if (this.n != null) {
                if (!this.cN) {
                    this.cN = (dX[7] ^ ib) ^ ib;
                    int length = this.n.length - ((dX[7] ^ ib) ^ ib);
                    if (length > 0 && this.bH != ((dX[7] ^ ib) ^ ib)) {
                        this.bD = C0007ag.e((dX[0] ^ ib) ^ ib, length);
                    }
                    if (this.bH == 0) {
                        this.bD = C0007ag.e(this.bB, this.bF);
                    }
                }
                switch (this.bH) {
                    case 0:
                        if (C0007ag.a(this.cu - ((dX[25] ^ ib) ^ ib), this.di - ((dX[25] ^ ib) ^ ib), (dX[18] ^ ib) ^ ib, (dX[18] ^ ib) ^ ib, C0059ce.m206c().gV, C0059ce.m206c().gq) && this.bD > this.bB && this.bD < this.bF) {
                            if (this.bD < this.bF) {
                                this.bD = this.bF;
                            }
                            this.be = (dX[7] ^ ib) ^ ib;
                        }
                        if (!this.be) {
                            this.bD += (dX[7] ^ ib) ^ ib;
                            if (this.bD == this.bF) {
                                this.bD = this.bB;
                            }
                        } else if (this.bD < this.n.length) {
                            this.bD += (dX[7] ^ ib) ^ ib;
                        }
                        break;
                    case 1:
                    case 3:
                        if (this.bD < this.n.length) {
                            this.bD += (dX[7] ^ ib) ^ ib;
                        }
                        break;
                    case 2:
                        if (this.bD < this.n.length) {
                            this.bD += (dX[7] ^ ib) ^ ib;
                        }
                        this.dS += (dX[7] ^ ib) ^ ib;
                        if (this.dS == this.dL) {
                            this.dS = (dX[0] ^ ib) ^ ib;
                            this.dn = C0007ag.e((dX[0] ^ ib) ^ ib, (dX[4] ^ ib) ^ ib);
                        }
                        break;
                    case 4:
                        this.cu = this.p.gV;
                        this.di = this.p.gq;
                        if (this.bD < this.n.length) {
                            this.bD += (dX[7] ^ ib) ^ ib;
                        }
                        break;
                    case 5:
                        this.dn = this.p.f275bU == ((dX[7] ^ ib) ^ ib) ? (dX[0] ^ ib) ^ ib : (dX[7] ^ ib) ^ ib;
                        if (this.p.f275bU == ((dX[7] ^ ib) ^ ib)) {
                            this.cu = this.p.gV - ((dX[26] ^ ib) ^ ib);
                        } else {
                            this.cu = this.p.gV + ((dX[26] ^ ib) ^ ib);
                        }
                        if (this.p.f244ar == 0) {
                            this.di = this.p.gq - ((dX[27] ^ ib) ^ ib);
                        } else {
                            this.di = this.p.gq - ((dX[28] ^ ib) ^ ib);
                        }
                        if (this.bD < this.n.length) {
                            this.bD += (dX[7] ^ ib) ^ ib;
                        }
                        break;
                }
                if (this.bD <= this.n.length - ((dX[7] ^ ib) ^ ib)) {
                    this.dJ = this.n[this.bD];
                }
            }
            if (this.bD < this.n.length - ((dX[7] ^ ib) ^ ib)) {
                this.bm = (dX[7] ^ ib) ^ ib;
                return;
            }
            if (this.bH == 0 || this.bH == ((dX[9] ^ ib) ^ ib)) {
                this.bm = (dX[0] ^ ib) ^ ib;
            }
            if (this.dL == ((dX[5] ^ ib) ^ ib)) {
                C0068cn.s.removeElement(this);
            }
            if (this.bH == ((dX[4] ^ ib) ^ ib)) {
                this.bD = (dX[0] ^ ib) ^ ib;
                return;
            }
            if (this.bH == ((dX[7] ^ ib) ^ ib) && this.dM == ((dX[7] ^ ib) ^ ib)) {
                this.bm = (dX[0] ^ ib) ^ ib;
            }
            if (this.bH == ((dX[10] ^ ib) ^ ib) || this.bH == ((dX[8] ^ ib) ^ ib)) {
                if (this.dM == ((dX[5] ^ ib) ^ ib)) {
                    this.bD = (dX[0] ^ ib) ^ ib;
                    return;
                }
                this.dS += (dX[7] ^ ib) ^ ib;
                if (this.dS == this.dL) {
                    this.dS = (dX[0] ^ ib) ^ ib;
                    this.dM -= (dX[7] ^ ib) ^ ib;
                    this.bD = (dX[0] ^ ib) ^ ib;
                    if (this.dM == 0) {
                        this.p.j((dX[0] ^ ib) ^ ib, this.bC);
                        return;
                    }
                    return;
                }
                return;
            }
            this.be = (dX[0] ^ ib) ^ ib;
            if (this.dM == ((dX[5] ^ ib) ^ ib)) {
                this.dS += (dX[7] ^ ib) ^ ib;
                this.bD = (dX[0] ^ ib) ^ ib;
                if (this.dS == this.dL) {
                    this.dS = (dX[0] ^ ib) ^ ib;
                    if (this.dL > ((dX[7] ^ ib) ^ ib)) {
                        this.dn = C0007ag.e((dX[0] ^ ib) ^ ib, (dX[4] ^ ib) ^ ib);
                        return;
                    }
                    return;
                }
                return;
            }
            this.dS += (dX[7] ^ ib) ^ ib;
            this.bD = (dX[0] ^ ib) ^ ib;
            if (this.dS == this.dL) {
                this.dS = (dX[0] ^ ib) ^ ib;
                this.dM -= (dX[7] ^ ib) ^ ib;
                if (this.dM == 0) {
                    C0068cn.s.removeElement(this);
                }
            }
        } catch (Exception e) {
            System.out.println(new StringBuffer().append(Y.b("\r\u0007\u001cGH \u0014\t\r\u0016\u001aI\u001d\u0015\u0016\u000e\u001c\u0010TG")).append(this.bC).append(Y.b("HU")).append(this.bH).toString());
            e.printStackTrace();
            C0068cn.s.removeElement(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0069co() {
        this.bm = (dX[7] ^ ib) ^ ib;
        this.bu = (dX[0] ^ ib) ^ ib;
        this.dn = (dX[0] ^ ib) ^ ib;
        this.ae = 0L;
        int[] iArr = new int[(dX[6] ^ ib) ^ ib];
        iArr[(dX[0] ^ ib) ^ ib] = (dX[0] ^ ib) ^ ib;
        iArr[(dX[7] ^ ib) ^ ib] = (dX[0] ^ ib) ^ ib;
        iArr[(dX[4] ^ ib) ^ ib] = (dX[0] ^ ib) ^ ib;
        iArr[(dX[9] ^ ib) ^ ib] = (dX[0] ^ ib) ^ ib;
        iArr[(dX[10] ^ ib) ^ ib] = (dX[0] ^ ib) ^ ib;
        iArr[(dX[8] ^ ib) ^ ib] = (dX[7] ^ ib) ^ ib;
        iArr[(dX[11] ^ ib) ^ ib] = (dX[7] ^ ib) ^ ib;
        iArr[(dX[12] ^ ib) ^ ib] = (dX[7] ^ ib) ^ ib;
        iArr[(dX[13] ^ ib) ^ ib] = (dX[7] ^ ib) ^ ib;
        iArr[(dX[14] ^ ib) ^ ib] = (dX[7] ^ ib) ^ ib;
        this.dY = iArr;
        int[] iArr2 = new int[(dX[6] ^ ib) ^ ib];
        iArr2[(dX[0] ^ ib) ^ ib] = (dX[4] ^ ib) ^ ib;
        iArr2[(dX[7] ^ ib) ^ ib] = (dX[4] ^ ib) ^ ib;
        iArr2[(dX[4] ^ ib) ^ ib] = (dX[4] ^ ib) ^ ib;
        iArr2[(dX[9] ^ ib) ^ ib] = (dX[4] ^ ib) ^ ib;
        iArr2[(dX[10] ^ ib) ^ ib] = (dX[4] ^ ib) ^ ib;
        iArr2[(dX[8] ^ ib) ^ ib] = (dX[9] ^ ib) ^ ib;
        iArr2[(dX[11] ^ ib) ^ ib] = (dX[9] ^ ib) ^ ib;
        iArr2[(dX[12] ^ ib) ^ ib] = (dX[9] ^ ib) ^ ib;
        iArr2[(dX[13] ^ ib) ^ ib] = (dX[9] ^ ib) ^ ib;
        iArr2[(dX[14] ^ ib) ^ ib] = (dX[9] ^ ib) ^ ib;
        this.dV = iArr2;
        int[] iArr3 = new int[(dX[6] ^ ib) ^ ib];
        iArr3[(dX[0] ^ ib) ^ ib] = (dX[10] ^ ib) ^ ib;
        iArr3[(dX[7] ^ ib) ^ ib] = (dX[10] ^ ib) ^ ib;
        iArr3[(dX[4] ^ ib) ^ ib] = (dX[10] ^ ib) ^ ib;
        iArr3[(dX[9] ^ ib) ^ ib] = (dX[10] ^ ib) ^ ib;
        iArr3[(dX[10] ^ ib) ^ ib] = (dX[10] ^ ib) ^ ib;
        iArr3[(dX[8] ^ ib) ^ ib] = (dX[8] ^ ib) ^ ib;
        iArr3[(dX[11] ^ ib) ^ ib] = (dX[8] ^ ib) ^ ib;
        iArr3[(dX[12] ^ ib) ^ ib] = (dX[8] ^ ib) ^ ib;
        iArr3[(dX[13] ^ ib) ^ ib] = (dX[8] ^ ib) ^ ib;
        iArr3[(dX[14] ^ ib) ^ ib] = (dX[8] ^ ib) ^ ib;
        this.dZ = iArr3;
        int[] iArr4 = new int[(dX[6] ^ ib) ^ ib];
        iArr4[(dX[0] ^ ib) ^ ib] = (dX[11] ^ ib) ^ ib;
        iArr4[(dX[7] ^ ib) ^ ib] = (dX[11] ^ ib) ^ ib;
        iArr4[(dX[4] ^ ib) ^ ib] = (dX[11] ^ ib) ^ ib;
        iArr4[(dX[9] ^ ib) ^ ib] = (dX[11] ^ ib) ^ ib;
        iArr4[(dX[10] ^ ib) ^ ib] = (dX[11] ^ ib) ^ ib;
        iArr4[(dX[8] ^ ib) ^ ib] = (dX[12] ^ ib) ^ ib;
        iArr4[(dX[11] ^ ib) ^ ib] = (dX[12] ^ ib) ^ ib;
        iArr4[(dX[12] ^ ib) ^ ib] = (dX[12] ^ ib) ^ ib;
        iArr4[(dX[13] ^ ib) ^ ib] = (dX[12] ^ ib) ^ ib;
        iArr4[(dX[14] ^ ib) ^ ib] = (dX[12] ^ ib) ^ ib;
        this.dW = iArr4;
        int[] iArr5 = new int[(dX[6] ^ ib) ^ ib];
        iArr5[(dX[0] ^ ib) ^ ib] = (dX[13] ^ ib) ^ ib;
        iArr5[(dX[7] ^ ib) ^ ib] = (dX[13] ^ ib) ^ ib;
        iArr5[(dX[4] ^ ib) ^ ib] = (dX[13] ^ ib) ^ ib;
        iArr5[(dX[9] ^ ib) ^ ib] = (dX[13] ^ ib) ^ ib;
        iArr5[(dX[10] ^ ib) ^ ib] = (dX[13] ^ ib) ^ ib;
        iArr5[(dX[8] ^ ib) ^ ib] = (dX[14] ^ ib) ^ ib;
        iArr5[(dX[11] ^ ib) ^ ib] = (dX[14] ^ ib) ^ ib;
        iArr5[(dX[12] ^ ib) ^ ib] = (dX[14] ^ ib) ^ ib;
        iArr5[(dX[13] ^ ib) ^ ib] = (dX[14] ^ ib) ^ ib;
        iArr5[(dX[14] ^ ib) ^ ib] = (dX[14] ^ ib) ^ ib;
        this.dP = iArr5;
        this.cN = (dX[0] ^ ib) ^ ib;
    }

    static {
        hf();
        U = new cT(Y.b("\u001e0\b\u0001,\u0004\u0006\u000e"));
        y = new cT(Y.b("\u001e9\u000f\u0014\u001c \u0014\t"));
        J = new cT(Y.b("\u001e;\u000b\u0010-\u0003\u0014"));
        T = new cT(Y.b("\u001e\u0011\u0001\u0010\u0004\n\u0013\u000b-\u0013\b"));
        ib = dX[29];
    }

    public static void p(int i) {
        for (int i2 = (dX[0] ^ ib) ^ ib; i2 < U.size(); i2++) {
            C0070cp c0070cp = (C0070cp) U.elementAt(i2);
            if (c0070cp.bF == i) {
                U.removeElement(c0070cp);
                return;
            }
        }
    }

    public static void d(C0059ce c0059ce) {
        for (int i = (dX[0] ^ ib) ^ ib; i < ((dX[1] ^ ib) ^ ib); i++) {
            c0059ce.j((dX[0] ^ ib) ^ ib, i + ((dX[2] ^ ib) ^ ib));
        }
        if (c0059ce.f261bY < ((dX[2] ^ ib) ^ ib) || c0059ce.f261bY >= ((dX[3] ^ ib) ^ ib)) {
            return;
        }
        C0069co c0069co = new C0069co(c0059ce.f261bY, c0059ce, (dX[4] ^ ib) ^ ib, (dX[5] ^ ib) ^ ib, (dX[6] ^ ib) ^ ib, ((dX[7] ^ ib) ^ ib) == true ? (byte) 1 : (byte) 0);
        c0069co.bH = (dX[8] ^ ib) ^ ib;
        c0059ce.a(c0069co);
    }

    public final void af(aA aAVar) {
        if (D.N || !j() || a(this.bC) == null || a(this.bC).K == null) {
            return;
        }
        try {
            a(this.bC).c(aAVar, this.dJ, this.cu, this.di, this.dn, this.cJ);
        } catch (Exception e) {
            C0007ag.k(new StringBuffer().append(Y.b("-\u0013\b\u0002\u000b\u0011R")).append(this.bC).append(Y.b("H\u0010\u001c\u0015H\u0004\u0006O\u000e\u0007\u000f\n\rE")).append(this.dJ).append(Y.b("H\u0003\u0007\u0013\u001a\fR")).append(this.cu).append(Y.b("7")).append(this.di).append(Y.b("HUN")).append(this.cJ).toString());
            e.printStackTrace();
        }
    }

    public boolean j() {
        return this.bm;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0069co(int i, int i2, int i3, int i4, int i5, int i6) {
        this.bm = (dX[7] ^ ib) ^ ib;
        this.bu = (dX[0] ^ ib) ^ ib;
        this.dn = (dX[0] ^ ib) ^ ib;
        this.ae = 0L;
        int[] iArr = new int[(dX[6] ^ ib) ^ ib];
        iArr[(dX[0] ^ ib) ^ ib] = (dX[0] ^ ib) ^ ib;
        iArr[(dX[7] ^ ib) ^ ib] = (dX[0] ^ ib) ^ ib;
        iArr[(dX[4] ^ ib) ^ ib] = (dX[0] ^ ib) ^ ib;
        iArr[(dX[9] ^ ib) ^ ib] = (dX[0] ^ ib) ^ ib;
        iArr[(dX[10] ^ ib) ^ ib] = (dX[0] ^ ib) ^ ib;
        iArr[(dX[8] ^ ib) ^ ib] = (dX[7] ^ ib) ^ ib;
        iArr[(dX[11] ^ ib) ^ ib] = (dX[7] ^ ib) ^ ib;
        iArr[(dX[12] ^ ib) ^ ib] = (dX[7] ^ ib) ^ ib;
        iArr[(dX[13] ^ ib) ^ ib] = (dX[7] ^ ib) ^ ib;
        iArr[(dX[14] ^ ib) ^ ib] = (dX[7] ^ ib) ^ ib;
        this.dY = iArr;
        int[] iArr2 = new int[(dX[6] ^ ib) ^ ib];
        iArr2[(dX[0] ^ ib) ^ ib] = (dX[4] ^ ib) ^ ib;
        iArr2[(dX[7] ^ ib) ^ ib] = (dX[4] ^ ib) ^ ib;
        iArr2[(dX[4] ^ ib) ^ ib] = (dX[4] ^ ib) ^ ib;
        iArr2[(dX[9] ^ ib) ^ ib] = (dX[4] ^ ib) ^ ib;
        iArr2[(dX[10] ^ ib) ^ ib] = (dX[4] ^ ib) ^ ib;
        iArr2[(dX[8] ^ ib) ^ ib] = (dX[9] ^ ib) ^ ib;
        iArr2[(dX[11] ^ ib) ^ ib] = (dX[9] ^ ib) ^ ib;
        iArr2[(dX[12] ^ ib) ^ ib] = (dX[9] ^ ib) ^ ib;
        iArr2[(dX[13] ^ ib) ^ ib] = (dX[9] ^ ib) ^ ib;
        iArr2[(dX[14] ^ ib) ^ ib] = (dX[9] ^ ib) ^ ib;
        this.dV = iArr2;
        int[] iArr3 = new int[(dX[6] ^ ib) ^ ib];
        iArr3[(dX[0] ^ ib) ^ ib] = (dX[10] ^ ib) ^ ib;
        iArr3[(dX[7] ^ ib) ^ ib] = (dX[10] ^ ib) ^ ib;
        iArr3[(dX[4] ^ ib) ^ ib] = (dX[10] ^ ib) ^ ib;
        iArr3[(dX[9] ^ ib) ^ ib] = (dX[10] ^ ib) ^ ib;
        iArr3[(dX[10] ^ ib) ^ ib] = (dX[10] ^ ib) ^ ib;
        iArr3[(dX[8] ^ ib) ^ ib] = (dX[8] ^ ib) ^ ib;
        iArr3[(dX[11] ^ ib) ^ ib] = (dX[8] ^ ib) ^ ib;
        iArr3[(dX[12] ^ ib) ^ ib] = (dX[8] ^ ib) ^ ib;
        iArr3[(dX[13] ^ ib) ^ ib] = (dX[8] ^ ib) ^ ib;
        iArr3[(dX[14] ^ ib) ^ ib] = (dX[8] ^ ib) ^ ib;
        this.dZ = iArr3;
        int[] iArr4 = new int[(dX[6] ^ ib) ^ ib];
        iArr4[(dX[0] ^ ib) ^ ib] = (dX[11] ^ ib) ^ ib;
        iArr4[(dX[7] ^ ib) ^ ib] = (dX[11] ^ ib) ^ ib;
        iArr4[(dX[4] ^ ib) ^ ib] = (dX[11] ^ ib) ^ ib;
        iArr4[(dX[9] ^ ib) ^ ib] = (dX[11] ^ ib) ^ ib;
        iArr4[(dX[10] ^ ib) ^ ib] = (dX[11] ^ ib) ^ ib;
        iArr4[(dX[8] ^ ib) ^ ib] = (dX[12] ^ ib) ^ ib;
        iArr4[(dX[11] ^ ib) ^ ib] = (dX[12] ^ ib) ^ ib;
        iArr4[(dX[12] ^ ib) ^ ib] = (dX[12] ^ ib) ^ ib;
        iArr4[(dX[13] ^ ib) ^ ib] = (dX[12] ^ ib) ^ ib;
        iArr4[(dX[14] ^ ib) ^ ib] = (dX[12] ^ ib) ^ ib;
        this.dW = iArr4;
        int[] iArr5 = new int[(dX[6] ^ ib) ^ ib];
        iArr5[(dX[0] ^ ib) ^ ib] = (dX[13] ^ ib) ^ ib;
        iArr5[(dX[7] ^ ib) ^ ib] = (dX[13] ^ ib) ^ ib;
        iArr5[(dX[4] ^ ib) ^ ib] = (dX[13] ^ ib) ^ ib;
        iArr5[(dX[9] ^ ib) ^ ib] = (dX[13] ^ ib) ^ ib;
        iArr5[(dX[10] ^ ib) ^ ib] = (dX[13] ^ ib) ^ ib;
        iArr5[(dX[8] ^ ib) ^ ib] = (dX[14] ^ ib) ^ ib;
        iArr5[(dX[11] ^ ib) ^ ib] = (dX[14] ^ ib) ^ ib;
        iArr5[(dX[12] ^ ib) ^ ib] = (dX[14] ^ ib) ^ ib;
        iArr5[(dX[13] ^ ib) ^ ib] = (dX[14] ^ ib) ^ ib;
        iArr5[(dX[14] ^ ib) ^ ib] = (dX[14] ^ ib) ^ ib;
        this.dP = iArr5;
        this.cN = (dX[0] ^ ib) ^ ib;
        this.cu = i2;
        this.di = i3;
        this.bC = i;
        this.cJ = i4;
        this.dM = i5;
        this.dL = i6;
        if (a(i) == null) {
            C0070cp c0070cp = new C0070cp();
            c0070cp.bF = i;
            if (i >= ((dX[15] ^ ib) ^ ib) && i <= ((dX[16] ^ ib) ^ ib)) {
                i = (dX[17] ^ ib) ^ ib;
            }
            String string = new StringBuffer().append(Y.b("G\r")).append(aA.bH).append(Y.b("G\u0010\b\u0001\r\u0006\u0006\u000b\t\u0001\u000fH")).append(i).append(Y.b("G\u0011\u000f\u0013\t")).toString();
            InputStream inputStreamB = null;
            try {
                inputStreamB = aD.b(string);
            } catch (Exception e) {
            }
            if (inputStreamB == null) {
                C0014an.a().b((short) i);
            } else {
                if (i <= ((dX[18] ^ ib) ^ ib) || i >= ((dX[19] ^ ib) ^ ib)) {
                    c0070cp.y(string);
                } else {
                    c0070cp.x(string);
                }
                c0070cp.K = bQ.b(new StringBuffer().append(Y.b("G\u0010\b\u0001\r\u0006\u0006\u000b\t\u0001\u000fH")).append(i).append(Y.b("G\u001c\u0003\u0000F\u0015\u001c\b")).toString());
            }
            U.addElement(c0070cp);
            if (y.size() > ((dX[21] ^ ib) ^ ib)) {
                p(Integer.parseInt((String) y.elementAt((dX[0] ^ ib) ^ ib)));
                y.removeElementAt((dX[0] ^ ib) ^ ib);
            }
            y.addElement(String.valueOf(this.bC));
        }
        this.bB = (dX[5] ^ ib) ^ ib;
        this.bF = (dX[5] ^ ib) ^ ib;
        if (i == ((dX[20] ^ ib) ^ ib)) {
            this.bH = (dX[8] ^ ib) ^ ib;
        } else {
            this.bH = (dX[7] ^ ib) ^ ib;
        }
        if (c(String.valueOf(this.bC))) {
            return;
        }
        J.addElement(String.valueOf(this.bC));
    }

    private static void hf() {
        dX = new int[30];
        dX[0] = (136 ^ 199) & ((40 ^ 103) ^ (-1));
        dX[1] = (-((-9991) & 30623)) & (-8257) & 30687;
        dX[2] = ((135 + 84) - 162) + 144;
        dX[3] = (-((-8389) & 28911)) & (-8193) & 30714;
        dX[4] = "  ".length();
        dX[5] = -" ".length();
        dX[6] = 119 ^ 125;
        dX[7] = " ".length();
        dX[8] = (2 ^ 127) ^ (237 ^ 149);
        dX[9] = "   ".length();
        dX[10] = (91 ^ 62) ^ (98 ^ 3);
        dX[11] = (24 ^ 83) ^ (209 ^ 156);
        dX[12] = (((114 + 6) - 114) + 149) ^ (((153 + 116) - 219) + 106);
        dX[13] = 177 ^ 185;
        dX[14] = (((156 + 17) - 169) + 170) ^ (((68 + 35) - 91) + 155);
        dX[15] = (((141 + 173) - 167) + 44) ^ (((66 + 41) - (-39)) + 3);
        dX[16] = (109 ^ 26) ^ (252 ^ 165);
        dX[17] = 0 ^ 106;
        dX[18] = (76 ^ 85) ^ (60 ^ 65);
        dX[19] = ((174 + 191) - 228) + 63;
        dX[20] = 248 ^ 182;
        dX[21] = 178 ^ 166;
        dX[22] = (((33 + 145) - 23) + 7) ^ (((125 + 74) - 197) + 135);
        dX[23] = 78 ^ 98;
        dX[24] = 1 ^ 44;
        dX[25] = (18 ^ 100) ^ (15 ^ 75);
        dX[26] = 109 ^ 98;
        dX[27] = (169 ^ 149) ^ (26 ^ 63);
        dX[28] = (17 ^ 28) ^ (94 ^ 112);
        dX[29] = (-17200) & 574942127;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean c(String str) {
        for (int i = (dX[0] ^ ib) ^ ib; i < J.size(); i++) {
            if (((String) J.elementAt(i)).equals(str)) {
                return (dX[7] ^ ib) ^ ib;
            }
        }
        return (dX[0] ^ ib) ^ ib;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0069co(int i, C0059ce c0059ce, int i2, int i3, int i4, byte b) {
        this.bm = (dX[7] ^ ib) ^ ib;
        this.bu = (dX[0] ^ ib) ^ ib;
        this.dn = (dX[0] ^ ib) ^ ib;
        this.ae = 0L;
        int[] iArr = new int[(dX[6] ^ ib) ^ ib];
        iArr[(dX[0] ^ ib) ^ ib] = (dX[0] ^ ib) ^ ib;
        iArr[(dX[7] ^ ib) ^ ib] = (dX[0] ^ ib) ^ ib;
        iArr[(dX[4] ^ ib) ^ ib] = (dX[0] ^ ib) ^ ib;
        iArr[(dX[9] ^ ib) ^ ib] = (dX[0] ^ ib) ^ ib;
        iArr[(dX[10] ^ ib) ^ ib] = (dX[0] ^ ib) ^ ib;
        iArr[(dX[8] ^ ib) ^ ib] = (dX[7] ^ ib) ^ ib;
        iArr[(dX[11] ^ ib) ^ ib] = (dX[7] ^ ib) ^ ib;
        iArr[(dX[12] ^ ib) ^ ib] = (dX[7] ^ ib) ^ ib;
        iArr[(dX[13] ^ ib) ^ ib] = (dX[7] ^ ib) ^ ib;
        iArr[(dX[14] ^ ib) ^ ib] = (dX[7] ^ ib) ^ ib;
        this.dY = iArr;
        int[] iArr2 = new int[(dX[6] ^ ib) ^ ib];
        iArr2[(dX[0] ^ ib) ^ ib] = (dX[4] ^ ib) ^ ib;
        iArr2[(dX[7] ^ ib) ^ ib] = (dX[4] ^ ib) ^ ib;
        iArr2[(dX[4] ^ ib) ^ ib] = (dX[4] ^ ib) ^ ib;
        iArr2[(dX[9] ^ ib) ^ ib] = (dX[4] ^ ib) ^ ib;
        iArr2[(dX[10] ^ ib) ^ ib] = (dX[4] ^ ib) ^ ib;
        iArr2[(dX[8] ^ ib) ^ ib] = (dX[9] ^ ib) ^ ib;
        iArr2[(dX[11] ^ ib) ^ ib] = (dX[9] ^ ib) ^ ib;
        iArr2[(dX[12] ^ ib) ^ ib] = (dX[9] ^ ib) ^ ib;
        iArr2[(dX[13] ^ ib) ^ ib] = (dX[9] ^ ib) ^ ib;
        iArr2[(dX[14] ^ ib) ^ ib] = (dX[9] ^ ib) ^ ib;
        this.dV = iArr2;
        int[] iArr3 = new int[(dX[6] ^ ib) ^ ib];
        iArr3[(dX[0] ^ ib) ^ ib] = (dX[10] ^ ib) ^ ib;
        iArr3[(dX[7] ^ ib) ^ ib] = (dX[10] ^ ib) ^ ib;
        iArr3[(dX[4] ^ ib) ^ ib] = (dX[10] ^ ib) ^ ib;
        iArr3[(dX[9] ^ ib) ^ ib] = (dX[10] ^ ib) ^ ib;
        iArr3[(dX[10] ^ ib) ^ ib] = (dX[10] ^ ib) ^ ib;
        iArr3[(dX[8] ^ ib) ^ ib] = (dX[8] ^ ib) ^ ib;
        iArr3[(dX[11] ^ ib) ^ ib] = (dX[8] ^ ib) ^ ib;
        iArr3[(dX[12] ^ ib) ^ ib] = (dX[8] ^ ib) ^ ib;
        iArr3[(dX[13] ^ ib) ^ ib] = (dX[8] ^ ib) ^ ib;
        iArr3[(dX[14] ^ ib) ^ ib] = (dX[8] ^ ib) ^ ib;
        this.dZ = iArr3;
        int[] iArr4 = new int[(dX[6] ^ ib) ^ ib];
        iArr4[(dX[0] ^ ib) ^ ib] = (dX[11] ^ ib) ^ ib;
        iArr4[(dX[7] ^ ib) ^ ib] = (dX[11] ^ ib) ^ ib;
        iArr4[(dX[4] ^ ib) ^ ib] = (dX[11] ^ ib) ^ ib;
        iArr4[(dX[9] ^ ib) ^ ib] = (dX[11] ^ ib) ^ ib;
        iArr4[(dX[10] ^ ib) ^ ib] = (dX[11] ^ ib) ^ ib;
        iArr4[(dX[8] ^ ib) ^ ib] = (dX[12] ^ ib) ^ ib;
        iArr4[(dX[11] ^ ib) ^ ib] = (dX[12] ^ ib) ^ ib;
        iArr4[(dX[12] ^ ib) ^ ib] = (dX[12] ^ ib) ^ ib;
        iArr4[(dX[13] ^ ib) ^ ib] = (dX[12] ^ ib) ^ ib;
        iArr4[(dX[14] ^ ib) ^ ib] = (dX[12] ^ ib) ^ ib;
        this.dW = iArr4;
        int[] iArr5 = new int[(dX[6] ^ ib) ^ ib];
        iArr5[(dX[0] ^ ib) ^ ib] = (dX[13] ^ ib) ^ ib;
        iArr5[(dX[7] ^ ib) ^ ib] = (dX[13] ^ ib) ^ ib;
        iArr5[(dX[4] ^ ib) ^ ib] = (dX[13] ^ ib) ^ ib;
        iArr5[(dX[9] ^ ib) ^ ib] = (dX[13] ^ ib) ^ ib;
        iArr5[(dX[10] ^ ib) ^ ib] = (dX[13] ^ ib) ^ ib;
        iArr5[(dX[8] ^ ib) ^ ib] = (dX[14] ^ ib) ^ ib;
        iArr5[(dX[11] ^ ib) ^ ib] = (dX[14] ^ ib) ^ ib;
        iArr5[(dX[12] ^ ib) ^ ib] = (dX[14] ^ ib) ^ ib;
        iArr5[(dX[13] ^ ib) ^ ib] = (dX[14] ^ ib) ^ ib;
        iArr5[(dX[14] ^ ib) ^ ib] = (dX[14] ^ ib) ^ ib;
        this.dP = iArr5;
        this.cN = (dX[0] ^ ib) ^ ib;
        this.p = c0059ce;
        this.bC = i;
        this.cJ = i2;
        this.dM = i3;
        this.dL = i4;
        this.bu = b;
        if (a(i) == null) {
            C0070cp c0070cp = new C0070cp();
            c0070cp.bF = i;
            if (i >= ((dX[15] ^ ib) ^ ib) && i <= ((dX[16] ^ ib) ^ ib)) {
                i = (dX[17] ^ ib) ^ ib;
            }
            String string = new StringBuffer().append(Y.b("G\r")).append(aA.bH).append(Y.b("G\u0010\b\u0001\r\u0006\u0006\u000b\t\u0001\u000fH")).append(i).append(Y.b("G\u0011\u000f\u0013\t")).toString();
            InputStream inputStreamB = null;
            try {
                inputStreamB = aD.b(string);
            } catch (Exception e) {
            }
            if (inputStreamB == null) {
                C0014an.a().b((short) i);
            } else {
                if (i <= ((dX[18] ^ ib) ^ ib) || i >= ((dX[19] ^ ib) ^ ib)) {
                    c0070cp.y(string);
                } else {
                    c0070cp.x(string);
                }
                c0070cp.K = bQ.b(new StringBuffer().append(Y.b("G\u0010\b\u0001\r\u0006\u0006\u000b\t\u0001\u000fH")).append(i).append(Y.b("G\u001c\u0003\u0000F\u0015\u001c\b")).toString());
            }
            U.addElement(c0070cp);
        }
        this.bB = (dX[5] ^ ib) ^ ib;
        this.bF = (dX[5] ^ ib) ^ ib;
        this.dn = (dX[5] ^ ib) ^ ib;
        this.bH = (dX[10] ^ ib) ^ ib;
        if (i == ((dX[20] ^ ib) ^ ib)) {
            this.bH = (dX[8] ^ ib) ^ ib;
        }
    }
}
