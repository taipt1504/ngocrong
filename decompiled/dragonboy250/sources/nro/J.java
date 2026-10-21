package nro;

/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/J.class */
public class J {
    public int bb;
    public long Q;
    public int bc;
    public int[] X;
    public static final int bd;
    public static int[] o;
    public static int[] i;
    public static int[] r;
    public int be;
    public int bf;
    private static int[] Y;

    public C0025ay a() {
        return a((Y[0] ^ bd) ^ bd);
    }

    public J(int i2, int i3, int[] iArr) {
        this(i2, i3, iArr, (Y[0] ^ bd) ^ bd);
    }

    public static void be() {
        i((Y[0] ^ bd) ^ bd);
    }

    public static void i(int i2) {
        bk();
        switch (i2) {
            case 0:
                if (i[(Y[0] ^ bd) ^ bd] == 0 || i[(Y[3] ^ bd) ^ bd] == 0) {
                    E.a((Y[4] ^ bd) ^ bd, m11a((Y[4] ^ bd) ^ bd));
                } else {
                    E.a(i[(Y[0] ^ bd) ^ bd], i[(Y[3] ^ bd) ^ bd]);
                }
                break;
            case 1:
                if (o[(Y[0] ^ bd) ^ bd] == 0 || o[(Y[3] ^ bd) ^ bd] == 0) {
                    E.a(C0023aw.eq - ((Y[4] ^ bd) ^ bd), m11a(C0023aw.eq - ((Y[4] ^ bd) ^ bd)));
                } else {
                    E.a(o[(Y[0] ^ bd) ^ bd], o[(Y[3] ^ bd) ^ bd]);
                }
                break;
            case 2:
                if (r[(Y[0] ^ bd) ^ bd] == 0 || r[(Y[3] ^ bd) ^ bd] == 0) {
                    E.a(C0023aw.eq / ((Y[6] ^ bd) ^ bd), m11a(C0023aw.eq / ((Y[6] ^ bd) ^ bd)));
                } else {
                    E.a(r[(Y[0] ^ bd) ^ bd], r[(Y[3] ^ bd) ^ bd]);
                }
                break;
        }
        if (C0023aw.f175h == ((Y[9] ^ bd) ^ bd) || C0023aw.f175h == ((Y[10] ^ bd) ^ bd) || C0023aw.f175h == 0) {
            C0014an.a().dQ();
        } else {
            C0014an.a().dD();
        }
    }

