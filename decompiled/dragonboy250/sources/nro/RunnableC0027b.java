package nro;

/* JADX INFO: renamed from: nro.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/b.class */
public class RunnableC0027b implements Runnable {
    public Thread a;
    public static final int b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static volatile boolean f179a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static int[] f180b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static RunnableC0027b f181a;

    /* JADX WARN: Multi-variable type inference failed */
    public boolean a() {
        return (C0073cs.f361a == C0073cs.f351a || C0073cs.f361a == C0073cs.f347a || C0073cs.f361a == C0073cs.f343a || E.d()) ? (f180b[1] ^ b) ^ b : (f180b[0] ^ b) ^ b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b() {
        if (this.a == null || !this.a.isAlive()) {
            f179a = (f180b[0] ^ b) ^ b;
            Thread thread = new Thread(this);
            this.a = thread;
            thread.start();
        }
    }

    private static void c() {
        f180b = new int[7];
        f180b[0] = " ".length();
        f180b[1] = (146 ^ 156) & ((180 ^ 186) ^ (-1));
        f180b[2] = "  ".length();
        f180b[3] = 39 ^ 45;
        f180b[4] = (-10883) & 11262;
        f180b[5] = -" ".length();
        f180b[6] = (-((-91) & 18302)) & (-4181) & 574947319;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() {
        while (f179a) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                if (a()) {
                    C0059ce.m206c().cn = E.au;
                    S.b();
                    C0083f.s();
                    T.bE();
                    C0084g.x();
                    V.bI();
                    U.bF();
                    G.aX();
                    B.ax();
                    C0084g.z();
                    C0095r.ag();
                    C0096s.ah();
                    C0089l.R();
                    C0089l.Q();
                    C0090m.S();
                    C0101x.aq();
                    A.aw();
                    C0090m.T();
                    try {
                        if (H.f35V && !H.e.isEmpty() && System.currentTimeMillis() - E.K >= 180000) {
                            if (H.e.size() > ((f180b[2] ^ b) ^ b)) {
                                C0075cu.m227a().A((String) H.e.elementAt((f180b[3] ^ b) ^ b));
                            }
                            E.K = System.currentTimeMillis();
                        }
                    } catch (Exception e) {
                    }
                    if (C0081d.c && C0081d.h == C0023aw.f175h && C0081d.f != C0023aw.f) {
                        C0014an.a().G(C0081d.f);
                    }
                    if (E.Q && System.currentTimeMillis() - E.J >= 300) {
                        int iB = cE.b(((f180b[4] ^ b) ^ b) == true ? (short) 1 : (short) 0);
                        if (iB != ((f180b[5] ^ b) ^ b)) {
                            X.k(iB);
                            E.J = System.currentTimeMillis();
                        } else {
                            E.Q = (f180b[1] ^ b) ^ b;
                            C0075cu.b.e(Y.b(" Ị\u001aG\u000b\u0004\u0002\u001c\u001d\u0019\u000bG\u0003\u0089R\r\u0085U\u001cẴ\u0001"), (f180b[1] ^ b) ^ b);
                        }
                    }
                    if (C0099v.F) {
                        C0099v.ao();
                    }
                    if (E.f31S && E.i == ((f180b[0] ^ b) ^ b)) {
                        C0102y.as();
                    }
                }
                H.ab();
                W.ab();
            } catch (Exception e2) {
                C0075cu.b.e(new StringBuffer().append(Y.b("$Ả\u0007G)\u0010\u0006\u0000RU")).append(e2.getMessage()).toString(), (f180b[1] ^ b) ^ b);
                e2.printStackTrace();
            }
            long jCurrentTimeMillis2 = 100 - (System.currentTimeMillis() - jCurrentTimeMillis);
            try {
                Thread.sleep(jCurrentTimeMillis2 > 0 ? jCurrentTimeMillis2 : 10L);
            } catch (InterruptedException e3) {
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static RunnableC0027b m101a() {
        if (f181a == null) {
            f181a = new RunnableC0027b();
        }
        return f181a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void d() {
        f179a = (f180b[1] ^ b) ^ b;
    }

    static {
        c();
        b = f180b[6];
    }
}
