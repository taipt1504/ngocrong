package nro;

/* JADX INFO: renamed from: nro.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/y.class */
public class C0102y {
    public static final int ae;
    private static int[] M;

    public static void as() {
        try {
            for (int i = (M[0] ^ ae) ^ ae; i < C0059ce.m206c().f233a.length; i++) {
                cE cEVar = C0059ce.m206c().f233a[i];
                if (cEVar != null && !cE.m162b(cEVar) && !cE.m161a(cEVar) && cE.j(String.valueOf((int) cEVar.a.O))) {
                    C0014an c0014anA = C0014an.a();
                    int i2 = (M[1] ^ ae) ^ ae;
                    int i3 = (M[1] ^ ae) ^ ae;
                    int i4 = (M[2] ^ ae) ^ ae;
                    c0014anA.a(i2 == true ? (byte) 1 : (byte) 0, i3 == true ? (byte) 1 : (byte) 0, (byte) i, i4 == true ? (short) 1 : (short) 0);
                    Thread.sleep(250L);
                }
                Thread.sleep(500L);
            }
        } catch (Exception e) {
        }
    }

    private static void at() {
        M = new int[4];
        M[0] = ((((88 + 126) - 188) + 111) ^ (((59 + 80) - (-28)) + 16)) & (((30 ^ 95) ^ (((20 + 45) - 3) + 65)) ^ (-" ".length()));
        M[1] = " ".length();
        M[2] = -" ".length();
        M[3] = (-21286) & 574946213;
    }

    static {
        at();
        ae = M[3];
    }
}
