package nro;

/* JADX INFO: renamed from: nro.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/s.class */
public class C0096s {
    public static final int T;
    public static int I;
    private static int[] G;
    public static boolean u;
    public static long n;

    static {
        ai();
        T = G[4];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void e(int i) {
        u = (G[0] ^ T) ^ T;
        n = System.currentTimeMillis();
        I = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean c() {
        if (((!u || System.currentTimeMillis() - n < ((long) I)) ? (G[1] ^ T) ^ T : (G[0] ^ T) ^ T) != 0) {
            u = (G[1] ^ T) ^ T;
        }
        return u;
    }

    public static void ah() {
        try {
            if (E.f13p == ((G[0] ^ T) ^ T) || c()) {
                return;
            }
            if ((C0059ce.m207d().aN <= E.aQ || C0059ce.m207d().aF <= E.aH || (C0059ce.m207d().hb * ((G[2] ^ T) ^ T)) / C0059ce.m207d().z <= E.av) && C0059ce.m207d().aN > 0) {
                C0075cu.m227a().hv();
                e((G[3] ^ T) ^ T);
            }
        } catch (Exception e) {
        }
    }

    private static void ai() {
        G = new int[5];
        G[0] = " ".length();
        G[1] = (205 ^ 132) & ((104 ^ 33) ^ (-1));
        G[2] = (100 ^ 10) ^ (51 ^ 57);
        G[3] = (-((-71) & 24135)) & (-11) & 24574;
        G[4] = (-((-193) & 22271)) & (-322) & 574947327;
    }
}
