package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/M.class */
public class M {
    public static final int bk;
    public static long R;
    private static int[] ab;
    public static long S;
    public static long T;
    public static long U;

    public static String a(long j) {
        long j2 = j / 3600;
        return new StringBuffer().append(j2 > 0 ? new StringBuffer().append(j2).append(Y.b("\u0000")).toString() : "").append((j % 3600) / 60).append(Y.b("\u0005")).append(j % 60).append(Y.b("\u001b")).toString();
    }

    public static void bo() {
        if (C0059ce.m206c().as <= 0) {
            return;
        }
        T = C0059ce.m206c().as;
        U = C0059ce.m206c().aI;
        if (!C0059ce.m206c().cx || C0059ce.m207d() == null) {
            R = 0L;
        } else {
            R = C0059ce.m207d().as;
        }
        S = System.currentTimeMillis();
    }

    private static void bp() {
        ab = new int[6];
        ab[0] = (66 ^ 90) & ((44 ^ 52) ^ (-1));
        ab[1] = 42 ^ 32;
        ab[2] = 2 ^ 22;
        ab[3] = 86 ^ 72;
        ab[4] = 15 ^ 39;
        ab[5] = (-((-133) & 22206)) & (-3) & 574947003;
    }

    public static int a(aA aAVar, int i, int i2) {
        if (S <= 0 || T == -1 || U == -1) {
            bo();
            return i2;
        }
        long jCurrentTimeMillis = (System.currentTimeMillis() - S) / 1000;
        if (jCurrentTimeMillis <= 0) {
            jCurrentTimeMillis = 1;
        }
        long j = C0059ce.m206c().as - T;
        if (j < 0) {
            bo();
            return i2;
        }
        long j2 = C0059ce.m206c().aI - U;
        if (j2 < 0) {
            U = C0059ce.m206c().aI;
        }
        C0026az.N.b(aAVar, new StringBuffer().append(Y.b("<\u001c\u0003\u0002=\u0015HO")).append(a(jCurrentTimeMillis)).toString(), i, i2, (ab[0] ^ bk) ^ bk, C0026az.A);
        C0026az.N.b(aAVar, new StringBuffer().append(Y.b(";8N4ǘE\u0002\u0007ẍONL")).append(cV.f(j)).append(Y.b("H]/\u0011\u000fJ\u001aUH")).append(cV.f((j * 3600) / jCurrentTimeMillis)).append(Y.b("A")).toString(), i, i2 + ((ab[1] ^ bk) ^ bk), (ab[0] ^ bk) ^ bk, C0026az.A);
        C0026az.N.b(aAVar, new StringBuffer().append(Y.b(">\u0095\u0000\u0000H\u000b\u001aỘ\u001cONL")).append(cV.f(j2)).append(Y.b("H]/\u0011\u000fJ\u001aUH")).append(cV.f((j2 * 3600) / jCurrentTimeMillis)).append(Y.b("A")).toString(), i, i2 + ((ab[2] ^ bk) ^ bk), (ab[0] ^ bk) ^ bk, C0026az.A);
        if (!C0059ce.m206c().cx || C0059ce.m207d() == null) {
            return i2 + ((ab[3] ^ bk) ^ bk);
        }
        if (R == -1 || R == 0) {
            R = C0059ce.m207d().as;
        }
        long j3 = C0059ce.m207d().as - R;
        if (j3 < 0) {
            R = C0059ce.m207d().as;
        }
        C0026az.N.b(aAVar, new StringBuffer().append(Y.b(";8NŷắE\u0006ẂRUE")).append(cV.f(j3)).append(Y.b("H]/\u0011\u000fJ\u001aUH")).append(cV.f((j3 * 3600) / jCurrentTimeMillis)).append(Y.b("A")).toString(), i, i2 + ((ab[3] ^ bk) ^ bk), (ab[0] ^ bk) ^ bk, C0026az.A);
        return i2 + ((ab[4] ^ bk) ^ bk);
    }

    static {
        bp();
        T = -1L;
        R = -1L;
        U = -1L;
        S = -1L;
        bk = ab[5];
    }
}
