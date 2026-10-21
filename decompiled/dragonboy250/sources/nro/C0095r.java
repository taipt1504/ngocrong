package nro;

/* JADX INFO: renamed from: nro.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/r.class */
public class C0095r {
    public static int I;
    public static long n;
    public static boolean u;
    public static final int S;
    private static int[] F;

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean c() {
        if (((!u || System.currentTimeMillis() - n < ((long) I)) ? (F[1] ^ S) ^ S : (F[0] ^ S) ^ S) != 0) {
            u = (F[1] ^ S) ^ S;
        }
        return u;
    }

    static {
        af();
        S = F[4];
    }

    private static void af() {
        F = new int[5];
        F[0] = " ".length();
        F[1] = ((155 ^ 162) ^ (91 ^ 126)) & (((235 ^ 175) ^ (122 ^ 34)) ^ (-" ".length()));
        F[2] = (-24579) & 25078;
        F[3] = "  ".length();
        F[4] = (-((-28697) & 30074)) & (-20999) & 574947303;
    }

    public static void ag() {
        try {
            if (E.f32A == 0 || c()) {
                return;
            }
            if (E.f32A == ((F[0] ^ S) ^ S) && ((C0059ce.m206c().aN <= E.aS || C0059ce.m206c().aF <= E.aB) && C0059ce.m206c().aN > 0)) {
                C0075cu.m227a().hv();
                e((F[2] ^ S) ^ S);
            }
            if (E.f32A == ((F[3] ^ S) ^ S)) {
                C0075cu.m227a().hv();
                e(E.aq);
            }
        } catch (Exception e) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void e(int i) {
        u = (F[0] ^ S) ^ S;
        n = System.currentTimeMillis();
        I = i;
    }
}
