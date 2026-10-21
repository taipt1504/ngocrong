package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/aR.class */
public final class aR {
    public int bH;
    public int bB;
    public int bF;
    private static int[] bZ;
    public static final int eT;
    public int bC;
    public int bD;

    private static void eK() {
        bZ = new int[2];
        bZ[0] = ((((79 + 25) - 25) + 123) ^ (((109 + 89) - 179) + 126)) & (((((6 + 35) - (-99)) + 81) ^ (((85 + 18) - 51) + 82)) ^ (-" ".length()));
        bZ[1] = (-((-27265) & 32735)) & (-1) & 574930398;
    }

    public aR() {
        this.bC = (bZ[0] ^ eT) ^ eT;
        this.bH = (bZ[0] ^ eT) ^ eT;
    }

    static {
        eK();
        eT = bZ[1];
    }

    public aR(int i, int i2) {
        this.bC = i;
        this.bH = i2;
    }
}
