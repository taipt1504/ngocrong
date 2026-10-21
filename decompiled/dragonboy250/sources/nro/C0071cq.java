package nro;

import javax.microedition.lcdui.Image;

/* JADX INFO: renamed from: nro.cq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cq.class */
public final class C0071cq {
    public int[] eb;
    public int bu;
    public C0072cr[] a;
    public int dr;
    public C0072cr p;
    public int dS;
    public int dy;
    public int id;
    public int dn;
    public int bQ;
    public int dP;
    public int dA;
    public int dI;
    public int bC;
    public int dM;
    public static int[][] q;
    public int df;
    public cT v;
    private static int[] ec;
    public int dt;
    public byte[] s;
    public short L;
    public int dm;
    public int dN;
    public byte[] t;
    public static final int ie;
    public int[] br;
    public int dF;
    public long aT;
    public C0004ad b;

    /* JADX INFO: renamed from: do, reason: not valid java name */
    public int f339do;
    public int dU;
    public int bV;
    public int dY;
    public boolean bB;
    public int cJ;

    /* JADX INFO: renamed from: q, reason: collision with other field name */
    public C0059ce f340q;
    public int cn;
    public int[] ed;
    public int dj;
    public int dO;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public C0004ad[] f341a;
    public int dJ;
    public int dq;
    public int[] ee;
    public int[] ef;
    public int dL;
    public int cl;
    public int bg;
    public static short[][] d;
    public int dX;
    public int bi;
    public int dw;
    public boolean bj;
    public int du;

