package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bF.class */
public final class bF {
    private static int[] cY;
    public int bC;
    public int dm;
    public int dn;
    public short h;
    public int bV;
    public short o;
    public String R;
    public int bu;
    public static final int fK;
    public byte ae;
    public String dz;

    /* JADX INFO: renamed from: ae, reason: collision with other field name */
    public String f182ae;
    public short i = ((cY[0] ^ fK) ^ fK) == true ? 1 : 0;
    public short n;

    private static void fM() {
        cY = new int[4];
        cY[0] = -" ".length();
        cY[1] = " ".length();
        cY[2] = "  ".length();
        cY[3] = (-((-8225) & 30510)) & (-49) & 574947261;
    }

    static {
        fM();
        fK = cY[3];
    }

    public static String c(int i) {
        if (i == 0) {
            return aM.fp;
        }
        if (i == ((cY[1] ^ fK) ^ fK)) {
            return aM.aR;
        }
        return i == ((cY[2] ^ fK) ^ fK) ? aM.be : "";
    }
}
