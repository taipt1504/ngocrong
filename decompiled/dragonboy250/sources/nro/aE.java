package nro;

import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/aE.class */
public final class aE extends AbstractC0045br implements InterfaceC0076cv {
    public Image I;
    public int dS;
    public int bH;
    public int bB;
    public int cu;
    public int di;
    public C0063ci s;
    public cW a;
    public String[] v;
    public static aE b;
    public static int dI;
    private static int[] bE;
    public int dy;
    public static final int eC;
    public static aE c;

    /* JADX INFO: renamed from: bB, reason: collision with other field name */
    public static boolean f41bB;
    public int cJ;
    public static long ag;

    /* JADX INFO: renamed from: v, reason: collision with other field name */
    public C0063ci f42v;
    public static int dW;
    public C0063ci r;
    public int dT;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public String[] f44c;
    public static String U;
    public static long ah;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static C0009ai f45b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    public static cW f46b;
    public static int dL;
    public int bD;
    public int ea;
    public int bC = (bE[0] ^ eC) ^ eC;
    public byte W = ((bE[1] ^ eC) ^ eC) == true ? 1 : 0;
    public byte O = ((bE[1] ^ eC) ^ eC) == true ? 1 : 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public boolean[] f43a = new boolean[(bE[2] ^ eC) ^ eC];
    public int dX = (bE[1] ^ eC) ^ eC;
    public int bQ = (bE[1] ^ eC) ^ eC;
    public int cn = (bE[1] ^ eC) ^ eC;
    public boolean bm = (bE[1] ^ eC) ^ eC;
    public int dt = (bE[1] ^ eC) ^ eC;
    public int dz = (bE[1] ^ eC) ^ eC;

    public static void a(String str, int i, cW cWVar) {
        C0075cu.b.e(str, (bE[1] ^ eC) ^ eC);
    }

