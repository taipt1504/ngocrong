package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/A.class */
public class A {
    public static long n;
    public static final int aj;
    public static int I;
    public static boolean u;
    public static boolean K;
    private static int[] O;

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean c() {
        if (((!u || System.currentTimeMillis() - n < ((long) I)) ? (O[1] ^ aj) ^ aj : (O[0] ^ aj) ^ aj) != 0) {
            u = (O[1] ^ aj) ^ aj;
        }
        return u;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void e(int i) {
        u = (O[0] ^ aj) ^ aj;
        n = System.currentTimeMillis();
        I = i;
    }

    static {
        av();
        aj = O[5];
    }

    private static void av() {
        O = new int[6];
        O[0] = " ".length();
        O[1] = ((((147 + 144) - 122) + 20) ^ (((35 + 111) - 82) + 122)) & (((((47 + 90) - (-13)) + 30) ^ (((85 + 20) - (-44)) + 30)) ^ (-" ".length()));
        O[2] = -" ".length();
        O[3] = 114 ^ 117;
        O[4] = (-((-21473) & 32759)) & (-4097) & 16382;
        O[5] = (-21010) & 574945937;
    }

    public static void aw() {
        try {
            if (!K || c() || E.d()) {
                return;
            }
            C0016ap c0016apA = C0089l.a((O[3] ^ aj) ^ aj);
            if (E.f24x == 0 && ((C0089l.a(c0016apA) <= 0 || c0016apA.af == 0) && C0089l.m269a(c0016apA))) {
                C0014an.a().C((O[3] ^ aj) ^ aj);
                b(C0059ce.m206c());
                C0014an.a().C(C0059ce.m206c().f258d.a.S);
                c0016apA.af = System.currentTimeMillis();
            } else if (E.f24x == ((O[0] ^ aj) ^ aj) && ((C0059ce.m206c().aN <= (C0059ce.m206c().ar * ((long) E.ar)) / 100 || C0059ce.m206c().aF <= (C0059ce.m206c().aE * ((long) E.ar)) / 100) && C0089l.m269a(c0016apA))) {
                C0014an.a().C((O[3] ^ aj) ^ aj);
                b(C0059ce.m206c());
                C0014an.a().C(C0059ce.m206c().f258d.a.S);
                e((O[4] ^ aj) ^ aj);
            }
        } catch (Exception e) {
        }
    }

    public static void b(C0059ce c0059ce) {
        try {
            cT cTVar = new cT("");
            cTVar.addElement(c0059ce);
            C0014an.a().a(new cT(""), cTVar, (O[2] ^ aj) ^ aj);
        } catch (Exception e) {
        }
    }
}
