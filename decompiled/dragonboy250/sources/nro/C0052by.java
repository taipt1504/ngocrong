package nro;

/* JADX INFO: renamed from: nro.by, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/by.class */
public final class C0052by {
    public static int[] bv;
    private static int[] cR;
    public int bH;
    public int bC = (cR[0] ^ fD) ^ fD;
    public int di;
    public int cu;
    public static int[] bq;
    public int cJ;
    public int bB;
    public int bu;
    public static byte[] k;
    public int bF;
    public C0055ca a;
    public C0059ce i;
    public int bD;
    public static final int fD;

    public void cv() {
        this.i.f256a = null;
        int i = (cR[0] ^ fD) ^ fD;
        this.bu = i;
        this.cJ = i;
        this.di = i;
        this.cu = i;
        this.bD = i;
        this.bF = i;
        this.bB = i;
        this.bH = i;
        this.i.gK();
    }

    public C0052by(C0059ce c0059ce, C0055ca c0055ca) {
        this.a = null;
        this.i = c0059ce;
        this.a = c0055ca;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        fD();
        byte[] bArr = new byte[cR[11]];
        bArr[cR[0]] = cR[0];
        bArr[cR[9]] = cR[9];
        bArr[cR[5]] = cR[5];
        bArr[cR[3]] = cR[9];
        bArr[cR[1]] = cR[0];
        bArr[cR[6]] = cR[9];
        bArr[cR[12]] = cR[5];
        bArr[cR[13]] = cR[9];
        bArr[cR[14]] = cR[0];
        bArr[cR[15]] = cR[9];
        bArr[cR[16]] = cR[5];
        bArr[cR[17]] = cR[9];
        bArr[cR[18]] = cR[0];
        bArr[cR[19]] = cR[9];
        bArr[cR[20]] = cR[5];
        bArr[cR[8]] = cR[9];
        bArr[cR[10]] = cR[0];
        bArr[cR[21]] = cR[9];
        bArr[cR[22]] = cR[5];
        bArr[cR[23]] = cR[9];
        bArr[cR[24]] = cR[0];
        bArr[cR[25]] = cR[9];
        bArr[cR[26]] = cR[5];
        bArr[cR[27]] = cR[9];
        bArr[cR[28]] = cR[0];
        k = bArr;
        int[] iArr = new int[cR[22]];
        iArr[cR[0]] = cR[0];
        iArr[cR[9]] = cR[8];
        iArr[cR[5]] = cR[29];
        iArr[cR[3]] = cR[30];
        iArr[cR[1]] = cR[31];
        iArr[cR[6]] = cR[32];
        iArr[cR[12]] = cR[33];
        iArr[cR[13]] = cR[34];
        iArr[cR[14]] = cR[35];
        iArr[cR[15]] = cR[36];
        iArr[cR[16]] = cR[37];
        iArr[cR[17]] = cR[38];
        iArr[cR[18]] = cR[39];
        iArr[cR[19]] = cR[40];
        iArr[cR[20]] = cR[41];
        iArr[cR[8]] = cR[42];
        iArr[cR[10]] = cR[43];
        iArr[cR[21]] = cR[44];
        bv = iArr;
        int[] iArr2 = new int[cR[10]];
        iArr2[cR[0]] = cR[0];
        iArr2[cR[9]] = cR[0];
        iArr2[cR[5]] = cR[0];
        iArr2[cR[3]] = cR[13];
        iArr2[cR[1]] = cR[12];
        iArr2[cR[6]] = cR[12];
        iArr2[cR[12]] = cR[12];
        iArr2[cR[13]] = cR[5];
        iArr2[cR[14]] = cR[5];
        iArr2[cR[15]] = cR[3];
        iArr2[cR[16]] = cR[3];
        iArr2[cR[17]] = cR[1];
        iArr2[cR[18]] = cR[6];
        iArr2[cR[19]] = cR[6];
        iArr2[cR[20]] = cR[6];
        iArr2[cR[8]] = cR[9];
        bq = iArr2;
        fD = cR[45];
    }

