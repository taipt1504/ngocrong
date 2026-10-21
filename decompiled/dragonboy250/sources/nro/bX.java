package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bX.class */
public final class bX {
    public static int bB;
    public static int bF;
    public static boolean bo;
    public static boolean bw;
    public static int bH;
    public static boolean bi;
    public static boolean bs;
    public static int bC;
    public static boolean aC;
    public static boolean bh;
    public static boolean bf;
    private static int[] dq;
    public static final int gc;
    public static boolean br;
    public static int dn;

    static {
        gf();
        gc = dq[6];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean c(int i, int i2) {
        return (C0059ce.m206c().f287a != null && C0059ce.m206c().f287a.i == i && C0059ce.m206c().f287a.bC == 0) ? (dq[0] ^ gc) ^ gc : (dq[1] ^ gc) ^ gc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void cv() {
        bB = (dq[0] ^ gc) ^ gc;
        if (C0073cs.f345a.aJ) {
            bi = (dq[1] ^ gc) ^ gc;
        }
        int i = (dq[1] ^ gc) ^ gc;
        for (int i2 = (dq[1] ^ gc) ^ gc; i2 < C0075cu.f380ae.size(); i2++) {
            if (((cO) C0075cu.f380ae.elementAt(i2)).br) {
                i = (dq[0] ^ gc) ^ gc;
                break;
            }
        }
        for (int i3 = (dq[1] ^ gc) ^ gc; i3 < C0075cu.f380ae.size(); i3++) {
            cO cOVar = (cO) C0075cu.f380ae.elementAt(i3);
            if (cOVar.br) {
                bC = cOVar.f205do;
                bH = cOVar.dq + ((dq[4] ^ gc) ^ gc);
                bf = (dq[0] ^ gc) ^ gc;
                if (cOVar.jL == 0) {
                    cOVar.br = (dq[1] ^ gc) ^ gc;
                    return;
                }
                return;
            }
            if (i == 0) {
                if (cOVar.jL != 0) {
                    cOVar.br = (dq[0] ^ gc) ^ gc;
                    return;
                }
                cOVar.br = (dq[1] ^ gc) ^ gc;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Z() {
        if (C0073cs.f345a.aJ) {
            bi = (dq[1] ^ gc) ^ gc;
        }
        if (C0075cu.a() != null) {
            bC = C0075cu.a().gV;
            bH = C0075cu.a().gq;
            dn = (dq[1] ^ gc) ^ gc;
            bf = (dq[0] ^ gc) ^ gc;
            bB = C0073cs.cS ? (dq[0] ^ gc) ^ gc : (dq[1] ^ gc) ^ gc;
        }
    }

    private static void gf() {
        dq = new int[7];
        dq[0] = " ".length();
        dq[1] = ((((188 + 119) - 306) + 191) ^ (((26 + 3) - (-37)) + 74)) & (((((131 + 159) - 198) + 110) ^ (((129 + 92) - 202) + 115)) ^ (-" ".length()));
        dq[2] = "  ".length();
        dq[3] = 104 ^ 118;
        dq[4] = (46 ^ 35) ^ (171 ^ 163);
        dq[5] = 82 ^ 27;
        dq[6] = (-((-24720) & 30671)) & (-16385) & 574947263;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void l(int i) {
        if (C0073cs.f345a.aJ || C0005ae.f146s.size() - ((dq[0] ^ gc) ^ gc) < i) {
            return;
        }
        C0005ae c0005ae = (C0005ae) C0005ae.f146s.elementAt(i);
        bC = c0005ae.bF + (c0005ae.bH / ((dq[2] ^ gc) ^ gc));
        bH = c0005ae.bD + ((dq[3] ^ gc) ^ gc);
        if (c0005ae.bg || !c0005ae.bf) {
            bi = (dq[1] ^ gc) ^ gc;
        } else {
            bi = (dq[0] ^ gc) ^ gc;
        }
        bB = (dq[1] ^ gc) ^ gc;
        bf = (dq[0] ^ gc) ^ gc;
        dn = (dq[1] ^ gc) ^ gc;
        if (C0073cs.cS) {
            return;
        }
        bi = (dq[1] ^ gc) ^ gc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean k() {
        if (C0073cs.f345a.aJ) {
            bi = (dq[1] ^ gc) ^ gc;
        }
        for (int i = (dq[1] ^ gc) ^ gc; i < C0075cu.ad.size(); i++) {
            cF cFVar = (cF) C0075cu.ad.elementAt(i);
            if (cFVar.jx == C0059ce.m206c().hf && cFVar.a.O == ((dq[5] ^ gc) ^ gc)) {
                bB = (dq[0] ^ gc) ^ gc;
                bC = cFVar.bC;
                bH = cFVar.bH + ((dq[4] ^ gc) ^ gc);
                bf = (dq[0] ^ gc) ^ gc;
                return (dq[0] ^ gc) ^ gc;
            }
        }
        return (dq[1] ^ gc) ^ gc;
    }
}
