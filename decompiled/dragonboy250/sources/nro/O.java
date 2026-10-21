package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/O.class */
public class O implements Runnable {
    public static boolean ak;
    public static boolean al;
    public static long V;
    private static int[] ad;
    public static long e;
    public static boolean a;
    public static boolean am;
    public static final int bm;

    private static void bu() {
        ad = new int[5];
        ad[0] = " ".length();
        ad[1] = ((39 ^ 87) ^ (62 ^ 86)) & (((55 ^ 120) ^ (50 ^ 101)) ^ (-" ".length()));
        ad[2] = 178 ^ 181;
        ad[3] = (249 ^ 185) ^ (12 ^ 84);
        ad[4] = (-((-12361) & 30075)) & (-581) & 574943222;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() {
        try {
            for (int length = C0059ce.m206c().f233a.length - ((ad[0] ^ bm) ^ bm); length >= 0; length--) {
                cE cEVar = C0059ce.m206c().f233a[length];
                if (cEVar != null && !cE.m162b(cEVar) && !cE.m161a(cEVar) && cE.j(String.valueOf((int) cEVar.a.O))) {
                    C0014an.a().a(((ad[1] ^ bm) ^ bm) == true ? (byte) 1 : (byte) 0, ((ad[0] ^ bm) ^ bm) == true ? (byte) 1 : (byte) 0, (short) length);
                    C0014an.a().a(((ad[0] ^ bm) ^ bm) == true ? (byte) 1 : (byte) 0, ((ad[0] ^ bm) ^ bm) == true ? (byte) 1 : (byte) 0, (short) length);
                    Thread.sleep(250L);
                }
                Thread.sleep(500L);
            }
            ak = (ad[0] ^ bm) ^ bm;
            a = (ad[1] ^ bm) ^ bm;
        } catch (Exception e2) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void bv() {
        if ((!al && E.l == 0 && C0075cu.r()) || (E.l == ((ad[0] ^ bm) ^ bm) && cE.K() == E.aR)) {
            al = (ad[0] ^ bm) ^ bm;
            ak = (ad[1] ^ bm) ^ bm;
            C0082e.c(C0059ce.m206c().ht * ((ad[2] ^ bm) ^ bm));
        }
        if (al && !ak && C0023aw.f175h == C0059ce.m206c().ht * ((ad[2] ^ bm) ^ bm)) {
            for (int i = (ad[1] ^ bm) ^ bm; i < C0075cu.ab.size(); i++) {
                cW cWVar = (cW) C0075cu.ab.elementAt(i);
                if (Math.abs(C0059ce.m206c().gV - cWVar.gV) > ((ad[3] ^ bm) ^ bm) && cWVar.f210a.bC == C0059ce.m206c().ht + ((ad[2] ^ bm) ^ bm)) {
                    E.a(cWVar.gV, C0059ce.m206c().gq);
                    V = System.currentTimeMillis();
                    break;
                }
            }
        }
        if (V == 0 || System.currentTimeMillis() - V < 2000) {
            return;
        }
        V = 0L;
        if (a) {
            return;
        }
        a = (ad[0] ^ bm) ^ bm;
        new Thread(new O()).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    static {
        bu();
        a = ad[1];
        bm = ad[4];
    }
}
