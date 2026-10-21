package nro;

/* JADX INFO: renamed from: nro.cf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cf.class */
public final class C0060cf implements InterfaceC0076cv {
    public C0063ci t;
    public int bV;
    public InterfaceC0077cw a;
    public C0063ci E;

    /* JADX INFO: renamed from: do, reason: not valid java name */
    public int f322do;
    public String P;
    public static final int hQ;
    public int dn;
    public int dq;
    private static int[] dJ;
    public static C0060cf b;
    public boolean bj = (dJ[13] ^ hQ) ^ hQ;
    public long an = 0;
    public C0063ci J = null;
    public String dz = new StringBuffer().append(aM.bH).append(Y.b("H")).toString();
    public C0022av i = new C0022av();

    /* JADX WARN: Multi-variable type inference failed */
    public C0060cf() {
        this.i.ag = aM.bH;
        this.i.bB = C0073cs.cl - ((dJ[14] ^ hQ) ^ hQ);
        if (this.i.bB > ((dJ[15] ^ hQ) ^ hQ)) {
            this.i.bB = (dJ[15] ^ hQ) ^ hQ;
        }
        this.i.bF = aB.ez + ((dJ[6] ^ hQ) ^ hQ);
        this.i.bC = (C0073cs.cl / ((dJ[6] ^ hQ) ^ hQ)) - (this.i.bB / ((dJ[6] ^ hQ) ^ hQ));
        this.i.bs = (dJ[1] ^ hQ) ^ hQ;
        this.i.S((dJ[16] ^ hQ) ^ hQ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w(String str) {
        this.t.f326a = aM.aL;
        this.P = str;
        if (C0073cs.f344a == null) {
            this.bj = (dJ[1] ^ hQ) ^ hQ;
            if (C0073cs.cS) {
                this.i.ek();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, InterfaceC0077cw interfaceC0077cw, String str) {
        this.t.f326a = aM.aL;
        this.P = str;
        this.i.d(i);
        if (this.i.c().equals("") || C0073cs.f344a != null) {
            return;
        }
        this.a = interfaceC0077cw;
        this.bj = (dJ[1] ^ hQ) ^ hQ;
    }

    public final void X(int i) {
        if (this.bj) {
            this.i.d(i);
        }
        if (this.i.c().equals("")) {
            this.t.f326a = aM.aL;
        } else {
            this.t.f326a = aM.df;
        }
    }

    public static C0060cf a() {
        if (b != null) {
            return b;
        }
        C0060cf c0060cf = new C0060cf();
        b = c0060cf;
        return c0060cf;
    }

    static {
        gQ();
        hQ = dJ[21];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ad(aA aAVar) {
        if (!this.bj || bQ.bB == ((dJ[10] ^ hQ) ^ hQ) || bQ.bB == ((dJ[17] ^ hQ) ^ hQ)) {
            return;
        }
        C0005ae.a(aAVar, this.dn, this.bV, this.f322do, this.dq, (dJ[18] ^ hQ) ^ hQ, (dJ[1] ^ hQ) ^ hQ);
        C0026az.t.b(aAVar, new StringBuffer().append(this.dz).append(this.P).toString(), this.i.bC, this.i.bH - (C0073cs.cS ? (dJ[19] ^ hQ) ^ hQ : (dJ[20] ^ hQ) ^ hQ), (dJ[13] ^ hQ) ^ hQ);
        C0001aa.a(aAVar, this.E, this.J, this.t);
        this.i.P(aAVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void gP() {
        if (this.bj) {
            if (bQ.bB != ((dJ[10] ^ hQ) ^ hQ) && bQ.bB != ((dJ[17] ^ hQ) ^ hQ)) {
                this.i.eh();
            }
            if (this.i.bh) {
                this.i.bh = (dJ[13] ^ hQ) ^ hQ;
                this.a.a(this.i.c(), this.P);
                this.i.t("");
                this.t.f326a = aM.aL;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.InterfaceC0076cv
    public final void a(int i, Object obj) {
        switch (i) {
            case 8000:
                C0007ag.k(Y.b("\u0018\u0010\u001c\u0001\u0007\u0017\u001fO\u000b\u001d\u000f\u0013HT"));
                if (this.a != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - this.an >= 1000) {
                        this.an = jCurrentTimeMillis;
                        this.a.a(this.i.c(), this.P);
                        this.i.t("");
                        this.t.f326a = aM.aL;
                        break;
                    }
                }
                break;
            case 8001:
                C0007ag.k(Y.b("\u0018\u0010\u001c\u0001\u0007\u0017\u001fO\u000b\u001d\u000f\u0013HW"));
                if (this.i.c().equals("")) {
                    this.bj = (dJ[13] ^ hQ) ^ hQ;
                    this.a.dh();
                }
                this.i.ei();
                break;
        }
    }

    private static void gQ() {
        dJ = new int[22];
        dJ[0] = (-157) & 8156;
        dJ[1] = " ".length();
        dJ[2] = (-(((21 + 62) - (-39)) + 41)) & (-24601) & 32763;
        dJ[3] = 50 ^ 116;
        dJ[4] = (215 ^ 179) ^ (31 ^ 103);
        dJ[5] = (46 ^ 1) ^ (241 ^ 196);
        dJ[6] = "  ".length();
        dJ[7] = (((12 + 34) - 37) + 132) ^ (((0 + 142) - 137) + 154);
        dJ[8] = (-19598) & 19917;
        dJ[9] = 241 ^ 181;
        dJ[10] = (((105 + 22) - 96) + 100) ^ (((14 + 70) - 21) + 71);
        dJ[11] = (((53 + 81) - 125) + 178) ^ (((32 + 103) - 121) + 161);
        dJ[12] = (40 ^ 21) ^ (96 ^ 67);
        dJ[13] = (111 ^ 116) & ((56 ^ 35) ^ (-1));
        dJ[14] = (41 ^ 10) ^ "   ".length();
        dJ[15] = ((223 + 58) - 134) + 103;
        dJ[16] = (85 ^ 90) ^ (31 ^ 64);
        dJ[17] = "   ".length();
        dJ[18] = -" ".length();
        dJ[19] = (239 ^ 153) ^ (41 ^ 78);
        dJ[20] = (133 ^ 154) ^ (70 ^ 85);
        dJ[21] = (-18224) & 574943151;
    }

    public final void gR() {
        this.E = new C0063ci(aM.dQ, this, (dJ[0] ^ hQ) ^ hQ, null, (dJ[1] ^ hQ) ^ hQ, (C0073cs.dj - aB.ey) + ((dJ[1] ^ hQ) ^ hQ));
        this.t = new C0063ci(aM.df, this, (dJ[2] ^ hQ) ^ hQ, null, C0073cs.cl - ((dJ[3] ^ hQ) ^ hQ), (C0073cs.dj - aB.ey) + ((dJ[1] ^ hQ) ^ hQ));
        this.J = null;
        this.f322do = this.i.bB + ((dJ[4] ^ hQ) ^ hQ);
        this.dq = this.i.bF + ((dJ[5] ^ hQ) ^ hQ);
        this.dn = (C0073cs.cl / ((dJ[6] ^ hQ) ^ hQ)) - (this.f322do / ((dJ[6] ^ hQ) ^ hQ));
        this.bV = this.i.bH - ((dJ[7] ^ hQ) ^ hQ);
        if (this.f322do > ((dJ[8] ^ hQ) ^ hQ)) {
            this.f322do = (dJ[8] ^ hQ) ^ hQ;
        }
        this.E.dm = this.dn;
        this.t.dm = (this.dn + this.f322do) - ((dJ[9] ^ hQ) ^ hQ);
        if (C0073cs.cS) {
            this.i.bH -= (dJ[10] ^ hQ) ^ hQ;
            this.bV -= (dJ[11] ^ hQ) ^ hQ;
            this.dq += (dJ[12] ^ hQ) ^ hQ;
            this.E.dm = ((C0073cs.cl / ((dJ[6] ^ hQ) ^ hQ)) - ((dJ[9] ^ hQ) ^ hQ)) - ((dJ[10] ^ hQ) ^ hQ);
            this.t.dm = (C0073cs.cl / ((dJ[6] ^ hQ) ^ hQ)) + ((dJ[10] ^ hQ) ^ hQ);
            this.E.dn = C0073cs.dj - ((dJ[12] ^ hQ) ^ hQ);
            this.t.dn = C0073cs.dj - ((dJ[12] ^ hQ) ^ hQ);
        }
    }
}
