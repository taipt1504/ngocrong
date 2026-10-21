package nro;

/* JADX INFO: renamed from: nro.ct, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/ct.class */
public final class C0074ct {
    public int bV;
    public int dm;
    public int di;
    public boolean bk;
    public int bD;
    public int dY;
    public int dP;
    public boolean bj;
    private static int[] ex;
    public boolean bt;
    public int cu;
    public int dJ;

    /* JADX INFO: renamed from: do, reason: not valid java name */
    public int f362do;
    public int dL;
    public int bu;
    public static final int is;
    public int dq;
    public int bC;
    public int dO;
    public int cJ;
    public int dS;
    public int dM;
    public int dn = (ex[0] ^ is) ^ is;
    public boolean bp = (ex[1] ^ is) ^ is;

    /* JADX WARN: Multi-variable type inference failed */
    public final void hp() {
        int i;
        try {
            if (C0075cu.cR == 0) {
                return;
            }
            if (!C0073cs.bg || C0073cs.aC) {
                int i2 = (ex[11] ^ is) ^ is;
                this.bD = i2;
                this.di = i2;
                if (this.bt) {
                    int i3 = C0073cs.dj - ((ex[11] ^ is) ^ is);
                    this.cu = i3;
                    this.cJ = i3;
                } else {
                    int i4 = C0073cs.dj - ((ex[12] ^ is) ^ is);
                    this.cu = i4;
                    this.cJ = i4;
                }
                this.bp = (ex[1] ^ is) ^ is;
                C0073cs.cu();
                return;
            }
            this.f362do = C0073cs.dM;
            this.dq = C0073cs.dL;
            if (this.f362do < 0 || this.f362do > this.bC || this.dq < this.dS || this.dq > this.dY) {
                return;
            }
            if (!this.bp) {
                int i5 = this.f362do;
                this.di = i5;
                this.bD = i5;
                int i6 = this.dq;
                this.cJ = i6;
                this.cu = i6;
            }
            this.bp = (ex[3] ^ is) ^ is;
            this.dO = C0073cs.dP - this.bD;
            this.dP = C0073cs.dJ - this.cu;
            this.dJ = C0007ag.b(this.dO, (ex[9] ^ is) ^ is) + C0007ag.b(this.dP, (ex[9] ^ is) ^ is);
            this.bV = C0007ag.b(this.dJ);
            if (C0007ag.j(this.dO) > ((ex[6] ^ is) ^ is) || C0007ag.j(this.dP) > ((ex[6] ^ is) ^ is)) {
                this.dM = C0007ag.c(this.dO, this.dP);
                if (C0073cs.c(this.bD - this.dn, this.cu - this.dn, ((ex[9] ^ is) ^ is) * this.dn, ((ex[9] ^ is) ^ is) * this.dn)) {
                    this.di = C0073cs.dP;
                    this.cJ = C0073cs.dJ;
                } else if (this.bV != 0) {
                    this.cJ = (this.dP * this.dn) / this.bV;
                    this.di = (this.dO * this.dn) / this.bV;
                    this.di += this.bD;
                    this.cJ += this.cu;
                    if (C0007ag.a(this.bD - this.dn, this.cu - this.dn, ((ex[9] ^ is) ^ is) * this.dn, ((ex[9] ^ is) ^ is) * this.dn, this.di, this.cJ)) {
                        this.bu = this.di;
                        this.dm = this.cJ;
                    } else {
                        this.di = this.bu;
                        this.cJ = this.dm;
                    }
                } else {
                    this.di = this.bu;
                    this.cJ = this.dm;
                }
                C0073cs.cu();
                int i7 = (ex[9] ^ is) ^ is;
                if (C0075cu.cR != 0) {
                    if (C0059ce.m206c().hw != ((ex[7] ^ is) ^ is)) {
                        int i8 = (ex[9] ^ is) ^ is;
                        while (true) {
                            if (i8 > 0) {
                                int i9 = C0073cs.f353a[i8].bC - C0073cs.f353a[i8 - ((ex[3] ^ is) ^ is)].bC;
                                int i10 = C0073cs.f353a[i8].bH - C0073cs.f353a[i8 - ((ex[3] ^ is) ^ is)].bH;
                                if (C0007ag.j(i9) > ((ex[9] ^ is) ^ is) && C0007ag.j(i10) > ((ex[9] ^ is) ^ is)) {
                                    i = (ex[1] ^ is) ^ is;
                                    break;
                                }
                                i8--;
                            } else {
                                i = (ex[3] ^ is) ^ is;
                                break;
                            }
                        }
                    } else {
                        i = (ex[3] ^ is) ^ is;
                    }
                } else {
                    i = (ex[1] ^ is) ^ is;
                }
                if (i == 0) {
                    C0073cs.cu();
                    return;
                }
                if ((this.dM <= ((ex[13] ^ is) ^ is) && this.dM >= ((ex[14] ^ is) ^ is)) || (this.dM >= 0 && this.dM <= ((ex[8] ^ is) ^ is))) {
                    C0073cs.d[(ex[15] ^ is) ^ is] = ((ex[3] ^ is) ^ is) == true ? 1 : 0;
                    C0073cs.e[(ex[15] ^ is) ^ is] = ((ex[3] ^ is) ^ is) == true ? 1 : 0;
                    return;
                }
                if (this.dM > ((ex[10] ^ is) ^ is) && this.dM < ((ex[16] ^ is) ^ is)) {
                    C0073cs.d[(ex[15] ^ is) ^ is] = ((ex[3] ^ is) ^ is) == true ? 1 : 0;
                    C0073cs.e[(ex[15] ^ is) ^ is] = ((ex[3] ^ is) ^ is) == true ? 1 : 0;
                    return;
                }
                if (this.dM >= ((ex[16] ^ is) ^ is) && this.dM <= ((ex[17] ^ is) ^ is)) {
                    C0073cs.d[(ex[18] ^ is) ^ is] = ((ex[3] ^ is) ^ is) == true ? 1 : 0;
                    C0073cs.e[(ex[18] ^ is) ^ is] = ((ex[3] ^ is) ^ is) == true ? 1 : 0;
                    return;
                }
                if (this.dM > ((ex[17] ^ is) ^ is) && this.dM < ((ex[19] ^ is) ^ is)) {
                    C0073cs.d[(ex[6] ^ is) ^ is] = ((ex[3] ^ is) ^ is) == true ? 1 : 0;
                    C0073cs.e[(ex[6] ^ is) ^ is] = ((ex[3] ^ is) ^ is) == true ? 1 : 0;
                    return;
                }
                if (this.dM >= ((ex[19] ^ is) ^ is) && this.dM <= ((ex[20] ^ is) ^ is)) {
                    C0073cs.d[(ex[6] ^ is) ^ is] = ((ex[3] ^ is) ^ is) == true ? 1 : 0;
                    C0073cs.e[(ex[6] ^ is) ^ is] = ((ex[3] ^ is) ^ is) == true ? 1 : 0;
                    return;
                }
                if (this.dM > ((ex[20] ^ is) ^ is) && this.dM < ((ex[21] ^ is) ^ is)) {
                    C0073cs.d[(ex[9] ^ is) ^ is] = ((ex[3] ^ is) ^ is) == true ? 1 : 0;
                    C0073cs.e[(ex[9] ^ is) ^ is] = ((ex[3] ^ is) ^ is) == true ? 1 : 0;
                    C0073cs.d[(ex[6] ^ is) ^ is] = ((ex[3] ^ is) ^ is) == true ? 1 : 0;
                    C0073cs.e[(ex[6] ^ is) ^ is] = ((ex[3] ^ is) ^ is) == true ? 1 : 0;
                    return;
                }
                if (this.dM >= ((ex[21] ^ is) ^ is) && this.dM <= ((ex[22] ^ is) ^ is)) {
                    C0073cs.d[(ex[9] ^ is) ^ is] = ((ex[3] ^ is) ^ is) == true ? 1 : 0;
                    C0073cs.e[(ex[9] ^ is) ^ is] = ((ex[3] ^ is) ^ is) == true ? 1 : 0;
                } else {
                    if (this.dM <= ((ex[22] ^ is) ^ is) || this.dM >= ((ex[14] ^ is) ^ is)) {
                        return;
                    }
                    C0073cs.d[(ex[9] ^ is) ^ is] = ((ex[3] ^ is) ^ is) == true ? 1 : 0;
                    C0073cs.e[(ex[9] ^ is) ^ is] = ((ex[3] ^ is) ^ is) == true ? 1 : 0;
                    C0073cs.d[(ex[15] ^ is) ^ is] = ((ex[3] ^ is) ^ is) == true ? 1 : 0;
                    C0073cs.e[(ex[15] ^ is) ^ is] = ((ex[3] ^ is) ^ is) == true ? 1 : 0;
                }
            }
        } catch (Exception e) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0074ct() {
        if (C0073cs.cl < ((ex[2] ^ is) ^ is)) {
            this.bj = (ex[3] ^ is) ^ is;
            this.bk = (ex[1] ^ is) ^ is;
            this.bt = (ex[1] ^ is) ^ is;
        }
        if (C0073cs.cl >= ((ex[2] ^ is) ^ is) && C0073cs.cl <= ((ex[4] ^ is) ^ is)) {
            this.bj = (ex[1] ^ is) ^ is;
            this.bk = (ex[3] ^ is) ^ is;
            this.bt = (ex[1] ^ is) ^ is;
        }
        if (C0073cs.cl > ((ex[4] ^ is) ^ is)) {
            this.bj = (ex[1] ^ is) ^ is;
            this.bk = (ex[1] ^ is) ^ is;
            this.bt = (ex[3] ^ is) ^ is;
        }
        if (!this.bt) {
            this.dL = (ex[1] ^ is) ^ is;
            this.bC = C0073cs.df;
            this.dS = C0073cs.dA >> ((ex[3] ^ is) ^ is);
            this.dY = C0073cs.dj - ((ex[5] ^ is) ^ is);
            return;
        }
        this.dL = (ex[1] ^ is) ^ is;
        this.bC = ((C0073cs.df / ((ex[6] ^ is) ^ is)) * ((ex[7] ^ is) ^ is)) - ((ex[8] ^ is) ^ is);
        this.dS = C0073cs.dA >> ((ex[3] ^ is) ^ is);
        this.dY = C0073cs.dj;
        if (bQ.bB == ((ex[9] ^ is) ^ is)) {
            this.dL = (ex[1] ^ is) ^ is;
            this.dS = (C0073cs.dj >> ((ex[3] ^ is) ^ is)) + ((ex[10] ^ is) ^ is);
            this.bC = ((C0073cs.df / ((ex[6] ^ is) ^ is)) * ((ex[7] ^ is) ^ is)) - ((ex[10] ^ is) ^ is);
            this.dY = C0073cs.dj;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean F() {
        return C0075cu.cR == 0 ? (ex[1] ^ is) ^ is : this.bp;
    }

    static {
        hq();
        is = ex[24];
    }

    public final void ah(aA aAVar) {
        if (C0075cu.cR != 0) {
            this.dL = (ex[1] ^ is) ^ is;
            this.dS = (C0073cs.dj >> ((ex[3] ^ is) ^ is)) + ((ex[10] ^ is) ^ is);
            this.bC = ((C0073cs.df / ((ex[6] ^ is) ^ is)) * ((ex[7] ^ is) ^ is)) - ((ex[10] ^ is) ^ is);
            this.dY = C0073cs.dj;
            aAVar.a(C0075cu.f376ad, this.bD, this.cu, (ex[7] ^ is) ^ is);
            aAVar.a(C0075cu.ac, this.di, this.cJ, (ex[7] ^ is) ^ is);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean G() {
        try {
            if (C0075cu.cR == 0) {
                return (ex[1] ^ is) ^ is;
            }
            return ((C0073cs.dP < 0 || C0073cs.dP > ((ex[1] ^ is) ^ is) + this.bC || C0073cs.dJ < this.dS || C0073cs.dJ > this.dS + this.dY) && (C0073cs.dP < 0 || C0073cs.dP > C0073cs.cl || C0073cs.dJ < this.dS || C0073cs.dJ > this.dS + this.dY) && C0073cs.dP < C0073cs.cl - ((ex[23] ^ is) ^ is)) ? (ex[1] ^ is) ^ is : (ex[3] ^ is) ^ is;
        } catch (Exception e) {
            return (ex[1] ^ is) ^ is;
        }
    }

    private static void hq() {
        ex = new int[25];
        ex[0] = 185 ^ 165;
        ex[1] = "  ".length() & ("  ".length() ^ (-" ".length()));
        ex[2] = (-9809) & 10108;
        ex[3] = " ".length();
        ex[4] = (-23172) & 23551;
        ex[5] = 43 ^ 123;
        ex[6] = (58 ^ 53) ^ (143 ^ 132);
        ex[7] = "   ".length();
        ex[8] = (115 ^ 111) ^ (41 ^ 33);
        ex[9] = "  ".length();
        ex[10] = 153 ^ 177;
        ex[11] = 47 ^ 2;
        ex[12] = (234 ^ 178) ^ "  ".length();
        ex[13] = (-29318) & 29677;
        ex[14] = (-((-2834) & 31645)) & (-33) & 29183;
        ex[15] = (153 ^ 168) ^ (111 ^ 88);
        ex[16] = 87 ^ 17;
        ex[17] = (229 ^ 196) ^ (222 ^ 145);
        ex[18] = (80 ^ 40) ^ (48 ^ 64);
        ex[19] = 30 ^ 102;
        ex[20] = (((220 ^ 151) + (((27 + 78) - 43) + 117)) - (((106 + 60) - 81) + 105)) + ((115 + 86) - 138) + 73;
        ex[21] = ((233 + 149) - 161) + 29;
        ex[22] = (-((-17721) & 28158)) & (-1545) & 12271;
        ex[23] = (131 ^ 176) ^ " ".length();
        ex[24] = (-((-3076) & 23815)) & (-1061) & 574946727;
    }
}
