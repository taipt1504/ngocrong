package nro;

/* JADX INFO: renamed from: nro.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/o.class */
public class RunnableC0092o implements Runnable {
    public static boolean z;
    public static boolean A;
    public static int M;
    public static long s;
    public static boolean B;
    private static int[] C;
    public static long t;
    public static final int N;

    /* JADX INFO: renamed from: C, reason: collision with other field name */
    public static boolean f549C;

    static {
        ac();
        M = C[0];
        N = C[10];
    }

    public static int b() {
        cJ cJVarB = cJ.b((C[3] ^ N) ^ N);
        return cJVarB != null ? cJVarB.bB : (C[2] ^ N) ^ N;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() {
        try {
            if (C0023aw.f175h == ((C[6] ^ N) ^ N)) {
                for (int i = (C[0] ^ N) ^ N; i < C0075cu.ab.size(); i++) {
                    cW cWVar = (cW) C0075cu.ab.elementAt(i);
                    if (cWVar.f210a.bC == ((C[9] ^ N) ^ N)) {
                        if (Math.abs(C0059ce.m206c().gV - cWVar.gV) <= ((C[4] ^ N) ^ N)) {
                            break;
                        }
                        E.a(cWVar.gV, C0059ce.m206c().gq);
                        Thread.sleep(500L);
                        break;
                    }
                }
                C0014an.a().F((C[9] ^ N) ^ N);
                C0014an.a().a(((C[9] ^ N) ^ N) == true ? (short) 1 : (short) 0, ((C[0] ^ N) ^ N) == true ? (byte) 1 : (byte) 0);
                Thread.sleep(1000L);
                int iMin = Math.min(C0059ce.m206c().E(), E.ax);
                if (iMin > 0) {
                    for (int i2 = (C[0] ^ N) ^ N; i2 < iMin; i2++) {
                        C0014an c0014anA = C0014an.a();
                        int i3 = (C[1] ^ N) ^ N;
                        c0014anA.a(i3 == true ? (byte) 1 : (byte) 0, (C[5] ^ N) ^ N, (C[0] ^ N) ^ N);
                        Thread.sleep(300L);
                    }
                    Thread.sleep(1000L);
                    C0075cu.b.e(new StringBuffer().append(Y.b("Ÿ\u0096N\n\u001d\u0004R")).append(iMin).append(Y.b("H!*+<D")).toString(), (C[0] ^ N) ^ N);
                    M = (C[1] ^ N) ^ N;
                    cM.hZ();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            z = (C[(char) 0] ^ N) ^ N;
            s = System.currentTimeMillis();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void aa() {
        if (z || System.currentTimeMillis() - t < 2000) {
            return;
        }
        t = System.currentTimeMillis();
        z = (C[1] ^ N) ^ N;
        new Thread(new RunnableC0092o()).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ab() {
        int iB;
        int iB2 = b();
        int i = iB2 != ((C[2] ^ N) ^ N) ? (C[1] ^ N) ^ N : (C[0] ^ N) ^ N;
        if (B && C0075cu.cU) {
            C0075cu.cU = (C[0] ^ N) ^ N;
        }
        if (C0103z.af == ((C[2] ^ N) ^ N) || C0023aw.f175h == C0103z.af || B) {
            if (C0023aw.f175h == C0103z.af && !B && i != 0 && !C0075cu.cU) {
                C0075cu.cU = (C[1] ^ N) ^ N;
            }
        } else if (C0075cu.cU) {
            C0075cu.cU = (C[0] ^ N) ^ N;
        }
        if (i == 0 && !B && C0023aw.f175h == C0103z.af) {
            if (C0073cs.ih % ((C[4] ^ N) ^ N) != 0 || (iB = cE.b(((C[5] ^ N) ^ N) == true ? (short) 1 : (short) 0)) == ((C[2] ^ N) ^ N)) {
                return;
            }
            X.k(iB);
            return;
        }
        if (!B && iB2 <= E.aE && C0059ce.m206c().E() > 0) {
            B = (C[1] ^ N) ^ N;
            f549C = (C[0] ^ N) ^ N;
            M = (C[0] ^ N) ^ N;
            C0075cu.m227a().iT = (C[0] ^ N) ^ N;
            C0075cu.cU = (C[0] ^ N) ^ N;
            if (C0103z.af == ((C[2] ^ N) ^ N)) {
                C0103z.af = C0023aw.f175h;
                C0103z.ah = C0023aw.f;
            }
            C0082e.c((C[6] ^ N) ^ N);
        }
        if (B && C0023aw.f175h == ((C[6] ^ N) ^ N)) {
            if (C0075cu.cU) {
                C0075cu.cU = (C[0] ^ N) ^ N;
            }
            if (System.currentTimeMillis() - s < 5000 || z) {
                return;
            }
            if (M == 0) {
                if (iB2 <= E.aE) {
                    aa();
                    return;
                }
                B = (C[0] ^ N) ^ N;
                f549C = (C[1] ^ N) ^ N;
                C0075cu.b.e(new StringBuffer().append(Y.b("<1\"3HŴẕUH")).append(iB2).append(Y.b("H\u0005\u0006\u009d\u001c")).toString(), (C[0] ^ N) ^ N);
                return;
            }
            int iB3 = cE.b(((C[5] ^ N) ^ N) == true ? (short) 1 : (short) 0);
            if (iB3 == ((C[2] ^ N) ^ N)) {
                M = (C[0] ^ N) ^ N;
                return;
            }
            if (M == ((C[1] ^ N) ^ N)) {
                if (i == 0) {
                    M = (C[7] ^ N) ^ N;
                    return;
                }
                X.k(iB3);
                s = System.currentTimeMillis();
                M = (C[7] ^ N) ^ N;
                C0075cu.b.e(Y.b("*ǅẵ\u0004HTHO<Ớ\u001aG\u0000\fẵ\u001aHẜ\u0000\u0000FK\\"), (C[0] ^ N) ^ N);
                return;
            }
            if (M != ((C[7] ^ N) ^ N)) {
                if (M == ((C[8] ^ N) ^ N)) {
                    M = (C[0] ^ N) ^ N;
                    s = System.currentTimeMillis();
                    C0075cu.b.e(Y.b("*ǅẵ\u0004HVHOŸ\u0014\u0000\u0000H\u000e\u001bẬ\u0005U\u001a\u0015\tE\u0019Ố\u001cU\u001f\u0012ịK\\A"), (C[0] ^ N) ^ N);
                    return;
                }
                return;
            }
            if (i != 0) {
                M = (C[8] ^ N) ^ N;
                return;
            }
            X.k(iB3);
            s = System.currentTimeMillis();
            M = (C[8] ^ N) ^ N;
            C0075cu.b.e(Y.b("*ǅẵ\u0004HWHO*Ộ\u001aG\u0004Ễ\u001bO\u0000\u001cẩ\u0012HẌ\u001c\bF[@"), (C[0] ^ N) ^ N);
        }
    }

    private static void ac() {
        C = new int[11];
        C[0] = (41 ^ 49) & ((2 ^ 26) ^ (-1));
        C[1] = " ".length();
        C[2] = -" ".length();
        C[3] = (-(23 ^ 18)) & (-26193) & 30583;
        C[4] = (((50 + 39) - 63) + 156) ^ (((110 + 80) - 139) + 81);
        C[5] = (-25971) & 26491;
        C[6] = "  ".length() ^ (106 ^ 109);
        C[7] = "  ".length();
        C[8] = "   ".length();
        C[9] = (((116 + 100) - 203) + 149) ^ (((67 + 66) - 80) + 80);
        C[10] = (-((-2293) & 23542)) & (-125) & 574946301;
    }

    public static int a(cE cEVar) {
        for (int i = (C[0] ^ N) ^ N; i < cEVar.b.length; i++) {
            if (cEVar.b[i].a.hS == ((C[1] ^ N) ^ N)) {
                return cEVar.b[i].bC;
            }
        }
        return (C[2] ^ N) ^ N;
    }
}
