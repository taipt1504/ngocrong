package nro;

/* JADX INFO: renamed from: nro.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/m.class */
public class C0090m {
    private static int[] A;
    public static final int K;
    public static long q;
    public static long[] a;
    public static boolean w;
    public static boolean x;

    public static void S() {
        try {
            if (!x || C0059ce.aU || E.d() || C0059ce.m206c().f258d.a.em == ((A[0] ^ K) ^ K) || C0059ce.m206c().f258d.a.S == ((A[1] ^ K) ^ K) || C0059ce.m206c().f258d.a.S == ((A[2] ^ K) ^ K) || C0059ce.m206c().f258d.bu) {
                return;
            }
            int iA = a();
            if (iA >= 0 && iA < a.length && System.currentTimeMillis() - a[iA] > a(C0059ce.m206c().f258d)) {
                if (C0075cu.a(C0059ce.m206c().f242e) && C0007ag.j(C0059ce.m206c().f242e.f205do - C0059ce.m206c().gV) < ((double) C0059ce.m206c().f258d.di) * 1.5d) {
                    C0059ce.m206c().f258d.af = System.currentTimeMillis();
                    V();
                    a[iA] = System.currentTimeMillis();
                    return;
                }
                if (C0059ce.m206c().f254m != null && C0059ce.m206c().b(C0059ce.m206c().f254m) && C0007ag.j(C0059ce.m206c().f254m.gV - C0059ce.m206c().gV) < ((double) C0059ce.m206c().f258d.di) * 1.5d) {
                    C0059ce.m206c().f258d.af = System.currentTimeMillis();
                    W();
                    a[iA] = System.currentTimeMillis();
                }
            }
        } catch (Exception e) {
        }
    }

    static {
        U();
        a = new long[A[1]];
        K = A[13];
    }

    public static int a() {
        C0016ap[] c0016apArr = C0073cs.cS ? C0075cu.c : C0075cu.f382d;
        if (c0016apArr == null || c0016apArr.length == 0) {
            return (A[5] ^ K) ^ K;
        }
        for (int i = (A[6] ^ K) ^ K; i < c0016apArr.length; i++) {
            if (c0016apArr[i] != null && c0016apArr[i] == C0059ce.m206c().f258d) {
                return i;
            }
        }
        return (A[5] ^ K) ^ K;
    }

    public static void T() {
        try {
            if (!w || E.d()) {
                return;
            }
            C0059ce c0059ceM206c = C0059ce.m206c();
            cT cTVar = C0075cu.Z;
            if (cTVar == null || cTVar.isEmpty()) {
                return;
            }
            C0059ce c0059ce = null;
            double d = Double.MAX_VALUE;
            for (int i = (A[6] ^ K) ^ K; i < cTVar.size(); i++) {
                C0059ce c0059ce2 = (C0059ce) cTVar.elementAt(i);
                if (c0059ce2 != null && c0059ce2.f304gu != null && C0094q.a(c0059ce2) && c0059ce2.aN > 0 && c0059ceM206c.b(c0059ce2)) {
                    int i2 = (A[6] ^ K) ^ K;
                    if (E.n == 0) {
                        i2 = (A[4] ^ K) ^ K;
                    } else if (C0094q.a(c0059ce2.f304gu) && c0059ce2.aN <= E.aL) {
                        i2 = (A[4] ^ K) ^ K;
                    }
                    if (i2 != 0) {
                        double d2 = ((double) c0059ceM206c.gV) - ((double) c0059ce2.gV);
                        double d3 = ((double) c0059ceM206c.gq) - ((double) c0059ce2.gq);
                        double dSqrt = Math.sqrt((d2 * d2) + (d3 * d3));
                        if (dSqrt < d) {
                            d = dSqrt;
                            c0059ce = c0059ce2;
                        }
                    }
                }
            }
            if (c0059ce != null) {
                I.bd();
                c0059ceM206c.f254m = c0059ce;
                int iAbs = Math.abs(c0059ceM206c.gV - c0059ce.gV);
                int iAbs2 = Math.abs(c0059ceM206c.gq - c0059ce.gq);
                if (iAbs > ((A[12] ^ K) ^ K) || iAbs2 > ((A[12] ^ K) ^ K)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - q >= 500) {
                        q = jCurrentTimeMillis;
                        E.a(c0059ce.gV, c0059ce.gq);
                    }
                } else {
                    X();
                }
            }
        } catch (Exception e) {
            C0075cu.b.e(new StringBuffer().append(Y.b("$Ả\u0007]H")).append(e.getMessage()).toString(), (A[6] ^ K) ^ K);
        }
    }

    public static long a(C0016ap c0016ap) {
        if (c0016ap.a.S == ((A[7] ^ K) ^ K) || c0016ap.a.S == ((A[8] ^ K) ^ K) || c0016ap.a.S == ((A[9] ^ K) ^ K) || c0016ap.a.S == ((A[10] ^ K) ^ K) || c0016ap.a.S == ((A[11] ^ K) ^ K)) {
            return ((long) c0016ap.eh) + 500;
        }
        long j = (long) (((double) c0016ap.eh) * 1.2d);
        if (j < 406) {
            return 406L;
        }
        return j;
    }

    private static void U() {
        A = new int[14];
        A[0] = "   ".length();
        A[1] = 24 ^ 18;
        A[2] = 138 ^ 129;
        A[3] = "  ".length();
        A[4] = " ".length();
        A[5] = -" ".length();
        A[6] = ((((35 + 148) - 71) + 74) ^ (((11 + 83) - 41) + 101)) & (((219 ^ 129) ^ (54 ^ 76)) ^ (-" ".length()));
        A[7] = 186 ^ 167;
        A[8] = 26 ^ 12;
        A[9] = (28 ^ 61) ^ (189 ^ 155);
        A[10] = 127 ^ 109;
        A[11] = 171 ^ 188;
        A[12] = (((46 + 34) - 46) + 96) ^ (((125 + 45) - 81) + 81);
        A[13] = (-((-6157) & 24414)) & (-3) & 574943187;
    }

    public static void V() {
        try {
            cT cTVar = new cT(Y.b("\u001e8\u0001\u0005"));
            cTVar.addElement(C0059ce.m206c().f242e);
            C0014an.a().a(cTVar, new cT(""), (A[4] ^ K) ^ K);
        } catch (Exception e) {
        }
    }

    public static void W() {
        try {
            cT cTVar = new cT(Y.b("\u001e6\u0006\u0006\u001a"));
            cTVar.addElement(C0059ce.m206c().f254m);
            C0014an.a().a(new cT(""), cTVar, (A[3] ^ K) ^ K);
        } catch (Exception e) {
        }
    }

    public static void X() {
        int iA;
        if (C0059ce.aU || C0059ce.m206c().f258d.a.em == ((A[0] ^ K) ^ K) || C0059ce.m206c().f258d.a.S == ((A[1] ^ K) ^ K) || C0059ce.m206c().f258d.a.S == ((A[2] ^ K) ^ K) || C0059ce.m206c().f258d.bu || (iA = a()) < 0 || iA >= a.length || System.currentTimeMillis() - a[iA] <= a(C0059ce.m206c().f258d) || C0059ce.m206c().f254m == null || !C0059ce.m206c().b(C0059ce.m206c().f254m) || C0007ag.j(C0059ce.m206c().f254m.gV - C0059ce.m206c().gV) >= ((double) C0059ce.m206c().f258d.di) * 1.5d) {
            return;
        }
        C0059ce.m206c().f258d.af = System.currentTimeMillis();
        W();
        a[iA] = System.currentTimeMillis();
    }
}
