package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/aQ.class */
public final class aQ extends bS {
    public String[] V;
    public int di;
    public static final int eS;
    private static int[] bY;
    public boolean aJ;
    public int cu;
    public long X = -1;

    public aQ() {
        this.di = (bY[0] ^ eS) ^ eS;
        if (C0073cs.cl <= ((bY[1] ^ eS) ^ eS)) {
            this.di = (bY[2] ^ eS) ^ eS;
        }
        if (C0073cs.cl > ((bY[3] ^ eS) ^ eS)) {
            this.di = (bY[4] ^ eS) ^ eS;
        }
    }

    public final void eH() {
        C0073cs.f344a = this;
        this.X = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(String str, C0063ci c0063ci, C0063ci c0063ci2, C0063ci c0063ci3) {
        this.V = C0026az.p.a(str, C0073cs.cl - ((this.di << ((bY[5] ^ eS) ^ eS)) + ((bY[6] ^ eS) ^ eS)));
        this.F = c0063ci;
        this.o = c0063ci2;
        this.E = c0063ci3;
        this.cu = (bY[4] ^ eS) ^ eS;
        if (this.V.length >= ((bY[7] ^ eS) ^ eS)) {
            this.cu = (this.V.length * C0026az.p.k()) + ((bY[6] ^ eS) ^ eS);
        }
        if (C0073cs.cS) {
            if (c0063ci != null) {
                this.F.dm = ((C0073cs.cl / ((bY[8] ^ eS) ^ eS)) - ((bY[9] ^ eS) ^ eS)) - ((bY[7] ^ eS) ^ eS);
                this.F.dn = C0073cs.dj - ((bY[10] ^ eS) ^ eS);
            }
            if (c0063ci3 != null) {
                this.E.dm = (C0073cs.cl / ((bY[8] ^ eS) ^ eS)) + ((bY[7] ^ eS) ^ eS);
                this.E.dn = C0073cs.dj - ((bY[10] ^ eS) ^ eS);
            }
            if (c0063ci2 != null) {
                this.o.dm = (C0073cs.cl / ((bY[8] ^ eS) ^ eS)) - ((bY[0] ^ eS) ^ eS);
                this.o.dn = C0073cs.dj - ((bY[10] ^ eS) ^ eS);
            }
        }
        this.aJ = (bY[11] ^ eS) ^ eS;
        this.X = -1L;
    }

    static {
        eJ();
        eS = bY[14];
    }

    @Override // nro.bS
    public final void C(aA aAVar) {
        aAVar.e((bY[11] ^ eS) ^ eS, (bY[11] ^ eS) ^ eS, C0073cs.cl, C0073cs.dj);
        if (cK.bk) {
            return;
        }
        int i = (C0073cs.dj - this.cu) - ((bY[12] ^ eS) ^ eS);
        C0001aa.c(this.di, i, C0073cs.cl - (this.di << ((bY[5] ^ eS) ^ eS)), this.cu, aAVar);
        int length = (i + ((this.cu - (this.V.length * C0026az.p.k())) / ((bY[8] ^ eS) ^ eS))) - ((bY[8] ^ eS) ^ eS);
        if (this.aJ) {
            length += 8;
            C0073cs.a(C0073cs.df, length - ((bY[13] ^ eS) ^ eS), aAVar);
        }
        int i2 = (bY[11] ^ eS) ^ eS;
        int iK = length;
        while (true) {
            int i3 = iK;
            if (i2 >= this.V.length) {
                super.C(aAVar);
                return;
            } else {
                C0026az.a.b(aAVar, this.V[i2], C0073cs.df, i3, (bY[8] ^ eS) ^ eS);
                i2++;
                iK = i3 + C0026az.p.k();
            }
        }
    }

    @Override // nro.bS
    public final void Z() {
        super.Z();
        if (this.X == -1 || bQ.a() <= this.X) {
            return;
        }
        C0073cs.dg();
    }

    public final void eI() {
        a(aM.dd, (C0063ci) null, (C0063ci) null, (C0063ci) null);
        C0073cs.f344a = this;
        this.X = bQ.a() + 5000;
    }

    public final void u(String str) {
        this.V = C0026az.p.a(str, C0073cs.cl - ((this.di << ((bY[5] ^ eS) ^ eS)) + ((bY[6] ^ eS) ^ eS)));
        this.cu = (bY[4] ^ eS) ^ eS;
        if (this.V.length >= ((bY[7] ^ eS) ^ eS)) {
            this.cu = (this.V.length * C0026az.p.k()) + ((bY[6] ^ eS) ^ eS);
        }
    }

    private static void eJ() {
        bY = new int[15];
        bY[0] = (211 ^ 144) ^ (94 ^ 62);
        bY[1] = (((82 ^ 89) + (((44 + 89) - (-2)) + 19)) - (((64 + 44) - 11) + 46)) + ((149 + 145) - 169) + 29;
        bY[2] = (112 ^ 119) ^ (164 ^ 169);
        bY[3] = (-1073) & 1392;
        bY[4] = (106 ^ 23) ^ (109 ^ 64);
        bY[5] = " ".length();
        bY[6] = 21 ^ 1;
        bY[7] = 133 ^ 128;
        bY[8] = "  ".length();
        bY[9] = 45 ^ 105;
        bY[10] = (239 ^ 176) ^ (193 ^ 172);
        bY[11] = (81 ^ 74) & ((29 ^ 6) ^ (-1));
        bY[12] = 41 ^ 15;
        bY[13] = 68 ^ 72;
        bY[14] = (-((-5161) & 22399)) & (-5122) & 574947287;
    }
}
