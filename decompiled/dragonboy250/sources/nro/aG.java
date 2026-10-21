package nro;

import java.util.Random;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/aG.class */
public final class aG extends AbstractC0045br {
    public int cu;
    public long ai;
    public int dn;
    public static final int eE;
    public int bF;
    public int di;
    public long aj;
    public int cJ;
    private static int[] bG;
    public C0059ce e;
    public static final int[] bH;
    public static final byte[] i;
    public static int[] bI;
    public int dm;
    public C0067cm a;
    public static Random b;
    public int bu;
    public boolean bw = (bG[0] ^ eE) ^ eE;
    public cT z = new cT(Y.b("\u001e1\u000f\u0015\u001c\u0016"));
    public int dJ = (bG[0] ^ eE) ^ eE;
    public int dM = (bG[0] ^ eE) ^ eE;

    @Override // nro.AbstractC0045br
    public final void C(aA aAVar) {
        int iD = d(((bG[19] ^ eE) ^ eE) - this.cu);
        byte b2 = i[iD];
        int i2 = bH[iD];
        for (int size = this.z.size() / ((bG[7] ^ eE) ^ eE); size < this.z.size(); size++) {
            bD bDVar = (bD) this.z.elementAt(size);
            C0020at.b(aAVar, this.a.b[bDVar.bC], bDVar.bH, bDVar.bB, (bG[0] ^ eE) ^ eE, (bG[20] ^ eE) ^ eE);
        }
        int length = C0073cs.ih % this.a.f337c.length;
        C0020at.b(aAVar, this.a.f337c[length][b2], this.bu, this.dm, i2, (bG[20] ^ eE) ^ eE);
        for (int i3 = (bG[0] ^ eE) ^ eE; i3 < this.z.size(); i3++) {
            bD bDVar2 = (bD) this.z.elementAt(i3);
            C0020at.b(aAVar, this.a.e[bDVar2.bC], bDVar2.bH, bDVar2.bB, (bG[0] ^ eE) ^ eE, (bG[20] ^ eE) ^ eE);
        }
        C0020at.b(aAVar, this.a.f336b[length][b2], this.bu, this.dm, i2, (bG[20] ^ eE) ^ eE);
        for (int i4 = (bG[0] ^ eE) ^ eE; i4 < this.z.size(); i4++) {
            bD bDVar3 = (bD) this.z.elementAt(i4);
            if (C0007ag.j(b.nextInt((bG[21] ^ eE) ^ eE)) < this.a.f335e) {
                C0020at.b(aAVar, C0073cs.ih % ((bG[7] ^ eE) ^ eE) == 0 ? this.a.c[bDVar3.bC] : this.a.m[bDVar3.bC], bDVar3.bH, bDVar3.bB, (bG[0] ^ eE) ^ eE, (bG[20] ^ eE) ^ eE);
            }
        }
    }

