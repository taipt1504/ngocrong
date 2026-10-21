package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bH.class */
public final class bH {
    public byte af;
    public cO c;
    public int[] bJ;
    public aE d;
    public String ag;
    public int bD;
    public long ao;
    public byte L;
    public int dP;
    public cT H;
    private static int[] da;
    public C0059ce j;

    /* JADX INFO: renamed from: ag, reason: collision with other field name */
    public byte f183ag;
    public String dz;
    public int di;
    public byte ah;
    public byte M;
    public cG[] a;
    public byte aa;
    public int cu;
    public static final int fM;

    private static void fO() {
        da = new int[16];
        da[0] = (35 ^ 120) ^ (115 ^ 34);
        da[1] = (123 ^ 76) & ((132 ^ 179) ^ (-1));
        da[2] = " ".length();
        da[3] = "  ".length();
        da[4] = "   ".length();
        da[5] = 47 ^ 43;
        da[6] = 31 ^ 26;
        da[7] = (77 ^ 11) ^ (126 ^ 62);
        da[8] = (247 ^ 168) ^ (155 ^ 195);
        da[9] = (2 ^ 57) ^ (29 ^ 46);
        da[10] = (((42 + 140) - 41) + 63) ^ (((147 + 185) - 235) + 100);
        da[11] = (-18721) & 10018720;
        da[12] = 203 ^ 199;
        da[13] = 118 ^ 111;
        da[14] = -" ".length();
        da[15] = (-((-12371) & 13438)) & (-16721) & 574942715;
    }

    public bH() {
        int[] iArr = new int[(da[0] ^ fM) ^ fM];
        iArr[(da[1] ^ fM) ^ fM] = (da[1] ^ fM) ^ fM;
        iArr[(da[2] ^ fM) ^ fM] = (da[1] ^ fM) ^ fM;
        iArr[(da[3] ^ fM) ^ fM] = (da[1] ^ fM) ^ fM;
        iArr[(da[4] ^ fM) ^ fM] = (da[1] ^ fM) ^ fM;
        iArr[(da[5] ^ fM) ^ fM] = (da[1] ^ fM) ^ fM;
        iArr[(da[6] ^ fM) ^ fM] = (da[2] ^ fM) ^ fM;
        iArr[(da[7] ^ fM) ^ fM] = (da[2] ^ fM) ^ fM;
        iArr[(da[8] ^ fM) ^ fM] = (da[2] ^ fM) ^ fM;
        iArr[(da[9] ^ fM) ^ fM] = (da[2] ^ fM) ^ fM;
        iArr[(da[10] ^ fM) ^ fM] = (da[2] ^ fM) ^ fM;
        this.bJ = iArr;
        this.dP = (da[1] ^ fM) ^ fM;
        this.H = new cT("");
    }

    static {
        fO();
        fM = da[15];
    }

    public final void e(byte b, byte b2) {
        this.M = b;
        this.f183ag = b2;
    }

