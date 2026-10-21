package nro;

import java.io.IOException;
import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cK.class */
public final class cK extends aB implements InterfaceC0076cv {
    public boolean bn;
    public static boolean bs;
    public static long ae;
    public C0063ci p;
    public static boolean bk;
    public static Image bb;
    public int dy;
    public static short g;
    private static int[] fl;
    public C0022av b;
    public int dO;
    public C0063ci R;
    public int dJ;
    public int dM;
    public int dP;
    public static long aj;
    public static final int jE;
    public C0063ci S;
    public static String ag;
    public int df;
    public static boolean bh;
    public int dA;
    public C0063ci T;
    public C0022av i;
    public static boolean bt;
    public static boolean bo;
    public int cl;
    public C0063ci U;
    public static boolean br;
    public C0063ci V;
    public C0063ci W;
    public C0063ci D;
    public boolean bq = (fl[1] ^ jE) ^ jE;
    public int dF = (fl[3] ^ jE) ^ jE;
    public boolean bd = (fl[1] ^ jE) ^ jE;
    public int dD = (fl[4] ^ jE) ^ jE;
    public int ds = (fl[1] ^ jE) ^ jE;
    public int bU = (fl[5] ^ jE) ^ jE;
    public int dT = (fl[0] ^ jE) ^ jE;