    public static void a(String str, cW cWVar) {
        U = str;
        f46b = cWVar;
        if (c == null) {
            a(U, (bE[3] ^ eC) ^ eC, f46b);
            U = null;
            f46b = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.InterfaceC0076cv
    public final void a(int i, Object obj) {
        if (i == ((bE[29] ^ eC) ^ eC)) {
            try {
                hero69.f545a.platformRequest((String) obj);
            } catch (Exception e) {
                e.printStackTrace();
            }
            hero69.f545a.notifyDestroyed();
            C0073cs.dg();
        }
        if (i == ((bE[30] ^ eC) ^ eC)) {
            f45b = null;
            C0059ce.e = null;
            b = null;
            C0075cu.b.br = (bE[4] ^ eC) ^ eC;
            C0059ce.cs = (bE[1] ^ eC) ^ eC;
            if (f41bB) {
                C0075cu.b.b.bD = (bE[1] ^ eC) ^ eC;
                C0075cu.b.b.a.bH = (bE[9] ^ eC) ^ eC;
            }
        }
        if (i != ((bE[31] ^ eC) ^ eC) || dW > 0) {
            return;
        }
        int i2 = c.dy + 1;
        if (i2 < c.f44c.length) {
            aE aEVarM37a = m37a(c.f44c[i2], c.bH, c.a);
            aEVarM37a.dy = i2;
            aEVarM37a.f44c = c.f44c;
            aEVarM37a.f42v = c.f42v;
            c = aEVarM37a;
            return;
        }
        C0059ce.e = null;
        c = null;
        C0075cu.b.br = (bE[4] ^ eC) ^ eC;
        C0059ce.cs = (bE[1] ^ eC) ^ eC;
        if (U != null) {
            a(U, (bE[3] ^ eC) ^ eC, f46b);
            U = null;
            f46b = null;
        } else if (f41bB) {
            C0075cu.b.b.bD = (bE[1] ^ eC) ^ eC;
            for (int i3 = (bE[1] ^ eC) ^ eC; i3 < C0075cu.b.b.f194s.size(); i3++) {
                if (((cC) C0075cu.b.b.f194s.elementAt(i3)).bH == ((bE[32] ^ eC) ^ eC)) {
                    ((cC) C0075cu.b.b.f194s.elementAt(i3)).bH = (bE[9] ^ eC) ^ eC;
                }
            }
        }
    }

    public void l(int i) {
        int i2 = dI + (i * ((bE[7] ^ eC) ^ eC));
        dI = i2;
        if (i2 < 0) {
            dI = (bE[1] ^ eC) ^ eC;
        }
        if (dI > this.cJ) {
            dI = this.cJ;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static aE m37a(String str, int i, cW cWVar) {
        C0007ag.k(Y.b(")1*G8*\""));
        C0007ag.k(C0059ce.m206c().c != null ? Y.b("I\u001b\u001b\u000b\u0004") : Y.b("\u0006\u0000\u0002\u000b"));
        dW = (bE[9] ^ eC) ^ eC;
        aE aEVar = new aE();
        aEVar.bC = (C0073cs.cl - ((bE[10] ^ eC) ^ eC)) - (C0073cs.f350a.aJ ? C0073cs.f350a.bB : (bE[1] ^ eC) ^ eC);
        if (aEVar.bC > ((bE[11] ^ eC) ^ eC)) {
            aEVar.bC = (bE[11] ^ eC) ^ eC;
        }
        if (str.length() < ((bE[9] ^ eC) ^ eC)) {
            aEVar.bC = (bE[12] ^ eC) ^ eC;
        }
        if (C0073cs.cl == ((bE[13] ^ eC) ^ eC)) {
            aEVar.bC = (bE[13] ^ eC) ^ eC;
        }
        aEVar.v = C0026az.e.a(str, aEVar.bC - ((bE[9] ^ eC) ^ eC));
        aEVar.bH = i;
        aEVar.a = cWVar;
        C0059ce.e = aEVar;
        aEVar.di = (((bE[14] ^ eC) ^ eC) - aEVar.bB) + (aEVar.v.length * ((bE[7] ^ eC) ^ eC)) + ((bE[9] ^ eC) ^ eC);
        if (aEVar.di > C0073cs.dj - ((bE[15] ^ eC) ^ eC)) {
            aEVar.di = C0073cs.dj - ((bE[15] ^ eC) ^ eC);
        }
        AbstractC0045br.F.addElement(aEVar);
        f41bB = (bE[1] ^ eC) ^ eC;
        if (cWVar != null && cWVar.hf == ((bE[5] ^ eC) ^ eC)) {
            f41bB = (bE[4] ^ eC) ^ eC;
            C0075cu.b.e("", (bE[4] ^ eC) ^ eC);
        }
        long jA = bQ.a();
        ah = jA;
        ag = jA;
        return aEVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(String str, int i, cW cWVar) {
        String[] strArr = new String[(bE[4] ^ eC) ^ eC];
        strArr[(bE[1] ^ eC) ^ eC] = str;
        if (cWVar.hf != ((bE[5] ^ eC) ^ eC) && C0075cu.b.bs) {
            C0075cu.b.br = (bE[1] ^ eC) ^ eC;
        }
        C0059ce.cs = (bE[4] ^ eC) ^ eC;
        aE aEVarM37a = m37a(strArr[(bE[1] ^ eC) ^ eC], (bE[3] ^ eC) ^ eC, cWVar);
        b = aEVarM37a;
        aEVarM37a.dS = (bE[5] ^ eC) ^ eC;
        b.bD = ((C0073cs.cl / ((bE[6] ^ eC) ^ eC)) - (b.bC / ((bE[6] ^ eC) ^ eC))) - ((bE[4] ^ eC) ^ eC);
        b.cu = (C0073cs.dj - ((bE[2] ^ eC) ^ eC)) - b.di;
        b.dy = (bE[1] ^ eC) ^ eC;
        b.f44c = strArr;
        C0009ai c0009ai = new C0009ai();
        f45b = c0009ai;
        c0009ai.a(b.v.length, (bE[7] ^ eC) ^ eC, b.bD, (b.cu - b.dS) + ((bE[7] ^ eC) ^ eC), b.bC + ((bE[6] ^ eC) ^ eC), b.di - ((bE[8] ^ eC) ^ eC), (bE[4] ^ eC) ^ eC, (bE[4] ^ eC) ^ eC);
        aY.a();
    }

    public final void a(aA aAVar, int i) {
        int i2;
        int i3 = this.bD;
        int i4 = this.cu;
        int i5 = this.bC;
        int iL = aAVar.l();
        int iP = aAVar.p();
        aAVar.g((bE[1] ^ eC) ^ eC, -i);
        if ((i3 <= 0 || i4 <= 0) && !C0073cs.f345a.aJ) {
            return;
        }
        int i6 = (bE[22] ^ eC) ^ eC;
        for (int i7 = (bE[1] ^ eC) ^ eC; i7 < this.v.length; i7++) {
            if (this.v[i7].startsWith(Y.b("EX"))) {
                aAVar.U((bE[19] ^ eC) ^ eC);
                aAVar.c(i3 + ((bE[9] ^ eC) ^ eC), ((this.cu + this.bB) + (i7 * ((bE[7] ^ eC) ^ eC))) - ((bE[23] ^ eC) ^ eC), i5 - ((bE[2] ^ eC) ^ eC), (bE[4] ^ eC) ^ eC);
            } else {
                C0026az c0026az = C0026az.d;
                int i8 = (bE[6] ^ eC) ^ eC;
                String str = this.v[i7];
                if (this.v[i7].startsWith(Y.b("\u0014"))) {
                    String[] strArrA = C0007ag.a(this.v[i7], Y.b("\u0014"), (bE[1] ^ eC) ^ eC);
                    if (strArrA.length == ((bE[24] ^ eC) ^ eC)) {
                        str = strArrA[(bE[6] ^ eC) ^ eC];
                    }
                    if (strArrA.length == ((bE[25] ^ eC) ^ eC)) {
                        str = strArrA[(bE[24] ^ eC) ^ eC];
                        i8 = Integer.parseInt(strArrA[(bE[6] ^ eC) ^ eC]);
                    }
                    int i9 = Integer.parseInt(strArrA[(bE[4] ^ eC) ^ eC]);
                    i2 = i9;
                    i6 = i9;
                } else {
                    i2 = i6;
                }
                switch (i2) {
                    case -1:
                        c0026az = C0026az.d;
                        break;
                    case 0:
                        c0026az = C0026az.u;
                        break;
                    case 1:
                        c0026az = C0026az.q;
                        break;
                    case 2:
                        c0026az = C0026az.B;
                        break;
                }
                if (this.v[i7].startsWith(Y.b("T"))) {
                    String[] strArrA2 = C0007ag.a(C0007ag.a(this.v[i7], Y.b("T"), (bE[1] ^ eC) ^ eC)[(bE[4] ^ eC) ^ eC], Y.b("V"), (bE[4] ^ eC) ^ eC);
                    if (this.ea == 0) {
                        this.ea = Integer.parseInt(strArrA2[(bE[4] ^ eC) ^ eC]);
                    } else {
                        long jA = bQ.a();
                        ag = jA;
                        if (jA - ah >= 1000) {
                            ah = ag;
                            this.ea -= (bE[4] ^ eC) ^ eC;
                        }
                    }
                    c0026az.b(aAVar, new StringBuffer().append(this.ea).append(Y.b("H")).append(strArrA2[(bE[6] ^ eC) ^ eC]).toString(), this.bD + (this.bC / ((bE[6] ^ eC) ^ eC)), ((this.cu + this.bB) + (i7 * ((bE[7] ^ eC) ^ eC))) - this.dS, i8);
                } else {
                    if (i8 == ((bE[6] ^ eC) ^ eC)) {
                        c0026az.b(aAVar, str, this.bD + (this.bC / ((bE[6] ^ eC) ^ eC)), ((this.cu + this.bB) + (i7 * ((bE[7] ^ eC) ^ eC))) - this.dS, i8);
                    }
                    if (i8 == ((bE[4] ^ eC) ^ eC)) {
                        c0026az.b(aAVar, str, (this.bD + this.bC) - ((bE[5] ^ eC) ^ eC), ((this.cu + this.bB) + (i7 * ((bE[7] ^ eC) ^ eC))) - this.dS, i8);
                    }
                }
            }
        }
        C0073cs.C(aAVar);
        aAVar.g(iL, iP);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.AbstractC0045br
    public final void C(aA aAVar) {
        int i;
        if (C0075cu.m227a().cI && C0075cu.m227a().f425dM) {
            return;
        }
        C0073cs.C(aAVar);
        int i2 = this.bD;
        int i3 = this.cu;
        int i4 = this.bC + ((bE[6] ^ eC) ^ eC);
        int i5 = this.di;
        if ((i2 <= 0 || i3 <= 0) && !C0073cs.f345a.aJ) {
            return;
        }
        if (this.a != null) {
            C0020at.b(aAVar, this.a.cR, this.bD + ((bE[18] ^ eC) ^ eC), this.cu + (C0073cs.ih % ((bE[9] ^ eC) ^ eC) > ((bE[6] ^ eC) ^ eC) ? (bE[1] ^ eC) ^ eC : (bE[4] ^ eC) ^ eC), (bE[1] ^ eC) ^ eC, C0033bf.bF);
        }
        if (this.dT != 0) {
            C0020at.b(aAVar, this.dT, this.bD + (i4 / ((bE[6] ^ eC) ^ eC)), ((this.cu + this.di) - ((bE[14] ^ eC) ^ eC)) + (C0073cs.ih % ((bE[9] ^ eC) ^ eC) > ((bE[6] ^ eC) ^ eC) ? (bE[1] ^ eC) ^ eC : (bE[4] ^ eC) ^ eC), (bE[1] ^ eC) ^ eC, C0033bf.cu);
        }
        C0005ae.a(aAVar, i2, i3, i4, i5, (bE[19] ^ eC) ^ eC, (bE[1] ^ eC) ^ eC);
        if (f45b != null) {
            aAVar.e(i2, i3, i4, i5 - ((bE[20] ^ eC) ^ eC));
            aAVar.g((bE[1] ^ eC) ^ eC, -f45b.bF);
        }
        int iL = (bE[1] ^ eC) ^ eC;
        int iP = (bE[1] ^ eC) ^ eC;
        if (this.bm) {
            iL = aAVar.l();
            iP = aAVar.p();
            aAVar.e(i2, i3 + ((bE[4] ^ eC) ^ eC), i4, i5 - ((bE[21] ^ eC) ^ eC));
            aAVar.g((bE[1] ^ eC) ^ eC, -dI);
        }
        int i6 = (bE[22] ^ eC) ^ eC;
        for (int i7 = (bE[1] ^ eC) ^ eC; i7 < this.v.length; i7++) {
            if (this.v[i7].startsWith(Y.b("EX"))) {
                aAVar.U((bE[1] ^ eC) ^ eC);
                aAVar.c(i2 + ((bE[9] ^ eC) ^ eC), this.cu + this.bB + (i7 * ((bE[7] ^ eC) ^ eC)) + ((bE[23] ^ eC) ^ eC), i4 - ((bE[2] ^ eC) ^ eC), (bE[4] ^ eC) ^ eC);
            } else {
                C0026az c0026az = C0026az.f177F;
                int i8 = (bE[6] ^ eC) ^ eC;
                String str = this.v[i7];
                if (this.v[i7].startsWith(Y.b("\u0014"))) {
                    String[] strArrA = C0007ag.a(this.v[i7], Y.b("\u0014"), (bE[1] ^ eC) ^ eC);
                    if (strArrA.length == ((bE[24] ^ eC) ^ eC)) {
                        str = strArrA[(bE[6] ^ eC) ^ eC];
                    }
                    if (strArrA.length == ((bE[25] ^ eC) ^ eC)) {
                        str = strArrA[(bE[24] ^ eC) ^ eC];
                        i8 = Integer.parseInt(strArrA[(bE[6] ^ eC) ^ eC]);
                    }
                    int i9 = Integer.parseInt(strArrA[(bE[4] ^ eC) ^ eC]);
                    i = i9;
                    i6 = i9;
                } else {
                    i = i6;
                }
                switch (i) {
                    case -1:
                        c0026az = C0026az.f177F;
                        break;
                    case 0:
                        c0026az = C0026az.a;
                        break;
                    case 1:
                        c0026az = C0026az.q;
                        break;
                    case 2:
                        c0026az = C0026az.E;
                        break;
                    case 3:
                        c0026az = C0026az.e;
                        break;
                    case 4:
                        c0026az = C0026az.l;
                        break;
                    case 5:
                        c0026az = C0026az.L;
                        break;
                    case 7:
                        c0026az = C0026az.B;
                        break;
                    case 8:
                        c0026az = C0026az.b;
                        break;
                    case 9:
                        c0026az = C0026az.b;
                        break;
                }
                if (this.v[i7].startsWith(Y.b("T"))) {
                    String[] strArrA2 = C0007ag.a(C0007ag.a(this.v[i7], Y.b("T"), (bE[1] ^ eC) ^ eC)[(bE[4] ^ eC) ^ eC], Y.b("V"), (bE[4] ^ eC) ^ eC);
                    if (this.ea == 0) {
                        this.ea = Integer.parseInt(strArrA2[(bE[4] ^ eC) ^ eC]);
                    } else {
                        long jA = bQ.a();
                        ag = jA;
                        if (jA - ah >= 1000) {
                            ah = ag;
                            this.ea -= (bE[4] ^ eC) ^ eC;
                        }
                    }
                    c0026az.b(aAVar, new StringBuffer().append(this.ea).append(Y.b("H")).append(strArrA2[(bE[6] ^ eC) ^ eC]).toString(), this.bD + (this.bC / ((bE[6] ^ eC) ^ eC)), (((this.cu + this.bB) + (i7 * ((bE[7] ^ eC) ^ eC))) - this.dS) + ((bE[7] ^ eC) ^ eC), i8);
                } else {
                    if (i8 == ((bE[6] ^ eC) ^ eC)) {
                        c0026az.b(aAVar, str, this.bD + (this.bC / ((bE[6] ^ eC) ^ eC)), (((this.cu + this.bB) + (i7 * ((bE[7] ^ eC) ^ eC))) - this.dS) + ((bE[7] ^ eC) ^ eC), i8);
                    }
                    if (i8 == ((bE[4] ^ eC) ^ eC)) {
                        c0026az.b(aAVar, str, (this.bD + this.bC) - ((bE[5] ^ eC) ^ eC), (((this.cu + this.bB) + (i7 * ((bE[7] ^ eC) ^ eC))) - this.dS) + ((bE[7] ^ eC) ^ eC), i8);
                    }
                }
            }
        }
        if (this.bm) {
            C0073cs.C(aAVar);
            aAVar.g(iL, iP);
        }
        if (this.O > ((bE[25] ^ eC) ^ eC)) {
            this.bQ = (this.O + ((bE[4] ^ eC) ^ eC)) / ((bE[6] ^ eC) ^ eC);
            this.dX = this.O - this.bQ;
            int[] iArr = new int[this.O];
            int[] iArr2 = new int[this.O];
            for (int i10 = (bE[1] ^ eC) ^ eC; i10 < this.bQ; i10++) {
                aAVar.a(C0002ab.f131o, ((i2 + (i4 / ((bE[6] ^ eC) ^ eC))) - ((this.bQ * ((bE[2] ^ eC) ^ eC)) / ((bE[6] ^ eC) ^ eC))) + (i10 * ((bE[2] ^ eC) ^ eC)) + aA.a(C0002ab.f131o), (i3 + i5) - ((bE[21] ^ eC) ^ eC), (bE[24] ^ eC) ^ eC);
                iArr[i10] = ((i2 + (i4 / ((bE[6] ^ eC) ^ eC))) - ((this.bQ * ((bE[2] ^ eC) ^ eC)) / ((bE[6] ^ eC) ^ eC))) + (i10 * ((bE[2] ^ eC) ^ eC)) + aA.a(C0002ab.f131o);
                iArr2[i10] = (i3 + i5) - ((bE[21] ^ eC) ^ eC);
            }
            for (int i11 = (bE[1] ^ eC) ^ eC; i11 < this.dX; i11++) {
                aAVar.a(C0002ab.f131o, ((i2 + (i4 / ((bE[6] ^ eC) ^ eC))) - ((this.dX * ((bE[2] ^ eC) ^ eC)) / ((bE[6] ^ eC) ^ eC))) + (i11 * ((bE[2] ^ eC) ^ eC)) + aA.a(C0002ab.f131o), (i3 + i5) - ((bE[26] ^ eC) ^ eC), (bE[24] ^ eC) ^ eC);
                iArr[this.bQ + i11] = ((i2 + (i4 / ((bE[6] ^ eC) ^ eC))) - ((this.dX * ((bE[2] ^ eC) ^ eC)) / ((bE[6] ^ eC) ^ eC))) + (i11 * ((bE[2] ^ eC) ^ eC)) + aA.a(C0002ab.f131o);
                iArr2[this.bQ + i11] = (i3 + i5) - ((bE[26] ^ eC) ^ eC);
            }
            C0007ag.j(new StringBuffer().append((int) this.O).append(Y.b("\u0005\u0014\u00164\u001c\u0004\u0000<\u0004\u001a\u001a")).toString());
            if (this.O >= ((bE[27] ^ eC) ^ eC)) {
                for (int i12 = (bE[27] ^ eC) ^ eC; i12 < this.O; i12++) {
                    if (this.f43a[i12]) {
                        aAVar.a(C0002ab.f83g, iArr[i12], iArr2[i12], (bE[24] ^ eC) ^ eC);
                    }
                }
            }
            if (this.W > 0) {
                this.I = C0002ab.f95j;
                if (this.W >= this.bQ) {
                    this.cn = this.W - this.bQ;
                    for (int i13 = (bE[1] ^ eC) ^ eC; i13 < this.bQ; i13++) {
                        aAVar.a(this.I, ((i2 + (i4 / ((bE[6] ^ eC) ^ eC))) - ((this.bQ * ((bE[2] ^ eC) ^ eC)) / ((bE[6] ^ eC) ^ eC))) + (i13 * ((bE[2] ^ eC) ^ eC)) + aA.a(this.I), (i3 + i5) - ((bE[21] ^ eC) ^ eC), (bE[24] ^ eC) ^ eC);
                    }
                    for (int i14 = (bE[1] ^ eC) ^ eC; i14 < this.cn; i14++) {
                        if (i14 + this.bQ >= dL) {
                            this.I = C0002ab.c;
                        }
                        aAVar.a(this.I, ((i2 + (i4 / ((bE[6] ^ eC) ^ eC))) - ((this.dX * ((bE[2] ^ eC) ^ eC)) / ((bE[6] ^ eC) ^ eC))) + (i14 * ((bE[2] ^ eC) ^ eC)) + aA.a(this.I), (i3 + i5) - ((bE[26] ^ eC) ^ eC), (bE[24] ^ eC) ^ eC);
                    }
                } else {
                    for (int i15 = (bE[1] ^ eC) ^ eC; i15 < this.W; i15++) {
                        aAVar.a(this.I, ((i2 + (i4 / ((bE[6] ^ eC) ^ eC))) - ((this.bQ * ((bE[2] ^ eC) ^ eC)) / ((bE[6] ^ eC) ^ eC))) + (i15 * ((bE[2] ^ eC) ^ eC)) + aA.a(this.I), (i3 + i5) - ((bE[21] ^ eC) ^ eC), (bE[24] ^ eC) ^ eC);
                    }
                }
            }
        } else {
            for (int i16 = (bE[1] ^ eC) ^ eC; i16 < this.O; i16++) {
                aAVar.a(C0002ab.f131o, ((i2 + (i4 / ((bE[6] ^ eC) ^ eC))) - ((this.O * ((bE[2] ^ eC) ^ eC)) / ((bE[6] ^ eC) ^ eC))) + (i16 * ((bE[2] ^ eC) ^ eC)) + aA.a(C0002ab.f131o), (i3 + i5) - ((bE[28] ^ eC) ^ eC), (bE[24] ^ eC) ^ eC);
            }
            if (this.W > 0) {
                for (int i17 = (bE[1] ^ eC) ^ eC; i17 < this.W; i17++) {
                    aAVar.a(C0002ab.f95j, ((i2 + (i4 / ((bE[6] ^ eC) ^ eC))) - ((this.O * ((bE[2] ^ eC) ^ eC)) / ((bE[6] ^ eC) ^ eC))) + (i17 * ((bE[2] ^ eC) ^ eC)) + aA.a(C0002ab.f95j), (i3 + i5) - ((bE[28] ^ eC) ^ eC), (bE[24] ^ eC) ^ eC);
                }
            }
        }
        aAVar.g(-aAVar.l(), -aAVar.p());
        aAVar.e((bE[1] ^ eC) ^ eC, (bE[1] ^ eC) ^ eC, C0073cs.cl, C0073cs.dj);
        if (this.f42v != null) {
            C0001aa.a(aAVar, (C0063ci) null, this.f42v, (C0063ci) null);
        }
        if (this.s != null) {
            C0001aa.a(aAVar, this.s, (C0063ci) null, this.r);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static aE a(String str, int i, cW cWVar, int i2) {
        C0007ag.k(Y.b(")1*G8*\""));
        C0007ag.k(C0059ce.m206c().c != null ? Y.b("I\u001b\u001b\u000b\u0004") : Y.b("\u0006\u0000\u0002\u000b"));
        dW = (bE[9] ^ eC) ^ eC;
        aE aEVar = new aE();
        aEVar.bC = (C0073cs.cl - ((bE[10] ^ eC) ^ eC)) - (C0073cs.f350a.aJ ? C0073cs.f350a.bB : (bE[1] ^ eC) ^ eC);
        if (aEVar.bC > ((bE[11] ^ eC) ^ eC)) {
            aEVar.bC = (bE[11] ^ eC) ^ eC;
        }
        if (str.length() < ((bE[9] ^ eC) ^ eC)) {
            aEVar.bC = (bE[12] ^ eC) ^ eC;
        }
        if (C0073cs.cl == ((bE[13] ^ eC) ^ eC)) {
            aEVar.bC = (bE[13] ^ eC) ^ eC;
        }
        aEVar.v = C0026az.e.a(str, aEVar.bC - ((bE[9] ^ eC) ^ eC));
        aEVar.bH = (bE[3] ^ eC) ^ eC;
        aEVar.a = cWVar;
        aEVar.dT = (bE[16] ^ eC) ^ eC;
        C0059ce.e = aEVar;
        aEVar.di = (((bE[14] ^ eC) ^ eC) - aEVar.bB) + (aEVar.v.length * ((bE[7] ^ eC) ^ eC)) + ((bE[9] ^ eC) ^ eC);
        if (aEVar.di > C0073cs.dj - ((bE[15] ^ eC) ^ eC)) {
            aEVar.di = C0073cs.dj - ((bE[15] ^ eC) ^ eC);
        }
        AbstractC0045br.F.addElement(aEVar);
        f41bB = (bE[1] ^ eC) ^ eC;
        if (cWVar != null && cWVar.hf == ((bE[5] ^ eC) ^ eC)) {
            f41bB = (bE[4] ^ eC) ^ eC;
            C0075cu.b.e("", (bE[4] ^ eC) ^ eC);
        }
        aEVar.di += (bE[14] ^ eC) ^ eC;
        long jA = bQ.a();
        ah = jA;
        ag = jA;
        return aEVar;
    }

    private static void eu() {
        bE = new int[34];
        bE[0] = 75 ^ 47;
        bE[1] = ((156 ^ 144) ^ (200 ^ 194)) & (((88 ^ 107) ^ (43 ^ 30)) ^ (-" ".length()));
        bE[2] = 212 ^ 192;
        bE[3] = (-24596) & 124595;
        bE[4] = " ".length();
        bE[5] = (121 ^ 4) ^ (13 ^ 117);
        bE[6] = "  ".length();
        bE[7] = 26 ^ 22;
        bE[8] = 175 ^ 182;
        bE[9] = (((117 + 40) - 143) + 120) ^ (((51 + 10) - 42) + 121);
        bE[10] = 63 ^ 33;
        bE[11] = (-((-9793) & 32495)) & (-9746) & 32767;
        bE[12] = 99 ^ 35;
        bE[13] = (((18 ^ 45) + (57 ^ 23)) - (-"  ".length())) + (1 ^ 16);
        bE[14] = 147 ^ 156;
        bE[15] = 6 ^ 86;
        bE[16] = (-10563) & 16382;
        bE[17] = (107 ^ 52) ^ (81 ^ 72);
        bE[18] = (123 ^ 109) ^ (150 ^ 142);
        bE[19] = (-" ".length()) & (-1) & 16777215;
        bE[20] = (((69 + 3) - (-64)) + 37) ^ (((98 + 22) - (-4)) + 65);
        bE[21] = 210 ^ 195;
        bE[22] = -" ".length();
        bE[23] = 7 ^ 1;
        bE[24] = "   ".length();
        bE[25] = 195 ^ 199;
        bE[26] = (119 ^ 47) ^ (77 ^ 29);
        bE[27] = (52 ^ 99) ^ (92 ^ 12);
        bE[28] = 72 ^ 69;
        bE[29] = (-((-4145) & 31800)) & (-4113) & 32767;
        bE[30] = (-19473) & 20473;
        bE[31] = (-8221) & 16220;
        bE[32] = (-18770) & 10018769;
        bE[33] = (-((-6150) & 23903)) & (-4133) & 574946813;
    }

    static {
        eu();
        dL = bE[27];
        eC = bE[33];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ev() {
        if (this.bm) {
            if (C0073cs.e[(bE[26] ^ eC) ^ eC]) {
                C0073cs.e[(bE[26] ^ eC) ^ eC] = ((bE[1] ^ eC) ^ eC) == true ? 1 : 0;
                l((bE[4] ^ eC) ^ eC);
            }
            if (C0073cs.e[(bE[6] ^ eC) ^ eC]) {
                C0073cs.e[(bE[6] ^ eC) ^ eC] = ((bE[1] ^ eC) ^ eC) == true ? 1 : 0;
                l((bE[22] ^ eC) ^ eC);
            }
            if (C0073cs.c(this.bD, (bE[1] ^ eC) ^ eC, this.bC + ((bE[6] ^ eC) ^ eC), this.di)) {
                if (C0073cs.bd) {
                    if (this.dz == 0) {
                        this.dz = C0073cs.dJ;
                    }
                    this.dt = this.dz - C0073cs.dJ;
                    if (this.dt != 0) {
                        dI += this.dt;
                        this.dz = C0073cs.dJ;
                    }
                    if (dI < 0) {
                        dI = (bE[1] ^ eC) ^ eC;
                    }
                    if (dI > this.cJ) {
                        dI = this.cJ;
                    }
                } else {
                    this.dz = (bE[1] ^ eC) ^ eC;
                    this.dz = (bE[1] ^ eC) ^ eC;
                }
            }
        }
        if (f45b != null) {
            if (C0073cs.cS) {
                f45b.a();
            }
            if (C0073cs.d[(bE[6] ^ eC) ^ eC]) {
                f45b.bH -= (bE[7] ^ eC) ^ eC;
                if (f45b.bH < 0) {
                    f45b.bH = (bE[1] ^ eC) ^ eC;
                }
            }
            if (C0073cs.d[(bE[26] ^ eC) ^ eC]) {
                C0073cs.e[(bE[26] ^ eC) ^ eC] = ((bE[1] ^ eC) ^ eC) == true ? 1 : 0;
                f45b.bH += (bE[7] ^ eC) ^ eC;
                if (f45b.bH > f45b.bV) {
                    f45b.bH = f45b.bV;
                }
            }
        }
        if (C0073cs.e[(bE[5] ^ eC) ^ eC] || aB.a(C0073cs.f361a.y)) {
            C0073cs.e[(bE[5] ^ eC) ^ eC] = ((bE[1] ^ eC) ^ eC) == true ? 1 : 0;
            aB.bP = (bE[22] ^ eC) ^ eC;
            if (this.f42v != null) {
                this.f42v.gW();
            } else if (this.s != null) {
                this.s.gW();
            } else if (this.r != null) {
                this.r.gW();
            }
        }
        if (f45b == null || !f45b.aC) {
            if (this.s != null && (C0073cs.e[(bE[7] ^ eC) ^ eC] || C0073cs.e[(bE[5] ^ eC) ^ eC] || aB.a(this.s))) {
                C0073cs.e[(bE[7] ^ eC) ^ eC] = ((bE[1] ^ eC) ^ eC) == true ? 1 : 0;
                C0073cs.e[(bE[5] ^ eC) ^ eC] = ((bE[1] ^ eC) ^ eC) == true ? 1 : 0;
                C0073cs.bw = (bE[1] ^ eC) ^ eC;
                C0073cs.aC = (bE[1] ^ eC) ^ eC;
                this.s.gW();
                aB.bP = (bE[22] ^ eC) ^ eC;
            }
            if (this.r != null) {
                if (C0073cs.e[(bE[28] ^ eC) ^ eC] || aB.a(this.r)) {
                    C0073cs.e[(bE[28] ^ eC) ^ eC] = ((bE[1] ^ eC) ^ eC) == true ? 1 : 0;
                    C0073cs.bw = (bE[1] ^ eC) ^ eC;
                    C0073cs.aC = (bE[1] ^ eC) ^ eC;
                    this.r.gW();
                    aB.bP = (bE[22] ^ eC) ^ eC;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.AbstractC0045br
    public final void Z() {
        if (f45b != null) {
            C0075cu.b.br = (bE[1] ^ eC) ^ eC;
            f45b.ds();
        } else {
            C0075cu.b.br = (bE[4] ^ eC) ^ eC;
        }
        if (C0073cs.f350a.aJ) {
            this.dS = (bE[1] ^ eC) ^ eC;
            this.bD = ((C0073cs.cl / ((bE[6] ^ eC) ^ eC)) - (this.bC / ((bE[6] ^ eC) ^ eC))) - ((bE[4] ^ eC) ^ eC);
            this.cu = C0073cs.f350a.bF - this.di;
        } else {
            this.dS = (bE[1] ^ eC) ^ eC;
            if (C0075cu.m227a().w == null && C0075cu.m227a().x == null && C0075cu.m227a().y == null && this.f42v == null && this.s == null) {
                this.bD = ((C0073cs.cl / ((bE[6] ^ eC) ^ eC)) - (this.bC / ((bE[6] ^ eC) ^ eC))) - ((bE[4] ^ eC) ^ eC);
                this.cu = (C0073cs.dj - ((bE[5] ^ eC) ^ eC)) - this.di;
            } else {
                this.dS = (bE[5] ^ eC) ^ eC;
                this.bD = ((C0073cs.cl / ((bE[6] ^ eC) ^ eC)) - (this.bC / ((bE[6] ^ eC) ^ eC))) - ((bE[4] ^ eC) ^ eC);
                this.cu = (C0073cs.dj - ((bE[2] ^ eC) ^ eC)) - this.di;
            }
        }
        if (this.bH > 0) {
            this.bH -= (bE[4] ^ eC) ^ eC;
        }
        if (dW > 0) {
            dW -= (bE[4] ^ eC) ^ eC;
        } else {
            C0075cu.b.b.bD = (bE[1] ^ eC) ^ eC;
            for (int i = (bE[1] ^ eC) ^ eC; i < C0075cu.b.b.f194s.size(); i++) {
                if (((cC) C0075cu.b.b.f194s.elementAt(i)).bH != ((bE[17] ^ eC) ^ eC)) {
                    ((cC) C0075cu.b.b.f194s.elementAt(i)).bH = (bE[9] ^ eC) ^ eC;
                }
            }
        }
        if (this.bB > ((bE[4] ^ eC) ^ eC)) {
            this.bB -= (bE[4] ^ eC) ^ eC;
        }
        if ((this.a == null || C0059ce.e == null || C0059ce.e == this) && ((this.a == null || C0059ce.e != null) && this.bH > 0)) {
            return;
        }
        AbstractC0045br.B.removeElement(this);
        AbstractC0045br.F.removeElement(this);
    }
}
