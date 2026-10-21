package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/aV.class */
public final class aV {
    public C0059ce g;
    public int cJ;
    public int bD;
    public static final int eX;
    public int bu;
    private static int[] cd;
    public int dn;
    public C0067cm b;
    public C0018ar a;
    public int dm;
    public int cu;
    public int di;
    public cT v = new cT(Y.b("\u001e1/5<6"));
    public int bV = (cd[0] ^ eX) ^ eX;

    /* JADX INFO: renamed from: do, reason: not valid java name */
    public int f69do = (cd[0] ^ eX) ^ eX;
    public boolean bd = (cd[0] ^ eX) ^ eX;
    public boolean be = (cd[1] ^ eX) ^ eX;

    public final void S(aA aAVar) {
        if (this.be) {
            int iD = aG.d(((cd[18] ^ eX) ^ eX) - this.bD);
            byte b = aG.i[iD];
            int i = aG.bH[iD];
            for (int size = this.v.size() / ((cd[4] ^ eX) ^ eX); size < this.v.size(); size++) {
                bD bDVar = (bD) this.v.elementAt(size);
                C0020at.b(aAVar, this.b.b[bDVar.bC], bDVar.bH, bDVar.bB, (cd[0] ^ eX) ^ eX, (cd[19] ^ eX) ^ eX);
            }
            int length = C0073cs.ih % this.b.f337c.length;
            C0020at.b(aAVar, this.b.f337c[length][b], this.bu, this.dm, i, (cd[19] ^ eX) ^ eX);
            for (int i2 = (cd[0] ^ eX) ^ eX; i2 < this.v.size(); i2++) {
                bD bDVar2 = (bD) this.v.elementAt(i2);
                C0020at.b(aAVar, this.b.e[bDVar2.bC], bDVar2.bH, bDVar2.bB, (cd[0] ^ eX) ^ eX, (cd[19] ^ eX) ^ eX);
            }
            C0020at.b(aAVar, this.b.f336b[length][b], this.bu, this.dm, i, (cd[19] ^ eX) ^ eX);
            for (int i3 = (cd[0] ^ eX) ^ eX; i3 < this.v.size(); i3++) {
                bD bDVar3 = (bD) this.v.elementAt(i3);
                if (C0007ag.j(aG.b.nextInt((cd[20] ^ eX) ^ eX)) < this.b.f335e) {
                    C0020at.b(aAVar, C0073cs.ih % ((cd[4] ^ eX) ^ eX) == 0 ? this.b.c[bDVar3.bC] : this.b.m[bDVar3.bC], bDVar3.bH, bDVar3.bB, (cd[0] ^ eX) ^ eX, (cd[19] ^ eX) ^ eX);
                }
            }
            aAVar.U((cd[21] ^ eX) ^ eX);
        }
    }

