package nro;

import javax.microedition.lcdui.Image;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cL.class */
public final class cL extends cW implements InterfaceC0076cv {
    private static int[] fm;
    public boolean bg;
    public int[] dz;
    public static final int jF;
    public int jG;
    public C0005ae b;
    public long aj;
    public String S;
    public boolean dK;
    public long ai;
    public int jH;
    public static Image q;
    public boolean br;
    public int bH;
    public int bV;
    public int bC;
    public int[] bs;
    public boolean bi;
    public static boolean bf;
    public int jI;

    @Override // nro.cW, nro.C0059ce
    public final void C(aA aAVar) {
        if (this.bC != 0) {
            C0020at.b(aAVar, this.bC, this.gV, this.gq, (fm[0] ^ jF) ^ jF, C0033bf.bB);
            if (C0059ce.m206c().c != null && C0059ce.m206c().c.equals(this)) {
                aAVar.b(cO.bc, (fm[0] ^ jF) ^ jF, (fm[0] ^ jF) ^ jF, (fm[2] ^ jF) ^ jF, (fm[3] ^ jF) ^ jF, (fm[0] ^ jF) ^ jF, this.gV, (this.gq - C0020at.h[this.bC][(fm[4] ^ jF) ^ jF]) - ((fm[1] ^ jF) ^ jF), (fm[5] ^ jF) ^ jF);
                if (this.S != null) {
                    C0026az.N.b(aAVar, this.S, this.gV, (this.gq - C0020at.h[this.bC][(fm[4] ^ jF) ^ jF]) - ((fm[6] ^ jF) ^ jF), (fm[7] ^ jF) ^ jF, C0026az.A);
                }
            } else if (this.S != null) {
                C0026az.N.b(aAVar, this.S, this.gV, (this.gq - C0020at.h[this.bC][(fm[4] ^ jF) ^ jF]) - ((fm[8] ^ jF) ^ jF), (fm[7] ^ jF) ^ jF, C0026az.A);
            }
            try {
                for (int i = (fm[0] ^ jF) ^ jF; i < this.bH; i++) {
                    aAVar.a(q, (this.gV + this.bs[i]) - (C0020at.h[this.bC][(fm[9] ^ jF) ^ jF] / ((fm[7] ^ jF) ^ jF)), (this.gq + this.dz[i]) - C0020at.h[this.bC][(fm[4] ^ jF) ^ jF], (fm[0] ^ jF) ^ jF);
                }
            } catch (Exception e) {
            }
            if (this.gJ < 0 || ((C0059ce) this).f266d == null || this.al != 0) {
                return;
            }
            C0020at.b(aAVar, ((C0059ce) this).f266d.a[this.gJ].bB, this.gV + ((C0059ce) this).f266d.a[this.gJ].bC, (this.gq - ((fm[10] ^ jF) ^ jF)) + ((C0059ce) this).f266d.a[this.gJ].bH, (fm[0] ^ jF) ^ jF, (fm[9] ^ jF) ^ jF);
            if (C0073cs.ih % ((fm[7] ^ jF) ^ jF) == 0) {
                this.gJ += (fm[1] ^ jF) ^ jF;
                if (this.gJ >= ((C0059ce) this).f266d.a.length) {
                    this.gJ = (fm[0] ^ jF) ^ jF;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean] */
    static {
        hW();
        q = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u001a\u000e\u001c\u0011\u000f\u0012F\u0015\u001c\b"));
        bf = fm[1];
        jF = fm[12];
    }

    public cL(int i, int i2, int i3, int i4, int i5, int i6) {
        super(i, i2, i3, i4, i5, i6);
        this.b = new C0005ae("", (fm[0] ^ jF) ^ jF, (fm[0] ^ jF) ^ jF);
        this.jG = (fm[0] ^ jF) ^ jF;
        this.b.n = new C0063ci((String) null, this, (fm[1] ^ jF) ^ jF, (Object) null);
        C0005ae.a(this.b);
    }

    private static void hW() {
        fm = new int[13];
        fm[0] = (172 ^ 134) & ((145 ^ 187) ^ (-1));
        fm[1] = " ".length();
        fm[2] = 39 ^ 46;
        fm[3] = (((35 + 134) - 59) + 73) ^ (((159 + 13) - 52) + 57);
        fm[4] = 94 ^ 90;
        fm[5] = 134 ^ 167;
        fm[6] = (((79 + 109) - 40) + 3) ^ (((72 + 84) - 108) + 83);
        fm[7] = "  ".length();
        fm[8] = (((2 + 129) - 115) + 121) ^ (((21 + 123) - 91) + 99);
        fm[9] = "   ".length();
        fm[10] = 119 ^ 120;
        fm[11] = 214 ^ 180;
        fm[12] = (-((-9479) & 13615)) & (-17172) & 574946235;
    }

    @Override // nro.InterfaceC0076cv
    public final void a(int i, Object obj) {
        if (i == ((fm[1] ^ jF) ^ jF)) {
            C0014an.a().c(((fm[1] ^ jF) ^ jF) == true ? (byte) 1 : (byte) 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.cW, nro.C0059ce
    public final void Z() {
        this.b.bf = bf;
        this.ai = System.currentTimeMillis();
        if (this.ai - this.aj >= 1000) {
            this.bV -= (fm[1] ^ jF) ^ jF;
            this.aj = this.ai;
            if (this.bV < 0) {
                this.bV = (fm[0] ^ jF) ^ jF;
            }
        }
        if (this.br) {
            if (this.bV == 0) {
                this.br = (fm[0] ^ jF) ^ jF;
                this.dK = (fm[1] ^ jF) ^ jF;
            }
        } else if (this.bH < this.jI && this.bV == 0) {
            this.dK = (fm[1] ^ jF) ^ jF;
        }
        if (this.dK) {
            this.jG += (fm[1] ^ jF) ^ jF;
            if (this.jG == ((fm[6] ^ jF) ^ jF)) {
                this.jG = (fm[0] ^ jF) ^ jF;
                this.dK = (fm[0] ^ jF) ^ jF;
                C0014an.a().f(((fm[7] ^ jF) ^ jF) == true ? (byte) 1 : (byte) 0);
            }
        }
        if (this.bi) {
            this.bi = (fm[0] ^ jF) ^ jF;
            if ((this.bV >= 0 && this.bH < this.jI) || ((this.bV >= 0 && this.br) || this.bg)) {
                C0005ae c0005ae = this.b;
                String[] strArr = new String[(fm[7] ^ jF) ^ jF];
                strArr[(fm[0] ^ jF) ^ jF] = !this.br ? new StringBuffer().append(this.bH).append(Y.b("G")).append(this.jI).toString() : aM.en;
                strArr[(fm[1] ^ jF) ^ jF] = cV.d(this.bV);
                c0005ae.a(strArr, this.gV, (this.gq - ((fm[6] ^ jF) ^ jF)) - C0020at.h[this.bC][(fm[4] ^ jF) ^ jF]);
            } else if (this.bH == this.jI && !this.br) {
                C0005ae c0005ae2 = this.b;
                String[] strArr2 = new String[(fm[7] ^ jF) ^ jF];
                strArr2[(fm[0] ^ jF) ^ jF] = aM.eU;
                strArr2[(fm[1] ^ jF) ^ jF] = new StringBuffer().append(this.bH).append(Y.b("G")).append(this.jI).toString();
                c0005ae2.a(strArr2, this.gV, (this.gq - ((fm[6] ^ jF) ^ jF)) - C0020at.h[this.bC][(fm[4] ^ jF) ^ jF]);
            }
        }
        if ((this.bV >= 0 && this.bH < this.jI) || (this.bV >= 0 && this.br)) {
            this.b.l[this.b.l.length - ((fm[1] ^ jF) ^ jF)] = cV.d(this.bV);
        }
        if (this.bg) {
            this.b.bf = (fm[0] ^ jF) ^ jF;
            C0011ak.b((fm[11] ^ jF) ^ jF, (this.gV + this.bs[this.bH - ((fm[1] ^ jF) ^ jF)]) - (C0020at.h[this.bC][(fm[9] ^ jF) ^ jF] / ((fm[7] ^ jF) ^ jF)), (this.gq + this.dz[this.bH - ((fm[1] ^ jF) ^ jF)]) - C0020at.h[this.bC][(fm[4] ^ jF) ^ jF], (fm[1] ^ jF) ^ jF);
            this.bH -= (fm[1] ^ jF) ^ jF;
            if (C0073cs.ih % ((fm[7] ^ jF) ^ jF) == 0) {
                aY.a();
            }
            if (this.bH == this.jH) {
                this.b.bf = (fm[1] ^ jF) ^ jF;
                this.bi = (fm[1] ^ jF) ^ jF;
                this.bg = (fm[0] ^ jF) ^ jF;
            }
        }
        super.Z();
    }
}
