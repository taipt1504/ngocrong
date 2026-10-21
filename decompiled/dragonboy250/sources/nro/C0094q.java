package nro;

/* JADX INFO: renamed from: nro.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/q.class */
public class C0094q {
    public String b;
    public static final int R;
    private static int[] E;
    public long v;
    public String c;

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(C0059ce c0059ce) {
        return (c0059ce == null || c0059ce.f304gu == null || c0059ce.f304gu.length() == 0 || c0059ce.bW || c0059ce.cL || !Character.isUpperCase(c0059ce.f304gu.charAt((E[0] ^ R) ^ R)) || c0059ce.f304gu.equals(Y.b("<\u0007ả\t\u000fE\u0006\u008f\u0001")) || c0059ce.f304gu.startsWith(Y.b("K")) || c0059ce.f304gu.startsWith(Y.b("L"))) ? (E[0] ^ R) ^ R : (E[2] ^ R) ^ R;
    }

    static {
        ae();
        R = E[3];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(String str) {
        String[] strArrB = cV.b(E.y, Y.b("S"));
        for (int i = (E[0] ^ R) ^ R; i < strArrB.length; i++) {
            if (str.toLowerCase().indexOf(strArrB[i]) != ((E[1] ^ R) ^ R)) {
                return (E[2] ^ R) ^ R;
            }
        }
        return (E[0] ^ R) ^ R;
    }

    private static void ae() {
        E = new int[4];
        E[0] = (111 ^ 76) & ((79 ^ 108) ^ (-1));
        E[1] = -" ".length();
        E[2] = " ".length();
        E[3] = (-20488) & 574945415;
    }

    public C0094q(String str, String str2, long j) {
        this.b = str;
        this.c = str2;
        this.v = j;
    }
}
