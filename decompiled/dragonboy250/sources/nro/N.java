package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/N.class */
public class N {
    public static boolean ad;
    public static boolean ae;
    public static boolean af;
    public static boolean ag;
    public static final int bl;
    private static int[] ac;
    public static boolean ah;
    public static boolean ai;
    public static boolean aj;

    private static void bq() {
        ac = new int[3];
        ac[0] = (13 ^ 31) & ((47 ^ 61) ^ (-1));
        ac[1] = 117 ^ 112;
        ac[2] = (-((-23209) & 24570)) & (-4619) & 574930907;
    }

    static {
        bq();
        ag = E.g(Y.b(":\u0010\u0003\b\u001e\u00001\u0007\t\u0007"));
        ai = E.g(Y.b(":\u0010\u0003\b\u001e\u0000?\u0000\n"));
        af = E.g(Y.b(":\u0010\u0003\b\u001e\u0000;\u001b\r\u0018"));
        ah = E.g(Y.b(";\u0000\u001e\u0002\u001a \u0014\t"));
        aj = E.g(Y.b("*\u001a\u0003\u00059&9$"));
        ad = E.g(Y.b(".\u0000\u001d\u000e\u0007\u000b"));
        ae = E.g(Y.b("<1&4"));
        bl = ac[2];
    }

    public static void br() {
        for (int i = (ac[0] ^ bl) ^ bl; i < C0075cu.ad.size(); i++) {
            C0075cu.ad.removeElementAt(i);
        }
    }

    public static void bs() {
        for (int i = (ac[0] ^ bl) ^ bl; i < C0075cu.f380ae.size(); i++) {
            C0075cu.f380ae.removeElementAt(i);
        }
    }

    public static void bt() {
        for (int i = (ac[0] ^ bl) ^ bl; i < C0075cu.Z.size(); i++) {
            C0059ce c0059ce = (C0059ce) C0075cu.Z.elementAt(i);
            if (c0059ce.al != ((ac[1] ^ bl) ^ bl) && c0059ce.hf != C0059ce.m206c().hf) {
                C0075cu.Z.removeElementAt(i);
            }
        }
    }
}
