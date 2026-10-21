package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cD.class */
public final class cD {
    public int dP;
    public static final int ju;
    public int bB;
    public int dn;
    public C0063ci n;
    public int dq;
    public int bF;
    public int dJ;
    public int di;
    private static int[] fc;
    public int cJ;
    public int dm;
    public int dM;

    /* JADX INFO: renamed from: do, reason: not valid java name */
    public int f195do;
    public boolean bs;
    public int bV;
    public int dO;
    public int[][] h = new int[(fc[0] ^ ju) ^ ju][];
    public cA b = new cA();
    public boolean br = (fc[1] ^ ju) ^ ju;

    static {
        hH();
        ju = fc[21];
    }

    private static void hH() {
        fc = new int[22];
        fc[0] = "   ".length();
        fc[1] = " ".length();
        fc[2] = ((((167 + 16) - 168) + 170) ^ (((88 + 72) - 20) + 10)) & (((183 ^ 172) ^ (31 ^ 43)) ^ (-" ".length()));
        fc[3] = (((165 + 80) - 64) + 26) ^ (((61 + 142) - 45) + 39);
        fc[4] = 9 ^ 12;
        fc[5] = "  ".length();
        fc[6] = -((115 ^ 53) ^ (243 ^ 157));
        fc[7] = ((150 + 46) - 190) + 194;
        fc[8] = 91 ^ 95;
        fc[9] = 24 ^ 23;
        fc[10] = 28 ^ 8;
        fc[11] = -" ".length();
        fc[12] = (((157 + 115) - 118) + 19) ^ (((81 + 0) - 32) + 132);
        fc[13] = 190 ^ 150;
        fc[14] = 201 ^ 197;
        fc[15] = (((120 + 37) - 15) + 6) ^ (((41 + 42) - 72) + 155);
        fc[16] = (((46 ^ 16) + (((31 + 42) - (-16)) + 56)) - (207 ^ 161)) + (59 ^ 1);
        fc[17] = (192 ^ 166) ^ (83 ^ 9);
        fc[18] = 144 ^ 189;
        fc[19] = (((61 ^ 103) + (232 ^ 161)) - (-(82 ^ 107))) + ((240 ^ 195) & ((155 ^ 168) ^ (-1)));
        fc[20] = -(109 ^ 121);
        fc[21] = (-22338) & 574947265;
    }

