package nro;

/* JADX INFO: renamed from: nro.cg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cg.class */
public final class C0061cg extends aB implements InterfaceC0076cv {
    public int cJ;
    public C0063ci[] b;
    public int[] bs;
    public int bu;
    public int bD;
    public static final int hR;
    public int[] cN;
    public int[] aX;
    private static int[] dK;
    public int bB;
    public static aS[] a;

    public C0061cg() {
        int[] iArr = new int[(dK[1] ^ hR) ^ hR];
        iArr[(dK[0] ^ hR) ^ hR] = (C0073cs.cl / ((dK[1] ^ hR) ^ hR)) - ((dK[2] ^ hR) ^ hR);
        iArr[(dK[3] ^ hR) ^ hR] = (C0073cs.cl / ((dK[1] ^ hR) ^ hR)) - ((dK[2] ^ hR) ^ hR);
        this.cN = iArr;
        this.bD = (dK[0] ^ hR) ^ hR;
        this.aX = new int[(dK[1] ^ hR) ^ hR];
        int[] iArr2 = new int[(dK[4] ^ hR) ^ hR];
        iArr2[(dK[0] ^ hR) ^ hR] = (C0073cs.cl / ((dK[1] ^ hR) ^ hR)) - ((dK[5] ^ hR) ^ hR);
        iArr2[(dK[3] ^ hR) ^ hR] = (C0073cs.dj / ((dK[1] ^ hR) ^ hR)) - ((dK[2] ^ hR) ^ hR);
        iArr2[(dK[1] ^ hR) ^ hR] = (dK[6] ^ hR) ^ hR;
        iArr2[(dK[7] ^ hR) ^ hR] = (dK[8] ^ hR) ^ hR;
        this.bs = iArr2;
        this.cJ = (dK[9] ^ hR) ^ hR;
        this.bu = (dK[9] ^ hR) ^ hR;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.aB
    public final void cv() {
        C0012al.bk = (dK[0] ^ hR) ^ hR;
        C0059ce.aU = (dK[0] ^ hR) ^ hR;
        cK.bk = (dK[0] ^ hR) ^ hR;
        C0012al.aC = (dK[0] ^ hR) ^ hR;
        C0075cu.m227a().hw();
        super.cv();
    }

    @Override // nro.InterfaceC0076cv
    public final void a(int i, Object obj) {
        switch (i) {
            case 1:
                if (this.bD != ((dK[19] ^ hR) ^ hR)) {
                    C0073cs.cQ();
                    C0014an.a().z(a[this.bD].bC);
                }
                break;
            case 2:
                C0073cs.cf();
                break;
        }
    }

    @Override // nro.aB
    public final void bZ() {
        if (C0073cs.ih % ((dK[10] ^ hR) ^ hR) > ((dK[1] ^ hR) ^ hR)) {
            this.bB = (dK[3] ^ hR) ^ hR;
        } else {
            this.bB = (dK[0] ^ hR) ^ hR;
        }
        for (int i = (dK[0] ^ hR) ^ hR; i < this.b.length; i++) {
            if (this.b[i].E()) {
                this.b[i].gW();
            }
        }
        for (int i2 = (dK[0] ^ hR) ^ hR; i2 < this.cN.length; i2++) {
            if (C0073cs.c(this.cN[i2] + this.bu, this.aX[i2] + this.cJ, this.bs[(dK[1] ^ hR) ^ hR], (dK[11] ^ hR) ^ hR) && C0073cs.bg) {
                this.bD = i2;
                break;
            }
        }
        super.bZ();
    }

    public final void l(byte b) {
        this.cN = new int[b];
        this.aX = new int[b];
        for (int i = (dK[0] ^ hR) ^ hR; i < b; i++) {
            this.cN[i] = this.bs[(dK[0] ^ hR) ^ hR] + ((dK[12] ^ hR) ^ hR);
            this.aX[i] = (i * ((dK[15] ^ hR) ^ hR)) + this.bs[(dK[3] ^ hR) ^ hR] + ((dK[16] ^ hR) ^ hR);
        }
        this.b = new C0063ci[(dK[1] ^ hR) ^ hR];
        this.b[(dK[3] ^ hR) ^ hR] = new C0063ci(Y.b(">\u0095\u0001G\u000f\u0004\u001f\n"), this, (dK[3] ^ hR) ^ hR, null, ((this.bs[(dK[0] ^ hR) ^ hR] + this.bs[(dK[1] ^ hR) ^ hR]) - ((dK[17] ^ hR) ^ hR)) - ((dK[17] ^ hR) ^ hR), (this.bs[(dK[3] ^ hR) ^ hR] + this.bs[(dK[7] ^ hR) ^ hR]) - ((dK[18] ^ hR) ^ hR));
        this.b[(dK[0] ^ hR) ^ hR] = new C0063ci(Y.b("<\u0007ẳG\u001a\u0004"), this, (dK[1] ^ hR) ^ hR, null, (this.bs[(dK[0] ^ hR) ^ hR] + this.bs[(dK[1] ^ hR) ^ hR]) - ((dK[17] ^ hR) ^ hR), (this.bs[(dK[3] ^ hR) ^ hR] + this.bs[(dK[7] ^ hR) ^ hR]) - ((dK[18] ^ hR) ^ hR));
    }

    static {
        gS();
        hR = dK[20];
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.aB
    public final void C(aA aAVar) {
        C0073cs.n(aAVar);
        try {
            C0005ae.a(aAVar, this.bs[(dK[0] ^ hR) ^ hR] - ((dK[10] ^ hR) ^ hR), this.bs[(dK[3] ^ hR) ^ hR], this.bs[(dK[1] ^ hR) ^ hR] + ((dK[12] ^ hR) ^ hR), this.bs[(dK[7] ^ hR) ^ hR], (dK[13] ^ hR) ^ hR, (dK[3] ^ hR) ^ hR);
            if (this.b != null) {
                for (int i = (dK[0] ^ hR) ^ hR; i < this.b.length; i++) {
                    this.b[i].ae(aAVar);
                }
            }
            if (a != null) {
                for (int i2 = (dK[0] ^ hR) ^ hR; i2 < a.length; i2++) {
                    C0005ae.a(aAVar, this.cN[i2] - ((dK[12] ^ hR) ^ hR), this.aX[i2] + this.cJ, this.bs[(dK[1] ^ hR) ^ hR], (dK[11] ^ hR) ^ hR, (dK[13] ^ hR) ^ hR, (dK[0] ^ hR) ^ hR);
                    C0003ac c0003ac = C0075cu.f371a[a[i2].i];
                    C0003ac c0003ac2 = C0075cu.f371a[a[i2].n];
                    C0003ac c0003ac3 = C0075cu.f371a[a[i2].o];
                    C0020at.b(aAVar, c0003ac.a[C0059ce.f243b[this.bB][(dK[0] ^ hR) ^ hR][(dK[0] ^ hR) ^ hR]].q, this.cN[i2] + C0059ce.f243b[this.bB][(dK[0] ^ hR) ^ hR][(dK[3] ^ hR) ^ hR] + c0003ac.a[C0059ce.f243b[this.bB][(dK[0] ^ hR) ^ hR][(dK[0] ^ hR) ^ hR]].M, (this.aX[i2] - C0059ce.f243b[this.bB][(dK[0] ^ hR) ^ hR][(dK[1] ^ hR) ^ hR]) + c0003ac.a[C0059ce.f243b[this.bB][(dK[0] ^ hR) ^ hR][(dK[0] ^ hR) ^ hR]].ag, (dK[0] ^ hR) ^ hR, (dK[0] ^ hR) ^ hR);
                    C0020at.b(aAVar, c0003ac2.a[C0059ce.f243b[this.bB][(dK[3] ^ hR) ^ hR][(dK[0] ^ hR) ^ hR]].q, this.cN[i2] + C0059ce.f243b[this.bB][(dK[3] ^ hR) ^ hR][(dK[3] ^ hR) ^ hR] + c0003ac2.a[C0059ce.f243b[this.bB][(dK[3] ^ hR) ^ hR][(dK[0] ^ hR) ^ hR]].M, (this.aX[i2] - C0059ce.f243b[this.bB][(dK[3] ^ hR) ^ hR][(dK[1] ^ hR) ^ hR]) + c0003ac2.a[C0059ce.f243b[this.bB][(dK[3] ^ hR) ^ hR][(dK[0] ^ hR) ^ hR]].ag, (dK[0] ^ hR) ^ hR, (dK[0] ^ hR) ^ hR);
                    C0020at.b(aAVar, c0003ac3.a[C0059ce.f243b[this.bB][(dK[1] ^ hR) ^ hR][(dK[0] ^ hR) ^ hR]].q, this.cN[i2] + C0059ce.f243b[this.bB][(dK[1] ^ hR) ^ hR][(dK[3] ^ hR) ^ hR] + c0003ac3.a[C0059ce.f243b[this.bB][(dK[1] ^ hR) ^ hR][(dK[0] ^ hR) ^ hR]].M, (this.aX[i2] - C0059ce.f243b[this.bB][(dK[1] ^ hR) ^ hR][(dK[1] ^ hR) ^ hR]) + c0003ac3.a[C0059ce.f243b[this.bB][(dK[1] ^ hR) ^ hR][(dK[0] ^ hR) ^ hR]].ag, (dK[0] ^ hR) ^ hR, (dK[0] ^ hR) ^ hR);
                    if (this.bD == i2) {
                        C0026az.b.b(aAVar, a[i2].a, (this.cN[i2] + this.bs[(dK[1] ^ hR) ^ hR]) - ((dK[14] ^ hR) ^ hR), this.aX[i2] + this.cJ, (dK[3] ^ hR) ^ hR);
                        C0026az.b.b(aAVar, new StringBuffer().append(aM.cM).append(Y.b("H")).append(C0007ag.c(a[i2].ak)).toString(), (this.cN[i2] + this.bs[(dK[1] ^ hR) ^ hR]) - ((dK[14] ^ hR) ^ hR), this.aX[i2] + this.cJ + C0026az.b.k(), (dK[3] ^ hR) ^ hR);
                    } else {
                        C0026az.a.b(aAVar, a[i2].a, (this.cN[i2] + this.bs[(dK[1] ^ hR) ^ hR]) - ((dK[14] ^ hR) ^ hR), this.aX[i2] + this.cJ, (dK[3] ^ hR) ^ hR);
                        C0026az.a.b(aAVar, new StringBuffer().append(aM.cM).append(Y.b("H")).append(C0007ag.c(a[i2].ak)).toString(), (this.cN[i2] + this.bs[(dK[1] ^ hR) ^ hR]) - ((dK[14] ^ hR) ^ hR), this.aX[i2] + this.cJ + C0026az.a.k(), (dK[3] ^ hR) ^ hR);
                    }
                }
            }
        } catch (Exception e) {
        }
        super.C(aAVar);
    }

    private static void gS() {
        dK = new int[21];
        dK[0] = (120 ^ 99) & ((68 ^ 95) ^ (-1));
        dK[1] = "  ".length();
        dK[2] = 10 ^ 110;
        dK[3] = " ".length();
        dK[4] = 152 ^ 156;
        dK[5] = (((198 ^ 189) + (42 ^ 16)) - (81 ^ 21)) + (47 ^ 10);
        dK[6] = (-22739) & 23038;
        dK[7] = "   ".length();
        dK[8] = (((((2 + 145) - 133) + 140) + (((71 + 102) - 78) + 82)) - (((243 + 150) - 236) + 87)) + (50 ^ 67);
        dK[9] = -((27 ^ 90) ^ (224 ^ 130));
        dK[10] = (185 ^ 143) ^ (46 ^ 18);
        dK[11] = (((120 + 46) - 65) + 42) ^ (((122 + 60) - 6) + 3);
        dK[12] = (171 ^ 167) ^ (0 ^ 24);
        dK[13] = (-" ".length()) & (-1) & 16777215;
        dK[14] = (((147 + 26) - 53) + 30) ^ (((46 + 70) - (-27)) + 0);
        dK[15] = 243 ^ 181;
        dK[16] = (76 ^ 58) ^ (248 ^ 188);
        dK[17] = 107 ^ 59;
        dK[18] = 91 ^ 69;
        dK[19] = -" ".length();
        dK[20] = (-5757) & 574930684;
    }
}
