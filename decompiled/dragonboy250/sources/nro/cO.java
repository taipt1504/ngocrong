package nro;

import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cO.class */
public class cO implements InterfaceC0078cx {
    public int dv;
    public long bt;
    public boolean bj;
    public boolean dU;
    public int fl;
    public long am;
    public int gF;
    public boolean bH;
    public int cn;
    public cO h;
    public int df;
    public int dJ;
    public int eL;
    public int dL;
    public boolean dV;
    public boolean bB;
    public int cC;
    public int bQ;
    public static Image bc;
    public boolean bR;

    /* JADX INFO: renamed from: do, reason: not valid java name */
    public int f205do;
    public int dB;
    public C0059ce s;
    public int jL;
    public int dt;
    public int cc;
    public C0059ce t;
    public static cT aj;
    public int[] bS;
    public long bu;
    public boolean bZ;
    public int[] bT;
    public boolean aQ;
    public int dC;
    public boolean dW;
    public int dS;
    private static int[] fp;
    public boolean br;
    public boolean cz;
    public static cT ak;
    public int cS;
    public int[] fq;
    public int[][] r;
    public short n;
    public int dM;
    public int dD;
    public int dY;
    public Image bd;
    public static final int jM;

    /* JADX INFO: renamed from: bQ, reason: collision with other field name */
    public int[] f206bQ;

    /* JADX INFO: renamed from: bt, reason: collision with other field name */
    public boolean f207bt;
    public int eK;
    public int[] bP;
    public int dr;
    public int cJ;
    public boolean bD;
    public static cQ[] a;
    public boolean cT;
    public int in;
    public int[] fr;
    public int bg;
    public boolean cN;
    public byte aK;
    public long aR;
    public int bi;
    public int dN;
    public int dq;
    public int dx;
    public int hD;
    public int dI;
    public long ae;

    /* JADX INFO: renamed from: dY, reason: collision with other field name */
    public boolean f208dY = (fp[1] ^ jM) ^ jM;
    public int dO = (fp[0] ^ jM) ^ jM;
    public int bC = (fp[0] ^ jM) ^ jM;
    public cT ai = new cT(Y.b("\u001e8\u0001\u0005%\n\u0004\n"));
    public boolean dZ = (fp[1] ^ jM) ^ jM;
    public boolean bF = (fp[0] ^ jM) ^ jM;
    public boolean dX = (fp[0] ^ jM) ^ jM;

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
    public void cE() {
        int[] iArr = this.dL == 0 ? this.bP : this.bS;
        if (this.cC < iArr.length) {
            c(iArr);
            if (this.f205do >= C0075cu.iR && this.f205do <= C0075cu.iR + C0073cs.cl && this.dL == 0 && C0073cs.ih % ((fp[3] ^ jM) ^ jM) == 0) {
                aY.a();
            }
        }
        if (this.dJ == 0) {
            int i = this.s != null ? this.s.gV : this.h.f205do;
            int i2 = this.s != null ? this.s.gq : this.h.dq;
            if (!M()) {
                if (this.f205do > this.dS + a[this.df].L) {
                    this.dJ = (fp[0] ^ jM) ^ jM;
                }
                if (this.f205do < this.dS - a[this.df].L) {
                    this.dJ = (fp[0] ^ jM) ^ jM;
                }
            }
            if ((a[this.df].ag == ((fp[5] ^ jM) ^ jM) || a[this.df].ag == ((fp[6] ^ jM) ^ jM)) && !this.cT) {
                this.dq += (i2 - this.dq) / ((fp[29] ^ jM) ^ jM);
            }
            this.dM += (fp[0] ^ jM) ^ jM;
            if (this.dM > iArr.length - ((fp[0] ^ jM) ^ jM) || this.dJ == ((fp[0] ^ jM) ^ jM)) {
                this.dJ = (fp[0] ^ jM) ^ jM;
                if (this.dL == 0) {
                    if (this.s != null) {
                        this.s.a(this.bu, this.aR, (fp[1] ^ jM) ^ jM, (fp[0] ^ jM) ^ jM);
                    } else {
                        this.h.dj();
                    }
                    this.dX = (fp[1] ^ jM) ^ jM;
                } else {
                    if (this.s != null) {
                        aG.a(this.f205do + (this.dO * this.dI), this.dq, mo45s(), this.bu, this.aR, this.s, a().ae);
                    } else {
                        C0059ce c0059ce = new C0059ce();
                        c0059ce.gV = this.h.f205do;
                        c0059ce.gq = this.h.dq;
                        c0059ce.hf = (fp[41] ^ jM) ^ jM;
                        aG.a(this.f205do + (this.dO * this.dI), this.dq, mo45s(), this.bu, this.aR, c0059ce, a().ae);
                    }
                    this.dX = (fp[1] ^ jM) ^ jM;
                }
            }
            this.dO = this.f205do < i ? (fp[0] ^ jM) ^ jM : (fp[18] ^ jM) ^ jM;
        } else if (this.dJ == ((fp[0] ^ jM) ^ jM) && this.cC == iArr.length) {
            this.jL = (fp[3] ^ jM) ^ jM;
            this.dJ = (fp[1] ^ jM) ^ jM;
            this.dM = (fp[1] ^ jM) ^ jM;
            this.cC = (fp[1] ^ jM) ^ jM;
        }
        if (this.cC == ((fp[6] ^ jM) ^ jM) && this.s != null && this.s.hf == C0059ce.m206c().hf) {
            if (this.df == ((fp[42] ^ jM) ^ jM) && this.dL != 0) {
                C0075cu.iK = (fp[3] ^ jM) ^ jM;
            }
            if (this.df == ((fp[43] ^ jM) ^ jM)) {
                C0075cu.iK = (fp[3] ^ jM) ^ jM;
            }
        }
    }

