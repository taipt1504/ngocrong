package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bP.class */
public final class bP extends bS {
    public C0022av i;
    public static final int fU;
    public int cu;
    public String[] V;
    private static int[] di;

    static {
        fX();
        fU = di[9];
    }

    @Override // nro.bS
    public final void Z() {
        this.i.eh();
        super.Z();
    }

    @Override // nro.bS
    public final void l(int i) {
        this.i.d(i);
        super.l(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public bP() {
        this.cu = (di[0] ^ fU) ^ fU;
        if (C0073cs.cl <= ((di[1] ^ fU) ^ fU)) {
            this.cu = (di[2] ^ fU) ^ fU;
        }
        this.i = new C0022av();
        this.i.bC = this.cu + ((di[2] ^ fU) ^ fU);
        this.i.bH = (C0073cs.dj - aB.ez) - ((di[3] ^ fU) ^ fU);
        this.i.bB = C0073cs.cl - (((di[4] ^ fU) ^ fU) * (this.cu + ((di[2] ^ fU) ^ fU)));
        this.i.bF = aB.ez + ((di[4] ^ fU) ^ fU);
        this.i.bs = (di[5] ^ fU) ^ fU;
        this.E = this.i.v;
    }

    private static void fX() {
        di = new int[10];
        di[0] = 133 ^ 173;
        di[1] = (((112 ^ 57) + (24 ^ 74)) - (210 ^ 177)) + (64 ^ 56);
        di[2] = (((26 + 55) - 43) + 136) ^ (((78 + 63) - (-1)) + 22);
        di[3] = 91 ^ 112;
        di[4] = "  ".length();
        di[5] = " ".length();
        di[6] = (-21505) & 30386;
        di[7] = (((76 + 75) - 73) + 137) ^ (((8 + 59) - (-61)) + 26);
        di[8] = 229 ^ 160;
        di[9] = (-(11 ^ 77)) & (-17417) & 574942413;
    }

    @Override // nro.bS
    public final void C(aA aAVar) {
        C0073cs.a.a(aAVar, this.cu, (C0073cs.dj - ((di[7] ^ fU) ^ fU)) - aB.ey, C0073cs.cl - (this.cu << ((di[5] ^ fU) ^ fU)), (di[8] ^ fU) ^ fU, this.V);
        this.i.P(aAVar);
        super.C(aAVar);
    }

    public final void a(String str, C0063ci c0063ci, int i) {
        this.i.t("");
        this.i.T(i);
        this.V = C0026az.p.a(str, C0073cs.cl - (this.cu << ((di[5] ^ fU) ^ fU)));
        this.F = new C0063ci(aM.aL, C0073cs.a(), (di[6] ^ fU) ^ fU, (Object) null);
        this.o = c0063ci;
        C0073cs.f344a = this;
    }
}
