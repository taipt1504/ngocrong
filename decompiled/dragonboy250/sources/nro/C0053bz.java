package nro;

/* JADX INFO: renamed from: nro.bz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bz.class */
public final class C0053bz implements InterfaceC0076cv {
    public int bC;
    public int dO;
    private static int[] cS;
    public int bH;
    public int dq;
    public boolean bw;
    public int dm;
    public int cJ;
    public boolean bg;
    public int dP;
    public static final int fE;
    public String ae;
    public int di;
    public int dJ;
    public int bu;
    public static C0009ai c;
    public int dM = (cS[9] ^ fE) ^ fE;
    public int bD = (cS[1] ^ fE) ^ fE;
    public int dL = (cS[10] ^ fE) ^ fE;
    public cT G = new cT(Y.b("\u001e<\u001a\u0002\u0005\u0016"));
    public C0063ci o = new C0063ci(aM.co, this, (cS[0] ^ fE) ^ fE, (Object) null);
    public C0063ci E = new C0063ci(aM.aL, this, (cS[4] ^ fE) ^ fE, (Object) null);

    /* JADX WARN: Multi-variable type inference failed */
    public final void X(aA aAVar) {
        aAVar.g(-this.cJ, (cS[1] ^ fE) ^ fE);
        C0005ae.a(aAVar, this.bC, this.dP - ((cS[11] ^ fE) ^ fE), this.bH, this.dJ + ((cS[11] ^ fE) ^ fE), (cS[12] ^ fE) ^ fE, (cS[0] ^ fE) ^ fE);
        C0026az.a.b(aAVar, aM.cZ, this.bC + (this.bH / ((cS[4] ^ fE) ^ fE)), this.dP - ((cS[13] ^ fE) ^ fE), (cS[4] ^ fE) ^ fE);
        if (this.dO >= 0 && this.dO <= aI.u.size() - ((cS[0] ^ fE) ^ fE)) {
            aI aIVar = (aI) aI.u.elementAt(this.dO);
            if (aIVar.e != null) {
                C0059ce.m206c().a(aAVar, aIVar.e, C0073cs.cl / ((cS[4] ^ fE) ^ fE), this.dP + ((cS[14] ^ fE) ^ fE), (cS[0] ^ fE) ^ fE, (cS[1] ^ fE) ^ fE);
            }
        }
        C0059ce.m206c().a(aAVar, C0073cs.cl / ((cS[4] ^ fE) ^ fE), this.dP + ((cS[14] ^ fE) ^ fE), (cS[0] ^ fE) ^ fE, C0059ce.m206c().gE, (cS[1] ^ fE) ^ fE);
        aAVar.e(this.bC, this.dP + this.dL, this.bH, (this.dJ - this.dL) - ((cS[6] ^ fE) ^ fE));
        if (c != null) {
            aAVar.g((cS[1] ^ fE) ^ fE, -c.bF);
        }
        for (int i = (cS[1] ^ fE) ^ fE; i < this.bD; i++) {
            int i2 = this.bC + ((cS[6] ^ fE) ^ fE);
            int i3 = this.dP + (i * this.dM) + this.dL;
            if ((i3 + this.dM) - (c != null ? c.bF : (cS[1] ^ fE) ^ fE) >= this.dP + this.dL) {
                if (i3 - (c != null ? c.bF : (cS[1] ^ fE) ^ fE) <= this.dP + this.dL + this.dJ) {
                    aI aIVar2 = (aI) aI.u.elementAt(i);
                    C0026az c0026az = C0026az.A;
                    if (i == this.dO) {
                        c0026az = C0026az.L;
                    }
                    if (aIVar2.f47a != null) {
                        c0026az.b(aAVar, aIVar2.f47a, i2 + ((cS[15] ^ fE) ^ fE), i3, (cS[1] ^ fE) ^ fE);
                    }
                    if (aIVar2.bF > 0) {
                        c0026az.b(aAVar, new StringBuffer().append(aIVar2.bF).append(Y.b("H")).append(aM.eI).toString(), (i2 + this.bH) - ((cS[15] ^ fE) ^ fE), i3, (cS[0] ^ fE) ^ fE);
                    } else if (aIVar2.bD > 0) {
                        c0026az.b(aAVar, new StringBuffer().append(aIVar2.bD).append(Y.b("H")).append(aM.fH).toString(), (i2 + this.bH) - ((cS[15] ^ fE) ^ fE), i3, (cS[0] ^ fE) ^ fE);
                    }
                    if (aIVar2.e != null) {
                        C0020at.b(aAVar, aIVar2.e[(cS[1] ^ fE) ^ fE], i2, i3, (cS[1] ^ fE) ^ fE, (cS[1] ^ fE) ^ fE);
                    }
                }
            }
        }
        aAVar.g((cS[1] ^ fE) ^ fE, -aAVar.p());
        aAVar.e((cS[1] ^ fE) ^ fE, (cS[1] ^ fE) ^ fE, C0073cs.cl, C0073cs.dj);
        C0001aa.a(aAVar, this.o, (C0063ci) null, this.E);
    }

