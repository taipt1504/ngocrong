package nro;

import javax.microedition.lcdui.Image;

/* JADX INFO: renamed from: nro.ax, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/ax.class */
public final class C0024ax extends aB implements InterfaceC0076cv {
    public static Image y;
    public short h;
    public short i;

    /* JADX INFO: renamed from: bu, reason: collision with other field name */
    private static int[] f176bu;
    public static Image H;
    public boolean bx;
    public int[] bv;
    public static C0024ax a;
    public long ac;
    public byte L;
    public long Z;
    public static final int et;
    public int[] bw;
    public boolean by;
    public int dM;
    public int dq;
    public int bu = (f176bu[0] ^ et) ^ et;
    public int dO = (f176bu[1] ^ et) ^ et;
    public int[] bd = new int[this.dO];
    public int[] bb = new int[this.dO];

    static {
        en();
        H = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u0014\u001a\u001c\u001d\u000b\u0015;\r\u001b\u001fF\u0005\u0000\u0000"));
        y = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\u0013\t\u0010\u001c\b\t\u0018@\u0017\u0006\u0002"));
        et = f176bu[22];
    }

    private static void en() {
        f176bu = new int[23];
        f176bu[0] = 11 ^ 14;
        f176bu[1] = (((50 + 98) - 144) + 132) ^ (((26 + 84) - 107) + 153);
        f176bu[2] = "  ".length() & ("  ".length() ^ (-1));
        f176bu[3] = " ".length();
        f176bu[4] = (-((-18171) & 24571)) & (-1) & 3063295;
        f176bu[5] = (-((-24189) & 32637)) & (-1) & 14811102;
        f176bu[6] = (-257) & 11141119;
        f176bu[7] = (68 ^ 114) ^ (95 ^ 99);
        f176bu[8] = "  ".length();
        f176bu[9] = (((120 + 167) - 256) + 165) ^ (((88 + 30) - (-2)) + 20);
        f176bu[10] = (142 ^ 170) ^ (209 ^ 170);
        f176bu[11] = 141 ^ 138;
        f176bu[12] = "   ".length();
        f176bu[13] = ((69 + 9) - (-51)) + 15;
        f176bu[14] = (137 ^ 185) ^ (((72 + 89) - 124) + 90);
        f176bu[15] = (-4097) & 14939107;
        f176bu[16] = (-513) & 7536639;
        f176bu[17] = (((98 + 3) - (-24)) + 50) ^ (((77 + 166) - 207) + 153);
        f176bu[18] = -(5 ^ 17);
        f176bu[19] = (((87 + 12) - 66) + 190) ^ (((39 + 79) - 18) + 43);
        f176bu[20] = (101 ^ 39) ^ (231 ^ 188);
        f176bu[21] = 60 ^ 34;
        f176bu[22] = (-((-515) & 22394)) & (-521) & 574947327;
    }

