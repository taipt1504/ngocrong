package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/I.class */
public class I {
    public static final int ba;
    private static int[] W;
    public static C0059ce a;

    /* JADX INFO: renamed from: W, reason: collision with other field name */
    public static boolean f36W;

    public static void a(aA aAVar, C0059ce c0059ce) {
        aAVar.a.setColor((W[1] ^ ba) ^ ba, (W[1] ^ ba) ^ ba, (W[0] ^ ba) ^ ba);
        aAVar.a.drawLine(C0059ce.m206c().gV - C0075cu.iR, C0059ce.m206c().gq - C0075cu.iW, c0059ce.gV - C0075cu.iR, c0059ce.gq - C0075cu.iW);
    }

    public static C0059ce a(C0059ce c0059ce) {
        for (int i = (W[0] ^ ba) ^ ba; i < C0075cu.Z.size(); i++) {
            C0059ce c0059ce2 = (C0059ce) C0075cu.Z.elementAt(i);
            if (c0059ce2 != null && c0059ce2.equals(c0059ce) && c0059ce2.aN > 0) {
                return c0059ce2;
            }
        }
        return null;
    }

    static {
        bb();
        ba = W[6];
    }

    private static void bb() {
        W = new int[7];
        W[0] = ((63 ^ 92) ^ (180 ^ 193)) & (((((51 + 163) - 193) + 143) ^ (((13 + 3) - (-134)) + 28)) ^ (-" ".length()));
        W[1] = (((((54 + 34) - 86) + 164) + (((54 + 59) - 70) + 97)) - (25 ^ 96)) + (123 ^ 61);
        W[2] = (-20504) & 21503;
        W[3] = (-20546) & 30545;
        W[4] = -" ".length();
        W[5] = 112 ^ 122;
        W[6] = (-((-2448) & 23967)) & (-785) & 574947231;
    }

    public static void bc() {
        if (f36W) {
            C0059ce c0059ce = null;
            int i = (W[2] ^ ba) ^ ba;
            int i2 = (W[3] ^ ba) ^ ba;
            String[] strArrB = cV.b(E.y, Y.b("S"));
            for (int i3 = (W[0] ^ ba) ^ ba; i3 < C0075cu.Z.size(); i3++) {
                C0059ce c0059ce2 = (C0059ce) C0075cu.Z.elementAt(i3);
                if (c0059ce2 != null && C0094q.a(c0059ce2) && c0059ce2.aN > 0) {
                    int i4 = (W[4] ^ ba) ^ ba;
                    String lowerCase = c0059ce2.f304gu.toLowerCase();
                    for (int i5 = (W[0] ^ ba) ^ ba; i5 < strArrB.length; i5++) {
                        if (lowerCase.indexOf(strArrB[i5].toLowerCase()) != ((W[4] ^ ba) ^ ba)) {
                            i4 = i5;
                            break;
                        }
                    }
                    if (i4 != ((W[4] ^ ba) ^ ba)) {
                        int iA = C0007ag.a(C0059ce.m206c().gV, C0059ce.m206c().gq, c0059ce2.gV, c0059ce2.gq);
                        if (i4 < i) {
                            i = i4;
                            i2 = iA;
                            c0059ce = c0059ce2;
                        } else if (i4 == i && iA < i2) {
                            i2 = iA;
                            c0059ce = c0059ce2;
                        }
                    }
                }
            }
            if (c0059ce != null) {
                a = c0059ce;
            } else if (a != null && C0094q.a(a)) {
                a = null;
            }
        } else if (a != null && C0094q.a(a)) {
            a = null;
        }
        if (a != null) {
            if (a(a) == null) {
                if (!f36W) {
                    C0075cu.b.e(new StringBuffer().append(Y.b("Ÿ\u0096N\u000f\u001dẒR\b\u0001ẚN\nẍ\u0006R\u001b\u0001\u009f\u001bG\f\nR\u0004\u0000\u0081\u0000\u0000H\u0011\u001aỊ\u0011U")).append(a.f304gu).append(Y.b("H\u0001\u001c\b\u0006\u0002R\u0002\t\u0005")).toString(), (W[0] ^ ba) ^ ba);
                }
                a = null;
            } else {
                if (C0059ce.m206c().f254m == a || C0073cs.ih % ((W[5] ^ ba) ^ ba) != 0) {
                    return;
                }
                bd();
                C0059ce.m206c().f254m = a;
            }
        }
    }

    public static void bd() {
        C0059ce.m206c().f254m = null;
        C0059ce.m206c().f242e = null;
        C0059ce.m206c().c = null;
        C0059ce.m206c().f294a = null;
    }
}