    @Override // nro.aB
    public final void l(int i) {
        if (this.i.bs) {
            this.i.d(i);
        } else if (this.b.bs) {
            this.b.d(i);
        }
        super.l(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.aB
    public final void C(aA aAVar) {
        C0073cs.n(aAVar);
        int i = this.i.bH - ((fl[38] ^ jE) ^ jE);
        if (C0073cs.dj <= ((fl[39] ^ jE) ^ jE)) {
            i += 5;
        }
        C0026az.d.b(aAVar, Y.b("\u001eG@RFU"), C0073cs.cl - ((fl[4] ^ jE) ^ jE), (fl[40] ^ jE) ^ jE, (fl[0] ^ jE) ^ jE, C0026az.A);
        if (bQ.bB != ((fl[0] ^ jE) ^ jE) || C0073cs.cS) {
            C0026az.d.b(aAVar, C0012al.ac, C0073cs.cl - ((fl[4] ^ jE) ^ jE), (fl[4] ^ jE) ^ jE, (fl[0] ^ jE) ^ jE, C0026az.A);
        } else {
            C0026az.d.b(aAVar, C0012al.ac, C0073cs.cl - ((fl[4] ^ jE) ^ jE), C0073cs.dj - ((fl[41] ^ jE) ^ jE), (fl[0] ^ jE) ^ jE, C0026az.A);
        }
        if (C0073cs.f344a == null) {
            C0005ae.a(aAVar, this.df, this.dA - ((fl[34] ^ jE) ^ jE), C0073cs.cl >= ((fl[11] ^ jE) ^ jE) ? (fl[42] ^ jE) ^ jE : (fl[15] ^ jE) ^ jE, (fl[43] ^ jE) ^ jE, (fl[3] ^ jE) ^ jE, (fl[0] ^ jE) ^ jE);
            if (C0073cs.dj > ((fl[15] ^ jE) ^ jE) && bb != null) {
                aAVar.a(bb, C0073cs.df, i, (fl[29] ^ jE) ^ jE);
            }
            int i2 = (fl[32] ^ jE) ^ jE;
            if (((fl[32] ^ jE) ^ jE) >= C0073cs.cl) {
                i2 = (fl[33] ^ jE) ^ jE;
            }
            this.df = (C0073cs.cl / ((fl[4] ^ jE) ^ jE)) - (i2 / ((fl[4] ^ jE) ^ jE));
            this.i.bC = this.df + ((fl[34] ^ jE) ^ jE);
            this.i.bH = this.dA + ((fl[17] ^ jE) ^ jE);
            this.b.bC = this.df + ((fl[34] ^ jE) ^ jE);
            this.b.bH = this.dA + ((fl[44] ^ jE) ^ jE);
            this.i.P(aAVar);
            this.b.P(aAVar);
            if (C0073cs.cl < ((fl[45] ^ jE) ^ jE)) {
                C0026az.t.b(aAVar, new StringBuffer().append(aM.fb).append(Y.b("R")).toString(), this.i.bC - ((fl[19] ^ jE) ^ jE), this.i.bH + ((fl[46] ^ jE) ^ jE), (fl[1] ^ jE) ^ jE);
                C0026az.t.b(aAVar, new StringBuffer().append(aM.bk).append(Y.b("R")).toString(), this.b.bC - ((fl[19] ^ jE) ^ jE), this.b.bH + ((fl[46] ^ jE) ^ jE), (fl[1] ^ jE) ^ jE);
                C0026az.t.b(aAVar, new StringBuffer().append(aM.cd).append(Y.b("RU")).append(ag).toString(), C0073cs.cl / ((fl[4] ^ jE) ^ jE), this.b.bH + ((fl[47] ^ jE) ^ jE), (fl[4] ^ jE) ^ jE);
            }
        }
        super.C(aAVar);
        this.R.ae(aAVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void dg() {
        if (this.bd) {
            hT();
            return;
        }
        this.bq = (fl[1] ^ jE) ^ jE;
        this.b.bs = (fl[1] ^ jE) ^ jE;
        this.i.bs = (fl[0] ^ jE) ^ jE;
        this.x = this.T;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.aB
    public final void bZ() {
        if (g > 0) {
            C0073cs.cQ();
            long jCurrentTimeMillis = System.currentTimeMillis();
            aj = jCurrentTimeMillis;
            if (jCurrentTimeMillis - ae >= 1000) {
                short s = (short) (g - ((fl[0] ^ jE) ^ jE));
                g = s;
                if (s == 0) {
                    C0073cs.f343a.hT();
                }
                ae = aj;
            }
        }
        if (!this.bd || this.bq) {
            this.i.ag = new StringBuffer().append(aM.f61Z == ((fl[4] ^ jE) ^ jE) ? "" : new StringBuffer().append(aM.et).append(Y.b("G")).toString()).append(aM.at).toString();
            this.b.ag = aM.bZ;
            this.i.eh();
            this.b.eh();
        } else {
            this.i.ag = new StringBuffer().append(aM.f61Z == ((fl[4] ^ jE) ^ jE) ? "" : new StringBuffer().append(aM.et).append(Y.b("G")).toString()).append(aM.at).toString();
            this.b.ag = aM.bZ;
            this.i.bg = (fl[1] ^ jE) ^ jE;
            this.b.bg = (fl[1] ^ jE) ^ jE;
            this.i.eh();
            this.b.eh();
        }
        for (int i = (fl[1] ^ jE) ^ jE; i < AbstractC0045br.F.size(); i++) {
            ((AbstractC0045br) AbstractC0045br.F.elementAt(i)).Z();
        }
        if (bt && !bs && !bh && !br && !bo) {
            bt = (fl[1] ^ jE) ^ jE;
            System.gc();
            C0014an.a().dI();
        }
        int i2 = C0075cu.iR + ((fl[0] ^ jE) ^ jE);
        C0075cu.iR = i2;
        if (i2 > (C0073cs.cl * ((fl[29] ^ jE) ^ jE)) + ((fl[10] ^ jE) ^ jE)) {
            C0075cu.iR = (fl[10] ^ jE) ^ jE;
        }
        if (aE.c == null) {
            if (this.dM != this.dJ) {
                this.dJ += (this.dM - this.dJ) >> ((fl[0] ^ jE) ^ jE);
            }
            if (this.ds >= 0) {
                this.bU += this.dT * this.ds;
                this.ds += this.dT * this.dD;
                if (this.ds <= 0) {
                    this.dT = -this.dT;
                }
                if (this.bU > 0) {
                    this.dT = -this.dT;
                    this.ds -= ((fl[4] ^ jE) ^ jE) * this.dD;
                }
            }
            if (this.dF >= 0 && C0073cs.ih % ((fl[10] ^ jE) ^ jE) == 0) {
                this.dF += (fl[0] ^ jE) ^ jE;
                if (this.dF >= aM.y.length) {
                    this.dF = (fl[1] ^ jE) ^ jE;
                }
                if (C0073cs.f344a == C0073cs.f356a && C0073cs.f356a.aJ) {
                    C0073cs.f356a.u(aM.y[this.dF]);
                }
            }
            if (!this.bd || this.bq) {
                this.i.ag = new StringBuffer().append(aM.f61Z == ((fl[4] ^ jE) ^ jE) ? "" : new StringBuffer().append(aM.et).append(Y.b("G")).toString()).append(aM.at).toString();
                this.b.ag = aM.bZ;
                this.i.eh();
                this.b.eh();
            } else {
                this.i.bg = (fl[1] ^ jE) ^ jE;
                this.b.bg = (fl[1] ^ jE) ^ jE;
                this.i.eh();
                this.b.eh();
            }
            if (!C0073cs.cS) {
                if (this.bq) {
                    this.y = this.V;
                    this.x = this.W;
                    return;
                } else {
                    this.y = this.p;
                    this.x = this.D;
                    return;
                }
            }
            if (this.bq) {
                this.y = this.V;
                this.x = this.W;
            } else {
                this.y = this.p;
                this.x = this.D;
            }
            if (this.R == null || !this.R.E()) {
                return;
            }
            this.R.gW();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void cu() {
        bQ.a();
        if (C0073cs.f343a.bd) {
            C0073cs.a(aM.dm, new C0063ci(aM.fU, C0073cs.f345a, (fl[57] ^ jE) ^ jE, (Object) null), new C0063ci(aM.cT, C0073cs.f345a, (fl[58] ^ jE) ^ jE, (Object) null));
        } else {
            C0013am.bj = (fl[1] ^ jE) ^ jE;
            C0073cs.cf();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void hS() {
        C0073cs.dg();
        C0073cs.l(aM.cU);
        this.bq = (fl[0] ^ jE) ^ jE;
        this.b.bs = (fl[1] ^ jE) ^ jE;
        this.i.bs = (fl[0] ^ jE) ^ jE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.aB
    public final void dj() {
        if (C0073cs.cS && this.U != null && this.U.E()) {
            this.U.gW();
        }
        if (bk) {
            return;
        }
        if (!C0073cs.cS) {
            if (this.i.bs) {
                this.w = this.i.v;
            } else {
                this.w = this.b.v;
            }
        }
        if (C0073cs.e[(fl[4] ^ jE) ^ jE]) {
            this.dO -= (fl[0] ^ jE) ^ jE;
            if (this.dO < 0) {
                this.dO = (fl[0] ^ jE) ^ jE;
            }
        } else if (C0073cs.e[(fl[22] ^ jE) ^ jE]) {
            this.dO += (fl[0] ^ jE) ^ jE;
            if (this.dO > ((fl[0] ^ jE) ^ jE)) {
                this.dO = (fl[0] ^ jE) ^ jE;
            }
        }
        if (C0073cs.e[(fl[4] ^ jE) ^ jE] || C0073cs.e[(fl[22] ^ jE) ^ jE]) {
            C0073cs.cE();
            if (!this.bd || this.bq) {
                if (this.dO == ((fl[0] ^ jE) ^ jE)) {
                    this.i.bs = (fl[1] ^ jE) ^ jE;
                    this.b.bs = (fl[0] ^ jE) ^ jE;
                } else if (this.dO == 0) {
                    this.i.bs = (fl[0] ^ jE) ^ jE;
                    this.b.bs = (fl[1] ^ jE) ^ jE;
                } else {
                    this.i.bs = (fl[1] ^ jE) ^ jE;
                    this.b.bs = (fl[1] ^ jE) ^ jE;
                }
            }
        }
        if (C0073cs.cS) {
            if (this.bq) {
                this.y = this.V;
                this.x = this.W;
            } else {
                this.y = this.p;
                this.x = this.D;
            }
        } else if (this.bq) {
            this.y = this.V;
            this.x = this.W;
        } else {
            this.y = this.p;
            this.x = this.D;
        }
        if (C0073cs.aC && (!this.bd || this.bq)) {
            if (C0073cs.c(this.i.bC, this.i.bH, this.i.bB, this.i.bF)) {
                this.dO = (fl[1] ^ jE) ^ jE;
            } else if (C0073cs.c(this.b.bC, this.b.bH, this.b.bB, this.b.bF)) {
                this.dO = (fl[0] ^ jE) ^ jE;
            }
        }
        super.dj();
        C0073cs.cE();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void hT() {
        C0007ag.k(new StringBuffer().append(Y.b("\u001d\u0006\u000b\u0015H\u0004\u001dRH")).append(C0008ah.d(new StringBuffer().append(C0008ah.O).append(C0012al.dq).toString())).toString());
        String strD = C0008ah.d(C0008ah.S);
        String strD2 = C0008ah.d(C0008ah.R);
        if ((strD != null && !strD.equals("")) || C0008ah.d(new StringBuffer().append(C0008ah.O).append(C0012al.dq).toString()) == null || C0008ah.d(new StringBuffer().append(C0008ah.O).append(C0012al.dq).toString()).equals("")) {
            this.bd = (fl[1] ^ jE) ^ jE;
        } else {
            this.bd = (fl[0] ^ jE) ^ jE;
        }
        C0007ag.k(new StringBuffer().append(Y.b("\u0001\u0006\"\b\u000f\f\u001cOZHN")).append(this.bd).toString());
        if ((strD == null || strD.equals("")) && this.bd) {
            strD = C0008ah.d(new StringBuffer().append(C0008ah.O).append(C0012al.dq).toString());
            strD2 = Y.b("\t");
        }
        C0007ag.k(new StringBuffer().append(Y.b("\u001d\u0006\u000b\u0015HXR")).append(strD).append(Y.b("H\u0005\u000f\u0014\u001bXR")).append(strD2).toString());
        if (strD == null || strD2 == null || strD.equals("")) {
            return;
        }
        if (strD2.equals("")) {
            this.dO = (fl[0] ^ jE) ^ jE;
            this.i.bs = (fl[1] ^ jE) ^ jE;
            this.b.bs = (fl[0] ^ jE) ^ jE;
            if (C0073cs.cS) {
                return;
            }
            this.w = this.b.v;
            return;
        }
        if (!C0015ao.a().i()) {
            C0073cs.cv();
        }
        C0014an.a().a(strD, strD2, Y.b("Z[[IX"), (byte) (this.bd ? (fl[0] ^ jE) ^ jE : (fl[1] ^ jE) ^ jE));
        C0008ah.a(C0012al.Y, C0012al.dq);
        if (C0015ao.a().bt) {
            C0073cs.cQ();
        } else {
            C0073cs.a(new StringBuffer().append(aM.ff).append(Y.b("H.^:")).toString(), (fl[37] ^ jE) ^ jE, (Object) null);
        }
        this.dO = (fl[1] ^ jE) ^ jE;
        if (!this.bd) {
            dg();
        }
        bQ.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.InterfaceC0076cv
    public final void a(int i, Object obj) throws IOException {
        int i2;
        switch (i) {
            case 13:
                switch (bQ.bB) {
                    case 1:
                        bQ.cv();
                        break;
                }
                break;
            case 101:
                C0073cs.f347a.cv();
                break;
            case 1000:
                try {
                    hero69.f545a.platformRequest((String) obj);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                C0073cs.dg();
                break;
            case 1001:
                C0073cs.dg();
                this.bq = (fl[1] ^ jE) ^ jE;
                break;
            case 1002:
                C0073cs.cQ();
                String strD = C0008ah.d(new StringBuffer().append(Y.b("\u001d\u0006\u000b\u0015)\n")).append(C0012al.dq).toString());
                if (strD == null || strD.equals("")) {
                    C0014an.a().o("");
                } else {
                    C0073cs.f343a.bd = (fl[0] ^ jE) ^ jE;
                    C0073cs.cv();
                    C0014an.a().dF();
                    C0014an.a().a(strD, "", Y.b("Z[[IX"), ((fl[0] ^ jE) ^ jE) == true ? (byte) 1 : (byte) 0);
                }
                break;
            case 1003:
                C0073cs.l(aM.aA);
                break;
            case 1004:
                C0012al.Z();
                C0073cs.f347a.cv();
                break;
            case 1005:
                try {
                    hero69.f545a.platformRequest(Y.b("\u0000\u0001\u001a\u0017RJ]\u0001\u000f\u001a\r\u0015\u0007\u000b\u0015\u0000\u0006\u0019\u0007\t\rK\u0011\u0000\u0005"));
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
                break;
            case 2000:
                break;
            case 2001:
                if (!this.bn) {
                    this.bn = (fl[0] ^ jE) ^ jE;
                } else {
                    this.bn = (fl[1] ^ jE) ^ jE;
                }
                break;
            case 2002:
                if (!this.i.c().equals("")) {
                    this.i.c().toCharArray();
                    if (this.b.c().equals("")) {
                        C0073cs.l(aM.eZ);
                    } else if (this.i.c().length() < ((fl[7] ^ jE) ^ jE)) {
                        C0073cs.l(aM.fE);
                    } else {
                        String str = null;
                        if (aM.f61Z == ((fl[4] ^ jE) ^ jE)) {
                            str = (this.i.c().indexOf(Y.b("(")) == ((fl[3] ^ jE) ^ jE) || this.i.c().indexOf(Y.b("F")) == ((fl[3] ^ jE) ^ jE)) ? aM.bO : null;
                            i2 = (fl[1] ^ jE) ^ jE;
                        } else {
                            try {
                                Long.parseLong(this.i.c());
                                if (this.i.c().length() < ((fl[22] ^ jE) ^ jE) || this.i.c().length() > ((fl[48] ^ jE) ^ jE) || (!this.i.c().startsWith(Y.b("X")) && !this.i.c().startsWith(Y.b("PA")))) {
                                    str = aM.bL;
                                }
                                i2 = (fl[0] ^ jE) ^ jE;
                            } catch (Exception e3) {
                                if (this.i.c().indexOf(Y.b("(")) == ((fl[3] ^ jE) ^ jE) || this.i.c().indexOf(Y.b("F")) == ((fl[3] ^ jE) ^ jE)) {
                                    str = aM.bO;
                                }
                                i2 = (fl[1] ^ jE) ^ jE;
                            }
                        }
                        if (str != null) {
                            C0073cs.l(str);
                        } else {
                            C0073cs.f356a.a(new StringBuffer().append(aM.dA).append(i2 != 0 ? new StringBuffer().append(aM.et).append(Y.b("RU")).toString() : new StringBuffer().append(aM.at).append(Y.b("RU")).toString()).append(this.i.c()).append(Y.b("b")).append(aM.bZ).append(Y.b("RU")).append(this.b.c()).toString(), new C0063ci(aM.bD, this, (fl[49] ^ jE) ^ jE, (Object) null), (C0063ci) null, new C0063ci(aM.cT, C0073cs.f357a, (fl[50] ^ jE) ^ jE, (Object) null));
                        }
                        C0073cs.f344a = C0073cs.f356a;
                    }
                } else {
                    C0073cs.l(aM.an);
                }
                break;
            case 2003:
                cT cTVar = new cT(Y.b("\u001e8\u000b\t\u001dE>\u0000\u000f\u001c\u0000"));
                cTVar.addElement(new C0063ci(aM.af, this, (fl[51] ^ jE) ^ jE, (Object) null));
                if (!this.bd) {
                    cTVar.addElement(new C0063ci(aM.bx, this, (fl[52] ^ jE) ^ jE, (Object) null));
                }
                cTVar.addElement(new C0063ci(aM.ax, this, (fl[36] ^ jE) ^ jE, (Object) null));
                cTVar.addElement(new C0063ci(aM.dN, this, (fl[53] ^ jE) ^ jE, (Object) null));
                if (C0008ah.c(Y.b("\u0004\u001a\u0019 \u001a\u0004\u0002\u0007\u0001\u0016")) == ((fl[0] ^ jE) ^ jE)) {
                    cTVar.addElement(new C0063ci(aM.fd, this, (fl[54] ^ jE) ^ jE, (Object) null));
                } else {
                    cTVar.addElement(new C0063ci(aM.bv, this, (fl[55] ^ jE) ^ jE, (Object) null));
                }
                cTVar.addElement(new C0063ci(aM.ci, C0073cs.f357a, (fl[56] ^ jE) ^ jE, (Object) null));
                C0073cs.f350a.c(cTVar);
                break;
            case 2004:
                hS();
                break;
            case 2008:
                C0008ah.b(C0008ah.S, this.i.c().trim());
                C0008ah.b(C0008ah.R, this.b.c().trim());
                if (!C0012al.bm) {
                    C0073cs.f347a.dx();
                } else {
                    C0073cs.f347a.cv();
                }
                break;
            case 4000:
                String strC = this.i.c();
                C0073cs.j(aM.fw);
                C0073cs.cv();
                C0073cs.j(aM.gg);
                C0014an c0014anA = C0014an.a();
                String strC2 = this.b.c();
                String strD2 = C0008ah.d(new StringBuffer().append(C0008ah.O).append(C0012al.dq).toString());
                C0008ah.d(Y.b("\u0018\u0014\u001d\u0014)\n"));
                c0014anA.a(strC, strC2, strD2, Y.b("Z[[IX"));
                C0008ah.b(Y.b("\t\u0016\r"), strC);
                C0008ah.b(C0008ah.R, this.b.c());
                break;
            case 10021:
                dg();
                break;
            case 10041:
                C0008ah.a(Y.b("\u0004\u001a\u0019 \u001a\u0004\u0002\u0007\u0001\u0016"), (fl[1] ^ jE) ^ jE);
                C0073cs.a(aM.de, (fl[56] ^ jE) ^ jE, (Object) null);
                break;
            case 10042:
                C0008ah.a(Y.b("\u0004\u001a\u0019 \u001a\u0004\u0002\u0007\u0001\u0016"), (fl[0] ^ jE) ^ jE);
                C0073cs.a(aM.de, (fl[56] ^ jE) ^ jE, (Object) null);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public cK() {
        this.bn = (fl[1] ^ jE) ^ jE;
        this.dA = C0073cs.dA - ((fl[6] ^ jE) ^ jE);
        byte bCurrentTimeMillis = (byte) (System.currentTimeMillis() % 9);
        C0023aw.dO = bCurrentTimeMillis;
        if (bCurrentTimeMillis == ((fl[7] ^ jE) ^ jE) || C0023aw.dO == ((fl[8] ^ jE) ^ jE)) {
            C0023aw.dO = (fl[9] ^ jE) ^ jE;
        }
        C0075cu.l((fl[3] ^ jE) ^ jE, (fl[3] ^ jE) ^ jE);
        C0075cu.iR = (fl[10] ^ jE) ^ jE;
        C0075cu.iW = (fl[11] ^ jE) ^ jE;
        if (C0073cs.dj > ((fl[11] ^ jE) ^ jE)) {
            this.dM = C0073cs.dA - ((fl[12] ^ jE) ^ jE);
        } else {
            this.dM = C0073cs.dA - ((fl[13] ^ jE) ^ jE);
        }
        this.dJ = (fl[14] ^ jE) ^ jE;
        this.dP = C0073cs.cl >= ((fl[11] ^ jE) ^ jE) ? (fl[15] ^ jE) ^ jE : (fl[16] ^ jE) ^ jE;
        this.cl = (C0073cs.dA - aB.ez) - ((fl[7] ^ jE) ^ jE);
        if (C0073cs.dj <= ((fl[15] ^ jE) ^ jE)) {
            this.cl = (fl[17] ^ jE) ^ jE;
        }
        this.i = new C0022av();
        this.i.bH = (C0073cs.dA - aB.ez) - ((fl[18] ^ jE) ^ jE);
        this.i.bB = this.dP;
        this.i.bF = aB.ez + ((fl[4] ^ jE) ^ jE);
        this.i.bs = (fl[0] ^ jE) ^ jE;
        this.i.T((fl[1] ^ jE) ^ jE);
        this.i.ag = new StringBuffer().append(aM.f61Z == ((fl[4] ^ jE) ^ jE) ? "" : new StringBuffer().append(aM.et).append(Y.b("G")).toString()).append(aM.at).toString();
        this.b = new C0022av();
        this.b.bH = C0073cs.dA - ((fl[9] ^ jE) ^ jE);
        this.b.T((fl[4] ^ jE) ^ jE);
        this.b.bB = this.dP;
        this.b.bF = aB.ez + ((fl[4] ^ jE) ^ jE);
        this.cl += (fl[19] ^ jE) ^ jE;
        this.bn = (fl[0] ^ jE) ^ jE;
        int iC = C0008ah.c(C0008ah.P);
        if (iC == ((fl[0] ^ jE) ^ jE)) {
            this.bn = (fl[0] ^ jE) ^ jE;
        } else if (iC == ((fl[4] ^ jE) ^ jE)) {
            this.bn = (fl[1] ^ jE) ^ jE;
        }
        this.i.t(C0008ah.d(C0008ah.S));
        this.b.t(C0008ah.d(C0008ah.R));
        this.i.t((String) null);
        this.b.t((String) null);
        if (this.U == null) {
            this.U = new C0063ci(Y.b("/Ẹ\u0007G\u0000\n\u0006\u0003\u0001\u001b\u000b"), this, (fl[20] ^ jE) ^ jE, (Object) null);
            this.U.dm = C0073cs.cl - ((fl[21] ^ jE) ^ jE);
            if (bQ.bB != ((fl[0] ^ jE) ^ jE) || C0073cs.cS) {
                this.U.dn = (fl[22] ^ jE) ^ jE;
            } else {
                this.U.dn = C0073cs.dj - ((fl[17] ^ jE) ^ jE);
            }
        }
        this.dO = (fl[1] ^ jE) ^ jE;
        this.S = new C0063ci(C0073cs.cl > ((fl[11] ^ jE) ^ jE) ? aM.fi : aM.dv, C0073cs.f357a, (fl[23] ^ jE) ^ jE, (Object) null);
        new C0063ci(aM.eW, this, (fl[24] ^ jE) ^ jE, (Object) null);
        this.V = new C0063ci(aM.fP, this, (fl[25] ^ jE) ^ jE, (Object) null);
        this.W = new C0063ci(aM.cm, this, (fl[26] ^ jE) ^ jE, (Object) null);
        this.R = new C0063ci(aM.gs, this, (fl[2] ^ jE) ^ jE, (Object) null);
        C0063ci c0063ci = new C0063ci(aM.fq, this, (fl[27] ^ jE) ^ jE, (Object) null);
        this.T = c0063ci;
        this.x = c0063ci;
        if (C0073cs.cS) {
            this.S.dm = (C0073cs.cl / ((fl[4] ^ jE) ^ jE)) + ((fl[22] ^ jE) ^ jE);
            this.T.dm = ((C0073cs.cl / ((fl[4] ^ jE) ^ jE)) - aB.cw) - ((fl[22] ^ jE) ^ jE);
            if (C0073cs.dj >= ((fl[11] ^ jE) ^ jE)) {
                this.S.dn = this.dA + ((fl[28] ^ jE) ^ jE);
                this.T.dn = this.dA + ((fl[28] ^ jE) ^ jE);
            }
            this.W.dm = (C0073cs.cl / ((fl[4] ^ jE) ^ jE)) + ((fl[29] ^ jE) ^ jE);
            this.W.dn = this.dA + ((fl[28] ^ jE) ^ jE);
            this.V.dm = (C0073cs.cl / ((fl[4] ^ jE) ^ jE)) - ((fl[30] ^ jE) ^ jE);
            this.V.dn = this.T.dn;
            this.R.dm = (fl[4] ^ jE) ^ jE;
            this.R.dn = C0073cs.dj - aB.ey;
        }
        this.dy = (fl[31] ^ jE) ^ jE;
        this.df = (C0073cs.cl / ((fl[4] ^ jE) ^ jE)) - ((((fl[32] ^ jE) ^ jE) >= C0073cs.cl ? (fl[33] ^ jE) ^ jE : (fl[32] ^ jE) ^ jE) / ((fl[4] ^ jE) ^ jE));
        this.dA = C0073cs.dA - ((fl[6] ^ jE) ^ jE);
        this.i.bC = this.df + ((fl[34] ^ jE) ^ jE);
        this.i.bH = this.dA + ((fl[17] ^ jE) ^ jE);
        this.p = new C0063ci(aM.dQ, this, (fl[35] ^ jE) ^ jE, (Object) null);
        this.p.dm = (C0073cs.cl / ((fl[4] ^ jE) ^ jE)) - ((fl[30] ^ jE) ^ jE);
        this.p.dn = this.S.dn;
        this.D = new C0063ci(aM.ax, this, (fl[36] ^ jE) ^ jE, (Object) null);
        this.D.dm = (C0073cs.cl / ((fl[4] ^ jE) ^ jE)) + ((fl[29] ^ jE) ^ jE);
        this.D.dn = this.S.dn;
        this.y = this.p;
        this.x = this.D;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    static {
        hU();
        bk = fl[1];
        int[] iArr = new int[fl[7]];
        iArr[fl[1]] = fl[1];
        iArr[fl[0]] = fl[22];
        iArr[fl[4]] = fl[4];
        iArr[fl[29]] = fl[8];
        iArr[fl[9]] = fl[18];
        jE = fl[59];
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.aB
    public final void cv() {
        aY.a();
        this.i.bs = (fl[0] ^ jE) ^ jE;
        this.b.bs = (fl[1] ^ jE) ^ jE;
        if (C0073cs.cS) {
            this.i.bs = (fl[1] ^ jE) ^ jE;
        }
        C0073cs.l((fl[1] ^ jE) ^ jE);
        this.x = new C0063ci(aM.gs, this, (fl[2] ^ jE) ^ jE, (Object) null);
        super.cv();
        System.gc();
    }

    private static void hU() {
        fl = new int[60];
        fl[0] = " ".length();
        fl[1] = (85 ^ 73) & ((117 ^ 105) ^ (-1));
        fl[2] = (((50 + 126) - 13) + 37) ^ (((48 + 101) - 66) + 90);
        fl[3] = -" ".length();
        fl[4] = "  ".length();
        fl[5] = -(20 ^ 60);
        fl[6] = 101 ^ 123;
        fl[7] = (183 ^ 164) ^ (153 ^ 143);
        fl[8] = 61 ^ 59;
        fl[9] = 79 ^ 75;
        fl[10] = 36 ^ 64;
        fl[11] = ((17 + 100) - (-37)) + 46;
        fl[12] = (((104 + 198) - 195) + 123) ^ (((55 + 107) - 104) + 124);
        fl[13] = (((127 + 113) - 119) + 100) ^ (((29 + 150) - 31) + 8);
        fl[14] = -((((55 + 63) - 89) + 109) ^ (((116 + 116) - 164) + 116));
        fl[15] = (((((30 + 7) - 33) + 154) + (156 ^ 199)) - (((178 + 28) - 150) + 188)) + ((30 + 150) - 176) + 151;
        fl[16] = ((132 + 34) - 132) + 106;
        fl[17] = (((83 + 128) - 55) + 24) ^ (((18 + 97) - 102) + 147);
        fl[18] = 88 ^ 81;
        fl[19] = (45 ^ 48) ^ (102 ^ 88);
        fl[20] = (240 ^ 137) ^ (127 ^ 11);
        fl[21] = (((0 + 79) - (-36)) + 21) ^ (((173 + 155) - 150) + 17);
        fl[22] = (34 ^ 13) ^ (98 ^ 69);
        fl[23] = (-24723) & 913115;
        fl[24] = (-((-20593) & 28795)) & (-18469) & 28671;
        fl[25] = (-6157) & 8158;
        fl[26] = (-4249) & 14269;
        fl[27] = (-((-16801) & 31145)) & (-16421) & 32767;
        fl[28] = 173 ^ 195;
        fl[29] = "   ".length();
        fl[30] = (22 ^ 117) ^ (172 ^ 155);
        fl[31] = (((142 ^ 157) + (99 ^ 103)) - (-(20 ^ 51))) + (17 ^ 125);
        fl[32] = ((34 + 47) - (-79)) + 24;
        fl[33] = ((((97 ^ 112) & ((72 ^ 89) ^ (-1))) + (149 ^ 156)) - (168 ^ 174)) + ((143 + 47) - 121) + 80;
        fl[34] = (104 ^ 1) ^ (81 ^ 50);
        fl[35] = (-((-5985) & 32614)) & (-35) & 28671;
        fl[36] = (-((-707) & 16087)) & (-1) & 16383;
        fl[37] = (-1289) & 10172;
        fl[38] = 240 ^ 194;
        fl[39] = ((180 + 86) - 231) + 185;
        fl[40] = (((135 + 39) - 119) + 134) ^ (((82 + 13) - 10) + 87);
        fl[41] = 41 ^ 38;
        fl[42] = (((242 ^ 190) + (19 ^ 14)) - (-(175 ^ 187))) + (88 ^ 111);
        fl[43] = (((48 + 93) - 49) + 107) ^ (((31 + 25) - (-22)) + 96);
        fl[44] = (86 ^ 124) ^ (38 ^ 59);
        fl[45] = (((((72 + 4) - (-84)) + 9) + (((94 + 45) - 50) + 39)) - (((32 + 72) - 12) + 62)) + (18 ^ 51);
        fl[46] = (248 ^ 190) ^ (251 ^ 186);
        fl[47] = 82 ^ 114;
        fl[48] = (161 ^ 151) ^ (175 ^ 149);
        fl[49] = (-16451) & 20450;
        fl[50] = (-21769) & 30650;
        fl[51] = (-((-1050) & 27677)) & (-4097) & 32727;
        fl[52] = (-((-17257) & 28538)) & (-4097) & 16381;
        fl[53] = (-11265) & 12269;
        fl[54] = (-18437) & 28477;
        fl[55] = (-((-8507) & 27135)) & (-4098) & 32767;
        fl[56] = (-6467) & 15351;
        fl[57] = (-((-1041) & 23765)) & (-25) & 32767;
        fl[58] = (-2268) & 12287;
        fl[59] = (-((-10341) & 28543)) & (-4193) & 574947322;
    }

    public final void hV() {
        if (this.bn) {
            C0008ah.a(C0008ah.P, (fl[0] ^ jE) ^ jE);
            C0008ah.b(C0008ah.S, this.i.c().toLowerCase().trim());
            C0008ah.b(C0008ah.R, this.b.c().toLowerCase().trim());
        } else {
            C0008ah.a(C0008ah.P, (fl[4] ^ jE) ^ jE);
            C0008ah.b(C0008ah.S, "");
            C0008ah.b(C0008ah.R, "");
        }
    }
}