    /* JADX WARN: Multi-variable type inference failed */
    public void a(boolean z) {
        if (this.f341a != null) {
            for (int i = (ec[1] ^ ie) ^ ie; i < this.f341a.length; i++) {
                if (this.f341a[i] != null) {
                    if (this.f341a[i].L == 0) {
                        cO cOVarB = C0075cu.b(this.f341a[i].bV);
                        if (cOVarB != null) {
                            cOVarB.dZ = z;
                            cOVarB.dV = (ec[1] ^ ie) ^ ie;
                            cOVarB.bQ = this.ef[i];
                            cOVarB.cn = this.eb[i];
                        }
                    } else {
                        C0059ce c0059ceM206c = C0059ce.m206c().hf == this.f341a[i].bV ? C0059ce.m206c() : C0075cu.a(this.f341a[i].bV);
                        if (c0059ceM206c != null) {
                            c0059ceM206c.aV = z;
                            c0059ceM206c.ck = (ec[1] ^ ie) ^ ie;
                            c0059ceM206c.hs = this.ef[i];
                            c0059ceM206c.hy = this.eb[i];
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        hh();
        short[][] sArr = new short[ec[44]][];
        int i = ec[1];
        short[] sArr2 = new short[ec[7]];
        sArr2[ec[1]] = ec[63];
        sArr2[ec[4]] = ec[64];
        sArr2[ec[6]] = ec[9];
        sArr[i] = sArr2;
        int i2 = ec[4];
        short[] sArr3 = new short[ec[7]];
        sArr3[ec[1]] = ec[45];
        sArr3[ec[4]] = ec[65];
        sArr3[ec[6]] = ec[9];
        sArr[i2] = sArr3;
        int i3 = ec[6];
        short[] sArr4 = new short[ec[7]];
        sArr4[ec[1]] = ec[66];
        sArr4[ec[4]] = ec[67];
        sArr4[ec[6]] = ec[9];
        sArr[i3] = sArr4;
        int i4 = ec[7];
        short[] sArr5 = new short[ec[7]];
        sArr5[ec[1]] = ec[1];
        sArr5[ec[4]] = ec[1];
        sArr5[ec[6]] = ec[4];
        sArr[i4] = sArr5;
        int i5 = ec[9];
        short[] sArr6 = new short[ec[7]];
        sArr6[ec[1]] = ec[68];
        sArr6[ec[4]] = ec[63];
        sArr6[ec[6]] = ec[6];
        sArr[i5] = sArr6;
        int i6 = ec[11];
        short[] sArr7 = new short[ec[7]];
        sArr7[ec[1]] = ec[33];
        sArr7[ec[4]] = ec[63];
        sArr7[ec[6]] = ec[6];
        sArr[i6] = sArr7;
        int i7 = ec[13];
        short[] sArr8 = new short[ec[7]];
        sArr8[ec[1]] = ec[69];
        sArr8[ec[4]] = ec[63];
        sArr8[ec[6]] = ec[6];
        sArr[i7] = sArr8;
        int i8 = ec[12];
        short[] sArr9 = new short[ec[7]];
        sArr9[ec[1]] = ec[60];
        sArr9[ec[4]] = ec[70];
        sArr9[ec[6]] = ec[13];
        sArr[i8] = sArr9;
        int i9 = ec[10];
        short[] sArr10 = new short[ec[7]];
        sArr10[ec[1]] = ec[0];
        sArr10[ec[4]] = ec[36];
        sArr10[ec[6]] = ec[9];
        sArr[i9] = sArr10;
        int i10 = ec[8];
        short[] sArr11 = new short[ec[7]];
        sArr11[ec[1]] = ec[71];
        sArr11[ec[4]] = ec[72];
        sArr11[ec[6]] = ec[12];
        sArr[i10] = sArr11;
        int i11 = ec[0];
        short[] sArr12 = new short[ec[7]];
        sArr12[ec[1]] = ec[73];
        sArr12[ec[4]] = ec[74];
        sArr12[ec[6]] = ec[13];
        sArr[i11] = sArr12;
        int i12 = ec[5];
        short[] sArr13 = new short[ec[7]];
        sArr13[ec[1]] = ec[75];
        sArr13[ec[4]] = ec[76];
        sArr13[ec[6]] = ec[9];
        sArr[i12] = sArr13;
        int i13 = ec[3];
        short[] sArr14 = new short[ec[7]];
        sArr14[ec[1]] = ec[75];
        sArr14[ec[4]] = ec[76];
        sArr14[ec[6]] = ec[9];
        sArr[i13] = sArr14;
        int i14 = ec[14];
        short[] sArr15 = new short[ec[7]];
        sArr15[ec[1]] = ec[75];
        sArr15[ec[4]] = ec[76];
        sArr15[ec[6]] = ec[9];
        sArr[i14] = sArr15;
        int i15 = ec[16];
        short[] sArr16 = new short[ec[7]];
        sArr16[ec[1]] = ec[77];
        sArr16[ec[4]] = ec[78];
        sArr16[ec[6]] = ec[7];
        sArr[i15] = sArr16;
        int i16 = ec[18];
        short[] sArr17 = new short[ec[7]];
        sArr17[ec[1]] = ec[21];
        sArr17[ec[4]] = ec[55];
        sArr17[ec[6]] = ec[7];
        sArr[i16] = sArr17;
        int i17 = ec[20];
        short[] sArr18 = new short[ec[7]];
        sArr18[ec[1]] = ec[79];
        sArr18[ec[4]] = ec[80];
        sArr18[ec[6]] = ec[9];
        sArr[i17] = sArr18;
        int i18 = ec[22];
        short[] sArr19 = new short[ec[7]];
        sArr19[ec[1]] = ec[30];
        sArr19[ec[4]] = ec[81];
        sArr19[ec[6]] = ec[13];
        sArr[i18] = sArr19;
        int i19 = ec[24];
        short[] sArr20 = new short[ec[7]];
        sArr20[ec[1]] = ec[82];
        sArr20[ec[4]] = ec[83];
        sArr20[ec[6]] = ec[6];
        sArr[i19] = sArr20;
        int i20 = ec[23];
        short[] sArr21 = new short[ec[7]];
        sArr21[ec[1]] = ec[33];
        sArr21[ec[4]] = ec[84];
        sArr21[ec[6]] = ec[13];
        sArr[i20] = sArr21;
        int i21 = ec[21];
        short[] sArr22 = new short[ec[7]];
        sArr22[ec[1]] = ec[38];
        sArr22[ec[4]] = ec[85];
        sArr22[ec[6]] = ec[13];
        sArr[i21] = sArr22;
        int i22 = ec[19];
        short[] sArr23 = new short[ec[7]];
        sArr23[ec[1]] = ec[73];
        sArr23[ec[4]] = ec[86];
        sArr23[ec[6]] = ec[7];
        sArr[i22] = sArr23;
        int i23 = ec[17];
        short[] sArr24 = new short[ec[7]];
        sArr24[ec[1]] = ec[48];
        sArr24[ec[4]] = ec[75];
        sArr24[ec[6]] = ec[9];
        sArr[i23] = sArr24;
        int i24 = ec[15];
        short[] sArr25 = new short[ec[7]];
        sArr25[ec[1]] = ec[87];
        sArr25[ec[4]] = ec[88];
        sArr25[ec[6]] = ec[9];
        sArr[i24] = sArr25;
        int i25 = ec[2];
        short[] sArr26 = new short[ec[7]];
        sArr26[ec[1]] = ec[89];
        sArr26[ec[4]] = ec[90];
        sArr26[ec[6]] = ec[13];
        sArr[i25] = sArr26;
        int i26 = ec[31];
        short[] sArr27 = new short[ec[7]];
        sArr27[ec[1]] = ec[50];
        sArr27[ec[4]] = ec[91];
        sArr27[ec[6]] = ec[11];
        sArr[i26] = sArr27;
        int i27 = ec[41];
        short[] sArr28 = new short[ec[7]];
        sArr28[ec[1]] = ec[49];
        sArr28[ec[4]] = ec[91];
        sArr28[ec[6]] = ec[11];
        sArr[i27] = sArr28;
        int i28 = ec[42];
        short[] sArr29 = new short[ec[7]];
        sArr29[ec[1]] = ec[30];
        sArr29[ec[4]] = ec[92];
        sArr29[ec[6]] = ec[11];
        sArr[i28] = sArr29;
        int i29 = ec[43];
        short[] sArr30 = new short[ec[7]];
        sArr30[ec[1]] = ec[30];
        sArr30[ec[4]] = ec[78];
        sArr30[ec[6]] = ec[13];
        sArr[i29] = sArr30;
        d = sArr;
        int[][] iArr = new int[ec[7]][];
        int i30 = ec[1];
        int[] iArr2 = new int[ec[7]];
        iArr2[ec[1]] = ec[93];
        iArr2[ec[4]] = ec[94];
        iArr2[ec[6]] = ec[95];
        iArr[i30] = iArr2;
        int i31 = ec[4];
        int[] iArr3 = new int[ec[7]];
        iArr3[ec[1]] = ec[96];
        iArr3[ec[4]] = ec[97];
        iArr3[ec[6]] = ec[95];
        iArr[i31] = iArr3;
        int i32 = ec[6];
        int[] iArr4 = new int[ec[7]];
        iArr4[ec[1]] = ec[98];
        iArr4[ec[4]] = ec[99];
        iArr4[ec[6]] = ec[95];
        iArr[i32] = iArr4;
        q = iArr;
        ie = ec[100];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0071cq(int i, int i2, int i3, int i4, int i5, int i6, int i7, short s, C0004ad[] c0004adArr) {
        this.v = new cT(Y.b("-\u0013\b\u0002\u000b\u00117\u0001\fU8\u0002\u000b \u0014\t-\u001b\n"));
        this.s = new byte[(ec[0] ^ ie) ^ ie];
        this.t = new byte[(ec[0] ^ ie) ^ ie];
        this.cJ = (ec[1] ^ ie) ^ ie;
        this.bu = (ec[1] ^ ie) ^ ie;
        this.dm = (ec[1] ^ ie) ^ ie;
        this.dn = (ec[1] ^ ie) ^ ie;
        byte[] bArr = new byte[(ec[2] ^ ie) ^ ie];
        bArr[(ec[1] ^ ie) ^ ie] = ((ec[3] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[4] ^ ie) ^ ie] = ((ec[5] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[6] ^ ie) ^ ie] = ((ec[0] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[7] ^ ie) ^ ie] = ((ec[8] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[9] ^ ie) ^ ie] = ((ec[10] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[11] ^ ie) ^ ie] = ((ec[12] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[13] ^ ie) ^ ie] = ((ec[13] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[12] ^ ie) ^ ie] = ((ec[11] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[10] ^ ie) ^ ie] = ((ec[9] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[8] ^ ie) ^ ie] = ((ec[7] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[0] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[5] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[3] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[14] ^ ie) ^ ie] = ((ec[15] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[16] ^ ie) ^ ie] = ((ec[17] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[18] ^ ie) ^ ie] = ((ec[19] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[20] ^ ie) ^ ie] = ((ec[21] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[22] ^ ie) ^ ie] = ((ec[23] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[24] ^ ie) ^ ie] = ((ec[24] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[23] ^ ie) ^ ie] = ((ec[22] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[21] ^ ie) ^ ie] = ((ec[20] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[19] ^ ie) ^ ie] = ((ec[18] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[17] ^ ie) ^ ie] = ((ec[16] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[15] ^ ie) ^ ie] = ((ec[14] ^ ie) ^ ie) == true ? 1 : 0;
        byte[] bArr2 = new byte[(ec[2] ^ ie) ^ ie];
        bArr2[(ec[1] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[4] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[6] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[7] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[9] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[11] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[13] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[12] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[10] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[8] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[0] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[5] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[3] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[14] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[16] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[18] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[20] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[22] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[24] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[23] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[21] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[19] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[17] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[15] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
        byte[] bArr3 = new byte[(ec[2] ^ ie) ^ ie];
        bArr3[(ec[1] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[4] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[6] ^ ie) ^ ie] = ((ec[7] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[7] ^ ie) ^ ie] = ((ec[7] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[9] ^ ie) ^ ie] = ((ec[7] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[11] ^ ie) ^ ie] = ((ec[9] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[13] ^ ie) ^ ie] = ((ec[11] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[12] ^ ie) ^ ie] = ((ec[11] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[10] ^ ie) ^ ie] = ((ec[11] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[8] ^ ie) ^ ie] = ((ec[11] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[0] ^ ie) ^ ie] = ((ec[11] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[5] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[3] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[14] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[16] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[18] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[20] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[22] ^ ie) ^ ie] = ((ec[12] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[24] ^ ie) ^ ie] = ((ec[13] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[23] ^ ie) ^ ie] = ((ec[13] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[21] ^ ie) ^ ie] = ((ec[13] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[19] ^ ie) ^ ie] = ((ec[13] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[17] ^ ie) ^ ie] = ((ec[13] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[15] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
        this.dw = (ec[1] ^ ie) ^ ie;
        this.dY = (ec[1] ^ ie) ^ ie;
        this.dy = (ec[1] ^ ie) ^ ie;
        this.bu = i;
        this.dm = i2;
        this.cJ = i3;
        this.dO = i4;
        this.dP = i5;
        this.bC = i6;
        this.dL = i7;
        this.dS = i7 == ((ec[27] ^ ie) ^ ie) ? (ec[6] ^ ie) ^ ie : (ec[1] ^ ie) ^ ie;
        this.aT = bQ.a();
        this.L = s;
        boolean z = (ec[1] ^ ie) ^ ie;
        this.bB = z;
        this.bj = z;
        this.dq = (ec[9] ^ ie) ^ ie;
        if (c0004adArr != null) {
            this.f341a = new C0004ad[c0004adArr.length];
            for (int i8 = (ec[1] ^ ie) ^ ie; i8 < this.f341a.length; i8++) {
                this.f341a[i8] = c0004adArr[i8];
            }
        }
        cE();
        cv();
    }

    public void a(aA aAVar, int i) {
        this.a[(ec[1] ^ ie) ^ ie].a((this.dY / this.dq) % this.a[(ec[1] ^ ie) ^ ie].bB, this.dO, this.dP, this.dL, i, aAVar);
    }

    public void cf() {
        this.p = new C0072cr((ec[10] ^ ie) ^ ie);
        this.bV = C0007ag.e((ec[15] ^ ie) ^ ie, (ec[42] ^ ie) ^ ie);
        int iE = C0007ag.e((ec[4] ^ ie) ^ ie, (ec[7] ^ ie) ^ ie);
        this.dA = this.dP - ((ec[36] ^ ie) ^ ie);
        for (int i = (ec[1] ^ ie) ^ ie; i < iE; i++) {
            C0004ad c0004ad = new C0004ad();
            c0004ad.bH = this.dO + C0007ag.a((ec[1] ^ ie) ^ ie, (ec[21] ^ ie) ^ ie);
            c0004ad.bB = this.dP + C0007ag.f((ec[12] ^ ie) ^ ie);
            if (this.bu == ((ec[0] ^ ie) ^ ie)) {
                c0004ad.dn = C0007ag.e((ec[1] ^ ie) ^ ie, this.p.bB - ((ec[6] ^ ie) ^ ie));
            } else if (this.bu == ((ec[5] ^ ie) ^ ie)) {
                c0004ad.dn = C0007ag.e((ec[6] ^ ie) ^ ie, this.p.bB);
            } else {
                c0004ad.dn = C0007ag.e((ec[1] ^ ie) ^ ie, this.p.bB);
            }
            C0007ag.g((ec[6] ^ ie) ^ ie);
            c0004ad.cu = -C0007ag.e((ec[4] ^ ie) ^ ie, (ec[9] ^ ie) ^ ie);
            this.v.addElement(c0004ad);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void b(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        if (this.dY == ((ec[27] ^ ie) ^ ie)) {
            this.v.removeAllElements();
        }
        this.ed = new int[(ec[9] ^ ie) ^ ie];
        if (i3 <= i2) {
            i3 = i2 + ((ec[4] ^ ie) ^ ie);
        }
        for (int i7 = (ec[1] ^ ie) ^ ie; i7 < ((ec[9] ^ ie) ^ ie); i7++) {
            if (C0007ag.g((ec[6] ^ ie) ^ ie) == 0) {
                this.ed[i7] = q[this.dw][C0007ag.g((ec[7] ^ ie) ^ ie)];
            } else {
                this.ed[i7] = q[this.dw][(ec[6] ^ ie) ^ ie];
            }
        }
        for (int i8 = (ec[1] ^ ie) ^ ie; i8 < ((ec[9] ^ ie) ^ ie); i8++) {
            C0035bh c0035bh = new C0035bh();
            int i9 = ((ec[11] ^ ie) ^ ie) + (i8 * ((ec[58] ^ ie) ^ ie));
            int i10 = (((ec[58] ^ ie) ^ ie) + (i8 * ((ec[58] ^ ie) ^ ie))) - ((ec[11] ^ ie) ^ ie);
            int i11 = i10;
            if (i10 <= i9) {
                i11 = i9 + ((ec[4] ^ ie) ^ ie);
            }
            int iE = C0007ag.e(i2, i3);
            int iE2 = C0007ag.e(i, i + ((ec[7] ^ ie) ^ ie));
            int iE3 = C0007ag.e(i9, i11);
            int iE4 = C0007ag.e((ec[14] ^ ie) ^ ie, (ec[15] ^ ie) ^ ie);
            if (C0007ag.g((ec[9] ^ ie) ^ ie) == 0) {
                i5 = ec[4] ^ ie;
                i6 = ie;
            } else {
                i5 = ec[1] ^ ie;
                i6 = ie;
            }
            boolean z = i5 ^ i6;
            int iH = C0007ag.h(iE3 % ((ec[34] ^ ie) ^ ie));
            c0035bh.a(this.bi - (C0007ag.e(iH) * (iE + iE4)), this.dU - (C0007ag.i(iH) * (iE + iE4)), this.bi - (C0007ag.e(iH) * iE4), this.dU - (C0007ag.i(iH) * iE4), C0007ag.e(iH) * iE2, C0007ag.i(iH) * iE2, z);
            this.v.addElement(c0035bh);
            C0035bh c0035bh2 = new C0035bh();
            int iH2 = C0007ag.h(((iH + ((ec[38] ^ ie) ^ ie)) + C0007ag.a((ec[6] ^ ie) ^ ie, (ec[11] ^ ie) ^ ie)) % ((ec[34] ^ ie) ^ ie));
            c0035bh2.a(this.bi - (C0007ag.e(iH2) * (iE + iE4)), this.dU - (C0007ag.i(iH2) * (iE + iE4)), this.bi - (C0007ag.e(iH2) * iE4), this.dU - (C0007ag.i(iH2) * iE4), C0007ag.e(iH2) * iE2, C0007ag.i(iH2) * iE2, z);
            this.v.addElement(c0035bh2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0071cq(int i, int i2, int i3, C0059ce c0059ce, C0004ad c0004ad, int i4, short s, short s2) {
        this.v = new cT(Y.b("-\u0013\b\u0002\u000b\u00117\u0001\fU8\u0002\u000b \u0014\t-\u001b\n"));
        this.s = new byte[(ec[0] ^ ie) ^ ie];
        this.t = new byte[(ec[0] ^ ie) ^ ie];
        this.cJ = (ec[1] ^ ie) ^ ie;
        this.bu = (ec[1] ^ ie) ^ ie;
        this.dm = (ec[1] ^ ie) ^ ie;
        this.dn = (ec[1] ^ ie) ^ ie;
        byte[] bArr = new byte[(ec[2] ^ ie) ^ ie];
        bArr[(ec[1] ^ ie) ^ ie] = ((ec[3] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[4] ^ ie) ^ ie] = ((ec[5] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[6] ^ ie) ^ ie] = ((ec[0] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[7] ^ ie) ^ ie] = ((ec[8] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[9] ^ ie) ^ ie] = ((ec[10] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[11] ^ ie) ^ ie] = ((ec[12] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[13] ^ ie) ^ ie] = ((ec[13] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[12] ^ ie) ^ ie] = ((ec[11] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[10] ^ ie) ^ ie] = ((ec[9] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[8] ^ ie) ^ ie] = ((ec[7] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[0] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[5] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[3] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[14] ^ ie) ^ ie] = ((ec[15] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[16] ^ ie) ^ ie] = ((ec[17] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[18] ^ ie) ^ ie] = ((ec[19] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[20] ^ ie) ^ ie] = ((ec[21] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[22] ^ ie) ^ ie] = ((ec[23] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[24] ^ ie) ^ ie] = ((ec[24] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[23] ^ ie) ^ ie] = ((ec[22] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[21] ^ ie) ^ ie] = ((ec[20] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[19] ^ ie) ^ ie] = ((ec[18] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[17] ^ ie) ^ ie] = ((ec[16] ^ ie) ^ ie) == true ? 1 : 0;
        bArr[(ec[15] ^ ie) ^ ie] = ((ec[14] ^ ie) ^ ie) == true ? 1 : 0;
        byte[] bArr2 = new byte[(ec[2] ^ ie) ^ ie];
        bArr2[(ec[1] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[4] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[6] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[7] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[9] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[11] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[13] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[12] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[10] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[8] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[0] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[5] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[3] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[14] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[16] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[18] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[20] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[22] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[24] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[23] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[21] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[19] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[17] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
        bArr2[(ec[15] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
        byte[] bArr3 = new byte[(ec[2] ^ ie) ^ ie];
        bArr3[(ec[1] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[4] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[6] ^ ie) ^ ie] = ((ec[7] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[7] ^ ie) ^ ie] = ((ec[7] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[9] ^ ie) ^ ie] = ((ec[7] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[11] ^ ie) ^ ie] = ((ec[9] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[13] ^ ie) ^ ie] = ((ec[11] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[12] ^ ie) ^ ie] = ((ec[11] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[10] ^ ie) ^ ie] = ((ec[11] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[8] ^ ie) ^ ie] = ((ec[11] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[0] ^ ie) ^ ie] = ((ec[11] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[5] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[3] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[14] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[16] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[18] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[20] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[22] ^ ie) ^ ie] = ((ec[12] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[24] ^ ie) ^ ie] = ((ec[13] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[23] ^ ie) ^ ie] = ((ec[13] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[21] ^ ie) ^ ie] = ((ec[13] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[19] ^ ie) ^ ie] = ((ec[13] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[17] ^ ie) ^ ie] = ((ec[13] ^ ie) ^ ie) == true ? 1 : 0;
        bArr3[(ec[15] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
        this.dw = (ec[1] ^ ie) ^ ie;
        this.dY = (ec[1] ^ ie) ^ ie;
        this.dy = (ec[1] ^ ie) ^ ie;
        this.bu = i;
        this.dm = i2;
        this.cJ = i3;
        this.f340q = c0059ce;
        if (c0059ce.f((ec[25] ^ ie) ^ ie)) {
            if (this.bu == ((ec[19] ^ ie) ^ ie) || this.bu == ((ec[17] ^ ie) ^ ie) || this.bu == ((ec[15] ^ ie) ^ ie)) {
                this.f340q.gV += ((ec[0] ^ ie) ^ ie) * this.f340q.f275bU;
            } else if (this.bu == ((ec[24] ^ ie) ^ ie) || this.bu == ((ec[23] ^ ie) ^ ie) || this.bu == ((ec[21] ^ ie) ^ ie)) {
                this.f340q.gV += ((ec[26] ^ ie) ^ ie) * this.f340q.f275bU;
            } else {
                this.f340q.gV += ((ec[18] ^ ie) ^ ie) * this.f340q.f275bU;
            }
        }
        this.dO = this.f340q.gV;
        this.dP = this.f340q.gq;
        this.dL = this.f340q.f275bU;
        this.dS = this.dL == ((ec[27] ^ ie) ^ ie) ? (ec[6] ^ ie) ^ ie : (ec[1] ^ ie) ^ ie;
        this.b = c0004ad;
        this.bC = i4;
        this.aT = bQ.a();
        this.L = s;
        this.dn = s2;
        boolean z = (ec[1] ^ ie) ^ ie;
        this.bB = z;
        this.bj = z;
        this.dq = (ec[9] ^ ie) ^ ie;
        cE();
        cv();
    }

    public void bZ() {
        int iE = C0007ag.e((ec[7] ^ ie) ^ ie, (ec[11] ^ ie) ^ ie);
        this.bV = (ec[33] ^ ie) ^ ie;
        for (int i = (ec[1] ^ ie) ^ ie; i < iE; i++) {
            C0004ad c0004ad = new C0004ad();
            c0004ad.bH = this.dO + C0007ag.f((ec[9] ^ ie) ^ ie);
            c0004ad.bB = this.dP + C0007ag.f((ec[11] ^ ie) ^ ie);
            if (this.dm == 0) {
                c0004ad.dm = C0007ag.g((ec[0] ^ ie) ^ ie);
                int i2 = (ec[4] ^ ie) ^ ie;
                if (i % ((ec[6] ^ ie) ^ ie) == 0) {
                    i2 = (ec[27] ^ ie) ^ ie;
                }
                c0004ad.bH = this.dO + (C0007ag.g(d[(ec[11] ^ ie) ^ ie][(ec[1] ^ ie) ^ ie] / ((ec[6] ^ ie) ^ ie)) * i2);
                c0004ad.bB = this.dP - C0007ag.g(d[(ec[11] ^ ie) ^ ie][(ec[4] ^ ie) ^ ie] / ((ec[6] ^ ie) ^ ie));
                c0004ad.f144b = new C0072cr((ec[12] ^ ie) ^ ie);
            }
            this.v.addElement(c0004ad);
        }
    }

    public static Image a(int i) {
        if (i < 0) {
            return null;
        }
        Image imageB = null;
        try {
            imageB = bQ.b(new StringBuffer().append(Y.b("G\u0010A\u00027")).append(i).append(Y.b("F\u0005\u0000\u0000")).toString());
        } catch (Exception e) {
        }
        return imageB;
    }

    public void cE() {
        int i = (ec[1] ^ ie) ^ ie;
        int[] iArr = null;
        int[] iArr2 = null;
        switch (this.bu) {
            case 16:
                i = (ec[41] ^ ie) ^ ie;
                if (this.dm == 0) {
                    int[] iArr3 = new int[(ec[4] ^ ie) ^ ie];
                    iArr3[(ec[1] ^ ie) ^ ie] = (ec[12] ^ ie) ^ ie;
                    iArr = iArr3;
                    int[] iArr4 = new int[(ec[4] ^ ie) ^ ie];
                    iArr4[(ec[1] ^ ie) ^ ie] = (ec[43] ^ ie) ^ ie;
                    iArr2 = iArr4;
                }
                if (this.dm == ((ec[4] ^ ie) ^ ie)) {
                    int[] iArr5 = new int[(ec[4] ^ ie) ^ ie];
                    iArr5[(ec[1] ^ ie) ^ ie] = (ec[6] ^ ie) ^ ie;
                    iArr = iArr5;
                    int[] iArr6 = new int[(ec[4] ^ ie) ^ ie];
                    iArr6[(ec[1] ^ ie) ^ ie] = (ec[15] ^ ie) ^ ie;
                    iArr2 = iArr6;
                }
                break;
            case 17:
                i = (ec[31] ^ ie) ^ ie;
                int[] iArr7 = new int[(ec[4] ^ ie) ^ ie];
                iArr7[(ec[1] ^ ie) ^ ie] = (ec[6] ^ ie) ^ ie;
                iArr = iArr7;
                int[] iArr8 = new int[(ec[4] ^ ie) ^ ie];
                iArr8[(ec[1] ^ ie) ^ ie] = (ec[20] ^ ie) ^ ie;
                iArr2 = iArr8;
                break;
            case 18:
                i = (ec[2] ^ ie) ^ ie;
                iArr = new int[(ec[4] ^ ie) ^ ie];
                int[] iArr9 = new int[(ec[4] ^ ie) ^ ie];
                iArr9[(ec[1] ^ ie) ^ ie] = (ec[8] ^ ie) ^ ie;
                iArr2 = iArr9;
                break;
            case 19:
                i = (ec[31] ^ ie) ^ ie;
                iArr = new int[(ec[4] ^ ie) ^ ie];
                int[] iArr10 = new int[(ec[4] ^ ie) ^ ie];
                iArr10[(ec[1] ^ ie) ^ ie] = (ec[16] ^ ie) ^ ie;
                iArr2 = iArr10;
                break;
            case 20:
                i = (ec[41] ^ ie) ^ ie;
                iArr = new int[(ec[4] ^ ie) ^ ie];
                int[] iArr11 = new int[(ec[4] ^ ie) ^ ie];
                iArr11[(ec[1] ^ ie) ^ ie] = (ec[19] ^ ie) ^ ie;
                iArr2 = iArr11;
                break;
            case 21:
                i = (ec[2] ^ ie) ^ ie;
                int[] iArr12 = new int[(ec[4] ^ ie) ^ ie];
                iArr12[(ec[1] ^ ie) ^ ie] = (ec[4] ^ ie) ^ ie;
                iArr = iArr12;
                int[] iArr13 = new int[(ec[4] ^ ie) ^ ie];
                iArr13[(ec[1] ^ ie) ^ ie] = (ec[0] ^ ie) ^ ie;
                iArr2 = iArr13;
                break;
            case 22:
                i = (ec[31] ^ ie) ^ ie;
                int[] iArr14 = new int[(ec[4] ^ ie) ^ ie];
                iArr14[(ec[1] ^ ie) ^ ie] = (ec[4] ^ ie) ^ ie;
                iArr = iArr14;
                int[] iArr15 = new int[(ec[4] ^ ie) ^ ie];
                iArr15[(ec[1] ^ ie) ^ ie] = (ec[18] ^ ie) ^ ie;
                iArr2 = iArr15;
                break;
            case 23:
                i = (ec[41] ^ ie) ^ ie;
                int[] iArr16 = new int[(ec[4] ^ ie) ^ ie];
                iArr16[(ec[1] ^ ie) ^ ie] = (ec[4] ^ ie) ^ ie;
                iArr = iArr16;
                int[] iArr17 = new int[(ec[4] ^ ie) ^ ie];
                iArr17[(ec[1] ^ ie) ^ ie] = (ec[17] ^ ie) ^ ie;
                iArr2 = iArr17;
                break;
            case 24:
                i = (ec[2] ^ ie) ^ ie;
                int[] iArr18 = new int[(ec[7] ^ ie) ^ ie];
                iArr18[(ec[1] ^ ie) ^ ie] = (ec[6] ^ ie) ^ ie;
                iArr18[(ec[4] ^ ie) ^ ie] = (ec[7] ^ ie) ^ ie;
                iArr18[(ec[6] ^ ie) ^ ie] = (ec[9] ^ ie) ^ ie;
                iArr = iArr18;
                int[] iArr19 = new int[(ec[7] ^ ie) ^ ie];
                iArr19[(ec[1] ^ ie) ^ ie] = (ec[5] ^ ie) ^ ie;
                iArr19[(ec[4] ^ ie) ^ ie] = (ec[3] ^ ie) ^ ie;
                iArr19[(ec[6] ^ ie) ^ ie] = (ec[14] ^ ie) ^ ie;
                iArr2 = iArr19;
                break;
            case 25:
                i = (ec[31] ^ ie) ^ ie;
                int[] iArr20 = new int[(ec[9] ^ ie) ^ ie];
                iArr20[(ec[1] ^ ie) ^ ie] = (ec[7] ^ ie) ^ ie;
                iArr20[(ec[4] ^ ie) ^ ie] = (ec[9] ^ ie) ^ ie;
                iArr20[(ec[6] ^ ie) ^ ie] = (ec[11] ^ ie) ^ ie;
                iArr20[(ec[7] ^ ie) ^ ie] = (ec[13] ^ ie) ^ ie;
                iArr = iArr20;
                int[] iArr21 = new int[(ec[9] ^ ie) ^ ie];
                iArr21[(ec[1] ^ ie) ^ ie] = (ec[22] ^ ie) ^ ie;
                iArr21[(ec[4] ^ ie) ^ ie] = (ec[24] ^ ie) ^ ie;
                iArr21[(ec[6] ^ ie) ^ ie] = (ec[23] ^ ie) ^ ie;
                iArr21[(ec[7] ^ ie) ^ ie] = (ec[21] ^ ie) ^ ie;
                iArr2 = iArr21;
                break;
            case 26:
                i = (ec[41] ^ ie) ^ ie;
                int i2 = (ec[1] ^ ie) ^ ie;
                int i3 = (ec[1] ^ ie) ^ ie;
                if (this.dm == 0) {
                    i2 = (ec[9] ^ ie) ^ ie;
                    i3 = (ec[31] ^ ie) ^ ie;
                } else if (this.dm == ((ec[4] ^ ie) ^ ie)) {
                    i2 = (ec[11] ^ ie) ^ ie;
                    i3 = (ec[41] ^ ie) ^ ie;
                } else if (this.dm == ((ec[6] ^ ie) ^ ie)) {
                    i2 = (ec[13] ^ ie) ^ ie;
                    i3 = (ec[42] ^ ie) ^ ie;
                }
                int[] iArr22 = new int[(ec[6] ^ ie) ^ ie];
                iArr22[(ec[1] ^ ie) ^ ie] = i2;
                iArr22[(ec[4] ^ ie) ^ ie] = (ec[7] ^ ie) ^ ie;
                iArr = iArr22;
                int[] iArr23 = new int[(ec[6] ^ ie) ^ ie];
                iArr23[(ec[1] ^ ie) ^ ie] = i3;
                iArr23[(ec[4] ^ ie) ^ ie] = (ec[2] ^ ie) ^ ie;
                iArr2 = iArr23;
                break;
        }
        if (iArr == null || iArr2 == null) {
            return;
        }
        this.a = new C0072cr[iArr.length];
        for (int i4 = (ec[1] ^ ie) ^ ie; i4 < iArr.length; i4++) {
            C0072cr c0072crM119a = bQ.m119a(new StringBuffer().append(Y.b(";\u001e\u0007\u000b\u0004\u0016-")).append(i).append(Y.b("7")).append(this.cJ).append(Y.b("7")).append(iArr[i4]).toString());
            C0072cr c0072cr = c0072crM119a;
            if (c0072crM119a == null) {
                c0072cr = new C0072cr(iArr2[i4]);
            }
            if (c0072cr != null) {
                this.a[i4] = c0072cr;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void dj() {
        this.dO = this.f340q.gV + (((ec[21] ^ ie) ^ ie) * this.f340q.f275bU);
        this.f339do = this.L / ((ec[18] ^ ie) ^ ie);
        if (this.b == null) {
            this.bj = (ec[4] ^ ie) ^ ie;
            return;
        }
        for (int i = (ec[1] ^ ie) ^ ie; i < ((ec[18] ^ ie) ^ ie); i++) {
            C0004ad c0004ad = new C0004ad();
            c0004ad.f144b = this.a[(ec[1] ^ ie) ^ ie];
            c0004ad.a = this.a[(ec[6] ^ ie) ^ ie];
            c0004ad.bH = this.dO;
            c0004ad.bB = this.dP;
            if (this.b != null) {
                c0004ad.di = this.b.bH;
                c0004ad.cJ = this.b.bB;
                if (this.dn > 0) {
                    c0004ad.di += C0007ag.a((ec[1] ^ ie) ^ ie, this.dn);
                    c0004ad.cJ += C0007ag.a((ec[1] ^ ie) ^ ie, this.dn);
                }
            }
            this.df = C0007ag.e((ec[8] ^ ie) ^ ie, (ec[3] ^ ie) ^ ie);
            if (i == ((ec[16] ^ ie) ^ ie)) {
                c0004ad.f144b = this.a[(ec[4] ^ ie) ^ ie];
                c0004ad.a = this.a[(ec[7] ^ ie) ^ ie];
                c0004ad.di = this.b.bH;
                c0004ad.cJ = this.b.bB;
                this.df = (ec[8] ^ ie) ^ ie;
            }
            c0004ad.bd = (ec[1] ^ ie) ^ ie;
            c0004ad.be = (ec[1] ^ ie) ^ ie;
            c0004ad.aC = (ec[1] ^ ie) ^ ie;
            c0004ad.bF = this.df;
            int i2 = c0004ad.di - c0004ad.bH;
            int i3 = c0004ad.cJ - c0004ad.bB;
            c0004ad.dn = c0004ad.d(C0007ag.c(i2, i3));
            int iD = C0007ag.d(i2, i3) / c0004ad.bF;
            int i4 = iD;
            if (iD == 0) {
                i4 = (ec[4] ^ ie) ^ ie;
            }
            int i5 = i2 / i4;
            int i6 = i3 / i4;
            if (i5 == 0 && i2 < i4) {
                i5 = i2 < 0 ? (ec[27] ^ ie) ^ ie : (ec[4] ^ ie) ^ ie;
            }
            if (i6 == 0 && i3 < i4) {
                i6 = i3 < 0 ? (ec[27] ^ ie) ^ ie : (ec[4] ^ ie) ^ ie;
            }
            if (C0007ag.j(i5) > C0007ag.j(i2)) {
                i5 = i2;
            }
            if (C0007ag.j(i6) > C0007ag.j(i3)) {
                i6 = i3;
            }
            c0004ad.bD = i5;
            c0004ad.cu = i6;
            this.v.addElement(c0004ad);
        }
    }

    private static void hh() {
        ec = new int[101];
        ec[0] = (13 ^ 97) ^ (16 ^ 118);
        ec[1] = ((20 ^ 92) ^ (23 ^ 126)) & (((113 ^ 71) ^ (188 ^ 171)) ^ (-" ".length()));
        ec[2] = (((3 + 58) - 46) + 120) ^ (((21 + 63) - (-69)) + 6);
        ec[3] = (((38 + 137) - 141) + 157) ^ (((18 + 36) - (-42)) + 83);
        ec[4] = " ".length();
        ec[5] = (((80 + 121) - 165) + 100) ^ (((32 + 25) - (-29)) + 45);
        ec[6] = "  ".length();
        ec[7] = "   ".length();
        ec[8] = (45 ^ 5) ^ (148 ^ 181);
        ec[9] = 40 ^ 44;
        ec[10] = (140 ^ 162) ^ (11 ^ 45);
        ec[11] = (((104 + 141) - 199) + 123) ^ (((66 + 4) - (-9)) + 93);
        ec[12] = (13 ^ 121) ^ (115 ^ 0);
        ec[13] = (((114 + 18) - 102) + 161) ^ (((175 + 163) - 219) + 66);
        ec[14] = (49 ^ 35) ^ (78 ^ 81);
        ec[15] = (((54 + 48) - (-13)) + 55) ^ (((71 + 26) - (-6)) + 86);
        ec[16] = (((7 + 34) - 30) + 154) ^ (((162 + 106) - 143) + 46);
        ec[17] = (94 ^ 47) ^ (112 ^ 23);
        ec[18] = (194 ^ 172) ^ (124 ^ 29);
        ec[19] = (118 ^ 62) ^ (201 ^ 148);
        ec[20] = (((86 + 130) - 158) + 84) ^ (((106 + 54) - 100) + 98);
        ec[21] = (170 ^ 150) ^ (144 ^ 184);
        ec[22] = (154 ^ 164) ^ (135 ^ 168);
        ec[23] = 158 ^ 141;
        ec[24] = (((14 + 75) - 42) + 91) ^ (((116 + 80) - 69) + 25);
        ec[25] = (-((-16533) & 31383)) & (-16641) & 32755;
        ec[26] = -(10 ^ 5);
        ec[27] = -" ".length();
        ec[28] = 192 ^ 164;
        ec[29] = (-((-2562) & 18965)) & (-4097) & 21499;
        ec[30] = 78 ^ 124;
        ec[31] = 99 ^ 122;
        ec[32] = 88 ^ 71;
        ec[33] = 27 ^ 65;
        ec[34] = (-6663) & 7022;
        ec[35] = (-((-15257) & 32671)) & (-4193) & 24551;
        ec[36] = (((133 + 132) - 108) + 18) ^ (((29 + 102) - 64) + 68);
        ec[37] = (-((-17665) & 22013)) & (-16388) & 21759;
        ec[38] = (((7 ^ 117) + (((68 + 50) - (-43)) + 15)) - (((115 + 60) - 11) + 87)) + ((58 + 41) - 21) + 63;
        ec[39] = (-((-20718) & 31983)) & (-4305) & 15839;
        ec[40] = 155 ^ 168;
        ec[41] = 162 ^ 184;
        ec[42] = (2 ^ 85) ^ (108 ^ 32);
        ec[43] = 191 ^ 163;
        ec[44] = (135 ^ 195) ^ (79 ^ 22);
        ec[45] = (((155 + 141) - 256) + 122) ^ (((53 + 119) - 131) + 147);
        ec[46] = 28 ^ 60;
        ec[47] = 15 ^ 46;
        ec[48] = 122 ^ 88;
        ec[49] = 126 ^ 93;
        ec[50] = (((87 + 0) - 53) + 125) ^ (((44 + 58) - (-39)) + 46);
        ec[51] = 172 ^ 137;
        ec[52] = (((72 + 5) - (-67)) + 6) ^ (((28 + 51) - (-69)) + 28);
        ec[53] = 181 ^ 146;
        ec[54] = 29 ^ 52;
        ec[55] = 49 ^ 27;
        ec[56] = 145 ^ 186;
        ec[57] = (109 ^ 96) ^ (40 ^ 9);
        ec[58] = (203 ^ 148) ^ (201 ^ 187);
        ec[59] = (224 ^ 145) ^ (244 ^ 171);
        ec[60] = 127 ^ 80;
        ec[61] = (120 ^ 97) ^ (62 ^ 23);
        ec[62] = (((12 + 109) - 59) + 82) ^ (((144 + 16) - 20) + 21);
        ec[63] = 201 ^ 141;
        ec[64] = (-((-16727) & 23031)) & (-25111) & 31678;
        ec[65] = 119 ^ 15;
        ec[66] = (17 ^ 9) ^ (54 ^ 108);
        ec[67] = (-20993) & 21272;
        ec[68] = 255 ^ 144;
        ec[69] = (((63 + 104) - (-52)) + 5) ^ (((67 + 34) - 5) + 61);
        ec[70] = (-10945) & 11226;
        ec[71] = (39 ^ 29) ^ (10 ^ 108);
        ec[72] = (-((-22043) & 32667)) & (-21585) & 32733;
        ec[73] = (110 ^ 7) ^ (109 ^ 58);
        ec[74] = (-((-4868) & 8079)) & (-16385) & 19967;
        ec[75] = 192 ^ 144;
        ec[76] = (-2197) & 2548;
        ec[77] = 109 ^ 37;
        ec[78] = ((46 + 82) - 14) + 126;
        ec[79] = 107 ^ 42;
        ec[80] = (((253 ^ 136) + (62 ^ 1)) - (49 ^ 112)) + (174 ^ 131);
        ec[81] = (-27796) & 28095;
        ec[82] = (205 ^ 132) ^ (126 ^ 99);
        ec[83] = (((125 ^ 48) + (((56 + 69) - 13) + 32)) - (((17 + 120) - (-46)) + 34)) + ((89 + 145) - 145) + 75;
        ec[84] = (-11586) & 12125;
        ec[85] = (-10258) & 11157;
        ec[86] = ((24 + 32) - (-120)) + 10;
        ec[87] = (("   ".length() + (3 ^ 40)) - (-" ".length())) + (115 ^ 46);
        ec[88] = (-((-4645) & 32750)) & (-4101) & 32765;
        ec[89] = 244 ^ 180;
        ec[90] = (-((-8729) & 32409)) & (-7) & 24286;
        ec[91] = (((184 ^ 170) + (98 ^ 57)) - (141 ^ 168)) + ((89 + 21) - (-18)) + 0;
        ec[92] = ((138 + 77) - 194) + 229;
        ec[93] = (-648) & 16310951;
        ec[94] = (-20353) & 16318408;
        ec[95] = (-" ".length()) & (-1) & 16777215;
        ec[96] = (-25248) & 7070367;
        ec[97] = (-3) & 12643962;
        ec[98] = (-1025) & 2408447;
        ec[99] = (-((-8789) & 13141)) & (-1537) & 11993087;
        ec[100] = (-((-18469) & 24446)) & (-16423) & 574947327;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void cv() {
        try {
            int i = this.dP;
            int i2 = this.dO;
            try {
                C0007ag.g((ec[7] ^ ie) ^ ie);
            } catch (Exception e) {
                C0007ag.j(new StringBuffer().append(Y.b("-'<G\u001b\u0000\u0006<\u0007\u0000\u0000\u0003;\u000e\u001b\u0003\u0004*+),_R")).append(e.toString()).toString());
            }
            switch (this.bu) {
                case 0:
                case 1:
                case 2:
                    switch (this.bu) {
                        case 0:
                            this.p = new C0072cr((ec[9] ^ ie) ^ ie);
                            break;
                        case 1:
                            this.p = new C0072cr((ec[11] ^ ie) ^ ie);
                            break;
                        case 2:
                            this.p = new C0072cr((ec[13] ^ ie) ^ ie);
                            break;
                    }
                    this.bV = (ec[28] ^ ie) ^ ie;
                    this.dj = (C0073cs.dj / ((ec[7] ^ ie) ^ ie)) + ((ec[0] ^ ie) ^ ie);
                    this.bg = (ec[0] ^ ie) ^ ie;
                    this.dU = (ec[1] ^ ie) ^ ie;
                    this.bB = (ec[1] ^ ie) ^ ie;
                    break;
                case 3:
                    bZ();
                    break;
                case 9:
                    this.dw = this.dm;
                    this.bi = this.dO * ((ec[29] ^ ie) ^ ie);
                    this.dU = this.dP * ((ec[29] ^ ie) ^ ie);
                    this.bV = C0007ag.e((ec[9] ^ ie) ^ ie, (ec[13] ^ ie) ^ ie);
                    this.df = (ec[11] ^ ie) ^ ie;
                    this.du = (ec[0] ^ ie) ^ ie;
                    this.id = (ec[21] ^ ie) ^ ie;
                    b(this.df, this.du, this.id, (ec[1] ^ ie) ^ ie);
                    break;
                case 10:
                case 11:
                    cf();
                    break;
                case 16:
                case 17:
                    if (this.bu == ((ec[22] ^ ie) ^ ie)) {
                        this.dO += this.dL == 0 ? (ec[1] ^ ie) ^ ie : -this.a[(ec[1] ^ ie) ^ ie].bC;
                        this.dP -= this.a[(ec[1] ^ ie) ^ ie].bH / ((ec[6] ^ ie) ^ ie);
                    }
                    break;
                case 18:
                case 19:
                case 20:
                    this.s = null;
                    this.dq = (ec[7] ^ ie) ^ ie;
                    if (this.bu == ((ec[24] ^ ie) ^ ie)) {
                        if (this.dm != 0) {
                            byte[] bArr = new byte[(ec[3] ^ ie) ^ ie];
                            bArr[(ec[1] ^ ie) ^ ie] = ((ec[7] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr[(ec[4] ^ ie) ^ ie] = ((ec[7] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr[(ec[6] ^ ie) ^ ie] = ((ec[7] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr[(ec[7] ^ ie) ^ ie] = ((ec[9] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr[(ec[9] ^ ie) ^ ie] = ((ec[9] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr[(ec[11] ^ ie) ^ ie] = ((ec[9] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr[(ec[13] ^ ie) ^ ie] = ((ec[11] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr[(ec[12] ^ ie) ^ ie] = ((ec[11] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr[(ec[10] ^ ie) ^ ie] = ((ec[11] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr[(ec[8] ^ ie) ^ ie] = ((ec[13] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr[(ec[0] ^ ie) ^ ie] = ((ec[13] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr[(ec[5] ^ ie) ^ ie] = ((ec[13] ^ ie) ^ ie) == true ? 1 : 0;
                            this.s = bArr;
                        } else {
                            byte[] bArr2 = new byte[(ec[8] ^ ie) ^ ie];
                            bArr2[(ec[1] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr2[(ec[4] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr2[(ec[6] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr2[(ec[7] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr2[(ec[9] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr2[(ec[11] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr2[(ec[13] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr2[(ec[12] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr2[(ec[10] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
                            this.s = bArr2;
                        }
                    }
                    break;
                case 21:
                case 22:
                case 23:
                    if (this.f340q != null) {
                        if (this.bu == ((ec[19] ^ ie) ^ ie)) {
                            this.dO = this.f340q.gV - (((ec[7] ^ ie) ^ ie) * this.f340q.f275bU);
                            this.dP = this.f340q.gq;
                        } else if (this.bu == ((ec[17] ^ ie) ^ ie)) {
                            this.dO = this.f340q.gV + (((ec[21] ^ ie) ^ ie) * this.f340q.f275bU);
                            this.dP = this.f340q.gq - ((ec[9] ^ ie) ^ ie);
                        } else if (this.bu != ((ec[15] ^ ie) ^ ie)) {
                            this.dO = this.f340q.gV;
                            this.dP = this.f340q.gq;
                        } else {
                            this.dO = this.f340q.gV;
                            this.dP = this.f340q.gq - ((ec[30] ^ ie) ^ ie);
                        }
                    }
                    break;
                case 24:
                    this.dJ = this.a[(ec[1] ^ ie) ^ ie].bC;
                    this.dM = this.a[(ec[1] ^ ie) ^ ie].bH;
                    this.df = C0007ag.j(this.dO - this.b.bH);
                    byte[] bArr3 = new byte[(ec[13] ^ ie) ^ ie];
                    bArr3[(ec[1] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                    bArr3[(ec[4] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                    bArr3[(ec[6] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                    bArr3[(ec[7] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
                    bArr3[(ec[9] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
                    bArr3[(ec[11] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
                    this.s = bArr3;
                    this.bB = (ec[1] ^ ie) ^ ie;
                    break;
                case 25:
                    dj();
                    break;
                case 26:
                    byte[] bArr4 = new byte[(ec[8] ^ ie) ^ ie];
                    bArr4[(ec[1] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                    bArr4[(ec[4] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                    bArr4[(ec[6] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                    bArr4[(ec[7] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
                    bArr4[(ec[9] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
                    bArr4[(ec[11] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
                    bArr4[(ec[13] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
                    bArr4[(ec[12] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
                    bArr4[(ec[10] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
                    this.s = bArr4;
                    this.bB = (ec[1] ^ ie) ^ ie;
                    this.f339do = (ec[0] ^ ie) ^ ie;
                    this.bi = this.dO;
                    this.dU = this.dP + ((ec[3] ^ ie) ^ ie);
                    this.dF = (ec[31] ^ ie) ^ ie;
                    this.dj = (ec[23] ^ ie) ^ ie;
                    if (this.dm == ((ec[4] ^ ie) ^ ie)) {
                        this.dj = (ec[19] ^ ie) ^ ie;
                    } else if (this.dm == ((ec[6] ^ ie) ^ ie)) {
                        this.dj = (ec[32] ^ ie) ^ ie;
                    }
                    this.dM = (this.a[(ec[4] ^ ie) ^ ie].bH + ((ec[30] ^ ie) ^ ie)) - this.dj;
                    this.bg = (ec[4] ^ ie) ^ ie;
                    this.cl = (ec[4] ^ ie) ^ ie;
                    this.dP = this.dU - this.dM;
                    this.dX = (ec[33] ^ ie) ^ ie;
                    this.df = (ec[4] ^ ie) ^ ie;
                    int i3 = (ec[31] ^ ie) ^ ie;
                    this.cn = i3;
                    this.bQ = i3;
                    this.dt = (ec[4] ^ ie) ^ ie;
                    if (this.f341a != null && this.f341a.length > 0) {
                        this.dt = this.f341a.length;
                    }
                    this.dr = ((ec[34] ^ ie) ^ ie) / this.dt;
                    this.ee = new int[this.dt];
                    this.br = new int[this.dt];
                    this.ef = new int[this.dt];
                    this.eb = new int[this.dt];
                    C0075cu.a((ec[20] ^ ie) ^ ie, (ec[1] ^ ie) ^ ie, this.cJ, this.bi, this.dU, (ec[4] ^ ie) ^ ie, (ec[1] ^ ie) ^ ie, ((ec[27] ^ ie) ^ ie) == true ? (short) 1 : (short) 0, (C0004ad[]) null);
                    break;
            }
        } catch (Exception e2) {
            C0007ag.j(new StringBuffer().append(Y.b("-'<G\u000b\u0017\u0017\u000e\u001c\u00101\"\u000e\u0003\u0017\f\u001cON")).append(e2.toString()).toString());
            this.bj = (ec[4] ^ ie) ^ ie;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ag(aA aAVar) {
        try {
            if (this.bj || this.dY < 0) {
                return;
            }
            switch (this.bu) {
                case 0:
                case 1:
                case 2:
                    if (this.p != null) {
                        this.p.a((this.dY / ((ec[11] ^ ie) ^ ie)) % this.p.bB, this.dO, this.dP, (ec[1] ^ ie) ^ ie, (ec[47] ^ ie) ^ ie, aAVar);
                    }
                    break;
                case 3:
                    for (int i = (ec[1] ^ ie) ^ ie; i < this.v.size(); i++) {
                        C0004ad c0004ad = (C0004ad) this.v.elementAt(i);
                        if (c0004ad.bu - c0004ad.dm >= 0 && c0004ad.f144b != null) {
                            c0004ad.f144b.a(((c0004ad.bu - c0004ad.dm) / ((ec[7] ^ ie) ^ ie)) % c0004ad.f144b.bB, c0004ad.bH, c0004ad.bB, (ec[1] ^ ie) ^ ie, (ec[7] ^ ie) ^ ie, aAVar);
                        }
                    }
                    break;
                case 9:
                    for (int i2 = (ec[1] ^ ie) ^ ie; i2 < this.v.size(); i2++) {
                        C0035bh c0035bh = (C0035bh) this.v.elementAt(i2);
                        if (c0035bh != null) {
                            int i3 = (ec[1] ^ ie) ^ ie;
                            if (i2 / ((ec[6] ^ ie) ^ ie) < this.ed.length) {
                                i3 = this.ed[i2 / ((ec[6] ^ ie) ^ ie)];
                            }
                            aAVar.U(i3);
                            aAVar.d(c0035bh.bC / ((ec[29] ^ ie) ^ ie), c0035bh.bH / ((ec[29] ^ ie) ^ ie), c0035bh.bB / ((ec[29] ^ ie) ^ ie), c0035bh.bF / ((ec[29] ^ ie) ^ ie));
                            if (c0035bh.bh) {
                                aAVar.d((c0035bh.bC / ((ec[29] ^ ie) ^ ie)) + ((ec[4] ^ ie) ^ ie), c0035bh.bH / ((ec[29] ^ ie) ^ ie), (c0035bh.bB / ((ec[29] ^ ie) ^ ie)) + ((ec[4] ^ ie) ^ ie), c0035bh.bF / ((ec[29] ^ ie) ^ ie));
                            }
                        }
                    }
                    break;
                case 10:
                case 11:
                    for (int i4 = (ec[1] ^ ie) ^ ie; i4 < this.v.size(); i4++) {
                        C0004ad c0004ad2 = (C0004ad) this.v.elementAt(i4);
                        if (this.p != null) {
                            this.p.a(c0004ad2.dn, c0004ad2.bH, c0004ad2.bB, (ec[1] ^ ie) ^ ie, (ec[7] ^ ie) ^ ie, aAVar);
                        }
                    }
                    break;
                case 16:
                    if (this.dm == 0) {
                        a(aAVar, (ec[47] ^ ie) ^ ie);
                    } else {
                        a(aAVar, (ec[7] ^ ie) ^ ie);
                    }
                    break;
                case 17:
                    a(aAVar, (ec[1] ^ ie) ^ ie);
                    break;
                case 18:
                case 19:
                case 20:
                    int i5 = (ec[4] ^ ie) ^ ie;
                    if (this.a[(ec[1] ^ ie) ^ ie] != null) {
                        if (this.s != null) {
                            this.a[(ec[1] ^ ie) ^ ie].a(this.s[this.dY % this.s.length], this.dO, this.dP, this.dS, (ec[47] ^ ie) ^ ie, aAVar);
                        } else {
                            this.a[(ec[1] ^ ie) ^ ie].a((this.dY / this.dq) % this.a[(ec[1] ^ ie) ^ ie].bB, this.dO, this.dP, this.dS, (ec[47] ^ ie) ^ ie, aAVar);
                        }
                    }
                    break;
                case 21:
                case 22:
                case 23:
                    int i6 = (ec[4] ^ ie) ^ ie;
                    if (this.a[(ec[1] ^ ie) ^ ie] != null) {
                        this.a[(ec[1] ^ ie) ^ ie].a((this.dY / this.dq) % this.a[(ec[1] ^ ie) ^ ie].bB, this.dO, this.dP, this.dS, (ec[7] ^ ie) ^ ie, aAVar);
                    }
                    break;
                case 24:
                    if (this.a != null) {
                        aAVar.e(this.dO, this.dP - (this.dM / ((ec[6] ^ ie) ^ ie)), this.dJ, this.dM);
                        C0072cr c0072cr = this.a[(ec[1] ^ ie) ^ ie];
                        C0072cr c0072cr2 = this.a[(ec[4] ^ ie) ^ ie];
                        C0072cr c0072cr3 = this.a[(ec[6] ^ ie) ^ ie];
                        byte b = this.s[this.dY];
                        int i7 = this.df;
                        int i8 = this.dP;
                        int i9 = this.dO;
                        int i10 = i7;
                        int i11 = (ec[1] ^ ie) ^ ie;
                        if (c0072cr != null && c0072cr3 != null) {
                            i11 = (ec[4] ^ ie) ^ ie;
                            i10 = i7 - (c0072cr.bC + c0072cr3.bC);
                        }
                        if (i10 > 0) {
                            int i12 = i10 / c0072cr2.bC;
                            if (i10 % c0072cr2.bC > 0) {
                                i12++;
                            }
                            if (this.dL == ((ec[27] ^ ie) ^ ie)) {
                                for (int i13 = (ec[1] ^ ie) ^ ie; i13 < i12; i13++) {
                                    c0072cr2.a(b, i13 == i12 - ((ec[4] ^ ie) ^ ie) ? i11 != 0 ? i9 + c0072cr3.bC : (i9 + i7) - c0072cr2.bC : i11 != 0 ? i9 + c0072cr3.bC + c0072cr2.bC + (i13 * c0072cr2.bC) : i9 + (i13 * c0072cr2.bC), i8 - (c0072cr2.bH / ((ec[6] ^ ie) ^ ie)), (ec[6] ^ ie) ^ ie, (ec[1] ^ ie) ^ ie, aAVar);
                                }
                            } else {
                                for (int i14 = (ec[1] ^ ie) ^ ie; i14 < i12; i14++) {
                                    c0072cr2.a(b, i14 == i12 - ((ec[4] ^ ie) ^ ie) ? i11 != 0 ? (i9 + i7) - (c0072cr2.bC + c0072cr3.bC) : (i9 + i7) - c0072cr2.bC : i11 != 0 ? i9 + (i14 * c0072cr2.bC) + c0072cr.bC : i9 + (i14 * c0072cr2.bC), i8 - (c0072cr2.bH / ((ec[6] ^ ie) ^ ie)), (ec[1] ^ ie) ^ ie, (ec[1] ^ ie) ^ ie, aAVar);
                                }
                            }
                        }
                        if (this.dL == ((ec[27] ^ ie) ^ ie)) {
                            if (c0072cr != null) {
                                c0072cr.a(b, (i9 + i7) - c0072cr.bC, i8 - (c0072cr.bH / ((ec[6] ^ ie) ^ ie)), (ec[6] ^ ie) ^ ie, (ec[1] ^ ie) ^ ie, aAVar);
                            }
                            if (c0072cr3 != null) {
                                c0072cr3.a(b, i9, i8 - (c0072cr3.bH / ((ec[6] ^ ie) ^ ie)), (ec[6] ^ ie) ^ ie, (ec[1] ^ ie) ^ ie, aAVar);
                            }
                        } else {
                            if (c0072cr != null) {
                                c0072cr.a(b, i9, i8 - (c0072cr.bH / ((ec[6] ^ ie) ^ ie)), (ec[1] ^ ie) ^ ie, (ec[1] ^ ie) ^ ie, aAVar);
                            }
                            if (c0072cr3 != null) {
                                c0072cr3.a(b, ((i9 + i7) - c0072cr3.bC) - ((ec[4] ^ ie) ^ ie), i8 - (c0072cr3.bH / ((ec[6] ^ ie) ^ ie)), (ec[1] ^ ie) ^ ie, (ec[1] ^ ie) ^ ie, aAVar);
                            }
                        }
                        C0073cs.A(aAVar);
                        if (this.dL == ((ec[27] ^ ie) ^ ie) && this.a[(ec[1] ^ ie) ^ ie] != null) {
                            this.a[(ec[1] ^ ie) ^ ie].a(this.s[this.dY], (this.dO + this.dJ) - this.a[(ec[1] ^ ie) ^ ie].bC, (this.dP - (this.a[(ec[1] ^ ie) ^ ie].bH / ((ec[6] ^ ie) ^ ie))) - ((ec[4] ^ ie) ^ ie), (ec[6] ^ ie) ^ ie, (ec[1] ^ ie) ^ ie, aAVar);
                            break;
                        }
                    }
                    break;
                case 25:
                    for (int i15 = (ec[1] ^ ie) ^ ie; i15 < this.v.size(); i15++) {
                        C0004ad c0004ad3 = (C0004ad) this.v.elementAt(i15);
                        if (c0004ad3.bd && !c0004ad3.aC) {
                            if (!c0004ad3.be) {
                                c0004ad3.a(aAVar, c0004ad3.f144b, (ec[7] ^ ie) ^ ie, (ec[1] ^ ie) ^ ie);
                            }
                            if (c0004ad3.be) {
                                c0004ad3.a.a((c0004ad3.bu / this.dq) % c0004ad3.a.bB, c0004ad3.bH, c0004ad3.bB, this.dS, (ec[7] ^ ie) ^ ie, aAVar);
                            }
                        }
                    }
                    break;
                case 26:
                    if (this.a != null) {
                        if (this.s != null) {
                            this.a[(ec[1] ^ ie) ^ ie].a(this.s[this.dI], this.bi, this.dU, (ec[1] ^ ie) ^ ie, (ec[47] ^ ie) ^ ie, aAVar);
                        }
                        if (this.dy == ((ec[4] ^ ie) ^ ie) || this.dy == ((ec[6] ^ ie) ^ ie)) {
                            int i16 = (ec[47] ^ ie) ^ ie;
                            int i17 = this.dF;
                            if (this.t[this.dN] == 0 || this.t[this.dN] == ((ec[4] ^ ie) ^ ie)) {
                                i16 = (ec[7] ^ ie) ^ ie;
                                i17 = (ec[1] ^ ie) ^ ie;
                            }
                            this.a[(ec[4] ^ ie) ^ ie].a(this.t[this.dN], this.dO, this.dP + i17 + this.bg, (ec[1] ^ ie) ^ ie, i16, aAVar);
                        }
                    }
                    break;
            }
        } catch (Exception e) {
            C0007ag.j(e.toString());
            this.bj = (ec[4] ^ ie) ^ ie;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void hi() {
        try {
            this.dY += (ec[4] ^ ie) ^ ie;
            switch (this.bu) {
                case 0:
                case 1:
                case 2:
                    this.dO = C0073cs.df;
                    this.dP = this.dU;
                    if (this.dY > this.bV) {
                        this.bj = (ec[4] ^ ie) ^ ie;
                    }
                    this.bg += (ec[4] ^ ie) ^ ie;
                    if (this.bg > ((ec[18] ^ ie) ^ ie)) {
                        this.bg = (ec[18] ^ ie) ^ ie;
                    }
                    if (this.dU + this.bg >= this.dj) {
                        this.dU = this.dj;
                        if (!this.bB) {
                            this.bB = (ec[4] ^ ie) ^ ie;
                            if (this.dm != ((ec[27] ^ ie) ^ ie)) {
                                C0075cu.a(this.dm, (ec[1] ^ ie) ^ ie, (ec[1] ^ ie) ^ ie, this.dO, this.dP, this.bC, (ec[1] ^ ie) ^ ie, ((ec[27] ^ ie) ^ ie) == true ? (short) 1 : (short) 0, (C0004ad[]) null);
                            }
                        }
                    } else {
                        this.dU += this.bg;
                    }
                    break;
                case 3:
                    for (int i = (ec[1] ^ ie) ^ ie; i < this.v.size(); i++) {
                        C0004ad c0004ad = (C0004ad) this.v.elementAt(i);
                        c0004ad.dm();
                        if (c0004ad.bu - c0004ad.dm > (c0004ad.f144b.bB * ((ec[7] ^ ie) ^ ie)) - ((ec[4] ^ ie) ^ ie)) {
                            c0004ad.bu = (ec[1] ^ ie) ^ ie;
                            if (this.dm == 0) {
                                c0004ad.dm = C0007ag.g((ec[0] ^ ie) ^ ie);
                                int i2 = (ec[4] ^ ie) ^ ie;
                                if (i % ((ec[6] ^ ie) ^ ie) == 0) {
                                    i2 = (ec[27] ^ ie) ^ ie;
                                }
                                c0004ad.bH = this.dO + (C0007ag.g(d[(ec[11] ^ ie) ^ ie][(ec[1] ^ ie) ^ ie] / ((ec[6] ^ ie) ^ ie)) * i2);
                                c0004ad.bB = this.dP - C0007ag.g(d[(ec[11] ^ ie) ^ ie][(ec[4] ^ ie) ^ ie] / ((ec[6] ^ ie) ^ ie));
                            }
                        }
                    }
                    if (this.dY >= this.bV) {
                        this.bj = (ec[4] ^ ie) ^ ie;
                    }
                    break;
                case 9:
                    int i3 = (ec[1] ^ ie) ^ ie;
                    while (i3 < this.v.size()) {
                        C0035bh c0035bh = (C0035bh) this.v.elementAt(i3);
                        c0035bh.bC += c0035bh.bD;
                        c0035bh.bB += c0035bh.bD;
                        c0035bh.bH += c0035bh.cu;
                        c0035bh.bF += c0035bh.cu;
                        c0035bh.di += (ec[4] ^ ie) ^ ie;
                        if (this.dY >= this.bV) {
                            this.v.removeElement(c0035bh);
                            i3--;
                        }
                        i3++;
                    }
                    if (this.dY >= this.bV) {
                        if (C0073cs.ab - this.aT >= this.L) {
                            this.v.removeAllElements();
                            this.bj = (ec[4] ^ ie) ^ ie;
                        } else {
                            this.bV = C0007ag.e((ec[9] ^ ie) ^ ie, (ec[13] ^ ie) ^ ie);
                            this.dY = (ec[1] ^ ie) ^ ie;
                            b(this.df, this.du, this.id, (ec[1] ^ ie) ^ ie);
                        }
                    }
                    break;
                case 10:
                case 11:
                    int i4 = (ec[1] ^ ie) ^ ie;
                    while (i4 < this.v.size()) {
                        C0004ad c0004ad2 = (C0004ad) this.v.elementAt(i4);
                        c0004ad2.dm();
                        if (c0004ad2.bB < this.dA) {
                            this.v.removeElementAt(i4);
                            i4--;
                        }
                        i4++;
                    }
                    if (this.dY >= this.bV) {
                        this.bj = (ec[4] ^ ie) ^ ie;
                    }
                    break;
                case 16:
                case 17:
                    if (this.L > 0) {
                        if (C0073cs.ab - this.aT >= this.L) {
                            this.bj = (ec[4] ^ ie) ^ ie;
                        }
                    } else if (this.dY >= this.a[(ec[1] ^ ie) ^ ie].bB * this.dq) {
                        this.bj = (ec[4] ^ ie) ^ ie;
                    }
                    break;
                case 18:
                case 19:
                case 20:
                    if (this.f340q != null) {
                        this.dO = this.f340q.gV;
                        this.dP = this.f340q.gq + ((ec[14] ^ ie) ^ ie);
                    }
                    if (this.L > 0) {
                        if (C0073cs.ab - this.aT >= this.L) {
                            this.bj = (ec[4] ^ ie) ^ ie;
                        }
                    } else if (this.s != null) {
                        if (this.dY > this.s.length) {
                            this.bj = (ec[4] ^ ie) ^ ie;
                        }
                    } else if (this.dY >= this.a[(ec[1] ^ ie) ^ ie].bB * this.dq) {
                        this.bj = (ec[4] ^ ie) ^ ie;
                    }
                    break;
                case 21:
                case 22:
                case 23:
                    if (this.f340q != null) {
                        if (this.bu == ((ec[19] ^ ie) ^ ie)) {
                            this.dO = this.f340q.gV - (((ec[7] ^ ie) ^ ie) * this.f340q.f275bU);
                            this.dP = this.f340q.gq;
                        } else if (this.bu == ((ec[17] ^ ie) ^ ie)) {
                            this.dO = this.f340q.gV + (((ec[21] ^ ie) ^ ie) * this.f340q.f275bU);
                            this.dP = this.f340q.gq - ((ec[9] ^ ie) ^ ie);
                        } else if (this.bu == ((ec[15] ^ ie) ^ ie)) {
                            this.dO = this.f340q.gV;
                            this.dP = this.f340q.gq - ((ec[30] ^ ie) ^ ie);
                        } else {
                            this.dO = this.f340q.gV;
                            this.dP = this.f340q.gq;
                        }
                    }
                    if (this.L > 0) {
                        if (C0073cs.ab - this.aT >= this.L) {
                            this.bj = (ec[4] ^ ie) ^ ie;
                        }
                    } else if (this.dY >= this.a[(ec[1] ^ ie) ^ ie].bB * this.dq) {
                        this.bj = (ec[4] ^ ie) ^ ie;
                    }
                    break;
                case 24:
                    this.dN += (ec[4] ^ ie) ^ ie;
                    this.dJ += (ec[21] ^ ie) ^ ie;
                    if (this.dJ > this.df) {
                        this.dJ = this.df;
                    }
                    this.dO = this.f340q.gV + ((ec[0] ^ ie) ^ ie);
                    this.dP = this.f340q.gq - ((ec[7] ^ ie) ^ ie);
                    if (this.dL == ((ec[27] ^ ie) ^ ie)) {
                        this.dO = (this.f340q.gV - this.dJ) - ((ec[0] ^ ie) ^ ie);
                    }
                    if (!this.bB && C0073cs.ab - this.aT >= this.L) {
                        this.dY = (ec[1] ^ ie) ^ ie;
                        byte[] bArr = new byte[(ec[13] ^ ie) ^ ie];
                        bArr[(ec[1] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
                        bArr[(ec[4] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
                        bArr[(ec[6] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
                        bArr[(ec[7] ^ ie) ^ ie] = ((ec[7] ^ ie) ^ ie) == true ? 1 : 0;
                        bArr[(ec[9] ^ ie) ^ ie] = ((ec[7] ^ ie) ^ ie) == true ? 1 : 0;
                        bArr[(ec[11] ^ ie) ^ ie] = ((ec[7] ^ ie) ^ ie) == true ? 1 : 0;
                        this.s = bArr;
                        this.bB = (ec[4] ^ ie) ^ ie;
                    }
                    if (this.dY > this.s.length - ((ec[4] ^ ie) ^ ie)) {
                        if (this.bB) {
                            this.bj = (ec[4] ^ ie) ^ ie;
                        } else {
                            this.dY = (ec[1] ^ ie) ^ ie;
                        }
                    }
                    break;
                case 25:
                    int i5 = (ec[1] ^ ie) ^ ie;
                    for (int i6 = (ec[1] ^ ie) ^ ie; i6 < this.v.size(); i6++) {
                        C0004ad c0004ad3 = (C0004ad) this.v.elementAt(i6);
                        if (!c0004ad3.bd && C0073cs.ab - this.aT >= i6 * this.f339do) {
                            c0004ad3.bd = (ec[4] ^ ie) ^ ie;
                            C0075cu.a((ec[22] ^ ie) ^ ie, (ec[1] ^ ie) ^ ie, this.cJ, this.f340q.gV, this.f340q.gq - ((ec[7] ^ ie) ^ ie), (ec[6] ^ ie) ^ ie, this.dS, ((ec[27] ^ ie) ^ ie) == true ? (short) 1 : (short) 0, (C0004ad[]) null);
                            this.v.size();
                        }
                        if (c0004ad3.bd && !c0004ad3.aC) {
                            c0004ad3.bu += (ec[4] ^ ie) ^ ie;
                            if (!c0004ad3.be) {
                                if (c0004ad3.bu < ((ec[0] ^ ie) ^ ie) && i6 == this.v.size() - ((ec[4] ^ ie) ^ ie) && this.f340q != null) {
                                    if (!C0023aw.a(this.f340q.gV - ((this.f340q.fl + ((ec[4] ^ ie) ^ ie)) * this.f340q.f275bU), this.f340q.gq, this.f340q.f275bU == ((ec[4] ^ ie) ^ ie) ? (ec[10] ^ ie) ^ ie : (ec[9] ^ ie) ^ ie)) {
                                        this.f340q.gV -= this.f340q.f275bU;
                                    }
                                }
                                int i7 = c0004ad3.cJ;
                                int i8 = c0004ad3.di;
                                int i9 = i8 - c0004ad3.bH;
                                int i10 = i7 - c0004ad3.bB;
                                if (i9 > ((ec[4] ^ ie) ^ ie)) {
                                    c0004ad3.dn = c0004ad3.d(C0007ag.c(i9, i10));
                                }
                                if (C0007ag.j(c0004ad3.bD) <= 0 || C0007ag.j(c0004ad3.bH - i8) < C0007ag.j(c0004ad3.bD)) {
                                    c0004ad3.bH = i8;
                                    c0004ad3.bD = (ec[1] ^ ie) ^ ie;
                                } else {
                                    c0004ad3.bH += c0004ad3.bD;
                                }
                                if (C0007ag.j(c0004ad3.cu) <= 0 || C0007ag.j(c0004ad3.bB - i7) < C0007ag.j(c0004ad3.cu)) {
                                    c0004ad3.bB = i7;
                                    c0004ad3.cu = (ec[1] ^ ie) ^ ie;
                                } else {
                                    c0004ad3.bB += c0004ad3.cu;
                                }
                                if (c0004ad3.bH == c0004ad3.di) {
                                    c0004ad3.be = (ec[4] ^ ie) ^ ie;
                                    c0004ad3.bu = (ec[1] ^ ie) ^ ie;
                                }
                            }
                            if (c0004ad3.be && c0004ad3.bu >= this.dq * c0004ad3.a.bB) {
                                c0004ad3.aC = (ec[4] ^ ie) ^ ie;
                            }
                        }
                        if (c0004ad3.aC) {
                            i5++;
                        }
                    }
                    if (i5 == this.v.size()) {
                        this.bj = (ec[4] ^ ie) ^ ie;
                    }
                    break;
                case 26:
                    if (this.dy == 0) {
                        this.dI += (ec[4] ^ ie) ^ ie;
                        if (this.dI > this.s.length - ((ec[4] ^ ie) ^ ie)) {
                            this.dI = this.s.length - ((ec[4] ^ ie) ^ ie);
                        }
                        if (this.dY == this.f339do + ((ec[9] ^ ie) ^ ie)) {
                            C0075cu.a((ec[20] ^ ie) ^ ie, (ec[4] ^ ie) ^ ie, this.cJ, this.dO, this.dP, (ec[7] ^ ie) ^ ie, (ec[1] ^ ie) ^ ie, ((ec[35] ^ ie) ^ ie) == true ? (short) 1 : (short) 0, (C0004ad[]) null);
                        }
                        if (this.dY > this.f339do + ((ec[9] ^ ie) ^ ie)) {
                            this.dX -= (ec[4] ^ ie) ^ ie;
                            if (this.dX < 0) {
                                this.dX = (ec[1] ^ ie) ^ ie;
                                this.dY = (ec[1] ^ ie) ^ ie;
                                this.dN = (ec[1] ^ ie) ^ ie;
                                byte[] bArr2 = new byte[(ec[17] ^ ie) ^ ie];
                                bArr2[(ec[1] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr2[(ec[4] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr2[(ec[6] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr2[(ec[7] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr2[(ec[9] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr2[(ec[11] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr2[(ec[13] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr2[(ec[12] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr2[(ec[10] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr2[(ec[8] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr2[(ec[0] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr2[(ec[5] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr2[(ec[3] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr2[(ec[14] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr2[(ec[16] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr2[(ec[18] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr2[(ec[20] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr2[(ec[22] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr2[(ec[24] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr2[(ec[23] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr2[(ec[21] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr2[(ec[19] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
                                this.t = bArr2;
                                int i11 = (ec[4] ^ ie) ^ ie;
                                if (this.f341a != null) {
                                    for (int i12 = (ec[1] ^ ie) ^ ie; i12 < this.f341a.length; i12++) {
                                        if (this.f341a[i12] != null) {
                                            if (this.f341a[i12].L == 0) {
                                                cO cOVarB = C0075cu.b(this.f341a[i12].bV);
                                                if (cOVarB != null) {
                                                    cOVarB.dV = (ec[4] ^ ie) ^ ie;
                                                }
                                            } else {
                                                C0059ce c0059ceM206c = C0059ce.m206c().hf == this.f341a[i12].bV ? C0059ce.m206c() : C0075cu.a(this.f341a[i12].bV);
                                                if (c0059ceM206c != null) {
                                                    c0059ceM206c.ck = (ec[4] ^ ie) ^ ie;
                                                }
                                            }
                                        }
                                    }
                                }
                                this.dy = (ec[4] ^ ie) ^ ie;
                            } else {
                                if (this.df < ((ec[36] ^ ie) ^ ie)) {
                                    this.df += (ec[6] ^ ie) ^ ie;
                                }
                                this.bQ = this.cn;
                                this.bQ -= this.df;
                                if (this.bQ >= ((ec[34] ^ ie) ^ ie)) {
                                    this.bQ -= (ec[34] ^ ie) ^ ie;
                                }
                                if (this.bQ < 0) {
                                    this.bQ += (ec[34] ^ ie) ^ ie;
                                }
                                this.cn = this.bQ;
                                for (int i13 = (ec[1] ^ ie) ^ ie; i13 < this.br.length; i13++) {
                                    if (this.bQ >= ((ec[34] ^ ie) ^ ie)) {
                                        this.bQ -= (ec[34] ^ ie) ^ ie;
                                    }
                                    if (this.bQ < 0) {
                                        this.bQ += (ec[34] ^ ie) ^ ie;
                                    }
                                    this.br[i13] = C0007ag.j((this.dX * C0007ag.e(this.bQ)) / ((ec[37] ^ ie) ^ ie));
                                    this.ee[i13] = C0007ag.j((this.dX * C0007ag.i(this.bQ)) / ((ec[37] ^ ie) ^ ie));
                                    if (this.bQ < ((ec[33] ^ ie) ^ ie)) {
                                        this.ef[i13] = this.dO + this.ee[i13];
                                        this.eb[i13] = this.dP - this.br[i13];
                                    } else if (this.bQ >= ((ec[33] ^ ie) ^ ie) && this.bQ < ((ec[38] ^ ie) ^ ie)) {
                                        this.ef[i13] = this.dO - this.ee[i13];
                                        this.eb[i13] = this.dP - this.br[i13];
                                    } else if (this.bQ < ((ec[38] ^ ie) ^ ie) || this.bQ >= ((ec[39] ^ ie) ^ ie)) {
                                        this.ef[i13] = this.dO + this.ee[i13];
                                        this.eb[i13] = this.dP + this.br[i13];
                                    } else {
                                        this.ef[i13] = this.dO - this.ee[i13];
                                        this.eb[i13] = this.dP + this.br[i13];
                                    }
                                    this.bQ -= this.dr;
                                }
                                a((ec[4] ^ ie) ^ ie);
                            }
                        }
                    } else if (this.dy == ((ec[4] ^ ie) ^ ie)) {
                        this.dN += (ec[4] ^ ie) ^ ie;
                        if (this.dN > this.t.length - ((ec[4] ^ ie) ^ ie)) {
                            this.dN = this.t.length - ((ec[4] ^ ie) ^ ie);
                            if (C0073cs.ih % ((ec[6] ^ ie) ^ ie) == 0) {
                                this.cl += (ec[4] ^ ie) ^ ie;
                            }
                            this.bg += this.cl;
                            if (this.bg >= ((this.dM - this.a[(ec[1] ^ ie) ^ ie].bH) - this.dF) + this.dj) {
                                this.bg = ((this.dM - this.a[(ec[1] ^ ie) ^ ie].bH) - this.dF) + this.dj;
                                this.dY = (ec[1] ^ ie) ^ ie;
                                this.dN = (ec[1] ^ ie) ^ ie;
                                this.dy = (ec[6] ^ ie) ^ ie;
                                byte[] bArr3 = new byte[(ec[5] ^ ie) ^ ie];
                                bArr3[(ec[1] ^ ie) ^ ie] = ((ec[7] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr3[(ec[4] ^ ie) ^ ie] = ((ec[7] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr3[(ec[6] ^ ie) ^ ie] = ((ec[7] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr3[(ec[7] ^ ie) ^ ie] = ((ec[7] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr3[(ec[9] ^ ie) ^ ie] = ((ec[7] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr3[(ec[11] ^ ie) ^ ie] = ((ec[9] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr3[(ec[13] ^ ie) ^ ie] = ((ec[9] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr3[(ec[12] ^ ie) ^ ie] = ((ec[9] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr3[(ec[10] ^ ie) ^ ie] = ((ec[11] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr3[(ec[8] ^ ie) ^ ie] = ((ec[11] ^ ie) ^ ie) == true ? 1 : 0;
                                bArr3[(ec[0] ^ ie) ^ ie] = ((ec[11] ^ ie) ^ ie) == true ? 1 : 0;
                                this.t = bArr3;
                            }
                        }
                    } else if (this.dy == ((ec[6] ^ ie) ^ ie)) {
                        this.dN += (ec[4] ^ ie) ^ ie;
                        if (this.dN > this.t.length - ((ec[4] ^ ie) ^ ie)) {
                            this.dy = (ec[7] ^ ie) ^ ie;
                            this.dI = (ec[1] ^ ie) ^ ie;
                            byte[] bArr4 = new byte[(ec[22] ^ ie) ^ ie];
                            bArr4[(ec[1] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr4[(ec[4] ^ ie) ^ ie] = ((ec[6] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr4[(ec[6] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr4[(ec[7] ^ ie) ^ ie] = ((ec[4] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr4[(ec[9] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr4[(ec[11] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr4[(ec[13] ^ ie) ^ ie] = ((ec[7] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr4[(ec[12] ^ ie) ^ ie] = ((ec[7] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr4[(ec[10] ^ ie) ^ ie] = ((ec[7] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr4[(ec[8] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr4[(ec[0] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr4[(ec[5] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr4[(ec[3] ^ ie) ^ ie] = ((ec[9] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr4[(ec[14] ^ ie) ^ ie] = ((ec[9] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr4[(ec[16] ^ ie) ^ ie] = ((ec[9] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr4[(ec[18] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr4[(ec[20] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            this.s = bArr4;
                        }
                    } else if (this.dy == ((ec[7] ^ ie) ^ ie)) {
                        this.dI += (ec[4] ^ ie) ^ ie;
                        if (this.dI > this.s.length - ((ec[4] ^ ie) ^ ie)) {
                            this.dI = (ec[1] ^ ie) ^ ie;
                            this.dy = (ec[9] ^ ie) ^ ie;
                            byte[] bArr5 = new byte[(ec[40] ^ ie) ^ ie];
                            bArr5[(ec[1] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[4] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[6] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[7] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[9] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[11] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[13] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[12] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[10] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[8] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[0] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[5] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[3] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[14] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[16] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[18] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[20] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[22] ^ ie) ^ ie] = ((ec[7] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[24] ^ ie) ^ ie] = ((ec[7] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[23] ^ ie) ^ ie] = ((ec[7] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[21] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[19] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[17] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[15] ^ ie) ^ ie] = ((ec[9] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[2] ^ ie) ^ ie] = ((ec[9] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[31] ^ ie) ^ ie] = ((ec[9] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[41] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[42] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[43] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[44] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[45] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[32] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[46] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[47] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[48] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[49] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[50] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[51] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[52] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[53] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[36] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[54] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[55] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[56] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[57] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[58] ^ ie) ^ ie] = ((ec[7] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[59] ^ ie) ^ ie] = ((ec[7] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[60] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[61] ^ ie) ^ ie] = ((ec[1] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[62] ^ ie) ^ ie] = ((ec[9] ^ ie) ^ ie) == true ? 1 : 0;
                            bArr5[(ec[30] ^ ie) ^ ie] = ((ec[9] ^ ie) ^ ie) == true ? 1 : 0;
                            this.s = bArr5;
                        }
                    } else {
                        this.dI += (ec[4] ^ ie) ^ ie;
                        if (this.dI > this.s.length - ((ec[4] ^ ie) ^ ie)) {
                            this.dI = (ec[1] ^ ie) ^ ie;
                        }
                        if (C0073cs.ab - this.aT >= this.L) {
                            C0075cu.a((ec[20] ^ ie) ^ ie, (ec[1] ^ ie) ^ ie, this.cJ, this.bi, this.dU, (ec[4] ^ ie) ^ ie, (ec[1] ^ ie) ^ ie, ((ec[27] ^ ie) ^ ie) == true ? (short) 1 : (short) 0, (C0004ad[]) null);
                            a((ec[1] ^ ie) ^ ie);
                            this.bj = (ec[4] ^ ie) ^ ie;
                        }
                    }
                    break;
            }
        } catch (Exception e) {
            C0007ag.j(new StringBuffer().append(Y.b("-'<G\u001d\u0015\u0016\u000e\u001c\u0010TG")).append(e.toString()).toString());
            this.bj = (ec[4] ^ ie) ^ ie;
        }
    }
}