    public final void fP() {
        this.d = new aE();
        String string = new StringBuffer().append(new StringBuffer().append("").append(Y.b("b\tX\u001b")).append(this.ag).toString()).append(Y.b("bXC")).toString();
        if (this.a != null) {
            int i = (da[1] ^ fM) ^ fM;
            while (true) {
                int i2 = (da[1] ^ fM) ^ fM;
                for (int i3 = (da[1] ^ fM) ^ fM; i3 < this.a.length; i3++) {
                    if (!this.a[i3].e().equals("") && i == this.a[i3].M) {
                        i2++;
                        break;
                    }
                }
                if (i2 == 0) {
                    break;
                }
                string = i == 0 ? new StringBuffer().append(string).append(Y.b("b\tX\u001bZ\u0019_B")).append(aM.dz).append(Y.b("EX")).toString() : new StringBuffer().append(string).append(Y.b("b\tX\u001bZ\u0019_B")).append(aM.P).append(Y.b("H9\u0018I")).append(i).append(Y.b("EX")).toString();
                for (int i4 = (da[1] ^ fM) ^ fM; i4 < this.a.length; i4++) {
                    String strE = this.a[i4].e();
                    if (!strE.equals("") && i == this.a[i4].M) {
                        String strB = Y.b("Y");
                        if (this.af == 0) {
                            strB = Y.b("Z");
                        } else if (this.a[i4].M != 0 && (this.ah == 0 || this.af < this.a[i4].M)) {
                            strB = Y.b("Z");
                        }
                        string = new StringBuffer().append(string).append(Y.b("b\t")).append(strB).append(Y.b("\u0014D\u0012")).append(strE).toString();
                    }
                }
                if (i2 != 0) {
                    i++;
                }
            }
        }
        aE aEVar = this.d;
        aEVar.bC = C0006af.bF;
        aEVar.bD = C0006af.bH;
        aEVar.v = C0026az.f177F.a(string, aEVar.bC - ((da[9] ^ fM) ^ fM));
        aEVar.bH = (da[11] ^ fM) ^ fM;
        aEVar.a = null;
        aEVar.di = aEVar.v.length * ((da[12] ^ fM) ^ fM);
        aEVar.cu = C0006af.bB;
        aEVar.dS = (da[0] ^ fM) ^ fM;
        aEVar.cJ = aEVar.di - C0006af.bD;
        if (aEVar.cJ < 0) {
            aEVar.cJ = (da[1] ^ fM) ^ fM;
        }
    }

    public final void i(byte b) {
        this.af = b;
        fP();
    }

    public static bH a(cT cTVar, int i) {
        if (cTVar == null) {
            return null;
        }
        for (int i2 = (da[1] ^ fM) ^ fM; i2 < cTVar.size(); i2++) {
            bH bHVar = (bH) cTVar.elementAt(i2);
            if (bHVar != null && bHVar.bD == i) {
                return bHVar;
            }
        }
        return null;
    }

    public final void c(aA aAVar, int i, int i2) {
        if (this.M == this.f183ag && this.H.size() == 0) {
            int iE = C0007ag.e((da[2] ^ fM) ^ fM, (da[6] ^ fM) ^ fM);
            for (int i3 = (da[1] ^ fM) ^ fM; i3 < iE; i3++) {
                aR aRVar = new aR();
                aRVar.bC = C0007ag.e((da[6] ^ fM) ^ fM, (da[13] ^ fM) ^ fM);
                aRVar.bH = C0007ag.e((da[6] ^ fM) ^ fM, (da[13] ^ fM) ^ fM);
                aRVar.bF = i3 * C0007ag.e((da[1] ^ fM) ^ fM, (da[9] ^ fM) ^ fM);
                aRVar.bD = (da[1] ^ fM) ^ fM;
                aRVar.bB = (da[14] ^ fM) ^ fM;
                this.H.addElement(aRVar);
            }
        }
        int i4 = (da[1] ^ fM) ^ fM;
        while (i4 < this.H.size()) {
            aR aRVar2 = (aR) this.H.elementAt(i4);
            if (aRVar2 != null) {
                if (aRVar2.bD < aRVar2.bF) {
                    aRVar2.bD += (da[2] ^ fM) ^ fM;
                }
                if (aRVar2.bD >= aRVar2.bF) {
                    aRVar2.bB = (C0073cs.ih / ((da[4] ^ fM) ^ fM)) % (C0006af.d.bB + ((da[2] ^ fM) ^ fM));
                    if (aRVar2.bB >= C0006af.d.bB) {
                        this.H.removeElementAt(i4);
                        i4--;
                    } else {
                        C0006af.d.a(aRVar2.bB, i + aRVar2.bC, i2 + aRVar2.bH, (da[1] ^ fM) ^ fM, (da[4] ^ fM) ^ fM, aAVar);
                    }
                }
            }
            i4++;
        }
    }

    public final void j(byte b) {
        this.ah = b;
        fP();
    }
}
