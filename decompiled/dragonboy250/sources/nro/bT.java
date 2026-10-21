package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bT.class */
public final class bT {
    private static int[] dm;
    public static cS b;
    public static final int fY;

    static {
        gb();
        b = new cS(Y.b(">&%.$)"));
        fY = dm[0];
    }

    public static void c(C0016ap c0016ap) {
        b.put(new Short(c0016ap.h), c0016ap);
    }

    public static C0016ap a(short s) {
        return (C0016ap) b.get(new Short(s));
    }

    private static void gb() {
        dm = new int[1];
        dm[0] = (-21035) & 574945962;
    }
}
