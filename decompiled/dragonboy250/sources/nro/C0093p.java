package nro;

/* JADX INFO: renamed from: nro.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/p.class */
public class C0093p {
    public static long u;
    public static int O;
    public static boolean D;
    public static int P;

    /* JADX INFO: renamed from: D, reason: collision with other field name */
    private static int[] f550D;
    public static final int Q;

    /* JADX WARN: Multi-variable type inference failed */
    public static void f(int i) {
        if (D && i == O) {
            D = (f550D[0] ^ Q) ^ Q;
            C0075cu.b.e(Y.b("Ÿ\u0096N\u000fẏ\u001cR\u000e\u001d\u0001\u0001G\u001e\u0085\u001dO\u0003\u001d\u001b"), (f550D[0] ^ Q) ^ Q);
            return;
        }
        P = C0023aw.f175h;
        O = i;
        D = (f550D[1] ^ Q) ^ Q;
        u = System.currentTimeMillis();
        C0075cu.b.e(new StringBuffer().append(Y.b("Ÿ\u0014\u0000\u0000H\u0004\u0007\u001b\u0007U\u0018\u0087\u0007E\u0019\u0007\u001dON")).append(O).toString(), (f550D[0] ^ Q) ^ Q);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ab() {
        if (!D || E.d()) {
            return;
        }
        if (System.currentTimeMillis() - u > 15000) {
            D = (f550D[0] ^ Q) ^ Q;
            C0075cu.b.e(Y.b(" Ị\u001aG\u001c\rắ\u0006H\u0012\u0007\u0006\u0006E\u0013\u001a\u001c\u001aN\u0011\u0088\nR\u0004\u0000\u0000"), (f550D[0] ^ Q) ^ Q);
        } else if (C0023aw.f175h != P || C0023aw.f == O) {
            C0075cu.b.e(new StringBuffer().append(Y.b("Ÿ\u0096N\u0011\u0088\nR\u0004\u0000\u0000TG")).append(O).toString(), (f550D[0] ^ Q) ^ Q);
            D = (f550D[0] ^ Q) ^ Q;
        } else if (C0073cs.ih % ((f550D[2] ^ Q) ^ Q) == 0) {
            C0014an.a().G(O);
        }
    }

    private static void ad() {
        f550D = new int[4];
        f550D[0] = (109 ^ 76) & ((166 ^ 135) ^ (-1));
        f550D[1] = " ".length();
        f550D[2] = 176 ^ 164;
        f550D[3] = (-((-12593) & 14141)) & (-20852) & 574947327;
    }

    static {
        ad();
        Q = f550D[3];
    }
}
