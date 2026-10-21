package nro;

/* JADX INFO: renamed from: nro.ay, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/ay.class */
public final class C0025ay implements InterfaceC0076cv {
    public short j;
    private static int[] bx;
    public boolean bz;
    public short k;
    public short l;
    public boolean bA;
    public C0005ae a;
    public short m;
    public static final int eu;

    private static void eo() {
        bx = new int[17];
        bx[0] = 131 ^ 150;
        bx[1] = (50 ^ 27) ^ (4 ^ 59);
        bx[2] = 77 ^ 90;
        bx[3] = (((76 + 98) - 121) + 74) ^ (83 ^ 52);
        bx[4] = (188 ^ 160) ^ (62 ^ 37);
        bx[5] = " ".length();
        bx[6] = 1 ^ 15;
        bx[7] = "  ".length();
        bx[8] = 73 ^ 102;
        bx[9] = (71 ^ 15) & ((192 ^ 136) ^ (-1));
        bx[10] = 145 ^ 129;
        bx[11] = -(52 ^ 20);
        bx[12] = ((97 + 67) - 74) + 60;
        bx[13] = (150 ^ 173) ^ (223 ^ 128);
        bx[14] = (((51 + 64) - 102) + 123) ^ (((87 + 44) - 25) + 78);
        bx[15] = -" ".length();
        bx[16] = (-5399) & 574930326;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.InterfaceC0076cv
    public final void a(int i, Object obj) {
        switch (i) {
            case 1:
                int i2 = (this.j + this.m) / ((bx[7] ^ eu) ^ eu);
                int i3 = this.l;
                if (this.l > this.k + ((bx[3] ^ eu) ^ eu)) {
                    i3 = (this.k + this.l) / ((bx[7] ^ eu) ^ eu);
                }
                C0075cu.m227a().iT = (bx[9] ^ eu) ^ eu;
                C0059ce.m206c().f232a = new cR(i2, i3);
                C0059ce.m206c().f275bU = C0059ce.m206c().gV - C0059ce.m206c().f232a.bC > 0 ? (bx[15] ^ eu) ^ eu : (bx[5] ^ eu) ^ eu;
                C0014an.a().dJ();
                break;
            case 2:
                C0075cu.m227a().iT = (bx[9] ^ eu) ^ eu;
                if (C0059ce.m206c().b() != null) {
                    C0014an.a().dJ();
                    cB.Z();
                    C0014an.a().dQ();
                    C0059ce.ca = (bx[5] ^ eu) ^ eu;
                } else if (C0059ce.m206c().c() == null) {
                    C0059ce.m206c().f232a = new cR((this.j + this.m) / ((bx[7] ^ eu) ^ eu), this.l);
                    C0059ce.m206c().f275bU = C0059ce.m206c().gV - C0059ce.m206c().f232a.bC > 0 ? (bx[15] ^ eu) ^ eu : (bx[5] ^ eu) ^ eu;
                    C0059ce.m206c().H = new C0063ci((String) null, this, (bx[7] ^ eu) ^ eu, (Object) null);
                } else {
                    C0014an.a().dJ();
                    C0014an.a().dD();
                    C0059ce.cs = (bx[5] ^ eu) ^ eu;
                    C0059ce.ca = (bx[5] ^ eu) ^ eu;
                    C0073cs.cu();
                    C0073cs.cE();
                    cB.Z();
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0025ay(short s, short s2, short s3, short s4, boolean z, boolean z2, String str) {
        this.j = s;
        this.k = s2;
        this.m = s3;
        this.l = s4;
        String strC = C0007ag.c(str);
        this.bA = z;
        this.bz = z2;
        if ((C0023aw.f175h == ((bx[0] ^ eu) ^ eu) || C0023aw.f175h == ((bx[1] ^ eu) ^ eu) || C0023aw.f175h == ((bx[2] ^ eu) ^ eu)) && this.j >= 0 && this.j <= ((bx[3] ^ eu) ^ eu)) {
            return;
        }
        if (((C0023aw.f175h != 0 || C0059ce.m206c().ht == 0) && ((C0023aw.f175h != ((bx[4] ^ eu) ^ eu) || C0059ce.m206c().ht == ((bx[5] ^ eu) ^ eu)) && (C0023aw.f175h != ((bx[6] ^ eu) ^ eu) || C0059ce.m206c().ht == ((bx[7] ^ eu) ^ eu)))) || !z2) {
            if (C0023aw.o() || C0023aw.f175h == ((bx[8] ^ eu) ^ eu)) {
                if (s2 <= ((bx[12] ^ eu) ^ eu) || !C0023aw.o()) {
                    this.a = new C0005ae(strC, s + ((s3 - s) / ((bx[7] ^ eu) ^ eu)), s4 - (s > ((bx[13] ^ eu) ^ eu) ? (bx[3] ^ eu) ^ eu : (bx[14] ^ eu) ^ eu));
                    this.a.n = new C0063ci((String) null, this, (bx[5] ^ eu) ^ eu, this);
                    this.a.bh = (bx[5] ^ eu) ^ eu;
                    this.a.bf = (bx[9] ^ eu) ^ eu;
                    C0005ae.a(this.a);
                    C0023aw.w.addElement(this);
                    return;
                }
                return;
            }
            if (z || z2) {
                if (C0023aw.j()) {
                    this.a = new C0005ae(strC, s, s2 - ((bx[10] ^ eu) ^ eu));
                } else {
                    this.a = new C0005ae(strC, (short) (s + ((s3 - s) / ((bx[7] ^ eu) ^ eu))), s2 - (s2 != 0 ? (bx[10] ^ eu) ^ eu : (bx[11] ^ eu) ^ eu));
                }
                this.a.n = new C0063ci((String) null, this, (bx[7] ^ eu) ^ eu, this);
                this.a.bh = (bx[5] ^ eu) ^ eu;
                this.a.bf = (bx[9] ^ eu) ^ eu;
                C0005ae.a(this.a);
            } else {
                this.a = new C0005ae(strC, s, s2 - ((bx[3] ^ eu) ^ eu));
                this.a.n = new C0063ci((String) null, this, (bx[5] ^ eu) ^ eu, this);
                this.a.bh = (bx[5] ^ eu) ^ eu;
                this.a.bf = (bx[9] ^ eu) ^ eu;
                C0005ae.a(this.a);
            }
            C0023aw.w.addElement(this);
        }
    }

    static {
        eo();
        eu = bx[16];
    }
}
