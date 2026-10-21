package nro;

import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cM.class */
public final class cM {
    public int di;
    public boolean dT;
    public int dy;
    private static int[] fn;
    public boolean[] g;
    public int dS;
    public boolean cP;
    public static Image t;
    public int cl;
    public static int dn;
    public int bF;
    public static Image j;
    public static int[] bc;
    public int bB;
    public int cJ;
    public static final int jJ;
    public int dY;
    public cT u;
    public boolean bn;
    public int dI;
    public static int dm;
    public static int bV;
    public boolean cN;
    public int bD;
    public boolean bl;
    public int dA;
    public int dU;
    public int bH;

    /* JADX INFO: renamed from: do, reason: not valid java name */
    public static int f201do;
    public boolean aJ;

    /* JADX INFO: renamed from: dS, reason: collision with other field name */
    public boolean f202dS;
    public C0063ci X = new C0063ci(aM.co, (fn[0] ^ jJ) ^ jJ);
    public C0063ci Y = new C0063ci(aM.aL, (fn[0] ^ jJ) ^ jJ, C0073cs.cl - ((fn[1] ^ jJ) ^ jJ), (C0073cs.dj - aB.ey) + ((fn[2] ^ jJ) ^ jJ));
    public C0063ci B = null;

    /* JADX INFO: renamed from: dY, reason: collision with other field name */
    public int[] f200dY = new int[(fn[3] ^ jJ) ^ jJ];

    public final void b(cT cTVar, int i, int i2) {
        c(cTVar);
        this.bB = i;
        this.bF = i2;
        while (this.bF + this.cJ > C0073cs.dj) {
            this.bF -= (fn[4] ^ jJ) ^ jJ;
        }
    }

