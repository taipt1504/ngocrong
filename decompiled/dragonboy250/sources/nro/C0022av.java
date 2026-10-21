package nro;

import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.TextBox;

/* JADX INFO: renamed from: nro.av, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/av.class */
public final class C0022av implements InterfaceC0076cv {
    public String ai;
    public int bF;
    public static String[] s;
    public boolean bs;
    public static boolean bo;
    public int bC;
    private static int[] bp;
    public static int dA;
    public static final int[] bq;

    /* JADX INFO: renamed from: do, reason: not valid java name */
    public static int f171do;
    public int bB;
    public static Image A;
    public static String[] t;
    public static Image B;
    public boolean bh;
    public int bH;
    public static final int ep;
    public static int dF;
    public static int dO;
    public C0063ci v;
    public boolean bw = (bp[0] ^ ep) ^ ep;
    public String R = "";
    public String aj = "";
    public String ak = "";
    public int dY = (bp[0] ^ ep) ^ ep;
    public int dI = (bp[0] ^ ep) ^ ep;
    public int dN = (bp[6] ^ ep) ^ ep;

    /* JADX INFO: renamed from: bg, reason: collision with other field name */
    public int f172bg = (bp[0] ^ ep) ^ ep;
    public int bi = (bp[7] ^ ep) ^ ep;
    public int dU = (bp[0] ^ ep) ^ ep;
    public int cl = (bp[0] ^ ep) ^ ep;
    public int dj = (bp[8] ^ ep) ^ ep;
    public int df = (bp[0] ^ ep) ^ ep;
    public int dy = (bp[0] ^ ep) ^ ep;
    public String ag = "";
    public boolean bv = (bp[5] ^ ep) ^ ep;
    public boolean bg = (bp[5] ^ ep) ^ ep;

    public final void S(int i) {
        this.dN = i;
    }

