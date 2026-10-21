package nro;

import javax.microedition.lcdui.Image;

/* JADX INFO: renamed from: nro.cb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cb.class */
public final class C0056cb {
    public static final int gg;
    public static Image L;
    public static int dC;
    public int dS;
    public static Image r;
    public int dT;
    public static Image M;
    public static Image N;
    public int dM;
    public static boolean bt;
    public static int bD;
    public int dL;
    public static boolean bJ;
    public int[] du;
    public static int dB;
    public int dW;
    public static int[] bb;
    public static int dv;
    public int dP;
    public int dy;
    public boolean[] b;

    /* JADX INFO: renamed from: dv, reason: collision with other field name */
    private static int[] f228dv;
    public int[] dw;
    public static Image G;
    public static Image p;
    public static Image h;
    public int bV;
    public static Image I;
    public int[] dx;

    /* JADX INFO: renamed from: dy, reason: collision with other field name */
    public int[] f229dy;
    public int dO;
    public static Image O;
    public int dq;
    public static Image f;
    public static Image P;
    public static Image F;

    /* JADX INFO: renamed from: do, reason: not valid java name */
    public int f230do;
    public int[] bc;
    public boolean[] c;
    public static Image C;
    public int[] dz;
    public static int ea;
    public static short i;
    public boolean bm;
    public static Image m;
    public int bH;
    public int[] bs;
    public static Image Q;
    public int dJ;
    public int[] dA;
    public static cT s;
    public int[] bd;
    public static int cu;

