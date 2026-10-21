package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/aS.class */
public final class aS {
    public static final int eU;
    public short i;
    public short o;
    private static int[] ca;
    public String a;
    public int bC;
    public short n;
    public long ak;

    private static void eL() {
        ca = new int[1];
        ca[0] = (-17757) & 574942684;
    }

    public aS(int i, String str, short s, short s2, short s3, long j) {
        this.bC = i;
        this.a = str;
        this.i = s;
        this.o = s2;
        this.n = s3;
        this.ak = j;
    }

    static {
        eL();
        eU = ca[0];
    }
}