    public C0024ax() {
        for (int i = (f176bu[2] ^ et) ^ et; i < this.dO; i++) {
            this.bd[i] = C0007ag.e((f176bu[2] ^ et) ^ et, C0073cs.cl);
            this.bb[i] = i * (C0073cs.dj / this.dO);
        }
        this.bw = new int[this.dO];
        this.bv = new int[this.dO];
        for (int i2 = (f176bu[2] ^ et) ^ et; i2 < this.dO; i2++) {
            this.bw[i2] = C0007ag.e((f176bu[2] ^ et) ^ et, C0073cs.cl);
            this.bv[i2] = i2 * (C0073cs.dj / this.dO);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.InterfaceC0076cv
    public final void a(int i, Object obj) {
        if (i == ((f176bu[3] ^ et) ^ et)) {
            C0073cs.a(aM.eT, new C0063ci(aM.fU, this, (f176bu[8] ^ et) ^ et, (Object) null), new C0063ci(aM.cT, this, (f176bu[12] ^ et) ^ et, (Object) null));
        }
        if (i == ((f176bu[8] ^ et) ^ et) && C0059ce.m206c().E() > 0) {
            this.by = (f176bu[3] ^ et) ^ et;
            C0073cs.dg();
            this.y = null;
        }
        if (i == ((f176bu[12] ^ et) ^ et)) {
            C0073cs.dg();
        }
    }

    @Override // nro.aB
    public final void dj() {
        super.dj();
    }

    public static C0024ax a() {
        if (a == null) {
            a = new C0024ax();
        }
        return a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.aB
    public final void bZ() {
        if (this.L != 0) {
            this.dM += (f176bu[8] ^ et) ^ et;
        } else if (!this.by) {
            this.dM = ((C0073cs.cl / ((f176bu[8] ^ et) ^ et)) * this.h) / this.i;
        }
        C0064cj.bj = (f176bu[2] ^ et) ^ et;
        this.dq = ((((((C0073cs.cl / ((f176bu[8] ^ et) ^ et)) + this.dq) / ((f176bu[8] ^ et) ^ et)) + this.dq) / ((f176bu[8] ^ et) ^ et)) + this.dq) / ((f176bu[8] ^ et) ^ et);
        if (this.L == ((f176bu[3] ^ et) ^ et)) {
            this.dq = (f176bu[2] ^ et) ^ et;
        }
        for (int i = (f176bu[2] ^ et) ^ et; i < this.dO; i++) {
            int[] iArr = this.bd;
            int i2 = i;
            iArr[i2] = iArr[i2] - (this.bu / ((f176bu[8] ^ et) ^ et));
            if (this.bd[i] < ((f176bu[18] ^ et) ^ et)) {
                this.bd[i] = C0073cs.cl;
            }
        }
        for (int i3 = (f176bu[2] ^ et) ^ et; i3 < this.dO; i3++) {
            int[] iArr2 = this.bw;
            int i4 = i3;
            iArr2[i4] = iArr2[i4] - this.bu;
            if (this.bw[i3] < ((f176bu[18] ^ et) ^ et)) {
                this.bw[i3] = C0073cs.cl;
            }
        }
        if (C0073cs.ih % ((f176bu[12] ^ et) ^ et) == 0) {
            this.bu += this.by ? (f176bu[8] ^ et) ^ et : (f176bu[3] ^ et) ^ et;
        }
        if (this.bu > (this.by ? (f176bu[19] ^ et) ^ et : (f176bu[20] ^ et) ^ et)) {
            this.bu = this.by ? (f176bu[19] ^ et) ^ et : (f176bu[20] ^ et) ^ et;
        }
        this.ac = System.currentTimeMillis();
        if (this.ac - this.Z >= 1000) {
            this.h = (short) (this.h + ((f176bu[3] ^ et) ^ et));
            this.Z = this.ac;
        }
        if (this.by) {
            this.dM += (f176bu[12] ^ et) ^ et;
        }
        if (this.dM >= (C0073cs.cl / ((f176bu[8] ^ et) ^ et)) + ((f176bu[21] ^ et) ^ et) && !this.bx) {
            this.bx = (f176bu[3] ^ et) ^ et;
            C0014an.a().dH();
        }
        super.bZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nro.aB
    public final void cv() {
        this.by = (f176bu[2] ^ et) ^ et;
        this.bx = (f176bu[2] ^ et) ^ et;
        if (C0059ce.m206c().E() <= 0 || this.L != 0) {
            this.y = null;
        } else {
            this.y = new C0063ci(aM.dq, this, (f176bu[3] ^ et) ^ et, (Object) null);
        }
        this.dM = (f176bu[2] ^ et) ^ et;
        super.cv();
    }

    @Override // nro.aB
    public final void C(aA aAVar) {
        int i;
        int i2;
        int i3;
        int i4;
        aAVar.U(this.L == 0 ? (f176bu[2] ^ et) ^ et : (f176bu[4] ^ et) ^ et);
        aAVar.c((f176bu[2] ^ et) ^ et, (f176bu[2] ^ et) ^ et, C0073cs.cl, C0073cs.dj);
        for (int i5 = (f176bu[2] ^ et) ^ et; i5 < this.dO; i5++) {
            if (this.L == 0) {
                i3 = f176bu[5] ^ et;
                i4 = et;
            } else {
                i3 = f176bu[6] ^ et;
                i4 = et;
            }
            aAVar.U(i3 ^ i4);
            aAVar.c(this.bd[i5], this.bb[i5], (f176bu[7] ^ et) ^ et, (f176bu[8] ^ et) ^ et);
        }
        if (this.L == 0) {
            aAVar.b(H, (f176bu[2] ^ et) ^ et, (f176bu[2] ^ et) ^ et, (f176bu[9] ^ et) ^ et, (f176bu[10] ^ et) ^ et, (f176bu[11] ^ et) ^ et, this.dq + this.dM, C0073cs.dj / ((f176bu[8] ^ et) ^ et), (f176bu[12] ^ et) ^ et);
        }
        if (this.L == ((f176bu[3] ^ et) ^ et)) {
            aAVar.b(y, (f176bu[2] ^ et) ^ et, (f176bu[2] ^ et) ^ et, (f176bu[13] ^ et) ^ et, (f176bu[14] ^ et) ^ et, (f176bu[8] ^ et) ^ et, this.dq + this.dM, C0073cs.dj / ((f176bu[8] ^ et) ^ et), (f176bu[12] ^ et) ^ et);
        }
        for (int i6 = (f176bu[2] ^ et) ^ et; i6 < this.dO; i6++) {
            if (this.L == 0) {
                i = f176bu[15] ^ et;
                i2 = et;
            } else {
                i = f176bu[16] ^ et;
                i2 = et;
            }
            aAVar.U(i ^ i2);
            aAVar.c(this.bw[i6], this.bv[i6], (f176bu[17] ^ et) ^ et, (f176bu[12] ^ et) ^ et);
        }
        super.C(aAVar);
    }
}
