package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/aI.class */
public final class aI {
    public static cS a;
    public int bD;
    public int bF;
    public int bC;
    public short[] e;
    public static cT u;
    private static int[] bM;
    public static final int eG;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public String f47a;

    static {
        ez();
        u = new cT(Y.b("\u001e6\u0002\u0006\u0006,\u001f\u000e\u000f\u0010"));
        a = new cS(Y.b("\u0000U\u0007\u0003H\f\u001f\u000e\u000f\u0010\u001d"));
        eG = bM[2];
    }

    public static aI a(short s) {
        for (int i = (bM[0] ^ eG) ^ eG; i < u.size(); i++) {
            aI aIVar = (aI) u.elementAt(i);
            if (aIVar.bC == s) {
                return aIVar;
            }
        }
        return null;
    }

    private static void ez() {
        bM = new int[3];
        bM[0] = (133 ^ 170) & ((119 ^ 88) ^ (-1));
        bM[1] = " ".length();
        bM[2] = (-((-17441) & 22141)) & (-1315) & 574930942;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean d(int i) {
        for (int i2 = (bM[0] ^ eG) ^ eG; i2 < u.size(); i2++) {
            if (((aI) u.elementAt(i2)).bC == i) {
                return (bM[1] ^ eG) ^ eG;
            }
        }
        return (bM[0] ^ eG) ^ eG;
    }

    public static void a(aI aIVar) {
        C0014an.a().d((byte) aIVar.bC);
        u.addElement(aIVar);
    }
}
