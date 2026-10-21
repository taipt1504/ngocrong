package nro;

import javax.microedition.lcdui.Image;

/* JADX INFO: renamed from: nro.am, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/am.class */
public final class C0013am extends aB implements InterfaceC0076cv {
    public int dT;
    public C0063ci r;
    public boolean aJ;
    public int dW;
    public int dX;
    public int dD;
    public int bg;
    public boolean bq;
    public static Image[] c;
    public int bi;
    public int dF;
    public aT a;
    public String[] o;
    public int bU;
    public int ds;
    public static boolean bj;
    public int dY;
    public int bQ;
    public static final int dZ;
    public int dA;
    public int dN;
    public String[] p;
    public int dm;
    public int ea;
    public int dB;
    private static int[] bh;
    public int cl;
    public static String ae;
    public int dr;
    public int cJ;
    public int dz;
    public String af;
    public int bu;
    public int dt;
    public int dU;
    public int cu;
    public boolean bd;
    public int eb;
    public int cn;
    public int dj;
    public int df;
    public C0063ci s;
    public int dI;
    public C0063ci t;
    public C0063ci u;
    public int dy;
    public int di;
    public int dx;
    public String[] q;
    public int bB = (bh[1] ^ dZ) ^ dZ;
    public cT v = new cT("");
    public byte O = ((bh[1] ^ dZ) ^ dZ) == true ? 1 : 0;
    public byte P = ((bh[1] ^ dZ) ^ dZ) == true ? 1 : 0;
    public byte N = ((bh[1] ^ dZ) ^ dZ) == true ? 1 : 0;
    public int dv = (bh[11] ^ dZ) ^ dZ;

