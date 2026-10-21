package nro;

/* JADX INFO: renamed from: nro.as, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/as.class */
public final class C0019as {
    public int bB;
    public int cu;
    public String b;
    private static int[] bm;
    public int ek;
    public byte S;
    public static final int el;
    public String ag;
    public String[] r;
    public int em;
    public C0016ap[] a;

    private static void ee() {
        bm = new int[6];
        bm[0] = "  ".length();
        bm[1] = " ".length();
        bm[2] = (143 ^ 155) & ((29 ^ 9) ^ (-1));
        bm[3] = "   ".length();
        bm[4] = (31 ^ 47) ^ (96 ^ 84);
        bm[5] = (-5147) & 574930074;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean j() {
        return this.em == ((bm[3] ^ el) ^ el) ? (bm[1] ^ el) ^ el : (bm[2] ^ el) ^ el;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean k() {
        return this.em == ((bm[4] ^ el) ^ el) ? (bm[1] ^ el) ^ el : (bm[2] ^ el) ^ el;
    }

    static {
        ee();
        el = bm[5];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean l() {
        return this.em == ((bm[0] ^ el) ^ el) ? (bm[1] ^ el) ^ el : (bm[2] ^ el) ^ el;
    }
}
