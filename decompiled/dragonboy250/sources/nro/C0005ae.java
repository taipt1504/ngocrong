package nro;

import javax.microedition.lcdui.Image;

/* JADX INFO: renamed from: nro.ae, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/ae.class */
public final class C0005ae {
    public int cu;
    public static Image j;
    public static Image s;
    public static final int dp;
    public C0063ci n;
    public String[] l;
    public int bV;
    private static int[] aQ;

    /* JADX INFO: renamed from: s, reason: collision with other field name */
    public static cT f146s;
    public int bF;
    public int dq;
    public static Image t;
    public int di;
    public static Image u;
    public int bH;
    public int bD;
    public boolean bh = (aQ[2] ^ dp) ^ dp;

    /* JADX INFO: renamed from: do, reason: not valid java name */
    public int f145do = (aQ[2] ^ dp) ^ dp;
    public boolean bf = (aQ[0] ^ dp) ^ dp;
    public boolean bg = (aQ[2] ^ dp) ^ dp;

    /* JADX WARN: Multi-variable type inference failed */
    public static void cv() {
        for (int i = (aQ[2] ^ dp) ^ dp; i < f146s.size(); i++) {
            C0005ae c0005ae = (C0005ae) f146s.elementAt(i);
            if (C0059ce.m206c().f287a != null && C0059ce.m206c().f287a.i == 0) {
                if (c0005ae.bF + c0005ae.cu < C0075cu.iR || c0005ae.bF > C0073cs.cl + C0075cu.iR || c0005ae.bD + c0005ae.di < C0075cu.iW || c0005ae.bD > C0073cs.dj + C0075cu.iW) {
                    c0005ae.bg = (aQ[0] ^ dp) ^ dp;
                } else {
                    c0005ae.bg = (aQ[2] ^ dp) ^ dp;
                }
            }
            if (C0059ce.m206c().f287a == null || (C0059ce.m206c().f287a != null && C0059ce.m206c().f287a.i != 0)) {
                if (c0005ae.bF + (c0005ae.cu / ((aQ[7] ^ dp) ^ dp)) < C0059ce.m206c().gV - ((aQ[1] ^ dp) ^ dp) || c0005ae.bF + (c0005ae.cu / ((aQ[7] ^ dp) ^ dp)) > C0059ce.m206c().gV + ((aQ[1] ^ dp) ^ dp) || c0005ae.bD + c0005ae.di < C0075cu.iW || c0005ae.bD > C0073cs.dj + C0075cu.iW) {
                    c0005ae.bg = (aQ[0] ^ dp) ^ dp;
                } else {
                    c0005ae.bg = (aQ[2] ^ dp) ^ dp;
                }
            }
            if (c0005ae.dq > 0) {
                c0005ae.dq -= (aQ[0] ^ dp) ^ dp;
                if (c0005ae.dq == 0 && c0005ae.n != null) {
                    c0005ae.n.gW();
                }
            }
            if (c0005ae.bh) {
                if (C0059ce.m206c().f287a != null) {
                    if (C0059ce.m206c().f287a.i == 0) {
                        if (C0059ce.m206c().f287a.bC == 0) {
                            c0005ae.bf = (aQ[2] ^ dp) ^ dp;
                        }
                        if (C0059ce.m206c().f287a.bC == ((aQ[0] ^ dp) ^ dp)) {
                            c0005ae.bf = (aQ[0] ^ dp) ^ dp;
                        }
                        if (C0059ce.m206c().f287a.bC > ((aQ[0] ^ dp) ^ dp) && C0059ce.m206c().f287a.bC < ((aQ[12] ^ dp) ^ dp)) {
                            c0005ae.bf = (aQ[2] ^ dp) ^ dp;
                        }
                    } else if (!c0005ae.bf) {
                        c0005ae.f145do += (aQ[0] ^ dp) ^ dp;
                        if (c0005ae.f145do == ((aQ[16] ^ dp) ^ dp)) {
                            c0005ae.bf = (aQ[0] ^ dp) ^ dp;
                        }
                    }
                } else if (!c0005ae.bf) {
                    bX.bi = (aQ[2] ^ dp) ^ dp;
                    c0005ae.f145do += (aQ[0] ^ dp) ^ dp;
                    if (c0005ae.f145do == ((aQ[16] ^ dp) ^ dp)) {
                        c0005ae.bf = (aQ[0] ^ dp) ^ dp;
                        bX.bi = (aQ[0] ^ dp) ^ dp;
                    }
                }
            }
        }
    }