    /* JADX WARN: Multi-variable type inference failed */
    public void a(byte b, byte b2) {
        this.v.removeAllElements();
        this.dz = (bh[2] ^ dZ) ^ dZ;
        this.O = b;
        aM.a(b);
        for (int i = (bh[1] ^ dZ) ^ dZ; i < C0012al.m.length; i++) {
            if (b == ((bh[2] ^ dZ) ^ dZ)) {
                if (C0012al.f[i] != 0 && C0012al.e[i] == ((bh[2] ^ dZ) ^ dZ)) {
                    this.dz = (bh[12] ^ dZ) ^ dZ;
                }
            } else if (C0012al.e[i] == ((bh[2] ^ dZ) ^ dZ)) {
                this.dz = (bh[12] ^ dZ) ^ dZ;
            }
        }
        if (b2 > ((byte) (this.dz - ((bh[2] ^ dZ) ^ dZ)))) {
            b2 = (byte) (this.dz - ((bh[2] ^ dZ) ^ dZ));
        }
        this.N = b2;
        for (int i2 = (bh[1] ^ dZ) ^ dZ; i2 < C0012al.m.length; i2++) {
            if (b != ((bh[2] ^ dZ) ^ dZ)) {
                if (C0012al.e[i2] == ((bh[2] ^ dZ) ^ dZ)) {
                    this.dz = (bh[12] ^ dZ) ^ dZ;
                }
                if (C0012al.f[i2] == 0 && C0012al.e[i2] == b2) {
                    int i3 = (bh[16] ^ dZ) ^ dZ;
                    if (C0012al.d != null && i2 < C0012al.d.length) {
                        i3 = C0012al.d[i2];
                    }
                    if (!bj || i3 != ((bh[16] ^ dZ) ^ dZ)) {
                        C0063ci c0063ci = new C0063ci(C0012al.m[i2], this, i2 + ((bh[17] ^ dZ) ^ dZ), (Object) null);
                        c0063ci.bT = C0012al.g[i2] == ((bh[2] ^ dZ) ^ dZ) ? (bh[2] ^ dZ) ^ dZ : (bh[1] ^ dZ) ^ dZ;
                        if (i3 >= 0) {
                            c0063ci.e = c[i3];
                        }
                        this.v.addElement(c0063ci);
                    }
                }
            } else if (C0012al.f[i2] != 0) {
                if (C0012al.e[i2] == ((bh[2] ^ dZ) ^ dZ)) {
                    this.dz = (bh[12] ^ dZ) ^ dZ;
                }
                if (C0012al.e[i2] == b2) {
                    int i4 = (bh[16] ^ dZ) ^ dZ;
                    if (C0012al.d != null && i2 < C0012al.d.length) {
                        i4 = C0012al.d[i2];
                    }
                    if (!bj || i4 != ((bh[16] ^ dZ) ^ dZ)) {
                        C0063ci c0063ci2 = new C0063ci(C0012al.m[i2], this, i2 + ((bh[17] ^ dZ) ^ dZ), (Object) null);
                        c0063ci2.bT = C0012al.g[i2] == ((bh[2] ^ dZ) ^ dZ) ? (bh[2] ^ dZ) ^ dZ : (bh[1] ^ dZ) ^ dZ;
                        if (i4 >= 0) {
                            c0063ci2.e = c[i4];
                        }
                        this.v.addElement(c0063ci2);
                    }
                }
            }
        }
        for (int i5 = (bh[1] ^ dZ) ^ dZ; i5 < this.v.size() - ((bh[2] ^ dZ) ^ dZ); i5++) {
            C0063ci c0063ci3 = (C0063ci) this.v.elementAt(i5);
            for (int i6 = i5 + ((bh[2] ^ dZ) ^ dZ); i6 < this.v.size(); i6++) {
                C0063ci c0063ci4 = (C0063ci) this.v.elementAt(i6);
                if (c0063ci4.bT && !c0063ci3.bT) {
                    C0063ci c0063ci5 = c0063ci3;
                    c0063ci3 = c0063ci4;
                    this.v.setElementAt(c0063ci4, i5);
                    this.v.setElementAt(c0063ci5, i6);
                }
            }
        }
        this.bB = C0012al.dq;
        this.cJ = (bh[13] ^ dZ) ^ dZ;
        this.cu = (bh[29] ^ dZ) ^ dZ;
        this.di = aB.ey;
        this.bu = (bh[2] ^ dZ) ^ dZ;
        int i7 = this.cl + (this.df / ((bh[12] ^ dZ) ^ dZ)) + ((bh[0] ^ dZ) ^ dZ);
        this.dF = this.dj + ((bh[13] ^ dZ) ^ dZ);
        this.bu = this.df / (this.cu + this.cJ);
        if (this.bu <= 0) {
            this.bu = (bh[2] ^ dZ) ^ dZ;
        }
        this.dm = (this.v.size() / this.bu) + (this.v.size() % this.bu == 0 ? (bh[1] ^ dZ) ^ dZ : (bh[2] ^ dZ) ^ dZ);
        this.dy = i7 - ((this.bu * (this.cu + this.cJ)) / ((bh[12] ^ dZ) ^ dZ));
        for (int i8 = (bh[1] ^ dZ) ^ dZ; i8 < this.v.size(); i8++) {
            C0063ci c0063ci6 = (C0063ci) this.v.elementAt(i8);
            if (c0063ci6 != null) {
                int i9 = this.dy + ((i8 % this.bu) * (this.cu + this.cJ));
                int i10 = this.dF + ((i8 / this.bu) * (this.di + this.cJ));
                c0063ci6.dm = i9;
                c0063ci6.dn = i10;
                c0063ci6.bV = this.cu;
            }
        }
        this.a = new aT(this.cl, this.dj, this.df, this.dA, (bh[1] ^ dZ) ^ dZ, (bh[1] ^ dZ) ^ dZ, (bh[1] ^ dZ) ^ dZ, (bh[2] ^ dZ) ^ dZ);
        int i11 = (this.dm * (this.di + this.cJ)) - this.dA;
        aT aTVar = this.a;
        if (i11 < 0) {
            i11 = (bh[1] ^ dZ) ^ dZ;
        }
        aTVar.bB = i11;
        if (aTVar.bH > aTVar.bB) {
            aTVar.bH = aTVar.bB;
        }
        if (aTVar.bC > aTVar.bB) {
            aTVar.bC = aTVar.bB;
        }
        this.a.bC = (bh[1] ^ dZ) ^ dZ;
    }

