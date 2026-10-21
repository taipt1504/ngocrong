package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cG.class */
public final class cG {
    public cH a;
    public int bC;
    private static int[] fh;
    public static final int jA;
    public byte M;

    public final String e() {
        return cV.a(this.a.b, Y.b("K"), String.valueOf(this.bC));
    }

    private static void hN() {
        fh = new int[6];
        fh[0] = (88 ^ 121) ^ (0 ^ 55);
        fh[1] = 97 ^ 103;
        fh[2] = (-21508) & 22507;
        fh[3] = (((13 + 40) - (-77)) + 20) ^ (((42 + 59) - 27) + 55);
        fh[4] = (96 ^ 102) ^ " ".length();
        fh[5] = (-((-2049) & 19263)) & (-2) & 574942143;
    }

    public cG(int i, int i2) {
        if (i == ((fh[0] ^ jA) ^ jA)) {
            i = (fh[1] ^ jA) ^ jA;
            i2 *= (fh[2] ^ jA) ^ jA;
        }
        if (i == ((fh[3] ^ jA) ^ jA)) {
            i = (fh[4] ^ jA) ^ jA;
            i2 *= (fh[2] ^ jA) ^ jA;
        }
        this.bC = i2;
        this.a = C0075cu.m227a().f411a[i];
    }

    static {
        hN();
        jA = fh[5];
    }

    public cG() {
    }
}
