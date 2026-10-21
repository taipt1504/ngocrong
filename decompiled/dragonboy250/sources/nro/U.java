package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/U.class */
public class U {
    public static long n;
    public static boolean u;
    private static int[] aj;
    public static int I;
    public static final int bv;
    public static boolean ap;

    public static void bF() {
        try {
            if (!ap || c()) {
                return;
            }
            if (C0059ce.m207d().as >= E.H) {
                hero69.f545a.ho();
                e((aj[2] ^ bv) ^ bv);
            }
        } catch (Exception e) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean c() {
        if (((!u || System.currentTimeMillis() - n < ((long) I)) ? (aj[1] ^ bv) ^ bv : (aj[0] ^ bv) ^ bv) != 0) {
            u = (aj[1] ^ bv) ^ bv;
        }
        return u;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void e(int i) {
        u = (aj[0] ^ bv) ^ bv;
        n = System.currentTimeMillis();
        I = i;
    }

    static {
        bG();
        bv = aj[3];
    }

    private static void bG() {
        aj = new int[4];
        aj[0] = " ".length();
        aj[1] = ((203 ^ 160) ^ (3 ^ 120)) & (((((95 + 127) - 61) + 25) ^ (((82 + 82) - 63) + 69)) ^ (-" ".length()));
        aj[2] = (-10259) & 11258;
        aj[3] = (-((-4225) & 5519)) & (-21042) & 574947263;
    }
}