    public void Z() {
        this.bB = C0012al.dq;
        this.cJ = (bh[13] ^ dZ) ^ dZ;
        this.cu = (bh[19] ^ dZ) ^ dZ;
        this.di = aB.ey;
        this.bu = (bh[12] ^ dZ) ^ dZ;
        if (this.v.size() > ((bh[12] ^ dZ) ^ dZ)) {
            this.bu = C0073cs.cl / (this.cu + this.cJ);
        }
        this.dm = (this.v.size() / this.bu) + (this.v.size() % this.bu == 0 ? (bh[1] ^ dZ) ^ dZ : (bh[2] ^ dZ) ^ dZ);
        for (int i = (bh[1] ^ dZ) ^ dZ; i < this.v.size(); i++) {
            C0063ci c0063ci = (C0063ci) this.v.elementAt(i);
            if (c0063ci != null) {
                int i2 = (C0073cs.df - ((this.bu * (this.cu + this.cJ)) / ((bh[12] ^ dZ) ^ dZ))) + ((i % this.bu) * (this.cu + this.cJ));
                int i3 = (C0073cs.dA - ((this.dm * (this.di + this.cJ)) / ((bh[12] ^ dZ) ^ dZ))) + ((i / this.bu) * (this.di + this.cJ));
                c0063ci.dm = i2;
                c0063ci.dn = i3;
                c0063ci.bV = this.cu;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.aB
    public final void C(aA aAVar) {
        int i;
        int i2;
        C0073cs.n(aAVar);
        if (this.bd) {
            if (this.bd) {
                b(aAVar, C0073cs.df - (this.dr / ((bh[12] ^ dZ) ^ dZ)), this.cn);
                this.u.ae(aAVar);
            }
        } else if (!this.aJ) {
            for (int i3 = (bh[1] ^ dZ) ^ dZ; i3 < this.v.size(); i3++) {
                if (this.v.elementAt(i3) != null) {
                    ((C0063ci) this.v.elementAt(i3)).ae(aAVar);
                }
            }
        } else if (this.aJ) {
            aAVar.U((bh[21] ^ dZ) ^ dZ);
            aAVar.c(this.dY, this.dI, this.dN, this.bg);
            C0005ae.a(aAVar, this.bi - ((bh[5] ^ dZ) ^ dZ), this.dU, (bh[17] ^ dZ) ^ dZ, (bh[8] ^ dZ) ^ dZ, (bh[1] ^ dZ) ^ dZ, (bh[2] ^ dZ) ^ dZ);
            C0026az.a.b(aAVar, aM.fD, this.bi, this.dU + ((bh[13] ^ dZ) ^ dZ), (bh[12] ^ dZ) ^ dZ);
            for (int i4 = (bh[1] ^ dZ) ^ dZ; i4 < this.dz; i4++) {
                int i5 = this.ds + (i4 * (this.dT + ((bh[13] ^ dZ) ^ dZ)));
                int i6 = this.dD;
                int i7 = this.bU;
                int i8 = this.dT;
                if (this.N == i4) {
                    i = bh[2] ^ dZ;
                    i2 = dZ;
                } else {
                    i = bh[1] ^ dZ;
                    i2 = dZ;
                }
                C0005ae.a(aAVar, i6, i5, i7, i8, i ^ i2, (bh[2] ^ dZ) ^ dZ);
                C0026az.a.b(aAVar, this.q[i4], this.dD + (this.bU / ((bh[12] ^ dZ) ^ dZ)), i5 + ((bh[13] ^ dZ) ^ dZ), (bh[12] ^ dZ) ^ dZ);
            }
            aAVar.U((bh[22] ^ dZ) ^ dZ);
            aAVar.c(this.dW, this.ea, this.dX, this.bQ);
            String[] strArrA = C0026az.f177F.a(this.p[this.N], this.dX - ((bh[20] ^ dZ) ^ dZ));
            for (int i9 = (bh[1] ^ dZ) ^ dZ; i9 < strArrA.length; i9++) {
                C0026az.d.b(aAVar, strArrA[i9], this.dW + ((bh[13] ^ dZ) ^ dZ), this.ea + ((bh[13] ^ dZ) ^ dZ) + (i9 * ((bh[23] ^ dZ) ^ dZ)), (bh[1] ^ dZ) ^ dZ);
            }
            int i10 = this.dW;
            int i11 = this.ea + this.bQ + ((bh[12] ^ dZ) ^ dZ);
            aAVar.U((bh[24] ^ dZ) ^ dZ);
            aAVar.c(i10, i11, this.dx, this.dx);
            if (bj) {
                aAVar.U((bh[25] ^ dZ) ^ dZ);
                aAVar.c(i10 + ((bh[2] ^ dZ) ^ dZ), i11 + ((bh[2] ^ dZ) ^ dZ), this.dx - ((bh[12] ^ dZ) ^ dZ), this.dx - ((bh[12] ^ dZ) ^ dZ));
            }
            C0026az.a.b(aAVar, this.af, i10 + this.dx + ((bh[12] ^ dZ) ^ dZ), i11, (bh[1] ^ dZ) ^ dZ);
            b(aAVar, (bh[20] ^ dZ) ^ dZ, this.cn);
            aAVar.U((bh[22] ^ dZ) ^ dZ);
            aAVar.c(this.cl, this.dj, this.df, this.dA);
            aAVar.e(this.cl, this.dj, this.df, this.dA);
            aAVar.g((bh[1] ^ dZ) ^ dZ, -this.a.bH);
            for (int i12 = (bh[1] ^ dZ) ^ dZ; i12 < this.v.size(); i12++) {
                C0063ci c0063ci = (C0063ci) this.v.elementAt(i12);
                if (c0063ci != null) {
                    c0063ci.ae(aAVar);
                    if (c0063ci.bT && C0073cs.ih % ((bh[20] ^ dZ) ^ dZ) > ((bh[2] ^ dZ) ^ dZ)) {
                        aAVar.a(C0002ab.f86h, c0063ci.dm + ((bh[26] ^ dZ) ^ dZ), c0063ci.dn, (bh[1] ^ dZ) ^ dZ);
                    }
                }
            }
            C0073cs.C(aAVar);
        }
        super.C(aAVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b(aA aAVar, int i, int i2) {
        int i3 = i - 5;
        this.eb = i3;
        C0005ae.a(aAVar, i3, i2, this.dr, this.dt, (bh[1] ^ dZ) ^ dZ, (bh[2] ^ dZ) ^ dZ);
        C0026az.a.b(aAVar, this.o[this.O], i3 + ((this.dr - ((bh[20] ^ dZ) ^ dZ)) / ((bh[12] ^ dZ) ^ dZ)), i2 + ((bh[13] ^ dZ) ^ dZ), (bh[12] ^ dZ) ^ dZ);
        aAVar.b(cO.bc, (bh[1] ^ dZ) ^ dZ, (bh[6] ^ dZ) ^ dZ, (bh[30] ^ dZ) ^ dZ, (bh[14] ^ dZ) ^ dZ, (bh[1] ^ dZ) ^ dZ, (i3 + this.dr) - ((bh[20] ^ dZ) ^ dZ), i2 + ((bh[31] ^ dZ) ^ dZ), (bh[32] ^ dZ) ^ dZ);
        if (this.bq) {
            this.dB = i2 + this.dt + ((bh[13] ^ dZ) ^ dZ);
            aAVar.U((bh[22] ^ dZ) ^ dZ);
            aAVar.c(i3, this.dB, this.dr, (this.o.length * this.dv) + ((bh[2] ^ dZ) ^ dZ));
            for (int i4 = (bh[1] ^ dZ) ^ dZ; i4 < this.o.length; i4++) {
                C0026az.d.b(aAVar, this.o[i4], i3 + (this.dr / ((bh[12] ^ dZ) ^ dZ)), this.dB + (i4 * this.dv) + ((bh[12] ^ dZ) ^ dZ), (bh[12] ^ dZ) ^ dZ);
                if (this.O == i4) {
                    aAVar.U((bh[33] ^ dZ) ^ dZ);
                    aAVar.g(i3 + ((bh[12] ^ dZ) ^ dZ), this.dB + (i4 * this.dv) + ((bh[2] ^ dZ) ^ dZ), this.dr - ((bh[15] ^ dZ) ^ dZ), this.dv - ((bh[12] ^ dZ) ^ dZ));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void cE() {
        if (C0073cs.b(this.eb, this.cn, this.dr, this.dt) && C0073cs.aC) {
            this.bq = !this.bq ? (bh[2] ^ dZ) ^ dZ : (bh[1] ^ dZ) ^ dZ;
            C0073cs.aC = (bh[1] ^ dZ) ^ dZ;
        }
        if (!this.bq) {
            return;
        }
        int i = (bh[1] ^ dZ) ^ dZ;
        while (true) {
            int i2 = i;
            if (i2 >= this.o.length) {
                return;
            }
            if (C0073cs.c(this.eb, this.dB + ((i2 == true ? 1 : 0) * this.dv), this.dr, this.dv) && C0073cs.bg) {
                if (this.bd) {
                    this.O = i2 == true ? (byte) 1 : (byte) 0;
                } else {
                    d(i2 == true ? 1 : 0, this.N);
                }
                this.bq = (bh[1] ^ dZ) ^ dZ;
                return;
            }
            i = (byte) ((i2 == true ? 1 : 0) + ((bh[2] ^ dZ) ^ dZ));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.aB
    public final void cv() {
        aY.a();
        super.cv();
        if (c == null) {
            c = new Image[(bh[0] ^ dZ) ^ dZ];
            for (int i = (bh[1] ^ dZ) ^ dZ; i < c.length; i++) {
                c[i] = bQ.b(new StringBuffer().append(Y.b("G\u001c\r\b\u0006-\u0017\u000e\f*")).append(i).append(Y.b("F\u0005\u0000\u0000")).toString());
            }
        }
        this.bB = C0012al.dq;
        this.bu = (bh[2] ^ dZ) ^ dZ;
        this.dm = (bh[2] ^ dZ) ^ dZ;
        if (C0073cs.cS) {
            if (C0008ah.a(ae) == null) {
                this.bd = (bh[2] ^ dZ) ^ dZ;
                this.u = new C0063ci(aM.dQ, this, (bh[3] ^ dZ) ^ dZ, (Object) null);
                this.u.dm = C0073cs.df - ((bh[4] ^ dZ) ^ dZ);
                this.u.dn = C0073cs.dA + ((bh[5] ^ dZ) ^ dZ);
                this.v = new cT("");
                this.v.addElement(this.u);
                this.cn = C0073cs.dA - ((bh[6] ^ dZ) ^ dZ);
                this.dr = (bh[7] ^ dZ) ^ dZ;
                this.dt = (bh[8] ^ dZ) ^ dZ;
            } else {
                this.bd = (bh[1] ^ dZ) ^ dZ;
                cu();
                d(this.O, this.N);
            }
        }
        if (this.aJ || this.bd) {
            return;
        }
        this.s = new C0063ci(this.o[(bh[1] ^ dZ) ^ dZ], this, (bh[9] ^ dZ) ^ dZ, (Object) null);
        this.s.dm = (bh[1] ^ dZ) ^ dZ;
        this.s.dn = (bh[1] ^ dZ) ^ dZ;
        this.r = new C0063ci(this.o[(bh[2] ^ dZ) ^ dZ], this, (bh[10] ^ dZ) ^ dZ, (Object) null);
        this.r.dm = (bh[5] ^ dZ) ^ dZ;
        this.r.dn = (bh[1] ^ dZ) ^ dZ;
        this.v = new cT("");
        this.v.addElement(this.s);
        this.v.addElement(this.r);
        Z();
    }

    public void cu() {
        byte[] bArrA = C0008ah.a(ae);
        try {
            this.O = bArrA[(bh[1] ^ dZ) ^ dZ];
            this.P = bArrA[(bh[2] ^ dZ) ^ dZ];
        } catch (Exception e) {
            int i = (bh[1] ^ dZ) ^ dZ;
            this.P = i == true ? (byte) 1 : (byte) 0;
            this.O = i == true ? (byte) 1 : (byte) 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void cf() {
        if (!this.aJ) {
            return;
        }
        int i = (bh[1] ^ dZ) ^ dZ;
        if (this.a != null) {
            this.a.eN();
            if (C0073cs.b(this.cl, (bh[1] ^ dZ) ^ dZ, this.df, C0073cs.dj)) {
                this.a.eM();
            }
            i = this.a.bH;
        }
        if (C0073cs.b(this.cl, this.dj, this.df, this.dA)) {
            int i2 = ((C0073cs.dP - this.dy) / (this.cu + this.cJ)) + ((((C0073cs.dJ - this.dF) + i) / (this.di + this.cJ)) * this.bu);
            int size = this.v.size();
            if (i2 >= 0 && i2 < size) {
                this.bB = i2;
                for (int i3 = (bh[1] ^ dZ) ^ dZ; i3 < this.v.size(); i3++) {
                    C0063ci c0063ci = (C0063ci) this.v.elementAt(i3);
                    if (c0063ci != null) {
                        if (i3 != this.bB) {
                            c0063ci.bd = (bh[1] ^ dZ) ^ dZ;
                        } else if (c0063ci.d((bh[1] ^ dZ) ^ dZ, i)) {
                            c0063ci.gW();
                        }
                    }
                }
            }
        }
        if (C0073cs.b(this.dW - ((bh[12] ^ dZ) ^ dZ), this.ea + this.bQ, this.dx + ((bh[15] ^ dZ) ^ dZ), this.dx + ((bh[15] ^ dZ) ^ dZ)) && C0073cs.aC) {
            bj = !bj ? (bh[2] ^ dZ) ^ dZ : (bh[1] ^ dZ) ^ dZ;
            a(this.O, this.N);
        }
        if (this.dz == ((bh[2] ^ dZ) ^ dZ)) {
            return;
        }
        int i4 = (bh[1] ^ dZ) ^ dZ;
        while (true) {
            int i5 = i4;
            if (i5 >= this.dz) {
                return;
            }
            if (C0073cs.c(this.dD, this.ds + ((i5 == true ? 1 : 0) * (this.dT + ((bh[13] ^ dZ) ^ dZ))), this.bU, this.dT) && C0073cs.bg) {
                a(this.O, i5 == true ? (byte) 1 : (byte) 0);
                return;
            }
            i4 = (byte) ((i5 == true ? 1 : 0) + ((bh[2] ^ dZ) ^ dZ));
        }
    }

    private static void dA() {
        bh = new int[35];
        bh[0] = "   ".length();
        bh[1] = (18 ^ 55) & ((158 ^ 187) ^ (-1));
        bh[2] = " ".length();
        bh[3] = (-13313) & 14311;
        bh[4] = (208 ^ 177) ^ (58 ^ 125);
        bh[5] = (((107 + 76) - 166) + 144) ^ (((2 + 84) - (-38)) + 23);
        bh[6] = (211 ^ 140) ^ (192 ^ 129);
        bh[7] = 243 ^ 181;
        bh[8] = 55 ^ 35;
        bh[9] = 113 ^ 19;
        bh[10] = 31 ^ 126;
        bh[11] = 6 ^ 9;
        bh[12] = "  ".length();
        bh[13] = 3 ^ 6;
        bh[14] = 155 ^ 157;
        bh[15] = (((178 + 20) - 61) + 44) ^ (((113 + 11) - 66) + 119);
        bh[16] = -" ".length();
        bh[17] = (((6 + 215) - 131) + 165) ^ (((83 + 140) - 101) + 33);
        bh[18] = ((33 + 35) - 7) + 139;
        bh[19] = (((77 + 62) - 132) + 212) ^ (((77 + 30) - 76) + 98);
        bh[20] = 140 ^ 134;
        bh[21] = (-((-6449) & 15675)) & (-4097) & 14614463;
        bh[22] = (-2) & 10254675;
        bh[23] = 127 ^ 116;
        bh[24] = (-1) & 16777215;
        bh[25] = (-142) & 3329471;
        bh[26] = 70 ^ 122;
        bh[27] = 143 ^ 135;
        bh[28] = (119 ^ 19) ^ (21 ^ 33);
        bh[29] = 7 ^ 75;
        bh[30] = 132 ^ 141;
        bh[31] = 205 ^ 195;
        bh[32] = (91 ^ 0) ^ (62 ^ 68);
        bh[33] = (-((-19527) & 24303)) & (-1346) & 15597565;
        bh[34] = (-18185) & 574943112;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.InterfaceC0076cv
    public final void a(int i, Object obj) {
        C0007ag.k(new StringBuffer().append(Y.b("\u0018\u0010\u001c\u0001\u0007\u0017\u001fO\u001c\u0007\u0001\t\u000fE!\n\u001a\u0003\u000b\u0015;\u0006\u0000U")).append(i).toString());
        switch (i) {
            case 97:
                if (this.aJ) {
                    return;
                }
                this.v.removeAllElements();
                for (int i2 = (bh[1] ^ dZ) ^ dZ; i2 < C0012al.m.length; i2++) {
                    if (C0012al.f[i2] != 0) {
                        this.v.addElement(new C0063ci(C0012al.m[i2], this, i2 + ((bh[17] ^ dZ) ^ dZ), (Object) null));
                    }
                }
                Z();
                return;
            case 98:
                if (this.aJ) {
                    return;
                }
                this.v.removeAllElements();
                for (int i3 = (bh[1] ^ dZ) ^ dZ; i3 < C0012al.m.length; i3++) {
                    if (C0012al.f[i3] == 0) {
                        this.v.addElement(new C0063ci(C0012al.m[i3], this, i3 + ((bh[17] ^ dZ) ^ dZ), (Object) null));
                    }
                }
                Z();
                return;
            case 99:
                C0015ao.a().dY();
                C0012al.a(this.bB, (bh[1] ^ dZ) ^ dZ);
                break;
            case 999:
                byte[] bArr = new byte[(bh[12] ^ dZ) ^ dZ];
                bArr[(bh[1] ^ dZ) ^ dZ] = this.O;
                bArr[(bh[2] ^ dZ) ^ dZ] = this.P;
                C0008ah.a(ae, bArr);
                d(this.O, (bh[1] ^ dZ) ^ dZ);
                return;
            default:
                C0015ao.a().dZ();
                C0012al.a(i - ((bh[17] ^ dZ) ^ dZ), (bh[2] ^ dZ) ^ dZ);
                C0012al.cP();
                if (C0073cs.f347a == null) {
                    C0073cs.f347a = new C0012al();
                }
                break;
        }
        C0073cs.f347a.dv();
        C0073cs.f347a.cv();
    }

    public C0013am() {
        String[] strArr = new String[(bh[0] ^ dZ) ^ dZ];
        strArr[(bh[1] ^ dZ) ^ dZ] = Y.b("<\u001cố\t\u000fE$\u0006ắ\u0001");
        strArr[(bh[2] ^ dZ) ^ dZ] = Y.b("-\u001b\t\u000b\u0001\u0016\u001a");
        strArr[(bh[12] ^ dZ) ^ dZ] = Y.b("!\u001b\n\b");
        String[] strArr2 = new String[(bh[12] ^ dZ) ^ dZ];
        strArr2[(bh[1] ^ dZ) ^ dZ] = Y.b("><Ẩ3H+3\"");
        strArr2[(bh[2] ^ dZ) ^ dZ] = Y.b("/9!%))");
        this.o = strArr2;
        String[] strArr3 = new String[(bh[12] ^ dZ) ^ dZ];
        strArr3[(bh[1] ^ dZ) ^ dZ] = Y.b("%\u0094\u0017G\u000b\rẕO\u001c\u001c\u0084\u0012H\u0006\u001a\u001aề\u001b");
        strArr3[(bh[2] ^ dZ) ^ dZ] = Y.b("%\u0094\u0017G\u000b\rẕO;\u0000\u001e\u0002\u001a");
        this.q = strArr3;
        String[] strArr4 = new String[(bh[12] ^ dZ) ^ dZ];
        strArr4[(bh[1] ^ dZ) ^ dZ] = Y.b("%\u0094\u0017G\u000b\rẕO\u001c\u001c\u0084\u0012H\u0006\u001a\u001aề\u001bTm<\fọ\u0001H\u0001\u001c\u008b\u0006\rR\b\t\u0018\u000bG\n\u0089\u001c\u0007H\u0001\u0006Ǘẵ\u000b\u0015A");
        strArr4[(bh[2] ^ dZ) ^ dZ] = Y.b("%\u0094\u0017G\u000b\rẕO;\u0000\u001e\u0002\u001a_xOE>\u0006\u0093\u0006\u0002R\u001b\u0000ẶN\u0000\u0001\u0004\u001dO\fẾ\r\u000fH\u0013\u0092\u0001\u000f[dG\u0010VR<ẁ\u0016N\nỉ\u000b\u001aeH\r]G<\fẳ\u0002H\u001bŭ\t\u000foR\u0017[U8\u0087\u0006\u0002xO\u0010FN1ễ\u0011R\u001f\u0000Ờ\u0003G\u0003\r\u0093\f");
        this.p = strArr4;
        this.af = Y.b("+\u001dầG\u0000\fẵ\u0001H\u0001\u0006ẬH\b\u0093\u0016H\u0016\u0006ẀHŴ\u0091O\u000b\u001dǏ\u000eF");
        byte bCurrentTimeMillis = (byte) (System.currentTimeMillis() % 9);
        C0023aw.dO = bCurrentTimeMillis;
        if (bCurrentTimeMillis == ((bh[13] ^ dZ) ^ dZ) || C0023aw.dO == ((bh[14] ^ dZ) ^ dZ)) {
            C0023aw.dO = (bh[15] ^ dZ) ^ dZ;
        }
        C0075cu.l((bh[16] ^ dZ) ^ dZ, (bh[16] ^ dZ) ^ dZ);
        C0075cu.iR = (bh[17] ^ dZ) ^ dZ;
        C0075cu.iW = (bh[18] ^ dZ) ^ dZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void d(int i, int i2) {
        this.bd = (bh[1] ^ dZ) ^ dZ;
        if (bQ.bB != ((bh[2] ^ dZ) ^ dZ)) {
            this.aJ = (bh[2] ^ dZ) ^ dZ;
        }
        this.dx = (bh[20] ^ dZ) ^ dZ;
        this.dN = (C0073cs.cl / ((bh[0] ^ dZ) ^ dZ)) << ((bh[2] ^ dZ) ^ dZ);
        this.bg = (C0073cs.dj / ((bh[0] ^ dZ) ^ dZ)) << ((bh[2] ^ dZ) ^ dZ);
        this.dY = (C0073cs.cl - this.dN) / ((bh[12] ^ dZ) ^ dZ);
        this.dI = ((C0073cs.dj - this.bg) / ((bh[12] ^ dZ) ^ dZ)) + ((bh[8] ^ dZ) ^ dZ);
        this.bi = C0073cs.cl / ((bh[12] ^ dZ) ^ dZ);
        this.dU = this.dI - ((bh[6] ^ dZ) ^ dZ);
        this.df = (this.dN / ((bh[0] ^ dZ) ^ dZ)) << ((bh[2] ^ dZ) ^ dZ);
        this.bU = (this.dN - this.df) - ((bh[11] ^ dZ) ^ dZ);
        if (this.bU < ((bh[28] ^ dZ) ^ dZ)) {
            this.bU = (bh[28] ^ dZ) ^ dZ;
            this.df = (this.dN - this.bU) - ((bh[11] ^ dZ) ^ dZ);
        }
        this.dA = (this.bg - ((bh[20] ^ dZ) ^ dZ)) - this.dx;
        this.cl = ((this.dY + this.dN) - this.df) - ((bh[13] ^ dZ) ^ dZ);
        this.dj = this.dI + ((bh[13] ^ dZ) ^ dZ);
        this.dD = this.dY + ((bh[13] ^ dZ) ^ dZ);
        this.ds = this.dI + ((bh[13] ^ dZ) ^ dZ);
        this.dT = (bh[8] ^ dZ) ^ dZ;
        this.dW = this.dY + ((bh[13] ^ dZ) ^ dZ);
        this.ea = this.dI + (this.q.length * (this.dT + ((bh[13] ^ dZ) ^ dZ))) + ((bh[13] ^ dZ) ^ dZ);
        this.dX = this.bU;
        this.bQ = (this.bg - ((((bh[13] ^ dZ) ^ dZ) + (this.q.length * (this.dT + ((bh[13] ^ dZ) ^ dZ)))) + ((bh[13] ^ dZ) ^ dZ))) - this.dx;
        this.cn = (bh[20] ^ dZ) ^ dZ;
        this.dr = (bh[7] ^ dZ) ^ dZ;
        this.dt = (bh[8] ^ dZ) ^ dZ;
        a((byte) i, (byte) i2);
    }

    static {
        dA();
        ae = Y.b("\t\u0007\u000b\u00067\u0016\u0017\u0003\r\u0016\u001a");
        dZ = bh[34];
    }

    @Override // nro.aB
    public final void dj() {
        super.dj();
        int i = this.bB % this.bu;
        int i2 = this.bB / this.bu;
        if (C0073cs.e[(bh[15] ^ dZ) ^ dZ]) {
            if (i > 0) {
                this.bB -= (bh[2] ^ dZ) ^ dZ;
            }
            C0073cs.e[(bh[15] ^ dZ) ^ dZ] = ((bh[1] ^ dZ) ^ dZ) == true ? 1 : 0;
        } else if (C0073cs.e[(bh[14] ^ dZ) ^ dZ]) {
            if (i < this.bu - ((bh[2] ^ dZ) ^ dZ)) {
                this.bB += (bh[2] ^ dZ) ^ dZ;
            }
            C0073cs.e[(bh[14] ^ dZ) ^ dZ] = ((bh[1] ^ dZ) ^ dZ) == true ? 1 : 0;
        } else if (C0073cs.e[(bh[12] ^ dZ) ^ dZ]) {
            if (i2 > 0) {
                this.bB -= this.bu;
            }
            C0073cs.e[(bh[12] ^ dZ) ^ dZ] = ((bh[1] ^ dZ) ^ dZ) == true ? 1 : 0;
        } else if (C0073cs.e[(bh[27] ^ dZ) ^ dZ]) {
            System.out.println(new StringBuffer().append(Y.b("EXCJEH_BEXC\u0011\u0007E\u001f\u000e\u0001\u001b=\u0002\u0004\u0000\u0011\u001bRU")).append(this.bB).toString());
            if (i2 < this.dm - ((bh[2] ^ dZ) ^ dZ)) {
                this.bB += this.bu;
            }
            C0073cs.e[(bh[27] ^ dZ) ^ dZ] = ((bh[1] ^ dZ) ^ dZ) == true ? 1 : 0;
        }
        if (this.bB < 0) {
            this.bB = (bh[1] ^ dZ) ^ dZ;
        }
        if (this.bB >= this.v.size()) {
            this.bB = this.v.size() - ((bh[2] ^ dZ) ^ dZ);
        }
        if (C0073cs.e[(bh[13] ^ dZ) ^ dZ]) {
            ((C0063ci) this.v.elementAt(i)).gW();
            C0073cs.e[(bh[13] ^ dZ) ^ dZ] = ((bh[1] ^ dZ) ^ dZ) == true ? 1 : 0;
        }
        C0073cs.cE();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.aB
    public final void bZ() {
        int i = C0075cu.iR + ((bh[2] ^ dZ) ^ dZ);
        C0075cu.iR = i;
        if (i > (C0073cs.cl * ((bh[0] ^ dZ) ^ dZ)) + ((bh[17] ^ dZ) ^ dZ)) {
            C0075cu.iR = (bh[17] ^ dZ) ^ dZ;
        }
        if (!this.aJ) {
            for (int i2 = (bh[1] ^ dZ) ^ dZ; i2 < this.v.size(); i2++) {
                C0063ci c0063ci = (C0063ci) this.v.elementAt(i2);
                if (C0073cs.cS) {
                    if (c0063ci != null && c0063ci.E()) {
                        C0007ag.k(new StringBuffer().append(Y.b("\u001b\u0010\u0002\u000b\u0004\t\u0017\f\u001cUNGHER")).append(this.bB).append(Y.b("HUN")).append(c0063ci.f326a).toString());
                        c0063ci.gW();
                    }
                } else if (i2 == this.bB) {
                    if (C0073cs.ih % ((bh[20] ^ dZ) ^ dZ) < ((bh[15] ^ dZ) ^ dZ)) {
                        c0063ci.bd = (bh[2] ^ dZ) ^ dZ;
                    } else {
                        c0063ci.bd = (bh[1] ^ dZ) ^ dZ;
                    }
                    this.t = new C0063ci(aM.co, this, c0063ci.bD, (Object) null);
                    this.y = this.t;
                } else {
                    c0063ci.bd = (bh[1] ^ dZ) ^ dZ;
                }
            }
        }
        cf();
        cE();
        C0012al.cf();
    }
}
