package nro;

/* JADX INFO: renamed from: nro.ak, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/ak.class */
public final class C0011ak extends AbstractC0045br {
    public int bF;
    public int bH;
    public cO a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public C0038bk f156a;
    public int bB;
    public int bu;
    private static int[] bf;
    public static final int dR;
    public C0059ce d;
    public short e = ((bf[0] ^ dR) ^ dR) == true ? 1 : 0;
    public long X = 0;

    @Override // nro.AbstractC0045br
    public final void C(aA aAVar) {
        if (aA.bH == ((bf[1] ^ dR) ^ dR)) {
            C0075cu.cd += (bf[1] ^ dR) ^ dR;
        }
        if (C0075cu.cd < ((bf[2] ^ dR) ^ dR)) {
            if (this.d != null) {
                this.bB = this.d.gV;
                this.bF = this.d.gq + C0073cs.cF;
            }
            if (this.a != null) {
                this.bB = this.a.f205do;
                this.bF = this.a.dq + C0073cs.cF;
            }
            int i = this.bB + this.f156a.a[this.bH].bC;
            int i2 = this.bF + this.f156a.a[this.bH].bH;
            if (C0073cs.m224e(i, i2)) {
                C0020at.b(aAVar, this.f156a.a[this.bH].bB, i, i2, this.bu, (bf[3] ^ dR) ^ dR);
            }
        }
    }

    public static void a(int i, C0059ce c0059ce, int i2) {
        C0011ak c0011ak = new C0011ak();
        c0011ak.f156a = C0075cu.f364a[i - ((bf[1] ^ dR) ^ dR)];
        c0011ak.d = c0059ce;
        c0011ak.e = (short) i2;
        AbstractC0045br.F.addElement(c0011ak);
    }

    public static void a(int i, cO cOVar, int i2) {
        C0011ak c0011ak = new C0011ak();
        c0011ak.f156a = C0075cu.f364a[i - ((bf[1] ^ dR) ^ dR)];
        c0011ak.a = cOVar;
        c0011ak.e = ((bf[1] ^ dR) ^ dR) == true ? (short) 1 : (short) 0;
        AbstractC0045br.F.addElement(c0011ak);
    }

    public static void a(int i, int i2, int i3, int i4, int i5) {
        C0011ak c0011ak = new C0011ak();
        c0011ak.f156a = C0075cu.f364a[i - ((bf[1] ^ dR) ^ dR)];
        c0011ak.bB = i2;
        c0011ak.bF = i3;
        c0011ak.e = ((bf[1] ^ dR) ^ dR) == true ? (short) 1 : (short) 0;
        c0011ak.bu = i5;
        AbstractC0045br.F.addElement(c0011ak);
    }

    private static void du() {
        bf = new int[5];
        bf[0] = (61 ^ 116) & ((22 ^ 95) ^ (-1));
        bf[1] = " ".length();
        bf[2] = (((40 + 157) - 39) + 3) ^ (((72 + 110) - 108) + 96);
        bf[3] = "   ".length();
        bf[4] = (-4699) & 574929626;
    }

    @Override // nro.AbstractC0045br
    public final void Z() {
        this.bH += (bf[1] ^ dR) ^ dR;
        if (this.bH >= this.f156a.a.length) {
            this.e = (short) (this.e - ((bf[1] ^ dR) ^ dR));
            if (this.e <= 0) {
                AbstractC0045br.F.removeElement(this);
            } else {
                this.bH = (bf[0] ^ dR) ^ dR;
            }
        }
        if (C0073cs.ih % ((bf[2] ^ dR) ^ dR) != 0 || this.d == null || this.d == C0059ce.m206c() || C0075cu.Z.contains(this.d)) {
            return;
        }
        AbstractC0045br.F.removeElement(this);
    }

    static {
        du();
        dR = bf[4];
    }

    public static void b(int i, int i2, int i3, int i4) {
        C0011ak c0011ak = new C0011ak();
        c0011ak.f156a = C0075cu.f364a[i - ((bf[1] ^ dR) ^ dR)];
        c0011ak.bB = i2;
        c0011ak.bF = i3;
        c0011ak.e = (short) i4;
        AbstractC0045br.F.addElement(c0011ak);
    }
}