    public void cu() {
        try {
            if (this.dU) {
                this.jL = (fp[0] ^ jM) ^ jM;
                this.dM = this.t.f275bU << ((fp[4] ^ jM) ^ jM);
                this.dJ = (fp[44] ^ jM) ^ jM;
                this.dL = (fp[1] ^ jM) ^ jM;
            }
            if (this.bD) {
            }
            if (this.cT || this.cN) {
                c(this.fq);
                return;
            }
            switch (a[this.df].ag) {
                case 0:
                    if (!N()) {
                        this.eK = (fp[1] ^ jM) ^ jM;
                    } else {
                        this.eK = this.fq[C0073cs.ih % this.fq.length];
                    }
                    break;
                case 1:
                case 2:
                case 3:
                    byte b = a[this.df].M;
                    byte b2 = b;
                    if (b == ((fp[0] ^ jM) ^ jM)) {
                        if (C0073cs.ih % ((fp[3] ^ jM) ^ jM) == ((fp[0] ^ jM) ^ jM)) {
                        }
                    } else if (b2 > ((fp[3] ^ jM) ^ jM)) {
                        b2 = (byte) (b2 + (this.bi % ((fp[3] ^ jM) ^ jM)));
                    } else if (C0073cs.ih % ((fp[3] ^ jM) ^ jM) == ((fp[0] ^ jM) ^ jM)) {
                        b2 = (byte) (b2 - ((fp[0] ^ jM) ^ jM));
                    }
                    this.f205do += b2 * this.dO;
                    if (this.f205do > this.dS + a[this.df].L) {
                        this.dO = (fp[18] ^ jM) ^ jM;
                    } else if (this.f205do < this.dS - a[this.df].L) {
                        this.dO = (fp[0] ^ jM) ^ jM;
                    }
                    if (C0007ag.j(this.f205do - C0059ce.m206c().gV) < ((fp[32] ^ jM) ^ jM) && C0007ag.j(this.f205do - this.dS) < a[this.df].L) {
                        this.dO = this.f205do > C0059ce.m206c().gV ? (fp[18] ^ jM) ^ jM : (fp[0] ^ jM) ^ jM;
                        if (C0007ag.j(this.f205do - C0059ce.m206c().gV) < ((fp[29] ^ jM) ^ jM)) {
                            this.f205do -= this.dO * ((fp[11] ^ jM) ^ jM);
                        }
                        this.jL = (fp[3] ^ jM) ^ jM;
                        this.gF = (fp[29] ^ jM) ^ jM;
                    }
                    c(this.dI > ((fp[35] ^ jM) ^ jM) ? this.fr : this.bT);
                    break;
                case 4:
                    byte b3 = (byte) (a[this.df].M + (this.bi % ((fp[3] ^ jM) ^ jM)));
                    this.f205do += b3 * this.dO;
                    if (C0073cs.ih % ((fp[11] ^ jM) ^ jM) > ((fp[3] ^ jM) ^ jM)) {
                        this.dq += b3 * this.bC;
                    }
                    if (this.f205do > this.dS + a[this.df].L) {
                        this.dO = (fp[18] ^ jM) ^ jM;
                        this.jL = (fp[3] ^ jM) ^ jM;
                        this.gF = (C0073cs.ih % ((fp[29] ^ jM) ^ jM)) + ((fp[29] ^ jM) ^ jM);
                        this.dJ = (fp[1] ^ jM) ^ jM;
                    } else if (this.f205do < this.dS - a[this.df].L) {
                        this.dO = (fp[0] ^ jM) ^ jM;
                        this.jL = (fp[3] ^ jM) ^ jM;
                        this.gF = (C0073cs.ih % ((fp[29] ^ jM) ^ jM)) + ((fp[29] ^ jM) ^ jM);
                        this.dJ = (fp[1] ^ jM) ^ jM;
                    }
                    if (this.dq > this.dY + ((fp[16] ^ jM) ^ jM)) {
                        this.bC = (fp[18] ^ jM) ^ jM;
                    } else if (this.dq < this.dY - (((fp[29] ^ jM) ^ jM) + (C0073cs.ih % ((fp[11] ^ jM) ^ jM)))) {
                        this.bC = (fp[0] ^ jM) ^ jM;
                    }
                    c(this.fr);
                    break;
                case 5:
                    byte b4 = (byte) (a[this.df].M + (this.bi % ((fp[3] ^ jM) ^ jM)));
                    this.f205do += b4 * this.dO;
                    byte b5 = (byte) (b4 + ((C0073cs.ih + this.bi) % ((fp[3] ^ jM) ^ jM)));
                    if (C0073cs.ih % ((fp[11] ^ jM) ^ jM) > ((fp[3] ^ jM) ^ jM)) {
                        this.dq += b5 * this.bC;
                    }
                    if (this.f205do > this.dS + a[this.df].L) {
                        this.dO = (fp[18] ^ jM) ^ jM;
                        this.jL = (fp[3] ^ jM) ^ jM;
                        this.gF = (C0073cs.ih % ((fp[29] ^ jM) ^ jM)) + ((fp[29] ^ jM) ^ jM);
                        this.dJ = (fp[1] ^ jM) ^ jM;
                    } else if (this.f205do < this.dS - a[this.df].L) {
                        this.dO = (fp[0] ^ jM) ^ jM;
                        this.jL = (fp[3] ^ jM) ^ jM;
                        this.gF = (C0073cs.ih % ((fp[29] ^ jM) ^ jM)) + ((fp[29] ^ jM) ^ jM);
                        this.dJ = (fp[1] ^ jM) ^ jM;
                    }
                    if (this.dq > this.dY + ((fp[16] ^ jM) ^ jM)) {
                        this.bC = (fp[18] ^ jM) ^ jM;
                    } else if (this.dq < this.dY - (((fp[29] ^ jM) ^ jM) + (C0073cs.ih % ((fp[11] ^ jM) ^ jM)))) {
                        this.bC = (fp[0] ^ jM) ^ jM;
                    }
                    if (C0023aw.a(this.f205do, this.dq, (fp[3] ^ jM) ^ jM)) {
                        if (C0073cs.ih % ((fp[11] ^ jM) ^ jM) <= ((fp[6] ^ jM) ^ jM)) {
                            this.bC = (fp[18] ^ jM) ^ jM;
                        } else {
                            this.dq = C0023aw.l(this.dq);
                            this.jL = (fp[5] ^ jM) ^ jM;
                            this.dJ = (fp[1] ^ jM) ^ jM;
                            this.bC = (fp[18] ^ jM) ^ jM;
                        }
                    }
                    break;
            }
        } catch (Exception e) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean M() {
        return (this.df < ((fp[40] ^ jM) ^ jM) || N()) ? (fp[1] ^ jM) ^ jM : (fp[0] ^ jM) ^ jM;
    }

    @Override // nro.InterfaceC0078cx
    public int s() {
        return this.dI;
    }

    public final cQ a() {
        return a[this.df];
    }

    static {
        ie();
        aj = new cT(Y.b("\u0004\u0014\u001d\u0013%\n\u0010"));
        ak = new cT(Y.b("\u0006\u0010\u0019*\u0007\u0007"));
        bc = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u001f\u0000\n=>I\u0018\u000b\u0015"));
        jM = fp[49];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void cP() {
        this.bt = 0L;
        this.dU = (fp[0] ^ jM) ^ jM;
        this.bt = 0L;
        this.jL = (fp[0] ^ jM) ^ jM;
        this.dJ = (fp[34] ^ jM) ^ jM;
        this.dM = -this.dO;
        this.dL = (fp[1] ^ jM) ^ jM;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static C0043bp m176a() {
        for (int i = (fp[1] ^ jM) ^ jM; i < C0075cu.f380ae.size(); i++) {
            cO cOVar = (cO) C0075cu.f380ae.elementAt(i);
            if (cOVar instanceof C0043bp) {
                return (C0043bp) cOVar;
            }
        }
        return null;
    }

    public final void id() {
        if (a[this.df].d != null) {
            this.dI = a[this.df].d.cu;
            this.dN = a[this.df].d.di;
            return;
        }
        a[this.df].d = new C0070cp();
        String string = new StringBuffer().append(Y.b("G8\u0001\u0005G")).append(this.df).toString();
        if ("".getClass().getResourceAsStream(string) != null) {
            a[this.df].d.y(new StringBuffer().append(string).append(Y.b("G\u0011\u000f\u0013\t")).toString());
            a[this.df].d.K = bQ.b(new StringBuffer().append(string).append(Y.b("G\u001c\u0003\u0000F\u0015\u001c\b")).toString());
        } else {
            C0014an.a().t(this.df);
        }
        if (aj.size() > ((fp[13] ^ jM) ^ jM)) {
            a[Integer.parseInt((String) aj.elementAt((fp[1] ^ jM) ^ jM))].d = null;
            aj.removeElementAt((fp[1] ^ jM) ^ jM);
        }
        aj.addElement(String.valueOf(this.df));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static aK m177a() {
        for (int i = (fp[1] ^ jM) ^ jM; i < C0075cu.f380ae.size(); i++) {
            cO cOVar = (cO) C0075cu.f380ae.elementAt(i);
            if (cOVar instanceof aK) {
                return (aK) cOVar;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean n() {
        if (a[this.df] != null && a[this.df].d != null && this.jL != 0) {
            return (fp[0] ^ jM) ^ jM;
        }
        return (fp[1] ^ jM) ^ jM;
    }

    @Override // nro.InterfaceC0078cx
    /* JADX INFO: renamed from: t */
    public int mo203t() {
        return this.f205do;
    }

    public void cY() {
        if (this.hD != 0) {
            this.hD = (fp[1] ^ jM) ^ jM;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public cO(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i2, int i3, long j, byte b, long j2, short s, short s2, byte b2, byte b3) {
        int[] iArr = new int[(fp[2] ^ jM) ^ jM];
        iArr[(fp[1] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr[(fp[0] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr[(fp[3] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr[(fp[4] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr[(fp[5] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr[(fp[6] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr[(fp[7] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr[(fp[8] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr[(fp[9] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr[(fp[10] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr[(fp[11] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr[(fp[12] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        this.fq = iArr;
        int[] iArr2 = new int[(fp[13] ^ jM) ^ jM];
        iArr2[(fp[1] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr2[(fp[0] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr2[(fp[3] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr2[(fp[4] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr2[(fp[5] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
        iArr2[(fp[6] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
        iArr2[(fp[7] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
        iArr2[(fp[8] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
        iArr2[(fp[9] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
        iArr2[(fp[10] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
        iArr2[(fp[11] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
        iArr2[(fp[12] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
        iArr2[(fp[2] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
        iArr2[(fp[14] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
        iArr2[(fp[15] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
        this.fr = iArr2;
        int[] iArr3 = new int[(fp[8] ^ jM) ^ jM];
        iArr3[(fp[1] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr3[(fp[0] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr3[(fp[3] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
        iArr3[(fp[4] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
        iArr3[(fp[5] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
        iArr3[(fp[6] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
        iArr3[(fp[7] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
        this.bT = iArr3;
        int[] iArr4 = new int[(fp[4] ^ jM) ^ jM];
        iArr4[(fp[1] ^ jM) ^ jM] = (fp[5] ^ jM) ^ jM;
        iArr4[(fp[0] ^ jM) ^ jM] = (fp[6] ^ jM) ^ jM;
        iArr4[(fp[3] ^ jM) ^ jM] = (fp[7] ^ jM) ^ jM;
        this.bP = iArr4;
        int[] iArr5 = new int[(fp[4] ^ jM) ^ jM];
        iArr5[(fp[1] ^ jM) ^ jM] = (fp[8] ^ jM) ^ jM;
        iArr5[(fp[0] ^ jM) ^ jM] = (fp[9] ^ jM) ^ jM;
        iArr5[(fp[3] ^ jM) ^ jM] = (fp[10] ^ jM) ^ jM;
        this.bS = iArr5;
        this.f206bQ = new int[(fp[0] ^ jM) ^ jM];
        this.dB = (fp[16] ^ jM) ^ jM;
        this.dv = (fp[17] ^ jM) ^ jM;
        this.dC = (fp[17] ^ jM) ^ jM;
        this.in = (fp[1] ^ jM) ^ jM;
        this.dV = (fp[1] ^ jM) ^ jM;
        byte[] bArr = new byte[(fp[3] ^ jM) ^ jM];
        bArr[(fp[1] ^ jM) ^ jM] = ((fp[18] ^ jM) ^ jM) == true ? 1 : 0;
        bArr[(fp[0] ^ jM) ^ jM] = ((fp[0] ^ jM) ^ jM) == true ? 1 : 0;
        this.dU = (fp[1] ^ jM) ^ jM;
        int[][] iArr6 = new int[(fp[7] ^ jM) ^ jM][];
        int i4 = (fp[1] ^ jM) ^ jM;
        int[] iArr7 = new int[(fp[9] ^ jM) ^ jM];
        iArr7[(fp[1] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr7[(fp[0] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr7[(fp[3] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr7[(fp[4] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr7[(fp[5] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr7[(fp[6] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr7[(fp[7] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr7[(fp[8] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr6[i4] = iArr7;
        int i5 = (fp[0] ^ jM) ^ jM;
        int[] iArr8 = new int[(fp[9] ^ jM) ^ jM];
        iArr8[(fp[1] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr8[(fp[0] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr8[(fp[3] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr8[(fp[4] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr8[(fp[5] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr8[(fp[6] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr8[(fp[7] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr8[(fp[8] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr6[i5] = iArr8;
        int i6 = (fp[3] ^ jM) ^ jM;
        int[] iArr9 = new int[(fp[9] ^ jM) ^ jM];
        iArr9[(fp[1] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr9[(fp[0] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr9[(fp[3] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr9[(fp[4] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr9[(fp[5] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr9[(fp[6] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr9[(fp[7] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr9[(fp[8] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr6[i6] = iArr9;
        int i7 = (fp[4] ^ jM) ^ jM;
        int[] iArr10 = new int[(fp[9] ^ jM) ^ jM];
        iArr10[(fp[1] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr10[(fp[0] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr10[(fp[3] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr10[(fp[4] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr10[(fp[5] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr10[(fp[6] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr10[(fp[7] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr10[(fp[8] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr6[i7] = iArr10;
        int i8 = (fp[5] ^ jM) ^ jM;
        int[] iArr11 = new int[(fp[9] ^ jM) ^ jM];
        iArr11[(fp[1] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr11[(fp[0] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr11[(fp[3] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr11[(fp[4] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr11[(fp[5] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr11[(fp[6] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr11[(fp[7] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr11[(fp[8] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr6[i8] = iArr11;
        int i9 = (fp[6] ^ jM) ^ jM;
        int[] iArr12 = new int[(fp[9] ^ jM) ^ jM];
        iArr12[(fp[1] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr12[(fp[0] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr12[(fp[3] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr12[(fp[4] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr12[(fp[5] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr12[(fp[6] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr12[(fp[7] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr12[(fp[8] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr6[i9] = iArr12;
        this.r = iArr6;
        this.bH = (fp[0] ^ jM) ^ jM;
        this.cT = z2;
        this.bD = z4;
        this.cN = z5;
        this.dD = i3;
        this.bi = i;
        this.df = i2;
        this.bt = j;
        this.f205do = s;
        this.dS = s;
        this.dq = s2;
        this.dY = s2;
        this.jL = b2;
        if (i2 != ((fp[19] ^ jM) ^ jM)) {
            cz();
            id();
        }
        if (!c(String.valueOf(i2))) {
            ak.addElement(String.valueOf(i2));
        }
        this.ae = j2;
        this.aK = b3;
        m175if();
        this.bj = (fp[1] ^ jM) ^ jM;
        this.dr = s;
        this.dt = s2;
        if (N()) {
            int[] iArr13 = new int[(fp[20] ^ jM) ^ jM];
            iArr13[(fp[1] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr13[(fp[0] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr13[(fp[3] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr13[(fp[4] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr13[(fp[5] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr13[(fp[6] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr13[(fp[7] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr13[(fp[8] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr13[(fp[9] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr13[(fp[10] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr13[(fp[11] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr13[(fp[12] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr13[(fp[2] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr13[(fp[14] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr13[(fp[15] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr13[(fp[13] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr13[(fp[21] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            this.fq = iArr13;
            int[] iArr14 = new int[(fp[20] ^ jM) ^ jM];
            iArr14[(fp[1] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr14[(fp[0] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr14[(fp[3] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr14[(fp[4] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr14[(fp[5] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr14[(fp[6] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr14[(fp[7] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr14[(fp[8] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr14[(fp[9] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr14[(fp[10] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr14[(fp[11] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr14[(fp[12] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr14[(fp[2] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr14[(fp[14] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr14[(fp[15] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr14[(fp[13] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr14[(fp[21] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            this.fr = iArr14;
            int[] iArr15 = new int[(fp[20] ^ jM) ^ jM];
            iArr15[(fp[1] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr15[(fp[0] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr15[(fp[3] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr15[(fp[4] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr15[(fp[5] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr15[(fp[6] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr15[(fp[7] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr15[(fp[8] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr15[(fp[9] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr15[(fp[10] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr15[(fp[11] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr15[(fp[12] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr15[(fp[2] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr15[(fp[14] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr15[(fp[15] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr15[(fp[13] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr15[(fp[21] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            this.bT = iArr15;
            int[] iArr16 = new int[(fp[2] ^ jM) ^ jM];
            iArr16[(fp[1] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
            iArr16[(fp[0] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
            iArr16[(fp[3] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
            iArr16[(fp[4] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
            iArr16[(fp[5] ^ jM) ^ jM] = (fp[5] ^ jM) ^ jM;
            iArr16[(fp[6] ^ jM) ^ jM] = (fp[5] ^ jM) ^ jM;
            iArr16[(fp[7] ^ jM) ^ jM] = (fp[5] ^ jM) ^ jM;
            iArr16[(fp[8] ^ jM) ^ jM] = (fp[5] ^ jM) ^ jM;
            iArr16[(fp[9] ^ jM) ^ jM] = (fp[6] ^ jM) ^ jM;
            iArr16[(fp[10] ^ jM) ^ jM] = (fp[6] ^ jM) ^ jM;
            iArr16[(fp[11] ^ jM) ^ jM] = (fp[6] ^ jM) ^ jM;
            iArr16[(fp[12] ^ jM) ^ jM] = (fp[6] ^ jM) ^ jM;
            this.bP = iArr16;
            int[] iArr17 = new int[(fp[2] ^ jM) ^ jM];
            iArr17[(fp[1] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
            iArr17[(fp[0] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
            iArr17[(fp[3] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
            iArr17[(fp[4] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
            iArr17[(fp[5] ^ jM) ^ jM] = (fp[5] ^ jM) ^ jM;
            iArr17[(fp[6] ^ jM) ^ jM] = (fp[5] ^ jM) ^ jM;
            iArr17[(fp[7] ^ jM) ^ jM] = (fp[5] ^ jM) ^ jM;
            iArr17[(fp[8] ^ jM) ^ jM] = (fp[5] ^ jM) ^ jM;
            iArr17[(fp[9] ^ jM) ^ jM] = (fp[6] ^ jM) ^ jM;
            iArr17[(fp[10] ^ jM) ^ jM] = (fp[6] ^ jM) ^ jM;
            iArr17[(fp[11] ^ jM) ^ jM] = (fp[6] ^ jM) ^ jM;
            iArr17[(fp[12] ^ jM) ^ jM] = (fp[6] ^ jM) ^ jM;
            this.bS = iArr17;
        } else if (M()) {
            int[] iArr18 = new int[(fp[2] ^ jM) ^ jM];
            iArr18[(fp[1] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr18[(fp[0] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr18[(fp[3] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr18[(fp[4] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr18[(fp[5] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr18[(fp[6] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr18[(fp[7] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr18[(fp[8] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr18[(fp[9] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr18[(fp[10] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr18[(fp[11] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr18[(fp[12] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            this.fq = iArr18;
            int[] iArr19 = new int[(fp[21] ^ jM) ^ jM];
            iArr19[(fp[1] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr19[(fp[0] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr19[(fp[3] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr19[(fp[4] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr19[(fp[5] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr19[(fp[6] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr19[(fp[7] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr19[(fp[8] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr19[(fp[9] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr19[(fp[10] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr19[(fp[11] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr19[(fp[12] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr19[(fp[2] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
            iArr19[(fp[14] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
            iArr19[(fp[15] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
            iArr19[(fp[13] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
            this.fr = iArr19;
            int[] iArr20 = new int[(fp[9] ^ jM) ^ jM];
            iArr20[(fp[1] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr20[(fp[0] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr20[(fp[3] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr20[(fp[4] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr20[(fp[5] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr20[(fp[6] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr20[(fp[7] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
            iArr20[(fp[8] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
            this.bT = iArr20;
            int[] iArr21 = new int[(fp[12] ^ jM) ^ jM];
            iArr21[(fp[1] ^ jM) ^ jM] = (fp[5] ^ jM) ^ jM;
            iArr21[(fp[0] ^ jM) ^ jM] = (fp[5] ^ jM) ^ jM;
            iArr21[(fp[3] ^ jM) ^ jM] = (fp[5] ^ jM) ^ jM;
            iArr21[(fp[4] ^ jM) ^ jM] = (fp[6] ^ jM) ^ jM;
            iArr21[(fp[5] ^ jM) ^ jM] = (fp[6] ^ jM) ^ jM;
            iArr21[(fp[6] ^ jM) ^ jM] = (fp[6] ^ jM) ^ jM;
            iArr21[(fp[7] ^ jM) ^ jM] = (fp[7] ^ jM) ^ jM;
            iArr21[(fp[8] ^ jM) ^ jM] = (fp[7] ^ jM) ^ jM;
            iArr21[(fp[9] ^ jM) ^ jM] = (fp[7] ^ jM) ^ jM;
            iArr21[(fp[10] ^ jM) ^ jM] = (fp[7] ^ jM) ^ jM;
            iArr21[(fp[11] ^ jM) ^ jM] = (fp[7] ^ jM) ^ jM;
            this.bP = iArr21;
            int[] iArr22 = new int[(fp[12] ^ jM) ^ jM];
            iArr22[(fp[1] ^ jM) ^ jM] = (fp[8] ^ jM) ^ jM;
            iArr22[(fp[0] ^ jM) ^ jM] = (fp[8] ^ jM) ^ jM;
            iArr22[(fp[3] ^ jM) ^ jM] = (fp[8] ^ jM) ^ jM;
            iArr22[(fp[4] ^ jM) ^ jM] = (fp[9] ^ jM) ^ jM;
            iArr22[(fp[5] ^ jM) ^ jM] = (fp[9] ^ jM) ^ jM;
            iArr22[(fp[6] ^ jM) ^ jM] = (fp[9] ^ jM) ^ jM;
            iArr22[(fp[7] ^ jM) ^ jM] = (fp[10] ^ jM) ^ jM;
            iArr22[(fp[8] ^ jM) ^ jM] = (fp[10] ^ jM) ^ jM;
            iArr22[(fp[9] ^ jM) ^ jM] = (fp[10] ^ jM) ^ jM;
            iArr22[(fp[10] ^ jM) ^ jM] = (fp[10] ^ jM) ^ jM;
            iArr22[(fp[11] ^ jM) ^ jM] = (fp[10] ^ jM) ^ jM;
            this.bS = iArr22;
        } else if (q()) {
            int[] iArr23 = new int[(fp[2] ^ jM) ^ jM];
            iArr23[(fp[1] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr23[(fp[0] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr23[(fp[3] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr23[(fp[4] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr23[(fp[5] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr23[(fp[6] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr23[(fp[7] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr23[(fp[8] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr23[(fp[9] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr23[(fp[10] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr23[(fp[11] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr23[(fp[12] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            this.fq = iArr23;
            int[] iArr24 = new int[(fp[21] ^ jM) ^ jM];
            iArr24[(fp[1] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr24[(fp[0] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr24[(fp[3] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
            iArr24[(fp[4] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
            iArr24[(fp[5] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr24[(fp[6] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr24[(fp[7] ^ jM) ^ jM] = (fp[5] ^ jM) ^ jM;
            iArr24[(fp[8] ^ jM) ^ jM] = (fp[5] ^ jM) ^ jM;
            iArr24[(fp[9] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr24[(fp[10] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr24[(fp[11] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
            iArr24[(fp[12] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
            iArr24[(fp[2] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr24[(fp[14] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr24[(fp[15] ^ jM) ^ jM] = (fp[5] ^ jM) ^ jM;
            iArr24[(fp[13] ^ jM) ^ jM] = (fp[5] ^ jM) ^ jM;
            this.fr = iArr24;
            int[] iArr25 = new int[(fp[9] ^ jM) ^ jM];
            iArr25[(fp[1] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr25[(fp[0] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr25[(fp[3] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
            iArr25[(fp[4] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
            iArr25[(fp[5] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr25[(fp[6] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr25[(fp[7] ^ jM) ^ jM] = (fp[5] ^ jM) ^ jM;
            iArr25[(fp[8] ^ jM) ^ jM] = (fp[5] ^ jM) ^ jM;
            this.bT = iArr25;
            int[] iArr26 = new int[(fp[9] ^ jM) ^ jM];
            iArr26[(fp[1] ^ jM) ^ jM] = (fp[6] ^ jM) ^ jM;
            iArr26[(fp[0] ^ jM) ^ jM] = (fp[7] ^ jM) ^ jM;
            iArr26[(fp[3] ^ jM) ^ jM] = (fp[8] ^ jM) ^ jM;
            iArr26[(fp[4] ^ jM) ^ jM] = (fp[9] ^ jM) ^ jM;
            iArr26[(fp[5] ^ jM) ^ jM] = (fp[10] ^ jM) ^ jM;
            iArr26[(fp[6] ^ jM) ^ jM] = (fp[11] ^ jM) ^ jM;
            iArr26[(fp[7] ^ jM) ^ jM] = (fp[12] ^ jM) ^ jM;
            iArr26[(fp[8] ^ jM) ^ jM] = (fp[2] ^ jM) ^ jM;
            this.bP = iArr26;
            int[] iArr27 = new int[(fp[5] ^ jM) ^ jM];
            iArr27[(fp[1] ^ jM) ^ jM] = (fp[6] ^ jM) ^ jM;
            iArr27[(fp[0] ^ jM) ^ jM] = (fp[2] ^ jM) ^ jM;
            iArr27[(fp[3] ^ jM) ^ jM] = (fp[14] ^ jM) ^ jM;
            iArr27[(fp[4] ^ jM) ^ jM] = (fp[15] ^ jM) ^ jM;
            this.bS = iArr27;
        } else {
            int[] iArr28 = new int[(fp[2] ^ jM) ^ jM];
            iArr28[(fp[1] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr28[(fp[0] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr28[(fp[3] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr28[(fp[4] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr28[(fp[5] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr28[(fp[6] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr28[(fp[7] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr28[(fp[8] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
            iArr28[(fp[9] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr28[(fp[10] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr28[(fp[11] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr28[(fp[12] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            this.fq = iArr28;
            int[] iArr29 = new int[(fp[13] ^ jM) ^ jM];
            iArr29[(fp[1] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr29[(fp[0] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr29[(fp[3] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr29[(fp[4] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr29[(fp[5] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr29[(fp[6] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr29[(fp[7] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr29[(fp[8] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr29[(fp[9] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
            iArr29[(fp[10] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
            iArr29[(fp[11] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
            iArr29[(fp[12] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
            iArr29[(fp[2] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr29[(fp[14] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr29[(fp[15] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            this.fr = iArr29;
            int[] iArr30 = new int[(fp[8] ^ jM) ^ jM];
            iArr30[(fp[1] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr30[(fp[0] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
            iArr30[(fp[3] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr30[(fp[4] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            iArr30[(fp[5] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
            iArr30[(fp[6] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
            iArr30[(fp[7] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
            this.bT = iArr30;
            int[] iArr31 = new int[(fp[4] ^ jM) ^ jM];
            iArr31[(fp[1] ^ jM) ^ jM] = (fp[5] ^ jM) ^ jM;
            iArr31[(fp[0] ^ jM) ^ jM] = (fp[6] ^ jM) ^ jM;
            iArr31[(fp[3] ^ jM) ^ jM] = (fp[7] ^ jM) ^ jM;
            this.bP = iArr31;
            int[] iArr32 = new int[(fp[4] ^ jM) ^ jM];
            iArr32[(fp[1] ^ jM) ^ jM] = (fp[8] ^ jM) ^ jM;
            iArr32[(fp[0] ^ jM) ^ jM] = (fp[9] ^ jM) ^ jM;
            iArr32[(fp[3] ^ jM) ^ jM] = (fp[10] ^ jM) ^ jM;
            this.bS = iArr32;
        }
        C0007ag.k(new StringBuffer().append(Y.b("%:,G!!OO")).append(i).toString());
    }

    public void c(int[] iArr) {
        if (this.cC > iArr.length - ((fp[0] ^ jM) ^ jM)) {
            this.cC = (fp[1] ^ jM) ^ jM;
        }
        this.eK = iArr[this.cC];
        this.cC += (fp[0] ^ jM) ^ jM;
    }

    @Override // nro.InterfaceC0078cx
    /* JADX INFO: renamed from: u */
    public int mo200u() {
        return this.dq;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public cO() {
        int[] iArr = new int[(fp[2] ^ jM) ^ jM];
        iArr[(fp[1] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr[(fp[0] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr[(fp[3] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr[(fp[4] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr[(fp[5] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr[(fp[6] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr[(fp[7] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr[(fp[8] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr[(fp[9] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr[(fp[10] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr[(fp[11] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr[(fp[12] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        this.fq = iArr;
        int[] iArr2 = new int[(fp[13] ^ jM) ^ jM];
        iArr2[(fp[1] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr2[(fp[0] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr2[(fp[3] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr2[(fp[4] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr2[(fp[5] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
        iArr2[(fp[6] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
        iArr2[(fp[7] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
        iArr2[(fp[8] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
        iArr2[(fp[9] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
        iArr2[(fp[10] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
        iArr2[(fp[11] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
        iArr2[(fp[12] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
        iArr2[(fp[2] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
        iArr2[(fp[14] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
        iArr2[(fp[15] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
        this.fr = iArr2;
        int[] iArr3 = new int[(fp[8] ^ jM) ^ jM];
        iArr3[(fp[1] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr3[(fp[0] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr3[(fp[3] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
        iArr3[(fp[4] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
        iArr3[(fp[5] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
        iArr3[(fp[6] ^ jM) ^ jM] = (fp[4] ^ jM) ^ jM;
        iArr3[(fp[7] ^ jM) ^ jM] = (fp[3] ^ jM) ^ jM;
        this.bT = iArr3;
        int[] iArr4 = new int[(fp[4] ^ jM) ^ jM];
        iArr4[(fp[1] ^ jM) ^ jM] = (fp[5] ^ jM) ^ jM;
        iArr4[(fp[0] ^ jM) ^ jM] = (fp[6] ^ jM) ^ jM;
        iArr4[(fp[3] ^ jM) ^ jM] = (fp[7] ^ jM) ^ jM;
        this.bP = iArr4;
        int[] iArr5 = new int[(fp[4] ^ jM) ^ jM];
        iArr5[(fp[1] ^ jM) ^ jM] = (fp[8] ^ jM) ^ jM;
        iArr5[(fp[0] ^ jM) ^ jM] = (fp[9] ^ jM) ^ jM;
        iArr5[(fp[3] ^ jM) ^ jM] = (fp[10] ^ jM) ^ jM;
        this.bS = iArr5;
        this.f206bQ = new int[(fp[0] ^ jM) ^ jM];
        this.dB = (fp[16] ^ jM) ^ jM;
        this.dv = (fp[17] ^ jM) ^ jM;
        this.dC = (fp[17] ^ jM) ^ jM;
        this.in = (fp[1] ^ jM) ^ jM;
        this.dV = (fp[1] ^ jM) ^ jM;
        byte[] bArr = new byte[(fp[3] ^ jM) ^ jM];
        bArr[(fp[1] ^ jM) ^ jM] = ((fp[18] ^ jM) ^ jM) == true ? 1 : 0;
        bArr[(fp[0] ^ jM) ^ jM] = ((fp[0] ^ jM) ^ jM) == true ? 1 : 0;
        this.dU = (fp[1] ^ jM) ^ jM;
        int[][] iArr6 = new int[(fp[7] ^ jM) ^ jM][];
        int i = (fp[1] ^ jM) ^ jM;
        int[] iArr7 = new int[(fp[9] ^ jM) ^ jM];
        iArr7[(fp[1] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr7[(fp[0] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr7[(fp[3] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr7[(fp[4] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr7[(fp[5] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr7[(fp[6] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr7[(fp[7] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr7[(fp[8] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr6[i] = iArr7;
        int i2 = (fp[0] ^ jM) ^ jM;
        int[] iArr8 = new int[(fp[9] ^ jM) ^ jM];
        iArr8[(fp[1] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr8[(fp[0] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr8[(fp[3] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr8[(fp[4] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr8[(fp[5] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr8[(fp[6] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr8[(fp[7] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr8[(fp[8] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr6[i2] = iArr8;
        int i3 = (fp[3] ^ jM) ^ jM;
        int[] iArr9 = new int[(fp[9] ^ jM) ^ jM];
        iArr9[(fp[1] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr9[(fp[0] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr9[(fp[3] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr9[(fp[4] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr9[(fp[5] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr9[(fp[6] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr9[(fp[7] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr9[(fp[8] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr6[i3] = iArr9;
        int i4 = (fp[4] ^ jM) ^ jM;
        int[] iArr10 = new int[(fp[9] ^ jM) ^ jM];
        iArr10[(fp[1] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr10[(fp[0] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr10[(fp[3] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr10[(fp[4] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr10[(fp[5] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr10[(fp[6] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr10[(fp[7] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr10[(fp[8] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr6[i4] = iArr10;
        int i5 = (fp[5] ^ jM) ^ jM;
        int[] iArr11 = new int[(fp[9] ^ jM) ^ jM];
        iArr11[(fp[1] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr11[(fp[0] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr11[(fp[3] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr11[(fp[4] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr11[(fp[5] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr11[(fp[6] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr11[(fp[7] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr11[(fp[8] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr6[i5] = iArr11;
        int i6 = (fp[6] ^ jM) ^ jM;
        int[] iArr12 = new int[(fp[9] ^ jM) ^ jM];
        iArr12[(fp[1] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr12[(fp[0] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr12[(fp[3] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr12[(fp[4] ^ jM) ^ jM] = (fp[1] ^ jM) ^ jM;
        iArr12[(fp[5] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr12[(fp[6] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr12[(fp[7] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr12[(fp[8] ^ jM) ^ jM] = (fp[0] ^ jM) ^ jM;
        iArr6[i6] = iArr12;
        this.r = iArr6;
        this.bH = (fp[0] ^ jM) ^ jM;
    }

    @Override // nro.InterfaceC0078cx
    /* JADX INFO: renamed from: r */
    public int mo44r() {
        return this.dN;
    }

    private static void ie() {
        fp = new int[50];
        fp[0] = " ".length();
        fp[1] = (41 ^ 110) & ((28 ^ 91) ^ (-1));
        fp[2] = (62 ^ 29) ^ (119 ^ 88);
        fp[3] = "  ".length();
        fp[4] = "   ".length();
        fp[5] = 13 ^ 9;
        fp[6] = (((9 + 120) - (-37)) + 13) ^ (((11 + 56) - (-44)) + 71);
        fp[7] = (124 ^ 15) ^ (78 ^ 59);
        fp[8] = (83 ^ 95) ^ (145 ^ 154);
        fp[9] = (244 ^ 199) ^ (78 ^ 117);
        fp[10] = (((95 + 172) - 92) + 14) ^ (((129 + 161) - 218) + 108);
        fp[11] = (((37 + 118) - 76) + 71) ^ (((47 + 38) - 73) + 144);
        fp[12] = 23 ^ 28;
        fp[13] = (((154 + 76) - 136) + 91) ^ (((168 + 140) - 215) + 89);
        fp[14] = 4 ^ 9;
        fp[15] = 7 ^ 9;
        fp[16] = 220 ^ 196;
        fp[17] = (88 ^ 7) ^ (85 ^ 110);
        fp[18] = -" ".length();
        fp[19] = (33 ^ 13) ^ (41 ^ 67);
        fp[20] = 151 ^ 134;
        fp[21] = (202 ^ 140) ^ (72 ^ 30);
        fp[22] = 121 ^ 96;
        fp[23] = 27 ^ 105;
        fp[24] = ((115 + 115) - 138) + 40;
        fp[25] = ((8 + 5) - (-20)) + 98;
        fp[26] = (200 ^ 140) ^ (177 ^ 132);
        fp[27] = 176 ^ 153;
        fp[28] = (215 ^ 141) ^ (208 ^ 170);
        fp[29] = 73 ^ 93;
        fp[30] = -(177 ^ 181);
        fp[31] = 113 ^ 33;
        fp[32] = 86 ^ 126;
        fp[33] = (227 ^ 180) ^ (118 ^ 27);
        fp[34] = -"   ".length();
        fp[35] = (184 ^ 146) ^ (30 ^ 42);
        fp[36] = (227 ^ 168) ^ (51 ^ 57);
        fp[37] = (139 ^ 199) ^ (102 ^ 105);
        fp[38] = 251 ^ 191;
        fp[39] = 40 ^ 100;
        fp[40] = 60 ^ 117;
        fp[41] = -((190 ^ 134) ^ (66 ^ 30));
        fp[42] = " ".length() ^ (22 ^ 79);
        fp[43] = (215 ^ 190) ^ (86 ^ 102);
        fp[44] = -((62 ^ 33) ^ (115 ^ 105));
        fp[45] = 252 ^ 192;
        fp[46] = 84 ^ 117;
        fp[47] = (-1) & 16777215;
        fp[48] = (((47 + 22) - (-83)) + 1) ^ (((95 + 94) - 65) + 47);
        fp[49] = (-((-12433) & 29183)) & (-1025) & 574942702;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean N() {
        return this.df == ((fp[39] ^ jM) ^ jM) ? (fp[0] ^ jM) ^ jM : (fp[1] ^ jM) ^ jM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void bY() {
        this.bR = (fp[1] ^ jM) ^ jM;
    }

    public void cv() {
        if (this.dx == 0 && C0073cs.ih % ((fp[22] ^ jM) ^ jM) == 0) {
            C0011ak.a((fp[23] ^ jM) ^ jM, this, (fp[0] ^ jM) ^ jM);
        }
        if (this.dx == ((fp[0] ^ jM) ^ jM) && C0073cs.ih % ((fp[5] ^ jM) ^ jM) == 0) {
            C0011ak.a((fp[24] ^ jM) ^ jM, this, (fp[0] ^ jM) ^ jM);
        }
        if (this.dx == ((fp[3] ^ jM) ^ jM) && C0073cs.ih % ((fp[8] ^ jM) ^ jM) == 0) {
            C0011ak.a((fp[25] ^ jM) ^ jM, this, (fp[0] ^ jM) ^ jM);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean h() {
        return (a[this.df].d == null || a[this.df].d.bD != ((fp[3] ^ jM) ^ jM)) ? (fp[1] ^ jM) ^ jM : (fp[0] ^ jM) ^ jM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean c(String str) {
        for (int i = (fp[1] ^ jM) ^ jM; i < ak.size(); i++) {
            if (((String) ak.elementAt(i)).equals(str)) {
                return (fp[0] ^ jM) ^ jM;
            }
        }
        return (fp[1] ^ jM) ^ jM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Z() {
        this.f207bt = (fp[1] ^ jM) ^ jM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void d(cO cOVar) {
        this.h = cOVar;
        this.dX = (fp[0] ^ jM) ^ jM;
        this.s = null;
        this.dJ = (fp[1] ^ jM) ^ jM;
        this.dM = (fp[1] ^ jM) ^ jM;
        this.jL = (fp[4] ^ jM) ^ jM;
        this.cC = (fp[1] ^ jM) ^ jM;
        this.dO = cOVar.f205do > this.f205do ? (fp[0] ^ jM) ^ jM : (fp[18] ^ jM) ^ jM;
        int i = cOVar.f205do;
        int i2 = cOVar.dq;
        if (C0007ag.j(i - this.f205do) >= (this.dI << ((fp[0] ^ jM) ^ jM)) || C0007ag.j(i2 - this.dq) >= (this.dN << ((fp[0] ^ jM) ^ jM))) {
            this.dL = (fp[0] ^ jM) ^ jM;
            return;
        }
        if (this.f205do < i) {
            this.f205do = i - this.dI;
        } else {
            this.f205do = i + this.dI;
        }
        this.dL = (fp[1] ^ jM) ^ jM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void cg() {
        this.cz = (fp[1] ^ jM) ^ jM;
    }

    public void dj() {
        if (this.bt <= 0 || this.jL == ((fp[4] ^ jM) ^ jM) || this.jL == ((fp[8] ^ jM) ^ jM)) {
            return;
        }
        this.bg = (fp[5] ^ jM) ^ jM;
        this.jL = (fp[8] ^ jM) ^ jM;
        if (a().ag == 0 || C0007ag.j(this.f205do - this.dS) >= ((fp[35] ^ jM) ^ jM)) {
            return;
        }
        this.f205do -= ((fp[11] ^ jM) ^ jM) * this.dO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void d(C0059ce c0059ce) {
        this.dX = (fp[0] ^ jM) ^ jM;
        this.h = null;
        this.s = c0059ce;
        this.dJ = (fp[1] ^ jM) ^ jM;
        this.dM = (fp[1] ^ jM) ^ jM;
        this.jL = (fp[4] ^ jM) ^ jM;
        this.cC = (fp[1] ^ jM) ^ jM;
        this.dO = c0059ce.gV > this.f205do ? (fp[0] ^ jM) ^ jM : (fp[18] ^ jM) ^ jM;
        int i = c0059ce.gV;
        int i2 = c0059ce.gq;
        if (C0007ag.j(i - this.f205do) >= (this.dI << ((fp[0] ^ jM) ^ jM)) || C0007ag.j(i2 - this.dq) >= (this.dN << ((fp[0] ^ jM) ^ jM))) {
            this.dL = (fp[0] ^ jM) ^ jM;
        } else {
            this.dL = (fp[1] ^ jM) ^ jM;
        }
    }

    public void C(aA aAVar) {
        int i;
        if (this.dV) {
            return;
        }
        if (this.dZ) {
            if (this.f207bt) {
                C0020at.b(aAVar, this.n, this.bQ, this.cn, this.dO == ((fp[0] ^ jM) ^ jM) ? (fp[1] ^ jM) ^ jM : (fp[3] ^ jM) ^ jM, (fp[46] ^ jM) ^ jM);
                return;
            } else {
                a[this.df].d.c(aAVar, this.eK, this.bQ, this.cn, this.dO == ((fp[0] ^ jM) ^ jM) ? (fp[1] ^ jM) ^ jM : (fp[0] ^ jM) ^ jM, (fp[3] ^ jM) ^ jM);
                return;
            }
        }
        if (!D.N && this.bF && this.jL != 0) {
            byte b = C0023aw.U;
            if (C0023aw.a(this.dr + (b / ((fp[3] ^ jM) ^ jM)), this.dt + ((fp[0] ^ jM) ^ jM), (fp[5] ^ jM) ^ jM)) {
                aAVar.e((this.dr / b) * b, ((this.dt - ((fp[35] ^ jM) ^ jM)) / b) * b, b, (fp[17] ^ jM) ^ jM);
            } else if (C0023aw.f((this.dr - (b / ((fp[3] ^ jM) ^ jM))) / b, (this.dt + ((fp[0] ^ jM) ^ jM)) / b) == 0) {
                aAVar.e((this.dr / b) * b, ((this.dt - ((fp[35] ^ jM) ^ jM)) / b) * b, (fp[17] ^ jM) ^ jM, (fp[17] ^ jM) ^ jM);
            } else if (C0023aw.f((this.dr + (b / ((fp[3] ^ jM) ^ jM))) / b, (this.dt + ((fp[0] ^ jM) ^ jM)) / b) == 0) {
                aAVar.e((this.dr / b) * b, ((this.dt - ((fp[35] ^ jM) ^ jM)) / b) * b, b, (fp[17] ^ jM) ^ jM);
            } else if (C0023aw.a(this.dr - (b / ((fp[3] ^ jM) ^ jM)), this.dt + ((fp[0] ^ jM) ^ jM), (fp[9] ^ jM) ^ jM)) {
                aAVar.e((this.dr / ((fp[16] ^ jM) ^ jM)) * b, ((this.dt - ((fp[35] ^ jM) ^ jM)) / b) * b, b, (fp[17] ^ jM) ^ jM);
            }
            aAVar.a(C0023aw.p, this.dr, this.dt, (fp[4] ^ jM) ^ jM);
            aAVar.e(C0075cu.iR, C0075cu.iW - C0073cs.cF, C0075cu.bF, C0075cu.bD + (((fp[3] ^ jM) ^ jM) * C0073cs.cF));
        }
        if (r()) {
            if (this.jL == ((fp[0] ^ jM) ^ jM) && this.dL > 0 && C0073cs.ih % ((fp[4] ^ jM) ^ jM) == 0) {
                return;
            }
            aAVar.g((fp[1] ^ jM) ^ jM, C0073cs.cF);
            if (this.f207bt) {
                C0020at.b(aAVar, this.n, this.f205do, (this.dq + this.eL) - ((fp[10] ^ jM) ^ jM), this.dO == ((fp[0] ^ jM) ^ jM) ? (fp[1] ^ jM) ^ jM : (fp[3] ^ jM) ^ jM, (fp[46] ^ jM) ^ jM);
            } else {
                a[this.df].d.c(aAVar, this.eK, this.f205do, this.dq + this.eL, this.dO == ((fp[0] ^ jM) ^ jM) ? (fp[1] ^ jM) ^ jM : (fp[0] ^ jM) ^ jM, (fp[3] ^ jM) ^ jM);
            }
            aAVar.g((fp[1] ^ jM) ^ jM, -C0073cs.cF);
            if (C0059ce.m206c().f242e == null || !C0059ce.m206c().f242e.equals(this) || this.jL == ((fp[0] ^ jM) ^ jM) || this.bt <= 0 || this.bd == null) {
                return;
            }
            int iA = aA.a(this.bd);
            int iD = aA.d(this.bd);
            int i2 = (iA * this.dv) / ((fp[17] ^ jM) ^ jM);
            int i3 = i2;
            if (this.dC >= this.dv) {
                int i4 = this.dC;
                if (C0073cs.ih % ((fp[7] ^ jM) ^ jM) > ((fp[4] ^ jM) ^ jM)) {
                    int i5 = this.in;
                    i = i5;
                    this.in = i5 + ((fp[0] ^ jM) ^ jM);
                } else {
                    i = this.in;
                }
                int i6 = i4 - i;
                this.dC = i6;
                i3 = (iA * i6) / ((fp[17] ^ jM) ^ jM);
                if (this.dC <= 0) {
                    this.dC = (fp[1] ^ jM) ^ jM;
                }
                if (this.dC < this.dv) {
                    this.dC = this.dv;
                }
                if (this.in >= ((fp[4] ^ jM) ^ jM)) {
                    this.in = (fp[4] ^ jM) ^ jM;
                }
            }
            aAVar.a(C0075cu.au, this.f205do - (iA >> ((fp[0] ^ jM) ^ jM)), (this.dq - this.dN) - ((fp[6] ^ jM) ^ jM), (fp[29] ^ jM) ^ jM);
            aAVar.U((fp[47] ^ jM) ^ jM);
            aAVar.c(this.f205do - (iA >> ((fp[0] ^ jM) ^ jM)), (this.dq - this.dN) - ((fp[6] ^ jM) ^ jM), i3, (fp[3] ^ jM) ^ jM);
            aAVar.b(this.bd, (fp[1] ^ jM) ^ jM, (fp[1] ^ jM) ^ jM, i2, iD, (fp[1] ^ jM) ^ jM, this.f205do - (iA >> ((fp[0] ^ jM) ^ jM)), (this.dq - this.dN) - ((fp[6] ^ jM) ^ jM), (fp[29] ^ jM) ^ jM);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.InterfaceC0078cx
    public boolean p() {
        return (this.jL == 0 || this.jL == ((fp[0] ^ jM) ^ jM)) ? (fp[0] ^ jM) ^ jM : (fp[1] ^ jM) ^ jM;
    }

    public static C0034bg a(byte b) {
        cO cOVar = (cO) C0075cu.f380ae.elementAt(b);
        if (cOVar instanceof C0034bg) {
            return (C0034bg) cOVar;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean q() {
        return ((this.df >= ((fp[33] ^ jM) ^ jM) && this.df <= ((fp[36] ^ jM) ^ jM)) || this.df == ((fp[37] ^ jM) ^ jM) || this.df == ((fp[38] ^ jM) ^ jM)) ? (fp[0] ^ jM) ^ jM : (fp[1] ^ jM) ^ jM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean r() {
        if (this.f205do >= C0075cu.iR && this.f205do <= C0075cu.iR + C0075cu.bF && this.dq >= C0075cu.iW && this.dq <= C0075cu.iW + C0075cu.bD + ((fp[35] ^ jM) ^ jM) && a[this.df] != null && a[this.df].d != null && a[this.df].d.K != null && this.jL != 0) {
            return (fp[0] ^ jM) ^ jM;
        }
        return (fp[1] ^ jM) ^ jM;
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
    public void bZ() {
        long j;
        int i;
        long j2;
        int i2;
        if (this.dZ) {
            return;
        }
        cn();
        if (this.bR && C0073cs.ih % ((fp[6] ^ jM) ^ jM) == 0) {
            int i3 = (fp[26] ^ jM) ^ jM;
            int i4 = this.f205do;
            int i5 = this.dq;
            i2 = (fp[0] ^ jM) ^ jM;
            C0011ak.b(i3, i4, i5, i2);
        }
        int i6 = i2;
        if (this.cz && C0073cs.ih % ((fp[11] ^ jM) ^ jM) == 0) {
            i6 = i2;
            int i7 = (fp[27] ^ jM) ^ jM;
            int i8 = this.f205do;
            C0068cn.a(new C0069co(i7, i8, this.dq, (fp[4] ^ jM) ^ jM, (fp[0] ^ jM) ^ jM, (fp[0] ^ jM) ^ jM));
            i6 = i8;
        }
        i6 = i2;
        long j3 = i6;
        if (!C0073cs.aJ && this.jL != ((fp[0] ^ jM) ^ jM) && this.jL != 0 && !C0073cs.aJ) {
            int i9 = C0073cs.ih;
            int i10 = (fp[13] ^ jM) ^ jM;
            int i11 = this.bi;
            i = (fp[0] ^ jM) ^ jM;
            if (i9 % (i10 + (i11 << i)) == 0) {
                j3 = i6;
                j3 = i6;
                j3 = i6;
                j3 = i;
                int i12 = (fp[1] ^ jM) ^ jM;
                j2 = i;
                while (i12 < C0075cu.Z.size()) {
                    C0059ce c0059ce = (C0059ce) C0075cu.Z.elementAt(i12);
                    if (c0059ce != null && c0059ce.cD && c0059ce.gE == ((fp[28] ^ jM) ^ jM)) {
                        C0059ce c0059ce2 = new C0059ce();
                        c0059ce2.gV = c0059ce.gV;
                        c0059ce2.gq = c0059ce.gq - c0059ce.eL;
                        if (c0059ce.ht == 0) {
                            j2 = -100;
                            aG.a(this.f205do + (this.dO * this.dI), this.dq, mo45s(), -100L, -100L, c0059ce2, (fp[22] ^ jM) ^ jM);
                        }
                    }
                    i12++;
                    j2 = j2;
                }
                j3 = j2;
                if (C0059ce.m206c().cD && C0059ce.m206c().gE == ((fp[28] ^ jM) ^ jM)) {
                    C0059ce c0059ce3 = new C0059ce();
                    c0059ce3.gV = C0059ce.m206c().gV;
                    c0059ce3.gq = C0059ce.m206c().gq - C0059ce.m206c().eL;
                    if (C0059ce.m206c().ht == 0) {
                        j3 = j2;
                        j3 = j2;
                        j3 = -100;
                        aG.a(this.f205do + (this.dO * this.dI), this.dq, mo45s(), -100L, -100L, c0059ce3, (fp[22] ^ jM) ^ jM);
                    }
                }
            }
        }
        j3 = j2;
        j3 = j2;
        j3 = j2;
        j3 = i6;
        j3 = i6;
        j3 = i6;
        j3 = i;
        j3 = i6;
        j3 = i6;
        j3 = i6;
        j3 = i6;
        j3 = i6;
        j3 = i6;
        long j4 = j3;
        if (this.hD != 0 && C0073cs.ih % ((fp[6] ^ jM) ^ jM) == 0) {
            j4 = j3;
            int i13 = this.hD;
            int i14 = this.f205do;
            C0068cn.a(new C0069co(i13, i14, this.dq + ((fp[16] ^ jM) ^ jM), (fp[4] ^ jM) ^ jM, (fp[6] ^ jM) ^ jM, (fp[0] ^ jM) ^ jM));
            j4 = i14;
        }
        j4 = j3;
        if (this.f208dY) {
            if (C0073cs.ih % ((fp[6] ^ jM) ^ jM) == 0) {
                j = j4;
                int i15 = (fp[26] ^ jM) ^ jM;
                int i16 = this.f205do;
                int i17 = this.dq;
                int i18 = (fp[0] ^ jM) ^ jM;
                C0011ak.b(i15, i16, i17, i18 == true ? 1 : 0);
                j = i18;
            }
            j = j4;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.am >= 1000) {
                this.cJ -= (fp[0] ^ jM) ^ jM;
                this.am = jCurrentTimeMillis;
                if (this.cJ < 0) {
                    this.f208dY = (fp[1] ^ jM) ^ jM;
                    this.cJ = (fp[1] ^ jM) ^ jM;
                }
            }
            if (h()) {
                this.eK = this.f206bQ[C0073cs.ih % this.f206bQ.length];
            } else if (N()) {
                this.eK = this.bP[C0073cs.ih % this.bP.length];
            } else if (M()) {
                if (C0073cs.ih % ((fp[29] ^ jM) ^ jM) > ((fp[6] ^ jM) ^ jM)) {
                    this.eK = (fp[12] ^ jM) ^ jM;
                } else {
                    this.eK = (fp[11] ^ jM) ^ jM;
                }
            } else if (q()) {
                if (C0073cs.ih % ((fp[29] ^ jM) ^ jM) > ((fp[6] ^ jM) ^ jM)) {
                    this.eK = (fp[0] ^ jM) ^ jM;
                } else {
                    this.eK = (fp[13] ^ jM) ^ jM;
                }
            } else if (C0073cs.ih % ((fp[29] ^ jM) ^ jM) > ((fp[6] ^ jM) ^ jM)) {
                this.eK = (fp[12] ^ jM) ^ jM;
            } else {
                this.eK = (fp[11] ^ jM) ^ jM;
            }
        }
        if (n()) {
            if (this.bF) {
                byte b = C0023aw.U;
                this.dr = this.f205do;
                this.cc = (fp[1] ^ jM) ^ jM;
                if (this.dt > 0 && !C0023aw.a(this.dr, this.dt, (fp[3] ^ jM) ^ jM)) {
                    if (C0023aw.f(this.dr / b, this.dt / b) == 0) {
                        this.bZ = (fp[0] ^ jM) ^ jM;
                    } else if (C0023aw.f(this.dr / b, this.dt / b) != 0 && !C0023aw.a(this.dr, this.dt, (fp[3] ^ jM) ^ jM)) {
                        this.dr = this.f205do;
                        this.dt = this.dq;
                        this.bZ = (fp[1] ^ jM) ^ jM;
                    }
                    while (this.bZ && this.cc < ((fp[11] ^ jM) ^ jM)) {
                        this.cc += (fp[0] ^ jM) ^ jM;
                        this.dt += (fp[16] ^ jM) ^ jM;
                        if (C0023aw.a(this.dr, this.dt, (fp[3] ^ jM) ^ jM)) {
                            if (this.dt % ((fp[16] ^ jM) ^ jM) == 0) {
                                break;
                            }
                            this.dt -= this.dt % ((fp[16] ^ jM) ^ jM);
                            break;
                        }
                    }
                }
            }
            if (this.ai != null || a[this.df].L == 0) {
                if (this.jL != ((fp[4] ^ jM) ^ jM) && this.dX) {
                    if (this.s != null) {
                        this.s.a(this.bu, this.aR, (fp[1] ^ jM) ^ jM, (fp[0] ^ jM) ^ jM);
                    } else if (this.h != null) {
                        this.h.dj();
                    }
                    this.dX = (fp[1] ^ jM) ^ jM;
                }
                if (this.aK > 0) {
                    cv();
                }
                switch (this.jL) {
                    case 1:
                        this.cT = (fp[1] ^ jM) ^ jM;
                        this.bD = (fp[1] ^ jM) ^ jM;
                        this.cN = (fp[1] ^ jM) ^ jM;
                        this.dq += this.dJ;
                        if (C0073cs.ih % ((fp[3] ^ jM) ^ jM) == 0) {
                            if (this.dM > ((fp[0] ^ jM) ^ jM)) {
                                this.dM -= (fp[0] ^ jM) ^ jM;
                            } else if (this.dM < ((fp[18] ^ jM) ^ jM)) {
                                this.dM += (fp[0] ^ jM) ^ jM;
                            }
                        }
                        this.f205do += this.dM;
                        if (h()) {
                            this.eK = this.f206bQ[C0073cs.ih % this.f206bQ.length];
                        } else if (N()) {
                            this.eK = this.bP[C0073cs.ih % this.bP.length];
                        } else if (M() || !q()) {
                            this.eK = (fp[12] ^ jM) ^ jM;
                        } else {
                            this.eK = (fp[13] ^ jM) ^ jM;
                        }
                        if (this.bj) {
                            this.bj = (fp[1] ^ jM) ^ jM;
                            if (this.dW) {
                                for (int i19 = (fp[1] ^ jM) ^ jM; i19 < C0075cu.f380ae.size(); i19++) {
                                    if (((cO) C0075cu.f380ae.elementAt(i19)).bi == this.bi) {
                                        C0075cu.f380ae.removeElementAt(i19);
                                    }
                                }
                            }
                            this.dJ = (fp[1] ^ jM) ^ jM;
                            this.dM = (fp[1] ^ jM) ^ jM;
                            int i20 = (fp[1] ^ jM) ^ jM;
                            this.dq = i20;
                            this.f205do = i20;
                            this.bt = a().Z;
                            this.jL = (fp[1] ^ jM) ^ jM;
                            this.bg = (fp[1] ^ jM) ^ jM;
                        } else {
                            if ((C0023aw.g(this.f205do, this.dq) & ((fp[3] ^ jM) ^ jM)) == ((fp[3] ^ jM) ^ jM)) {
                                this.dJ = this.dJ > ((fp[5] ^ jM) ^ jM) ? (fp[30] ^ jM) ^ jM : -this.dJ;
                                if (this.dL == 0) {
                                    this.dL = (fp[21] ^ jM) ^ jM;
                                }
                            } else {
                                this.dJ += (fp[0] ^ jM) ^ jM;
                            }
                            if (this.dL > 0) {
                                this.dL -= (fp[0] ^ jM) ^ jM;
                                if (this.dL == 0) {
                                    this.bj = (fp[0] ^ jM) ^ jM;
                                }
                            }
                        }
                        break;
                    case 2:
                        if (this.hD == 0 && !this.f208dY && !this.bR && !this.cz) {
                            this.bg = (fp[1] ^ jM) ^ jM;
                            c(this.fq);
                            switch (a[this.df].ag) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                    this.dJ += (fp[0] ^ jM) ^ jM;
                                    if (this.dJ > ((fp[11] ^ jM) ^ jM) + (this.bi % ((fp[11] ^ jM) ^ jM)) && ((this.s == null || C0007ag.j(this.s.gV - this.f205do) > ((fp[31] ^ jM) ^ jM)) && (this.h == null || C0007ag.j(this.h.f205do - this.f205do) > ((fp[31] ^ jM) ^ jM)))) {
                                        this.jL = (fp[6] ^ jM) ^ jM;
                                    }
                                    break;
                                case 4:
                                case 5:
                                    this.dJ += (fp[0] ^ jM) ^ jM;
                                    if (this.dJ > this.bi % ((fp[4] ^ jM) ^ jM) && ((this.s == null || C0007ag.j(this.s.gV - this.f205do) > ((fp[31] ^ jM) ^ jM)) && (this.h == null || C0007ag.j(this.h.f205do - this.f205do) > ((fp[31] ^ jM) ^ jM)))) {
                                        this.jL = (fp[6] ^ jM) ^ jM;
                                    }
                                    break;
                            }
                            if (this.s == null || C0073cs.ih % (((fp[11] ^ jM) ^ jM) + (this.dJ % ((fp[29] ^ jM) ^ jM))) != 0) {
                                if (this.h != null && C0073cs.ih % (((fp[11] ^ jM) ^ jM) + (this.dJ % ((fp[29] ^ jM) ^ jM))) == 0) {
                                    if (this.h.f205do > this.f205do) {
                                        this.dO = (fp[0] ^ jM) ^ jM;
                                    } else {
                                        this.dO = (fp[18] ^ jM) ^ jM;
                                    }
                                }
                            } else if (this.s.gV > this.f205do) {
                                this.dO = (fp[0] ^ jM) ^ jM;
                            } else {
                                this.dO = (fp[18] ^ jM) ^ jM;
                            }
                            if (this.gF > 0) {
                                this.gF -= (fp[0] ^ jM) ^ jM;
                                this.jL = (fp[3] ^ jM) ^ jM;
                            }
                        }
                        break;
                    case 3:
                        if (this.hD == 0 && !this.bR && !this.cz && !this.f208dY) {
                            cE();
                        }
                        break;
                    case 4:
                        if (this.hD == 0 && !this.bR && !this.cz && !this.f208dY) {
                            this.bg = (fp[1] ^ jM) ^ jM;
                            this.dJ += (fp[0] ^ jM) ^ jM;
                            if (this.dJ > ((fp[32] ^ jM) ^ jM) + (this.bi % ((fp[6] ^ jM) ^ jM))) {
                                this.dq -= (fp[3] ^ jM) ^ jM;
                                this.jL = (fp[6] ^ jM) ^ jM;
                                this.dJ = (fp[1] ^ jM) ^ jM;
                            }
                        }
                        break;
                    case 5:
                        if (this.hD == 0 && !this.bR && !this.cz) {
                            if (!this.f208dY) {
                                this.bg = (fp[1] ^ jM) ^ jM;
                                cu();
                            } else if (a[this.df].ag == ((fp[5] ^ jM) ^ jM)) {
                                this.fl += (fp[0] ^ jM) ^ jM;
                                this.cS += (fp[0] ^ jM) ^ jM;
                                this.eL += !this.aQ ? (fp[0] ^ jM) ^ jM : (fp[18] ^ jM) ^ jM;
                                if (this.cS == ((fp[11] ^ jM) ^ jM)) {
                                    this.cS = (fp[1] ^ jM) ^ jM;
                                    this.aQ = !this.aQ ? (fp[0] ^ jM) ^ jM : (fp[1] ^ jM) ^ jM;
                                }
                            }
                        }
                        break;
                    case 6:
                        this.bg = (fp[1] ^ jM) ^ jM;
                        this.dJ += (fp[0] ^ jM) ^ jM;
                        this.dq += this.dJ;
                        if (this.dq >= this.dY) {
                            this.dq = this.dY;
                            this.dJ = (fp[1] ^ jM) ^ jM;
                            this.jL = (fp[6] ^ jM) ^ jM;
                        }
                        break;
                    case 7:
                        if (!this.dX && C0073cs.ih % ((fp[5] ^ jM) ^ jM) == 0) {
                            if (h()) {
                                this.eK = this.f206bQ[C0073cs.ih % this.f206bQ.length];
                            } else if (N()) {
                                this.eK = this.bP[C0073cs.ih % this.bP.length];
                            } else if (M()) {
                                if (this.eK != ((fp[11] ^ jM) ^ jM)) {
                                    this.eK = (fp[11] ^ jM) ^ jM;
                                } else {
                                    this.eK = (fp[12] ^ jM) ^ jM;
                                }
                            } else if (q()) {
                                if (this.eK != ((fp[0] ^ jM) ^ jM)) {
                                    this.eK = (fp[0] ^ jM) ^ jM;
                                } else {
                                    this.eK = (fp[13] ^ jM) ^ jM;
                                }
                            } else if (this.eK != ((fp[11] ^ jM) ^ jM)) {
                                this.eK = (fp[11] ^ jM) ^ jM;
                            } else {
                                this.eK = (fp[12] ^ jM) ^ jM;
                            }
                        }
                        this.bg -= (fp[0] ^ jM) ^ jM;
                        if (this.bg <= 0 && (h() || N() || ((M() && this.eK == ((fp[12] ^ jM) ^ jM)) || ((q() && this.eK == ((fp[13] ^ jM) ^ jM)) || (this.df < ((fp[33] ^ jM) ^ jM) && this.eK == ((fp[12] ^ jM) ^ jM)))))) {
                            if ((this.t == null || !this.dU) && this.bt != 0) {
                                this.jL = (fp[6] ^ jM) ^ jM;
                                if (this.t != null) {
                                    this.dO = -this.t.f275bU;
                                    if (C0007ag.j(this.f205do - this.t.gV) < ((fp[16] ^ jM) ^ jM)) {
                                        this.jL = (fp[3] ^ jM) ^ jM;
                                    }
                                }
                                int i21 = (fp[1] ^ jM) ^ jM;
                                this.dL = i21;
                                this.dM = i21;
                                this.dJ = i21;
                                this.bg = (fp[1] ^ jM) ^ jM;
                            } else {
                                this.jL = (fp[0] ^ jM) ^ jM;
                                this.dM = this.t.f275bU << ((fp[0] ^ jM) ^ jM);
                                this.dJ = (fp[34] ^ jM) ^ jM;
                                this.dL = (fp[1] ^ jM) ^ jM;
                            }
                            this.t = null;
                            break;
                        } else if (a[this.df].ag != 0 && this.t != null) {
                            int i22 = (-this.t.f275bU) << ((fp[0] ^ jM) ^ jM);
                            if (this.f205do > this.dS - a[this.df].L && this.f205do < this.dS + a[this.df].L) {
                                this.f205do -= i22;
                                break;
                            }
                        }
                        break;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean O() {
        return ((this instanceof aK) || (this instanceof C0043bp) || (this instanceof C0030bc) || (this instanceof C0034bg)) ? (fp[0] ^ jM) ^ jM : (fp[1] ^ jM) ^ jM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b(short s) {
        this.f207bt = (fp[0] ^ jM) ^ jM;
        this.n = s;
    }

    public static void cz() {
        int i = (fp[1] ^ jM) ^ jM;
        for (int i2 = (fp[1] ^ jM) ^ jM; i2 < a.length; i2++) {
            if (a[i2].d != null) {
                i++;
            }
        }
        if (i >= ((fp[11] ^ jM) ^ jM)) {
            for (int i3 = (fp[1] ^ jM) ^ jM; i3 < a.length; i3++) {
                if (a[i3].d != null && i > ((fp[6] ^ jM) ^ jM)) {
                    a[i3].d = null;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void cn() {
        if (this.bH && h() && a[this.df].d != null) {
            this.r = (int[][]) C0064cj.d.get(String.valueOf(this.df));
            this.fq = this.r[(fp[1] ^ jM) ^ jM];
            this.fr = this.r[(fp[0] ^ jM) ^ jM];
            this.bT = this.r[(fp[3] ^ jM) ^ jM];
            this.bP = this.r[(fp[4] ^ jM) ^ jM];
            this.bS = this.r[(fp[5] ^ jM) ^ jM];
            this.f206bQ = this.r[(fp[6] ^ jM) ^ jM];
            this.bH = (fp[1] ^ jM) ^ jM;
        }
    }

    @Override // nro.InterfaceC0078cx
    public void cj() {
        if (this.jL == ((fp[6] ^ jM) ^ jM)) {
            this.jL = (fp[3] ^ jM) ^ jM;
            int i = (fp[1] ^ jM) ^ jM;
            this.dL = i;
            this.dM = i;
            this.dJ = i;
            this.gF = (fp[48] ^ jM) ^ jM;
        }
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public final void m175if() {
        this.dv = (int) ((this.bt * 100) / this.ae);
        if (this.dv >= ((fp[17] ^ jM) ^ jM)) {
            this.dC = this.dv;
        }
        this.in = (fp[1] ^ jM) ^ jM;
        if (this.dv < ((fp[35] ^ jM) ^ jM)) {
            this.bd = C0075cu.f394aD;
        } else if (this.dv < ((fp[45] ^ jM) ^ jM)) {
            this.bd = C0075cu.av;
        } else {
            this.bd = C0075cu.am;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static C0030bc m178a() {
        for (int i = (fp[1] ^ jM) ^ jM; i < C0075cu.f380ae.size(); i++) {
            cO cOVar = (cO) C0075cu.f380ae.elementAt(i);
            if (cOVar instanceof C0030bc) {
                return (C0030bc) cOVar;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s */
    public boolean mo45s() {
        return (this.bB || this.aK > 0) ? (fp[0] ^ jM) ^ jM : (fp[1] ^ jM) ^ jM;
    }
}