    public void Z() {
        this.di = this.bC + this.bH;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(boolean z) {
        C0059ce.m206c();
        this.bg = (cS[0] ^ fE) ^ fE;
        this.bw = (cS[1] ^ fE) ^ fE;
        if (this.bw) {
            this.bH = (cS[2] ^ fE) ^ fE;
            this.dJ = (cS[3] ^ fE) ^ fE;
            this.bC = (C0073cs.cl / ((cS[4] ^ fE) ^ fE)) - (this.bH / ((cS[4] ^ fE) ^ fE));
            this.dP = (C0073cs.dj / ((cS[4] ^ fE) ^ fE)) - (this.dJ / ((cS[4] ^ fE) ^ fE));
        } else {
            this.bH = (cS[2] ^ fE) ^ fE;
            this.dJ = (cS[2] ^ fE) ^ fE;
            this.bC = (C0073cs.cl / ((cS[4] ^ fE) ^ fE)) - (this.bH / ((cS[4] ^ fE) ^ fE));
            this.dP = (C0073cs.dj / ((cS[4] ^ fE) ^ fE)) - (this.dJ / ((cS[4] ^ fE) ^ fE));
            if (C0073cs.dj < ((cS[5] ^ fE) ^ fE)) {
                this.dP -= (cS[6] ^ fE) ^ fE;
            }
        }
        this.cJ = this.bC;
        this.di = (cS[1] ^ fE) ^ fE;
        this.bD = aI.u.size();
        if (C0073cs.cS) {
            this.o.dm = this.bC;
            this.o.dn = this.dP + this.dJ + ((cS[7] ^ fE) ^ fE);
            this.E.dm = (this.bC + this.bH) - ((cS[8] ^ fE) ^ fE);
            this.E.dn = this.dP + this.dJ + ((cS[7] ^ fE) ^ fE);
        }
        C0009ai c0009ai = new C0009ai();
        c = c0009ai;
        c0009ai.a(this.bD, this.dM, this.bC, this.dP + this.dL, this.bH, this.dJ - this.dL, (cS[0] ^ fE) ^ fE, (cS[0] ^ fE) ^ fE);
    }

    @Override // nro.InterfaceC0076cv
    public final void a(int i, Object obj) {
        if (i == ((cS[4] ^ fE) ^ fE)) {
            Z();
        }
        if (i != ((cS[0] ^ fE) ^ fE) || this.bw || this.dO < 0) {
            return;
        }
        Z();
        if (C0059ce.m206c().f282b != null) {
            C0014an c0014anA = C0014an.a();
            int i2 = (cS[16] ^ fE) ^ fE;
            c0014anA.a(i2 == true ? (byte) 1 : (byte) 0, ((aI) aI.u.elementAt(this.dO)).bC, "");
            return;
        }
        C0014an c0014anA2 = C0014an.a();
        int i3 = (cS[4] ^ fE) ^ fE;
        c0014anA2.a(i3 == true ? (byte) 1 : (byte) 0, ((aI) aI.u.elementAt(this.dO)).bC, this.ae);
    }

    private static void fF() {
        cS = new int[18];
        cS[0] = " ".length();
        cS[1] = (25 ^ 11) & ((38 ^ 52) ^ (-1));
        cS[2] = ((18 + 168) - 113) + 97;
        cS[3] = (249 ^ 165) ^ (2 ^ 40);
        cS[4] = "  ".length();
        cS[5] = ((22 + 70) - 53) + 201;
        cS[6] = (230 ^ 178) ^ (68 ^ 26);
        cS[7] = 168 ^ 173;
        cS[8] = (41 ^ 35) ^ (197 ^ 139);
        cS[9] = 91 ^ 67;
        cS[10] = (((54 + 10) - 28) + 91) ^ (229 ^ 168);
        cS[11] = 167 ^ 182;
        cS[12] = -" ".length();
        cS[13] = 174 ^ 169;
        cS[14] = 131 ^ 174;
        cS[15] = 45 ^ 57;
        cS[16] = 132 ^ 128;
        cS[17] = (-((-1069) & 5950)) & (-73) & 574929881;
    }

    static {
        fF();
        fE = cS[17];
    }
}
