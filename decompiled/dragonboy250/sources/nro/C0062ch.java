package nro;

/* JADX INFO: renamed from: nro.ch, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/ch.class */
public final class C0062ch implements InterfaceC0076cv {

    /* JADX INFO: renamed from: do, reason: not valid java name */
    public int f323do;
    public long ac;
    public String gv;
    public int dm;
    public byte ak;
    public static cT S;
    public int bB;
    private static int[] dL;
    public byte ae;
    public int hS;
    public static final int hT;
    public int bH;
    public String[] aa;
    public String[] ab;
    public int hU;

    public static void a(C0062ch c0062ch, int i, boolean z) {
        for (int i2 = (dL[0] ^ hT) ^ hT; i2 < S.size(); i2++) {
            C0062ch c0062ch2 = (C0062ch) S.elementAt(i2);
            if (c0062ch2.hS == c0062ch.hS) {
                S.removeElement(c0062ch2);
                if (z) {
                    S.insertElementAt(c0062ch, (dL[0] ^ hT) ^ hT);
                    return;
                } else {
                    S.insertElementAt(c0062ch, i2);
                    return;
                }
            }
            if (c0062ch2.dm != 0 && c0062ch2.hU == c0062ch2.dm) {
                S.removeElement(c0062ch2);
            }
        }
        if (i == ((dL[1] ^ hT) ^ hT)) {
            S.addElement(c0062ch);
        } else {
            S.insertElementAt(c0062ch, (dL[0] ^ hT) ^ hT);
        }
        if (S.size() > ((dL[2] ^ hT) ^ hT)) {
            S.removeElementAt(S.size() - ((dL[3] ^ hT) ^ hT));
        }
    }

    private static void gT() {
        dL = new int[8];
        dL[0] = ((181 ^ 143) ^ (138 ^ 181)) & (((22 ^ 86) ^ (83 ^ 22)) ^ (-" ".length()));
        dL[1] = -" ".length();
        dL[2] = (125 ^ 73) ^ (170 ^ 138);
        dL[3] = " ".length();
        dL[4] = "  ".length();
        dL[5] = "   ".length();
        dL[6] = (((9 + 73) - 12) + 86) ^ (((115 + 131) - 131) + 36);
        dL[7] = (-((-9349) & 30117)) & (-1109) & 574946804;
    }

    public final void gU() {
        if (this.ac != 0) {
            this.f323do = (int) ((System.currentTimeMillis() / 1000) - this.ac);
        }
    }

    public final void f(aA aAVar, int i, int i2) {
        C0026az c0026az = C0026az.a;
        if (this.ak == 0) {
            c0026az = C0026az.B;
        } else if (this.ak == ((dL[3] ^ hT) ^ hT)) {
            c0026az = C0026az.q;
        } else if (this.ak == ((dL[4] ^ hT) ^ hT)) {
            c0026az = C0026az.t;
        }
        if (this.bH == 0) {
            c0026az.b(aAVar, this.gv, i + ((dL[5] ^ hT) ^ hT), i2 + ((dL[3] ^ hT) ^ hT), (dL[0] ^ hT) ^ hT);
            if (this.ae == 0) {
                C0026az.A.b(aAVar, new StringBuffer().append(this.aa[(dL[0] ^ hT) ^ hT]).append(this.aa.length > ((dL[3] ^ hT) ^ hT) ? Y.b("F[@") : "").toString(), i + ((dL[5] ^ hT) ^ hT), i2 + ((dL[6] ^ hT) ^ hT), (dL[0] ^ hT) ^ hT);
            } else {
                C0026az.e.b(aAVar, new StringBuffer().append(this.aa[(dL[0] ^ hT) ^ hT]).append(this.aa.length > ((dL[3] ^ hT) ^ hT) ? Y.b("F[@") : "").toString(), i + ((dL[5] ^ hT) ^ hT), i2 + ((dL[6] ^ hT) ^ hT), (dL[0] ^ hT) ^ hT);
            }
            C0026az.A.b(aAVar, new StringBuffer().append(cV.e(this.f323do)).append(Y.b("H")).append(aM.fy).toString(), (i + C0073cs.f345a.cb) - ((dL[5] ^ hT) ^ hT), i2 + ((dL[3] ^ hT) ^ hT), (dL[3] ^ hT) ^ hT);
        }
        if (this.bH == ((dL[3] ^ hT) ^ hT)) {
            c0026az.b(aAVar, new StringBuffer().append(this.gv).append(Y.b("H]")).append(this.hU).append(Y.b("G")).append(this.dm).append(Y.b("A")).toString(), i + ((dL[5] ^ hT) ^ hT), i2 + ((dL[3] ^ hT) ^ hT), (dL[0] ^ hT) ^ hT);
            C0026az.L.b(aAVar, new StringBuffer().append(aM.fM).append(Y.b("H")).append(cV.e(this.f323do)).append(Y.b("H")).append(aM.fy).toString(), i + ((dL[5] ^ hT) ^ hT), i2 + ((dL[6] ^ hT) ^ hT), (dL[0] ^ hT) ^ hT);
        }
        if (this.bH == ((dL[4] ^ hT) ^ hT)) {
            c0026az.b(aAVar, this.gv, i + ((dL[5] ^ hT) ^ hT), i2 + ((dL[3] ^ hT) ^ hT), (dL[0] ^ hT) ^ hT);
            C0026az.L.b(aAVar, aM.bc, i + ((dL[5] ^ hT) ^ hT), i2 + ((dL[6] ^ hT) ^ hT), (dL[0] ^ hT) ^ hT);
        }
    }

    static {
        gT();
        S = new cT(Y.b("\u001eU#\u0002\u001b\u0016\u0013\b\r"));
        hT = dL[7];
    }

    @Override // nro.InterfaceC0076cv
    public final void a(int i, Object obj) {
    }
}
