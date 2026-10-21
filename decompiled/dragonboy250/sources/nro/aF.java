package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/aF.class */
public final class aF {
    public static int bH;
    public static boolean bt;
    private static int[] bF;
    public static int bC;
    public static int bB;
    public static final int eD;
    public static String S;

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(aA aAVar, String str, int i, int i2, int i3, int i4, C0026az c0026az) {
        if (bB != c0026az.d(str) || !S.equals(str)) {
            S = str;
            bC = (bF[0] ^ eD) ^ eD;
            bB = c0026az.d(str);
            bt = (bF[0] ^ eD) ^ eD;
            bH = (bF[0] ^ eD) ^ eD;
        }
        aAVar.e(i, i2, i3, i4);
        if (bB > i3) {
            c0026az.b(aAVar, str, i - bC, i2, (bF[0] ^ eD) ^ eD);
        } else {
            c0026az.b(aAVar, str, i + (i3 / ((bF[1] ^ eD) ^ eD)), i2, (bF[1] ^ eD) ^ eD);
        }
        C0073cs.C(aAVar);
        if (bB > i3) {
            if (!bt) {
                int i5 = bH + ((bF[2] ^ eD) ^ eD);
                bH = i5;
                if (i5 > ((bF[3] ^ eD) ^ eD)) {
                    int i6 = bC + ((bF[2] ^ eD) ^ eD);
                    bC = i6;
                    if (i6 >= bB) {
                        bH = (bF[0] ^ eD) ^ eD;
                        bC = (-i3) + ((bF[4] ^ eD) ^ eD);
                        bt = (bF[2] ^ eD) ^ eD;
                        return;
                    }
                    return;
                }
                return;
            }
            if (bC < 0) {
                bC += (i3 + bC) >> ((bF[2] ^ eD) ^ eD);
            }
            if (bC > 0) {
                bC = (bF[0] ^ eD) ^ eD;
            }
            if (bC == 0) {
                int i7 = bH + ((bF[2] ^ eD) ^ eD);
                bH = i7;
                if (i7 == ((bF[3] ^ eD) ^ eD)) {
                    bH = (bF[0] ^ eD) ^ eD;
                    bt = (bF[0] ^ eD) ^ eD;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Z() {
        bC = (bF[0] ^ eD) ^ eD;
        bH = (bF[0] ^ eD) ^ eD;
        bt = (bF[0] ^ eD) ^ eD;
    }

    private static void ew() {
        bF = new int[6];
        bF[0] = (7 ^ 55) & ((153 ^ 169) ^ (-1));
        bF[1] = "  ".length();
        bF[2] = " ".length();
        bF[3] = (((7 + 94) - 34) + 99) ^ (((69 + 131) - 60) + 8);
        bF[4] = 113 ^ 111;
        bF[5] = (-((-4289) & 22490)) & (-65) & 574943193;
    }

    static {
        ew();
        S = "";
        eD = bF[5];
    }
}
