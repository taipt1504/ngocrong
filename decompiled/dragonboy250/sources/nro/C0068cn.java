package nro;

/* JADX INFO: renamed from: nro.cn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cn.class */
public final class C0068cn {
    public static cT s;
    public static final int ia;
    private static int[] dU;

    public static void a(aA aAVar, int i, int i2, int i3) {
        for (int i4 = (dU[0] ^ ia) ^ ia; i4 < s.size(); i4++) {
            if (((C0069co) s.elementAt(i4)).cJ == (-i3)) {
                ((C0069co) s.elementAt(i4)).g(aAVar, i, i2);
            }
        }
    }

    public static void I(aA aAVar) {
        for (int i = (dU[0] ^ ia) ^ ia; i < s.size(); i++) {
            if (((C0069co) s.elementAt(i)).cJ == ((dU[4] ^ ia) ^ ia)) {
                ((C0069co) s.elementAt(i)).af(aAVar);
            }
        }
    }

    public static void Z() {
        for (int i = (dU[0] ^ ia) ^ ia; i < s.size(); i++) {
            ((C0069co) s.elementAt(i)).he();
        }
    }

    private static void hd() {
        dU = new int[6];
        dU[0] = (35 ^ 60) & ((223 ^ 192) ^ (-1));
        dU[1] = " ".length();
        dU[2] = "  ".length();
        dU[3] = "   ".length();
        dU[4] = 103 ^ 99;
        dU[5] = (-((-721) & 18428)) & (-4097) & 574946731;
    }

    public static void a(C0069co c0069co) {
        s.addElement(c0069co);
    }

    public static void l(int i) {
        if (b(i) != null) {
            s.removeElement(b(i));
        }
    }

    static {
        hd();
        s = new cT(Y.b("\u001e0\b\u0001"));
        ia = dU[5];
    }

    public static C0069co b(int i) {
        for (int i2 = (dU[0] ^ ia) ^ ia; i2 < s.size(); i2++) {
            C0069co c0069co = (C0069co) s.elementAt(i2);
            if (c0069co.bC == i) {
                return c0069co;
            }
        }
        return null;
    }

    public static void C(aA aAVar) {
        for (int i = (dU[0] ^ ia) ^ ia; i < s.size(); i++) {
            if (((C0069co) s.elementAt(i)).cJ == ((dU[1] ^ ia) ^ ia)) {
                ((C0069co) s.elementAt(i)).af(aAVar);
            }
        }
    }

    public static void A(aA aAVar) {
        for (int i = (dU[0] ^ ia) ^ ia; i < s.size(); i++) {
            if (((C0069co) s.elementAt(i)).cJ == ((dU[2] ^ ia) ^ ia)) {
                ((C0069co) s.elementAt(i)).af(aAVar);
            }
        }
    }

    public static void n(aA aAVar) {
        for (int i = (dU[0] ^ ia) ^ ia; i < s.size(); i++) {
            if (((C0069co) s.elementAt(i)).cJ == ((dU[3] ^ ia) ^ ia)) {
                ((C0069co) s.elementAt(i)).af(aAVar);
            }
        }
    }
}
