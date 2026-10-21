package nro;

import javax.microedition.lcdui.Image;

/* JADX INFO: renamed from: nro.cd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: Dragonboy250 v3.5.jar:nro/cd.class */
public final class C0058cd {
    public int bC;
    public int bF;
    public int di;
    public short i;
    public static int[] dC;
    public int cu;
    private static int[] dD;
    public int bD;
    public byte ak;
    public static byte[] l;
    public int bH;
    public static final int gi;
    public static cT J;
    public static cT K;
    public int[] bc;
    public static cS c;
    public int[] bd;
    public int dO = (dD[0] ^ gi) ^ gi;
    public int dP = (dD[0] ^ gi) ^ gi;

    public final void Z(aA aAVar) {
        if (D.N || C0059ce.aU) {
            return;
        }
        if (this.i != ((dD[2] ^ gi) ^ gi) || C0075cu.m227a().gD < ((dD[3] ^ gi) ^ gi)) {
            int i = C0075cu.iR;
            int i2 = C0075cu.iW;
            Image image = (Image) c.get(String.valueOf((int) this.i));
            if (image == null || this.i == ((dD[4] ^ gi) ^ gi)) {
                return;
            }
            if (this.ak == ((dD[5] ^ gi) ^ gi)) {
                this.dO = ((-i) / ((dD[6] ^ gi) ^ gi)) + ((dD[7] ^ gi) ^ gi);
            }
            if (this.i == ((dD[8] ^ gi) ^ gi) && this.ak == ((dD[9] ^ gi) ^ gi)) {
                this.dO = ((-i) / ((dD[9] ^ gi) ^ gi)) + ((dD[10] ^ gi) ^ gi);
            }
            if ((this.i == ((dD[11] ^ gi) ^ gi) || this.i == ((dD[12] ^ gi) ^ gi) || this.i == ((dD[13] ^ gi) ^ gi) || this.i == ((dD[14] ^ gi) ^ gi)) && this.ak == ((dD[9] ^ gi) ^ gi)) {
                this.dO = ((-i) / ((dD[9] ^ gi) ^ gi)) + ((dD[10] ^ gi) ^ gi);
            }
            if (j() && this.ak < ((dD[5] ^ gi) ^ gi)) {
                this.dO = (-(i >> ((dD[5] ^ gi) ^ gi))) + ((dD[15] ^ gi) ^ gi);
                this.dP = (i2 >> ((dD[16] ^ gi) ^ gi)) - ((dD[17] ^ gi) ^ gi);
            }
            int i3 = this.bF + this.cu + this.dO;
            int i4 = this.bD + this.di + this.dP;
            if (this.bF + this.cu + image.getWidth() + this.dO >= i && this.bF + this.cu + this.dO <= i + C0073cs.cl && this.bD + this.di + this.dP + image.getHeight() >= i2 && this.bD + this.di + this.dP <= i2 + C0073cs.dj) {
                aAVar.b(image, (dD[0] ^ gi) ^ gi, (dD[0] ^ gi) ^ gi, aA.a(image), aA.d(image), this.bH, this.bF + this.cu + this.dO, this.bD + this.di + this.dP, (dD[0] ^ gi) ^ gi);
                if (this.i == ((dD[18] ^ gi) ^ gi) && C0023aw.f175h != ((dD[19] ^ gi) ^ gi)) {
                    aAVar.e(i3, i4 + ((dD[20] ^ gi) ^ gi), (dD[21] ^ gi) ^ gi, (dD[22] ^ gi) ^ gi);
                    for (int i5 = (dD[0] ^ gi) ^ gi; i5 < ((dD[6] ^ gi) ^ gi); i5++) {
                        aAVar.b(C0023aw.y, (dD[0] ^ gi) ^ gi, ((C0073cs.ih % ((dD[23] ^ gi) ^ gi)) >> ((dD[6] ^ gi) ^ gi)) * ((dD[20] ^ gi) ^ gi), (dD[20] ^ gi) ^ gi, (dD[20] ^ gi) ^ gi, (dD[0] ^ gi) ^ gi, i3 + (i5 * ((dD[20] ^ gi) ^ gi)), i4 + ((dD[20] ^ gi) ^ gi), (dD[0] ^ gi) ^ gi);
                    }
                    aAVar.e(C0075cu.iR, C0075cu.iW, C0075cu.bF, C0075cu.bD);
                }
            }
            if (!C0023aw.m() || this.i <= ((dD[24] ^ gi) ^ gi) || this.i == ((dD[25] ^ gi) ^ gi) || this.i == ((dD[26] ^ gi) ^ gi) || this.i == ((dD[27] ^ gi) ^ gi) || this.i == ((dD[28] ^ gi) ^ gi) || this.i == ((dD[29] ^ gi) ^ gi) || this.i == ((dD[30] ^ gi) ^ gi) || this.i == ((dD[31] ^ gi) ^ gi) || this.i == ((dD[32] ^ gi) ^ gi) || this.i == ((dD[33] ^ gi) ^ gi) || C0023aw.eq - ((this.bF + this.cu) + this.dO) < i || C0023aw.eq - (((this.bF + this.cu) + this.dO) + image.getWidth()) > i + C0073cs.cl || this.bD + this.di + this.dP + image.getHeight() < i2 || this.bD + this.di + this.dP > i2 + C0073cs.dj) {
                return;
            }
            if (this.i < ((dD[34] ^ gi) ^ gi) || this.i >= ((dD[35] ^ gi) ^ gi)) {
                aAVar.b(image, (dD[0] ^ gi) ^ gi, (dD[0] ^ gi) ^ gi, aA.a(image), aA.d(image), (dD[6] ^ gi) ^ gi, (C0023aw.eq - ((this.bF + this.cu) + this.dO)) - aA.a(image), this.bD + this.di + this.dP, (dD[0] ^ gi) ^ gi);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean c(String str) {
        for (int i = (dD[0] ^ gi) ^ gi; i < K.size(); i++) {
            if (((String) K.elementAt(i)).equals(str)) {
                return (dD[1] ^ gi) ^ gi;
            }
        }
        return (dD[0] ^ gi) ^ gi;
    }

    public static void Z() {
        c.clear();
        K.removeAllElements();
        J.removeAllElements();
    }

    private static void gl() {
        dD = new int[63];
        dD[0] = (229 ^ 162) & ((74 ^ 13) ^ (-1));
        dD[1] = " ".length();
        dD[2] = (-((-18839) & 19927)) & (-25089) & 26455;
        dD[3] = (120 ^ 27) ^ (2 ^ 15);
        dD[4] = 20 ^ 116;
        dD[5] = 76 ^ 72;
        dD[6] = "  ".length();
        dD[7] = (((177 + 162) - 300) + 180) ^ (((176 + 148) - 159) + 26);
        dD[8] = 179 ^ 175;
        dD[9] = "   ".length();
        dD[10] = ((151 + 80) - 32) + 1;
        dD[11] = 234 ^ 169;
        dD[12] = (43 ^ 105) ^ (180 ^ 178);
        dD[13] = (218 ^ 176) ^ (123 ^ 84);
        dD[14] = (126 ^ 22) ^ (42 ^ 4);
        dD[15] = 83 ^ 97;
        dD[16] = (((31 + 75) - 13) + 60) ^ (((54 + 82) - 114) + 134);
        dD[17] = (37 ^ 109) ^ (209 ^ 150);
        dD[18] = (((130 + 36) - 91) + 59) ^ (((62 + 56) - (-12)) + 11);
        dD[19] = (34 ^ 112) ^ (45 ^ 5);
        dD[20] = (166 ^ 185) ^ (1 ^ 6);
        dD[21] = (32 ^ 102) ^ (81 ^ 39);
        dD[22] = 26 ^ 20;
        dD[23] = 200 ^ 192;
        dD[24] = ((110 + 26) - 111) + 112;
        dD[25] = (((216 ^ 154) + (84 ^ 55)) - (203 ^ 176)) + (203 ^ 185);
        dD[26] = (((38 ^ 105) + (30 ^ 45)) - (86 ^ 68)) + (74 ^ 101);
        dD[27] = (((125 ^ 33) + (24 ^ 28)) - (103 ^ 35)) + ((116 + 123) - 227) + 117;
        dD[28] = (((109 ^ 113) + (100 ^ 119)) - (191 ^ 165)) + ((38 + 19) - (-50)) + 37;
        dD[29] = (((30 ^ 86) + (134 ^ 196)) - (38 ^ 116)) + (226 ^ 141);
        dD[30] = ((55 + 88) - 3) + 28;
        dD[31] = ((127 + 11) - 98) + 129;
        dD[32] = (((37 ^ 4) + (57 ^ 28)) - (-(146 ^ 152))) + (242 ^ 168);
        dD[33] = (((((64 + 139) - 49) + 42) + (((197 + 79) - 118) + 77)) - ((-11792) & 12095)) + (0 ^ 111);
        dD[34] = (((((173 + 0) - 65) + 70) + (((76 + 91) - 145) + 115)) - (228 ^ 186)) + (161 ^ 181);
        dD[35] = (-2245) & 2510;
        dD[36] = (((12 + 137) - 79) + 89) ^ (((70 + 50) - 78) + 99);
        dD[37] = (209 ^ 134) ^ (169 ^ 177);
        dD[38] = 201 ^ 153;
        dD[39] = (95 ^ 102) ^ (107 ^ 3);
        dD[40] = 101 ^ 48;
        dD[41] = (107 ^ 113) ^ (213 ^ 153);
        dD[42] = 156 ^ 198;
        dD[43] = (((159 + 42) - 132) + 109) ^ (((21 + 94) - (-8)) + 57);
        dD[44] = (151 ^ 175) ^ (227 ^ 128);
        dD[45] = (((48 + 137) - 93) + 86) ^ (((5 + 155) - 154) + 175);
        dD[46] = (69 ^ 9) ^ (156 ^ 140);
        dD[47] = (((85 + 126) - 204) + 205) ^ (((182 + 42) - 168) + 127);
        dD[48] = (((76 + 84) - 119) + 119) ^ (((111 + 135) - 96) + 19);
        dD[49] = 173 ^ 167;
        dD[50] = 72 ^ 45;
        dD[51] = 42 ^ 76;
        dD[52] = (((53 + 95) - 103) + 105) ^ (((14 + 96) - 82) + 126);
        dD[53] = (73 ^ 81) ^ (((58 + 39) - 20) + 50);
        dD[54] = (((49 + 10) - (-62)) + 45) ^ (((133 + 110) - 177) + 105);
        dD[55] = (((36 + 232) - 66) + 34) ^ (((30 + 45) - 72) + 129);
        dD[56] = 224 ^ 137;
        dD[57] = 37 ^ 79;
        dD[58] = (49 ^ 33) ^ ((96 ^ 89) & ((57 ^ 0) ^ (-1)));
        dD[59] = 107 ^ 0;
        dD[60] = 162 ^ 179;
        dD[61] = 30 ^ 114;
        dD[62] = (-((-2433) & 20380)) & (-1) & 574942875;
    }

    static {
        gl();
        c = new cS(Y.b("\u0001\u0018\t)\r\u0012R-\u000f<\u001a\u0002\u0005"));
        K = new cT(Y.b("\u001e>\u000b\u001e&\u0000\u0005\u001c"));
        J = new cT(Y.b("\u001e>\u000b\u001e$\u0004\u0001\u001b"));
        int[] iArr = new int[dD[36]];
        iArr[dD[0]] = dD[37];
        iArr[dD[1]] = dD[38];
        iArr[dD[6]] = dD[39];
        iArr[dD[9]] = dD[40];
        iArr[dD[5]] = dD[41];
        iArr[dD[16]] = dD[42];
        iArr[dD[43]] = dD[44];
        iArr[dD[45]] = dD[46];
        iArr[dD[23]] = dD[47];
        iArr[dD[48]] = dD[7];
        iArr[dD[49]] = dD[50];
        iArr[dD[18]] = dD[51];
        iArr[dD[52]] = dD[53];
        iArr[dD[54]] = dD[55];
        iArr[dD[22]] = dD[56];
        iArr[dD[17]] = dD[57];
        iArr[dD[58]] = dD[59];
        iArr[dD[60]] = dD[61];
        dC = iArr;
        gi = dD[62];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean j() {
        for (int i = (dD[0] ^ gi) ^ gi; i < dC.length; i++) {
            if (this.i == dC[i]) {
                return (dD[1] ^ gi) ^ gi;
            }
        }
        return (dD[0] ^ gi) ^ gi;
    }
}
