package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bN.class */
public final class bN extends aB implements InterfaceC0076cv {
    public int bB;
    public int dn;
    public C0060cf b;
    public int cu;
    public static bN a;
    public static final int fS;
    public String dz;
    public int bF;
    public int bD;
    public String[] r;
    private static int[] dg;
    public int dm;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public C0022av[] f184a;

    @Override // nro.aB
    public final void bZ() {
        C0075cu.m227a().bZ();
        for (int i = (dg[3] ^ fS) ^ fS; i < this.f184a.length; i++) {
            this.f184a[i].eh();
        }
    }

    static {
        fV();
        fS = dg[15];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i, String str) {
        this.dn = i;
        this.dz = str;
        this.bD = C0073cs.cl - ((dg[4] ^ fS) ^ fS);
        if (this.bD > ((dg[5] ^ fS) ^ fS)) {
            this.bD = (dg[5] ^ fS) ^ fS;
        }
        C0007ag.k(new StringBuffer().append(Y.b("\u001c\u001c\u001a\u000b\rXR")).append(str).toString());
        this.r = C0026az.a.a(str, this.bD - ((dg[4] ^ fS) ^ fS));
        this.bB = (C0073cs.cl - this.bD) / ((dg[6] ^ fS) ^ fS);
        this.f184a = new C0022av[this.dn];
        this.cu = (this.f184a.length * ((dg[7] ^ fS) ^ fS)) + ((this.r.length - ((dg[1] ^ fS) ^ fS)) * ((dg[4] ^ fS) ^ fS)) + ((dg[8] ^ fS) ^ fS);
        this.bF = ((C0073cs.dj - this.cu) - ((dg[8] ^ fS) ^ fS)) - ((this.r.length - ((dg[1] ^ fS) ^ fS)) * ((dg[4] ^ fS) ^ fS));
        for (int i2 = (dg[3] ^ fS) ^ fS; i2 < this.f184a.length; i2++) {
            this.f184a[i2] = new C0022av();
            this.f184a[i2].ag = "";
            this.f184a[i2].bC = this.bB + ((dg[9] ^ fS) ^ fS);
            this.f184a[i2].bH = this.bF + ((dg[7] ^ fS) ^ fS) + ((this.r.length - ((dg[1] ^ fS) ^ fS)) * ((dg[4] ^ fS) ^ fS)) + (i2 * ((dg[7] ^ fS) ^ fS));
            this.f184a[i2].bB = this.bD - ((dg[4] ^ fS) ^ fS);
            this.f184a[i2].bF = aB.ez + ((dg[6] ^ fS) ^ fS);
            if (C0073cs.cS) {
                this.f184a[(dg[3] ^ fS) ^ fS].bs = (dg[3] ^ fS) ^ fS;
            } else {
                this.f184a[(dg[3] ^ fS) ^ fS].bs = (dg[1] ^ fS) ^ fS;
            }
            if (!C0073cs.cS) {
                this.w = this.f184a[(dg[3] ^ fS) ^ fS].v;
            }
        }
        this.x = new C0063ci(aM.aL, this, (dg[1] ^ fS) ^ fS, (Object) null);
        this.y = new C0063ci(aM.dQ, this, (dg[6] ^ fS) ^ fS, (Object) null);
        if (C0073cs.cS) {
            this.y.dm = (C0073cs.cl / ((dg[6] ^ fS) ^ fS)) + ((dg[10] ^ fS) ^ fS);
            this.x.dm = (C0073cs.cl / ((dg[6] ^ fS) ^ fS)) - ((dg[11] ^ fS) ^ fS);
            C0063ci c0063ci = this.y;
            C0063ci c0063ci2 = this.x;
            int i3 = this.bF + this.cu + ((dg[0] ^ fS) ^ fS);
            c0063ci2.dn = i3;
            c0063ci.dn = i3;
        }
        cv();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.aB
    public final void dj() {
        if (C0073cs.e[(dg[6] ^ fS) ^ fS]) {
            this.dm -= (dg[1] ^ fS) ^ fS;
            if (this.dm < 0) {
                this.dm = this.f184a.length - ((dg[1] ^ fS) ^ fS);
            }
        } else if (C0073cs.e[(dg[14] ^ fS) ^ fS]) {
            this.dm += (dg[1] ^ fS) ^ fS;
            if (this.dm > this.f184a.length - ((dg[1] ^ fS) ^ fS)) {
                this.dm = (dg[3] ^ fS) ^ fS;
            }
        }
        if (C0073cs.e[(dg[6] ^ fS) ^ fS] || C0073cs.e[(dg[14] ^ fS) ^ fS]) {
            C0073cs.cE();
            for (int i = (dg[3] ^ fS) ^ fS; i < this.f184a.length; i++) {
                if (this.dm == i) {
                    this.f184a[i].bs = (dg[1] ^ fS) ^ fS;
                    if (!C0073cs.cS) {
                        this.w = this.f184a[i].v;
                    }
                } else {
                    this.f184a[i].bs = (dg[3] ^ fS) ^ fS;
                }
                if (C0073cs.aC && C0073cs.c(this.f184a[i].bC, this.f184a[i].bH, this.f184a[i].bB, this.f184a[i].bF)) {
                    this.dm = i;
                    break;
                }
            }
        }
        super.dj();
        C0073cs.cE();
    }

    @Override // nro.aB
    public final void l(int i) {
        for (int i2 = (dg[3] ^ fS) ^ fS; i2 < this.f184a.length; i2++) {
            if (this.f184a[i2].bs) {
                this.f184a[i2].d(i);
                break;
            }
        }
        super.l(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.aB
    public final void cv() {
        if ((bQ.bB != ((dg[0] ^ fS) ^ fS) || this.f184a.length != ((dg[1] ^ fS) ^ fS)) && (bQ.bB != ((dg[2] ^ fS) ^ fS) || this.f184a.length != ((dg[1] ^ fS) ^ fS))) {
            this.dm = (dg[3] ^ fS) ^ fS;
            super.cv();
            return;
        }
        this.b = new C0060cf();
        this.b.dz = this.dz;
        this.b.i.ag = this.f184a[(dg[3] ^ fS) ^ fS].R;
        this.b.P = "";
        this.b.bj = (dg[1] ^ fS) ^ fS;
        this.b.i.T((dg[3] ^ fS) ^ fS);
        if (C0073cs.cS) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.aB
    public final void C(aA aAVar) {
        C0075cu.m227a().C(aAVar);
        C0005ae.a(aAVar, this.bB, this.bF, this.bD, this.cu, (dg[12] ^ fS) ^ fS, (dg[1] ^ fS) ^ fS);
        for (int i = (dg[3] ^ fS) ^ fS; i < this.r.length; i++) {
            C0026az.t.b(aAVar, this.r[i], C0073cs.cl / ((dg[6] ^ fS) ^ fS), this.bF + ((dg[13] ^ fS) ^ fS) + (i * ((dg[4] ^ fS) ^ fS)), (dg[6] ^ fS) ^ fS);
        }
        for (int i2 = (dg[3] ^ fS) ^ fS; i2 < this.f184a.length; i2++) {
            this.f184a[i2].P(aAVar);
        }
        super.C(aAVar);
    }

    public static bN a() {
        if (a == null) {
            a = new bN();
        }
        return a;
    }

    @Override // nro.InterfaceC0076cv
    public final void a(int i, Object obj) {
        if (i == ((dg[1] ^ fS) ^ fS)) {
            C0075cu.f383a.cv();
            a = null;
        }
        if (i == ((dg[6] ^ fS) ^ fS)) {
            if ((bQ.bB == ((dg[0] ^ fS) ^ fS) && this.f184a.length == ((dg[1] ^ fS) ^ fS)) || (bQ.bB == ((dg[2] ^ fS) ^ fS) && this.f184a.length == ((dg[1] ^ fS) ^ fS))) {
                if (this.b.i.c() == null || this.b.i.c().equals("")) {
                    C0073cs.l(aM.dl);
                    return;
                }
                this.f184a[(dg[3] ^ fS) ^ fS].t(this.b.i.c());
                C0014an.a().a(this.f184a);
                C0075cu.f383a.cv();
                return;
            }
            for (int i2 = (dg[3] ^ fS) ^ fS; i2 < this.f184a.length; i2++) {
                if (this.f184a[i2].c() == null || this.f184a[i2].c().equals("")) {
                    C0073cs.l(aM.dl);
                    return;
                }
            }
            C0014an.a().a(this.f184a);
            C0075cu.f383a.cv();
        }
    }

    private static void fV() {
        dg = new int[16];
        dg[0] = (((8 + 131) - 43) + 43) ^ (((23 + 19) - (-79)) + 21);
        dg[1] = " ".length();
        dg[2] = "   ".length();
        dg[3] = (45 ^ 21) & ((125 ^ 69) ^ (-1));
        dg[4] = 25 ^ 13;
        dg[5] = (-((-16963) & 32479)) & (-1) & 15836;
        dg[6] = "  ".length();
        dg[7] = 165 ^ 134;
        dg[8] = 58 ^ 18;
        dg[9] = (52 ^ 79) ^ (42 ^ 91);
        dg[10] = (150 ^ 168) ^ (104 ^ 68);
        dg[11] = (((26 + 80) - (-57)) + 47) ^ (((122 + 133) - 252) + 132);
        dg[12] = -" ".length();
        dg[13] = (((126 + 175) - 161) + 67) ^ (((57 + 51) - (-56)) + 28);
        dg[14] = 15 ^ 7;
        dg[15] = (-1116) & 574926043;
    }
}
