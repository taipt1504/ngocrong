package nro;

/* JADX INFO: renamed from: nro.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/g.class */
public class C0084g {
    public static boolean i;
    public static int l;
    public static int m;
    public static boolean j;
    public static int n;
    public static long d;
    public static boolean k;
    public static final int o;
    public static int p;
    private static int[] t;

    public static cO b() {
        int iA;
        cO cOVar = null;
        int i2 = (t[6] ^ o) ^ o;
        for (int i3 = (t[3] ^ o) ^ o; i3 < C0075cu.f380ae.size(); i3++) {
            cO cOVar2 = (cO) C0075cu.f380ae.elementAt(i3);
            if (cOVar2.jL != 0 && cOVar2.jL != ((t[0] ^ o) ^ o) && cOVar2.bt > 0 && !cOVar2.dW && i2 > (iA = C0007ag.a(cOVar2.f205do, cOVar2.dq, C0059ce.m206c().gV, C0059ce.m206c().gq))) {
                i2 = iA;
                cOVar = cOVar2;
            }
        }
        return cOVar;
    }

    static {
        v();
        o = t[7];
    }

    private static void v() {
        t = new int[8];
        t[0] = " ".length();
        t[1] = "  ".length();
        t[2] = 131 ^ 132;
        t[3] = ((151 ^ 197) ^ " ".length()) & (((((211 + 167) - 233) + 90) ^ (((30 + 46) - (-10)) + 98)) ^ (-" ".length()));
        t[4] = 51 ^ 38;
        t[5] = (195 ^ 191) ^ (238 ^ 154);
        t[6] = (-((-8841) & 31481)) & (-129) & 32767;
        t[7] = (-((-2437) & 24045)) & (-513) & 574947048;
    }

    public static void w() {
        C0059ce.m206c().gq -= (t[0] ^ o) ^ o;
        C0014an.a().dJ();
        C0059ce.m206c().gq += (t[0] ^ o) ^ o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void x() {
        try {
            if (i && C0075cu.f380ae.size() != 0) {
                i = (t[3] ^ o) ^ o;
                switch (l) {
                    case 0:
                        cT cTVar = new cT("");
                        cTVar.addElement(b());
                        C0014an.a().a(cTVar, new cT(""), (t[0] ^ o) ^ o);
                        break;
                    case 1:
                        if (C0059ce.m206c().f251at != ((t[5] ^ o) ^ o)) {
                            C0014an.a().d(((t[0] ^ o) ^ o) == true ? (byte) 1 : (byte) 0, ((t[5] ^ o) ^ o) == true ? (byte) 1 : (byte) 0);
                        }
                        C0014an.a().a(new cT(""), a(), (t[1] ^ o) ^ o);
                        break;
                    case 2:
                        if (C0059ce.m206c().f251at != ((t[5] ^ o) ^ o)) {
                            C0014an.a().d(((t[0] ^ o) ^ o) == true ? (byte) 1 : (byte) 0, ((t[5] ^ o) ^ o) == true ? (byte) 1 : (byte) 0);
                        }
                        cT cTVar2 = new cT("");
                        cTVar2.addElement(C0075cu.a(-C0059ce.m206c().hf));
                        C0014an.a().a(new cT(""), cTVar2, (t[1] ^ o) ^ o);
                        break;
                }
            }
        } catch (Exception e) {
        }
    }

    public static void y() {
        if (C0073cs.cl <= ((t[1] ^ o) ^ o) * C0002ab.cW) {
            C0073cs.f345a.f89a[(t[4] ^ o) ^ o] = aM.q;
            C0073cs.f345a.cj();
            C0073cs.f345a.bY();
            return;
        }
        C0002ab c0002ab = new C0002ab();
        C0073cs.b = c0002ab;
        String[][][] strArr = c0002ab.f89a;
        int i2 = (t[2] ^ o) ^ o;
        String[][] strArr2 = new String[(t[0] ^ o) ^ o][];
        int i3 = (t[3] ^ o) ^ o;
        String[] strArr3 = new String[(t[0] ^ o) ^ o];
        strArr3[(t[3] ^ o) ^ o] = "";
        strArr2[i3] = strArr3;
        strArr[i2] = strArr2;
        C0073cs.b.cE();
        C0073cs.b.bY();
        C0073cs.f345a.cj();
        C0073cs.f345a.bY();
    }

    public static cT a() {
        cT cTVar = new cT("");
        cTVar.addElement(C0059ce.m206c());
        return cTVar;
    }

    public static void z() {
        try {
            if (!k || C0085h.m || C0023aw.f175h != p || E.d()) {
                return;
            }
            if (System.currentTimeMillis() - d >= 600) {
                d = System.currentTimeMillis();
                C0059ce.m206c().gV = m;
                C0059ce.m206c().gq = n;
                C0014an.a().dJ();
            }
        } catch (Exception e) {
        }
    }
}
