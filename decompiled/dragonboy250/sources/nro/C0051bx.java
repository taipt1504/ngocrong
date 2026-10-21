package nro;

/* JADX INFO: renamed from: nro.bx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bx.class */
public final class C0051bx {
    public static cS b;
    private static int[] cQ;
    public static final int fC;

    private static void fC() {
        cQ = new int[1];
        cQ[0] = (-((-17794) & 18355)) & (-21829) & 574947317;
    }

    public static void a(cI cIVar) {
        b.put(new Short(cIVar.O), cIVar);
    }

    public static cI a(short s) {
        return (cI) b.get(new Short(s));
    }

    static {
        fC();
        b = new cS(Y.b("\u0001\u0001\u000b\nH\u0011\u0017\u0002\u0018\u0019\u000f\u0013\r"));
        fC = cQ[0];
    }
}
