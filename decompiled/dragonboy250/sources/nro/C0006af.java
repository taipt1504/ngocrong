package nro;

import javax.microedition.lcdui.Image;

/* JADX INFO: renamed from: nro.af, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/af.class */
public final class C0006af extends aB {
    public static int[] aR;
    public static int cl;
    public int dr;
    public static int ds;
    public static int[][] e;
    public static Image s;
    public static Image p;
    public static Image f;
    public static Image t;
    public static boolean bi;
    public int dt;
    public static int[] aS;
    public int bQ;
    public static Image u;
    public int du;
    public static int[] aT;
    public int dw;
    public static Image v;
    public static int bH;
    public static Image w;
    public static int dx;
    public static int dy;
    public static Image c;
    public static int bD;
    public static Image o;
    public static C0006af a;

    /* JADX INFO: renamed from: t, reason: collision with other field name */
    public static cT f147t;
    private static int[] aU;
    public static int df;
    public static Image j;

    /* JADX INFO: renamed from: u, reason: collision with other field name */
    public static cT f148u;
    public static int bF;
    public int[] aV;
    public static int dA;
    public static int bB;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    public static C0072cr f149c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public bH f150a;
    public static Image x;
    public static C0072cr d;
    public static Image h;
    public int dC;

    /* JADX INFO: renamed from: f, reason: collision with other field name */
    public static int[][] f151f;
    public static Image g;
    public static Image r;
    public static int dj;
    public static Image[] b;
    public static int dD;
    public static final int dE;

