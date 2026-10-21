package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/V.class */
public class V {
    public static final int bw;
    public static long n;
    public static boolean u;
    public static boolean aq;
    public static int I;
    private static int[] ak;

    private static void bH() {
        ak = new int[6];
        ak[0] = " ".length();
        ak[1] = (70 ^ 18) & ((203 ^ 159) ^ (-1));
        ak[2] = -" ".length();
        ak[3] = 126 ^ 118;
        ak[4] = (-17414) & 18413;
        ak[5] = (-1289) & 574926216;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean e() {
        for (int i = (ak[1] ^ bw) ^ bw; i < C0075cu.Z.size(); i++) {
            C0059ce c0059ce = (C0059ce) C0075cu.Z.elementAt(i);
            if (c0059ce != null && c0059ce.f251at != 0 && c0059ce.hf > 0 && c0059ce.f304gu.toLowerCase().indexOf(Y.b("ŹẲ")) == ((ak[2] ^ bw) ^ bw) && c0059ce.hf != (-C0059ce.m206c().hf)) {
                return (ak[0] ^ bw) ^ bw;
            }
        }
        return (ak[1] ^ bw) ^ bw;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void e(int i) {
        u = (ak[0] ^ bw) ^ bw;
        n = System.currentTimeMillis();
        I = i;
    }

    public static void bI() {
        try {
            if (!aq || C0084g.i || c()) {
                return;
            }
            if (!e() && C0059ce.m206c().f251at == 0) {
                C0014an.a().d(((ak[0] ^ bw) ^ bw) == true ? (byte) 1 : (byte) 0, ((ak[3] ^ bw) ^ bw) == true ? (byte) 1 : (byte) 0);
                e((ak[4] ^ bw) ^ bw);
            }
            if (e() && C0059ce.m206c().f251at != 0) {
                C0014an.a().d(((ak[0] ^ bw) ^ bw) == true ? (byte) 1 : (byte) 0, ((ak[1] ^ bw) ^ bw) == true ? (byte) 1 : (byte) 0);
                e((ak[4] ^ bw) ^ bw);
            }
        } catch (Exception e) {
        }
    }

    static {
        bH();
        bw = ak[5];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean c() {
        if (((!u || System.currentTimeMillis() - n < ((long) I)) ? (ak[1] ^ bw) ^ bw : (ak[0] ^ bw) ^ bw) != 0) {
            u = (ak[1] ^ bw) ^ bw;
        }
        return u;
    }
}