    public final String c() {
        return this.ai;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void eh() {
        this.bg = (bp[5] ^ ep) ^ ep;
        this.dI += (bp[5] ^ ep) ^ ep;
        if (this.dU > 0) {
            this.dU -= (bp[5] ^ ep) ^ ep;
            if (this.dU == 0) {
                this.cl = (bp[0] ^ ep) ^ ep;
                if (this.dy == ((bp[5] ^ ep) ^ ep) && this.bi != dF) {
                    this.dy = (bp[0] ^ ep) ^ ep;
                }
                this.bi = (bp[7] ^ ep) ^ ep;
                cE();
            }
        }
        if (this.dj > 0) {
            this.dj -= (bp[5] ^ ep) ^ ep;
        }
        if (C0073cs.aC) {
            if (!C0073cs.c((this.bC + this.bB) - ((bp[45] ^ ep) ^ ep), this.bH, (bp[12] ^ ep) ^ ep, this.bF)) {
                if (C0073cs.c(this.bC, this.bH, this.bB, this.bF)) {
                    ek();
                    return;
                } else {
                    this.bs = (bp[0] ^ ep) ^ ep;
                    return;
                }
            }
            this.ai = "";
            this.dY = (bp[0] ^ ep) ^ ep;
            cf();
            cE();
            this.bs = (bp[5] ^ ep) ^ ep;
        }
    }

    public final void P(aA aAVar) {
        if (this.bv) {
            aAVar.e((bp[0] ^ ep) ^ ep, (bp[0] ^ ep) ^ ep, C0073cs.cl, C0073cs.dj);
        }
        boolean z = this.bs;
        if (this.df == ((bp[3] ^ ep) ^ ep)) {
            this.ak = this.aj;
        } else {
            this.ak = this.ai;
        }
        int i = this.bC;
        int i2 = this.bH - ((bp[5] ^ ep) ^ ep);
        int i3 = this.bB;
        int i4 = this.bF;
        int i5 = ((bp[10] ^ ep) ^ ep) + this.f172bg + this.bC;
        int iK = this.bH + ((this.bF - C0026az.p.k()) / ((bp[3] ^ ep) ^ ep));
        String str = this.ag;
        String str2 = this.ak;
        aAVar.U((bp[0] ^ ep) ^ ep);
        if (z) {
            aAVar.b(A, (bp[0] ^ ep) ^ ep, (bp[36] ^ ep) ^ ep, (bp[37] ^ ep) ^ ep, (bp[38] ^ ep) ^ ep, (bp[0] ^ ep) ^ ep, i, i2, (bp[0] ^ ep) ^ ep);
            aAVar.b(A, (bp[0] ^ ep) ^ ep, (bp[39] ^ ep) ^ ep, (bp[37] ^ ep) ^ ep, (bp[38] ^ ep) ^ ep, (bp[0] ^ ep) ^ ep, (i + i3) - ((bp[37] ^ ep) ^ ep), i2, (bp[0] ^ ep) ^ ep);
            aAVar.b(A, (bp[0] ^ ep) ^ ep, (bp[40] ^ ep) ^ ep, (bp[37] ^ ep) ^ ep, (bp[38] ^ ep) ^ ep, (bp[0] ^ ep) ^ ep, (i + i3) - ((bp[30] ^ ep) ^ ep), i2, (bp[0] ^ ep) ^ ep);
            for (int i6 = (bp[0] ^ ep) ^ ep; i6 < (i3 - ((bp[30] ^ ep) ^ ep)) / ((bp[37] ^ ep) ^ ep); i6++) {
                aAVar.b(A, (bp[0] ^ ep) ^ ep, (bp[40] ^ ep) ^ ep, (bp[37] ^ ep) ^ ep, (bp[38] ^ ep) ^ ep, (bp[0] ^ ep) ^ ep, i + ((bp[37] ^ ep) ^ ep) + (i6 * ((bp[37] ^ ep) ^ ep)), i2, (bp[0] ^ ep) ^ ep);
            }
        } else {
            aAVar.b(A, (bp[0] ^ ep) ^ ep, (bp[0] ^ ep) ^ ep, (bp[37] ^ ep) ^ ep, (bp[38] ^ ep) ^ ep, (bp[0] ^ ep) ^ ep, i, i2, (bp[0] ^ ep) ^ ep);
            aAVar.b(A, (bp[0] ^ ep) ^ ep, (bp[41] ^ ep) ^ ep, (bp[37] ^ ep) ^ ep, (bp[38] ^ ep) ^ ep, (bp[0] ^ ep) ^ ep, (i + i3) - ((bp[37] ^ ep) ^ ep), i2, (bp[0] ^ ep) ^ ep);
            aAVar.b(A, (bp[0] ^ ep) ^ ep, (bp[38] ^ ep) ^ ep, (bp[37] ^ ep) ^ ep, (bp[38] ^ ep) ^ ep, (bp[0] ^ ep) ^ ep, (i + i3) - ((bp[30] ^ ep) ^ ep), i2, (bp[0] ^ ep) ^ ep);
            for (int i7 = (bp[0] ^ ep) ^ ep; i7 < (i3 - ((bp[30] ^ ep) ^ ep)) / ((bp[37] ^ ep) ^ ep); i7++) {
                aAVar.b(A, (bp[0] ^ ep) ^ ep, (bp[38] ^ ep) ^ ep, (bp[37] ^ ep) ^ ep, (bp[38] ^ ep) ^ ep, (bp[0] ^ ep) ^ ep, i + ((bp[37] ^ ep) ^ ep) + (i7 * ((bp[37] ^ ep) ^ ep)), i2, (bp[0] ^ ep) ^ ep);
            }
        }
        aAVar.e(i + ((bp[2] ^ ep) ^ ep), i2 + ((bp[5] ^ ep) ^ ep), i3 - ((bp[1] ^ ep) ^ ep), i4);
        if (str2 != null && !str2.equals("")) {
            C0026az.p.b(aAVar, str2, i5, iK, (bp[0] ^ ep) ^ ep);
        } else if (str != null) {
            if (z) {
                C0026az.j.b(aAVar, str, i5, iK + ((bp[3] ^ ep) ^ ep), (bp[0] ^ ep) ^ ep);
            } else {
                C0026az.M.b(aAVar, str, i5, iK + ((bp[3] ^ ep) ^ ep), (bp[0] ^ ep) ^ ep);
            }
        }
        aAVar.U((bp[0] ^ ep) ^ ep);
        if (this.bs && this.bg) {
            if (this.dU == 0 && (this.dj > 0 || (this.dI / ((bp[42] ^ ep) ^ ep)) % ((bp[3] ^ ep) ^ ep) == 0)) {
                aAVar.U((bp[43] ^ ep) ^ ep);
                aAVar.c((((((bp[44] ^ ep) ^ ep) + this.f172bg) + this.bC) + C0026az.p.d(this.ak.substring((bp[0] ^ ep) ^ ep, this.dY))) - ((bp[5] ^ ep) ^ ep), this.bH + ((this.bF - dO) / ((bp[3] ^ ep) ^ ep)) + ((bp[5] ^ ep) ^ ep), (bp[5] ^ ep) ^ ep, dO);
            }
            C0073cs.C(aAVar);
            if (this.ai == null || this.ai.length() <= 0 || !C0073cs.cS || !z) {
                return;
            }
            aAVar.a(B, (this.bC + this.bB) - ((bp[11] ^ ep) ^ ep), this.bH + (this.bF / ((bp[3] ^ ep) ^ ep)) + ((bp[5] ^ ep) ^ ep), (bp[2] ^ ep) ^ ep);
        }
    }

    public final void t(String str) {
        if (str != null) {
            this.bi = (bp[7] ^ ep) ^ ep;
            this.dU = (bp[0] ^ ep) ^ ep;
            this.cl = (bp[0] ^ ep) ^ ep;
            this.ai = str;
            this.ak = str;
            cE();
            this.dY = str.length();
            cf();
        }
    }

    public final void T(int i) {
        this.df = i;
        this.dN = (bp[6] ^ ep) ^ ep;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean d(int i) {
        char upperCase;
        char upperCase2;
        if (i == ((bp[23] ^ ep) ^ ep) || i == ((bp[24] ^ ep) ^ ep) || i == ((bp[25] ^ ep) ^ ep)) {
            ei();
            return (bp[5] ^ ep) ^ ep;
        }
        if (i >= ((bp[19] ^ ep) ^ ep) && i <= ((bp[22] ^ ep) ^ ep) && !bo) {
            bo = (bp[5] ^ ep) ^ ep;
            dA = (bp[0] ^ ep) ^ ep;
            C0008ah.a(Y.b("\u0019\u0002\u000b\u0015\u001c\u001c"), (bp[5] ^ ep) ^ ep);
        }
        if (bo) {
            if (i == ((bp[26] ^ ep) ^ ep)) {
                if (i == this.bi && this.dU < bq[f171do]) {
                    this.ai = new StringBuffer().append(String.valueOf(this.ai.substring((bp[0] ^ ep) ^ ep, this.dY - ((bp[5] ^ ep) ^ ep)))).append(((bp[27] ^ ep) ^ ep) == true ? (char) 1 : (char) 0).toString();
                    this.ak = this.ai;
                    cE();
                    cf();
                    this.bi = (bp[7] ^ ep) ^ ep;
                    return (bp[0] ^ ep) ^ ep;
                }
                this.bi = (bp[26] ^ ep) ^ ep;
            }
            if (i >= ((bp[28] ^ ep) ^ ep)) {
                m(i);
                return (bp[0] ^ ep) ^ ep;
            }
        }
        if (i == dF) {
            this.dy += (bp[5] ^ ep) ^ ep;
            if (this.dy > ((bp[2] ^ ep) ^ ep)) {
                this.dy = (bp[0] ^ ep) ^ ep;
            }
            this.dU = (bp[5] ^ ep) ^ ep;
            this.bi = i;
            return (bp[0] ^ ep) ^ ep;
        }
        if (i == ((bp[29] ^ ep) ^ ep)) {
            i = (bp[30] ^ ep) ^ ep;
        }
        if (i == ((bp[31] ^ ep) ^ ep)) {
            i = (bp[32] ^ ep) ^ ep;
        }
        if (i < ((bp[17] ^ ep) ^ ep) || i > ((bp[32] ^ ep) ^ ep)) {
            this.cl = (bp[0] ^ ep) ^ ep;
            this.bi = (bp[7] ^ ep) ^ ep;
            if (i == ((bp[33] ^ ep) ^ ep)) {
                if (this.dY > 0) {
                    this.dY -= (bp[5] ^ ep) ^ ep;
                    cf();
                    this.dj = (bp[8] ^ ep) ^ ep;
                    return (bp[0] ^ ep) ^ ep;
                }
            } else if (i == ((bp[34] ^ ep) ^ ep)) {
                if (this.dY < this.ai.length()) {
                    this.dY += (bp[5] ^ ep) ^ ep;
                    cf();
                    this.dj = (bp[8] ^ ep) ^ ep;
                    return (bp[0] ^ ep) ^ ep;
                }
            } else {
                if (i == ((bp[35] ^ ep) ^ ep)) {
                    ei();
                    return (bp[0] ^ ep) ^ ep;
                }
                this.bi = i;
            }
        } else if (this.df == 0 || this.df == ((bp[3] ^ ep) ^ ep) || this.df == ((bp[2] ^ ep) ^ ep)) {
            int i2 = i;
            String[] strArr = (this.df == ((bp[3] ^ ep) ^ ep) || this.df == ((bp[2] ^ ep) ^ ep)) ? s : t;
            if (i2 == this.bi) {
                this.cl = (this.cl + ((bp[5] ^ ep) ^ ep)) % strArr[i2 - ((bp[17] ^ ep) ^ ep)].length();
                char cCharAt = strArr[i2 - ((bp[17] ^ ep) ^ ep)].charAt(this.cl);
                if (this.dy == 0) {
                    upperCase2 = Character.toLowerCase(cCharAt);
                } else {
                    upperCase2 = (this.dy == ((bp[5] ^ ep) ^ ep) || this.dy == ((bp[3] ^ ep) ^ ep)) ? Character.toUpperCase(cCharAt) : strArr[i2 - ((bp[17] ^ ep) ^ ep)].charAt(strArr[i2 - ((bp[17] ^ ep) ^ ep)].length() - ((bp[5] ^ ep) ^ ep));
                }
                String string = new StringBuffer().append(String.valueOf(this.ai.substring((bp[0] ^ ep) ^ ep, this.dY - ((bp[5] ^ ep) ^ ep)))).append(upperCase2).toString();
                if (this.dY < this.ai.length()) {
                    string = new StringBuffer().append(String.valueOf(string)).append(this.ai.substring(this.dY, this.ai.length())).toString();
                }
                this.ai = string;
                this.dU = bq[f171do];
                cE();
            } else if (this.ai.length() < this.dN) {
                if (this.dy == ((bp[5] ^ ep) ^ ep) && this.bi != ((bp[7] ^ ep) ^ ep)) {
                    this.dy = (bp[0] ^ ep) ^ ep;
                }
                this.cl = (bp[0] ^ ep) ^ ep;
                char cCharAt2 = strArr[i2 - ((bp[17] ^ ep) ^ ep)].charAt(this.cl);
                if (this.dy == 0) {
                    upperCase = Character.toLowerCase(cCharAt2);
                } else {
                    upperCase = (this.dy == ((bp[5] ^ ep) ^ ep) || this.dy == ((bp[3] ^ ep) ^ ep)) ? Character.toUpperCase(cCharAt2) : strArr[i2 - ((bp[17] ^ ep) ^ ep)].charAt(strArr[i2 - ((bp[17] ^ ep) ^ ep)].length() - ((bp[5] ^ ep) ^ ep));
                }
                String string2 = new StringBuffer().append(String.valueOf(this.ai.substring((bp[0] ^ ep) ^ ep, this.dY))).append(upperCase).toString();
                if (this.dY < this.ai.length()) {
                    string2 = new StringBuffer().append(String.valueOf(string2)).append(this.ai.substring(this.dY, this.ai.length())).toString();
                }
                this.ai = string2;
                this.dU = bq[f171do];
                this.dY += (bp[5] ^ ep) ^ ep;
                cE();
                cf();
            }
            this.bi = i2;
        } else if (this.df == ((bp[5] ^ ep) ^ ep)) {
            m(i);
            this.dU = (bp[5] ^ ep) ^ ep;
        }
        return (bp[5] ^ ep) ^ ep;
    }

    public void cE() {
        if (this.df == ((bp[3] ^ ep) ^ ep)) {
            this.aj = "";
            for (int i = (bp[0] ^ ep) ^ ep; i < this.ai.length(); i++) {
                this.aj = new StringBuffer().append(this.aj).append(Y.b("B")).toString();
            }
            if (this.dU <= 0 || this.dY <= 0) {
                return;
            }
            this.aj = new StringBuffer().append(this.aj.substring((bp[0] ^ ep) ^ ep, this.dY - ((bp[5] ^ ep) ^ ep))).append(this.ai.charAt(this.dY - ((bp[5] ^ ep) ^ ep))).append(this.aj.substring(this.dY, this.aj.length())).toString();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0022av() {
        this.ai = "";
        this.ai = "";
        dO = C0026az.p.k() + ((bp[5] ^ ep) ^ ep);
        this.v = new C0063ci(aM.df, this, (bp[9] ^ ep) ^ ep, (Object) null);
        dA = (bp[0] ^ ep) ^ ep;
        if (C0008ah.c(Y.b("\u0019\u0002\u000b\u0015\u001c\u001c")) == ((bp[5] ^ ep) ^ ep)) {
            bo = (bp[5] ^ ep) ^ ep;
        }
    }

    public final void ei() {
        if (this.dY <= 0 || this.ai.length() <= 0) {
            return;
        }
        this.ai = new StringBuffer().append(this.ai.substring((bp[0] ^ ep) ^ ep, this.dY - ((bp[5] ^ ep) ^ ep))).append(this.ai.substring(this.dY, this.ai.length())).toString();
        this.dY -= (bp[5] ^ ep) ^ ep;
        cf();
        cE();
    }

    public void m(int i) {
        if (i == ((bp[15] ^ ep) ^ ep)) {
            i = (bp[16] ^ ep) ^ ep;
        }
        if (((this.df == ((bp[3] ^ ep) ^ ep) || this.df == ((bp[2] ^ ep) ^ ep)) && ((i < ((bp[17] ^ ep) ^ ep) || i > ((bp[18] ^ ep) ^ ep)) && ((i < ((bp[19] ^ ep) ^ ep) || i > ((bp[20] ^ ep) ^ ep)) && (i < ((bp[21] ^ ep) ^ ep) || i > ((bp[22] ^ ep) ^ ep))))) || this.ai.length() >= this.dN) {
            return;
        }
        String string = new StringBuffer().append(this.ai.substring((bp[0] ^ ep) ^ ep, this.dY)).append((char) i).toString();
        if (this.dY < this.ai.length()) {
            string = new StringBuffer().append(string).append(this.ai.substring(this.dY, this.ai.length())).toString();
        }
        this.ai = string;
        this.dY += (bp[5] ^ ep) ^ ep;
        cE();
        cf();
    }

    public void cf() {
        if (this.df == ((bp[3] ^ ep) ^ ep)) {
            this.ak = this.aj;
        } else {
            this.ak = this.ai;
        }
        if (this.f172bg < 0 && C0026az.p.d(this.ak) + this.f172bg < (this.bB - ((bp[10] ^ ep) ^ ep)) - ((bp[11] ^ ep) ^ ep)) {
            this.f172bg = (this.bB - ((bp[8] ^ ep) ^ ep)) - C0026az.p.d(this.ak);
        }
        if (this.f172bg + C0026az.p.d(this.ak.substring((bp[0] ^ ep) ^ ep, this.dY)) <= 0) {
            this.f172bg = -C0026az.p.d(this.ak.substring((bp[0] ^ ep) ^ ep, this.dY));
            this.f172bg += (bp[12] ^ ep) ^ ep;
        } else if (this.f172bg + C0026az.p.d(this.ak.substring((bp[0] ^ ep) ^ ep, this.dY)) >= this.bB - ((bp[13] ^ ep) ^ ep)) {
            this.f172bg = ((this.bB - ((bp[8] ^ ep) ^ ep)) - C0026az.p.d(this.ak.substring((bp[0] ^ ep) ^ ep, this.dY))) - ((bp[14] ^ ep) ^ ep);
        }
        if (this.f172bg > 0) {
            this.f172bg = (bp[0] ^ ep) ^ ep;
        }
    }

    private static void ej() {
        bp = new int[78];
        bp[0] = ((19 ^ 75) ^ (62 ^ 33)) & (((28 ^ 115) ^ (49 ^ 25)) ^ (-" ".length()));
        bp[1] = (212 ^ 196) ^ (28 ^ 8);
        bp[2] = "   ".length();
        bp[3] = "  ".length();
        bp[4] = (-((-4153) & 31292)) & (-1229) & 93903;
        bp[5] = " ".length();
        bp[6] = (-((-23361) & 24387)) & (-28674) & 30199;
        bp[7] = -((-((-22828) & 31039)) & (-20513) & 30707);
        bp[8] = 73 ^ 67;
        bp[9] = (-24583) & 25582;
        bp[10] = 98 ^ 100;
        bp[11] = (((24 + 74) - 60) + 166) ^ (((178 + 131) - 241) + 125);
        bp[12] = 10 ^ 34;
        bp[13] = 48 ^ 38;
        bp[14] = (37 ^ 81) ^ (28 ^ 100);
        bp[15] = (-16385) & 16816;
        bp[16] = 209 ^ 166;
        bp[17] = 156 ^ 172;
        bp[18] = (144 ^ 155) ^ (47 ^ 29);
        bp[19] = (118 ^ 56) ^ (35 ^ 44);
        bp[20] = 157 ^ 199;
        bp[21] = (((61 + 16) - 36) + 183) ^ (((15 + 59) - 31) + 86);
        bp[22] = (((3 + 0) - (-102)) + 129) ^ (((128 + 82) - 128) + 62);
        bp[23] = (5 ^ 37) ^ (172 ^ 132);
        bp[24] = -(162 ^ 170);
        bp[25] = (((53 ^ 7) + (51 ^ 108)) - (76 ^ 38)) + ((43 + 130) - 61) + 53;
        bp[26] = 99 ^ 78;
        bp[27] = (((109 + 83) - 105) + 68) ^ (((136 + 4) - 95) + 151);
        bp[28] = 42 ^ 10;
        bp[29] = (7 ^ 8) ^ (77 ^ 104);
        bp[30] = (((137 + 102) - 98) + 45) ^ (((100 + 104) - 106) + 30);
        bp[31] = (246 ^ 193) ^ (180 ^ 160);
        bp[32] = (((63 + 48) - 49) + 110) ^ (((55 + 90) - 24) + 30);
        bp[33] = 74 ^ 68;
        bp[34] = (((61 + 51) - 33) + 69) ^ (((61 + 23) - (-18)) + 53);
        bp[35] = (((98 + 85) - 101) + 51) ^ (((76 + 67) - 49) + 56);
        bp[36] = (((58 + 49) - 34) + 135) ^ (((121 + 99) - 152) + 61);
        bp[37] = (52 ^ 111) ^ (127 ^ 57);
        bp[38] = (55 ^ 81) ^ (100 ^ 25);
        bp[39] = (((29 ^ 92) + (58 ^ 93)) - (63 ^ 121)) + (19 ^ 54);
        bp[40] = (126 ^ 95) ^ (197 ^ 136);
        bp[41] = 3 ^ 53;
        bp[42] = (((16 + 125) - 104) + 128) ^ (((29 + 108) - 16) + 39);
        bp[43] = (-((-30143) & 30719)) & (-19459) & 8019815;
        bp[44] = (37 ^ 10) ^ (122 ^ 82);
        bp[45] = (8 ^ 41) ^ (15 ^ 58);
        bp[46] = (188 ^ 193) ^ (3 ^ 108);
        bp[47] = (132 ^ 164) ^ (179 ^ 152);
        bp[48] = 113 ^ 120;
        bp[49] = (158 ^ 185) ^ (64 ^ 118);
        bp[50] = (((91 + 111) - 180) + 126) ^ (((42 + 159) - 60) + 24);
        bp[51] = 8 ^ 77;
        bp[52] = 9 ^ 59;
        bp[53] = (226 ^ 172) ^ (124 ^ 102);
        bp[54] = 132 ^ 183;
        bp[55] = 225 ^ 180;
        bp[56] = 171 ^ 159;
        bp[57] = (164 ^ 148) ^ (111 ^ 27);
        bp[58] = 91 ^ 110;
        bp[59] = 202 ^ 141;
        bp[60] = 248 ^ 178;
        bp[61] = 116 ^ 67;
        bp[62] = 235 ^ 168;
        bp[63] = 6 ^ 62;
        bp[64] = 211 ^ 145;
        bp[65] = (((27 + 87) - 75) + 184) ^ (((136 + 18) - 24) + 16);
        bp[66] = ((80 + 123) - 163) + 88;
        bp[67] = (((55 ^ 84) + (161 ^ 171)) - (236 ^ 172)) + (97 ^ 61);
        bp[68] = (227 ^ 142) ^ (228 ^ 168);
        bp[69] = 55 ^ 70;
        bp[70] = 248 ^ 199;
        bp[71] = (62 ^ 124) ^ "  ".length();
        bp[72] = 240 ^ 137;
        bp[73] = 189 ^ 147;
        bp[74] = (48 ^ 122) ^ (46 ^ 11);
        bp[75] = 51 ^ 35;
        bp[76] = (158 ^ 188) ^ (29 ^ 19);
        bp[77] = (-((-10387) & 15103)) & (-1) & 574929644;
    }

    @Override // nro.InterfaceC0076cv
    public final void a(int i, Object obj) {
        switch (i) {
            case 1000:
                ei();
                break;
        }
    }

    static {
        ej();
        f171do = bp[3];
        int[] iArr = new int[bp[44]];
        iArr[bp[0]] = bp[46];
        iArr[bp[5]] = bp[33];
        iArr[bp[3]] = bp[47];
        iArr[bp[2]] = bp[48];
        iArr[bp[1]] = bp[10];
        iArr[bp[42]] = bp[1];
        iArr[bp[10]] = bp[3];
        bq = iArr;
        dO = bp[0];
        String[] strArr = new String[bp[14]];
        strArr[bp[0]] = Y.b("HE");
        strArr[bp[5]] = Y.b("FY.XI:CMGQCOA_XDTHP\\MC\fLM+HM\u0013\u0018)2SRAV");
        strArr[bp[3]] = Y.b("\t\u0017\rU\u0089\u0085ố\u008cỉ\u0097ịỀềỎởŬệỄờỒởW");
        strArr[bp[2]] = Y.b("\f\u0010\bTŹ\u008c\u009aỔổỌ\u0084ỘẩẦặẨ[");
        strArr[bp[1]] = Y.b("\u000f\u001d\u0007S\u0085\u0089ẻņảA");
        strArr[bp[42]] = Y.b("\u0002\u001e\u0002R");
        strArr[bp[10]] = Y.b("\u0005\u001b\u0001Q\u009b\u0097ẽ\u009aấ\u0081ếẴẽẲẫǎẳẨằẆẋS");
        strArr[bp[44]] = Y.b("\u0018\u0004\u001c\u0014_");
        strArr[bp[23]] = Y.b("\u001c\u0000\u0018_\u0092\u009cẕĆẍǅẇẌẅẊẃW");
        strArr[bp[48]] = Y.b("\u001f\r\u0017\u001dQ\u0098ẁẘẑẀW");
        strArr[bp[8]] = Y.b("B");
        strArr[bp[47]] = Y.b("K");
        t = strArr;
        String[] strArr2 = new String[bp[14]];
        strArr2[bp[0]] = Y.b("X");
        strArr2[bp[5]] = Y.b("Y");
        strArr2[bp[3]] = Y.b("\t\u0017\rU");
        strArr2[bp[2]] = Y.b("\f\u0010\bT");
        strArr2[bp[1]] = Y.b("\u000f\u001d\u0007S");
        strArr2[bp[42]] = Y.b("\u0002\u001e\u0002R");
        strArr2[bp[10]] = Y.b("\u0005\u001b\u0001Q");
        strArr2[bp[44]] = Y.b("\u0018\u0004\u001c\u0014_");
        strArr2[bp[23]] = Y.b("\u001c\u0000\u0018_");
        strArr2[bp[48]] = Y.b("\u001f\r\u0017\u001dQ");
        strArr2[bp[8]] = Y.b("X");
        strArr2[bp[47]] = Y.b("X");
        s = strArr2;
        String[] strArr3 = new String[bp[1]];
        strArr3[bp[0]] = Y.b("\t\u0017\r");
        strArr3[bp[5]] = Y.b(")\u0017\r");
        strArr3[bp[3]] = Y.b(")7-");
        strArr3[bp[2]] = Y.b("YG]");
        dF = bp[47];
        B = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u0017\u001dF\u0005\u0000\u0000"));
        A = bQ.b(Y.b("G\u0018\u000f\u000e\u0006,\u001f\u000e\u000f\u0010A\n\u00111\u0017\u0017\u001c\u0000\u001c\u0002Z\u0001\u0006\tF\u0005\u0000\u0000"));
        int[][] iArr2 = new int[bp[49]][];
        int i = bp[0];
        int[] iArr3 = new int[bp[3]];
        iArr3[bp[0]] = bp[28];
        iArr3[bp[5]] = bp[17];
        iArr2[i] = iArr3;
        int i2 = bp[5];
        int[] iArr4 = new int[bp[3]];
        iArr4[bp[0]] = bp[50];
        iArr4[bp[5]] = bp[51];
        iArr2[i2] = iArr4;
        int i3 = bp[3];
        int[] iArr5 = new int[bp[3]];
        iArr5[bp[0]] = bp[52];
        iArr5[bp[5]] = bp[53];
        iArr2[i3] = iArr5;
        int i4 = bp[2];
        int[] iArr6 = new int[bp[3]];
        iArr6[bp[0]] = bp[54];
        iArr6[bp[5]] = bp[55];
        iArr2[i4] = iArr6;
        int i5 = bp[1];
        int[] iArr7 = new int[bp[3]];
        iArr7[bp[0]] = bp[56];
        iArr7[bp[5]] = bp[57];
        iArr2[i5] = iArr7;
        int i6 = bp[42];
        int[] iArr8 = new int[bp[3]];
        iArr8[bp[0]] = bp[58];
        iArr8[bp[5]] = bp[59];
        iArr2[i6] = iArr8;
        int i7 = bp[10];
        int[] iArr9 = new int[bp[3]];
        iArr9[bp[0]] = bp[41];
        iArr9[bp[5]] = bp[60];
        iArr2[i7] = iArr9;
        int i8 = bp[44];
        int[] iArr10 = new int[bp[3]];
        iArr10[bp[0]] = bp[61];
        iArr10[bp[5]] = bp[62];
        iArr2[i8] = iArr10;
        int i9 = bp[23];
        int[] iArr11 = new int[bp[3]];
        iArr11[bp[0]] = bp[63];
        iArr11[bp[5]] = bp[64];
        iArr2[i9] = iArr11;
        int i10 = bp[48];
        int[] iArr12 = new int[bp[3]];
        iArr12[bp[0]] = bp[18];
        iArr12[bp[5]] = bp[65];
        iArr2[i10] = iArr12;
        int i11 = bp[8];
        int[] iArr13 = new int[bp[3]];
        iArr13[bp[0]] = bp[29];
        iArr13[bp[5]] = bp[66];
        iArr2[i11] = iArr13;
        int i12 = bp[47];
        int[] iArr14 = new int[bp[3]];
        iArr14[bp[0]] = bp[31];
        iArr14[bp[5]] = bp[67];
        iArr2[i12] = iArr14;
        int i13 = bp[14];
        int[] iArr15 = new int[bp[3]];
        iArr15[bp[0]] = bp[68];
        iArr15[bp[5]] = bp[69];
        iArr2[i13] = iArr15;
        int i14 = bp[11];
        int[] iArr16 = new int[bp[3]];
        iArr16[bp[0]] = bp[70];
        iArr16[bp[5]] = bp[21];
        iArr2[i14] = iArr16;
        int i15 = bp[33];
        int[] iArr17 = new int[bp[2]];
        iArr17[bp[0]] = bp[71];
        iArr17[bp[5]] = bp[72];
        iArr17[bp[3]] = bp[22];
        iArr2[i15] = iArr17;
        int i16 = bp[34];
        int[] iArr18 = new int[bp[3]];
        iArr18[bp[0]] = bp[73];
        iArr18[bp[5]] = bp[74];
        iArr2[i16] = iArr18;
        int i17 = bp[75];
        int[] iArr19 = new int[bp[3]];
        iArr19[bp[0]] = bp[76];
        iArr19[bp[5]] = bp[40];
        iArr2[i17] = iArr19;
        ep = bp[77];
    }

    public final void ek() {
        TextBox textBox = new TextBox(this.ag, "", this.dN, (bp[0] ^ ep) ^ ep);
        textBox.addCommand(new Command(aM.dQ, (bp[1] ^ ep) ^ ep, (bp[0] ^ ep) ^ ep));
        textBox.addCommand(new Command(aM.cm, (bp[2] ^ ep) ^ ep, (bp[0] ^ ep) ^ ep));
        textBox.setCommandListener(new bR(this, textBox));
        try {
            if (this.df == ((bp[3] ^ ep) ^ ep)) {
                textBox.setConstraints((bp[4] ^ ep) ^ ep);
            } else if (this.df == ((bp[5] ^ ep) ^ ep)) {
                textBox.setConstraints((bp[3] ^ ep) ^ ep);
            } else {
                textBox.setConstraints((bp[0] ^ ep) ^ ep);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        textBox.setString(this.ai);
        textBox.setMaxSize(this.dN);
        Display.getDisplay(hero69.f545a).setCurrent(textBox);
    }
}
