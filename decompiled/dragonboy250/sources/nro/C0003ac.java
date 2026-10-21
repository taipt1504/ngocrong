package nro;

/* JADX INFO: renamed from: nro.ac, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/ac.class */
public final class C0003ac {
    public bY[] a;
    private static int[] aO;
    public static final int dk;

    static {
        dk();
        dk = aO[5];
    }

    public C0003ac(int i) {
        if (i == 0) {
            this.a = new bY[(aO[0] ^ dk) ^ dk];
        }
        if (i == ((aO[1] ^ dk) ^ dk)) {
            this.a = new bY[(aO[2] ^ dk) ^ dk];
        }
        if (i == ((aO[3] ^ dk) ^ dk)) {
            this.a = new bY[(aO[4] ^ dk) ^ dk];
        }
        if (i == ((aO[0] ^ dk) ^ dk)) {
            this.a = new bY[(aO[3] ^ dk) ^ dk];
        }
    }

    private static void dk() {
        aO = new int[6];
        aO[0] = "   ".length();
        aO[1] = " ".length();
        aO[2] = 147 ^ 130;
        aO[3] = "  ".length();
        aO[4] = (51 ^ 21) ^ (102 ^ 78);
        aO[5] = (-((-10375) & 11191)) & (-1032) & 574926775;
    }
}
