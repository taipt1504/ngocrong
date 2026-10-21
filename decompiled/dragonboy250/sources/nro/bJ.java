package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bJ.class */
public final class bJ {
    public int bC;
    private static int[] dc;
    public static final int fO;
    public String ag;
    public String R;
    public int bD;
    public int bH;
    public int dm;
    public String N = "";
    public String O = "";
    public int di = (dc[0] ^ fO) ^ fO;
    public int cJ = (dc[1] ^ fO) ^ fO;
    public int dn = (dc[0] ^ fO) ^ fO;

    private static void fR() {
        dc = new int[3];
        dc[0] = (182 ^ 140) & ((179 ^ 137) ^ (-1));
        dc[1] = 175 ^ 157;
        dc[2] = (-((-7361) & 24303)) & (-4353) & 574946222;
    }

    static {
        fR();
        fO = dc[2];
    }
}
