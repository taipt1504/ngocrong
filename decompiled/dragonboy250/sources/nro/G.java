package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/G.class */
public class G {
    public static int I;
    public static long n;
    public static final int aY;
    public static boolean T;
    public static boolean u;
    private static int[] U;

    public static void aX() {
        try {
            if (!T || c()) {
                return;
            }
            C0059ce c0059ceA = a();
            if (c0059ceA != null) {
                int i = C0023aw.f - ((U[0] ^ aY) ^ aY);
                int i2 = i;
                if (i < 0) {
                    i2 = C0023aw.f + ((U[2] ^ aY) ^ aY);
                }
                C0075cu.b.e(new StringBuffer().append(Y.b("+\u001d\u001b\u001eẫ\u000bR\u001c\t\u001b\tG\u0003\r\u0007O")).append(i2).append(Y.b("HŤậG\u001c\u0017\u0093\u0001\u0000U")).append(c0059ceA.f304gu).toString(), (U[1] ^ aY) ^ aY);
                C0014an.a().G(i2);
            }
            e((U[3] ^ aY) ^ aY);
        } catch (Exception e) {
        }
    }

    private static void aY() {
        U = new int[5];
        U[0] = " ".length();
        U[1] = (37 ^ 51) & ((97 ^ 119) ^ (-1));
        U[2] = (93 ^ 99) ^ (51 ^ 8);
        U[3] = (-16407) & 17406;
        U[4] = (-((-2625) & 24441)) & (-69) & 574946812;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void e(int i) {
        u = (U[0] ^ aY) ^ aY;
        n = System.currentTimeMillis();
        I = i;
    }

    public static C0059ce a() {
        for (int i = (U[1] ^ aY) ^ aY; i < C0075cu.Z.size(); i++) {
            C0059ce c0059ce = (C0059ce) C0075cu.Z.elementAt(i);
            if (c0059ce != null && C0094q.a(c0059ce) && C0059ce.m206c().b(c0059ce)) {
                return c0059ce;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean c() {
        if (((!u || System.currentTimeMillis() - n < ((long) I)) ? (U[1] ^ aY) ^ aY : (U[0] ^ aY) ^ aY) != 0) {
            u = (U[1] ^ aY) ^ aY;
        }
        return u;
    }

    static {
        aY();
        aY = U[4];
    }
}
