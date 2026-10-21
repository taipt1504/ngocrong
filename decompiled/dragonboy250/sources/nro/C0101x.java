package nro;

import java.util.Vector;

/* JADX INFO: renamed from: nro.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/x.class */
public class C0101x {
    public static final int ab;
    public static long z;
    public static int ac;
    private static int[] L;
    public static boolean G;
    public static Vector d;
    public static int ad;
    public static long A;

    static {
        ar();
        d = new Vector();
        ad = L[3];
        ab = L[6];
    }

    public static void a(C0059ce c0059ce) {
        if (c0059ce == null) {
            return;
        }
        int i = c0059ce.hf;
        int i2 = (L[5] ^ ab) ^ ab;
        for (int i3 = (L[3] ^ ab) ^ ab; i3 < d.size(); i3++) {
            if (((C0059ce) d.elementAt(i3)).hf == i) {
                i2 = i3;
                break;
            }
        }
        if (i2 == ((L[5] ^ ab) ^ ab)) {
            d.addElement(c0059ce);
            C0075cu.b.e(new StringBuffer().append(Y.b("Ÿ\u0096N\u0013\u0000\u008f\u001fO")).append(c0059ce.f304gu).append(Y.b("H\u0003\u008e\bH\u0001\u0013\u0001\u0000U\u001d\u0086\u000b\rRž\u0089\u001b\u0006G\u000b\r\u0007\u0016ẫ\u001bN\nẍ\u0006R\u001b\u0001\u009f\u001b")).toString(), (L[3] ^ ab) ^ ab);
            ad += (L[4] ^ ab) ^ ab;
        } else {
            d.removeElementAt(i2);
            C0075cu.b.e(new StringBuffer().append(Y.b("Ÿ\u0096N\u001f\u009b\u0004R")).append(c0059ce.f304gu).append(Y.b("H\u001e\u0006Ẩ\u0001E\u0016\u000e\u0006\u001dN\u0014\u0089\u0006\u001aOŹ\u0094\u0000\u000fH\u0006\u001a\u001a\u0011Ặ\u0000G\u0005Ẁ\u0011O\u001c\u001c\u0084\u0012")).toString(), (L[3] ^ ab) ^ ab);
            ad -= (L[4] ^ ab) ^ ab;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void aq() {
        if (!G || E.d() || C0059ce.m206c().f258d.a.em == ((L[0] ^ ab) ^ ab) || C0059ce.m206c().f258d.a.S == ((L[1] ^ ab) ^ ab) || C0059ce.m206c().f258d.a.S == ((L[2] ^ ab) ^ ab) || C0059ce.m206c().f258d.bu) {
            return;
        }
        if (ad == 0) {
            C0075cu.b.e(Y.b(",\u0014\u0000\u000fH\u0016\u0093\f\u0000U\r\u000f\u001d\u001cằ\u0001H\u0018ẋ\u0004H\u0011\u001b\u0085\u001dU\u001a\u0015ẹ\u000b\u0015N"), (L[3] ^ ab) ^ ab);
            G = (L[3] ^ ab) ^ ab;
            return;
        }
        if (E.f8o == 0) {
            z = C0089l.a(C0059ce.m206c().f258d);
        } else {
            z = E.L;
        }
        if (ac >= ad) {
            ac = (L[3] ^ ab) ^ ab;
        }
        if (System.currentTimeMillis() - A >= z) {
            A = System.currentTimeMillis();
            C0059ce.m206c().f254m = C0075cu.a(((C0059ce) d.elementAt(ac)).hf);
            ac += (L[4] ^ ab) ^ ab;
            if (ac >= ad) {
                ac = (L[3] ^ ab) ^ ab;
            }
            if (C0059ce.m206c().f254m == null || !C0059ce.m206c().b(C0059ce.m206c().f254m) || Math.abs(C0059ce.m206c().f254m.gV - C0059ce.m206c().gV) >= ((double) C0059ce.m206c().f258d.di) * 1.5d) {
                return;
            }
            C0059ce.m206c().f258d.af = System.currentTimeMillis();
            C0090m.W();
        }
    }

    private static void ar() {
        L = new int[7];
        L[0] = "   ".length();
        L[1] = (104 ^ 113) ^ (155 ^ 136);
        L[2] = 102 ^ 109;
        L[3] = (153 ^ 138) & ((119 ^ 100) ^ (-1));
        L[4] = " ".length();
        L[5] = -" ".length();
        L[6] = (-5454) & 574930381;
    }
}
