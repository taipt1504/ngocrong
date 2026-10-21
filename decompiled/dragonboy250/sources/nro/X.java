package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/X.class */
public class X {
    public static boolean as;
    public static boolean at;
    public static int I;
    public static long n;
    public static boolean au;
    public static boolean av;
    public static final int bA;
    public static boolean aw;
    public static boolean ax;
    private static int[] am;
    public static boolean ay;
    public static boolean az;
    public static boolean u;
    public static String H;
    public static boolean aA;
    public static boolean aB;

    public static boolean c(int i) {
        return cJ.d(i);
    }

    static {
        bL();
        H = "";
        bA = am[25];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean c() {
        if (((!u || System.currentTimeMillis() - n < ((long) I)) ? (am[0] ^ bA) ^ bA : (am[1] ^ bA) ^ bA) != 0) {
            u = (am[0] ^ bA) ^ bA;
        }
        return u;
    }

    private static void bL() {
        am = new int[26];
        am[0] = (65 ^ 111) & ((153 ^ 183) ^ (-1));
        am[1] = " ".length();
        am[2] = -" ".length();
        am[3] = (103 ^ 22) ^ (1 ^ 20);
        am[4] = 49 ^ 59;
        am[5] = (((((111 + 91) - 193) + 120) + (143 ^ 151)) - (24 ^ 46)) + (34 ^ 82);
        am[6] = (((((137 + 36) - 51) + 87) + (102 ^ 16)) - (((131 + 81) - 81) + 46)) + (159 ^ 161);
        am[7] = (-(62 ^ 56)) & (-3073) & 4077;
        am[8] = (-((-329) & 31594)) & (-1) & 31719;
        am[9] = (-((-657) & 32499)) & (-1) & 32763;
        am[10] = (-((-20033) & 24398)) & (-1057) & 8175;
        am[11] = (-((-8743) & 11943)) & (-513) & 4093;
        am[12] = (-((-581) & 29533)) & (-1) & 31707;
        am[13] = (-7809) & 8190;
        am[14] = (-((-1971) & 30654)) & (-1073) & 32511;
        am[15] = (-((-17679) & 24463)) & (-24577) & 31743;
        am[16] = (-17427) & 20183;
        am[17] = (-8830) & 9213;
        am[18] = (-29972) & 32731;
        am[19] = (-25651) & 26035;
        am[20] = (-24593) & 31741;
        am[21] = (-19460) & 20223;
        am[22] = (-((-6726) & 31615)) & (-4097) & 31743;
        am[23] = (-((-1643) & 16107)) & (-1025) & 15867;
        am[24] = "  ".length();
        am[25] = (-((-18577) & 23286)) & (-1035) & 574930671;
    }

    public static void bM() {
        int iB;
        int iB2;
        int iB3;
        int iB4;
        int iB5;
        int iB6;
        int iB7;
        if (aB) {
            bO();
        }
        if (av) {
            bP();
        }
        if (ay && !c((am[10] ^ bA) ^ bA) && C0073cs.ih % ((am[3] ^ bA) ^ bA) == 0 && (iB7 = cE.b(((am[11] ^ bA) ^ bA) == true ? (short) 1 : (short) 0)) != ((am[2] ^ bA) ^ bA)) {
            k(iB7);
        }
        if (aw && !c((am[12] ^ bA) ^ bA) && C0073cs.ih % ((am[3] ^ bA) ^ bA) == 0 && (iB6 = cE.b(((am[13] ^ bA) ^ bA) == true ? (short) 1 : (short) 0)) != ((am[2] ^ bA) ^ bA)) {
            k(iB6);
        }
        if (ax && !c((am[14] ^ bA) ^ bA) && C0073cs.ih % ((am[3] ^ bA) ^ bA) == 0 && (iB5 = cE.b(((am[15] ^ bA) ^ bA) == true ? (short) 1 : (short) 0)) != ((am[2] ^ bA) ^ bA)) {
            k(iB5);
        }
        if (at && !c((am[16] ^ bA) ^ bA) && C0073cs.ih % ((am[3] ^ bA) ^ bA) == 0 && (iB4 = cE.b(((am[17] ^ bA) ^ bA) == true ? (short) 1 : (short) 0)) != ((am[2] ^ bA) ^ bA)) {
            k(iB4);
        }
        if (az && !c((am[18] ^ bA) ^ bA) && C0073cs.ih % ((am[3] ^ bA) ^ bA) == 0 && (iB3 = cE.b(((am[19] ^ bA) ^ bA) == true ? (short) 1 : (short) 0)) != ((am[2] ^ bA) ^ bA)) {
            k(iB3);
        }
        if (aA && !c((am[20] ^ bA) ^ bA) && C0073cs.ih % ((am[3] ^ bA) ^ bA) == 0 && (iB2 = cE.b(((am[21] ^ bA) ^ bA) == true ? (short) 1 : (short) 0)) != ((am[2] ^ bA) ^ bA)) {
            k(iB2);
        }
        if (au && !c((am[22] ^ bA) ^ bA) && C0073cs.ih % ((am[3] ^ bA) ^ bA) == 0 && (iB = cE.b(((am[23] ^ bA) ^ bA) == true ? (short) 1 : (short) 0)) != ((am[2] ^ bA) ^ bA)) {
            k(iB);
        }
        bN();
    }

    public static void k(int i) {
        C0014an c0014anA = C0014an.a();
        int i2 = (am[0] ^ bA) ^ bA;
        int i3 = (am[1] ^ bA) ^ bA;
        int i4 = (am[2] ^ bA) ^ bA;
        c0014anA.a(i2 == true ? (byte) 1 : (byte) 0, i3 == true ? (byte) 1 : (byte) 0, (byte) i, i4 == true ? (short) 1 : (short) 0);
    }

    public static void bN() {
        int iB;
        if (H == null || H.equals("") || E.d() || C0073cs.ih % ((am[3] ^ bA) ^ bA) != 0) {
            return;
        }
        try {
            String[] strArrB = cV.b(H, Y.b("S"));
            for (int i = (am[0] ^ bA) ^ bA; i < strArrB.length; i++) {
                String[] strArrB2 = cV.b(strArrB[i], Y.b("E"));
                if (strArrB2.length == ((am[24] ^ bA) ^ bA)) {
                    short s = Short.parseShort(strArrB2[(am[0] ^ bA) ^ bA]);
                    if (!cJ.d(Integer.parseInt(strArrB2[(am[1] ^ bA) ^ bA])) && (iB = cE.b(s)) != ((am[2] ^ bA) ^ bA)) {
                        k(iB);
                    }
                }
            }
        } catch (Exception e) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void e(int i) {
        u = (am[1] ^ bA) ^ bA;
        n = System.currentTimeMillis();
        I = i;
    }

    public static void bO() {
        if (c() || E.d() || (C0059ce.m206c().hb * ((am[3] ^ bA) ^ bA)) / C0059ce.m206c().z > ((am[4] ^ bA) ^ bA)) {
            return;
        }
        for (int i = (am[0] ^ bA) ^ bA; i < C0059ce.m206c().f233a.length; i++) {
            cE cEVar = C0059ce.m206c().f233a[i];
            if (cEVar != null && (cEVar.a.O == ((am[5] ^ bA) ^ bA) || cEVar.a.O == ((am[6] ^ bA) ^ bA))) {
                C0014an c0014anA = C0014an.a();
                int i2 = (am[0] ^ bA) ^ bA;
                int i3 = (am[1] ^ bA) ^ bA;
                int i4 = (am[2] ^ bA) ^ bA;
                c0014anA.a(i2 == true ? (byte) 1 : (byte) 0, i3 == true ? (byte) 1 : (byte) 0, i4 == true ? (byte) 1 : (byte) 0, cEVar.a.O);
                e((am[7] ^ bA) ^ bA);
                return;
            }
        }
    }

    public static void bP() {
        if (c() || E.d()) {
            return;
        }
        if (E.f20t == 0 && (C0059ce.m206c().aN <= (C0059ce.m206c().ar * ((long) E.aO)) / 100 || C0059ce.m206c().aF <= (C0059ce.m206c().aE * ((long) E.aO)) / 100)) {
            for (int i = (am[0] ^ bA) ^ bA; i < C0059ce.m206c().f233a.length; i++) {
                cE cEVar = C0059ce.m206c().f233a[i];
                if (cEVar != null && (cEVar.a.O == ((am[8] ^ bA) ^ bA) || cEVar.a.O == ((am[9] ^ bA) ^ bA))) {
                    C0014an c0014anA = C0014an.a();
                    int i2 = (am[0] ^ bA) ^ bA;
                    int i3 = (am[1] ^ bA) ^ bA;
                    int i4 = (am[2] ^ bA) ^ bA;
                    c0014anA.a(i2 == true ? (byte) 1 : (byte) 0, i3 == true ? (byte) 1 : (byte) 0, i4 == true ? (byte) 1 : (byte) 0, cEVar.a.O);
                    e((am[7] ^ bA) ^ bA);
                    return;
                }
            }
        }
        if (E.f20t == ((am[1] ^ bA) ^ bA)) {
            for (int i5 = (am[0] ^ bA) ^ bA; i5 < C0059ce.m206c().f233a.length; i5++) {
                cE cEVar2 = C0059ce.m206c().f233a[i5];
                if (cEVar2 != null && (cEVar2.a.O == ((am[8] ^ bA) ^ bA) || cEVar2.a.O == ((am[9] ^ bA) ^ bA))) {
                    C0014an c0014anA2 = C0014an.a();
                    int i6 = (am[0] ^ bA) ^ bA;
                    int i7 = (am[1] ^ bA) ^ bA;
                    int i8 = (am[2] ^ bA) ^ bA;
                    c0014anA2.a(i6 == true ? (byte) 1 : (byte) 0, i7 == true ? (byte) 1 : (byte) 0, i8 == true ? (byte) 1 : (byte) 0, cEVar2.a.O);
                    e(E.aN);
                    return;
                }
            }
        }
    }
}
