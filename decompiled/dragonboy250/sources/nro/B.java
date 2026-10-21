package nro;

import java.util.Random;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/B.class */
public class B {
    public static final Random a;
    public static boolean L;
    public static int ak;
    public static long n;
    public static long F;
    public static boolean M;
    public static int I;
    public static long G;
    public static final int al;
    public static boolean u;
    public static int am;
    public static int an;
    private static int[] P;

    /* JADX WARN: Multi-variable type inference failed */
    public static void e(int i) {
        u = (P[1] ^ al) ^ al;
        n = System.currentTimeMillis();
        I = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ax() {
        try {
            if (!M) {
                L = (P[1] ^ al) ^ al;
                return;
            }
            if (c()) {
                return;
            }
            if (L) {
                L = (P[0] ^ al) ^ al;
                an = (P[2] ^ al) ^ al;
                ak = C0023aw.f175h;
                G = System.currentTimeMillis();
                am = (P[2] ^ al) ^ al;
            }
            if (C0023aw.f175h != ak) {
                ak = C0023aw.f175h;
                an = (P[2] ^ al) ^ al;
                am = (P[2] ^ al) ^ al;
                G = System.currentTimeMillis();
                return;
            }
            if (am != ((P[2] ^ al) ^ al)) {
                if (C0023aw.f == am) {
                    am = (P[2] ^ al) ^ al;
                    an = C0023aw.f;
                    G = System.currentTimeMillis();
                    e((P[3] ^ al) ^ al);
                    return;
                }
                if (System.currentTimeMillis() - F > 12000) {
                    C0075cu.b.e(new StringBuffer().append(Y.b("#\u001d\u009a\t\u000fE\u0004\u008f\u0007UſǗẋ\u0006R\u0004\u0000\u0000N")).append(am).append(Y.b("DU\fẨH\u0014\u0007\u000e")).toString(), (P[0] ^ al) ^ al);
                    am = (P[2] ^ al) ^ al;
                }
                e((P[3] ^ al) ^ al);
                return;
            }
            if (C0023aw.f != an) {
                an = C0023aw.f;
                G = System.currentTimeMillis();
                e((P[3] ^ al) ^ al);
                return;
            }
            C0059ce c0059ceA = a();
            if (c0059ceA == null) {
                long jCurrentTimeMillis = System.currentTimeMillis() - G;
                if (jCurrentTimeMillis < 12000) {
                    int i = ((P[4] ^ al) ^ al) - ((int) (jCurrentTimeMillis / 1000));
                    if (C0073cs.ih % ((P[5] ^ al) ^ al) == 0) {
                        C0075cu.b.e(new StringBuffer().append(Y.b("Ÿ\u0014\u0000\u0000HẺR\u0004\u0000\u0000N")).append(C0023aw.f).append(Y.b("DUſẄ\u0001E")).append(i > 0 ? i : (P[0] ^ al) ^ al).append(Y.b("\u001bU\u0000Ẉ\t")).toString(), (P[0] ^ al) ^ al);
                        return;
                    }
                    return;
                }
                int length = C0075cu.m227a().f419ad.length;
                if (length <= ((P[1] ^ al) ^ al)) {
                    return;
                }
                int iNextInt = C0023aw.f;
                switch (E.h) {
                    case 0:
                        iNextInt = (C0023aw.f + ((P[1] ^ al) ^ al)) % length;
                        break;
                    case 1:
                        iNextInt = C0023aw.f - ((P[1] ^ al) ^ al);
                        if (iNextInt < 0) {
                            iNextInt = length - ((P[1] ^ al) ^ al);
                        }
                        break;
                    case 2:
                        iNextInt = a.nextInt(length);
                        if (iNextInt == C0023aw.f) {
                            iNextInt = (C0023aw.f + ((P[1] ^ al) ^ al)) % length;
                        }
                        break;
                }
                if (iNextInt == C0023aw.f) {
                    return;
                }
                am = iNextInt;
                F = System.currentTimeMillis();
                C0075cu.b.e(new StringBuffer().append(Y.b("+\u001d\u001b\u001eẫ\u000bR\u001c\t\u001b\tG\u0003\r\u0007UH")).append(iNextInt).toString(), (P[0] ^ al) ^ al);
                C0014an.a().G(iNextInt);
                e((P[6] ^ al) ^ al);
            } else {
                M = (P[0] ^ al) ^ al;
                an = (P[2] ^ al) ^ al;
                am = (P[2] ^ al) ^ al;
                C0075cu.b.e(new StringBuffer().append(Y.b("Ÿ\u0096N\u0013\u0000Ề\u000bO\n\u001a\u001d\u0014RE")).append(c0059ceA.f304gu).toString(), (P[0] ^ al) ^ al);
            }
        } catch (Exception e) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean c() {
        if (u && System.currentTimeMillis() - n >= I) {
            u = (P[0] ^ al) ^ al;
        }
        return u;
    }

    private static void ay() {
        P = new int[8];
        P[0] = ((((17 + 6) - (-171)) + 9) ^ (((71 + 95) - 113) + 96)) & (((38 ^ 117) ^ (3 ^ 14)) ^ (-" ".length()));
        P[1] = " ".length();
        P[2] = -" ".length();
        P[3] = (-((-16641) & 32524)) & (-1) & 16383;
        P[4] = (160 ^ 137) ^ (65 ^ 100);
        P[5] = (((89 + 172) - 179) + 104) ^ (((26 + 8) - 14) + 171);
        P[6] = (-((-25427) & 29567)) & (-10241) & 16380;
        P[7] = (-((-26781) & 32766)) & (-16405) & 574947317;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    static {
        ay();
        L = P[1];
        a = new Random();
        an = P[2];
        am = P[2];
        ak = P[2];
        al = P[7];
    }

    public static C0059ce a() {
        for (int i = (P[0] ^ al) ^ al; i < C0075cu.Z.size(); i++) {
            C0059ce c0059ce = (C0059ce) C0075cu.Z.elementAt(i);
            if (c0059ce != null && C0094q.a(c0059ce) && C0059ce.m206c().b(c0059ce) && C0094q.a(c0059ce.f304gu)) {
                return c0059ce;
            }
        }
        return null;
    }
}