    private static void hX() {
        fn = new int[25];
        fn[0] = ((2 ^ 27) ^ (126 ^ 7)) & (((((12 + 66) - 43) + 182) ^ (((123 + 96) - 112) + 78)) ^ (-" ".length()));
        fn[1] = 110 ^ 41;
        fn[2] = " ".length();
        fn[3] = "   ".length();
        fn[4] = "  ".length();
        fn[5] = 49 ^ 13;
        fn[6] = 109 ^ 103;
        fn[7] = (239 ^ 131) ^ (205 ^ 186);
        fn[8] = 82 ^ 96;
        fn[9] = -" ".length();
        fn[10] = 155 ^ 159;
        fn[11] = (((38 + 120) - 72) + 66) ^ (((117 + 103) - 181) + 105);
        fn[12] = 6 ^ 0;
        fn[13] = (84 ^ 55) ^ (251 ^ 157);
        fn[14] = (((103 + 102) - 98) + 29) ^ (((12 + 28) - (-34)) + 58);
        fn[15] = (((29 + 44) - (-68)) + 30) ^ (((56 + 97) - 152) + 165);
        fn[16] = -((-((-18849) & 32179)) & (-1) & 14330);
        fn[17] = (243 ^ 160) ^ (57 ^ 126);
        fn[18] = -(97 ^ 107);
        fn[19] = (203 ^ 167) ^ (162 ^ 170);
        fn[20] = (28 ^ 121) ^ (109 ^ 6);
        fn[21] = (61 ^ 114) ^ (41 ^ 111);
        fn[22] = -((251 ^ 142) ^ (89 ^ 72));
        fn[23] = 71 ^ 72;
        fn[24] = (-22062) & 574946989;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void hY() {
        C0063ci c0063ci;
        C0063ci c0063ci2;
        if (this.cl != 0 && !this.bl) {
            int i = dm + (this.cl / ((fn[19] ^ jJ) ^ jJ));
            dm = i;
            if (i < 0) {
                dm = (fn[0] ^ jJ) ^ jJ;
            } else if (dm > bV) {
                dm = bV;
            } else {
                dn = dm;
            }
            this.cl = (this.cl * ((fn[21] ^ jJ) ^ jJ)) / ((fn[6] ^ jJ) ^ jJ);
            if (this.cl < ((fn[19] ^ jJ) ^ jJ) && this.cl > ((fn[22] ^ jJ) ^ jJ)) {
                this.cl = (fn[0] ^ jJ) ^ jJ;
            }
        }
        if (dn != dm && !this.bl) {
            this.dA = (dm - dn) << ((fn[4] ^ jJ) ^ jJ);
            this.dy += this.dA;
            dn += this.dy >> ((fn[10] ^ jJ) ^ jJ);
            this.dy &= (fn[23] ^ jJ) ^ jJ;
        }
        if (this.dT) {
            this.bD += (fn[2] ^ jJ) ^ jJ;
            for (int i2 = (fn[0] ^ jJ) ^ jJ; i2 < bc.length; i2++) {
                bc[i2] = C0073cs.dj;
            }
            if (bc[bc.length - ((fn[2] ^ jJ) ^ jJ)] >= C0073cs.dj) {
                this.bD = (fn[0] ^ jJ) ^ jJ;
                this.dT = (fn[0] ^ jJ) ^ jJ;
                this.aJ = (fn[0] ^ jJ) ^ jJ;
                cB.bZ();
                if (this.f202dS) {
                    C0073cs.f345a.f81a = null;
                    C0059ce.e = null;
                    if (C0073cs.b != null && C0073cs.b.f81a != null) {
                        C0073cs.b.f81a = null;
                    }
                } else if (this.cN) {
                    C0073cs.f345a.f81a = null;
                    if (C0073cs.b != null && C0073cs.b.f81a != null) {
                        C0073cs.b.f81a = null;
                    }
                    if (this.bH >= 0 && (c0063ci = (C0063ci) this.u.elementAt(this.bH)) != null) {
                        aY.a();
                        c0063ci.gW();
                    }
                }
            }
        } else {
            this.bD += (fn[2] ^ jJ) ^ jJ;
            for (int i3 = (fn[0] ^ jJ) ^ jJ; i3 < bc.length; i3++) {
                bc[i3] = this.bF;
            }
            if (bc[bc.length - ((fn[2] ^ jJ) ^ jJ)] <= this.bF) {
                this.bD = (fn[0] ^ jJ) ^ jJ;
            }
        }
        if (f201do != 0) {
            int i4 = f201do >> ((fn[2] ^ jJ) ^ jJ);
            f201do = i4;
            if (i4 < 0) {
                f201do = (fn[0] ^ jJ) ^ jJ;
            }
        }
        if (k() || this.dU <= 0) {
            return;
        }
        this.dU -= (fn[2] ^ jJ) ^ jJ;
        if (this.dU == 0) {
            if (this.bH >= 0 && !this.g[this.bH]) {
                this.dT = (fn[2] ^ jJ) ^ jJ;
                this.cN = (fn[2] ^ jJ) ^ jJ;
                C0073cs.f345a.f81a = null;
            } else {
                cB.bZ();
                if (this.bH < 0 || (c0063ci2 = (C0063ci) this.u.elementAt(this.bH)) == null) {
                    return;
                }
                c0063ci2.gW();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(cT cTVar) {
        if (this.aJ) {
            return;
        }
        this.dT = (fn[0] ^ jJ) ^ jJ;
        this.cN = (fn[0] ^ jJ) ^ jJ;
        this.f202dS = (fn[0] ^ jJ) ^ jJ;
        this.bD = (fn[0] ^ jJ) ^ jJ;
        if (cTVar.size() == ((fn[2] ^ jJ) ^ jJ)) {
            this.bH = (fn[0] ^ jJ) ^ jJ;
            C0063ci c0063ci = (C0063ci) cTVar.elementAt((fn[0] ^ jJ) ^ jJ);
            if (c0063ci != null && c0063ci.f326a.equals(aM.cr)) {
                c0063ci.gW();
                this.aJ = (fn[0] ^ jJ) ^ jJ;
                cB.Z();
                return;
            }
        }
        aY.a();
        this.g = new boolean[cTVar.size()];
        for (int i = (fn[0] ^ jJ) ^ jJ; i < this.g.length; i++) {
            this.g[i] = ((fn[0] ^ jJ) ^ jJ) == true ? 1 : 0;
        }
        this.bn = (fn[0] ^ jJ) ^ jJ;
        aE.c = null;
        AbstractC0045br.F.removeAllElements();
        AbstractC0045br.B.removeAllElements();
        cB.bZ();
        if (cTVar.size() != 0) {
            this.u = cTVar;
            this.di = (fn[5] ^ jJ) ^ jJ;
            this.cJ = (fn[5] ^ jJ) ^ jJ;
            for (int i2 = (fn[0] ^ jJ) ^ jJ; i2 < cTVar.size(); i2++) {
                C0063ci c0063ci2 = (C0063ci) cTVar.elementAt(i2);
                c0063ci2.br = (fn[0] ^ jJ) ^ jJ;
                C0026az.N.d(c0063ci2.f326a);
                c0063ci2.Y = C0026az.N.a(c0063ci2.f326a, this.di - ((fn[6] ^ jJ) ^ jJ));
            }
            bc = new int[cTVar.size()];
            this.bB = (C0073cs.cl - (cTVar.size() * this.di)) / ((fn[4] ^ jJ) ^ jJ);
            if (this.bB <= 0) {
                this.bB = (fn[2] ^ jJ) ^ jJ;
            }
            this.bF = ((C0073cs.dj - this.cJ) - (C0001aa.bC + ((fn[2] ^ jJ) ^ jJ))) - ((fn[2] ^ jJ) ^ jJ);
            if (C0073cs.cS) {
                this.bF -= (fn[3] ^ jJ) ^ jJ;
            }
            this.bF += (fn[7] ^ jJ) ^ jJ;
            for (int i3 = (fn[0] ^ jJ) ^ jJ; i3 < bc.length; i3++) {
                bc[i3] = C0073cs.dj;
            }
            this.aJ = (fn[2] ^ jJ) ^ jJ;
            this.bH = (fn[0] ^ jJ) ^ jJ;
            int size = (this.u.size() * this.di) - C0073cs.cl;
            bV = size;
            if (size < 0) {
                bV = (fn[0] ^ jJ) ^ jJ;
            }
            dm = (fn[0] ^ jJ) ^ jJ;
            dn = (fn[0] ^ jJ) ^ jJ;
            f201do = (fn[8] ^ jJ) ^ jJ;
            this.dS = (cTVar.size() * this.di) - ((fn[2] ^ jJ) ^ jJ);
            if (this.dS > C0073cs.cl - ((fn[4] ^ jJ) ^ jJ)) {
                this.dS = C0073cs.cl - ((fn[4] ^ jJ) ^ jJ);
            }
            if (C0073cs.cS) {
                this.bH = (fn[9] ^ jJ) ^ jJ;
            }
        }
    }

    public final void ak(aA aAVar) {
        if (C0075cu.m227a().cI && C0075cu.m227a().f425dM) {
            return;
        }
        aAVar.g(-aAVar.l(), -aAVar.p());
        aAVar.g(-dn, (fn[0] ^ jJ) ^ jJ);
        for (int i = (fn[0] ^ jJ) ^ jJ; i < this.u.size(); i++) {
            if (i == this.bH) {
                aAVar.a(j, this.bB + (i * this.di) + ((fn[2] ^ jJ) ^ jJ), bc[i] + ((fn[2] ^ jJ) ^ jJ), (fn[0] ^ jJ) ^ jJ);
            } else {
                aAVar.a(t, this.bB + (i * this.di) + ((fn[2] ^ jJ) ^ jJ), bc[i] + ((fn[2] ^ jJ) ^ jJ), (fn[0] ^ jJ) ^ jJ);
            }
            C0063ci c0063ci = (C0063ci) this.u.elementAt(i);
            String[] strArr = c0063ci.Y;
            String[] strArr2 = strArr;
            if (strArr == null) {
                String[] strArr3 = new String[(fn[2] ^ jJ) ^ jJ];
                strArr3[(fn[0] ^ jJ) ^ jJ] = ((C0063ci) this.u.elementAt(i)).f326a;
                strArr2 = strArr3;
            }
            int length = bc[i] + ((this.cJ - (strArr2.length * ((fn[20] ^ jJ) ^ jJ))) / ((fn[4] ^ jJ) ^ jJ)) + ((fn[2] ^ jJ) ^ jJ);
            for (int i2 = (fn[0] ^ jJ) ^ jJ; i2 < strArr2.length; i2++) {
                if (i == this.bH) {
                    C0026az.t.b(aAVar, strArr2[i2], this.bB + (i * this.di) + (this.di / ((fn[4] ^ jJ) ^ jJ)), length + (i2 * ((fn[20] ^ jJ) ^ jJ)), (fn[4] ^ jJ) ^ jJ);
                } else if (c0063ci.aJ) {
                    C0026az.B.b(aAVar, strArr2[i2], this.bB + (i * this.di) + (this.di / ((fn[4] ^ jJ) ^ jJ)), length + (i2 * ((fn[20] ^ jJ) ^ jJ)), (fn[4] ^ jJ) ^ jJ);
                } else {
                    C0026az.a.b(aAVar, strArr2[i2], this.bB + (i * this.di) + (this.di / ((fn[4] ^ jJ) ^ jJ)), length + (i2 * ((fn[20] ^ jJ) ^ jJ)), (fn[4] ^ jJ) ^ jJ);
                }
            }
        }
        aAVar.g(-aAVar.l(), -aAVar.p());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hZ() {
        C0073cs.f350a.aJ = (fn[0] ^ jJ) ^ jJ;
        C0073cs.f345a.aJ = (fn[0] ^ jJ) ^ jJ;
        C0073cs.b.aJ = (fn[0] ^ jJ) ^ jJ;
        aE.c = null;
        aE.b = null;
        aE.f45b = null;
        AbstractC0045br.F.removeAllElements();
        AbstractC0045br.B.removeAllElements();
        C0059ce.cs = (fn[0] ^ jJ) ^ jJ;
        C0059ce.ca = (fn[0] ^ jJ) ^ jJ;
        C0005ae.f146s.removeAllElements();
        C0075cu.m227a().iT = (fn[0] ^ jJ) ^ jJ;
        C0073cs.dg();
    }

    static {
        hX();
        t = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u0010\u001b%\u0010\u0000\u0012YK\u0002\u0001\u000f"));
        j = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u0010\u001b%\u0010\u0000\u0012ZK\u0002\u0001\u000f"));
        jJ = fn[24];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean k() {
        return ((this.dT || bc[bc.length - ((fn[2] ^ jJ) ^ jJ)] <= this.bF) && (!this.dT || bc[bc.length - ((fn[2] ^ jJ) ^ jJ)] >= C0073cs.dj)) ? (fn[0] ^ jJ) ^ jJ : (fn[2] ^ jJ) ^ jJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(cT cTVar, int i) {
        c(cTVar);
        this.bn = (fn[2] ^ jJ) ^ jJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ia() {
        if ((C0075cu.m227a().cI && C0075cu.m227a().f425dM) || !this.aJ || k()) {
            return;
        }
        int i = (fn[0] ^ jJ) ^ jJ;
        if (C0073cs.e[(fn[4] ^ jJ) ^ jJ] || C0073cs.e[(fn[10] ^ jJ) ^ jJ]) {
            i = (fn[2] ^ jJ) ^ jJ;
            this.bH -= (fn[2] ^ jJ) ^ jJ;
            if (this.bH < 0) {
                this.bH = this.u.size() - ((fn[2] ^ jJ) ^ jJ);
            }
        } else if (C0073cs.e[(fn[11] ^ jJ) ^ jJ] || C0073cs.e[(fn[12] ^ jJ) ^ jJ]) {
            i = (fn[2] ^ jJ) ^ jJ;
            this.bH += (fn[2] ^ jJ) ^ jJ;
            if (this.bH > this.u.size() - ((fn[2] ^ jJ) ^ jJ)) {
                this.bH = (fn[0] ^ jJ) ^ jJ;
            }
        } else if (C0073cs.e[(fn[13] ^ jJ) ^ jJ]) {
            this.dU = (fn[4] ^ jJ) ^ jJ;
        } else if (C0073cs.e[(fn[14] ^ jJ) ^ jJ] && !C0075cu.m227a().H()) {
            if (k()) {
                return;
            }
            if (this.X.bD <= 0) {
                this.dU = (fn[4] ^ jJ) ^ jJ;
            }
            aY.a();
        } else if (!C0075cu.m227a().H() && !this.bn && (C0073cs.e[(fn[15] ^ jJ) ^ jJ] || aB.a(this.Y))) {
            if (k()) {
                return;
            }
            if (!this.f202dS) {
                this.f202dS = (fn[2] ^ jJ) ^ jJ;
            }
            this.dT = (fn[2] ^ jJ) ^ jJ;
            aY.a();
        }
        if (i == ((fn[2] ^ jJ) ^ jJ)) {
            int i2 = ((this.bH * this.di) + this.di) - (C0073cs.cl / ((fn[4] ^ jJ) ^ jJ));
            dm = i2;
            if (i2 > bV) {
                dm = bV;
            }
            if (dm < 0) {
                dm = (fn[0] ^ jJ) ^ jJ;
            }
            if (this.bH == this.u.size() - ((fn[2] ^ jJ) ^ jJ) || this.bH == 0) {
                dn = dm;
            }
        }
        int i3 = (fn[2] ^ jJ) ^ jJ;
        if (C0073cs.f345a.f81a != null && C0073cs.f345a.f81a.bm) {
            if (C0073cs.c(C0073cs.f345a.f81a.bD, (fn[0] ^ jJ) ^ jJ, C0073cs.f345a.f81a.bC + ((fn[4] ^ jJ) ^ jJ), C0073cs.f345a.f81a.di)) {
                i3 = (fn[0] ^ jJ) ^ jJ;
                C0073cs.f345a.f81a.ev();
            } else {
                i3 = (fn[2] ^ jJ) ^ jJ;
            }
        }
        if (!this.bn && C0073cs.aC && !C0073cs.b(this.bB, this.bF, this.dS, this.cJ) && !this.bl && !C0075cu.m227a().H() && i3 == ((fn[2] ^ jJ) ^ jJ)) {
            if (k()) {
                return;
            }
            int i4 = (fn[0] ^ jJ) ^ jJ;
            this.dI = i4;
            this.dY = i4;
            this.bl = (fn[0] ^ jJ) ^ jJ;
            C0073cs.cC();
            this.dT = (fn[2] ^ jJ) ^ jJ;
            this.f202dS = (fn[2] ^ jJ) ^ jJ;
            aY.a();
            return;
        }
        if (C0073cs.bg) {
            if (!this.bl && C0073cs.b(this.bB, this.bF, this.dS, this.cJ)) {
                for (int i5 = (fn[0] ^ jJ) ^ jJ; i5 < this.f200dY.length; i5++) {
                    this.f200dY[(fn[0] ^ jJ) ^ jJ] = C0073cs.dP;
                }
                this.dI = C0073cs.dP;
                this.bl = (fn[2] ^ jJ) ^ jJ;
                this.cP = this.cl != 0 ? (fn[2] ^ jJ) ^ jJ : (fn[0] ^ jJ) ^ jJ;
                this.cl = (fn[0] ^ jJ) ^ jJ;
            } else if (this.bl) {
                this.dY += (fn[2] ^ jJ) ^ jJ;
                if (this.dY > ((fn[13] ^ jJ) ^ jJ) && this.dI == C0073cs.dP && !this.cP) {
                    this.dI = (fn[16] ^ jJ) ^ jJ;
                    this.bH = ((dm + C0073cs.dP) - this.bB) / this.di;
                }
                int i6 = C0073cs.dP - this.f200dY[(fn[0] ^ jJ) ^ jJ];
                int i7 = i6;
                if (i6 != 0 && this.bH != ((fn[9] ^ jJ) ^ jJ)) {
                    this.bH = (fn[9] ^ jJ) ^ jJ;
                }
                for (int length = this.f200dY.length - ((fn[2] ^ jJ) ^ jJ); length > 0; length--) {
                    this.f200dY[length] = this.f200dY[length - ((fn[2] ^ jJ) ^ jJ)];
                }
                this.f200dY[(fn[0] ^ jJ) ^ jJ] = C0073cs.dP;
                int i8 = dm - i7;
                dm = i8;
                if (i8 < 0) {
                    dm = (fn[0] ^ jJ) ^ jJ;
                }
                if (dm > bV) {
                    dm = bV;
                }
                if (dn < 0 || dn > bV) {
                    i7 /= (fn[4] ^ jJ) ^ jJ;
                }
                dn -= i7;
            }
        }
        if (C0073cs.aC && this.bl) {
            int i9 = C0073cs.dP - this.f200dY[(fn[0] ^ jJ) ^ jJ];
            C0073cs.aC = (fn[0] ^ jJ) ^ jJ;
            if (C0007ag.j(i9) < ((fn[17] ^ jJ) ^ jJ) && C0007ag.j(C0073cs.dP - this.dI) < ((fn[17] ^ jJ) ^ jJ) && !this.cP) {
                this.cl = (fn[0] ^ jJ) ^ jJ;
                dm = dn;
                this.dI = (fn[16] ^ jJ) ^ jJ;
                this.bH = ((dm + C0073cs.dP) - this.bB) / this.di;
                this.dY = (fn[0] ^ jJ) ^ jJ;
                this.dU = (fn[6] ^ jJ) ^ jJ;
            } else if (this.bH != ((fn[9] ^ jJ) ^ jJ) && this.dY > ((fn[13] ^ jJ) ^ jJ)) {
                this.dY = (fn[0] ^ jJ) ^ jJ;
                this.dU = (fn[2] ^ jJ) ^ jJ;
            } else if (this.bH == ((fn[9] ^ jJ) ^ jJ) && !this.cP) {
                if (dn < 0) {
                    dm = (fn[0] ^ jJ) ^ jJ;
                } else if (dn > bV) {
                    dm = bV;
                } else {
                    int i10 = (C0073cs.dP - this.f200dY[(fn[0] ^ jJ) ^ jJ]) + (this.f200dY[(fn[0] ^ jJ) ^ jJ] - this.f200dY[(fn[2] ^ jJ) ^ jJ]) + (this.f200dY[(fn[2] ^ jJ) ^ jJ] - this.f200dY[(fn[4] ^ jJ) ^ jJ]);
                    this.cl = (-(i10 > ((fn[6] ^ jJ) ^ jJ) ? (fn[6] ^ jJ) ^ jJ : i10 < ((fn[18] ^ jJ) ^ jJ) ? (fn[18] ^ jJ) ^ jJ : (fn[0] ^ jJ) ^ jJ)) * ((fn[19] ^ jJ) ^ jJ);
                }
            }
            this.bl = (fn[0] ^ jJ) ^ jJ;
            this.dY = (fn[0] ^ jJ) ^ jJ;
            C0073cs.aC = (fn[0] ^ jJ) ^ jJ;
        }
        C0073cs.cE();
        C0073cs.cu();
    }
}
