package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/aC.class */
public final class aC extends aB implements InterfaceC0076cv {
    public int bD;
    public static final int eA;
    private static int[] bB;
    public C0022av b;
    public int cu;
    public int bF;
    public int bu;
    public String[] u;
    public C0022av c;
    public static aC a;
    public int di;

    @Override // nro.InterfaceC0076cv
    public final void a(int i, Object obj) {
        if (i == ((bB[4] ^ eA) ^ eA)) {
            C0075cu.f383a.cv();
            a = null;
        }
        if (i == ((bB[2] ^ eA) ^ eA)) {
            if (this.b.c() == null || this.b.c().equals("")) {
                C0073cs.l(aM.f58eO);
                return;
            }
            if (this.c.c() == null || this.c.c().equals("")) {
                C0073cs.l(aM.dG);
                return;
            }
            C0014an.a().c(this.b.c(), this.c.c());
            C0075cu.f383a.cv();
            a = null;
        }
    }

    @Override // nro.aB
    public final void l(int i) {
        if (this.b.bs) {
            this.b.d(i);
        } else if (this.c.bs) {
            this.c.d(i);
        }
        super.l(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.aB
    public final void dj() {
        if (C0073cs.e[(bB[2] ^ eA) ^ eA]) {
            this.bu -= (bB[4] ^ eA) ^ eA;
            if (this.bu < 0) {
                this.bu = (bB[4] ^ eA) ^ eA;
            }
        } else if (C0073cs.e[(bB[14] ^ eA) ^ eA]) {
            this.bu += (bB[4] ^ eA) ^ eA;
            if (this.bu > ((bB[4] ^ eA) ^ eA)) {
                this.bu = (bB[4] ^ eA) ^ eA;
            }
        }
        if (C0073cs.e[(bB[2] ^ eA) ^ eA] || C0073cs.e[(bB[14] ^ eA) ^ eA]) {
            C0073cs.cE();
            if (this.bu == ((bB[4] ^ eA) ^ eA)) {
                this.b.bs = (bB[8] ^ eA) ^ eA;
                this.c.bs = (bB[4] ^ eA) ^ eA;
                if (!C0073cs.cS) {
                    this.w = this.c.v;
                }
            } else if (this.bu == 0) {
                this.b.bs = (bB[4] ^ eA) ^ eA;
                this.c.bs = (bB[8] ^ eA) ^ eA;
                if (!C0073cs.cS) {
                    this.w = this.b.v;
                }
            } else {
                this.b.bs = (bB[8] ^ eA) ^ eA;
                this.c.bs = (bB[8] ^ eA) ^ eA;
            }
        }
        if (C0073cs.aC) {
            if (C0073cs.c(this.b.bC, this.b.bH, this.b.bB, this.b.bF)) {
                this.bu = (bB[8] ^ eA) ^ eA;
            } else if (C0073cs.c(this.c.bC, this.c.bH, this.c.bB, this.c.bF)) {
                this.bu = (bB[4] ^ eA) ^ eA;
            }
        }
        super.dj();
        C0073cs.cE();
    }

    public static aC a() {
        if (a == null) {
            a = new aC();
        }
        return a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.aB
    public final void C(aA aAVar) {
        C0075cu.m227a().C(aAVar);
        C0005ae.a(aAVar, this.bF, this.bD, this.cu, this.di, (bB[12] ^ eA) ^ eA, (bB[4] ^ eA) ^ eA);
        for (int i = (bB[8] ^ eA) ^ eA; i < this.u.length; i++) {
            C0026az.t.b(aAVar, this.u[i], C0073cs.cl / ((bB[2] ^ eA) ^ eA), this.bD + ((bB[13] ^ eA) ^ eA) + (i * ((bB[0] ^ eA) ^ eA)), (bB[2] ^ eA) ^ eA);
        }
        this.b.P(aAVar);
        this.c.P(aAVar);
        super.C(aAVar);
    }

    private static void es() {
        bB = new int[16];
        bB[0] = 166 ^ 178;
        bB[1] = (-((-9857) & 14014)) & (-26243) & 30719;
        bB[2] = "  ".length();
        bB[3] = ((141 + 128) - 142) + 23;
        bB[4] = " ".length();
        bB[5] = 55 ^ 89;
        bB[6] = (63 ^ 5) ^ (170 ^ 154);
        bB[7] = (((47 + 82) - 39) + 60) ^ (((110 + 83) - 176) + 164);
        bB[8] = (47 ^ 20) & ((36 ^ 31) ^ (-1));
        bB[9] = (((97 + 16) - 13) + 27) ^ (81 ^ 60);
        bB[10] = (220 ^ 176) ^ (161 ^ 152);
        bB[11] = (104 ^ 116) ^ (1 ^ 24);
        bB[12] = -" ".length();
        bB[13] = 175 ^ 160;
        bB[14] = 93 ^ 85;
        bB[15] = (-16427) & 574941354;
    }

    @Override // nro.aB
    public final void bZ() {
        C0075cu.m227a().bZ();
        this.b.eh();
        this.c.eh();
    }

    @Override // nro.aB
    public final void cv() {
        this.bu = (bB[8] ^ eA) ^ eA;
        try {
            if (aM.f61Z == 0) {
                hero69.f545a.platformRequest(Y.b("\u0000\u0001\u001a\u0017RJ]\u0001\u000f\u001a\r\u0015\u0007\u000b\u0015\u0000\u0006\u0019\u0007\t\rK\u0011\u0000\u0005Z"));
            }
            if (aM.f61Z == ((bB[2] ^ eA) ^ eA)) {
                hero69.f545a.platformRequest(Y.b("\u0000\u0001\u001a\u0017RJ]\u000b\u001a\u0014\t\b\u0006\u0007\u0013\u0003\u0004[\u0007\t\f\n\u001c\u000e\u000f\u0014@\u0004\u0007\b]"));
            }
            if (aM.f61Z == ((bB[4] ^ eA) ^ eA)) {
                hero69.f545a.platformRequest(Y.b("\u0000\u0001\u001a\u0017RJ]\u0018\u0007\u0007\u0002\u0003F\u0011\u0017\u000e\u0005\u001a\f\u000eF\u0006\u001d\u0002G\u0012\u000f\n\r\u0016_\u001f\t\u0012\u000bJXK\u001a\u001b\u0005\u0019"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public aC() {
        this.cu = C0073cs.cl - ((bB[0] ^ eA) ^ eA);
        if (this.cu > ((bB[1] ^ eA) ^ eA)) {
            this.cu = (bB[1] ^ eA) ^ eA;
        }
        this.u = C0026az.t.a(aM.aE, this.cu - ((bB[0] ^ eA) ^ eA));
        this.bF = (C0073cs.cl - this.cu) / ((bB[2] ^ eA) ^ eA);
        this.bD = (C0073cs.dj - ((bB[3] ^ eA) ^ eA)) - ((this.u.length - ((bB[4] ^ eA) ^ eA)) * ((bB[0] ^ eA) ^ eA));
        this.di = ((bB[5] ^ eA) ^ eA) + ((this.u.length - ((bB[4] ^ eA) ^ eA)) * ((bB[0] ^ eA) ^ eA));
        this.b = new C0022av();
        this.b.ag = aM.bA;
        this.b.bC = this.bF + ((bB[6] ^ eA) ^ eA);
        this.b.bH = this.bD + ((bB[7] ^ eA) ^ eA) + ((this.u.length - ((bB[4] ^ eA) ^ eA)) * ((bB[0] ^ eA) ^ eA));
        this.b.bB = this.cu - ((bB[0] ^ eA) ^ eA);
        this.b.bF = aB.ez + ((bB[2] ^ eA) ^ eA);
        if (C0073cs.cS) {
            this.b.bs = (bB[8] ^ eA) ^ eA;
        } else {
            this.b.bs = (bB[4] ^ eA) ^ eA;
        }
        this.b.T((bB[8] ^ eA) ^ eA);
        if (!C0073cs.cS) {
            this.w = this.b.v;
        }
        this.c = new C0022av();
        this.c.ag = aM.dV;
        this.c.bC = this.bF + ((bB[6] ^ eA) ^ eA);
        this.c.bH = this.b.bH + ((bB[7] ^ eA) ^ eA);
        this.c.bB = this.cu - ((bB[0] ^ eA) ^ eA);
        this.c.bF = aB.ez + ((bB[2] ^ eA) ^ eA);
        this.c.bs = (bB[8] ^ eA) ^ eA;
        this.c.T((bB[8] ^ eA) ^ eA);
        this.x = new C0063ci(aM.aL, this, (bB[4] ^ eA) ^ eA, (Object) null);
        this.y = new C0063ci(aM.aT, this, (bB[2] ^ eA) ^ eA, (Object) null);
        if (C0073cs.cS) {
            this.y.dm = (C0073cs.cl / ((bB[2] ^ eA) ^ eA)) + ((bB[9] ^ eA) ^ eA);
            this.x.dm = (C0073cs.cl / ((bB[2] ^ eA) ^ eA)) - ((bB[10] ^ eA) ^ eA);
            C0063ci c0063ci = this.y;
            C0063ci c0063ci2 = this.x;
            int i = this.bD + this.di + ((bB[11] ^ eA) ^ eA);
            c0063ci2.dn = i;
            c0063ci.dn = i;
        }
    }

    static {
        es();
        eA = bB[15];
    }
}
