package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/aT.class */
public final class aT {
    public int bD;
    public int bB;
    public int bH;
    public int dm;
    public int bF;
    private static int[] cb;
    public int dP;
    public int bC;
    public int dq;
    public static final int eV;
    public int cJ;
    public int bu;
    public boolean aC;
    public int[] bb;
    public int dO;
    public int cu;
    public boolean bw;
    public int di;

    public aT(int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z) {
        this.bb = new int[(cb[0] ^ eV) ^ eV];
        this.cu = i;
        this.di = i2;
        this.bF = i3;
        this.bD = i4;
        this.bB = (cb[1] ^ eV) ^ eV;
        if (this.bB < 0) {
            this.bB = (cb[1] ^ eV) ^ eV;
        }
    }

    public aT() {
        this.bb = new int[(cb[0] ^ eV) ^ eV];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void eM() {
        if (this.bB > 0) {
            if (C0073cs.bg) {
                if (!this.bw && C0073cs.b(this.cu, this.di, this.bF, this.bD)) {
                    for (int i = (cb[1] ^ eV) ^ eV; i < this.bb.length; i++) {
                        this.bb[i] = C0073cs.dJ;
                    }
                    this.dm = C0073cs.dJ;
                    this.bw = (cb[2] ^ eV) ^ eV;
                    this.aC = this.dq != 0 ? (cb[2] ^ eV) ^ eV : (cb[1] ^ eV) ^ eV;
                    this.dq = (cb[1] ^ eV) ^ eV;
                } else if (this.bw) {
                    this.bu += (cb[2] ^ eV) ^ eV;
                    if (this.bu > ((cb[3] ^ eV) ^ eV) && this.dm == C0073cs.dJ && !this.aC) {
                        this.dm = (cb[4] ^ eV) ^ eV;
                    }
                    int i2 = C0073cs.dJ - this.bb[(cb[1] ^ eV) ^ eV];
                    int i3 = i2;
                    if (i2 != 0 && this.cJ != ((cb[5] ^ eV) ^ eV)) {
                        this.cJ = (cb[5] ^ eV) ^ eV;
                    }
                    for (int length = this.bb.length - ((cb[2] ^ eV) ^ eV); length > 0; length--) {
                        this.bb[length] = this.bb[length - ((cb[2] ^ eV) ^ eV)];
                    }
                    this.bb[(cb[1] ^ eV) ^ eV] = C0073cs.dJ;
                    this.bC -= i3;
                    if (this.bC < 0) {
                        this.bC = (cb[1] ^ eV) ^ eV;
                    }
                    if (this.bC > this.bB) {
                        this.bC = this.bB;
                    }
                    if (this.bH < 0 || this.bH > this.bB) {
                        i3 /= (cb[6] ^ eV) ^ eV;
                    }
                    this.bH -= i3;
                }
            }
            if (C0073cs.bw && this.bw) {
                int i4 = C0073cs.dJ - this.bb[(cb[1] ^ eV) ^ eV];
                C0073cs.bw = (cb[1] ^ eV) ^ eV;
                if (C0007ag.j(i4) < ((cb[7] ^ eV) ^ eV) && C0007ag.j(C0073cs.dJ - this.dm) < ((cb[7] ^ eV) ^ eV) && !this.aC && C0073cs.be) {
                    this.dq = (cb[1] ^ eV) ^ eV;
                    this.bC = this.bH;
                    this.dm = (cb[4] ^ eV) ^ eV;
                    this.bu = (cb[1] ^ eV) ^ eV;
                } else if (this.cJ != ((cb[5] ^ eV) ^ eV) && this.bu > ((cb[3] ^ eV) ^ eV)) {
                    this.bu = (cb[1] ^ eV) ^ eV;
                } else if (this.cJ == ((cb[5] ^ eV) ^ eV) && !this.aC) {
                    if (this.bH < 0) {
                        this.bC = (cb[1] ^ eV) ^ eV;
                    } else if (this.bH > this.bB) {
                        this.bC = this.bB;
                    } else {
                        int i5 = (C0073cs.dJ - this.bb[(cb[1] ^ eV) ^ eV]) + (this.bb[(cb[1] ^ eV) ^ eV] - this.bb[(cb[2] ^ eV) ^ eV]) + (this.bb[(cb[2] ^ eV) ^ eV] - this.bb[(cb[6] ^ eV) ^ eV]);
                        this.dq = (-(i5 > ((cb[8] ^ eV) ^ eV) ? (cb[8] ^ eV) ^ eV : i5 < ((cb[9] ^ eV) ^ eV) ? (cb[9] ^ eV) ^ eV : (cb[1] ^ eV) ^ eV)) * ((cb[10] ^ eV) ^ eV);
                    }
                }
                this.bw = (cb[1] ^ eV) ^ eV;
                this.bu = (cb[1] ^ eV) ^ eV;
                C0073cs.bw = (cb[1] ^ eV) ^ eV;
            }
            if (this.bH <= 0) {
                this.bH = (cb[1] ^ eV) ^ eV;
            }
            if (this.bH >= this.bB) {
                this.bH = this.bB;
            }
        }
    }

    public final void eN() {
        if (this.dq != 0 && !this.bw) {
            this.bC += this.dq / ((cb[10] ^ eV) ^ eV);
            if (this.bC < 0) {
                this.bC = (cb[1] ^ eV) ^ eV;
            } else if (this.bC > this.bB) {
                this.bC = this.bB;
            } else {
                this.bH = this.bC;
            }
            this.dq = (this.dq * ((cb[11] ^ eV) ^ eV)) / ((cb[8] ^ eV) ^ eV);
            if (this.dq < ((cb[10] ^ eV) ^ eV) && this.dq > ((cb[12] ^ eV) ^ eV)) {
                this.dq = (cb[1] ^ eV) ^ eV;
            }
        }
        if (this.bH == this.bC || this.bw) {
            return;
        }
        this.dO = (this.bC - this.bH) << ((cb[6] ^ eV) ^ eV);
        this.dP += this.dO;
        this.bH += this.dP >> ((cb[13] ^ eV) ^ eV);
        this.dP &= (cb[14] ^ eV) ^ eV;
    }

    private static void eO() {
        cb = new int[16];
        cb[0] = "   ".length();
        cb[1] = (9 ^ 16) & ((131 ^ 154) ^ (-1));
        cb[2] = " ".length();
        cb[3] = (88 ^ 25) ^ (246 ^ 178);
        cb[4] = -((-((-1173) & 29847)) & (-1045) & 30718);
        cb[5] = -" ".length();
        cb[6] = "  ".length();
        cb[7] = (83 ^ 104) ^ (0 ^ 47);
        cb[8] = 5 ^ 15;
        cb[9] = -((((131 + 33) - 154) + 151) ^ (((15 + 66) - (-70)) + 20));
        cb[10] = 3 ^ 103;
        cb[11] = (249 ^ 179) ^ (199 ^ 132);
        cb[12] = -((108 ^ 21) ^ (111 ^ 114));
        cb[13] = (166 ^ 128) ^ (82 ^ 112);
        cb[14] = (232 ^ 141) ^ (50 ^ 88);
        cb[15] = (-781) & 574925708;
    }

    static {
        eO();
        eV = cb[15];
    }
}
