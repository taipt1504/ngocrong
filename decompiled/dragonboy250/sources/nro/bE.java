package nro;

import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bE.class */
public final class bE implements InterfaceC0076cv {
    public C0063ci F;
    public long am;
    private static int[] cX;
    public long an;
    public int cu = (cX[0] ^ fJ) ^ fJ;
    public static final int fJ;
    public int bF;
    public String[] Y;
    public int di;
    public C0063ci G;
    public int bD;
    public int cJ;

    static {
        fL();
        fJ = cX[17];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y(aA aAVar) {
        C0005ae.a(aAVar, this.bF, this.bD, this.cu, this.di + (!C0073cs.cS ? (cX[6] ^ fJ) ^ fJ : (cX[2] ^ fJ) ^ fJ), (cX[7] ^ fJ) ^ fJ, (cX[2] ^ fJ) ^ fJ);
        if (this.Y != null) {
            aF.a(aAVar, this.Y[(cX[2] ^ fJ) ^ fJ], this.bF + ((cX[8] ^ fJ) ^ fJ), (this.bD + (this.di / ((cX[9] ^ fJ) ^ fJ))) - (C0073cs.cS ? (cX[10] ^ fJ) ^ fJ : (cX[11] ^ fJ) ^ fJ), this.cu - ((cX[6] ^ fJ) ^ fJ), this.di, C0026az.f177F);
            if (C0073cs.cS) {
                this.G.ae(aAVar);
                C0026az.N.b(aAVar, String.valueOf(this.cJ), this.G.dm + (this.G.bV / ((cX[9] ^ fJ) ^ fJ)), this.G.dn + this.G.f325do + ((cX[8] ^ fJ) ^ fJ), (cX[9] ^ fJ) ^ fJ, C0026az.A);
            } else if (C0022av.bo) {
                C0026az.E.b(aAVar, new StringBuffer().append(aM.fh).append(this.cJ).append(Y.b("A")).toString(), this.bF + (this.cu / ((cX[9] ^ fJ) ^ fJ)), this.bD + this.di, (cX[9] ^ fJ) ^ fJ);
            } else {
                C0026az.E.b(aAVar, new StringBuffer().append(aM.bs).append(this.cJ).append(Y.b("A")).toString(), this.bF + (this.cu / ((cX[9] ^ fJ) ^ fJ)), this.bD + this.di, (cX[9] ^ fJ) ^ fJ);
            }
        }
    }

    public final void a(String str, C0063ci c0063ci, C0063ci c0063ci2) {
        String[] strArr = new String[(cX[1] ^ fJ) ^ fJ];
        strArr[(cX[2] ^ fJ) ^ fJ] = str;
        this.Y = strArr;
        this.di = (cX[3] ^ fJ) ^ fJ;
        this.G = c0063ci;
        this.F = c0063ci2;
        C0063ci c0063ci3 = this.G;
        C0063ci c0063ci4 = this.F;
        Image image = C0075cu.al;
        c0063ci4.H = image;
        c0063ci3.H = image;
        C0063ci c0063ci5 = this.G;
        C0063ci c0063ci6 = this.F;
        Image image2 = C0075cu.aQ;
        c0063ci6.y = image2;
        c0063ci5.y = image2;
        this.G.bV = aA.a(c0063ci.H);
        this.F.bV = aA.a(c0063ci.H);
        this.G.f325do = aA.d(c0063ci.H);
        this.F.f325do = aA.d(c0063ci.H);
        this.am = System.currentTimeMillis();
        this.cJ = this.Y[(cX[2] ^ fJ) ^ fJ].length() / ((cX[4] ^ fJ) ^ fJ);
        if (this.cJ < ((cX[5] ^ fJ) ^ fJ)) {
            this.cJ = (cX[5] ^ fJ) ^ fJ;
        }
        aF.Z();
    }

    public final void fK() {
        if (this.Y != null) {
            this.bF = (C0073cs.cl - ((cX[8] ^ fJ) ^ fJ)) - this.cu;
            this.bD = (cX[12] ^ fJ) ^ fJ;
            if (C0073cs.cl - ((cX[13] ^ fJ) ^ fJ) > ((cX[14] ^ fJ) ^ fJ) + this.cu) {
                this.bF = (C0073cs.cl - ((cX[15] ^ fJ) ^ fJ)) - this.cu;
                this.bD = (cX[8] ^ fJ) ^ fJ;
            }
            this.G.dm = this.bF - ((cX[16] ^ fJ) ^ fJ);
            this.G.dn = this.bD;
            this.an = System.currentTimeMillis();
            C0007ag.k(new StringBuffer().append(Y.b("\u000b\u0000\u001c\u0015HHR\u0003\t\u0006\u001aZH")).append(this.an - this.am).toString());
            if (this.an - this.am >= 1000) {
                this.am = System.currentTimeMillis();
                this.cJ -= (cX[1] ^ fJ) ^ fJ;
            }
            if (this.cJ == 0) {
                C0075cu.m227a().f399a = null;
            }
        }
    }

    @Override // nro.InterfaceC0076cv
    public final void a(int i, Object obj) {
    }

    private static void fL() {
        cX = new int[18];
        cX[0] = 215 ^ 175;
        cX[1] = " ".length();
        cX[2] = (56 ^ 120) & ((227 ^ 163) ^ (-1));
        cX[3] = 110 ^ 115;
        cX[4] = "   ".length();
        cX[5] = (((92 + 60) - 120) + 105) ^ (((12 + 44) - (-55)) + 23);
        cX[6] = 114 ^ 120;
        cX[7] = (-" ".length()) & (-1) & 16777215;
        cX[8] = (14 ^ 30) ^ (175 ^ 186);
        cX[9] = "  ".length();
        cX[10] = 100 ^ 96;
        cX[11] = (189 ^ 175) ^ (214 ^ 194);
        cX[12] = (223 ^ 198) ^ (106 ^ 94);
        cX[13] = (94 ^ 126) ^ (166 ^ 180);
        cX[14] = ((143 + 119) - 150) + 43;
        cX[15] = (83 ^ 52) ^ (30 ^ 78);
        cX[16] = (89 ^ 112) ^ (126 ^ 116);
        cX[17] = (-((-10373) & 32254)) & (-5) & 574946813;
    }
}
