package nro;

/* JADX INFO: renamed from: nro.bh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bh.class */
public final class C0035bh {
    public int bH;
    public int bB;
    public int bC;
    public int bD;
    public int cu;
    private static int[] cz;
    public int di;
    public boolean bh = (cz[0] ^ fn) ^ fn;
    public static final int fn;
    public int bF;

    private static void fl() {
        cz = new int[2];
        cz[0] = (135 ^ 151) & ((39 ^ 55) ^ (-1));
        cz[1] = (-4209) & 574929136;
    }

    static {
        fl();
        fn = cz[1];
    }

    public final void a(int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        this.bC = i;
        this.bH = i2;
        this.bB = i3;
        this.bF = i4;
        this.bD = i5;
        this.cu = i6;
        this.bh = z;
    }
}
