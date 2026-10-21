package nro;

import java.io.DataInputStream;
import javax.microedition.lcdui.Image;

/* JADX INFO: renamed from: nro.cl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cl.class */
public final class C0066cl extends aB implements InterfaceC0076cv {
    public int bD;
    private static int[] dS;
    public static boolean aJ;
    public int[] dz;
    public C0059ce g;
    public int cu = (dS[3] ^ hY) ^ hY;
    public int dm;
    public int bF;
    public int bB;
    public int[] bc;
    public C0063ci K;
    public static final int hY;

    public C0066cl() {
        int[] iArr = new int[(dS[4] ^ hY) ^ hY];
        iArr[(dS[0] ^ hY) ^ hY] = (dS[0] ^ hY) ^ hY;
        iArr[(dS[1] ^ hY) ^ hY] = (dS[5] ^ hY) ^ hY;
        iArr[(dS[6] ^ hY) ^ hY] = (dS[7] ^ hY) ^ hY;
        this.dz = iArr;
        int[] iArr2 = new int[(dS[8] ^ hY) ^ hY];
        iArr2[(dS[0] ^ hY) ^ hY] = (dS[0] ^ hY) ^ hY;
        iArr2[(dS[1] ^ hY) ^ hY] = (dS[0] ^ hY) ^ hY;
        iArr2[(dS[6] ^ hY) ^ hY] = (dS[0] ^ hY) ^ hY;
        iArr2[(dS[4] ^ hY) ^ hY] = (dS[0] ^ hY) ^ hY;
        iArr2[(dS[5] ^ hY) ^ hY] = (dS[0] ^ hY) ^ hY;
        iArr2[(dS[9] ^ hY) ^ hY] = (dS[1] ^ hY) ^ hY;
        iArr2[(dS[10] ^ hY) ^ hY] = (dS[1] ^ hY) ^ hY;
        iArr2[(dS[11] ^ hY) ^ hY] = (dS[1] ^ hY) ^ hY;
        iArr2[(dS[7] ^ hY) ^ hY] = (dS[1] ^ hY) ^ hY;
        iArr2[(dS[12] ^ hY) ^ hY] = (dS[1] ^ hY) ^ hY;
        this.bc = iArr2;
        this.dm = (dS[0] ^ hY) ^ hY;
        try {
            if (!C0073cs.aJ) {
                byte[] bArr = new byte[(dS[4] ^ hY) ^ hY];
                bArr[(dS[0] ^ hY) ^ hY] = ((dS[13] ^ hY) ^ hY) == true ? 1 : 0;
                bArr[(dS[1] ^ hY) ^ hY] = ((dS[14] ^ hY) ^ hY) == true ? 1 : 0;
                bArr[(dS[6] ^ hY) ^ hY] = ((dS[15] ^ hY) ^ hY) == true ? 1 : 0;
                for (int i = (dS[0] ^ hY) ^ hY; i < bArr.length; i++) {
                    DataInputStream dataInputStream = new DataInputStream(aD.b(new StringBuffer().append(Y.b("G\u0018\u0017\n\t\u0015]")).append(bArr[i] == true ? 1 : 0).toString()));
                    C0050bw.cO[i] = (char) dataInputStream.read();
                    C0050bw.bH[i] = (char) dataInputStream.read();
                    C0050bw.m[i] = new int[dataInputStream.available()];
                    for (int i2 = (dS[0] ^ hY) ^ hY; i2 < C0050bw.cO[i] * C0050bw.bH[i]; i2++) {
                        C0050bw.m[i][i2] = dataInputStream.read();
                    }
                    C0050bw.n[i] = new int[C0050bw.m[i].length];
                }
            }
            byte[] bArr2 = new byte[(dS[4] ^ hY) ^ hY];
            bArr2[(dS[0] ^ hY) ^ hY] = ((dS[13] ^ hY) ^ hY) == true ? 1 : 0;
            bArr2[(dS[1] ^ hY) ^ hY] = ((dS[14] ^ hY) ^ hY) == true ? 1 : 0;
            bArr2[(dS[6] ^ hY) ^ hY] = ((dS[15] ^ hY) ^ hY) == true ? 1 : 0;
            a(bArr2);
        } catch (Exception e) {
        }
        this.bF = (dS[16] ^ hY) ^ hY;
        this.bD = (dS[17] ^ hY) ^ hY;
        C0020at.a = new bI[(dS[18] ^ hY) ^ hY];
        C0020at.d = new byte[(dS[18] ^ hY) ^ hY];
        C0020at.e = ((dS[18] ^ hY) ^ hY) == true ? (short) 1 : (short) 0;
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
        if (!C0064cj.bk || aJ || C0059ce.aU) {
            return;
        }
        C0073cs.n(aAVar);
        aAVar.g(-C0075cu.iR, -C0075cu.iW);
        for (int i = (dS[0] ^ hY) ^ hY; i < C0050bw.a[this.bB].size(); i++) {
            C0058cd c0058cd = (C0058cd) C0050bw.a[this.bB].elementAt(i);
            if (c0058cd.i != ((dS[22] ^ hY) ^ hY) && c0058cd.ak == ((dS[1] ^ hY) ^ hY)) {
                c0058cd.Z(aAVar);
            }
        }
        C0023aw.R(aAVar);
        aAVar.a(C0023aw.p, C0075cu.iR + C0073cs.df, this.bD + this.cu + ((dS[1] ^ hY) ^ hY), (dS[4] ^ hY) ^ hY);
        if (this.g != null) {
            this.g.a(aAVar, C0075cu.iR + C0073cs.df, this.bD + this.cu, (dS[1] ^ hY) ^ hY, this.bc[this.dm], (dS[1] ^ hY) ^ hY);
            C0026az.b.b(aAVar, this.g.f304gu, C0075cu.iR + C0073cs.df, this.bD - ((dS[23] ^ hY) ^ hY), (dS[6] ^ hY) ^ hY, C0026az.i);
        }
        aAVar.e((dS[0] ^ hY) ^ hY, (dS[0] ^ hY) ^ hY, C0073cs.cl, C0073cs.dj);
        super.C(aAVar);
        this.K.ae(aAVar);
    }