    /* JADX WARN: Multi-variable type inference failed */
    public static void bZ() {
        if (D.N) {
            return;
        }
        for (int i2 = (f228dv[0] ^ gg) ^ gg; i2 < s.size(); i2++) {
            C0056cb c0056cb = (C0056cb) s.elementAt(i2);
            try {
                switch (c0056cb.bH) {
                    case 0:
                    case 12:
                        for (int i3 = (f228dv[0] ^ gg) ^ gg; i3 < c0056cb.dy; i3++) {
                            if (i3 % ((f228dv[5] ^ gg) ^ gg) != 0 && c0056cb.bH != ((f228dv[1] ^ gg) ^ gg) && C0023aw.a(c0056cb.bs[i3], c0056cb.dz[i3] - C0073cs.cF, (f228dv[4] ^ gg) ^ gg)) {
                                c0056cb.b[i3] = ((f228dv[2] ^ gg) ^ gg) == true ? 1 : 0;
                            }
                            if (i3 % ((f228dv[5] ^ gg) ^ gg) == 0 && c0056cb.dz[i3] > C0073cs.dj + C0075cu.iW) {
                                c0056cb.bs[i3] = C0007ag.e((f228dv[8] ^ gg) ^ gg, C0073cs.cl + ((f228dv[10] ^ gg) ^ gg)) + C0075cu.iR;
                                c0056cb.dz[i3] = C0007ag.e((f228dv[37] ^ gg) ^ gg, (f228dv[0] ^ gg) ^ gg) + C0075cu.iW;
                            }
                            if (!c0056cb.b[i3]) {
                                int[] iArr = c0056cb.dz;
                                int i4 = i3;
                                iArr[i4] = iArr[i4] + c0056cb.bd[i3];
                                int[] iArr2 = c0056cb.bs;
                                int i5 = i3;
                                iArr2[i5] = iArr2[i5] + c0056cb.bc[i3];
                            }
                            if (c0056cb.b[i3]) {
                                int[] iArr3 = c0056cb.dx;
                                int i6 = i3;
                                iArr3[i6] = iArr3[i6] + ((f228dv[2] ^ gg) ^ gg);
                                if (c0056cb.dx[i3] > ((f228dv[4] ^ gg) ^ gg)) {
                                    int[] iArr4 = c0056cb.du;
                                    int i7 = i3;
                                    iArr4[i7] = iArr4[i7] + ((f228dv[2] ^ gg) ^ gg);
                                    c0056cb.dx[i3] = (f228dv[0] ^ gg) ^ gg;
                                    if (c0056cb.du[i3] > ((f228dv[2] ^ gg) ^ gg)) {
                                        c0056cb.du[i3] = (f228dv[0] ^ gg) ^ gg;
                                        c0056cb.b[i3] = ((f228dv[0] ^ gg) ^ gg) == true ? 1 : 0;
                                        c0056cb.bs[i3] = C0007ag.e((f228dv[8] ^ gg) ^ gg, C0073cs.cl + ((f228dv[10] ^ gg) ^ gg)) + C0075cu.iR;
                                        c0056cb.dz[i3] = C0007ag.e((f228dv[37] ^ gg) ^ gg, (f228dv[0] ^ gg) ^ gg) + C0075cu.iW;
                                    }
                                }
                            }
                        }
                        break;
                    case 1:
                    case 2:
                    case 5:
                    case 6:
                    case 7:
                    case 11:
                    case 15:
                        for (int i8 = (f228dv[0] ^ gg) ^ gg; i8 < c0056cb.dy; i8++) {
                            if (i8 % ((f228dv[5] ^ gg) ^ gg) != 0) {
                                if (C0023aw.a(c0056cb.bs[i8], c0056cb.dz[i8] + (C0023aw.bD == ((f228dv[17] ^ gg) ^ gg) ? (f228dv[12] ^ gg) ^ gg : (f228dv[0] ^ gg) ^ gg), (f228dv[4] ^ gg) ^ gg)) {
                                    c0056cb.b[i8] = ((f228dv[2] ^ gg) ^ gg) == true ? 1 : 0;
                                }
                            }
                            if (i8 % ((f228dv[5] ^ gg) ^ gg) == 0 && c0056cb.dz[i8] > C0023aw.er) {
                                c0056cb.bs[i8] = C0007ag.e((f228dv[8] ^ gg) ^ gg, C0023aw.eq + ((f228dv[22] ^ gg) ^ gg));
                                c0056cb.dz[i8] = C0007ag.e((f228dv[28] ^ gg) ^ gg, (f228dv[0] ^ gg) ^ gg);
                            }
                            if (c0056cb.b[i8]) {
                                int[] iArr5 = c0056cb.dx;
                                int i9 = i8;
                                iArr5[i9] = iArr5[i9] + ((f228dv[2] ^ gg) ^ gg);
                                if (c0056cb.dx[i8] == ((f228dv[9] ^ gg) ^ gg)) {
                                    c0056cb.dx[i8] = (f228dv[0] ^ gg) ^ gg;
                                    c0056cb.bs[i8] = C0007ag.e((f228dv[8] ^ gg) ^ gg, C0023aw.eq + ((f228dv[22] ^ gg) ^ gg));
                                    c0056cb.dz[i8] = C0007ag.e((f228dv[28] ^ gg) ^ gg, (f228dv[0] ^ gg) ^ gg);
                                    c0056cb.b[i8] = ((f228dv[0] ^ gg) ^ gg) == true ? 1 : 0;
                                }
                            } else {
                                for (int i10 = (f228dv[0] ^ gg) ^ gg; i10 < C0036bi.s.size(); i10++) {
                                    C0036bi c0036bi = (C0036bi) C0036bi.s.elementAt(i10);
                                    if (c0036bi != null && c0036bi.bs && c0056cb.bs[i8] < c0036bi.bH + ((f228dv[24] ^ gg) ^ gg) && c0056cb.bs[i8] > c0036bi.bH - ((f228dv[24] ^ gg) ^ gg) && c0056cb.dz[i8] < c0036bi.bB + ((f228dv[24] ^ gg) ^ gg) && c0056cb.dz[i8] > c0036bi.bB - ((f228dv[24] ^ gg) ^ gg)) {
                                        int[] iArr6 = c0056cb.bs;
                                        int i11 = i8;
                                        iArr6[i11] = iArr6[i11] + (c0056cb.bs[i8] < c0036bi.bH ? (f228dv[8] ^ gg) ^ gg : (f228dv[12] ^ gg) ^ gg);
                                    }
                                }
                                int[] iArr7 = c0056cb.dz;
                                int i12 = i8;
                                iArr7[i12] = iArr7[i12] + c0056cb.bd[i8];
                                int[] iArr8 = c0056cb.bs;
                                int i13 = i8;
                                iArr8[i13] = iArr8[i13] + c0056cb.bc[i8];
                                int[] iArr9 = c0056cb.dx;
                                int i14 = i8;
                                iArr9[i14] = iArr9[i14] + ((f228dv[2] ^ gg) ^ gg);
                                if (c0056cb.dx[i8] > (c0056cb.bH != ((f228dv[4] ^ gg) ^ gg) ? (f228dv[4] ^ gg) ^ gg : (f228dv[6] ^ gg) ^ gg)) {
                                    if (c0056cb.bH != ((f228dv[16] ^ gg) ^ gg) && c0056cb.bH != ((f228dv[17] ^ gg) ^ gg)) {
                                        int[] iArr10 = c0056cb.du;
                                        int i15 = i8;
                                        iArr10[i15] = iArr10[i15] + ((f228dv[2] ^ gg) ^ gg);
                                    }
                                    c0056cb.dx[i8] = (f228dv[0] ^ gg) ^ gg;
                                    if (c0056cb.du[i8] > ((f228dv[5] ^ gg) ^ gg)) {
                                        c0056cb.du[i8] = (f228dv[0] ^ gg) ^ gg;
                                    }
                                }
                            }
                        }
                    case 3:
                    default:
                        break;
                    case 4:
                        for (int i16 = (f228dv[0] ^ gg) ^ gg; i16 < c0056cb.dy; i16++) {
                            int[] iArr11 = c0056cb.dx;
                            int i17 = i16;
                            iArr11[i17] = iArr11[i17] + ((f228dv[2] ^ gg) ^ gg);
                            if (c0056cb.dx[i16] > ((f228dv[12] ^ gg) ^ gg)) {
                                int[] iArr12 = c0056cb.dw;
                                int i18 = i16;
                                iArr12[i18] = iArr12[i18] + ((f228dv[2] ^ gg) ^ gg);
                                c0056cb.dx[i16] = (f228dv[0] ^ gg) ^ gg;
                                if (c0056cb.dw[i16] > ((f228dv[7] ^ gg) ^ gg)) {
                                    c0056cb.dw[i16] = (f228dv[0] ^ gg) ^ gg;
                                }
                                c0056cb.du[i16] = c0056cb.dA[c0056cb.dw[i16]];
                            }
                        }
                        break;
                    case 8:
                        c0056cb.dM += (f228dv[2] ^ gg) ^ gg;
                        if (c0056cb.dM == ((f228dv[5] ^ gg) ^ gg)) {
                            c0056cb.dM = (f228dv[0] ^ gg) ^ gg;
                            c0056cb.dJ += (f228dv[2] ^ gg) ^ gg;
                            if (c0056cb.dJ > ((f228dv[2] ^ gg) ^ gg)) {
                                c0056cb.dJ = (f228dv[0] ^ gg) ^ gg;
                            }
                        }
                        if (C0073cs.ih % c0056cb.dL == 0) {
                            c0056cb.bm = (f228dv[2] ^ gg) ^ gg;
                        }
                        if (c0056cb.bm) {
                            if (c0056cb.dO == ((f228dv[2] ^ gg) ^ gg)) {
                                c0056cb.f230do += c0056cb.dS;
                                if (c0056cb.f230do > C0023aw.eq + ((f228dv[22] ^ gg) ^ gg)) {
                                    c0056cb.cf();
                                }
                            } else if (c0056cb.dO == ((f228dv[4] ^ gg) ^ gg)) {
                                c0056cb.f230do -= c0056cb.dS;
                                if (c0056cb.f230do < ((f228dv[28] ^ gg) ^ gg)) {
                                    c0056cb.cf();
                                }
                            } else if (c0056cb.dO == ((f228dv[5] ^ gg) ^ gg)) {
                                c0056cb.dq += c0056cb.dS;
                                if (c0056cb.dq > C0023aw.er + ((f228dv[22] ^ gg) ^ gg)) {
                                    c0056cb.cf();
                                }
                            } else if (c0056cb.dO == ((f228dv[6] ^ gg) ^ gg)) {
                                c0056cb.dq -= c0056cb.dS;
                                if (c0056cb.dq < ((f228dv[28] ^ gg) ^ gg)) {
                                    c0056cb.cf();
                                }
                            }
                        }
                        break;
                    case 9:
                        for (int i19 = (f228dv[0] ^ gg) ^ gg; i19 < c0056cb.bV; i19++) {
                            int[] iArr13 = c0056cb.bs;
                            int i20 = i19;
                            iArr13[i20] = iArr13[i20] - c0056cb.bc[i19];
                            if (c0056cb.bs[i19] < (-c0056cb.bc[i19])) {
                                bb[i19] = C0007ag.j(C0007ag.e((f228dv[2] ^ gg) ^ gg, (f228dv[5] ^ gg) ^ gg));
                                c0056cb.bc[i19] = bb[i19];
                                c0056cb.bs[i19] = C0073cs.cl + c0056cb.bc[i19];
                            }
                        }
                        break;
                    case 10:
                        for (int i21 = (f228dv[0] ^ gg) ^ gg; i21 < c0056cb.bV; i21++) {
                            int[] iArr14 = c0056cb.bs;
                            int i22 = i21;
                            iArr14[i22] = iArr14[i22] - c0056cb.bc[i21];
                            if (c0056cb.bs[i21] < (-c0056cb.bc[i21]) + C0075cu.iR) {
                                c0056cb.bs[i21] = C0073cs.cl + c0056cb.bc[i21] + C0075cu.iR;
                            }
                        }
                        break;
                    case 13:
                        if (bQ.bB != ((f228dv[2] ^ gg) ^ gg) && !C0073cs.aJ && bD > 0) {
                            int i23 = C0073cs.f361a == C0075cu.m227a() ? C0023aw.eq : C0075cu.iR + C0073cs.cl;
                            for (int i24 = (f228dv[0] ^ gg) ^ gg; i24 < bD; i24++) {
                                int i25 = i24 + ((f228dv[2] ^ gg) ^ gg);
                                int[] iArr15 = C0073cs.er;
                                int i26 = i24;
                                iArr15[i26] = iArr15[i26] - i25;
                                if (C0073cs.er[i24] < (-dB)) {
                                    C0073cs.er[i24] = i23 + ((f228dv[9] ^ gg) ^ gg);
                                }
                            }
                        }
                        break;
                    case 14:
                        if (bQ.bB != ((f228dv[2] ^ gg) ^ gg) && !C0073cs.aJ && bt) {
                            int i27 = dv - ((f228dv[2] ^ gg) ^ gg);
                            dv = i27;
                            if (i27 < (-dC)) {
                                dv = (f228dv[0] ^ gg) ^ gg;
                            }
                        }
                        break;
                }
            } catch (Exception e) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0056cb(int i2) {
        int[] iArr = new int[(f228dv[3] ^ gg) ^ gg];
        iArr[(f228dv[0] ^ gg) ^ gg] = (f228dv[0] ^ gg) ^ gg;
        iArr[(f228dv[2] ^ gg) ^ gg] = (f228dv[2] ^ gg) ^ gg;
        iArr[(f228dv[4] ^ gg) ^ gg] = (f228dv[4] ^ gg) ^ gg;
        iArr[(f228dv[5] ^ gg) ^ gg] = (f228dv[2] ^ gg) ^ gg;
        iArr[(f228dv[6] ^ gg) ^ gg] = (f228dv[0] ^ gg) ^ gg;
        iArr[(f228dv[7] ^ gg) ^ gg] = (f228dv[0] ^ gg) ^ gg;
        this.dA = iArr;
        if (D.N) {
        }
        this.bH = i2;
        switch (this.bH) {
            case 0:
            case 12:
                if (h == null) {
                    h = bQ.a(Y.b("G\u0017\tH\u0005\u0010\u0013A\u0018\u001b\t"));
                }
                if (f == null) {
                    f = bQ.a(Y.b("G\u0017\tH\u0005\u0010\u0013^F\u0005\u0000\u0000"));
                }
                if (p == null) {
                    p = bQ.a(Y.b("G\u0017\tH\u0005\u0010\u0013]F\u0005\u0000\u0000"));
                }
                this.dy = C0007ag.e(C0073cs.cl / ((f228dv[5] ^ gg) ^ gg), C0073cs.cl / ((f228dv[4] ^ gg) ^ gg));
                this.bs = new int[this.dy];
                this.dz = new int[this.dy];
                this.bc = new int[this.dy];
                this.bd = new int[this.dy];
                this.f229dy = new int[this.dy];
                this.dx = new int[this.dy];
                this.du = new int[this.dy];
                this.c = new boolean[this.dy];
                this.b = new boolean[this.dy];
                for (int i3 = (f228dv[0] ^ gg) ^ gg; i3 < this.dy; i3++) {
                    this.dz[i3] = C0007ag.e((f228dv[8] ^ gg) ^ gg, C0073cs.dj + ((f228dv[9] ^ gg) ^ gg)) + C0075cu.iW;
                    this.bs[i3] = C0007ag.e((f228dv[8] ^ gg) ^ gg, C0073cs.cl + ((f228dv[10] ^ gg) ^ gg)) + C0075cu.iR;
                    this.dx[i3] = C0007ag.e((f228dv[0] ^ gg) ^ gg, (f228dv[2] ^ gg) ^ gg);
                    this.bc[i3] = (f228dv[11] ^ gg) ^ gg;
                    this.bd[i3] = (f228dv[1] ^ gg) ^ gg;
                    this.f229dy[i3] = C0007ag.e((f228dv[2] ^ gg) ^ gg, (f228dv[5] ^ gg) ^ gg);
                    this.c[i3] = ((f228dv[0] ^ gg) ^ gg) == true ? 1 : 0;
                    if (this.f229dy[i3] == ((f228dv[4] ^ gg) ^ gg) && i3 % ((f228dv[4] ^ gg) ^ gg) == 0) {
                        this.c[i3] = ((f228dv[2] ^ gg) ^ gg) == true ? 1 : 0;
                    }
                    this.b[i3] = ((f228dv[0] ^ gg) ^ gg) == true ? 1 : 0;
                    this.du[i3] = C0007ag.e((f228dv[2] ^ gg) ^ gg, (f228dv[4] ^ gg) ^ gg);
                }
                break;
            case 1:
            case 2:
            case 5:
            case 6:
            case 7:
            case 11:
            case 15:
                if (this.bH == ((f228dv[2] ^ gg) ^ gg)) {
                    m = bQ.a(Y.b("G\u0017\tH\u0004\u0004\u0011\u000e\u0011[\u001e\t\u000f"));
                    ea = (f228dv[12] ^ gg) ^ gg;
                }
                if (this.bH == ((f228dv[4] ^ gg) ^ gg)) {
                    m = bQ.a(Y.b("G\u0017\tH\u0004\u0004\u0011\u000e\u0011G@\u0017\u0006\u0002"));
                    ea = (f228dv[13] ^ gg) ^ gg;
                }
                if (this.bH == ((f228dv[7] ^ gg) ^ gg)) {
                    m = bQ.a(Y.b("G\u0017\tH\u0004\u0004\u0011\u000e\u0011F@\u0017\u0006\u0002"));
                    ea = (f228dv[14] ^ gg) ^ gg;
                }
                if (this.bH == ((f228dv[3] ^ gg) ^ gg)) {
                    m = bQ.a(Y.b("G\u0017\tH\u0004\u0004\u0011\u000e\u0011A@\u0017\u0006\u0002"));
                    ea = (f228dv[14] ^ gg) ^ gg;
                }
                if (this.bH == ((f228dv[15] ^ gg) ^ gg)) {
                    m = bQ.a(Y.b("G\u0017\tH\u0004\u0004\u0011\u000e\u0011@@\u0017\u0006\u0002"));
                    ea = (f228dv[1] ^ gg) ^ gg;
                }
                if (this.bH == ((f228dv[16] ^ gg) ^ gg)) {
                    m = bQ.a(Y.b("G\u0017\tH\u001c\u0010\u000b\n\u001c[\u001e\t\u000f"));
                }
                if (this.bH == ((f228dv[17] ^ gg) ^ gg)) {
                    if (C0020at.a[(f228dv[18] ^ gg) ^ gg] == null) {
                        C0020at.l((f228dv[18] ^ gg) ^ gg);
                    }
                    ea = (f228dv[19] ^ gg) ^ gg;
                }
                this.dy = C0007ag.e((f228dv[17] ^ gg) ^ gg, (f228dv[20] ^ gg) ^ gg);
                if (this.bH == ((f228dv[16] ^ gg) ^ gg)) {
                    this.dy = (f228dv[9] ^ gg) ^ gg;
                }
                this.bs = new int[this.dy];
                this.dz = new int[this.dy];
                this.bc = new int[this.dy];
                this.bd = new int[this.dy];
                this.dx = new int[this.dy];
                this.du = new int[this.dy];
                this.b = new boolean[this.dy];
                for (int i4 = (f228dv[0] ^ gg) ^ gg; i4 < this.dy; i4++) {
                    this.bs[i4] = C0007ag.e((f228dv[8] ^ gg) ^ gg, C0023aw.eq + ((f228dv[12] ^ gg) ^ gg));
                    this.dz[i4] = C0007ag.e((f228dv[0] ^ gg) ^ gg, C0023aw.er);
                    this.du[i4] = C0007ag.e((f228dv[0] ^ gg) ^ gg, (f228dv[2] ^ gg) ^ gg);
                    this.dx[i4] = C0007ag.e((f228dv[0] ^ gg) ^ gg, (f228dv[2] ^ gg) ^ gg);
                    this.bc[i4] = C0007ag.e((f228dv[21] ^ gg) ^ gg, (f228dv[5] ^ gg) ^ gg);
                    this.bd[i4] = C0007ag.e((f228dv[2] ^ gg) ^ gg, (f228dv[6] ^ gg) ^ gg);
                    if (this.bH == ((f228dv[16] ^ gg) ^ gg)) {
                        this.du[i4] = C0007ag.e((f228dv[0] ^ gg) ^ gg, (f228dv[4] ^ gg) ^ gg);
                        this.bc[i4] = C0007ag.j(C0007ag.e((f228dv[2] ^ gg) ^ gg, (f228dv[5] ^ gg) ^ gg));
                        this.bd[i4] = C0007ag.j(C0007ag.e((f228dv[2] ^ gg) ^ gg, (f228dv[5] ^ gg) ^ gg));
                    }
                    if (this.bH == ((f228dv[17] ^ gg) ^ gg)) {
                        this.du[i4] = C0007ag.e((f228dv[0] ^ gg) ^ gg, (f228dv[4] ^ gg) ^ gg);
                        this.bc[i4] = C0007ag.j(C0007ag.e((f228dv[2] ^ gg) ^ gg, (f228dv[5] ^ gg) ^ gg));
                        this.bd[i4] = C0007ag.j(C0007ag.e((f228dv[2] ^ gg) ^ gg, (f228dv[5] ^ gg) ^ gg));
                    }
                }
                break;
            case 3:
                C0073cs.cO = (f228dv[2] ^ gg) ^ gg;
                break;
            case 4:
                this.dy = C0007ag.e((f228dv[7] ^ gg) ^ gg, (f228dv[12] ^ gg) ^ gg);
                if (r == null) {
                    r = bQ.a(Y.b("G\u0017\tH\u001b\u0004\u001dA\u0018\u001b\t"));
                }
                this.bs = new int[this.dy];
                this.dz = new int[this.dy];
                this.du = new int[this.dy];
                this.dx = new int[this.dy];
                this.dw = new int[this.dy];
                for (int i5 = (f228dv[0] ^ gg) ^ gg; i5 < this.dy; i5++) {
                    this.bs[i5] = C0007ag.e((f228dv[0] ^ gg) ^ gg, C0073cs.cl);
                    this.dz[i5] = C0007ag.e((f228dv[0] ^ gg) ^ gg, (f228dv[22] ^ gg) ^ gg);
                    if (i5 % ((f228dv[4] ^ gg) ^ gg) == 0) {
                        this.dw[i5] = (f228dv[0] ^ gg) ^ gg;
                    } else if (i5 % ((f228dv[5] ^ gg) ^ gg) == 0) {
                        this.dw[i5] = (f228dv[2] ^ gg) ^ gg;
                    } else if (i5 % ((f228dv[6] ^ gg) ^ gg) == 0) {
                        this.dw[i5] = (f228dv[4] ^ gg) ^ gg;
                    } else {
                        this.dw[i5] = (f228dv[5] ^ gg) ^ gg;
                    }
                    this.dx[i5] = C0007ag.e((f228dv[0] ^ gg) ^ gg, (f228dv[12] ^ gg) ^ gg);
                }
                break;
            case 8:
                this.dL = C0007ag.e((f228dv[9] ^ gg) ^ gg, (f228dv[10] ^ gg) ^ gg);
                if (G == null) {
                    G = bQ.a(Y.b("G\u0017\tH\u001b\r\u001b\u001fF\u0005\u0000\u0000"));
                }
                if (Q == null) {
                    Q = bQ.a(Y.b("G\u0017\tH\u000e\f\u0000\nY[\u001e\t\u000f"));
                }
                if (N == null) {
                    N = bQ.a(Y.b("G\u0017\tH\u000e\f\u0000\nZ[\u001e\t\u000f"));
                }
                this.bm = (f228dv[0] ^ gg) ^ gg;
                cf();
                break;
            case 9:
                if (P == null) {
                    P = bQ.a(Y.b("G\u0017\tH\u000b\r\u0013\u0002E\u0001\u001c\b\u0006T\\\u001f\u0006\u0012"));
                }
                if (I == null) {
                    I = bQ.a(Y.b("G\u0017\tH\u000b\r\u0013\u0002E\u0001\u001c\b\u0006W\\\u001f\u0006\u0012"));
                }
                this.bV = (f228dv[23] ^ gg) ^ gg;
                this.bs = new int[this.bV];
                this.dz = new int[this.bV];
                bb = new int[this.bV];
                this.bc = new int[this.bV];
                for (int i6 = (f228dv[0] ^ gg) ^ gg; i6 < this.bV; i6++) {
                    this.bs[i6] = C0007ag.j(C0007ag.e((f228dv[0] ^ gg) ^ gg, C0073cs.cl));
                    this.dz[i6] = C0007ag.j(C0007ag.e((f228dv[12] ^ gg) ^ gg, (f228dv[24] ^ gg) ^ gg));
                    bb[i6] = C0007ag.j(C0007ag.e((f228dv[2] ^ gg) ^ gg, (f228dv[5] ^ gg) ^ gg));
                    this.bc[i6] = bb[i6];
                }
                break;
            case 10:
                this.bV = (f228dv[25] ^ gg) ^ gg;
                this.bs = new int[this.bV];
                this.dz = new int[this.bV];
                bb = new int[this.bV];
                this.bc = new int[this.bV];
                int i7 = (f228dv[0] ^ gg) ^ gg;
                for (int i8 = (f228dv[0] ^ gg) ^ gg; i8 < this.bV; i8++) {
                    this.bs[i8] = C0007ag.j(C0007ag.e((f228dv[0] ^ gg) ^ gg, C0073cs.cl)) + C0075cu.iR;
                    i7++;
                    if (i7 > this.bV / ((f228dv[4] ^ gg) ^ gg)) {
                        this.dz[i8] = C0007ag.j(C0007ag.e((f228dv[23] ^ gg) ^ gg, (f228dv[26] ^ gg) ^ gg));
                        bb[i8] = (f228dv[12] ^ gg) ^ gg;
                    } else {
                        this.dz[i8] = C0007ag.j(C0007ag.e((f228dv[0] ^ gg) ^ gg, (f228dv[23] ^ gg) ^ gg));
                        bb[i8] = (f228dv[15] ^ gg) ^ gg;
                    }
                    this.bc[i8] = (bb[i8] / ((f228dv[4] ^ gg) ^ gg)) - ((f228dv[4] ^ gg) ^ gg);
                }
                break;
            case 13:
                if (C0007ag.j(C0007ag.e((f228dv[0] ^ gg) ^ gg, (f228dv[4] ^ gg) ^ gg)) == 0) {
                    if (C0007ag.j(C0007ag.e((f228dv[0] ^ gg) ^ gg, (f228dv[4] ^ gg) ^ gg)) == 0) {
                        bJ = (f228dv[2] ^ gg) ^ gg;
                    } else {
                        bJ = (f228dv[0] ^ gg) ^ gg;
                    }
                    bD = C0007ag.j(C0007ag.e((f228dv[4] ^ gg) ^ gg, (f228dv[7] ^ gg) ^ gg));
                    dj();
                }
                break;
            case 14:
                if (C0007ag.j(C0007ag.e((f228dv[0] ^ gg) ^ gg, (f228dv[4] ^ gg) ^ gg)) == 0) {
                    bt = (f228dv[2] ^ gg) ^ gg;
                    dj();
                }
                break;
        }
    }

    public static void n(aA aAVar) {
        if (D.N) {
            return;
        }
        for (int i2 = (f228dv[0] ^ gg) ^ gg; i2 < s.size(); i2++) {
            C0056cb c0056cb = (C0056cb) s.elementAt(i2);
            switch (c0056cb.bH) {
                case 8:
                    aAVar.b(G, (f228dv[0] ^ gg) ^ gg, (f228dv[0] ^ gg) ^ gg, G.getWidth(), G.getHeight(), c0056cb.dP, c0056cb.f230do, c0056cb.dq, (f228dv[5] ^ gg) ^ gg);
                    if (c0056cb.dO == ((f228dv[2] ^ gg) ^ gg) || c0056cb.dO == ((f228dv[4] ^ gg) ^ gg)) {
                        aAVar.b(Q, (f228dv[0] ^ gg) ^ gg, c0056cb.dJ << ((f228dv[5] ^ gg) ^ gg), (f228dv[23] ^ gg) ^ gg, (f228dv[30] ^ gg) ^ gg, c0056cb.dP, c0056cb.f230do + (c0056cb.dP == 0 ? (f228dv[32] ^ gg) ^ gg : (f228dv[20] ^ gg) ^ gg), c0056cb.dq + ((f228dv[7] ^ gg) ^ gg), (f228dv[5] ^ gg) ^ gg);
                    } else {
                        aAVar.b(N, (f228dv[0] ^ gg) ^ gg, c0056cb.dJ * ((f228dv[13] ^ gg) ^ gg), (f228dv[30] ^ gg) ^ gg, (f228dv[13] ^ gg) ^ gg, c0056cb.dP, c0056cb.f230do + (c0056cb.dP == 0 ? (f228dv[16] ^ gg) ^ gg : (f228dv[29] ^ gg) ^ gg), c0056cb.dq + ((f228dv[31] ^ gg) ^ gg), (f228dv[5] ^ gg) ^ gg);
                    }
                    break;
                case 13:
                    if (bJ) {
                        r(aAVar);
                    }
                    break;
            }
        }
    }

    public static void l(int i2) {
        if (C0073cs.aJ) {
            return;
        }
        s.addElement(new C0056cb(i2));
    }

    public static void dj() {
        if (D.N) {
            return;
        }
        if (bQ.bB == ((f228dv[2] ^ gg) ^ gg)) {
            L = null;
            O = null;
            return;
        }
        if (C0073cs.aJ) {
            L = null;
            O = null;
            return;
        }
        if (bD <= 0) {
            L = null;
        } else if (L == null) {
            Image imageB = bQ.b(Y.b("G\u0017\tH\u000e\n\u0015^F\u0005\u0000\u0000"));
            L = imageB;
            dB = imageB.getWidth();
        }
        if (!bt) {
            O = null;
            return;
        }
        if (O == null) {
            O = bQ.b(Y.b("G\u0017\tH\u000e\n\u0015_F\u0005\u0000\u0000"));
        }
        dC = (f228dv[27] ^ gg) ^ gg;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean j() {
        for (int i2 = (f228dv[0] ^ gg) ^ gg; i2 < s.size(); i2++) {
            C0056cb c0056cb = (C0056cb) s.elementAt(i2);
            if (c0056cb.bH == 0 || c0056cb.bH == ((f228dv[1] ^ gg) ^ gg)) {
                return (f228dv[2] ^ gg) ^ gg;
            }
        }
        return (f228dv[0] ^ gg) ^ gg;
    }

    public static void d(int i2, int i3) {
        C0056cb c0056cb = new C0056cb((f228dv[12] ^ gg) ^ gg);
        c0056cb.dW = i2;
        c0056cb.dT = i3;
        s.addElement(c0056cb);
    }

    public static void I(aA aAVar) {
        if (D.N) {
            return;
        }
        for (int i2 = (f228dv[0] ^ gg) ^ gg; i2 < s.size(); i2++) {
            C0056cb c0056cb = (C0056cb) s.elementAt(i2);
            try {
                switch (c0056cb.bH) {
                    case 0:
                    case 12:
                        for (int i3 = (f228dv[0] ^ gg) ^ gg; i3 < c0056cb.dy; i3++) {
                            if (c0056cb.f229dy[i3] == ((f228dv[4] ^ gg) ^ gg) && c0056cb.bs[i3] >= C0075cu.iR && c0056cb.bs[i3] <= C0073cs.cl + C0075cu.iR && c0056cb.dz[i3] >= C0075cu.iW && c0056cb.dz[i3] <= C0073cs.dj + C0075cu.iW) {
                                if (c0056cb.b[i3]) {
                                    aAVar.b(h, (f228dv[0] ^ gg) ^ gg, ((f228dv[12] ^ gg) ^ gg) * c0056cb.du[i3], (f228dv[33] ^ gg) ^ gg, (f228dv[12] ^ gg) ^ gg, (f228dv[0] ^ gg) ^ gg, c0056cb.bs[i3], c0056cb.dz[i3] - ((f228dv[12] ^ gg) ^ gg), (f228dv[0] ^ gg) ^ gg);
                                } else {
                                    aAVar.a(f, c0056cb.bs[i3], c0056cb.dz[i3], (f228dv[0] ^ gg) ^ gg);
                                }
                            }
                        }
                        break;
                    case 1:
                    case 2:
                    case 5:
                    case 6:
                    case 7:
                    case 11:
                    case 15:
                        if (c0056cb.bH == ((f228dv[17] ^ gg) ^ gg)) {
                            if (C0020at.a[(f228dv[18] ^ gg) ^ gg] != null && C0020at.a[(f228dv[18] ^ gg) ^ gg].K != null) {
                                m = C0020at.a[(f228dv[18] ^ gg) ^ gg].K;
                            }
                            if (m == null) {
                            }
                            break;
                        }
                        Image image = m;
                        if (c0056cb.bH == ((f228dv[16] ^ gg) ^ gg)) {
                            ea = (f228dv[7] ^ gg) ^ gg;
                        }
                        try {
                            for (int i4 = (f228dv[0] ^ gg) ^ gg; i4 < c0056cb.dy; i4++) {
                                if (i4 % ((f228dv[5] ^ gg) ^ gg) == 0 && c0056cb.bs[i4] >= C0075cu.iR && c0056cb.bs[i4] <= C0073cs.cl + C0075cu.iR && c0056cb.dz[i4] >= C0075cu.iW && c0056cb.dz[i4] <= C0073cs.dj + C0075cu.iW && image != null) {
                                    aAVar.b(image, (f228dv[0] ^ gg) ^ gg, ea * c0056cb.du[i4], image.getWidth(), ea, (f228dv[0] ^ gg) ^ gg, c0056cb.bs[i4], c0056cb.dz[i4], (f228dv[0] ^ gg) ^ gg);
                                }
                            }
                            break;
                        } catch (Exception e) {
                            break;
                        }
                    case 3:
                    case 4:
                    case 8:
                    case 9:
                    case 10:
                    case 14:
                    default:
                        break;
                    case 13:
                        if (!bJ) {
                            r(aAVar);
                        }
                        break;
                }
            } catch (Exception e2) {
            }
        }
    }

    private static void gj() {
        f228dv = new int[39];
        f228dv[0] = (64 ^ 124) & ((149 ^ 169) ^ (-1));
        f228dv[1] = (70 ^ 44) ^ (248 ^ 158);
        f228dv[2] = " ".length();
        f228dv[3] = 119 ^ 113;
        f228dv[4] = "  ".length();
        f228dv[5] = "   ".length();
        f228dv[6] = (((92 + 110) - 193) + 129) ^ (((54 + 76) - 41) + 53);
        f228dv[7] = (((155 + 152) - 161) + 20) ^ (((129 + 143) - 197) + 88);
        f228dv[8] = -((((1 + 109) - 54) + 88) ^ (((78 + 146) - 105) + 35));
        f228dv[9] = (2 ^ 104) ^ (4 ^ 10);
        f228dv[10] = (-((-28749) & 30431)) & (-22594) & 24575;
        f228dv[11] = -(96 ^ 108);
        f228dv[12] = 40 ^ 34;
        f228dv[13] = (65 ^ 127) ^ (44 ^ 0);
        f228dv[14] = 151 ^ 153;
        f228dv[15] = 154 ^ 157;
        f228dv[16] = 8 ^ 3;
        f228dv[17] = (166 ^ 131) ^ (148 ^ 190);
        f228dv[18] = (-((-19137) & 20174)) & (-4097) & 16253;
        f228dv[19] = (44 ^ 52) ^ (142 ^ 134);
        f228dv[20] = 59 ^ 34;
        f228dv[21] = -"   ".length();
        f228dv[22] = 162 ^ 144;
        f228dv[23] = 85 ^ 65;
        f228dv[24] = 199 ^ 151;
        f228dv[25] = (((90 + 10) - 63) + 144) ^ (((33 + 156) - 152) + 134);
        f228dv[26] = 183 ^ 139;
        f228dv[27] = (-((-6239) & 32511)) & (-65) & 26623;
        f228dv[28] = -(243 ^ 193);
        f228dv[29] = -(116 ^ 127);
        f228dv[30] = 24 ^ 16;
        f228dv[31] = (252 ^ 160) ^ (125 ^ 55);
        f228dv[32] = -(10 ^ 19);
        f228dv[33] = (((137 + 19) - 47) + 36) ^ (((110 + 128) - 113) + 31);
        f228dv[34] = 126 ^ 119;
        f228dv[35] = (-1) & 16777215;
        f228dv[36] = (-(25 ^ 12)) & (-1) & 10742751;
        f228dv[37] = -((90 ^ 71) ^ (224 ^ 153));
        f228dv[38] = (-((-2322) & 19283)) & (-311) & 574942199;
    }

    static {
        gj();
        s = new cT(Y.b("\u001e7)G-\u0003\u0014\n\u000b\u0001"));
        ea = f228dv[19];
        F = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u0005\u000e\u001c\u0010\u001cVF\u0015\u001c\b"));
        C = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u0005\u000e\u001c\u0010\u001cUF\u0015\u001c\b"));
        M = null;
        gg = f228dv[38];
    }

    public static void A(aA aAVar) {
        for (int i2 = (f228dv[0] ^ gg) ^ gg; i2 < s.size(); i2++) {
            C0056cb c0056cb = (C0056cb) s.elementAt(i2);
            if (c0056cb.bH == ((f228dv[12] ^ gg) ^ gg)) {
                aAVar.U(c0056cb.dW);
                int i3 = (f228dv[0] ^ gg) ^ gg;
                while (i3 < c0056cb.bV) {
                    aAVar.a(i3 < c0056cb.bV / ((f228dv[4] ^ gg) ^ gg) ? C : F, c0056cb.bs[i3], c0056cb.dz[i3] + c0056cb.dT, (f228dv[0] ^ gg) ^ gg);
                    i3++;
                }
                if (i != 0 && M == null) {
                    M = C0020at.a[i].K;
                }
                if (M != null) {
                    for (int i4 = (f228dv[0] ^ gg) ^ gg; i4 < c0056cb.bV / ((f228dv[4] ^ gg) ^ gg); i4++) {
                        aAVar.a(M, c0056cb.bs[i4], c0056cb.dz[i4] + c0056cb.dT, (f228dv[0] ^ gg) ^ gg);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0194  */
    /* JADX WARN: Code duplicated, block: B:38:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:42:0x01df A[Catch: Exception -> 0x0291, TryCatch #0 {Exception -> 0x0291, blocks: (B:39:0x01c6, B:40:0x01d5, B:42:0x01df, B:44:0x01f2, B:46:0x0200, B:48:0x0212, B:50:0x0220, B:54:0x0237, B:55:0x0288), top: B:60:0x01c6 }] */
    public static void y(aA aAVar) {
        int i2;
        if (D.N) {
            return;
        }
        for (int i3 = (f228dv[0] ^ gg) ^ gg; i3 < s.size(); i3++) {
            C0056cb c0056cb = (C0056cb) s.elementAt(i3);
            switch (c0056cb.bH) {
                case 0:
                    aAVar.U((f228dv[36] ^ gg) ^ gg);
                    for (int i4 = (f228dv[0] ^ gg) ^ gg; i4 < c0056cb.dy; i4++) {
                        if (c0056cb.f229dy[i4] != ((f228dv[4] ^ gg) ^ gg) && c0056cb.bs[i4] >= C0075cu.iR && c0056cb.bs[i4] <= C0073cs.cl + C0075cu.iR && c0056cb.dz[i4] >= C0075cu.iW && c0056cb.dz[i4] <= C0073cs.dj + C0075cu.iW) {
                            aAVar.a(p, c0056cb.bs[i4], c0056cb.dz[i4], (f228dv[0] ^ gg) ^ gg);
                        }
                    }
                    break;
                case 1:
                case 2:
                case 5:
                case 6:
                case 7:
                case 11:
                case 15:
                    if (c0056cb.bH != ((f228dv[17] ^ gg) ^ gg)) {
                        Image image = m;
                        if (c0056cb.bH == ((f228dv[16] ^ gg) ^ gg)) {
                            ea = (f228dv[7] ^ gg) ^ gg;
                        }
                        try {
                            for (i2 = (f228dv[0] ^ gg) ^ gg; i2 < c0056cb.dy; i2++) {
                                if (i2 % ((f228dv[5] ^ gg) ^ gg) == 0 && c0056cb.bs[i2] >= C0075cu.iR && c0056cb.bs[i2] <= C0073cs.cl + C0075cu.iR && c0056cb.dz[i2] >= C0075cu.iW && c0056cb.dz[i2] <= C0073cs.dj + C0075cu.iW && image != null) {
                                    aAVar.b(image, (f228dv[0] ^ gg) ^ gg, ea * c0056cb.du[i2], image.getWidth(), ea, (f228dv[0] ^ gg) ^ gg, c0056cb.bs[i2], c0056cb.dz[i2], (f228dv[0] ^ gg) ^ gg);
                                }
                            }
                        } catch (Exception e) {
                        }
                    } else {
                        if (C0020at.a[(f228dv[18] ^ gg) ^ gg] != null && C0020at.a[(f228dv[18] ^ gg) ^ gg].K != null) {
                            m = C0020at.a[(f228dv[18] ^ gg) ^ gg].K;
                        }
                        if (m != null) {
                            Image image2 = m;
                            if (c0056cb.bH == ((f228dv[16] ^ gg) ^ gg)) {
                                ea = (f228dv[7] ^ gg) ^ gg;
                            }
                            while (i2 < c0056cb.dy) {
                                if (i2 % ((f228dv[5] ^ gg) ^ gg) == 0) {
                                }
                            }
                        }
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void cf() {
        C0056cb c0056cb;
        int i2;
        int i3 = C0075cu.iR;
        int i4 = C0075cu.iW;
        this.dO = C0007ag.e((f228dv[2] ^ gg) ^ gg, (f228dv[5] ^ gg) ^ gg);
        this.bm = (f228dv[0] ^ gg) ^ gg;
        this.dS = C0007ag.e((f228dv[5] ^ gg) ^ gg, (f228dv[7] ^ gg) ^ gg);
        if (this.dO == ((f228dv[2] ^ gg) ^ gg)) {
            this.f230do = (f228dv[28] ^ gg) ^ gg;
            this.dq = C0007ag.e(i4, (C0073cs.dj - ((f228dv[9] ^ gg) ^ gg)) + i4);
            c0056cb = this;
            i2 = (f228dv[0] ^ gg) ^ gg;
        } else {
            if (this.dO == ((f228dv[4] ^ gg) ^ gg)) {
                this.f230do = C0023aw.eq + ((f228dv[22] ^ gg) ^ gg);
                this.dq = C0007ag.e(i4, (C0073cs.dj - ((f228dv[9] ^ gg) ^ gg)) + i4);
                c0056cb = this;
            } else if (this.dO == ((f228dv[5] ^ gg) ^ gg)) {
                this.f230do = C0007ag.e(i3 + ((f228dv[22] ^ gg) ^ gg), (C0073cs.cl - ((f228dv[22] ^ gg) ^ gg)) + i3);
                this.dq = (f228dv[28] ^ gg) ^ gg;
                this.dP = C0007ag.e((f228dv[0] ^ gg) ^ gg, (f228dv[4] ^ gg) ^ gg) == 0 ? (f228dv[0] ^ gg) ^ gg : (f228dv[4] ^ gg) ^ gg;
                return;
            } else {
                if (this.dO != ((f228dv[6] ^ gg) ^ gg)) {
                    return;
                }
                this.f230do = C0007ag.e(i3 + ((f228dv[22] ^ gg) ^ gg), (C0073cs.cl - ((f228dv[22] ^ gg) ^ gg)) + i3);
                this.dq = C0023aw.er + ((f228dv[22] ^ gg) ^ gg);
                c0056cb = this;
                if (C0007ag.e((f228dv[0] ^ gg) ^ gg, (f228dv[4] ^ gg) ^ gg) == 0) {
                    i2 = (f228dv[0] ^ gg) ^ gg;
                }
            }
            i2 = (f228dv[4] ^ gg) ^ gg;
        }
        c0056cb.dP = i2;
    }

    public static void C(aA aAVar) {
        if (bQ.bB == ((f228dv[2] ^ gg) ^ gg) || C0073cs.aJ || !bt || O == null) {
            return;
        }
        int i2 = dv;
        while (true) {
            int i3 = i2;
            if (i3 >= C0023aw.eq) {
                return;
            }
            if (i3 >= C0075cu.iR - dC) {
                aAVar.a(O, i3, cu, (f228dv[0] ^ gg) ^ gg);
            }
            i2 = i3 + dC;
        }
    }

    public static void r(aA aAVar) {
        if (bQ.bB == ((f228dv[2] ^ gg) ^ gg) || C0073cs.aJ || bD == 0 || L == null) {
            return;
        }
        for (int i2 = (f228dv[0] ^ gg) ^ gg; i2 < bD; i2++) {
            aAVar.a(L, C0073cs.er[i2], C0073cs.es[i2], (f228dv[5] ^ gg) ^ gg);
        }
    }

    public static void Z() {
        C0023aw.ds = (f228dv[0] ^ gg) ^ gg;
    }

    public static void s(aA aAVar) {
        if (D.N) {
            return;
        }
        for (int i2 = (f228dv[0] ^ gg) ^ gg; i2 < s.size(); i2++) {
            C0056cb c0056cb = (C0056cb) s.elementAt(i2);
            aAVar.g(-aAVar.l(), -aAVar.p());
            if (c0056cb.bH == ((f228dv[6] ^ gg) ^ gg)) {
                for (int i3 = (f228dv[0] ^ gg) ^ gg; i3 < c0056cb.dy; i3++) {
                    aAVar.b(r, (f228dv[0] ^ gg) ^ gg, ((f228dv[19] ^ gg) ^ gg) * c0056cb.du[i3], (f228dv[19] ^ gg) ^ gg, (f228dv[19] ^ gg) ^ gg, (f228dv[0] ^ gg) ^ gg, c0056cb.bs[i3], c0056cb.dz[i3], (f228dv[0] ^ gg) ^ gg);
                }
            }
            if (c0056cb.bH == ((f228dv[34] ^ gg) ^ gg)) {
                aAVar.U((f228dv[35] ^ gg) ^ gg);
                for (int i4 = (f228dv[0] ^ gg) ^ gg; i4 < c0056cb.bV; i4++) {
                    aAVar.a(bb[i4] == ((f228dv[2] ^ gg) ^ gg) ? P : I, c0056cb.bs[i4], c0056cb.dz[i4], (f228dv[5] ^ gg) ^ gg);
                }
            }
        }
    }
}
