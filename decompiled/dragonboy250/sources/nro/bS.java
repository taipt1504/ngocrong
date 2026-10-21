package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bS.class */
public abstract class bS {
    public C0063ci F;
    public C0063ci E;
    public static final int fX;
    private static int[] dl;
    public C0063ci o;

    public void C(aA aAVar) {
        aAVar.g(-aAVar.l(), -aAVar.p());
        aAVar.e((dl[0] ^ fX) ^ fX, (dl[0] ^ fX) ^ fX, C0073cs.cl, C0073cs.dj);
        C0001aa.a(aAVar, this.F, this.o, this.E);
    }

    public void l(int i) {
        switch (i) {
            case -39:
            case -2:
                C0073cs.d[(dl[1] ^ fX) ^ fX] = ((dl[2] ^ fX) ^ fX) == true ? 1 : 0;
                C0073cs.e[(dl[1] ^ fX) ^ fX] = ((dl[2] ^ fX) ^ fX) == true ? 1 : 0;
                break;
            case -38:
            case -1:
                C0073cs.d[(dl[3] ^ fX) ^ fX] = ((dl[2] ^ fX) ^ fX) == true ? 1 : 0;
                C0073cs.e[(dl[3] ^ fX) ^ fX] = ((dl[2] ^ fX) ^ fX) == true ? 1 : 0;
                break;
            case -27:
                break;
            case -22:
            case -7:
                C0073cs.d[(dl[4] ^ fX) ^ fX] = ((dl[2] ^ fX) ^ fX) == true ? 1 : 0;
                C0073cs.e[(dl[4] ^ fX) ^ fX] = ((dl[2] ^ fX) ^ fX) == true ? 1 : 0;
                break;
            case -21:
            case -6:
                C0073cs.d[(dl[5] ^ fX) ^ fX] = ((dl[2] ^ fX) ^ fX) == true ? 1 : 0;
                C0073cs.e[(dl[5] ^ fX) ^ fX] = ((dl[2] ^ fX) ^ fX) == true ? 1 : 0;
                break;
            case -5:
            case 10:
                C0073cs.d[(dl[6] ^ fX) ^ fX] = ((dl[2] ^ fX) ^ fX) == true ? 1 : 0;
                C0073cs.e[(dl[6] ^ fX) ^ fX] = ((dl[2] ^ fX) ^ fX) == true ? 1 : 0;
                break;
        }
    }

    private static void ga() {
        dl = new int[9];
        dl[0] = ((231 ^ 186) ^ (246 ^ 155)) & (((130 ^ 184) ^ (87 ^ 93)) ^ (-" ".length()));
        dl[1] = (9 ^ 95) ^ (226 ^ 188);
        dl[2] = " ".length();
        dl[3] = "  ".length();
        dl[4] = 159 ^ 146;
        dl[5] = 67 ^ 79;
        dl[6] = (182 ^ 191) ^ (116 ^ 120);
        dl[7] = -" ".length();
        dl[8] = (-90) & 574925017;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Z() {
        if (this.o != null && (C0073cs.e[(dl[6] ^ fX) ^ fX] || aB.a(this.o))) {
            C0073cs.e[(dl[6] ^ fX) ^ fX] = ((dl[0] ^ fX) ^ fX) == true ? 1 : 0;
            C0073cs.bw = (dl[0] ^ fX) ^ fX;
            aB.bP = (dl[7] ^ fX) ^ fX;
            C0073cs.aC = (dl[0] ^ fX) ^ fX;
            if (this.o != null) {
                this.o.gW();
            }
            aB.bP = (dl[7] ^ fX) ^ fX;
        }
        if (this.F != null && (C0073cs.e[(dl[5] ^ fX) ^ fX] || aB.a(this.F))) {
            C0073cs.e[(dl[5] ^ fX) ^ fX] = ((dl[0] ^ fX) ^ fX) == true ? 1 : 0;
            C0073cs.bw = (dl[0] ^ fX) ^ fX;
            aB.bP = (dl[7] ^ fX) ^ fX;
            C0073cs.aC = (dl[0] ^ fX) ^ fX;
            if (this.F != null) {
                this.F.gW();
            }
            aB.bP = (dl[7] ^ fX) ^ fX;
        }
        if (this.E != null && (C0073cs.e[(dl[4] ^ fX) ^ fX] || aB.a(this.E))) {
            C0073cs.e[(dl[4] ^ fX) ^ fX] = ((dl[0] ^ fX) ^ fX) == true ? 1 : 0;
            C0073cs.bw = (dl[0] ^ fX) ^ fX;
            C0073cs.aC = (dl[0] ^ fX) ^ fX;
            aB.bP = (dl[7] ^ fX) ^ fX;
            if (this.E != null) {
                this.E.gW();
            }
            aB.bP = (dl[7] ^ fX) ^ fX;
        }
        C0073cs.cE();
        C0073cs.cu();
    }

    static {
        ga();
        fX = dl[8];
    }
}
