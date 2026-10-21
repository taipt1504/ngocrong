package nro;

/* JADX INFO: renamed from: nro.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/h.class */
public class C0085h {
    public static boolean l;
    public static int q;
    public static int r;
    public static int s;
    public static int[] u;
    public static cF[] a;
    public static boolean m;
    public static final int t;
    private static int[] v;

    public static int a(short s2) {
        int i = (v[0] ^ t) ^ t;
        cE[] cEVarArr = C0059ce.m206c().f233a;
        if (cEVarArr != null) {
            for (int i2 = (v[0] ^ t) ^ t; i2 < cEVarArr.length; i2++) {
                if (cEVarArr[i2] != null && cEVarArr[i2].a.O == s2) {
                    i += cEVarArr[i2].jw;
                }
            }
        }
        return i;
    }

    public static void A() {
        for (int i = (v[0] ^ t) ^ t; i < q - ((v[2] ^ t) ^ t); i++) {
            for (int i2 = i + ((v[2] ^ t) ^ t); i2 < q; i2++) {
                if (a(a[i]) < a(a[i2])) {
                    cF cFVar = a[i];
                    a[i] = a[i2];
                    a[i2] = cFVar;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void B() {
        if (!m) {
            q = (v[0] ^ t) ^ t;
            for (int i = (v[0] ^ t) ^ t; i < C0075cu.ad.size(); i++) {
                cF cFVar = (cF) C0075cu.ad.elementAt(i);
                if (cFVar != null && a(cFVar) <= E.aD) {
                    int i2 = (v[0] ^ t) ^ t;
                    if (E.m == 0) {
                        if ((cFVar.jx == C0059ce.m206c().hf || cFVar.jx == ((v[1] ^ t) ^ t)) && !cE.h(String.valueOf((int) cFVar.a.O))) {
                            i2 = (v[2] ^ t) ^ t;
                        }
                    } else if (E.m == ((v[2] ^ t) ^ t) && ((cFVar.jx == C0059ce.m206c().hf || cFVar.jx == ((v[1] ^ t) ^ t)) && cE.i(String.valueOf((int) cFVar.a.O)) && a(cFVar.a.O) < ((v[3] ^ t) ^ t))) {
                        i2 = (v[2] ^ t) ^ t;
                    }
                    if (i2 != 0) {
                        a[q] = cFVar;
                        u[q] = (v[0] ^ t) ^ t;
                        q += (v[2] ^ t) ^ t;
                        if (q >= ((v[4] ^ t) ^ t)) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            if (q > 0) {
                s = C0059ce.m206c().gV;
                r = C0059ce.m206c().gq;
                A();
                m = (v[2] ^ t) ^ t;
            }
        }
        if (m && q > 0) {
            cF cFVar2 = a[q - ((v[2] ^ t) ^ t)];
            if (!C0075cu.ad.contains(cFVar2) || u[q - ((v[2] ^ t) ^ t)] > ((v[5] ^ t) ^ t)) {
                q -= (v[2] ^ t) ^ t;
                return;
            }
            if (E.m == ((v[2] ^ t) ^ t) && cE.i(String.valueOf((int) cFVar2.a.O)) && a(cFVar2.a.O) >= ((v[3] ^ t) ^ t)) {
                q -= (v[2] ^ t) ^ t;
                return;
            }
            if (a(cFVar2) > ((v[6] ^ t) ^ t)) {
                if (E.f == 0) {
                    C0059ce.m206c().f232a = new cR(cFVar2.bC, cFVar2.bH);
                } else if (E.f == ((v[2] ^ t) ^ t)) {
                    E.a(cFVar2.bC, cFVar2.bH);
                } else if (E.f == ((v[7] ^ t) ^ t)) {
                    Q.c(cFVar2.bC, cFVar2.bH);
                }
            }
            C0014an.a().A(cFVar2.jz);
            int[] iArr = u;
            int i3 = q - ((v[2] ^ t) ^ t);
            iArr[i3] = iArr[i3] + ((v[2] ^ t) ^ t);
        }
        if (!m || q > 0) {
            return;
        }
        m = (v[0] ^ t) ^ t;
        if (C0086i.o) {
            return;
        }
        if (E.f == ((v[7] ^ t) ^ t)) {
            Q.c(s, r);
        } else {
            E.a(s, r);
        }
    }

    static {
        C();
        a = new cF[v[4]];
        u = new int[v[4]];
        t = v[8];
    }

    public static int a(cF cFVar) {
        return (int) Math.sqrt(((C0059ce.m206c().gV - cFVar.bC) * (C0059ce.m206c().gV - cFVar.bC)) + ((C0059ce.m206c().gq - cFVar.bH) * (C0059ce.m206c().gq - cFVar.bH)));
    }

    private static void C() {
        v = new int[9];
        v[0] = (176 ^ 131) & ((167 ^ 148) ^ (-1));
        v[1] = -" ".length();
        v[2] = " ".length();
        v[3] = (55 ^ 47) ^ (77 ^ 54);
        v[4] = 58 ^ 94;
        v[5] = (80 ^ 49) ^ (3 ^ 80);
        v[6] = 145 ^ 148;
        v[7] = "  ".length();
        v[8] = (-((-8428) & 29951)) & (-293) & 574946743;
    }
}