    /* JADX INFO: renamed from: e, reason: collision with other field name */
    public static C0072cr f152e;
    public static int dF;
    public int dz = (aU[0] ^ dE) ^ dE;
    public int dB = (aU[0] ^ dE) ^ dE;
    public int dv = (aU[0] ^ dE) ^ dE;

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(cT cTVar, int i, int i2) {
        f148u = cTVar;
        dx = i;
        this.dr = (aU[1] ^ dE) ^ dE;
        this.dz = (aU[9] ^ dE) ^ dE;
        cE();
        bi = (aU[1] ^ dE) ^ dE;
        cf();
        if (bi) {
            this.dt = (cTVar.size() / ((aU[19] ^ dE) ^ dE)) + (cTVar.size() % ((aU[19] ^ dE) ^ dE) > 0 ? (aU[1] ^ dE) ^ dE : (aU[0] ^ dE) ^ dE);
        } else {
            this.dt = (f147t.size() / ((aU[19] ^ dE) ^ dE)) + (f147t.size() % ((aU[19] ^ dE) ^ dE) > 0 ? (aU[1] ^ dE) ^ dE : (aU[0] ^ dE) ^ dE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // nro.aB
    public final void C(aA aAVar) {
        try {
            C0075cu.m227a().C(aAVar);
            aAVar.g(-C0075cu.iR, -C0075cu.iW);
            aAVar.g((aU[0] ^ dE) ^ dE, C0073cs.cF);
            C0075cu.n(aAVar);
            aAVar.a(w, cl, dj, (aU[0] ^ dE) ^ dE);
            aAVar.a(p, (cl + (df / ((aU[9] ^ dE) ^ dE))) - (bQ.a(p) / ((aU[9] ^ dE) ^ dE)), (dj - (bQ.d(p) / ((aU[9] ^ dE) ^ dE))) - ((aU[9] ^ dE) ^ dE), (aU[0] ^ dE) ^ dE);
            aAVar.e(((cl + (df / ((aU[9] ^ dE) ^ dE))) - (bQ.a(p) / ((aU[9] ^ dE) ^ dE))) + ((aU[37] ^ dE) ^ dE), (dj - (bQ.d(p) / ((aU[9] ^ dE) ^ dE))) + ((aU[14] ^ dE) ^ dE), this.dC, bQ.d(p));
            aAVar.a(r, ((cl + (df / ((aU[9] ^ dE) ^ dE))) - (bQ.a(p) / ((aU[9] ^ dE) ^ dE))) + ((aU[37] ^ dE) ^ dE), (dj - (bQ.d(p) / ((aU[9] ^ dE) ^ dE))) + ((aU[14] ^ dE) ^ dE), (aU[0] ^ dE) ^ dE);
            C0075cu.n(aAVar);
            aAVar.a(g, aT[(aU[0] ^ dE) ^ dE], ds + aR[(aU[0] ^ dE) ^ dE], (aU[0] ^ dE) ^ dE);
            aAVar.a(j, aT[(aU[1] ^ dE) ^ dE], ds + aR[(aU[1] ^ dE) ^ dE], (aU[0] ^ dE) ^ dE);
            aAVar.a(c, aT[(aU[9] ^ dE) ^ dE], ds + aR[(aU[9] ^ dE) ^ dE], (aU[0] ^ dE) ^ dE);
            if (bi) {
                aAVar.b(o, (aU[0] ^ dE) ^ dE, (aU[0] ^ dE) ^ dE, (aU[38] ^ dE) ^ dE, (aU[38] ^ dE) ^ dE, (aU[0] ^ dE) ^ dE, aT[(aU[1] ^ dE) ^ dE], ds + aR[(aU[1] ^ dE) ^ dE], (aU[0] ^ dE) ^ dE);
            } else {
                aAVar.b(o, (aU[0] ^ dE) ^ dE, (aU[0] ^ dE) ^ dE, (aU[38] ^ dE) ^ dE, (aU[38] ^ dE) ^ dE, (aU[1] ^ dE) ^ dE, aT[(aU[1] ^ dE) ^ dE], ds + aR[(aU[1] ^ dE) ^ dE], (aU[0] ^ dE) ^ dE);
            }
            if (this.f150a != null) {
                aAVar.e(cl + ((aU[3] ^ dE) ^ dE), dj + ((aU[37] ^ dE) ^ dE), df - ((aU[39] ^ dE) ^ dE), dA / ((aU[9] ^ dE) ^ dE));
                bH bHVar = this.f150a;
                int i = dF;
                int i2 = dy;
                bHVar.dP += (aU[1] ^ dE) ^ dE;
                if (bHVar.dP > bHVar.bJ.length - ((aU[1] ^ dE) ^ dE)) {
                    bHVar.dP = (aU[0] ^ dE) ^ dE;
                }
                if (bHVar.aa == 0) {
                    if (cO.a[bHVar.c.df] != null) {
                        if (cO.a[bHVar.c.df].d != null) {
                            cO.a[bHVar.c.df].d.c(aAVar, bHVar.bJ[bHVar.dP], i2, i, (aU[0] ^ dE) ^ dE, (aU[0] ^ dE) ^ dE);
                        } else if (bHVar.ao - C0073cs.ab < 0) {
                            bHVar.ao = C0073cs.ab + 1500;
                            bHVar.c.id();
                        }
                    }
                } else if (bHVar.j != null) {
                    bHVar.j.a(aAVar, i2, i, (aU[1] ^ dE) ^ dE, bHVar.bJ[bHVar.dP], (aU[1] ^ dE) ^ dE);
                }
                C0075cu.n(aAVar);
                C0026az.b.b(aAVar, new StringBuffer().append(this.f150a.af > 0 ? new StringBuffer().append(Y.b("$\u0003@")).append((int) this.f150a.af).append(Y.b("H")).toString() : "").append(this.f150a.dz).toString(), cl + (df / ((aU[9] ^ dE) ^ dE)), dj + ((aU[40] ^ dE) ^ dE), (aU[9] ^ dE) ^ dE);
                C0026az.d.b(aAVar, new StringBuffer().append(Y.b("\u0006\u001a@")).append(this.f150a.cu).toString(), cl + ((aU[3] ^ dE) ^ dE), bB - ((aU[9] ^ dE) ^ dE), (aU[0] ^ dE) ^ dE);
                aAVar.a(h, cl + ((aU[41] ^ dE) ^ dE), bB + ((aU[30] ^ dE) ^ dE), (aU[0] ^ dE) ^ dE);
                aAVar.e(cl + ((aU[41] ^ dE) ^ dE), this.dw - this.du, (aU[5] ^ dE) ^ dE, this.du);
                aAVar.a(f, cl + ((aU[41] ^ dE) ^ dE), bB + ((aU[30] ^ dE) ^ dE), (aU[0] ^ dE) ^ dE);
                C0075cu.n(aAVar);
                aAVar.a(b[this.f150a.L], ((cl + ((aU[42] ^ dE) ^ dE)) - ((aU[19] ^ dE) ^ dE)) + ((aU[24] ^ dE) ^ dE), bB + ((aU[36] ^ dE) ^ dE), (aU[0] ^ dE) ^ dE);
            }
            aAVar.e(bH, bB, bF + ((aU[19] ^ dE) ^ dE), bD + ((aU[29] ^ dE) ^ dE));
            if (this.f150a != null) {
                aAVar.a(v, bH, bB, (aU[0] ^ dE) ^ dE);
            }
            C0075cu.n(aAVar);
            aAVar.e(bH, bB + ((aU[1] ^ dE) ^ dE), bF, bD + ((aU[19] ^ dE) ^ dE));
            if (this.f150a != null && this.f150a.d != null && this.f150a.d.v != null) {
                this.f150a.d.a(aAVar, dD);
            }
            C0075cu.n(aAVar);
            if ((!bi && f147t.size() > ((aU[19] ^ dE) ^ dE)) || bi) {
                if (this.dr > ((aU[1] ^ dE) ^ dE)) {
                    aAVar.a(x, f151f[(aU[0] ^ dE) ^ dE][(aU[0] ^ dE) ^ dE], f151f[(aU[0] ^ dE) ^ dE][(aU[1] ^ dE) ^ dE] + this.aV[(aU[0] ^ dE) ^ dE], (aU[0] ^ dE) ^ dE);
                }
                if (this.dr < this.dt) {
                    aAVar.a(s, f151f[(aU[9] ^ dE) ^ dE][(aU[0] ^ dE) ^ dE], f151f[(aU[9] ^ dE) ^ dE][(aU[1] ^ dE) ^ dE] + this.aV[(aU[1] ^ dE) ^ dE], (aU[0] ^ dE) ^ dE);
                }
            }
            for (int i3 = (aU[0] ^ dE) ^ dE; i3 < aS.length; i3++) {
                int i4 = (aU[0] ^ dE) ^ dE;
                int i5 = (aU[0] ^ dE) ^ dE;
                int i6 = (aU[0] ^ dE) ^ dE;
                if (i3 == this.dz) {
                    i4 = this.bQ;
                    i5 = (aU[43] ^ dE) ^ dE;
                    i6 = (aU[1] ^ dE) ^ dE;
                    aAVar.a(u, e[i3][(aU[0] ^ dE) ^ dE] + ((aU[30] ^ dE) ^ dE), e[i3][(aU[1] ^ dE) ^ dE] + this.bQ + ((aU[11] ^ dE) ^ dE) + ((aU[43] ^ dE) ^ dE), (aU[0] ^ dE) ^ dE);
                }
                bH bHVarA = bH.a(f147t, aS[i3]);
                if (bi) {
                    bHVarA = bH.a(f148u, aS[i3]);
                }
                if (bHVarA != null) {
                    f152e.a(bHVarA.L, e[i3][(aU[0] ^ dE) ^ dE], e[i3][(aU[1] ^ dE) ^ dE] + i4 + i5, (aU[0] ^ dE) ^ dE, (aU[0] ^ dE) ^ dE, aAVar);
                    C0020at.b(aAVar, bHVarA.di, e[i3][(aU[0] ^ dE) ^ dE] + ((aU[24] ^ dE) ^ dE), e[i3][(aU[1] ^ dE) ^ dE] + ((aU[24] ^ dE) ^ dE) + i4 + i5, (aU[0] ^ dE) ^ dE, C0033bf.cu);
                    bHVarA.c(aAVar, e[i3][(aU[0] ^ dE) ^ dE], e[i3][(aU[1] ^ dE) ^ dE] + i4 + i5);
                    if (bHVarA.af == 0) {
                        aAVar.a(t, e[i3][(aU[0] ^ dE) ^ dE], e[i3][(aU[1] ^ dE) ^ dE] + i4 + i5, (aU[0] ^ dE) ^ dE);
                    }
                    if (i3 == this.dz) {
                        f152e.a((aU[5] ^ dE) ^ dE, e[i3][(aU[0] ^ dE) ^ dE], e[i3][(aU[1] ^ dE) ^ dE] + i4 + i5, (aU[0] ^ dE) ^ dE, (aU[0] ^ dE) ^ dE, aAVar);
                    }
                    if (bHVarA.ah == ((aU[1] ^ dE) ^ dE)) {
                        f152e.a((aU[29] ^ dE) ^ dE, e[i3][(aU[0] ^ dE) ^ dE], e[i3][(aU[1] ^ dE) ^ dE] + i4 + i5, (aU[0] ^ dE) ^ dE, (aU[0] ^ dE) ^ dE, aAVar);
                    }
                } else {
                    f149c.a(i6, e[i3][(aU[0] ^ dE) ^ dE] - ((aU[1] ^ dE) ^ dE), (e[i3][(aU[1] ^ dE) ^ dE] - ((aU[1] ^ dE) ^ dE)) + i4 + i5, (aU[0] ^ dE) ^ dE, (aU[0] ^ dE) ^ dE, aAVar);
                }
            }
        } catch (Exception e2) {
            System.out.println(new StringBuffer().append(Y.b("E\u0005\u000f\u000e\u0006\u0011_\u001d\t\u0011\u000f4\u000b\u0017_\u0001\u001d\u0019\u0002]H")).append(e2.toString()).toString());
        }
    }

    public static void cf() {
        f147t = new cT("");
        for (int i = (aU[0] ^ dE) ^ dE; i < f148u.size(); i++) {
            bH bHVar = (bH) f148u.elementAt(i);
            if (bHVar != null && bHVar.ah == ((aU[1] ^ dE) ^ dE)) {
                f147t.addElement(bHVar);
            }
        }
    }

    /* JADX INFO: renamed from: do, reason: not valid java name */
    private static void m74do() {
        aU = new int[46];
        aU[0] = ((223 ^ 157) ^ (10 ^ 88)) & (((51 ^ 10) ^ (112 ^ 89)) ^ (-" ".length()));
        aU[1] = " ".length();
        aU[2] = (73 ^ 37) ^ (208 ^ 160);
        aU[3] = 157 ^ 131;
        aU[4] = 190 ^ 181;
        aU[5] = "   ".length() ^ (58 ^ 62);
        aU[6] = ((23 + 48) - (-44)) + 85;
        aU[7] = ((34 + 50) - 75) + 210;
        aU[8] = 82 ^ 122;
        aU[9] = "  ".length();
        aU[10] = (((193 + 125) - 188) + 101) ^ (((49 + 10) - 56) + 179);
        aU[11] = 34 ^ 63;
        aU[12] = 13 ^ 117;
        aU[13] = (((24 + 114) - 127) + 138) ^ (((195 + 24) - 100) + 78);
        aU[14] = "   ".length();
        aU[15] = (((110 + 109) - 143) + 108) ^ (((132 + 42) - 74) + 54);
        aU[16] = 95 ^ 117;
        aU[17] = 98 ^ 67;
        aU[18] = (87 ^ 71) ^ (69 ^ 124);
        aU[19] = (23 ^ 25) ^ (45 ^ 38);
        aU[20] = 9 ^ 16;
        aU[21] = 80 ^ 2;
        aU[22] = 10 ^ 51;
        aU[23] = 179 ^ 141;
        aU[24] = 144 ^ 158;
        aU[25] = 80 ^ 54;
        aU[26] = 13 ^ 9;
        aU[27] = (15 ^ 8) ^ (213 ^ 155);
        aU[28] = 33 ^ 55;
        aU[29] = (126 ^ 12) ^ (209 ^ 171);
        aU[30] = 178 ^ 184;
        aU[31] = 212 ^ 146;
        aU[32] = -" ".length();
        aU[33] = 124 ^ 122;
        aU[34] = (((26 + 149) - 59) + 128) ^ (((58 + 0) - (-34)) + 52);
        aU[35] = "  ".length() ^ (96 ^ 118);
        aU[36] = 110 ^ 98;
        aU[37] = (164 ^ 147) ^ (126 ^ 68);
        aU[38] = 108 ^ 125;
        aU[39] = (10 ^ 48) ^ (163 ^ 165);
        aU[40] = (103 ^ 13) ^ (82 ^ 55);
        aU[41] = 45 ^ 9;
        aU[42] = (((27 + 4) - (-8)) + 136) ^ (((113 + 48) - 93) + 68);
        aU[43] = -((46 ^ 73) ^ (226 ^ 143));
        aU[44] = -"  ".length();
        aU[45] = (-(242 ^ 192)) & (-22337) & 574947313;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.aB
    public final void cv() {
        C0075cu.aJ = (aU[1] ^ dE) ^ dE;
        super.cv();
    }

    public void o(int i) {
        int i2;
        if (bi) {
            this.dt = (f148u.size() / ((aU[19] ^ dE) ^ dE)) + (f148u.size() % ((aU[19] ^ dE) ^ dE) > 0 ? (aU[1] ^ dE) ^ dE : (aU[0] ^ dE) ^ dE);
        } else {
            this.dt = (f147t.size() / ((aU[19] ^ dE) ^ dE)) + (f147t.size() % ((aU[19] ^ dE) ^ dE) > 0 ? (aU[1] ^ dE) ^ dE : (aU[0] ^ dE) ^ dE);
        }
        int i3 = this.dr;
        if (i == 0) {
            if (this.dr == ((aU[1] ^ dE) ^ dE)) {
                return;
            }
            i2 = i3 - 1;
            if (i2 <= 0) {
                i2 = (aU[1] ^ dE) ^ dE;
            }
        } else {
            if (this.dr == this.dt) {
                return;
            }
            i2 = i3 + 1;
            if (i2 > this.dt) {
                i2 = this.dt;
            }
        }
        if (i2 != this.dr) {
            this.dr = i2;
            cE();
        }
    }

    static {
        m74do();
        aT = new int[aU[0]];
        aR = new int[aU[0]];
        int[] iArr = new int[aU[19]];
        iArr[aU[0]] = aU[44];
        iArr[aU[1]] = aU[32];
        iArr[aU[9]] = aU[0];
        iArr[aU[14]] = aU[1];
        iArr[aU[26]] = aU[9];
        aS = iArr;
        dE = aU[45];
    }

    @Override // nro.aB
    public final void dj() {
        if (cB.bj) {
            return;
        }
        if (C0073cs.cS && !C0060cf.a().bj && !C0073cs.f350a.aJ) {
            if (C0073cs.bw) {
                for (int i = (aU[0] ^ dE) ^ dE; i < ((aU[19] ^ dE) ^ dE); i++) {
                    if (C0073cs.c(e[i][(aU[0] ^ dE) ^ dE], e[i][(aU[1] ^ dE) ^ dE], (aU[3] ^ dE) ^ dE, (aU[3] ^ dE) ^ dE) && C0073cs.bw && C0073cs.aC && i != this.dz) {
                        this.dz = i;
                        cE();
                    }
                }
                if (C0073cs.c(f151f[(aU[0] ^ dE) ^ dE][(aU[0] ^ dE) ^ dE] - ((aU[19] ^ dE) ^ dE), f151f[(aU[0] ^ dE) ^ dE][(aU[1] ^ dE) ^ dE] - ((aU[19] ^ dE) ^ dE), (aU[35] ^ dE) ^ dE, (aU[35] ^ dE) ^ dE)) {
                    if (C0073cs.bg) {
                        this.aV[(aU[0] ^ dE) ^ dE] = (aU[1] ^ dE) ^ dE;
                    }
                    if (C0073cs.bw && C0073cs.aC) {
                        o((aU[0] ^ dE) ^ dE);
                        this.aV[(aU[0] ^ dE) ^ dE] = (aU[0] ^ dE) ^ dE;
                    }
                }
                if (C0073cs.c(f151f[(aU[9] ^ dE) ^ dE][(aU[0] ^ dE) ^ dE] - ((aU[19] ^ dE) ^ dE), f151f[(aU[9] ^ dE) ^ dE][(aU[1] ^ dE) ^ dE] - ((aU[19] ^ dE) ^ dE), (aU[35] ^ dE) ^ dE, (aU[35] ^ dE) ^ dE)) {
                    if (C0073cs.bg) {
                        this.aV[(aU[1] ^ dE) ^ dE] = (aU[1] ^ dE) ^ dE;
                    }
                    if (C0073cs.bw && C0073cs.aC) {
                        o((aU[1] ^ dE) ^ dE);
                        this.aV[(aU[1] ^ dE) ^ dE] = (aU[0] ^ dE) ^ dE;
                    }
                }
                for (int i2 = (aU[0] ^ dE) ^ dE; i2 < aT.length; i2++) {
                    if (C0073cs.c(aT[i2] - ((aU[19] ^ dE) ^ dE), ds - ((aU[19] ^ dE) ^ dE), (aU[35] ^ dE) ^ dE, (aU[35] ^ dE) ^ dE)) {
                        if (C0073cs.bg) {
                            aR[i2] = (aU[1] ^ dE) ^ dE;
                        }
                        if (C0073cs.bw && C0073cs.aC) {
                            p(i2);
                            aR[i2] = (aU[0] ^ dE) ^ dE;
                        }
                    }
                }
            } else {
                aR[(aU[0] ^ dE) ^ dE] = (aU[0] ^ dE) ^ dE;
                aR[(aU[1] ^ dE) ^ dE] = (aU[0] ^ dE) ^ dE;
                aR[(aU[9] ^ dE) ^ dE] = (aU[0] ^ dE) ^ dE;
                this.aV[(aU[0] ^ dE) ^ dE] = (aU[0] ^ dE) ^ dE;
                this.aV[(aU[1] ^ dE) ^ dE] = (aU[0] ^ dE) ^ dE;
            }
            if (C0073cs.c(bH, (aU[0] ^ dE) ^ dE, bF, bB + bD)) {
                if (C0073cs.bd) {
                    if (this.dv == 0) {
                        this.dv = C0073cs.dJ;
                    }
                    this.dB = this.dv - C0073cs.dJ;
                    if (this.dB != 0) {
                        dD += this.dB;
                        this.dv = C0073cs.dJ;
                    }
                    if (dD < 0) {
                        dD = (aU[0] ^ dE) ^ dE;
                    }
                    if (dD > this.f150a.d.cJ) {
                        dD = this.f150a.d.cJ;
                    }
                } else {
                    this.dv = (aU[0] ^ dE) ^ dE;
                    this.dv = (aU[0] ^ dE) ^ dE;
                }
            }
        }
        if (C0073cs.e[(aU[29] ^ dE) ^ dE]) {
            C0073cs.e[(aU[29] ^ dE) ^ dE] = ((aU[0] ^ dE) ^ dE) == true ? 1 : 0;
            m((aU[1] ^ dE) ^ dE);
        }
        if (C0073cs.e[(aU[9] ^ dE) ^ dE]) {
            C0073cs.e[(aU[9] ^ dE) ^ dE] = ((aU[0] ^ dE) ^ dE) == true ? 1 : 0;
            m((aU[32] ^ dE) ^ dE);
        }
        if (C0073cs.e[(aU[26] ^ dE) ^ dE]) {
            C0073cs.e[(aU[26] ^ dE) ^ dE] = ((aU[0] ^ dE) ^ dE) == true ? 1 : 0;
            n((aU[1] ^ dE) ^ dE);
        }
        if (C0073cs.e[(aU[33] ^ dE) ^ dE]) {
            C0073cs.e[(aU[33] ^ dE) ^ dE] = ((aU[0] ^ dE) ^ dE) == true ? 1 : 0;
            n((aU[0] ^ dE) ^ dE);
        }
        if (C0073cs.e[(aU[36] ^ dE) ^ dE]) {
            C0073cs.e[(aU[36] ^ dE) ^ dE] = ((aU[0] ^ dE) ^ dE) == true ? 1 : 0;
            p((aU[0] ^ dE) ^ dE);
        }
        if (C0073cs.e[(aU[19] ^ dE) ^ dE]) {
            C0073cs.e[(aU[19] ^ dE) ^ dE] = ((aU[0] ^ dE) ^ dE) == true ? 1 : 0;
            p((aU[1] ^ dE) ^ dE);
        }
        if (C0073cs.e[(aU[37] ^ dE) ^ dE]) {
            p((aU[9] ^ dE) ^ dE);
        }
        C0073cs.cE();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void p(int i) {
        if (i == 0) {
            bi = !bi ? (aU[1] ^ dE) ^ dE : (aU[0] ^ dE) ^ dE;
            this.dr = (aU[1] ^ dE) ^ dE;
            this.dz = (aU[0] ^ dE) ^ dE;
            if (bi) {
                this.dt = (f148u.size() / ((aU[19] ^ dE) ^ dE)) + (f148u.size() % ((aU[19] ^ dE) ^ dE) > 0 ? (aU[1] ^ dE) ^ dE : (aU[0] ^ dE) ^ dE);
            } else {
                this.dt = (f147t.size() / ((aU[19] ^ dE) ^ dE)) + (f147t.size() % ((aU[19] ^ dE) ^ dE) > 0 ? (aU[1] ^ dE) ^ dE : (aU[0] ^ dE) ^ dE);
            }
            cE();
            bD = (aU[0] ^ dE) ^ dE;
        } else if (i == ((aU[1] ^ dE) ^ dE)) {
            if (this.f150a != null) {
                C0014an.a().e((aU[1] ^ dE) ^ dE, this.f150a.bD);
            }
        } else if (i == ((aU[9] ^ dE) ^ dE)) {
            C0075cu.m227a().cv();
        }
        aY.a();
    }

    public static void d(int i, int i2) {
        dx = i;
    }

    public void n(int i) {
        int i2 = this.dz;
        int i3 = this.dr;
        int length = i == 0 ? i2 + 1 : i2 - 1;
        if (length >= aS.length) {
            if (this.dr < this.dt) {
                length = (aU[0] ^ dE) ^ dE;
                i3++;
            } else {
                length = aS.length - ((aU[1] ^ dE) ^ dE);
            }
        }
        if (length < 0) {
            if (this.dr > ((aU[1] ^ dE) ^ dE)) {
                length = aS.length - ((aU[1] ^ dE) ^ dE);
                i3--;
            } else {
                length = (aU[0] ^ dE) ^ dE;
            }
        }
        if (length != this.dz) {
            this.dz = length;
            dD = (aU[0] ^ dE) ^ dE;
            bD = (aU[0] ^ dE) ^ dE;
        }
        if (i3 != this.dr) {
            this.dr = i3;
            cE();
        }
    }

    public void cE() {
        cT cTVar = f147t;
        if (bi) {
            cTVar = f148u;
        }
        int i = (this.dr - ((aU[1] ^ dE) ^ dE)) * ((aU[19] ^ dE) ^ dE);
        int i2 = i + ((aU[19] ^ dE) ^ dE);
        for (int i3 = i; i3 < i2; i3++) {
            if (i3 >= cTVar.size()) {
                aS[i3 - i] = (aU[32] ^ dE) ^ dE;
            } else {
                bH bHVar = (bH) cTVar.elementAt(i3);
                if (bHVar != null) {
                    aS[i3 - i] = bHVar.bD;
                }
            }
        }
        aY.a();
    }

    public void m(int i) {
        int i2 = dD + (i * ((aU[36] ^ dE) ^ dE));
        dD = i2;
        if (i2 < 0) {
            dD = (aU[0] ^ dE) ^ dE;
        }
        if (dD > this.f150a.d.cJ) {
            dD = this.f150a.d.cJ;
        }
    }

    @Override // nro.aB
    public final void bZ() {
        try {
            if (bD < ((aU[13] ^ dE) ^ dE)) {
                int i = bD + ((aU[26] ^ dE) ^ dE);
                bD = i;
                if (i > ((aU[13] ^ dE) ^ dE)) {
                    bD = (aU[13] ^ dE) ^ dE;
                }
            }
            this.f150a = bH.a(f147t, aS[this.dz]);
            if (bi) {
                this.f150a = bH.a(f148u, aS[this.dz]);
            }
            C0075cu.m227a().bZ();
            if (C0073cs.ih % ((aU[30] ^ dE) ^ dE) >= ((aU[33] ^ dE) ^ dE)) {
                this.bQ = (aU[0] ^ dE) ^ dE;
            } else if (C0073cs.ih % ((aU[9] ^ dE) ^ dE) == 0) {
                this.bQ -= (aU[1] ^ dE) ^ dE;
            }
            if (this.f150a != null) {
                this.du = (((this.f150a.M * ((aU[34] ^ dE) ^ dE)) / this.f150a.f183ag) * f.getHeight()) / ((aU[34] ^ dE) ^ dE);
                this.dC = (((dx * ((aU[34] ^ dE) ^ dE)) / f148u.size()) * r.getWidth()) / ((aU[34] ^ dE) ^ dE);
            }
        } catch (Exception e2) {
            System.out.println(new StringBuffer().append(Y.b("E\u0000\u001e\u0003E\u0017\u0013\u000b\t&\r\u0015E\u000b\u0007\u0003\u0004ON")).append(e2.toString()).toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0006af() {
        bi = (aU[1] ^ dE) ^ dE;
        Image imageB = bQ.b(Y.b("G\u0007\u000f\u0003\t\u0017]^_[\u001e\t\u000f"));
        Image imageB2 = bQ.b(Y.b("G\u0007\u000f\u0003\t\u0017]\\F\u0005\u0000\u0000"));
        Image imageB3 = bQ.b(Y.b("G\u0007\u000f\u0003\t\u0017]][[\u001e\t\u000f"));
        f152e = new C0072cr(imageB, (aU[2] ^ dE) ^ dE, (aU[2] ^ dE) ^ dE);
        f149c = new C0072cr(imageB2, (aU[3] ^ dE) ^ dE, (aU[3] ^ dE) ^ dE);
        d = new C0072cr(imageB3, (aU[4] ^ dE) ^ dE, (aU[4] ^ dE) ^ dE);
        w = bQ.b(Y.b("G\u0007\u000f\u0003\t\u0017]_F\u0005\u0000\u0000"));
        x = bQ.b(Y.b("G\u0007\u000f\u0003\t\u0017]^F\u0005\u0000\u0000"));
        s = bQ.b(Y.b("G\u0007\u000f\u0003\t\u0017]]F\u0005\u0000\u0000"));
        v = bQ.b(Y.b("G\u0007\u000f\u0003\t\u0017]^_[\u001e\t\u000f"));
        u = bQ.b(Y.b("G\u0007\u000f\u0003\t\u0017][F\u0005\u0000\u0000"));
        t = bQ.b(Y.b("G\u0007\u000f\u0003\t\u0017]ZF\u0005\u0000\u0000"));
        j = bQ.b(Y.b("G\u0007\u000f\u0003\t\u0017]YF\u0005\u0000\u0000"));
        b = new Image[(aU[5] ^ dE) ^ dE];
        for (int i = (aU[0] ^ dE) ^ dE; i < ((aU[5] ^ dE) ^ dE); i++) {
            b[i] = bQ.b(new StringBuffer().append(Y.b("G\u0007\u000f\u0003\t\u0017]")).append(i + ((aU[5] ^ dE) ^ dE)).append(Y.b("F\u0005\u0000\u0000")).toString());
        }
        o = bQ.b(Y.b("G\u0007\u000f\u0003\t\u0017]^\\[\u001e\t\u000f"));
        c = bQ.b(Y.b("G\u0007\u000f\u0003\t\u0017]^][\u001e\t\u000f"));
        g = bQ.b(Y.b("G\u0007\u000f\u0003\t\u0017]^^[\u001e\t\u000f"));
        v = bQ.b(Y.b("G\u0007\u000f\u0003\t\u0017]^P[\u001e\t\u000f"));
        f = bQ.b(Y.b("G\u0007\u000f\u0003\t\u0017]^Q[\u001e\t\u000f"));
        p = bQ.b(Y.b("G\u0007\u000f\u0003\t\u0017]]X[\u001e\t\u000f"));
        r = bQ.b(Y.b("G\u0007\u000f\u0003\t\u0017]]Y[\u001e\t\u000f"));
        h = bQ.b(Y.b("G\u0007\u000f\u0003\t\u0017]]Z[\u001e\t\u000f"));
        df = (aU[6] ^ dE) ^ dE;
        dA = (aU[7] ^ dE) ^ dE;
        cl = C0073cs.df - ((df + ((aU[8] ^ dE) ^ dE)) / ((aU[9] ^ dE) ^ dE));
        dj = C0073cs.dA - (dA / ((aU[9] ^ dE) ^ dE));
        bH = (cl + df) - ((aU[10] ^ dE) ^ dE);
        bB = dj + ((aU[11] ^ dE) ^ dE);
        bF = (aU[12] ^ dE) ^ dE;
        bD = (aU[13] ^ dE) ^ dE;
        int[][] iArr = new int[(aU[14] ^ dE) ^ dE][];
        int i2 = (aU[0] ^ dE) ^ dE;
        int[] iArr2 = new int[(aU[9] ^ dE) ^ dE];
        iArr2[(aU[0] ^ dE) ^ dE] = cl + ((aU[15] ^ dE) ^ dE);
        iArr2[(aU[1] ^ dE) ^ dE] = (dj + dA) - ((aU[16] ^ dE) ^ dE);
        iArr[i2] = iArr2;
        int i3 = (aU[1] ^ dE) ^ dE;
        int[] iArr3 = new int[(aU[9] ^ dE) ^ dE];
        iArr3[(aU[0] ^ dE) ^ dE] = (cl + (df / ((aU[9] ^ dE) ^ dE))) - (u.getWidth() / ((aU[9] ^ dE) ^ dE));
        iArr3[(aU[1] ^ dE) ^ dE] = dj + (dA / ((aU[9] ^ dE) ^ dE)) + ((aU[17] ^ dE) ^ dE);
        iArr[i3] = iArr3;
        int i4 = (aU[9] ^ dE) ^ dE;
        int[] iArr4 = new int[(aU[9] ^ dE) ^ dE];
        iArr4[(aU[0] ^ dE) ^ dE] = (cl + df) - ((aU[18] ^ dE) ^ dE);
        iArr4[(aU[1] ^ dE) ^ dE] = (dj + dA) - ((aU[16] ^ dE) ^ dE);
        iArr[i4] = iArr4;
        f151f = iArr;
        int[][] iArr5 = new int[(aU[19] ^ dE) ^ dE][];
        int i5 = (aU[0] ^ dE) ^ dE;
        int[] iArr6 = new int[(aU[9] ^ dE) ^ dE];
        iArr6[(aU[0] ^ dE) ^ dE] = cl + ((aU[20] ^ dE) ^ dE);
        iArr6[(aU[1] ^ dE) ^ dE] = (dj + dA) - ((aU[21] ^ dE) ^ dE);
        iArr5[i5] = iArr6;
        int i6 = (aU[1] ^ dE) ^ dE;
        int[] iArr7 = new int[(aU[9] ^ dE) ^ dE];
        iArr7[(aU[0] ^ dE) ^ dE] = cl + ((aU[22] ^ dE) ^ dE);
        iArr7[(aU[1] ^ dE) ^ dE] = (dj + dA) - ((aU[23] ^ dE) ^ dE);
        iArr5[i6] = iArr7;
        int i7 = (aU[9] ^ dE) ^ dE;
        int[] iArr8 = new int[(aU[9] ^ dE) ^ dE];
        iArr8[(aU[0] ^ dE) ^ dE] = (cl + (df / ((aU[9] ^ dE) ^ dE))) - ((aU[24] ^ dE) ^ dE);
        iArr8[(aU[1] ^ dE) ^ dE] = (dj + dA) - ((aU[25] ^ dE) ^ dE);
        iArr5[i7] = iArr8;
        int i8 = (aU[14] ^ dE) ^ dE;
        int[] iArr9 = new int[(aU[9] ^ dE) ^ dE];
        iArr9[(aU[0] ^ dE) ^ dE] = ((cl + df) - ((aU[22] ^ dE) ^ dE)) - ((aU[2] ^ dE) ^ dE);
        iArr9[(aU[1] ^ dE) ^ dE] = (dj + dA) - ((aU[23] ^ dE) ^ dE);
        iArr5[i8] = iArr9;
        int i9 = (aU[26] ^ dE) ^ dE;
        int[] iArr10 = new int[(aU[9] ^ dE) ^ dE];
        iArr10[(aU[0] ^ dE) ^ dE] = ((cl + df) - ((aU[20] ^ dE) ^ dE)) - ((aU[2] ^ dE) ^ dE);
        iArr10[(aU[1] ^ dE) ^ dE] = (dj + dA) - ((aU[21] ^ dE) ^ dE);
        iArr5[i9] = iArr10;
        e = iArr5;
        this.aV = new int[(aU[9] ^ dE) ^ dE];
        this.bQ = (aU[0] ^ dE) ^ dE;
        dy = cl + ((aU[27] ^ dE) ^ dE);
        dF = dj + (dA / ((aU[9] ^ dE) ^ dE)) + ((aU[19] ^ dE) ^ dE);
        ds = (dj + dA) - ((aU[28] ^ dE) ^ dE);
        int[] iArr11 = new int[(aU[14] ^ dE) ^ dE];
        iArr11[(aU[0] ^ dE) ^ dE] = ((cl + (df / ((aU[9] ^ dE) ^ dE))) - ((aU[29] ^ dE) ^ dE)) - ((aU[13] ^ dE) ^ dE);
        iArr11[(aU[1] ^ dE) ^ dE] = (cl + (df / ((aU[9] ^ dE) ^ dE))) - ((aU[29] ^ dE) ^ dE);
        iArr11[(aU[9] ^ dE) ^ dE] = ((cl + (df / ((aU[9] ^ dE) ^ dE))) - ((aU[29] ^ dE) ^ dE)) + ((aU[13] ^ dE) ^ dE);
        aT = iArr11;
        aR = new int[(aU[14] ^ dE) ^ dE];
        this.dw = bB + ((aU[30] ^ dE) ^ dE) + ((aU[31] ^ dE) ^ dE);
        this.du = (aU[0] ^ dE) ^ dE;
        f148u = new cT("");
        f147t = new cT("");
        this.dr = (aU[1] ^ dE) ^ dE;
        this.dt = (aU[9] ^ dE) ^ dE;
    }

    public static C0006af a() {
        if (a == null) {
            a = new C0006af();
        }
        return a;
    }
}
