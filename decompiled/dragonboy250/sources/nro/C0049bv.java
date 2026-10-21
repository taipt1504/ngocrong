package nro;

/* JADX INFO: renamed from: nro.bv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bv.class */
public final class C0049bv {

    /* JADX INFO: renamed from: do, reason: not valid java name */
    public int f190do;
    public int dn;
    public int cJ;
    public int dq;
    public int[] bJ;
    public static final int fA;
    public int bV;
    public int dP;
    public int dm;
    public int bB;
    public int bu;
    public int bD;
    public int bH;
    public int cu;
    public int di;
    public short q;
    private static int[] cM;
    public int bF;

    public C0049bv() {
        new cA();
        this.bV = (cM[0] ^ fA) ^ fA;
        this.f190do = (cM[1] ^ fA) ^ fA;
        this.dq = (cM[1] ^ fA) ^ fA;
        int[] iArr = new int[(cM[2] ^ fA) ^ fA];
        iArr[(cM[1] ^ fA) ^ fA] = (cM[1] ^ fA) ^ fA;
        iArr[(cM[3] ^ fA) ^ fA] = (cM[3] ^ fA) ^ fA;
        iArr[(cM[4] ^ fA) ^ fA] = (cM[4] ^ fA) ^ fA;
        iArr[(cM[5] ^ fA) ^ fA] = (cM[3] ^ fA) ^ fA;
        this.bJ = iArr;
        this.bB = C0007ag.e((cM[1] ^ fA) ^ fA, (cM[5] ^ fA) ^ fA);
    }

    public final void fz() {
        C0011ak.b((cM[6] ^ fA) ^ fA, this.bu, this.bD + ((cM[5] ^ fA) ^ fA) + (C0073cs.ih % ((cM[7] ^ fA) ^ fA) > ((cM[8] ^ fA) ^ fA) ? (cM[3] ^ fA) ^ fA : (cM[1] ^ fA) ^ fA), (cM[3] ^ fA) ^ fA);
    }

    static {
        fA();
        fA = cM[9];
    }

    private static void fA() {
        cM = new int[10];
        cM[0] = -" ".length();
        cM[1] = ((65 ^ 45) ^ (43 ^ 119)) & (((((136 + 145) - 137) + 40) ^ (((51 + 14) - (-51)) + 20)) ^ (-" ".length()));
        cM[2] = 31 ^ 27;
        cM[3] = " ".length();
        cM[4] = "  ".length();
        cM[5] = "   ".length();
        cM[6] = (200 ^ 155) ^ (203 ^ 164);
        cM[7] = 173 ^ 167;
        cM[8] = 42 ^ 47;
        cM[9] = (-16762) & 574941689;
    }

    public final void a(int i, int[] iArr, int i2, int i3) {
        if (i > 0) {
            this.bV = i;
            this.bJ = iArr;
            this.f190do = i2;
            this.dq = i3;
        }
    }
}
