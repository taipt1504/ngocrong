package nro;

import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cP.class */
public final class cP {
    public static int di;
    public static int bD;
    public static boolean bj;
    public static int bu;
    public static boolean aJ;
    public static int dm;

    /* JADX INFO: renamed from: do, reason: not valid java name */
    public static int f209do;
    public static int bF;
    public static Image be;
    public static int dq;
    private static int[] fs;
    public static int cu;
    public static int dO;
    public static int bV;
    public static int cJ;
    public static final int jN;
    public static int dn;

    static {
        ig();
        be = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u001f\u0000\n6\u000f\u0017\u000b\r\u0013A\u0018\u001b\t"));
        bV = fs[6];
        jN = fs[17];
    }

    private static void ig() {
        fs = new int[18];
        fs[0] = "   ".length();
        fs[1] = " ".length();
        fs[2] = (((119 + 144) - 108) + 18) ^ (((58 + 53) - (-36)) + 38);
        fs[3] = -" ".length();
        fs[4] = 7 ^ 47;
        fs[5] = (((101 + 152) - 236) + 149) ^ (((102 + 83) - 95) + 73);
        fs[6] = (127 ^ 62) & ((134 ^ 199) ^ (-1));
        fs[7] = 79 ^ 86;
        fs[8] = 32 ^ 102;
        fs[9] = (139 ^ 196) ^ (1 ^ 124);
        fs[10] = (-1) & 16777215;
        fs[11] = (20 ^ 53) ^ (73 ^ 41);
        fs[12] = "  ".length();
        fs[13] = 8 ^ 26;
        fs[14] = 61 ^ 55;
        fs[15] = (((29 + 122) - 65) + 56) ^ (((24 + 33) - (-81)) + 0);
        fs[16] = (97 ^ 75) ^ (11 ^ 46);
        fs[17] = (-4156) & 574929083;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(aA aAVar, int i, int i2) {
        if (bj) {
            int i3 = bV + ((fs[1] ^ jN) ^ jN);
            bV = i3;
            if (i3 == ((fs[5] ^ jN) ^ jN)) {
                bj = (fs[6] ^ jN) ^ jN;
                bV = (fs[6] ^ jN) ^ jN;
            }
            cJ = i - C0075cu.iR;
            bF = i2 - C0075cu.iW;
        } else {
            if (C0073cs.ih % ((fs[0] ^ jN) ^ jN) == 0) {
                if (C0059ce.m206c().f275bU == ((fs[1] ^ jN) ^ jN)) {
                    cJ = (i - ((fs[2] ^ jN) ^ jN)) - C0075cu.iR;
                }
                if (C0059ce.m206c().f275bU == ((fs[3] ^ jN) ^ jN)) {
                    cJ = (i + ((fs[2] ^ jN) ^ jN)) - C0075cu.iR;
                }
            }
            bF = (C0059ce.m206c().gq - ((fs[4] ^ jN) ^ jN)) - C0075cu.iW;
        }
        if (bu > i - C0075cu.iR) {
            dO = (fs[3] ^ jN) ^ jN;
        } else {
            dO = (fs[1] ^ jN) ^ jN;
        }
        aAVar.a(C0075cu.aW, bu, bD - ((fs[4] ^ jN) ^ jN), (fs[0] ^ jN) ^ jN);
        C0005ae.a(aAVar, bu - ((fs[7] ^ jN) ^ jN), bD - ((fs[8] ^ jN) ^ jN), (fs[9] ^ jN) ^ jN, (fs[2] ^ jN) ^ jN, (fs[10] ^ jN) ^ jN, (fs[6] ^ jN) ^ jN);
        C0026az.a.b(aAVar, C0075cu.m227a().dQ, bu, bD - ((fs[11] ^ jN) ^ jN), (fs[12] ^ jN) ^ jN);
        if (aJ) {
            aJ = (fs[6] ^ jN) ^ jN;
            C0068cn.a(new C0069co((fs[13] ^ jN) ^ jN, bu + C0075cu.iR, bD + C0075cu.iW, (fs[12] ^ jN) ^ jN, (fs[14] ^ jN) ^ jN, (fs[3] ^ jN) ^ jN));
            C0075cu.m227a().g = null;
            cJ = -C0075cu.iR;
            bF = -C0075cu.iW;
        }
        aAVar.b(be, (fs[6] ^ jN) ^ jN, dq * ((fs[4] ^ jN) ^ jN), (fs[4] ^ jN) ^ jN, (fs[4] ^ jN) ^ jN, dO == ((fs[1] ^ jN) ^ jN) ? (fs[6] ^ jN) ^ jN : (fs[12] ^ jN) ^ jN, bu, bD + ((fs[0] ^ jN) ^ jN) + (C0073cs.ih % ((fs[14] ^ jN) ^ jN) > ((fs[5] ^ jN) ^ jN) ? (fs[1] ^ jN) ^ jN : (fs[6] ^ jN) ^ jN), (fs[0] ^ jN) ^ jN);
        if (bD != bF) {
            di = (bF - bD) << ((fs[12] ^ jN) ^ jN);
            cu += di;
            bD += cu >> ((fs[15] ^ jN) ^ jN);
            cu &= (fs[16] ^ jN) ^ jN;
        }
        if (bu != cJ) {
            dn = (cJ - bu) << ((fs[12] ^ jN) ^ jN);
            dm += dn;
            bu += dm >> ((fs[15] ^ jN) ^ jN);
            dm &= (fs[16] ^ jN) ^ jN;
        }
        int i4 = f209do + ((fs[1] ^ jN) ^ jN);
        f209do = i4;
        if (i4 == ((fs[5] ^ jN) ^ jN)) {
            f209do = (fs[6] ^ jN) ^ jN;
            int i5 = dq + ((fs[1] ^ jN) ^ jN);
            dq = i5;
            if (i5 > ((fs[12] ^ jN) ^ jN)) {
                dq = (fs[6] ^ jN) ^ jN;
            }
        }
    }
}