    public final void eQ() {
        if (this.be) {
            if (this.g.f242e == null && this.g.f254m == null) {
                cv();
                return;
            }
            InterfaceC0078cx interfaceC0078cx = this.g.f242e == null ? this.g.f254m : this.g.f242e;
            for (int i = (cd[0] ^ eX) ^ eX; i < this.b.K; i++) {
                if (this.b.e.length > 0) {
                    this.v.addElement(new bD(this.bu, this.dm));
                }
                this.bV = (interfaceC0078cx.mo203t() + (this.g.mo203t() > interfaceC0078cx.mo203t() ? (cd[2] ^ eX) ^ eX : (cd[3] ^ eX) ^ eX)) - this.bu;
                this.f69do = (interfaceC0078cx.mo200u() - (interfaceC0078cx.mo44r() / ((cd[4] ^ eX) ^ eX))) - this.dm;
                this.dn += (cd[1] ^ eX) ^ eX;
                if (C0007ag.j(this.bV) < ((cd[5] ^ eX) ^ eX) && C0007ag.j(this.f69do) < ((cd[5] ^ eX) ^ eX)) {
                    if (this.g.f254m != null && this.g.f254m.cA) {
                        this.g.f254m.a(this.g.f254m.aM, 0L, this.g.f254m.bZ, this.g.f254m.aP);
                    }
                    cv();
                    return;
                }
                int iC = C0007ag.c(this.bV, this.f69do);
                if (Math.abs(iC - this.bD) < ((cd[6] ^ eX) ^ eX) || (this.bV * this.bV) + (this.f69do * this.f69do) > ((cd[7] ^ eX) ^ eX)) {
                    if (Math.abs(iC - this.bD) < ((cd[8] ^ eX) ^ eX)) {
                        this.bD = iC;
                    } else if ((iC - this.bD < 0 || iC - this.bD >= ((cd[9] ^ eX) ^ eX)) && iC - this.bD >= ((cd[10] ^ eX) ^ eX)) {
                        this.bD = C0007ag.h(this.bD - ((cd[8] ^ eX) ^ eX));
                    } else {
                        this.bD = C0007ag.h(this.bD + ((cd[8] ^ eX) ^ eX));
                    }
                }
                if (this.cJ < ((cd[11] ^ eX) ^ eX)) {
                    this.cJ += (cd[12] ^ eX) ^ eX;
                }
                this.cu = (this.cJ * C0007ag.i(this.bD)) >> ((cd[2] ^ eX) ^ eX);
                this.di = (this.cJ * C0007ag.e(this.bD)) >> ((cd[2] ^ eX) ^ eX);
                this.bV += this.cu;
                this.bu += this.bV >> ((cd[2] ^ eX) ^ eX);
                this.bV &= (cd[13] ^ eX) ^ eX;
                this.f69do += this.di;
                this.dm += this.f69do >> ((cd[2] ^ eX) ^ eX);
                this.f69do &= (cd[13] ^ eX) ^ eX;
            }
            for (int i2 = (cd[0] ^ eX) ^ eX; i2 < this.v.size(); i2++) {
                bD bDVar = (bD) this.v.elementAt(i2);
                bDVar.bC += (cd[1] ^ eX) ^ eX;
                if (bDVar.bC >= this.b.e.length) {
                    this.v.removeElementAt(i2);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void cv() {
        C0007ag.k(Y.b("-;*G% S"));
        if (!this.g.bO && this.bu >= C0075cu.iR && this.bu <= C0075cu.iR + C0073cs.cl) {
            aY.a();
        }
        this.g.gK();
        if (this.g.bO) {
            this.g.bO = (cd[0] ^ eX) ^ eX;
            if (this.g.f310cC && this.g.cA && this.g.hw != ((cd[14] ^ eX) ^ eX) && this.g.hw != ((cd[15] ^ eX) ^ eX)) {
                this.g.f310cC = (cd[0] ^ eX) ^ eX;
            }
            if (this.g.ht == ((cd[4] ^ eX) ^ eX)) {
                int i = this.g.cA ? C0059ce.m206c().f258d.h : this.g.f314cr;
                if (i < ((cd[16] ^ eX) ^ eX) || i > ((cd[17] ^ eX) ^ eX)) {
                    C0075cu.m227a().o(this.bu, this.dm);
                }
            } else {
                C0075cu.m227a().o(this.bu, this.dm);
            }
        }
        this.g.a = null;
        this.g.aK = (cd[0] ^ eX) ^ eX;
        this.g.f238b = null;
        this.g.f278c = null;
        this.g.gL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public aV(C0059ce c0059ce, int i, C0018ar c0018ar, int i2, int i3) {
        this.a = c0018ar;
        this.g = c0059ce;
        this.b = C0075cu.a[i];
        this.cJ = this.b.bu;
        this.bu = i2;
        this.dm = i3;
        InterfaceC0078cx interfaceC0078cx = c0059ce.f242e == null ? c0059ce.f254m : c0059ce.f242e;
        int iC = C0007ag.c(interfaceC0078cx.mo203t() - i2, interfaceC0078cx.mo200u() - i3);
        this.bD = iC;
        this.cu = (this.cJ * C0007ag.i(iC)) >> ((cd[2] ^ eX) ^ eX);
        this.di = (this.cJ * C0007ag.e(iC)) >> ((cd[2] ^ eX) ^ eX);
    }

    private static void eR() {
        cd = new int[23];
        cd[0] = (13 ^ 29) & ((56 ^ 40) ^ (-1));
        cd[1] = " ".length();
        cd[2] = (((90 + 54) - 10) + 18) ^ (((145 + 5) - 17) + 13);
        cd[3] = -(138 ^ 128);
        cd[4] = "  ".length();
        cd[5] = (((94 + 133) - 114) + 25) ^ (((80 + 88) - 150) + 140);
        cd[6] = (40 ^ 88) ^ (63 ^ 21);
        cd[7] = (-2111) & 6206;
        cd[8] = (148 ^ 154) ^ " ".length();
        cd[9] = ((93 + 117) - 204) + 174;
        cd[10] = -(((1 + 30) - (-95)) + 54);
        cd[11] = (-((-661) & 24278)) & (-423) & 32231;
        cd[12] = (-14357) & 15380;
        cd[13] = (-8193) & 9215;
        cd[14] = (((123 + 48) - 23) + 32) ^ (((94 + 87) - 6) + 11);
        cd[15] = (125 ^ 116) ^ (174 ^ 162);
        cd[16] = 25 ^ 84;
        cd[17] = 1 ^ 82;
        cd[18] = (-16904) & 17263;
        cd[19] = "   ".length();
        cd[20] = (179 ^ 174) ^ (73 ^ 48);
        cd[21] = (-10755) & 16722434;
        cd[22] = (-1820) & 574926747;
    }

    static {
        eR();
        eX = cd[22];
    }
}