    public final void W(aA aAVar) {
        int i;
        int iC = C0007ag.c(this.bF - this.bH, -(this.bD - this.bB));
        int i2 = (cR[0] ^ fD) ^ fD;
        while (i2 < bv.length - ((cR[9] ^ fD) ^ fD)) {
            if (iC >= bv[i2] && iC <= bv[i2 + ((cR[9] ^ fD) ^ fD)]) {
                i = i2 >= ((cR[10] ^ fD) ^ fD) ? (cR[0] ^ fD) ^ fD : i2;
                int i3 = i;
                C0020at.b(aAVar, this.a.cO[k[i3]], this.bH, this.bB, bq[i3], (cR[3] ^ fD) ^ fD);
            }
            i2++;
        }
        i = (cR[0] ^ fD) ^ fD;
        int i4 = i;
        C0020at.b(aAVar, this.a.cO[k[i4]], this.bH, this.bB, bq[i4], (cR[3] ^ fD) ^ fD);
    }

    private static void fD() {
        cR = new int[46];
        cR[0] = ((93 ^ 63) ^ (55 ^ 121)) & (((89 ^ 126) ^ (124 ^ 119)) ^ (-" ".length()));
        cR[1] = (112 ^ 67) ^ (130 ^ 181);
        cR[2] = 27 ^ 39;
        cR[3] = "   ".length();
        cR[4] = (245 ^ 153) ^ (20 ^ 102);
        cR[5] = "  ".length();
        cR[6] = (((24 + 13) - (-9)) + 86) ^ (((67 + 120) - 120) + 62);
        cR[7] = -((37 ^ 45) ^ (104 ^ 101));
        cR[8] = (((11 + 28) - (-24)) + 108) ^ (((127 + 64) - 125) + 98);
        cR[9] = " ".length();
        cR[10] = ((236 ^ 140) & ((195 ^ 163) ^ (-1))) ^ (99 ^ 115);
        cR[11] = 160 ^ 185;
        cR[12] = 76 ^ 74;
        cR[13] = (92 ^ 67) ^ (49 ^ 41);
        cR[14] = 203 ^ 195;
        cR[15] = 133 ^ 140;
        cR[16] = 129 ^ 139;
        cR[17] = (156 ^ 180) ^ (114 ^ 81);
        cR[18] = (80 ^ 62) ^ (11 ^ 105);
        cR[19] = (((25 + 101) - (-9)) + 67) ^ (((81 + 92) - 67) + 93);
        cR[20] = (85 ^ 3) ^ (204 ^ 148);
        cR[21] = (((37 + 26) - (-37)) + 83) ^ (((37 + 77) - 86) + 138);
        cR[22] = 140 ^ 158;
        cR[23] = 93 ^ 78;
        cR[24] = (218 ^ 187) ^ (87 ^ 34);
        cR[25] = 143 ^ 154;
        cR[26] = (219 ^ 192) ^ (90 ^ 87);
        cR[27] = (((30 + 115) - 20) + 4) ^ (((18 + 146) - 92) + 78);
        cR[28] = 48 ^ 40;
        cR[29] = (157 ^ 183) ^ (9 ^ 6);
        cR[30] = 51 ^ 7;
        cR[31] = (((141 + 235) - 281) + 142) ^ (((114 + 53) - 159) + 158);
        cR[32] = 63 ^ 86;
        cR[33] = (((6 ^ 52) + (15 ^ 61)) - (61 ^ 3)) + (217 ^ 128);
        cR[34] = ((24 + 92) - 65) + 91;
        cR[35] = ((38 + 129) - 37) + 35;
        cR[36] = ((185 + 181) - 204) + 33;
        cR[37] = (((118 ^ 66) + (((83 + 84) - 145) + 122)) - (252 ^ 130)) + ((19 + 104) - 61) + 85;
        cR[38] = ((227 + 159) - 268) + 114;
        cR[39] = ((94 + 152) - 105) + 114;
        cR[40] = (-((-1029) & 18151)) & (-8193) & 25599;
        cR[41] = (-((-25873) & 32081)) & (-25613) & 32127;
        cR[42] = (-((-6209) & 32498)) & (-4097) & 30707;
        cR[43] = (-29223) & 29567;
        cR[44] = (-((-16669) & 32030)) & (-16521) & 32251;
        cR[45] = (-4916) & 574929843;
    }

