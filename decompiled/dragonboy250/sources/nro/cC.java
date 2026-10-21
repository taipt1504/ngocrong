package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cC.class */
public class cC {
    public boolean bt;
    private static int[] fb;
    public static final int jt;
    public boolean bs;
    public C0059ce h;
    public int di;
    public int cu;
    public int bH;
    public long X;
    public long am;
    public String Q;

    public cC(String str) {
        this.bH = (fb[0] ^ jt) ^ jt;
        this.Q = str;
        this.bH = (fb[1] ^ jt) ^ jt;
    }

    static {
        hG();
        jt = fb[2];
    }

    private static void hG() {
        fb = new int[3];
        fb[0] = (50 ^ 73) ^ (148 ^ 169);
        fb[1] = 132 ^ 144;
        fb[2] = (-1149) & 574926076;
    }

    public cC() {
    }
}
