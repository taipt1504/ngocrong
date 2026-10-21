package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cI.class */
public final class cI {
    public String S;
    public short e;
    public int bu;
    public byte ag;
    public static final int jC;
    private static int[] fj;
    public byte aJ;
    public short N;
    public short O;
    public boolean bh;
    public String b;

    static {
        hP();
        jC = fj[0];
    }

    public cI(short s, byte b, byte b2, String str, String str2, byte b3, int i, short s2, short s3, boolean z) {
        this.O = s;
        this.aJ = b;
        this.ag = b2;
        this.b = str;
        this.b = C0007ag.c(this.b);
        this.S = str2;
        this.S = C0007ag.c(this.S);
        this.bu = i;
        this.N = s2;
        this.e = s3;
        this.bh = z;
    }

    private static void hP() {
        fj = new int[1];
        fj[0] = (-531) & 574925458;
    }
}
