package nro;

/* JADX INFO: renamed from: nro.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/c.class */
public class C0054c {
    public static boolean b;
    private static int[] c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static final int f191c;
    public static long a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static cT f192a;

    static {
        e();
        f192a = new cT(Y.b("\u001e8\u0001\u0005"));
        f191c = c[10];
    }

    private static void e() {
        c = new int[11];
        c[0] = ((36 ^ 85) ^ (98 ^ 114)) & (((((131 + 218) - 296) + 191) ^ (((9 + 22) - (-89)) + 29)) ^ (-" ".length()));
        c[1] = (-((-1803) & 24523)) & (-1) & 32719;
        c[2] = " ".length();
        c[3] = 190 ^ 176;
        c[4] = 215 ^ 195;
        c[5] = (5 ^ 53) ^ (24 ^ 0);
        c[6] = 171 ^ 153;
        c[7] = -((86 ^ 71) ^ (100 ^ 112));
        c[8] = 53 ^ 48;
        c[9] = "  ".length();
        c[10] = (-17222) & 574942149;
    }

    public static void f() {
        if (C0085h.m || C0075cu.bV || C0059ce.m206c().hw == ((c[3] ^ f191c) ^ f191c) || C0059ce.m206c().aN <= 0 || C0059ce.m206c().f247bV || C0059ce.m206c().cD || C0059ce.m206c().w()) {
            return;
        }
        if (C0059ce.m207d().f272av != ((c[2] ^ f191c) ^ f191c)) {
            C0014an.a().g(((c[2] ^ f191c) ^ f191c) == true ? (byte) 1 : (byte) 0);
        }
        if (E.f26y == 0) {
            if (System.currentTimeMillis() - a >= 1000) {
                if (Math.abs(C0059ce.m206c().gq - C0059ce.m206c().gk) > ((c[4] ^ f191c) ^ f191c)) {
                    C0059ce.m206c().gq += (c[5] ^ f191c) ^ f191c;
                    C0014an.a().dJ();
                    a = System.currentTimeMillis();
                    return;
                }
                C0059ce.m206c().gq -= (c[5] ^ f191c) ^ f191c;
                C0014an.a().dJ();
                a = System.currentTimeMillis();
                return;
            }
            return;
        }
        cO cOVarA = a();
        if (cOVarA == null || cOVarA.f205do <= ((c[6] ^ f191c) ^ f191c) || cOVarA.dq <= ((c[6] ^ f191c) ^ f191c)) {
            return;
        }
        if (E.b == 0) {
            C0059ce.m206c().f232a = new cR(cOVarA.f205do + C0007ag.e((c[7] ^ f191c) ^ f191c, (c[8] ^ f191c) ^ f191c), cOVarA.dq);
        } else if (E.b == ((c[2] ^ f191c) ^ f191c)) {
            E.a(cOVarA.f205do, cOVarA.dq);
        } else if (E.b == ((c[9] ^ f191c) ^ f191c)) {
            Q.c(cOVarA);
        }
    }

    public static cO a() {
        int iA;
        cO cOVar = null;
        int i = (c[1] ^ f191c) ^ f191c;
        for (int i2 = (c[0] ^ f191c) ^ f191c; i2 < C0075cu.f380ae.size(); i2++) {
            cO cOVar2 = (cO) C0075cu.f380ae.elementAt(i2);
            if (cOVar2.jL != 0 && cOVar2.jL != ((c[2] ^ f191c) ^ f191c) && cOVar2.bt > 0 && !cOVar2.dW && !cOVar2.mo45s() && ((E.f23w == 0 || (E.f23w == ((c[2] ^ f191c) ^ f191c) && f192a.contains(new Integer(cOVar2.bi)))) && i > (iA = C0007ag.a(cOVar2.f205do, cOVar2.dq, C0059ce.m206c().gV, C0059ce.m206c().gq)))) {
                i = iA;
                cOVar = cOVar2;
            }
        }
        return cOVar;
    }

    public static void a(cO cOVar) {
        if (f192a.contains(new Integer(cOVar.bi))) {
            f192a.removeElement(new Integer(cOVar.bi));
            C0075cu.b.e(new StringBuffer().append(Y.b("Ÿ\u0096N\u001f\u009b\u0004R\u001e\u001d\u0094\u0007GặE\u0004ẤH\u0001\u001c\u008aH")).append(cOVar.bi).append(Y.b("H\u001e\u0006Ẩ\u0001E\u0016\u000e\u0006\u001dN\u0014\u0089\u0006\u001aO\f\u001cN\u0004\u0000\u0010\u000bẬ\u0006")).toString(), (c[0] ^ f191c) ^ f191c);
        } else {
            f192a.addElement(new Integer(cOVar.bi));
            C0075cu.b.e(new StringBuffer().append(Y.b("Ÿ\u0096N\u0013\u0000\u008f\u001fO\u0019\u0000\u008f\u000eHẺR\u0019ảU\u001a\u0015\u0085E")).append(cOVar.bi).append(Y.b("H\u0003\u008e\bH\u0001\u0013\u0001\u0000U\u001d\u0086\u000b\rR\u000b\u0001U\r\u000f\u001d\u001cằ\u0001")).toString(), (c[0] ^ f191c) ^ f191c);
        }
    }
}
