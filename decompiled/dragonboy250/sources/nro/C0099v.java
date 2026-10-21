package nro;

/* JADX INFO: renamed from: nro.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/v.class */
public class C0099v {
    public static boolean F;
    public static long w;
    public static long x;
    private static int[] J;
    public static final int Z;
    public static long y;

    static {
        an();
        Z = J[0];
    }

    private static void an() {
        J = new int[1];
        J[0] = (-((-20107) & 24539)) & (-1569) & 574930928;
    }

    public static void ao() {
        try {
            x = C0059ce.m206c().aC;
            if (System.currentTimeMillis() - w >= 60000) {
                if (x == y) {
                    C0081d.g();
                } else {
                    y = x;
                }
                w = System.currentTimeMillis();
            }
        } catch (Exception e) {
        }
    }
}