    public static int d(int i2) {
        int i3 = (bG[0] ^ eE) ^ eE;
        while (i3 < bI.length - ((bG[4] ^ eE) ^ eE)) {
            if (i2 >= bI[i3] && i2 <= bI[i3 + ((bG[4] ^ eE) ^ eE)]) {
                return i3 >= ((bG[8] ^ eE) ^ eE) ? (bG[0] ^ eE) ^ eE : i3;
            }
            i3++;
        }
        return (bG[0] ^ eE) ^ eE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public aG(int i2, int i3, boolean z, long j, long j2, C0059ce c0059ce, int i4) {
        this.a = C0075cu.a[i4];
        this.bu = i2;
        this.dm = i3;
        this.aj = j;
        this.ai = j2;
        this.e = c0059ce;
        this.bF = this.a.bu;
        int iC = C0007ag.c(c0059ce.gV - i2, c0059ce.gq - i3);
        this.cu = iC;
        this.di = (this.bF * C0007ag.i(iC)) >> ((bG[1] ^ eE) ^ eE);
        this.cJ = (this.bF * C0007ag.e(iC)) >> ((bG[1] ^ eE) ^ eE);
        if (i2 < C0075cu.iR || i2 > C0075cu.iR + C0073cs.cl) {
            return;
        }
        aY.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        ex();
        b = new Random(System.currentTimeMillis());
        int[] iArr = new int[bG[22]];
        iArr[bG[0]] = bG[0];
        iArr[bG[4]] = bG[13];
        iArr[bG[7]] = bG[23];
        iArr[bG[20]] = bG[24];
        iArr[bG[25]] = bG[26];
        iArr[bG[5]] = bG[27];
        iArr[bG[28]] = bG[29];
        iArr[bG[30]] = bG[31];
        iArr[bG[32]] = bG[33];
        iArr[bG[34]] = bG[35];
        iArr[bG[1]] = bG[36];
        iArr[bG[37]] = bG[38];
        iArr[bG[39]] = bG[40];
        iArr[bG[41]] = bG[42];
        iArr[bG[6]] = bG[43];
        iArr[bG[13]] = bG[44];
        iArr[bG[8]] = bG[45];
        iArr[bG[46]] = bG[47];
        bI = iArr;
        int[] iArr2 = new int[bG[8]];
        iArr2[bG[0]] = bG[0];
        iArr2[bG[4]] = bG[0];
        iArr2[bG[7]] = bG[0];
        iArr2[bG[20]] = bG[30];
        iArr2[bG[25]] = bG[28];
        iArr2[bG[5]] = bG[28];
        iArr2[bG[28]] = bG[28];
        iArr2[bG[30]] = bG[7];
        iArr2[bG[32]] = bG[7];
        iArr2[bG[34]] = bG[20];
        iArr2[bG[1]] = bG[20];
        iArr2[bG[37]] = bG[25];
        iArr2[bG[39]] = bG[5];
        iArr2[bG[41]] = bG[5];
        iArr2[bG[6]] = bG[5];
        iArr2[bG[13]] = bG[4];
        bH = iArr2;
        byte[] bArr = new byte[bG[48]];
        bArr[bG[0]] = bG[0];
        bArr[bG[4]] = bG[4];
        bArr[bG[7]] = bG[7];
        bArr[bG[20]] = bG[4];
        bArr[bG[25]] = bG[0];
        bArr[bG[5]] = bG[4];
        bArr[bG[28]] = bG[7];
        bArr[bG[30]] = bG[4];
        bArr[bG[32]] = bG[0];
        bArr[bG[34]] = bG[4];
        bArr[bG[1]] = bG[7];
        bArr[bG[37]] = bG[4];
        bArr[bG[39]] = bG[0];
        bArr[bG[41]] = bG[4];
        bArr[bG[6]] = bG[7];
        bArr[bG[13]] = bG[4];
        bArr[bG[8]] = bG[0];
        bArr[bG[46]] = bG[4];
        bArr[bG[22]] = bG[7];
        bArr[bG[49]] = bG[4];
        bArr[bG[50]] = bG[0];
        bArr[bG[51]] = bG[4];
        bArr[bG[52]] = bG[7];
        bArr[bG[53]] = bG[4];
        bArr[bG[54]] = bG[0];
        i = bArr;
        eE = bG[55];
    }

    private static void ex() {
        bG = new int[56];
        bG[0] = ((((133 + 109) - 206) + 133) ^ (((153 + 91) - 153) + 83)) & (((((27 + 64) - 18) + 111) ^ (((9 + 73) - 15) + 124)) ^ (-" ".length()));
        bG[1] = 67 ^ 73;
        bG[2] = (142 ^ 179) ^ " ".length();
        bG[3] = (-30116) & 30715;
        bG[4] = " ".length();
        bG[5] = 63 ^ 58;
        bG[6] = (((47 + 161) - 58) + 51) ^ (((136 + 80) - 47) + 30);
        bG[7] = "  ".length();
        bG[8] = 94 ^ 78;
        bG[9] = (137 ^ 172) ^ (28 ^ 105);
        bG[10] = (127 ^ 99) ^ (47 ^ 98);
        bG[11] = 203 ^ 145;
        bG[12] = (-17418) & 21513;
        bG[13] = (1 ^ 26) ^ (98 ^ 118);
        bG[14] = ((91 + 82) - 158) + 165;
        bG[15] = -(((57 + 101) - 93) + 115);
        bG[16] = (-18613) & 26804;
        bG[17] = (-307) & 1330;
        bG[18] = (-((-16787) & 30099)) & (-1) & 14335;
        bG[19] = (-((-2623) & 3775)) & (-27141) & 28652;
        bG[20] = "   ".length();
        bG[21] = 93 ^ 57;
        bG[22] = (((11 + 23) - (-44)) + 57) ^ (((10 + 86) - 82) + 135);
        bG[23] = 9 ^ 44;
        bG[24] = 15 ^ 59;
        bG[25] = 20 ^ 16;
        bG[26] = 107 ^ 32;
        bG[27] = (((169 + 163) - 216) + 95) ^ (((15 + 67) - (-4)) + 100);
        bG[28] = (237 ^ 169) ^ (1 ^ 67);
        bG[29] = ((122 + 90) - 181) + 96;
        bG[30] = (242 ^ 189) ^ (7 ^ 79);
        bG[31] = ((45 + 46) - (-3)) + 48;
        bG[32] = 178 ^ 186;
        bG[33] = ((34 + 56) - (-17)) + 58;
        bG[34] = 121 ^ 112;
        bG[35] = (((((87 + 56) - (-20)) + 11) + (((1 + 65) - 57) + 142)) - (((140 + 148) - 150) + 12)) + (116 ^ 96);
        bG[36] = ((108 + 62) - 166) + 213;
        bG[37] = (21 ^ 2) ^ (60 ^ 32);
        bG[38] = ((109 + 126) - 220) + 217;
        bG[39] = (195 ^ 162) ^ (68 ^ 41);
        bG[40] = (((((80 + 37) - (-4)) + 14) + (((99 + 8) - 17) + 118)) - ((-11979) & 12287)) + ((63 + 59) - 27) + 126;
        bG[41] = (((133 + 109) - 118) + 10) ^ (((10 + 22) - (-95)) + 12);
        bG[42] = (-225) & 509;
        bG[43] = (-((-3311) & 7919)) & (-19465) & 24379;
        bG[44] = (-16949) & 17270;
        bG[45] = (-14371) & 14715;
        bG[46] = 189 ^ 172;
        bG[47] = (-29198) & 29567;
        bG[48] = 44 ^ 53;
        bG[49] = 101 ^ 118;
        bG[50] = (37 ^ 100) ^ (116 ^ 33);
        bG[51] = (9 ^ 65) ^ (46 ^ 115);
        bG[52] = 70 ^ 80;
        bG[53] = 9 ^ 30;
        bG[54] = 103 ^ 127;
        bG[55] = (-17963) & 574942890;
    }

    public static void a(int i2, int i3, boolean z, long j, long j2, C0059ce c0059ce, int i4) {
        AbstractC0045br.F.addElement(new aG(i2, i3, z, j, j2, c0059ce, i4));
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
    @Override // nro.AbstractC0045br
    public final void Z() {
        int i2 = (bG[0] ^ eE) ^ eE;
        while (true) {
            int i3 = i2;
            if (i3 >= this.a.K) {
                break;
            }
            if (this.a.e.length > 0) {
                this.z.addElement(new bD(this.bu, this.dm));
            }
            this.dJ = (this.e != null ? this.e.gV : (bG[0] ^ eE) ^ eE) - this.bu;
            this.dM = ((this.e != null ? this.e.gq : (bG[0] ^ eE) ^ eE) - ((bG[1] ^ eE) ^ eE)) - this.dm;
            int i4 = (bG[2] ^ eE) ^ eE;
            if (C0023aw.f175h == 0) {
                i4 = (bG[3] ^ eE) ^ eE;
            }
            this.dn += (bG[4] ^ eE) ^ eE;
            if ((this.e != null && (this.e.hw == ((bG[5] ^ eE) ^ eE) || this.e.hw == ((bG[6] ^ eE) ^ eE))) || this.e == null) {
                this.bu += ((this.e != null ? this.e.gV : (bG[0] ^ eE) ^ eE) - this.bu) / ((bG[7] ^ eE) ^ eE);
                this.dm += ((this.e != null ? this.e.gq : (bG[0] ^ eE) ^ eE) - this.dm) / ((bG[7] ^ eE) ^ eE);
            }
            if ((C0007ag.j(this.dJ) < ((bG[8] ^ eE) ^ eE) && C0007ag.j(this.dM) < ((bG[8] ^ eE) ^ eE)) || this.dn > i4) {
                if (this.e != null && this.e.hf >= 0 && this.ai != -1) {
                    if (this.ai != -100) {
                        this.e.a(this.aj, this.ai, (bG[0] ^ eE) ^ eE, (bG[4] ^ eE) ^ eE);
                    } else {
                        C0011ak.a((bG[9] ^ eE) ^ eE, this.e, (bG[4] ^ eE) ^ eE);
                    }
                }
                AbstractC0045br.F.removeElement(this);
                if (this.ai != -100) {
                    C0011ak.a((bG[10] ^ eE) ^ eE, this.e, (bG[4] ^ eE) ^ eE);
                    if (this.bu >= C0075cu.iR && this.bu <= C0075cu.iR + C0073cs.cl) {
                        aY.a();
                    }
                }
            }
            int iC = C0007ag.c(this.dJ, this.dM);
            if (Math.abs(iC - this.cu) < ((bG[11] ^ eE) ^ eE) || (this.dJ * this.dJ) + (this.dM * this.dM) > ((bG[12] ^ eE) ^ eE)) {
                if (Math.abs(iC - this.cu) < ((bG[13] ^ eE) ^ eE)) {
                    this.cu = iC;
                } else if ((iC - this.cu < 0 || iC - this.cu >= ((bG[14] ^ eE) ^ eE)) && iC - this.cu >= ((bG[15] ^ eE) ^ eE)) {
                    this.cu = C0007ag.h(this.cu - ((bG[13] ^ eE) ^ eE));
                } else {
                    this.cu = C0007ag.h(this.cu + ((bG[13] ^ eE) ^ eE));
                }
            }
            if (this.bF < ((bG[16] ^ eE) ^ eE)) {
                this.bF += (bG[17] ^ eE) ^ eE;
            }
            this.di = (this.bF * C0007ag.i(this.cu)) >> ((bG[1] ^ eE) ^ eE);
            this.cJ = (this.bF * C0007ag.e(this.cu)) >> ((bG[1] ^ eE) ^ eE);
            this.dJ += this.di;
            this.bu += this.dJ >> ((bG[1] ^ eE) ^ eE);
            this.dJ &= (bG[18] ^ eE) ^ eE;
            this.dM += this.cJ;
            this.dm += this.dM >> ((bG[1] ^ eE) ^ eE);
            this.dM &= (bG[18] ^ eE) ^ eE;
            i2 = (short) (i3 + ((bG[4] ^ eE) ^ eE));
        }
        for (int i5 = (bG[0] ^ eE) ^ eE; i5 < this.z.size(); i5++) {
            bD bDVar = (bD) this.z.elementAt(i5);
            bDVar.bC += (bG[4] ^ eE) ^ eE;
            if (bDVar.bC >= this.a.e.length) {
                this.z.removeElementAt(i5);
            }
        }
    }
}
