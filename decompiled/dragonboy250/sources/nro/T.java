package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/T.class */
public class T {
    private static int[] ai;
    public static long n;
    public static boolean u;
    public static int I;
    public static boolean ao;
    public static final int bt;
    public static int bu;

    /* JADX WARN: Multi-variable type inference failed */
    public static void e(int i) {
        u = (ai[0] ^ bt) ^ bt;
        n = System.currentTimeMillis();
        I = i;
    }

    private static void bD() {
        ai = new int[4];
        ai[0] = " ".length();
        ai[1] = ((((72 + 2) - (-29)) + 24) ^ (31 ^ 43)) & (((21 ^ 50) ^ (126 ^ 18)) ^ (-" ".length()));
        ai[2] = 128 ^ 133;
        ai[3] = (-((-17241) & 22392)) & (-16481) & 574946559;
    }

    static {
        bD();
        bu = ai[1];
        bt = ai[3];
    }

    public static void bE() {
        try {
            String[] strArrB = cV.b(E.r, Y.b("S"));
            if (!ao || c()) {
                return;
            }
            if (E.g == 0) {
                C0014an.a().n(strArrB[bu]);
            }
            if (E.g == ((ai[0] ^ bt) ^ bt) && C0059ce.m206c().E() >= ((ai[2] ^ bt) ^ bt)) {
                C0014an.a().n(strArrB[bu]);
            }
            bu += (ai[0] ^ bt) ^ bt;
            if (bu == strArrB.length) {
                bu = (ai[1] ^ bt) ^ bt;
            }
            e(E.aC);
        } catch (Exception e) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean c() {
        if (((!u || System.currentTimeMillis() - n < ((long) I)) ? (ai[1] ^ bt) ^ bt : (ai[0] ^ bt) ^ bt) != 0) {
            u = (ai[1] ^ bt) ^ bt;
        }
        return u;
    }
}
