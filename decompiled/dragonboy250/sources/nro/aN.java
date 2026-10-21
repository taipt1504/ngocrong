package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/aN.class */
public final class aN extends AbstractC0045br {
    private static int[] bV;
    public C0038bk a;
    public int bF;
    public static final int eP;
    public int bB;
    public int bH;
    public short n = ((bV[0] ^ eP) ^ eP) == true ? 1 : 0;
    public long ak = 0;

    @Override // nro.AbstractC0045br
    public final void Z() {
        this.bH += (bV[1] ^ eP) ^ eP;
        if (this.bH >= this.a.a.length) {
            this.n = (short) (this.n - ((bV[1] ^ eP) ^ eP));
            if (this.n <= 0) {
                AbstractC0045br.D.removeElement(this);
            } else {
                this.bH = (bV[0] ^ eP) ^ eP;
            }
        }
    }

    static {
        eD();
        eP = bV[5];
    }

    public static void b(int i, int i2, int i3, int i4) {
        aN aNVar = new aN();
        aNVar.a = C0075cu.f364a[i - ((bV[1] ^ eP) ^ eP)];
        aNVar.bB = i2;
        aNVar.bF = i3;
        aNVar.n = ((bV[2] ^ eP) ^ eP) == true ? (short) 1 : (short) 0;
        AbstractC0045br.D.addElement(aNVar);
    }

    @Override // nro.AbstractC0045br
    public final void C(aA aAVar) {
        if (aA.bH == ((bV[1] ^ eP) ^ eP)) {
            C0075cu.cd += (bV[1] ^ eP) ^ eP;
        }
        if (C0075cu.cd < ((bV[3] ^ eP) ^ eP)) {
            C0020at.b(aAVar, this.a.a[this.bH].bB, this.bB + this.a.a[this.bH].bC, this.bF + this.a.a[this.bH].bH, (bV[0] ^ eP) ^ eP, (bV[4] ^ eP) ^ eP);
        }
    }

    private static void eD() {
        bV = new int[6];
        bV[0] = ((236 ^ 144) ^ (56 ^ 87)) & (((13 ^ 58) ^ (135 ^ 163)) ^ (-" ".length()));
        bV[1] = " ".length();
        bV[2] = "  ".length();
        bV[3] = 153 ^ 145;
        bV[4] = "   ".length();
        bV[5] = (-16465) & 574941392;
    }
}