    public String a(C0005ae c0005ae) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = (Y[0] ^ bd) ^ bd; i2 < c0005ae.l.length; i2++) {
            stringBuffer.append(c0005ae.l[i2]).append(Y.b("H"));
        }
        return stringBuffer.toString().trim();
    }

    public C0025ay a(int i2) {
        String strTrim = m10a().toLowerCase().trim();
        C0025ay c0025ay = null;
        C0025ay c0025ay2 = null;
        for (int i3 = (Y[0] ^ bd) ^ bd; i3 < C0023aw.w.size(); i3++) {
            C0025ay c0025ay3 = (C0025ay) C0023aw.w.elementAt(i3);
            String strTrim2 = a(c0025ay3.a).toLowerCase().trim();
            int i4 = (!strTrim.equals(strTrim2) && strTrim2.indexOf(strTrim) == ((Y[2] ^ bd) ^ bd) && strTrim.indexOf(strTrim2) == ((Y[2] ^ bd) ^ bd)) ? (Y[0] ^ bd) ^ bd : (Y[3] ^ bd) ^ bd;
            int i5 = (i2 == 0 || (i2 == ((Y[3] ^ bd) ^ bd) && c0025ay3.m < ((Y[4] ^ bd) ^ bd)) || ((i2 == ((Y[6] ^ bd) ^ bd) && c0025ay3.m > C0023aw.eq - ((Y[4] ^ bd) ^ bd)) || (i2 == ((Y[7] ^ bd) ^ bd) && c0025ay3.m >= ((Y[4] ^ bd) ^ bd) && c0025ay3.m <= C0023aw.eq - ((Y[4] ^ bd) ^ bd)))) ? (Y[3] ^ bd) ^ bd : (Y[0] ^ bd) ^ bd;
            if (i4 != 0 && i5 != 0) {
                return c0025ay3;
            }
            if (i4 != 0 && c0025ay == null) {
                c0025ay = c0025ay3;
            }
            if (i5 != 0 && c0025ay2 == null) {
                c0025ay2 = c0025ay3;
            }
        }
        return c0025ay != null ? c0025ay : c0025ay2;
    }

    public static void bf() {
        i((Y[3] ^ bd) ^ bd);
    }

    private static void bg() {
        Y = new int[16];
        Y[0] = (1 ^ 92) & ((111 ^ 50) ^ (-1));
        Y[1] = 153 ^ 157;
        Y[2] = -" ".length();
        Y[3] = " ".length();
        Y[4] = 146 ^ 174;
        Y[5] = 4 ^ 1;
        Y[6] = "  ".length();
        Y[7] = "   ".length();
        Y[8] = 70 ^ 110;
        Y[9] = 10 ^ 13;
        Y[10] = " ".length() ^ (65 ^ 78);
        Y[11] = 186 ^ 136;
        Y[12] = (((80 + 98) - 119) + 108) ^ (((149 + 163) - 268) + 141);
        Y[13] = 181 ^ 173;
        Y[14] = 35 ^ 44;
        Y[15] = (-5747) & 574930674;
    }

    public static void b(int i2, int i3) {
        E.a(i2, i3);
        C0059ce.m206c().hw = (Y[1] ^ bd) ^ bd;
    }

    public void bh() {
        int i2;
        if (this.X != null || this.bc != ((Y[2] ^ bd) ^ bd)) {
            if (this.bc == ((Y[2] ^ bd) ^ bd) || this.X == null || System.currentTimeMillis() - this.Q < 500) {
                return;
            }
            if (this.bf == 0) {
                C0014an.a().F(this.bc);
            }
            if (this.bf >= this.X.length) {
                this.bf = (Y[0] ^ bd) ^ bd;
                this.Q = System.currentTimeMillis() + 2000;
                return;
            } else {
                C0014an.a().a((short) this.bc, (byte) this.X[this.bf]);
                C0075cu.b.e(new StringBuffer().append(Y.b(";\u0010\u0002\u0002\u000b\u0011R\u0002\r\u001b\u001b]H")).append(this.X[this.bf]).toString(), (Y[0] ^ bd) ^ bd);
                this.bf += (Y[3] ^ bd) ^ bd;
                this.Q = System.currentTimeMillis();
                return;
            }
        }
        C0025ay c0025ayA = a(this.be);
        if (c0025ayA != null) {
            if (E.k == 0) {
                c0025ayA.a.q((Y[3] ^ bd) ^ bd);
                return;
            }
            if (E.k == ((Y[3] ^ bd) ^ bd)) {
                a(c0025ayA);
                return;
            }
            Q.b(c0025ayA);
            if (c0025ayA.m < ((Y[4] ^ bd) ^ bd)) {
                i2 = c0025ayA.m - ((Y[5] ^ bd) ^ bd);
            } else {
                i2 = c0025ayA.j > C0023aw.eq - ((Y[4] ^ bd) ^ bd) ? c0025ayA.j + ((Y[5] ^ bd) ^ bd) : (c0025ayA.j + c0025ayA.m) / ((Y[6] ^ bd) ^ bd);
            }
            int i3 = i2;
            short s = c0025ayA.l;
            if (Math.abs(C0059ce.m206c().gV - i3) >= ((Y[4] ^ bd) ^ bd) || Math.abs(C0059ce.m206c().gq - s) >= ((Y[4] ^ bd) ^ bd)) {
                return;
            }
            a(c0025ayA);
        }
    }

    public static void bi() {
        i((Y[6] ^ bd) ^ bd);
    }

    public void a(C0025ay c0025ay) {
        int i2;
        int i3;
        if (c0025ay.m < ((Y[4] ^ bd) ^ bd)) {
            i2 = c0025ay.m - ((Y[5] ^ bd) ^ bd);
            i3 = c0025ay.m + ((Y[8] ^ bd) ^ bd);
        } else if (c0025ay.j > C0023aw.eq - ((Y[4] ^ bd) ^ bd)) {
            i2 = c0025ay.j + ((Y[5] ^ bd) ^ bd);
            i3 = c0025ay.j - ((Y[8] ^ bd) ^ bd);
        } else {
            i2 = (c0025ay.j + c0025ay.m) / ((Y[6] ^ bd) ^ bd);
            i3 = i2;
        }
        short s = c0025ay.l;
        if (i2 == ((Y[2] ^ bd) ^ bd) || s == ((Y[2] ^ bd) ^ bd)) {
            C0075cu.b.e(Y.b("+\u0086N\u000bế\fR\u0017ị\fN\u0015\t"), (Y[0] ^ bd) ^ bd);
            return;
        }
        if (i3 != i2) {
            E.a(i3, s);
        }
        E.a(i2, s);
        if (c0025ay.bz) {
            C0014an.a().dQ();
        } else {
            C0014an.a().dD();
        }
    }

    public static void bj() {
        i = new int[(Y[6] ^ bd) ^ bd];
        r = new int[(Y[6] ^ bd) ^ bd];
        o = new int[(Y[6] ^ bd) ^ bd];
    }

    public static void bk() {
        bj();
        int size = C0023aw.w.size();
        if (size != ((Y[6] ^ bd) ^ bd)) {
            for (int i2 = (Y[0] ^ bd) ^ bd; i2 < size; i2++) {
                C0025ay c0025ay = (C0025ay) C0023aw.w.elementAt(i2);
                if (c0025ay.m < ((Y[4] ^ bd) ^ bd)) {
                    i[(Y[0] ^ bd) ^ bd] = c0025ay.j + ((Y[14] ^ bd) ^ bd);
                    i[(Y[3] ^ bd) ^ bd] = c0025ay.l;
                } else if (c0025ay.m > C0023aw.eq - ((Y[4] ^ bd) ^ bd)) {
                    o[(Y[0] ^ bd) ^ bd] = c0025ay.m - ((Y[14] ^ bd) ^ bd);
                    o[(Y[3] ^ bd) ^ bd] = c0025ay.l;
                } else {
                    r[(Y[0] ^ bd) ^ bd] = c0025ay.j + ((Y[14] ^ bd) ^ bd);
                    r[(Y[3] ^ bd) ^ bd] = c0025ay.l;
                }
            }
            return;
        }
        C0025ay c0025ay2 = (C0025ay) C0023aw.w.elementAt((Y[0] ^ bd) ^ bd);
        C0025ay c0025ay3 = (C0025ay) C0023aw.w.elementAt((Y[3] ^ bd) ^ bd);
        if ((c0025ay2.m < ((Y[4] ^ bd) ^ bd) && c0025ay3.m < ((Y[4] ^ bd) ^ bd)) || (c0025ay2.j > C0023aw.eq - ((Y[4] ^ bd) ^ bd) && c0025ay3.j > C0023aw.eq - ((Y[4] ^ bd) ^ bd))) {
            i[(Y[0] ^ bd) ^ bd] = c0025ay2.j + ((Y[14] ^ bd) ^ bd);
            i[(Y[3] ^ bd) ^ bd] = c0025ay2.l;
            o[(Y[0] ^ bd) ^ bd] = c0025ay3.m - ((Y[14] ^ bd) ^ bd);
            o[(Y[3] ^ bd) ^ bd] = c0025ay3.l;
            return;
        }
        if (c0025ay2.m < c0025ay3.m) {
            i[(Y[0] ^ bd) ^ bd] = c0025ay2.j + ((Y[14] ^ bd) ^ bd);
            i[(Y[3] ^ bd) ^ bd] = c0025ay2.l;
            o[(Y[0] ^ bd) ^ bd] = c0025ay3.m - ((Y[14] ^ bd) ^ bd);
            o[(Y[3] ^ bd) ^ bd] = c0025ay3.l;
            return;
        }
        i[(Y[0] ^ bd) ^ bd] = c0025ay3.j + ((Y[14] ^ bd) ^ bd);
        i[(Y[3] ^ bd) ^ bd] = c0025ay3.l;
        o[(Y[0] ^ bd) ^ bd] = c0025ay2.m - ((Y[14] ^ bd) ^ bd);
        o[(Y[3] ^ bd) ^ bd] = c0025ay2.l;
    }

    static {
        bg();
        bd = Y[15];
    }

    public J(int i2, int i3, int[] iArr, int i4) {
        this.bf = (Y[0] ^ bd) ^ bd;
        this.bb = i2;
        this.bc = i3;
        this.X = iArr;
        this.be = i4;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m10a() {
        return C0023aw.h[this.bb];
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static int m11a(int i2) {
        int i3 = (Y[11] ^ bd) ^ bd;
        int i4 = (Y[0] ^ bd) ^ bd;
        while (i4 < ((Y[12] ^ bd) ^ bd)) {
            i4++;
            i3 += 24;
            if (C0023aw.a(i2, i3, (Y[6] ^ bd) ^ bd)) {
                if (i3 % ((Y[13] ^ bd) ^ bd) == 0) {
                    break;
                }
                i3 -= i3 % ((Y[13] ^ bd) ^ bd);
                break;
            }
        }
        return i3;
    }
}
