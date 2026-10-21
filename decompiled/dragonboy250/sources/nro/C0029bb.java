package nro;

/* JADX INFO: renamed from: nro.bb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bb.class */
public final class C0029bb {
    public static final int fd;
    private static int[] cj;
    public boolean aJ;
    public int bH = (cj[0] ^ fd) ^ fd;
    public boolean bk = (cj[1] ^ fd) ^ fd;

    private static void fb() {
        cj = new int[3];
        cj[0] = -" ".length();
        cj[1] = (145 ^ 141) & ((44 ^ 48) ^ (-1));
        cj[2] = (-60) & 574924987;
    }

    static {
        fb();
        fd = cj[2];
    }
}
