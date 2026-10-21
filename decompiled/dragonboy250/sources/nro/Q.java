package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/Q.class */
public class Q {
    public static cT d;
    public static boolean an;
    public static long W;
    public static int bo;
    public static int bp;
    private static int[] af;
    public static final int bq;
    public static cT e;

    public static void b(C0025ay c0025ay) {
        if (c0025ay != null) {
            int i = c0025ay.m < ((af[5] ^ bq) ^ bq) ? (af[6] ^ bq) ^ bq : c0025ay.j <= C0023aw.eq - ((af[5] ^ bq) ^ bq) ? (c0025ay.j + c0025ay.m) / ((af[0] ^ bq) ^ bq) : C0023aw.eq - ((af[6] ^ bq) ^ bq);
            int i2 = c0025ay.l;
            for (int i3 = i2; i3 < i2 + ((af[7] ^ bq) ^ bq); i3++) {
                if (C0000a.b(i, i3 + ((af[2] ^ bq) ^ bq))) {
                    i2 = i3;
                    break;
                }
            }
            c(i, i2);
        }
    }

    public static void ab() {
        if (E.d()) {
            return;
        }
        C0059ce c0059ceM206c = C0059ce.m206c();
        if (d.size() > 0 && Math.abs(c0059ceM206c.gV - bo) < ((af[6] ^ bq) ^ bq) && Math.abs(c0059ceM206c.gq - bp) < ((af[6] ^ bq) ^ bq)) {
            bo();
        }
        if (c0059ceM206c.f320R.size() <= 0 || System.currentTimeMillis() - W < 150) {
            return;
        }
        cR cRVar = (cR) c0059ceM206c.f320R.elementAt((af[1] ^ bq) ^ bq);
        int i = cRVar.bC - c0059ceM206c.gV;
        int i2 = cRVar.bH - c0059ceM206c.gq;
        int iSqrt = (int) Math.sqrt((i * i) + (i2 * i2));
        int i3 = (af[7] ^ bq) ^ bq;
        if (iSqrt <= i3) {
            c0059ceM206c.gV = cRVar.bC;
            c0059ceM206c.gq = cRVar.bH;
            c0059ceM206c.f320R.removeElementAt((af[1] ^ bq) ^ bq);
            if (e.size() > 0) {
                e.removeElementAt((af[1] ^ bq) ^ bq);
            }
        } else {
            c0059ceM206c.gV += (i * i3) / iSqrt;
            c0059ceM206c.gq += (i2 * i3) / iSqrt;
        }
        C0014an.a().dJ();
        W = System.currentTimeMillis();
        c0059ceM206c.f232a = null;
        if (c0059ceM206c.hw == ((af[2] ^ bq) ^ bq) || c0059ceM206c.hw == ((af[9] ^ bq) ^ bq)) {
            return;
        }
        c0059ceM206c.hw = (af[2] ^ bq) ^ bq;
    }

    private static void by() {
        af = new int[11];
        af[0] = "  ".length();
        af[1] = ((37 ^ 79) ^ (155 ^ 198)) & (((((84 + 45) - 71) + 111) ^ (((116 + 41) - 92) + 93)) ^ (-" ".length()));
        af[2] = " ".length();
        af[3] = 11 ^ 14;
        af[4] = 61 ^ 57;
        af[5] = 119 ^ 75;
        af[6] = (137 ^ 149) ^ (181 ^ 166);
        af[7] = (170 ^ 146) ^ (146 ^ 154);
        af[8] = -" ".length();
        af[9] = (13 ^ 67) ^ (46 ^ 102);
        af[10] = (-((-24706) & 30377)) & (-9) & 574930607;
    }

    public static void c(cO cOVar) {
        if (cOVar != null) {
            c(cOVar.dS, cOVar.dY);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void c(int i, int i2) {
        C0059ce c0059ceM206c = C0059ce.m206c();
        if (i == bo && i2 == bp && c0059ceM206c.f320R.size() > 0) {
            return;
        }
        cT cTVarM31a = C0000a.m31a(c0059ceM206c.gV, c0059ceM206c.gq, i, i2);
        if (cTVarM31a == null || cTVarM31a.size() <= 0) {
            C0075cu.b.e(Y.b("#\u001d\u009a\t\u000fE\u0006\u0083\u0005U\u001a\u000fọ\u001cRžǘẨ\u0000\u0000HŴ\u001bN"), (af[1] ^ bq) ^ bq);
            c0059ceM206c.f232a = new cR(i, i2);
            an = (af[1] ^ bq) ^ bq;
            return;
        }
        bo = i;
        bp = i2;
        bo();
        if (cTVarM31a.size() > ((af[0] ^ bq) ^ bq)) {
            int i3 = (af[1] ^ bq) ^ bq;
            while (i3 < cTVarM31a.size() - ((af[0] ^ bq) ^ bq)) {
                cR cRVar = (cR) cTVarM31a.elementAt(i3);
                cR cRVar2 = (cR) cTVarM31a.elementAt(i3 + ((af[0] ^ bq) ^ bq));
                if (C0000a.a(cRVar.bC, cRVar.bH, cRVar2.bC, cRVar2.bH)) {
                    cTVarM31a.removeElementAt(i3 + ((af[2] ^ bq) ^ bq));
                } else {
                    i3++;
                }
            }
        }
        for (int i4 = (af[1] ^ bq) ^ bq; i4 < cTVarM31a.size(); i4++) {
            cR cRVar3 = (cR) cTVarM31a.elementAt(i4);
            c0059ceM206c.f320R.addElement(cRVar3);
            e.addElement(cRVar3);
            d.addElement(cRVar3);
        }
        if (c0059ceM206c.hw == ((af[2] ^ bq) ^ bq) || c0059ceM206c.hw == ((af[3] ^ bq) ^ bq) || c0059ceM206c.hw == ((af[4] ^ bq) ^ bq)) {
            c0059ceM206c.hw = (af[0] ^ bq) ^ bq;
        }
        an = (af[2] ^ bq) ^ bq;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void bo() {
        bo = (af[8] ^ bq) ^ bq;
        bp = (af[8] ^ bq) ^ bq;
        e.removeAllElements();
        d.removeAllElements();
        C0059ce.m206c().f320R.removeAllElements();
        an = (af[1] ^ bq) ^ bq;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean] */
    static {
        by();
        e = new cT(Y.b("\f\u0007\u000f\u00108\u0004\u0006\u0007"));
        d = new cT(Y.b("\u001b\u0001\u000f\u0015\u001c5\u0013\u001b\u0000"));
        an = af[1];
        bq = af[10];
    }
}
