package nro;

/* JADX INFO: renamed from: nro.cc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cc.class */
public final class C0057cc {
    public C0059ce k;
    private static int[] dB;
    public int cu;
    public int bD;
    public int cJ;
    public static final int gh;
    public int bC;
    public int di;
    public int bu;
    public int bH;
    public int bB = (dB[0] ^ gh) ^ gh;
    public int bF = (dB[0] ^ gh) ^ gh;
    public boolean bf = (dB[1] ^ gh) ^ gh;
    public boolean bg = (dB[2] ^ gh) ^ gh;
    public boolean bw = (dB[2] ^ gh) ^ gh;

    private static void gk() {
        dB = new int[4];
        dB[0] = -((-28673) & 29671);
        dB[1] = " ".length();
        dB[2] = ((229 ^ 192) ^ " ".length()) & (((9 ^ 101) ^ (63 ^ 119)) ^ (-" ".length()));
        dB[3] = (-21520) & 574946447;
    }

    static {
        gk();
        gh = dB[3];
    }
}