    public final void fE() {
        if (this.i.f242e != null || this.i.f254m != null) {
            if (this.i.f242e != null) {
                this.bF = this.i.f242e.f205do;
                this.bD = this.i.f242e.dq - (this.i.f242e.dN / ((cR[1] ^ fD) ^ fD));
            } else if (this.i.f254m != null) {
                this.bF = this.i.f254m.gV;
                this.bD = this.i.f254m.gq - (this.i.f254m.eL / ((cR[1] ^ fD) ^ fD));
            }
            int i = this.bF - this.bH;
            int i2 = this.bD - this.bB;
            int i3 = (cR[1] ^ fD) ^ fD;
            if (i + i2 < ((cR[2] ^ fD) ^ fD)) {
                i3 = (cR[3] ^ fD) ^ fD;
            } else if (i + i2 < ((cR[4] ^ fD) ^ fD)) {
                i3 = (cR[5] ^ fD) ^ fD;
            }
            if (this.bH != this.bF) {
                if (i > 0 && i < ((cR[6] ^ fD) ^ fD)) {
                    this.bH = this.bF;
                } else if (i >= 0 || i <= ((cR[7] ^ fD) ^ fD)) {
                    this.cu = (this.bF - this.bH) << ((cR[5] ^ fD) ^ fD);
                    this.cJ += this.cu;
                    this.bH += this.cJ >> i3;
                    this.cJ &= (cR[8] ^ fD) ^ fD;
                } else {
                    this.bH = this.bF;
                }
            }
            if (this.bB != this.bD) {
                if (i2 > 0 && i2 < ((cR[6] ^ fD) ^ fD)) {
                    this.bB = this.bD;
                } else if (i2 >= 0 || i2 <= ((cR[7] ^ fD) ^ fD)) {
                    this.di = (this.bD - this.bB) << ((cR[5] ^ fD) ^ fD);
                    this.bu += this.di;
                    this.bB += this.bu >> i3;
                    this.bu &= (cR[8] ^ fD) ^ fD;
                } else {
                    this.bB = this.bD;
                }
            }
            int i4 = (cR[0] ^ fD) ^ fD;
            int i5 = (cR[0] ^ fD) ^ fD;
            int i6 = (cR[0] ^ fD) ^ fD;
            int i7 = (cR[0] ^ fD) ^ fD;
            if (this.i.f242e != null) {
                i4 = this.bF - (this.i.f242e.dI / ((cR[1] ^ fD) ^ fD));
                i6 = this.bF + (this.i.f242e.dI / ((cR[1] ^ fD) ^ fD));
                i5 = this.bD - (this.i.f242e.dN / ((cR[1] ^ fD) ^ fD));
                i7 = this.bD + (this.i.f242e.dN / ((cR[1] ^ fD) ^ fD));
            } else if (this.i.f254m != null) {
                i4 = this.bF - (this.i.f254m.cS / ((cR[1] ^ fD) ^ fD));
                i6 = this.bF + (this.i.f254m.cS / ((cR[1] ^ fD) ^ fD));
                i5 = this.bD - (this.i.f254m.eL / ((cR[1] ^ fD) ^ fD));
                i7 = this.bD + (this.i.f254m.eL / ((cR[1] ^ fD) ^ fD));
            }
            if (this.bC > 0) {
                this.bC -= (cR[9] ^ fD) ^ fD;
            }
            if (this.bC != 0 && (this.bH < i4 || this.bH > i6 || this.bB < i5 || this.bB > i7)) {
                return;
            }
        }
        cv();
    }
}
