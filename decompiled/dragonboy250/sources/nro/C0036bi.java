package nro;

import javax.microedition.lcdui.Image;

/* JADX INFO: renamed from: nro.bi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/bi.class */
public final class C0036bi {
    public int dS;
    public int cu;
    public boolean bh;
    public boolean be;
    public boolean bp;
    public static Image v;
    public boolean bs;
    public int di;
    public boolean by;
    public int dM;
    public static cT s;
    public int dY;
    public boolean bd;
    public int dn;
    public int dm;
    public boolean bx;
    public static final int fo;
    public int bu;
    private static int[] cA;
    public int bF;
    public int bH;
    public boolean bG;
    public static Image[] f;
    public int dL = (cA[1] ^ fo) ^ fo;
    public int bB = (cA[2] ^ fo) ^ fo;

    public final void T(aA aAVar) {
        if (this.dn <= ((cA[5] ^ fo) ^ fo) || !this.bp) {
            return;
        }
        aAVar.a(v, this.bH, this.bu + ((cA[9] ^ fo) ^ fo), C0033bf.bB);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0036bi(int i, int i2, int i3, int i4, int i5, boolean z, int i6) {
        this.by = (cA[0] ^ fo) ^ fo;
        this.bH = i;
        this.bu = i2;
        C0007ag.k(new StringBuffer().append(Y.b("<0\"\"8* ;H\rSG")).append(i).append(Y.b("H\fSG")).append(i2).append(Y.b("H\u0001\u0017\u0017\rXR")).append(i5).toString());
        this.cu = i3;
        this.di = i5;
        this.bh = z;
        this.dm = i4;
        this.dn = i6;
        this.dM = (cA[0] ^ fo) ^ fo;
        int i7 = (cA[0] ^ fo) ^ fo;
        while (i7 < ((cA[3] ^ fo) ^ fo)) {
            i7++;
            this.bu += (cA[4] ^ fo) ^ fo;
            if (C0023aw.a(i, this.bu, (cA[5] ^ fo) ^ fo)) {
                if (this.bu % ((cA[6] ^ fo) ^ fo) == 0) {
                    break;
                }
                this.bu -= this.bu % ((cA[6] ^ fo) ^ fo);
                break;
            }
        }
        C0007ag.k(new StringBuffer().append(Y.b("1GSG")).append(this.bu).append(Y.b("EXCJEH_BEXCJEH_BEXCJEH_BEXCJEH_BEXCJEH_BEXCJEH_BEXCJEH_BEXCJEH")).toString());
        this.be = (cA[1] ^ fo) ^ fo;
        this.bd = (cA[0] ^ fo) ^ fo;
        if (this.dn > ((cA[5] ^ fo) ^ fo)) {
            this.bu += (cA[7] ^ fo) ^ fo;
            if (f[(cA[8] ^ fo) ^ fo] == null) {
                f[(cA[8] ^ fo) ^ fo] = bQ.c(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u001f\u000e\u0011\u0017\u000f\u001e\\\u0004\\\u001f\u0006\u0012"));
            }
            if (f[(cA[7] ^ fo) ^ fo] == null) {
                f[(cA[7] ^ fo) ^ fo] = bQ.c(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u001f\u000e\u0011\u0017\u000f\u001e\\\u0007\\\u001f\u0006\u0012"));
            }
            if (v == null) {
                v = bQ.c(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\u000f\u0007\t\u0017A\u0018\u001b\t"));
            }
        } else if (f[i6] == null) {
            f[i6] = bQ.b(new StringBuffer().append(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u001f\u000e\u0011\u0017\u000f\u001e")).append(i6 + ((cA[1] ^ fo) ^ fo)).append(Y.b("F\u0005\u0000\u0000")).toString());
        }
        if (i <= C0075cu.iR || i >= C0075cu.iR + C0073cs.cl || this.bu <= ((cA[3] ^ fo) ^ fo)) {
            return;
        }
        aY.a();
        aY.a();
        this.by = (cA[1] ^ fo) ^ fo;
        aY.a();
    }

    public static void a(C0036bi c0036bi) {
        s.addElement(c0036bi);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void fm() {
        if (this.bd) {
            this.bB = (cA[18] ^ fo) ^ fo;
        }
        if (this.be) {
            this.bB = this.bu;
        }
        if (this.dn > ((cA[5] ^ fo) ^ fo) && this.bs && this.bB != ((cA[18] ^ fo) ^ fo)) {
            if (this.be && this.dM == 0) {
                if (C0073cs.ih % ((cA[8] ^ fo) ^ fo) == 0) {
                    C0011ak.a((cA[1] ^ fo) ^ fo, this.bH, this.bB, (cA[1] ^ fo) ^ fo, (cA[0] ^ fo) ^ fo);
                }
            } else if (this.bd && C0073cs.ih % ((cA[8] ^ fo) ^ fo) == 0) {
                C0011ak.a((cA[1] ^ fo) ^ fo, this.bH, this.bB + ((cA[19] ^ fo) ^ fo), (cA[1] ^ fo) ^ fo, (cA[1] ^ fo) ^ fo);
            }
        }
        this.dS += (cA[1] ^ fo) ^ fo;
        if (this.dS > ((cA[8] ^ fo) ^ fo)) {
            this.dS = (cA[0] ^ fo) ^ fo;
        }
        if (this.be) {
            this.bs = (cA[1] ^ fo) ^ fo;
            this.bx = this.di != 0 ? (cA[1] ^ fo) ^ fo : (cA[0] ^ fo) ^ fo;
            if (this.dn < ((cA[8] ^ fo) ^ fo)) {
                int i = (this.bu - this.bB) >> ((cA[8] ^ fo) ^ fo);
                int i2 = i;
                if (i <= 0) {
                    i2 = (cA[1] ^ fo) ^ fo;
                    this.bs = (cA[0] ^ fo) ^ fo;
                }
                this.bB += i2;
            } else {
                if (C0073cs.ih % ((cA[5] ^ fo) ^ fo) == 0) {
                    this.dL += (cA[1] ^ fo) ^ fo;
                }
                if (this.bu - this.bB < this.dL) {
                    this.bB = this.bu;
                    this.bs = (cA[0] ^ fo) ^ fo;
                } else {
                    this.bB += this.dL;
                }
            }
            if (this.bh && this.di == ((cA[1] ^ fo) ^ fo) && C0059ce.m206c().bn) {
                C0059ce.m206c().gV = this.bH;
                C0059ce.m206c().gq = this.bB - ((cA[20] ^ fo) ^ fo);
                C0059ce.m206c().hw = (cA[7] ^ fo) ^ fo;
                C0075cu.f408bV = this.bH - C0075cu.cu;
                C0075cu.f363do = (this.bB - C0075cu.di) - ((cA[1] ^ fo) ^ fo);
                C0075cu.b.br = (cA[0] ^ fo) ^ fo;
            }
            if (C0075cu.a(this.bF) != null && !this.bh && this.di == ((cA[1] ^ fo) ^ fo) && C0075cu.a(this.bF).bn) {
                C0075cu.a(this.bF).gV = this.bH;
                C0075cu.a(this.bF).gq = this.bB - ((cA[20] ^ fo) ^ fo);
                C0075cu.a(this.bF).hw = (cA[7] ^ fo) ^ fo;
            }
            if (C0007ag.j(this.bB - this.bu) < ((cA[21] ^ fo) ^ fo) && C0023aw.a(this.bH, this.bB, (cA[5] ^ fo) ^ fo)) {
                this.bp = (cA[1] ^ fo) ^ fo;
                if (this.dn < ((cA[8] ^ fo) ^ fo)) {
                    aY.a();
                    if (this.bB % ((cA[6] ^ fo) ^ fo) != 0) {
                        this.bB -= this.bB % ((cA[6] ^ fo) ^ fo);
                    }
                    this.dM += (cA[1] ^ fo) ^ fo;
                    if (this.dM > ((cA[16] ^ fo) ^ fo)) {
                        this.dM = (cA[0] ^ fo) ^ fo;
                        this.be = (cA[0] ^ fo) ^ fo;
                        this.bd = (cA[1] ^ fo) ^ fo;
                        this.bs = (cA[0] ^ fo) ^ fo;
                    }
                    if (this.di == ((cA[1] ^ fo) ^ fo)) {
                        if (this.bh) {
                            C0059ce.m206c().bn = (cA[0] ^ fo) ^ fo;
                        } else if (C0075cu.a(this.bF) != null) {
                            C0075cu.a(this.bF).bn = (cA[0] ^ fo) ^ fo;
                        }
                        this.bx = (cA[0] ^ fo) ^ fo;
                    }
                } else {
                    this.bB = this.bu;
                    if (!this.bG) {
                        C0011ak.a((cA[22] ^ fo) ^ fo, this.bH + ((cA[7] ^ fo) ^ fo), this.bB + ((cA[23] ^ fo) ^ fo), (cA[1] ^ fo) ^ fo, (cA[0] ^ fo) ^ fo);
                        C0075cu.iK = (cA[16] ^ fo) ^ fo;
                        this.bG = (cA[1] ^ fo) ^ fo;
                    }
                    this.dM += (cA[1] ^ fo) ^ fo;
                    if (this.dM > ((cA[20] ^ fo) ^ fo)) {
                        this.dM = (cA[0] ^ fo) ^ fo;
                        this.be = (cA[0] ^ fo) ^ fo;
                        this.bd = (cA[1] ^ fo) ^ fo;
                        this.bs = (cA[0] ^ fo) ^ fo;
                    }
                    if (this.di == ((cA[1] ^ fo) ^ fo)) {
                        if (this.bh) {
                            C0059ce.m206c().bn = (cA[0] ^ fo) ^ fo;
                        } else if (C0075cu.a(this.bF) != null) {
                            C0075cu.a(this.bF).bn = (cA[0] ^ fo) ^ fo;
                        }
                        this.bx = (cA[0] ^ fo) ^ fo;
                    }
                }
            }
        } else if (this.bd) {
            this.dM += (cA[1] ^ fo) ^ fo;
            if (this.dM > ((cA[20] ^ fo) ^ fo)) {
                int i3 = ((this.bu + ((cA[6] ^ fo) ^ fo)) - this.bB) >> ((cA[8] ^ fo) ^ fo);
                int i4 = i3;
                if (i3 > ((cA[20] ^ fo) ^ fo)) {
                    i4 = (cA[20] ^ fo) ^ fo;
                }
                this.bB -= i4;
                this.bs = (cA[1] ^ fo) ^ fo;
            } else {
                if (this.dM == ((cA[23] ^ fo) ^ fo) && this.by) {
                    aY.a();
                }
                if (this.dM > 0 && this.di == 0) {
                    if (this.bh) {
                        C0059ce.m206c().bn = (cA[0] ^ fo) ^ fo;
                        if (C0059ce.m206c().hw != ((cA[23] ^ fo) ^ fo)) {
                            C0059ce.m206c().hw = (cA[8] ^ fo) ^ fo;
                        }
                        C0059ce.m206c().dy = (cA[24] ^ fo) ^ fo;
                    } else if (C0075cu.a(this.bF) != null) {
                        C0075cu.a(this.bF).bn = (cA[0] ^ fo) ^ fo;
                        if (C0075cu.a(this.bF).hw != ((cA[23] ^ fo) ^ fo)) {
                            C0075cu.a(this.bF).hw = (cA[8] ^ fo) ^ fo;
                        }
                        C0075cu.a(this.bF).dy = (cA[24] ^ fo) ^ fo;
                    }
                    this.bx = (cA[0] ^ fo) ^ fo;
                }
                if (this.dM > ((cA[4] ^ fo) ^ fo) && this.di == 0) {
                    if (this.bh) {
                        C0059ce.m206c().bn = (cA[1] ^ fo) ^ fo;
                    } else if (C0075cu.a(this.bF) != null) {
                        C0075cu.a(this.bF).gV = this.bH;
                        C0075cu.a(this.bF).gq = this.bB;
                        C0075cu.a(this.bF).bn = (cA[1] ^ fo) ^ fo;
                    }
                    this.bx = (cA[1] ^ fo) ^ fo;
                }
            }
            if (this.bh) {
                if (this.di == 0) {
                    C0075cu.f408bV = this.bH - C0075cu.cu;
                    C0075cu.f363do = (this.bB - C0075cu.di) - ((cA[1] ^ fo) ^ fo);
                }
                if (this.di == ((cA[1] ^ fo) ^ fo)) {
                    C0075cu.b.br = (cA[1] ^ fo) ^ fo;
                }
            }
            if (this.bB <= ((cA[18] ^ fo) ^ fo)) {
                if (this.bh && this.di == 0) {
                    C0064cj.bj = (cA[0] ^ fo) ^ fo;
                    C0059ce.ca = (cA[1] ^ fo) ^ fo;
                }
                if (!this.bh && C0075cu.a(this.bF) != null && this.di == 0) {
                    C0075cu.Z.removeElement(C0075cu.a(this.bF));
                }
                if (this.dn < ((cA[8] ^ fo) ^ fo)) {
                    s.removeElement(this);
                } else {
                    this.bB = (cA[18] ^ fo) ^ fo;
                    this.dY += (cA[1] ^ fo) ^ fo;
                    if (this.dY > ((cA[25] ^ fo) ^ fo)) {
                        this.dY = (cA[0] ^ fo) ^ fo;
                        s.removeElement(this);
                    }
                }
            }
        }
        if (!this.bs || this.dn >= ((cA[8] ^ fo) ^ fo) || C0007ag.j(this.bB - this.bu) > ((cA[21] ^ fo) ^ fo) || C0073cs.ih % ((cA[2] ^ fo) ^ fo) != 0) {
            return;
        }
        C0068cn.a(new C0069co((cA[26] ^ fo) ^ fo, this.bH, this.bu + ((cA[9] ^ fo) ^ fo), (cA[5] ^ fo) ^ fo, (cA[1] ^ fo) ^ fo, (cA[27] ^ fo) ^ fo));
    }

    public final void U(aA aAVar) {
        if (C0059ce.aU || this.bH < C0075cu.iR || this.bH > C0075cu.iR + C0073cs.cl) {
            return;
        }
        C0003ac c0003ac = C0075cu.f371a[this.cu];
        int i = (cA[0] ^ fo) ^ fo;
        int i2 = (cA[0] ^ fo) ^ fo;
        if (this.dn == 0) {
            i = (cA[10] ^ fo) ^ fo;
            i2 = (cA[11] ^ fo) ^ fo;
        }
        if (this.dn == ((cA[1] ^ fo) ^ fo)) {
            i = (cA[12] ^ fo) ^ fo;
            i2 = (cA[13] ^ fo) ^ fo;
        }
        if (this.dn == ((cA[5] ^ fo) ^ fo)) {
            i = (cA[14] ^ fo) ^ fo;
            i2 = (cA[15] ^ fo) ^ fo;
        }
        if (this.bx && this.dn < ((cA[8] ^ fo) ^ fo)) {
            C0020at.b(aAVar, c0003ac.a[C0059ce.f243b[(cA[0] ^ fo) ^ fo][(cA[0] ^ fo) ^ fo][(cA[0] ^ fo) ^ fo]].q, this.bH + (this.dm == ((cA[1] ^ fo) ^ fo) ? i : -i), this.bB - i2, this.dm == ((cA[1] ^ fo) ^ fo) ? (cA[0] ^ fo) ^ fo : (cA[5] ^ fo) ^ fo, C0033bf.bC);
        }
        if (this.dn < ((cA[8] ^ fo) ^ fo)) {
            aAVar.b(f[this.dn], (cA[0] ^ fo) ^ fo, (cA[0] ^ fo) ^ fo, aA.a(f[this.dn]), aA.d(f[this.dn]), this.dm == ((cA[1] ^ fo) ^ fo) ? (cA[5] ^ fo) ^ fo : (cA[0] ^ fo) ^ fo, this.bH, this.bB, C0033bf.bB);
            return;
        }
        if (this.be) {
            if (this.dM > ((cA[16] ^ fo) ^ fo)) {
                aAVar.b(f[(cA[7] ^ fo) ^ fo], (cA[0] ^ fo) ^ fo, (cA[0] ^ fo) ^ fo, aA.a(f[(cA[7] ^ fo) ^ fo]), aA.d(f[(cA[7] ^ fo) ^ fo]), this.dm == ((cA[1] ^ fo) ^ fo) ? (cA[5] ^ fo) ^ fo : (cA[0] ^ fo) ^ fo, this.dm == ((cA[1] ^ fo) ^ fo) ? this.bH - ((cA[17] ^ fo) ^ fo) : this.bH + ((cA[17] ^ fo) ^ fo), this.bB + ((cA[5] ^ fo) ^ fo), C0033bf.bB);
                return;
            } else {
                aAVar.b(f[(cA[8] ^ fo) ^ fo], (cA[0] ^ fo) ^ fo, (cA[0] ^ fo) ^ fo, aA.a(f[(cA[8] ^ fo) ^ fo]), aA.d(f[(cA[8] ^ fo) ^ fo]), this.dm == ((cA[1] ^ fo) ^ fo) ? (cA[5] ^ fo) ^ fo : (cA[0] ^ fo) ^ fo, this.bH, this.bB, C0033bf.bB);
                return;
            }
        }
        if (this.dM < ((cA[9] ^ fo) ^ fo)) {
            aAVar.b(f[(cA[7] ^ fo) ^ fo], (cA[0] ^ fo) ^ fo, (cA[0] ^ fo) ^ fo, aA.a(f[(cA[7] ^ fo) ^ fo]), aA.d(f[(cA[7] ^ fo) ^ fo]), this.dm == ((cA[1] ^ fo) ^ fo) ? (cA[5] ^ fo) ^ fo : (cA[0] ^ fo) ^ fo, this.dm == ((cA[1] ^ fo) ^ fo) ? this.bH - ((cA[17] ^ fo) ^ fo) : this.bH + ((cA[17] ^ fo) ^ fo), this.bB + ((cA[5] ^ fo) ^ fo), C0033bf.bB);
        } else {
            aAVar.b(f[(cA[8] ^ fo) ^ fo], (cA[0] ^ fo) ^ fo, (cA[0] ^ fo) ^ fo, aA.a(f[(cA[8] ^ fo) ^ fo]), aA.d(f[(cA[8] ^ fo) ^ fo]), this.dm == ((cA[1] ^ fo) ^ fo) ? (cA[5] ^ fo) ^ fo : (cA[0] ^ fo) ^ fo, this.bH, this.bB, C0033bf.bB);
        }
    }

    private static void fn() {
        cA = new int[29];
        cA[0] = ((((96 + 112) - 163) + 124) ^ (((99 + 129) - 114) + 32)) & (((144 ^ 169) ^ "  ".length()) ^ (-" ".length()));
        cA[1] = " ".length();
        cA[2] = (((124 + 149) - 84) + 4) ^ (((166 + 24) - 39) + 45);
        cA[3] = (227 ^ 137) ^ (37 ^ 43);
        cA[4] = (((104 + 37) - (-24)) + 5) ^ (((114 + 133) - 170) + 89);
        cA[5] = "  ".length();
        cA[6] = 159 ^ 135;
        cA[7] = (187 ^ 197) ^ (81 ^ 43);
        cA[8] = "   ".length();
        cA[9] = (((49 + 115) - 157) + 127) ^ (((143 + 37) - 133) + 99);
        cA[10] = (((90 + 9) - 56) + 116) ^ (((137 + 78) - 91) + 20);
        cA[11] = 180 ^ 156;
        cA[12] = 98 ^ 101;
        cA[13] = (((71 + 181) - 227) + 222) ^ (((99 + 139) - 171) + 125);
        cA[14] = (((80 + 53) - 94) + 94) ^ (((3 + 119) - (-4)) + 25);
        cA[15] = 140 ^ 184;
        cA[16] = (180 ^ 157) ^ (7 ^ 36);
        cA[17] = (235 ^ 164) ^ (216 ^ 156);
        cA[18] = -(199 ^ 151);
        cA[19] = (52 ^ 13) ^ (74 ^ 99);
        cA[20] = (52 ^ 15) ^ (159 ^ 186);
        cA[21] = (245 ^ 192) ^ (92 ^ 91);
        cA[22] = (103 ^ 16) ^ (46 ^ 5);
        cA[23] = (((16 + 125) - 14) + 4) ^ (((102 + 77) - 95) + 57);
        cA[24] = -"   ".length();
        cA[25] = 210 ^ 130;
        cA[26] = (86 ^ 33) ^ (212 ^ 176);
        cA[27] = -" ".length();
        cA[28] = (-((-3649) & 3917)) & (-50) & 574925245;
    }

    static {
        fn();
        s = new cT(Y.b("\u001e!\u000b\u000b\r\u0015\u001d\u001d\u001c"));
        f = new Image[cA[2]];
        fo = cA[28];
    }
}