    public final void ai(aA aAVar) {
        if (equals(C0075cu.f381a) && C0075cu.m227a().I()) {
            return;
        }
        if ((!equals(C0075cu.f381a) || C0075cu.m227a().f399a == null) && C0075cu.dz) {
            if ((C0073cs.f361a == C0075cu.m227a() || C0073cs.f361a == C0065ck.m215a()) && aE.b == null && this.br && !C0059ce.ca) {
                if (C0073cs.f345a.aJ && equals(C0075cu.f381a)) {
                    return;
                }
                aAVar.g(-aAVar.l(), -aAVar.p());
                aAVar.e((fc[2] ^ ju) ^ ju, (fc[2] ^ ju) ^ ju, C0073cs.cl, C0073cs.dj);
                if (this.b != null) {
                    this.b.d(aAVar, this.bF, this.bB, this.dm);
                }
                if (this.b.a != null && this.b.a.h == null && this.h != null) {
                    C0020at.b(aAVar, this.h[C0059ce.m206c().ht][this.dn], this.bF, this.bB + ((fc[0] ^ ju) ^ ju) + (C0073cs.ih % ((fc[3] ^ ju) ^ ju) > ((fc[4] ^ ju) ^ ju) ? (fc[1] ^ ju) ^ ju : (fc[2] ^ ju) ^ ju), this.dm == ((fc[1] ^ ju) ^ ju) ? (fc[2] ^ ju) ^ ju : (fc[5] ^ ju) ^ ju, C0033bf.cu);
                }
                aAVar.g(-aAVar.l(), -aAVar.p());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public cD() {
        for (int i = (fc[2] ^ ju) ^ ju; i < this.h.length; i++) {
            this.h[i] = new int[(fc[0] ^ ju) ^ ju];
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
    public final void e(String str, int i) {
        if (str.startsWith(Y.b("+\u001dǞ\u0006H\u0011\u001aẬH\u0016\u0006\u0012\u0011Ầ\u001c"))) {
            return;
        }
        if (str.indexOf(Y.b("\u0003\u001d\u001bG\u001eẔ\u0011O\u0006\u0095\u0017")) != ((fc[11] ^ ju) ^ ju)) {
            C0082e.r();
        }
        C0083f.m260a(str);
        String strC = C0007ag.c(str);
        if (this.b.f194s.size() <= 0 || !strC.equals(((cC) this.b.f194s.lastElement()).Q)) {
            if (this.b.f194s.size() > ((fc[3] ^ ju) ^ ju)) {
                for (int i2 = (fc[2] ^ ju) ^ ju; i2 < ((fc[4] ^ ju) ^ ju); i2++) {
                    this.b.f194s.removeElementAt((fc[2] ^ ju) ^ ju);
                }
            }
            this.b.a(strC, i, (C0059ce) null, (fc[2] ^ ju) ^ ju);
            if (this.b.f194s.size() == ((fc[1] ^ ju) ^ ju)) {
                this.bB = (fc[2] ^ ju) ^ ju;
                this.bF = (C0059ce.m206c().gV - C0075cu.iR) + (C0059ce.m206c().f275bU == ((fc[1] ^ ju) ^ ju) ? (fc[20] ^ ju) ^ ju : (fc[10] ^ ju) ^ ju);
            }
            this.bs = (fc[2] ^ ju) ^ ju;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(String str, C0059ce c0059ce, boolean z) {
        this.cJ = c0059ce.hf;
        this.b.a(str, (fc[0] ^ ju) ^ ju, c0059ce, z);
        this.bs = (fc[2] ^ ju) ^ ju;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void hI() {
        if (this.b != null && this.b.f194s != null && this.b.f194s.size() == 0 && this.bB != ((fc[6] ^ ju) ^ ju)) {
            this.b.cu -= (fc[1] ^ ju) ^ ju;
            if (this.b.cu <= 0) {
                this.bB = (fc[6] ^ ju) ^ ju;
                this.b.bD = (fc[2] ^ ju) ^ ju;
                this.b.f194s.removeAllElements();
                this.b.v = null;
                this.b.cu = (fc[7] ^ ju) ^ ju;
            }
        }
        if ((!equals(C0075cu.f381a) || C0075cu.m227a().f399a == null) && this.br) {
            if (this.bB != this.f195do) {
                this.dO = (this.f195do - this.bB) << ((fc[5] ^ ju) ^ ju);
                this.dq += this.dO;
                this.bB += this.dq >> ((fc[8] ^ ju) ^ ju);
                this.dq &= (fc[9] ^ ju) ^ ju;
            }
            if (this.bF != this.dP) {
                this.dM = (this.dP - this.bF) << ((fc[5] ^ ju) ^ ju);
                this.dJ += this.dM;
                this.bF += this.dJ >> ((fc[8] ^ ju) ^ ju);
                this.dJ &= (fc[9] ^ ju) ^ ju;
            }
            this.bV += (fc[1] ^ ju) ^ ju;
            if (this.bV == ((fc[4] ^ ju) ^ ju)) {
                this.bV = (fc[2] ^ ju) ^ ju;
                if (this.dn == 0) {
                    this.dn = (fc[1] ^ ju) ^ ju;
                } else {
                    this.dn = (fc[2] ^ ju) ^ ju;
                }
            }
            if (this.b != null) {
                if (this.b == null || this.b.a != null) {
                    if (!this.bs) {
                        if (this.di > 0) {
                            this.di -= (fc[1] ^ ju) ^ ju;
                            if (this.di == 0) {
                                C0073cs.f345a.cC();
                                C0073cs.f345a.bY();
                            }
                        }
                        if (C0073cs.ih % ((fc[0] ^ ju) ^ ju) == 0) {
                            if (C0059ce.m206c().f275bU == ((fc[1] ^ ju) ^ ju)) {
                                this.dP = (C0059ce.m206c().gV - ((fc[10] ^ ju) ^ ju)) - C0075cu.iR;
                            }
                            if (C0059ce.m206c().f275bU == ((fc[11] ^ ju) ^ ju)) {
                                this.dP = (C0059ce.m206c().gV + ((fc[10] ^ ju) ^ ju)) - C0075cu.iR;
                            }
                            if (this.dP <= ((fc[12] ^ ju) ^ ju)) {
                                this.dP += this.b.bB / ((fc[5] ^ ju) ^ ju);
                            }
                            if (this.dP >= C0073cs.cl - ((fc[12] ^ ju) ^ ju)) {
                                this.dP -= this.b.bB / ((fc[5] ^ ju) ^ ju);
                            }
                            this.f195do = (C0059ce.m206c().gq - ((fc[13] ^ ju) ^ ju)) - C0075cu.iW;
                            if (this.b.v != null && this.f195do < ((this.b.v.length + ((fc[1] ^ ju) ^ ju)) * ((fc[14] ^ ju) ^ ju)) + ((fc[3] ^ ju) ^ ju)) {
                                this.f195do = ((this.b.v.length + ((fc[1] ^ ju) ^ ju)) * ((fc[14] ^ ju) ^ ju)) + ((fc[3] ^ ju) ^ ju);
                            }
                            if (this.b.a.h != null) {
                                if (C0073cs.cl - ((fc[15] ^ ju) ^ ju) > ((fc[16] ^ ju) ^ ju) + this.b.bu) {
                                    this.dP = (C0073cs.cl - ((fc[17] ^ ju) ^ ju)) - (this.b.bu / ((fc[5] ^ ju) ^ ju));
                                    this.f195do = this.b.dm + ((fc[3] ^ ju) ^ ju);
                                } else {
                                    this.dP = (C0073cs.cl - ((fc[10] ^ ju) ^ ju)) - (this.b.bu / ((fc[5] ^ ju) ^ ju));
                                    this.f195do = ((fc[18] ^ ju) ^ ju) + this.b.dm;
                                    if (C0073cs.cl > C0073cs.dj || C0073cs.cl < ((fc[19] ^ ju) ^ ju)) {
                                        this.dP = (C0073cs.cl - ((fc[10] ^ ju) ^ ju)) - (this.b.bu / ((fc[5] ^ ju) ^ ju));
                                        this.f195do = this.b.dm + ((fc[3] ^ ju) ^ ju);
                                    }
                                }
                            }
                        }
                        if (this.bF > C0059ce.m206c().gV - C0075cu.iR) {
                            this.dm = (fc[11] ^ ju) ^ ju;
                        } else {
                            this.dm = (fc[1] ^ ju) ^ ju;
                        }
                    }
                    if (this.b.a != null) {
                        if (this.b.f194s.size() > ((fc[1] ^ ju) ^ ju)) {
                            if (this.b.a.cu == 0) {
                                this.b.bD += (fc[1] ^ ju) ^ ju;
                                if (this.b.bD >= this.b.a.bH) {
                                    this.b.bD = (fc[2] ^ ju) ^ ju;
                                    this.b.f194s.removeElementAt((fc[2] ^ ju) ^ ju);
                                    this.b.a = (cC) this.b.f194s.firstElement();
                                    this.b.hD();
                                    return;
                                }
                                return;
                            }
                            this.b.a.am = System.currentTimeMillis();
                            if (this.b.a.am - this.b.a.X >= 1000) {
                                this.b.a.X = System.currentTimeMillis();
                                this.b.a.cu -= (fc[1] ^ ju) ^ ju;
                            }
                            if (this.b.a.cu == 0) {
                                this.b.f194s.removeElementAt((fc[2] ^ ju) ^ ju);
                                if (this.b.f194s.size() == 0) {
                                    return;
                                }
                                this.b.a = (cC) this.b.f194s.firstElement();
                                this.b.hD();
                                return;
                            }
                            return;
                        }
                        if (this.b.f194s.size() == ((fc[1] ^ ju) ^ ju)) {
                            if (this.b.a.cu == 0) {
                                this.b.bD += (fc[1] ^ ju) ^ ju;
                                if (this.b.bD >= this.b.a.bH) {
                                    this.bs = (fc[1] ^ ju) ^ ju;
                                }
                                if (this.b.bD == this.b.a.bH) {
                                    this.f195do = (fc[6] ^ ju) ^ ju;
                                    this.dP = (C0059ce.m206c().gV - C0075cu.iR) + (C0059ce.m206c().f275bU == ((fc[1] ^ ju) ^ ju) ? (fc[20] ^ ju) ^ ju : (fc[10] ^ ju) ^ ju);
                                }
                                if (this.b.bD >= this.b.a.bH + ((fc[10] ^ ju) ^ ju)) {
                                    this.b.bD = (fc[2] ^ ju) ^ ju;
                                    this.b.f194s.removeAllElements();
                                    this.b.v = null;
                                    this.b.cu = (fc[7] ^ ju) ^ ju;
                                    return;
                                }
                                return;
                            }
                            this.b.a.am = System.currentTimeMillis();
                            if (this.b.a.am - this.b.a.X >= 1000) {
                                this.b.a.X = System.currentTimeMillis();
                                this.b.a.cu -= (fc[1] ^ ju) ^ ju;
                            }
                            if (this.b.a.cu == 0) {
                                this.bs = (fc[1] ^ ju) ^ ju;
                                this.f195do = (fc[6] ^ ju) ^ ju;
                                this.dP = (C0059ce.m206c().gV - C0075cu.iR) + (C0059ce.m206c().f275bU == ((fc[1] ^ ju) ^ ju) ? (fc[20] ^ ju) ^ ju : (fc[10] ^ ju) ^ ju);
                                this.b.bD = (fc[2] ^ ju) ^ ju;
                                this.b.f194s.removeAllElements();
                                this.b.v = null;
                                this.n = null;
                            }
                        }
                    }
                }
            }
        }
    }
}