    public static void a(aA aAVar, int i, int i2, int i3, int i4, int i5, boolean z) {
        if (!z) {
            aAVar.U((aQ[2] ^ dp) ^ dp);
            aAVar.c(i + ((aQ[12] ^ dp) ^ dp), i2, (i3 - ((aQ[14] ^ dp) ^ dp)) + ((aQ[0] ^ dp) ^ dp), i4);
            aAVar.c(i, i2 + ((aQ[12] ^ dp) ^ dp), i3, (i4 - ((aQ[9] ^ dp) ^ dp)) + ((aQ[0] ^ dp) ^ dp));
            aAVar.U(i5);
            aAVar.c(i + ((aQ[12] ^ dp) ^ dp), i2 + ((aQ[0] ^ dp) ^ dp), i3 - ((aQ[9] ^ dp) ^ dp), i4 - ((aQ[7] ^ dp) ^ dp));
            aAVar.c(i + ((aQ[0] ^ dp) ^ dp), i2 + ((aQ[12] ^ dp) ^ dp), i3 - ((aQ[7] ^ dp) ^ dp), i4 - ((aQ[9] ^ dp) ^ dp));
            aAVar.b(s, (aQ[2] ^ dp) ^ dp, (aQ[2] ^ dp) ^ dp, (aQ[6] ^ dp) ^ dp, (aQ[12] ^ dp) ^ dp, (aQ[2] ^ dp) ^ dp, i, i2, (aQ[2] ^ dp) ^ dp);
            aAVar.b(s, (aQ[2] ^ dp) ^ dp, (aQ[2] ^ dp) ^ dp, (aQ[6] ^ dp) ^ dp, (aQ[12] ^ dp) ^ dp, (aQ[7] ^ dp) ^ dp, (i + i3) - ((aQ[6] ^ dp) ^ dp), i2, (aQ[2] ^ dp) ^ dp);
            aAVar.b(s, (aQ[2] ^ dp) ^ dp, (aQ[2] ^ dp) ^ dp, (aQ[6] ^ dp) ^ dp, (aQ[12] ^ dp) ^ dp, (aQ[12] ^ dp) ^ dp, i, (i2 + i4) - ((aQ[6] ^ dp) ^ dp), (aQ[2] ^ dp) ^ dp);
            aAVar.b(s, (aQ[2] ^ dp) ^ dp, (aQ[2] ^ dp) ^ dp, (aQ[6] ^ dp) ^ dp, (aQ[12] ^ dp) ^ dp, (aQ[15] ^ dp) ^ dp, (i + i3) - ((aQ[6] ^ dp) ^ dp), (i2 + i4) - ((aQ[12] ^ dp) ^ dp), (aQ[2] ^ dp) ^ dp);
            return;
        }
        Image image = i5 == ((aQ[0] ^ dp) ^ dp) ? j : t;
        aAVar.b(image, (aQ[2] ^ dp) ^ dp, (aQ[2] ^ dp) ^ dp, (aQ[3] ^ dp) ^ dp, (aQ[3] ^ dp) ^ dp, (aQ[2] ^ dp) ^ dp, i, i2, (aQ[2] ^ dp) ^ dp);
        aAVar.b(image, (aQ[2] ^ dp) ^ dp, (aQ[13] ^ dp) ^ dp, (aQ[3] ^ dp) ^ dp, (aQ[3] ^ dp) ^ dp, (aQ[2] ^ dp) ^ dp, (i + i3) - ((aQ[3] ^ dp) ^ dp), i2, (aQ[2] ^ dp) ^ dp);
        aAVar.b(image, (aQ[2] ^ dp) ^ dp, (aQ[16] ^ dp) ^ dp, (aQ[3] ^ dp) ^ dp, (aQ[3] ^ dp) ^ dp, (aQ[2] ^ dp) ^ dp, i, (i2 + i4) - ((aQ[3] ^ dp) ^ dp), (aQ[2] ^ dp) ^ dp);
        aAVar.b(image, (aQ[2] ^ dp) ^ dp, (aQ[17] ^ dp) ^ dp, (aQ[3] ^ dp) ^ dp, (aQ[3] ^ dp) ^ dp, (aQ[2] ^ dp) ^ dp, (i + i3) - ((aQ[3] ^ dp) ^ dp), (i2 + i4) - ((aQ[3] ^ dp) ^ dp), (aQ[2] ^ dp) ^ dp);
        int i6 = (i3 - ((aQ[13] ^ dp) ^ dp)) % ((aQ[3] ^ dp) ^ dp) == 0 ? (i3 - ((aQ[13] ^ dp) ^ dp)) / ((aQ[3] ^ dp) ^ dp) : ((i3 - ((aQ[13] ^ dp) ^ dp)) / ((aQ[3] ^ dp) ^ dp)) + ((aQ[0] ^ dp) ^ dp);
        int i7 = (i4 - ((aQ[13] ^ dp) ^ dp)) % ((aQ[3] ^ dp) ^ dp) == 0 ? (i4 - ((aQ[13] ^ dp) ^ dp)) / ((aQ[3] ^ dp) ^ dp) : ((i4 - ((aQ[13] ^ dp) ^ dp)) / ((aQ[3] ^ dp) ^ dp)) + ((aQ[0] ^ dp) ^ dp);
        for (int i8 = (aQ[2] ^ dp) ^ dp; i8 < i6; i8++) {
            aAVar.b(image, (aQ[2] ^ dp) ^ dp, (aQ[3] ^ dp) ^ dp, (aQ[3] ^ dp) ^ dp, (aQ[3] ^ dp) ^ dp, (aQ[2] ^ dp) ^ dp, i + ((aQ[3] ^ dp) ^ dp) + (i8 * ((aQ[3] ^ dp) ^ dp)), i2, (aQ[2] ^ dp) ^ dp);
        }
        for (int i9 = (aQ[2] ^ dp) ^ dp; i9 < i7; i9++) {
            aAVar.b(image, (aQ[2] ^ dp) ^ dp, (aQ[11] ^ dp) ^ dp, (aQ[3] ^ dp) ^ dp, (aQ[3] ^ dp) ^ dp, (aQ[2] ^ dp) ^ dp, i, i2 + ((aQ[3] ^ dp) ^ dp) + (i9 * ((aQ[3] ^ dp) ^ dp)), (aQ[2] ^ dp) ^ dp);
        }
        for (int i10 = (aQ[2] ^ dp) ^ dp; i10 < i6; i10++) {
            aAVar.b(image, (aQ[2] ^ dp) ^ dp, (aQ[4] ^ dp) ^ dp, (aQ[3] ^ dp) ^ dp, (aQ[3] ^ dp) ^ dp, (aQ[2] ^ dp) ^ dp, i + ((aQ[3] ^ dp) ^ dp) + (i10 * ((aQ[3] ^ dp) ^ dp)), (i2 + i4) - ((aQ[3] ^ dp) ^ dp), (aQ[2] ^ dp) ^ dp);
        }
        for (int i11 = (aQ[2] ^ dp) ^ dp; i11 < i7; i11++) {
            aAVar.b(image, (aQ[2] ^ dp) ^ dp, (aQ[18] ^ dp) ^ dp, (aQ[3] ^ dp) ^ dp, (aQ[3] ^ dp) ^ dp, (aQ[2] ^ dp) ^ dp, (i + i3) - ((aQ[3] ^ dp) ^ dp), i2 + ((aQ[3] ^ dp) ^ dp) + (i11 * ((aQ[3] ^ dp) ^ dp)), (aQ[2] ^ dp) ^ dp);
        }
        aAVar.U(i5 == ((aQ[0] ^ dp) ^ dp) ? (aQ[19] ^ dp) ^ dp : (aQ[20] ^ dp) ^ dp);
        aAVar.c(i + ((aQ[3] ^ dp) ^ dp), i2 + ((aQ[3] ^ dp) ^ dp), i3 - ((aQ[13] ^ dp) ^ dp), i4 - ((aQ[13] ^ dp) ^ dp));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0005ae(String str, int i, int i2) {
        this.bH = (aQ[1] ^ dp) ^ dp;
        if (str.length() < ((aQ[3] ^ dp) ^ dp)) {
            this.bH = (aQ[4] ^ dp) ^ dp;
        }
        if (C0073cs.cl == ((aQ[5] ^ dp) ^ dp)) {
            this.bH = (aQ[5] ^ dp) ^ dp;
        }
        this.l = C0026az.a.a(str, this.bH - ((aQ[3] ^ dp) ^ dp));
        this.bV = (aQ[6] ^ dp) ^ dp;
        this.bF = (i - (this.bH / ((aQ[7] ^ dp) ^ dp))) - ((aQ[0] ^ dp) ^ dp);
        this.bD = (((i2 - ((aQ[8] ^ dp) ^ dp)) + this.bV) - (this.l.length * ((aQ[9] ^ dp) ^ dp))) - ((aQ[3] ^ dp) ^ dp);
        this.cu = this.bH + ((aQ[7] ^ dp) ^ dp);
        this.di = ((this.l.length + ((aQ[0] ^ dp) ^ dp)) * ((aQ[9] ^ dp) ^ dp)) + ((aQ[0] ^ dp) ^ dp);
        while (this.cu % ((aQ[3] ^ dp) ^ dp) != 0) {
            this.cu += (aQ[0] ^ dp) ^ dp;
        }
        while (this.di % ((aQ[3] ^ dp) ^ dp) != 0) {
            this.di += (aQ[0] ^ dp) ^ dp;
        }
        if (i >= 0 && i <= ((aQ[10] ^ dp) ^ dp)) {
            this.bF += (this.cu / ((aQ[7] ^ dp) ^ dp)) + ((aQ[11] ^ dp) ^ dp);
        }
        if (i <= C0023aw.bC * ((aQ[10] ^ dp) ^ dp) && i >= (C0023aw.bC * ((aQ[10] ^ dp) ^ dp)) - ((aQ[10] ^ dp) ^ dp)) {
            this.bF -= (this.cu / ((aQ[7] ^ dp) ^ dp)) + ((aQ[12] ^ dp) ^ dp);
        }
        while (this.bF <= ((aQ[11] ^ dp) ^ dp)) {
            this.bF += (aQ[7] ^ dp) ^ dp;
        }
        while (this.bF + this.cu >= (C0023aw.bC * ((aQ[10] ^ dp) ^ dp)) - ((aQ[11] ^ dp) ^ dp)) {
            this.bF -= (aQ[7] ^ dp) ^ dp;
        }
    }

    public final void a(String[] strArr, int i, int i2) {
        this.bH = (aQ[2] ^ dp) ^ dp;
        for (int i3 = (aQ[2] ^ dp) ^ dp; i3 < strArr.length; i3++) {
            if (this.bH < C0026az.a.d(strArr[i3])) {
                this.bH = C0026az.a.d(strArr[i3]);
            }
        }
        this.bH += (aQ[13] ^ dp) ^ dp;
        this.l = strArr;
        this.bV = (aQ[6] ^ dp) ^ dp;
        this.bF = (i - (this.bH / ((aQ[7] ^ dp) ^ dp))) - ((aQ[0] ^ dp) ^ dp);
        this.bD = (((i2 - ((aQ[8] ^ dp) ^ dp)) + this.bV) - (this.l.length * ((aQ[9] ^ dp) ^ dp))) - ((aQ[3] ^ dp) ^ dp);
        this.cu = this.bH + ((aQ[7] ^ dp) ^ dp);
        this.di = ((this.l.length + ((aQ[0] ^ dp) ^ dp)) * ((aQ[9] ^ dp) ^ dp)) + ((aQ[0] ^ dp) ^ dp);
        while (this.cu % ((aQ[3] ^ dp) ^ dp) != 0) {
            this.cu += (aQ[0] ^ dp) ^ dp;
        }
        while (this.di % ((aQ[3] ^ dp) ^ dp) != 0) {
            this.di += (aQ[0] ^ dp) ^ dp;
        }
        if (i >= 0 && i <= ((aQ[10] ^ dp) ^ dp)) {
            this.bF += (this.cu / ((aQ[7] ^ dp) ^ dp)) + ((aQ[11] ^ dp) ^ dp);
        }
        if (i <= C0023aw.bC * ((aQ[10] ^ dp) ^ dp) && i >= (C0023aw.bC * ((aQ[10] ^ dp) ^ dp)) - ((aQ[10] ^ dp) ^ dp)) {
            this.bF -= (this.cu / ((aQ[7] ^ dp) ^ dp)) + ((aQ[12] ^ dp) ^ dp);
        }
        while (this.bF <= ((aQ[11] ^ dp) ^ dp)) {
            this.bF += (aQ[7] ^ dp) ^ dp;
        }
        while (this.bF + this.cu >= (C0023aw.bC * ((aQ[10] ^ dp) ^ dp)) - ((aQ[11] ^ dp) ^ dp)) {
            this.bF -= (aQ[7] ^ dp) ^ dp;
        }
    }

    public static void C(aA aAVar) {
        for (int i = (aQ[2] ^ dp) ^ dp; i < f146s.size(); i++) {
            C0005ae c0005ae = (C0005ae) f146s.elementAt(i);
            if (c0005ae.bf && c0005ae.l != null && aE.c == null && !c0005ae.bg) {
                if (bQ.bB == ((aQ[0] ^ dp) ^ dp)) {
                    int i2 = c0005ae.bF;
                    int i3 = c0005ae.bD - C0073cs.cF;
                    aAVar.e(i2, i3, c0005ae.cu, c0005ae.di);
                    aAVar.a(u, i2, i3, (aQ[2] ^ dp) ^ dp);
                    if (c0005ae.cu > ((aQ[17] ^ dp) ^ dp)) {
                        aAVar.a(u, i2 + ((aQ[17] ^ dp) ^ dp), i3, (aQ[2] ^ dp) ^ dp);
                    }
                    if (c0005ae.di > ((aQ[11] ^ dp) ^ dp)) {
                        aAVar.a(u, i2, i3 + ((aQ[11] ^ dp) ^ dp), (aQ[2] ^ dp) ^ dp);
                        if (c0005ae.cu > ((aQ[17] ^ dp) ^ dp)) {
                            aAVar.a(u, i2 + ((aQ[17] ^ dp) ^ dp), i3 + ((aQ[11] ^ dp) ^ dp), (aQ[2] ^ dp) ^ dp);
                        }
                    }
                    aAVar.e(C0075cu.iR, C0075cu.iW, C0073cs.cl, C0073cs.dj);
                } else {
                    int i4 = c0005ae.bD - C0073cs.cF;
                    int i5 = c0005ae.dq != 0 ? (aQ[0] ^ dp) ^ dp : (aQ[2] ^ dp) ^ dp;
                    int i6 = c0005ae.di;
                    int i7 = c0005ae.cu;
                    int i8 = c0005ae.bF;
                    if (i5 != 0) {
                        aAVar.b(i8, i4, i7, i6, (aQ[21] ^ dp) ^ dp);
                    } else {
                        aAVar.b(i8, i4, i7, i6, (aQ[2] ^ dp) ^ dp);
                    }
                }
                for (int i9 = (aQ[2] ^ dp) ^ dp; i9 < c0005ae.l.length; i9++) {
                    (c0005ae.dq == 0 ? C0026az.u : C0026az.t).b(aAVar, c0005ae.l[i9], c0005ae.bF + (c0005ae.cu / ((aQ[7] ^ dp) ^ dp)), ((c0005ae.bD + ((c0005ae.di / ((aQ[7] ^ dp) ^ dp)) - ((c0005ae.l.length * ((aQ[9] ^ dp) ^ dp)) / ((aQ[7] ^ dp) ^ dp)))) + (i9 * ((aQ[9] ^ dp) ^ dp))) - C0073cs.cF, (aQ[7] ^ dp) ^ dp);
                }
            }
        }
    }

    public final void q(int i) {
        this.dq = (aQ[3] ^ dp) ^ dp;
    }

    static {
        dn();
        f146s = new cT(Y.b("\u001e%\u0001\u0017\u001d\u0015\u0001"));
        dp = aQ[22];
    }

    public static void Z() {
        if (s == null) {
            s = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u0010\u000b[[\u001e\t\u000f"));
        }
        if (t == null) {
            t = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u001b\u0002\u000f%\u0001\u0017\u001d\u0015\\\u001f\u0006\u0012"));
        }
        if (j == null) {
            j = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u001b\u0002\u000f%\u0001\u0017\u001d\u0015@A\u0018\u001b\t"));
        }
        if (u == null && bQ.bB == ((aQ[0] ^ dp) ^ dp)) {
            u = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\u0017\u0007\u0017\u0006\u000e\u0004[\u001e\t\u000f"));
        }
    }

    private static void dn() {
        aQ = new int[23];
        aQ[0] = " ".length();
        aQ[1] = (((132 + 222) - 152) + 34) ^ (((79 + 29) - 77) + 105);
        aQ[2] = ((123 ^ 8) ^ (185 ^ 130)) & (((45 ^ 52) ^ (52 ^ 101)) ^ (-" ".length()));
        aQ[3] = (((55 + 151) - 81) + 37) ^ (((46 + 51) - 0) + 71);
        aQ[4] = (123 ^ 118) ^ (39 ^ 22);
        aQ[5] = ((83 + 24) - 21) + 42;
        aQ[6] = (((159 + 187) - 343) + 195) ^ (((94 + 81) - 72) + 90);
        aQ[7] = "  ".length();
        aQ[8] = (((178 + 6) - 132) + 152) ^ (((5 + 44) - (-93)) + 53);
        aQ[9] = (((1 + 72) - (-106)) + 26) ^ (((187 + 187) - 291) + 110);
        aQ[10] = (33 ^ 59) ^ "  ".length();
        aQ[11] = (((184 + 52) - 129) + 78) ^ (((139 + 70) - 169) + 127);
        aQ[12] = (207 ^ 148) ^ (115 ^ 46);
        aQ[13] = 105 ^ 125;
        aQ[14] = 97 ^ 111;
        aQ[15] = "   ".length();
        aQ[16] = (20 ^ 122) ^ (201 ^ 149);
        aQ[17] = 80 ^ 22;
        aQ[18] = 101 ^ 77;
        aQ[19] = (-((-6609) & 7642)) & (-515) & 12054203;
        aQ[20] = (-2561) & 16773063;
        aQ[21] = (-" ".length()) & (-1) & 16777215;
        aQ[22] = (-17165) & 574942092;
    }

    public static void a(C0005ae c0005ae) {
        f146s.addElement(c0005ae);
    }
}
