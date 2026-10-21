package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cB.class */
public final class cB {
    private static int[] fa;
    public static String N;
    public static final int js;
    public static boolean bj;
    public static boolean aJ;
    public static int bD;
    public static String O;

    static {
        hF();
        js = fa[14];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void bZ() {
        N = "";
        O = null;
        bj = (fa[13] ^ js) ^ js;
        bD = (fa[13] ^ js) ^ js;
        aJ = (fa[13] ^ js) ^ js;
    }

    public static void C(aA aAVar) {
        if (aJ) {
            if (!bj || bD <= ((fa[2] ^ js) ^ js)) {
                C0001aa.c(C0073cs.df - ((fa[3] ^ js) ^ js), (fa[4] ^ js) ^ js, (fa[5] ^ js) ^ js, (fa[6] ^ js) ^ js, aAVar);
                if (bj) {
                    C0073cs.a((C0073cs.df - (C0026az.p.d(N) / ((fa[7] ^ js) ^ js))) - ((fa[4] ^ js) ^ js), (fa[8] ^ js) ^ js, aAVar);
                    C0026az.p.b(aAVar, N, C0073cs.df + ((fa[9] ^ js) ^ js), (fa[10] ^ js) ^ js, (fa[7] ^ js) ^ js);
                } else if (O == null) {
                    C0026az.p.b(aAVar, N, C0073cs.df, (fa[10] ^ js) ^ js, (fa[7] ^ js) ^ js);
                } else {
                    C0026az.p.b(aAVar, N, C0073cs.df, (fa[11] ^ js) ^ js, (fa[7] ^ js) ^ js);
                    C0026az.J.b(aAVar, O, C0073cs.df, (fa[12] ^ js) ^ js, (fa[7] ^ js) ^ js);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(String str, String str2, int i) {
        if (str != null) {
            aJ = (fa[0] ^ js) ^ js;
            N = str;
            O = str2;
            bD = i;
        }
    }

    public static void cv() {
        if (!aJ || bD <= 0) {
            return;
        }
        int i = bD - ((fa[0] ^ js) ^ js);
        bD = i;
        if (i <= 0) {
            bZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Z() {
        a(aM.dd, (String) null, (fa[1] ^ js) ^ js);
        bj = (fa[0] ^ js) ^ js;
    }

    private static void hF() {
        fa = new int[15];
        fa[0] = " ".length();
        fa[1] = (-19473) & 20472;
        fa[2] = (-26754) & 31743;
        fa[3] = (19 ^ 75) ^ (90 ^ 73);
        fa[4] = 7 ^ 13;
        fa[5] = ((35 + 134) - 139) + 120;
        fa[6] = (((40 + 61) - (-139)) + 4) ^ (((122 + 29) - (-43)) + 1);
        fa[7] = "  ".length();
        fa[8] = (((101 + 81) - 110) + 55) ^ (68 ^ 29);
        fa[9] = (38 ^ 99) ^ (30 ^ 94);
        fa[10] = (185 ^ 188) ^ (173 ^ 183);
        fa[11] = 80 ^ 71;
        fa[12] = (1 ^ 86) ^ (((37 + 101) - 128) + 117);
        fa[13] = ((((113 + 112) - 214) + 142) ^ (((18 + 91) - 93) + 172)) & (((196 ^ 185) ^ (112 ^ 40)) ^ (-" ".length()));
        fa[14] = (-((-26243) & 30427)) & (-1540) & 574930651;
    }
}