    static {
        hb();
        hY = dS[25];
    }

    private static void hb() {
        dS = new int[26];
        dS[0] = ((91 ^ 115) ^ (183 ^ 163)) & (((85 ^ 41) ^ (52 ^ 116)) ^ (-" ".length()));
        dS[1] = " ".length();
        dS[2] = -((-1978) & 2013267897);
        dS[3] = 17 ^ 60;
        dS[4] = "   ".length();
        dS[5] = (13 ^ 91) ^ (51 ^ 97);
        dS[6] = "  ".length();
        dS[7] = (121 ^ 96) ^ (90 ^ 75);
        dS[8] = 57 ^ 51;
        dS[9] = (((76 + 140) - 213) + 184) ^ (((136 + 75) - 34) + 13);
        dS[10] = 83 ^ 85;
        dS[11] = (((168 + 173) - 251) + 97) ^ (((62 + 21) - (-103)) + 2);
        dS[12] = (190 ^ 149) ^ (110 ^ 76);
        dS[13] = (((6 + 56) - (-69)) + 2) ^ (((134 + 93) - 214) + 149);
        dS[14] = 118 ^ 94;
        dS[15] = (((117 + 158) - 99) + 60) ^ (((75 + 9) - (-79)) + 34);
        dS[16] = ((63 + 150) - 45) + 0;
        dS[17] = (-((-341) & 32246)) & (-1) & 32255;
        dS[18] = (-213) & 32212;
        dS[19] = 69 ^ 33;
        dS[20] = 8 ^ 109;
        dS[21] = 196 ^ 162;
        dS[22] = -" ".length();
        dS[23] = 157 ^ 146;
        dS[24] = (40 ^ 48) ^ (149 ^ 191);
        dS[25] = (-((-11297) & 11903)) & (-21538) & 574947071;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.aB
    public final void bZ() {
        super.bZ();
        if (!C0015ao.a().i()) {
            aJ = (dS[1] ^ hY) ^ hY;
            this.dm += (dS[1] ^ hY) ^ hY;
            if (this.dm > ((dS[24] ^ hY) ^ hY)) {
                C0012al.cP();
                this.dm = (dS[0] ^ hY) ^ hY;
                return;
            }
            return;
        }
        aJ = (dS[0] ^ hY) ^ hY;
        this.dm += (dS[1] ^ hY) ^ hY;
        if (this.dm > this.bc.length - ((dS[1] ^ hY) ^ hY)) {
            this.dm = (dS[0] ^ hY) ^ hY;
        }
        if (this.K == null || !this.K.E()) {
            return;
        }
        this.K.gW();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(byte[] bArr) {
        if (C0073cs.aJ) {
            return;
        }
        try {
            for (int i = (dS[0] ^ hY) ^ hY; i < bArr.length; i++) {
                DataInputStream dataInputStream = new DataInputStream(aD.b(new StringBuffer().append(Y.b("G\u0018\u0017\n\t\u0015]\u0002\t\u0005:\u0006\n\t\u0017")).append((int) bArr[i]).toString()));
                short s = dataInputStream.readShort();
                C0050bw.a[i] = new cT(Y.b("%\u0014\u001e3\r\b\u0002\u0003\t\u0001\u000bI\u001e&\u0007\u001d\u001a<\u001a\u0002\u0005>\u00132H"));
                for (int i2 = (dS[0] ^ hY) ^ hY; i2 < s; i2++) {
                    short s2 = dataInputStream.readShort();
                    short s3 = dataInputStream.readShort();
                    short s4 = dataInputStream.readShort();
                    if (C0023aw.a(s2) != null) {
                        C0058cd c0058cdA = C0023aw.a(s2);
                        C0058cd c0058cd = new C0058cd();
                        c0058cd.bC = s2;
                        c0058cd.i = c0058cdA.i;
                        c0058cd.cu = c0058cdA.cu;
                        c0058cd.di = c0058cdA.di;
                        c0058cd.bF = s3 * C0023aw.U;
                        c0058cd.bD = s4 * C0023aw.U;
                        c0058cd.ak = c0058cdA.ak;
                        C0050bw.a[i].addElement(c0058cd);
                        if (!C0058cd.c.containsKey(String.valueOf((int) c0058cd.i))) {
                            try {
                                C0058cd.c.put(String.valueOf((int) c0058cd.i), bQ.b(new StringBuffer().append(Y.b("G\u0018\u000f\u0017*\u0004\u0011\u0004/\u0007\u0001\u0012\u0006\u0001]")).append((int) c0058cd.i).append(Y.b("F\u0005\u0000\u0000")).toString()));
                            } catch (Exception e) {
                                Image imageC = bQ.c(new StringBuffer().append(Y.b("G\u0018\u000f\u0017*\u0004\u0011\u0004/\u0007\u0001\u0012\u0006\u0001]")).append((int) c0058cd.i).append(Y.b("F\u0005\u0000\u0000")).toString());
                                Image imageCreateRGBImage = imageC;
                                if (imageC == null) {
                                    int[] iArr = new int[(dS[1] ^ hY) ^ hY];
                                    iArr[(dS[0] ^ hY) ^ hY] = (dS[2] ^ hY) ^ hY;
                                    imageCreateRGBImage = Image.createRGBImage(iArr, (dS[1] ^ hY) ^ hY, (dS[1] ^ hY) ^ hY, (dS[1] ^ hY) ^ hY);
                                    C0014an.a().c(c0058cd.i);
                                }
                                C0058cd.c.put(String.valueOf((int) c0058cd.i), imageCreateRGBImage);
                            }
                            C0058cd.J.addElement(String.valueOf((int) c0058cd.i));
                        }
                        if (!C0058cd.c(String.valueOf((int) c0058cd.i))) {
                            C0058cd.K.addElement(String.valueOf((int) c0058cd.i));
                        }
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void f(C0059ce c0059ce) {
        this.g = new C0059ce();
        C0059ce c0059ce2 = this.g;
        int i = c0059ce.ht;
        c0059ce2.ht = i;
        this.bB = i;
        this.g.gD = c0059ce.gD;
        this.g.hN = c0059ce.hN;
        this.g.cg = c0059ce.cg;
        this.g.cv = c0059ce.cv;
        this.g.f261bY = c0059ce.f261bY;
        this.g.f304gu = c0059ce.f304gu;
        cv();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.aB
    public final void cv() {
        C0073cs.f350a.aJ = (dS[0] ^ hY) ^ hY;
        C0073cs.dg();
        C0075cu.m227a().hw();
        super.cv();
        C0023aw.aX = new int[C0050bw.m[this.bB].length];
        for (int i = (dS[0] ^ hY) ^ hY; i < C0050bw.m[this.bB].length; i++) {
            C0023aw.aX[i] = C0050bw.m[this.bB][i];
        }
        C0023aw.bs = C0050bw.n[this.bB];
        C0023aw.er = C0050bw.cN[this.bB];
        C0023aw.eq = C0050bw.bC[this.bB];
        C0023aw.bD = C0050bw.bC[this.bB];
        C0023aw.bC = C0050bw.cO[this.bB];
        C0023aw.bH = C0050bw.bH[this.bB];
        C0023aw.bD = this.dz[this.bB] + ((dS[1] ^ hY) ^ hY);
        C0023aw.dg();
        C0073cs.l(this.dz[this.bB]);
        C0075cu.l(this.bF, this.bD);
        C0059ce.aU = (dS[0] ^ hY) ^ hY;
        this.y = new C0063ci(aM.co, this, (dS[19] ^ hY) ^ hY, (Object) null);
        this.x = new C0063ci(aM.gs, this, (dS[20] ^ hY) ^ hY, (Object) null);
        this.K = new C0063ci(C0012al.m[C0012al.dq], this, (dS[21] ^ hY) ^ hY, (Object) null);
        this.K.dm = (dS[1] ^ hY) ^ hY;
        this.K.dn = (dS[4] ^ hY) ^ hY;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.InterfaceC0076cv
    public final void a(int i, Object obj) {
        switch (i) {
            case 100:
                C0012al.cC();
                break;
            case 101:
                C0073cs.f347a.cv();
                break;
            case 102:
                C0012al.a((dS[22] ^ hY) ^ hY, (dS[1] ^ hY) ^ hY);
                C0013am.bj = (dS[0] ^ hY) ^ hY;
                C0073cs.f351a.cv();
                break;
        }
    }
}
