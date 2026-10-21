package nro;

/* JADX INFO: renamed from: nro.ai, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/ai.class */
public final class C0009ai {
    public int dn;
    public int dI;
    public boolean aC;
    public int bH;
    public int cu;
    public int bD;
    public int dJ;
    public int cJ;
    public int dq;
    public int dm;
    public static final int dK;
    public int dL;
    private static int[] aZ;
    public int bB;
    public int bC;
    public int di;
    public int bV;
    public int bF;
    public int dM;
    public boolean bm;
    public int dN;
    public int dO;
    public int dP;
    public int bu;
    public int[] ba = new int[(aZ[0] ^ dK) ^ dK];
    public boolean bl = (aZ[1] ^ dK) ^ dK;

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, int i2, int i3, int i4, int i5, int i6, boolean z, int i7) {
        this.dP = i3;
        this.dJ = i4;
        this.dO = i2;
        this.bu = i5;
        this.dm = i6;
        this.bl = (aZ[1] ^ dK) ^ dK;
        this.dN = (aZ[1] ^ dK) ^ dK;
        this.bV = (i * i2) - i6;
        if (this.bV < 0) {
            this.bV = (aZ[2] ^ dK) ^ dK;
        }
        if (this.dn < 0) {
            this.dn = (aZ[2] ^ dK) ^ dK;
        }
    }

    public final void r(int i) {
        if (this.bl) {
            this.bH = i - ((this.dm - this.dO) / ((aZ[6] ^ dK) ^ dK));
            if (this.bH < 0) {
                this.bH = (aZ[2] ^ dK) ^ dK;
            }
            if (this.bH > this.bV) {
                this.bH = this.bV;
                return;
            }
            return;
        }
        this.bC = i - ((this.bu - this.dO) / ((aZ[6] ^ dK) ^ dK));
        if (this.bC < 0) {
            this.bC = (aZ[2] ^ dK) ^ dK;
        }
        if (this.bC > this.dn) {
            this.bC = this.dn;
        }
    }

    private static void dr() {
        aZ = new int[16];
        aZ[0] = "   ".length();
        aZ[1] = " ".length();
        aZ[2] = (80 ^ 124) & ((140 ^ 160) ^ (-1));
        aZ[3] = -" ".length();
        aZ[4] = 59 ^ 62;
        aZ[5] = -((-((-26898) & 31001)) & (-26641) & 31743);
        aZ[6] = "  ".length();
        aZ[7] = 171 ^ 191;
        aZ[8] = (((22 + 68) - (-17)) + 27) ^ (((38 + 44) - (-30)) + 28);
        aZ[9] = -(206 ^ 196);
        aZ[10] = 35 ^ 71;
        aZ[11] = (((148 + 77) - 105) + 31) ^ (((48 + 132) - 63) + 41);
        aZ[12] = -((93 ^ 70) ^ (((59 + 113) - 85) + 40));
        aZ[13] = (26 ^ 53) ^ (137 ^ 162);
        aZ[14] = 75 ^ 68;
        aZ[15] = (-((-6154) & 24123)) & (-4421) & 574947317;
    }

    public final void ds() {
        if (this.dI != 0 && !this.aC) {
            if (this.bl) {
                this.bH += this.dI / ((aZ[10] ^ dK) ^ dK);
                if (this.bH < 0) {
                    this.bH = (aZ[2] ^ dK) ^ dK;
                } else if (this.bH > this.bV) {
                    this.bH = this.bV;
                } else {
                    this.bF = this.bH;
                }
            } else {
                this.bC += this.dI / ((aZ[10] ^ dK) ^ dK);
                if (this.bC < 0) {
                    this.bC = (aZ[2] ^ dK) ^ dK;
                } else if (this.bC > this.dn) {
                    this.bC = this.dn;
                } else {
                    this.bB = this.bC;
                }
            }
            this.dI = (this.dI * ((aZ[11] ^ dK) ^ dK)) / ((aZ[8] ^ dK) ^ dK);
            if (this.dI < ((aZ[10] ^ dK) ^ dK) && this.dI > ((aZ[12] ^ dK) ^ dK)) {
                this.dI = (aZ[2] ^ dK) ^ dK;
            }
        }
        if (this.bB != this.bC && !this.aC) {
            this.bD = (this.bC - this.bB) << ((aZ[6] ^ dK) ^ dK);
            this.di += this.bD;
            this.bB += this.di >> ((aZ[13] ^ dK) ^ dK);
            this.di &= (aZ[14] ^ dK) ^ dK;
        }
        if (this.bF == this.bH || this.aC) {
            return;
        }
        this.cu = (this.bH - this.bF) << ((aZ[6] ^ dK) ^ dK);
        this.cJ += this.cu;
        this.bF += this.cJ >> ((aZ[13] ^ dK) ^ dK);
        this.cJ &= (aZ[14] ^ dK) ^ dK;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C0029bb a() {
        if (!this.bl) {
            int i = this.dP;
            int i2 = this.dJ;
            int i3 = this.bu;
            int i4 = this.dm;
            if (C0073cs.bg) {
                if (!this.aC && C0073cs.b(i, i2, i3, i4)) {
                    for (int i5 = (aZ[2] ^ dK) ^ dK; i5 < this.ba.length; i5++) {
                        this.ba[(aZ[2] ^ dK) ^ dK] = C0073cs.dP;
                    }
                    this.dL = C0073cs.dP;
                    this.aC = (aZ[1] ^ dK) ^ dK;
                    this.dq = (aZ[3] ^ dK) ^ dK;
                    this.bm = this.dI != 0 ? (aZ[1] ^ dK) ^ dK : (aZ[2] ^ dK) ^ dK;
                    this.dI = (aZ[2] ^ dK) ^ dK;
                } else if (this.aC) {
                    this.dM += (aZ[1] ^ dK) ^ dK;
                    if (this.dM > ((aZ[4] ^ dK) ^ dK) && this.dL == C0073cs.dP && !this.bm) {
                        this.dL = (aZ[5] ^ dK) ^ dK;
                        this.dq = ((this.bC + C0073cs.dP) - i) / this.dO;
                    }
                    int i6 = C0073cs.dP - this.ba[(aZ[2] ^ dK) ^ dK];
                    int i7 = i6;
                    if (i6 != 0 && this.dq != ((aZ[3] ^ dK) ^ dK)) {
                        this.dq = (aZ[3] ^ dK) ^ dK;
                    }
                    for (int length = this.ba.length - ((aZ[1] ^ dK) ^ dK); length > 0; length--) {
                        this.ba[length] = this.ba[length - ((aZ[1] ^ dK) ^ dK)];
                    }
                    this.ba[(aZ[2] ^ dK) ^ dK] = C0073cs.dP;
                    this.bC -= i7;
                    if (this.bC < 0) {
                        this.bC = (aZ[2] ^ dK) ^ dK;
                    }
                    if (this.bC > this.dn) {
                        this.bC = this.dn;
                    }
                    if (this.bB < 0 || this.bB > this.dn) {
                        i7 /= (aZ[6] ^ dK) ^ dK;
                    }
                    this.bB -= i7;
                }
            }
            int i8 = (aZ[2] ^ dK) ^ dK;
            if (C0073cs.aC && this.aC) {
                int i9 = C0073cs.dP - this.ba[(aZ[2] ^ dK) ^ dK];
                C0073cs.aC = (aZ[2] ^ dK) ^ dK;
                if (C0007ag.j(i9) < ((aZ[7] ^ dK) ^ dK) && C0007ag.j(C0073cs.dP - this.dL) < ((aZ[7] ^ dK) ^ dK) && !this.bm) {
                    this.dI = (aZ[2] ^ dK) ^ dK;
                    this.bC = this.bB;
                    this.dL = (aZ[5] ^ dK) ^ dK;
                    this.dq = ((this.bC + C0073cs.dP) - i) / this.dO;
                    this.dM = (aZ[2] ^ dK) ^ dK;
                    i8 = (aZ[1] ^ dK) ^ dK;
                } else if (this.dq != ((aZ[3] ^ dK) ^ dK) && this.dM > ((aZ[4] ^ dK) ^ dK)) {
                    this.dM = (aZ[2] ^ dK) ^ dK;
                    i8 = (aZ[1] ^ dK) ^ dK;
                } else if (this.dq == ((aZ[3] ^ dK) ^ dK) && !this.bm) {
                    if (this.bB < 0) {
                        this.bC = (aZ[2] ^ dK) ^ dK;
                    } else if (this.bB > this.dn) {
                        this.bC = this.dn;
                    } else {
                        int i10 = (C0073cs.dP - this.ba[(aZ[2] ^ dK) ^ dK]) + (this.ba[(aZ[2] ^ dK) ^ dK] - this.ba[(aZ[1] ^ dK) ^ dK]) + (this.ba[(aZ[1] ^ dK) ^ dK] - this.ba[(aZ[6] ^ dK) ^ dK]);
                        this.dI = (-(i10 > ((aZ[8] ^ dK) ^ dK) ? (aZ[8] ^ dK) ^ dK : i10 < ((aZ[9] ^ dK) ^ dK) ? (aZ[9] ^ dK) ^ dK : (aZ[2] ^ dK) ^ dK)) * ((aZ[10] ^ dK) ^ dK);
                    }
                }
                this.aC = (aZ[2] ^ dK) ^ dK;
                this.dM = (aZ[2] ^ dK) ^ dK;
                C0073cs.aC = (aZ[2] ^ dK) ^ dK;
            }
            C0029bb c0029bb = new C0029bb();
            c0029bb.bH = this.dq;
            c0029bb.bk = i8;
            c0029bb.aJ = this.aC;
            return c0029bb;
        }
        int i11 = (aZ[2] ^ dK) ^ dK;
        int i12 = this.dP;
        int i13 = this.dJ;
        int i14 = this.bu;
        int i15 = this.dm;
        if (C0073cs.bg) {
            if (!this.aC && C0073cs.b(i12, i13, i14, i15)) {
                for (int i16 = (aZ[2] ^ dK) ^ dK; i16 < this.ba.length; i16++) {
                    this.ba[(aZ[2] ^ dK) ^ dK] = C0073cs.dJ;
                }
                this.dL = C0073cs.dJ;
                this.aC = (aZ[1] ^ dK) ^ dK;
                this.dq = (aZ[3] ^ dK) ^ dK;
                this.bm = this.dI != 0 ? (aZ[1] ^ dK) ^ dK : (aZ[2] ^ dK) ^ dK;
                this.dI = (aZ[2] ^ dK) ^ dK;
            } else if (this.aC) {
                this.dM += (aZ[1] ^ dK) ^ dK;
                if (this.dM > ((aZ[4] ^ dK) ^ dK) && this.dL == C0073cs.dJ && !this.bm) {
                    this.dL = (aZ[5] ^ dK) ^ dK;
                    if (this.dN > ((aZ[1] ^ dK) ^ dK)) {
                        this.dq = ((((this.bH + C0073cs.dJ) - i13) / this.dO) * this.dN) + (((this.bC + C0073cs.dP) - i12) / this.dO);
                    } else {
                        this.dq = ((this.bH + C0073cs.dJ) - i13) / this.dO;
                    }
                }
                int i17 = C0073cs.dJ - this.ba[(aZ[2] ^ dK) ^ dK];
                int i18 = i17;
                if (i17 != 0 && this.dq != ((aZ[3] ^ dK) ^ dK)) {
                    this.dq = (aZ[3] ^ dK) ^ dK;
                }
                for (int length2 = this.ba.length - ((aZ[1] ^ dK) ^ dK); length2 > 0; length2--) {
                    this.ba[length2] = this.ba[length2 - ((aZ[1] ^ dK) ^ dK)];
                }
                this.ba[(aZ[2] ^ dK) ^ dK] = C0073cs.dJ;
                this.bH -= i18;
                if (this.bH < 0) {
                    this.bH = (aZ[2] ^ dK) ^ dK;
                }
                if (this.bH > this.bV) {
                    this.bH = this.bV;
                }
                if (this.bF < 0 || this.bF > this.bV) {
                    i18 /= (aZ[6] ^ dK) ^ dK;
                }
                this.bF -= i18;
            }
        }
        int i19 = (aZ[2] ^ dK) ^ dK;
        if (C0073cs.aC && this.aC) {
            int i20 = C0073cs.dJ - this.ba[(aZ[2] ^ dK) ^ dK];
            C0073cs.aC = (aZ[2] ^ dK) ^ dK;
            if (C0007ag.j(i20) < ((aZ[7] ^ dK) ^ dK) && C0007ag.j(C0073cs.dJ - this.dL) < ((aZ[7] ^ dK) ^ dK) && !this.bm) {
                this.dI = (aZ[2] ^ dK) ^ dK;
                this.bH = this.bF;
                this.dL = (aZ[5] ^ dK) ^ dK;
                if (this.dN > ((aZ[1] ^ dK) ^ dK)) {
                    this.dq = ((((this.bH + C0073cs.dJ) - i13) / this.dO) * this.dN) + (((this.bC + C0073cs.dP) - i12) / this.dO);
                } else {
                    this.dq = ((this.bH + C0073cs.dJ) - i13) / this.dO;
                }
                this.dM = (aZ[2] ^ dK) ^ dK;
                i19 = (aZ[1] ^ dK) ^ dK;
            } else if (this.dq != ((aZ[3] ^ dK) ^ dK) && this.dM > ((aZ[4] ^ dK) ^ dK)) {
                this.dM = (aZ[2] ^ dK) ^ dK;
                i19 = (aZ[1] ^ dK) ^ dK;
            } else if (this.dq == ((aZ[3] ^ dK) ^ dK) && !this.bm) {
                if (this.bF < 0) {
                    this.bH = (aZ[2] ^ dK) ^ dK;
                } else if (this.bF > this.bV) {
                    this.bH = this.bV;
                } else {
                    int i21 = (C0073cs.dJ - this.ba[(aZ[2] ^ dK) ^ dK]) + (this.ba[(aZ[2] ^ dK) ^ dK] - this.ba[(aZ[1] ^ dK) ^ dK]) + (this.ba[(aZ[1] ^ dK) ^ dK] - this.ba[(aZ[6] ^ dK) ^ dK]);
                    this.dI = (-(i21 > ((aZ[8] ^ dK) ^ dK) ? (aZ[8] ^ dK) ^ dK : i21 < ((aZ[9] ^ dK) ^ dK) ? (aZ[9] ^ dK) ^ dK : (aZ[2] ^ dK) ^ dK)) * ((aZ[10] ^ dK) ^ dK);
                }
            }
            this.aC = (aZ[2] ^ dK) ^ dK;
            this.dM = (aZ[2] ^ dK) ^ dK;
            C0073cs.aC = (aZ[2] ^ dK) ^ dK;
        }
        C0029bb c0029bb2 = new C0029bb();
        c0029bb2.bH = this.dq;
        c0029bb2.bk = i19;
        c0029bb2.aJ = this.aC;
        return c0029bb2;
    }

    static {
        dr();
        dK = aZ[15];
    }
}
