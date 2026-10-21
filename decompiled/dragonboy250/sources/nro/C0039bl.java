package nro;

/* JADX INFO: renamed from: nro.bl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bl.class */
public final class C0039bl {
    public String O;
    private static int[] cD;
    public int cu;
    public int bH;
    public int bC;
    public String S;
    public static final int fr;
    public short i;

    static {
        fq();
        fr = cD[0];
    }

    public C0039bl(byte b, short s, short s2, String str, String str2, byte b2, byte b3) {
        this.bH = s;
        this.i = s2;
        this.bC = b;
        this.O = str;
        this.S = str2;
        this.cu = b2;
    }

    private static void fq() {
        cD = new int[1];
        cD[0] = (-17484) & 574942411;
    }
}
