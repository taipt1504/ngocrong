package org.microemu.device.j2se;

import emu.cK968;
import java.net.URL;
import java.util.Enumeration;
import java.util.Hashtable;
import javax.microedition.lcdui.Font;
import org.microemu.device.impl.FontManagerImpl;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/j2se/J2SEFontManager.class */
public class J2SEFontManager implements FontManagerImpl {
    public static /* synthetic */ String c;
    public static /* synthetic */ String b;
    public static /* synthetic */ String a;
    public static /* synthetic */ int d;
    public static /* synthetic */ int e;
    public /* synthetic */ Hashtable g = new Hashtable();
    public static /* synthetic */ int f;
    public /* synthetic */ boolean h;
    private static short[] fD = new short[111];

    @Override // org.microemu.device.FontManager
    public int getHeight(Font llllllIIIIlllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return a(llllllIIIIlllIl).getHeight();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    static {
        mS_i0(fD);
        a = mS(0, 9, 43051);
        b = mS(9, 10, 43659);
        c = mS(0, 9, 43051);
        d = 9;
        e = 11;
        f = 13;
    }

    @Override // org.microemu.device.impl.FontManagerImpl
    public org.microemu.device.impl.Font createSystemFont(String lllllIlllIIllII, String lllllIlllIIlIll, int lllllIlllIIlIlI, boolean lllllIlllIIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new J2SESystemFont(lllllIlllIIllII, lllllIlllIIlIll, lllllIlllIIlIlI, lllllIlllIIlIIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public boolean getAntialiasing() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.h;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.impl.FontManagerImpl
    public void setFont(String lllllIllllllllI, String lllllIlllllllIl, String lllllIlllllllII, org.microemu.device.impl.Font lllllIllllllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lllllIllllllIlI = ((cK968.K[11] + 249) ^ 885) - 790947335;
        if (lllllIllllllllI.equalsIgnoreCase(mS(cK968.K[4] ^ 903688181, ((cK968.K[4] + 520) ^ 94) - 903688618, cK968.K[14] - 586604987))) {
            lllllIllllllIlI = cK968.K[5] - 1168746791;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (lllllIllllllllI.equalsIgnoreCase(mS(cK968.K[4] - 903688141, cK968.K[7] ^ 249687412, ((cK968.K[12] ^ 401) + 864) ^ 1055456071))) {
            lllllIllllllIlI = ((cK968.K[6] + 244) ^ 242) - 368121882;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (lllllIllllllllI.equalsIgnoreCase(mS(((cK968.K[6] + 388) ^ 247) - 368122253, (-1518186679) + cK968.K[9], cK968.K[3] ^ 954794767))) {
            lllllIllllllIlI = cK968.K[13] - 570463711;
        }
        String lowerCase = lllllIlllllllIl.toLowerCase();
        if (lowerCase.indexOf(mS(((cK968.K[2] + 714) ^ 165) - 1318589225, cK968.K[12] ^ 1055413691, cK968.K[9] - 1518141758)) != (((cK968.K[9] ^ 808) + 936) ^ (-1518188436))) {
            lllllIllllllIlI = lllllIllllllIlI;
        }
        if (lowerCase.indexOf(mS(((cK968.K[0] + 194) ^ 441) - 1240755506, (-570463771) + cK968.K[13], cK968.K[6] ^ 368163071)) != (((cK968.K[15] ^ 262) + 4) ^ (-503729720))) {
            lllllIllllllIlI |= ((cK968.K[7] ^ 553) + 602) ^ 249688495;
        }
        if (lowerCase.indexOf(mS(((cK968.K[15] ^ 799) + 720) ^ 503729869, ((cK968.K[10] ^ 391) + 502) ^ 221372091, ((cK968.K[5] ^ 574) + 734) ^ 1168706834)) != (cK968.K[7] ^ (-249687422))) {
            lllllIllllllIlI |= ((cK968.K[7] + 201) ^ 595) - 249687059;
        }
        if (lowerCase.indexOf(mS(cK968.K[13] - 570463714, ((cK968.K[2] + 110) ^ 745) - 1318589301, ((cK968.K[7] ^ 748) + 697) ^ 249647941)) != (cK968.K[3] ^ (-954838594))) {
            lllllIllllllIlI |= ((cK968.K[2] + 230) ^ 977) - 1318588891;
        }
        if (lllllIlllllllII.equalsIgnoreCase(mS(((cK968.K[7] + 871) ^ 141) - 249688098, ((cK968.K[10] ^ 984) + 912) ^ 221372973, (-1168705285) + cK968.K[5]))) {
            lllllIllllllIlI |= cK968.K[9] - 1518186683;
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (lllllIlllllllII.equalsIgnoreCase(mS(((cK968.K[5] ^ 598) + 452) ^ 1168747897, cK968.K[12] ^ 1055413688, cK968.K[9] ^ 1518146349))) {
            lllllIllllllIlI = lllllIllllllIlI;
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        } else if (lllllIlllllllII.equalsIgnoreCase(mS(((cK968.K[5] ^ 247) + 229) ^ 1168747239, ((cK968.K[14] + 653) ^ 333) - 586649263, ((cK968.K[12] + 434) ^ 403) - 1055371818))) {
            lllllIllllllIlI |= cK968.K[7] - 249687405;
        }
        this.g.put(Integer.valueOf(lllllIllllllIlI), lllllIllllllIll);
    }

    public final org.microemu.device.impl.Font a(Font llllllIIlIIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int face = (((cK968.K[11] + 249) ^ 885) - 790947335) | llllllIIlIIlIll.getFace() | llllllIIlIIlIll.getStyle() | llllllIIlIIlIll.getSize();
        org.microemu.device.impl.Font font = (org.microemu.device.impl.Font) this.g.get(Integer.valueOf(face));
        org.microemu.device.impl.Font j2SESystemFont = font;
        if (font == null) {
            String llllllIIlIIllll = null;
            if (llllllIIlIIlIll.getFace() == 0) {
                llllllIIlIIllll = a;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (llllllIIlIIlIll.getFace() == (cK968.K[4] ^ 903688134)) {
                llllllIIlIIllll = b;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (llllllIIlIIlIll.getFace() == ((cK968.K[4] + 520) ^ 94) - 903688560) {
                llllllIIlIIllll = c;
            }
            String llllllIIlIIlllI = mS(cK968.K[14] - 586648853, cK968.K[5] - 1168746790, cK968.K[4] - 903646144);
            llllllIIlIIlIll.getStyle();
            if ((llllllIIlIIlIll.getStyle() & (cK968.K[7] ^ 249687420)) != 0) {
                llllllIIlIIlllI = llllllIIlIIlllI + mS(((cK968.K[12] ^ 401) + 864) ^ 1055414231, ((cK968.K[6] + 244) ^ 242) - 368121909, ((cK968.K[6] + 388) ^ 247) - 368079896);
            }
            if ((llllllIIlIIlIll.getStyle() & ((-1518186689) + cK968.K[9])) != 0) {
                llllllIIlIIlllI = llllllIIlIIlllI + mS(cK968.K[3] ^ 954838556, cK968.K[13] - 570463768, ((cK968.K[2] + 714) ^ 165) - 1318546913);
            }
            if ((llllllIIlIIlIll.getStyle() & (cK968.K[12] ^ 1055413692)) != 0) {
                llllllIIlIIlllI = llllllIIlIIlllI + mS(cK968.K[9] - 1518186591, ((cK968.K[9] ^ 808) + 936) ^ 1518188440, ((cK968.K[0] + 194) ^ 441) - 1240712608);
            }
            String llllllIIlIIlllI2 = llllllIIlIIlllI.substring((-570463775) + cK968.K[13], llllllIIlIIlllI.length() - (cK968.K[6] ^ 368121813));
            int llllllIIlIIllIl = ((cK968.K[15] ^ 262) + 4) ^ 503729719;
            if (llllllIIlIIlIll.getSize() == (((cK968.K[7] ^ 553) + 602) ^ 249688486)) {
                llllllIIlIIllIl = d;
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (llllllIIlIIlIll.getSize() == 0) {
                llllllIIlIIllIl = e;
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
            } else if (llllllIIlIIlIll.getSize() == (((cK968.K[15] ^ 799) + 720) ^ 503729898)) {
                llllllIIlIIllIl = f;
            }
            j2SESystemFont = new J2SESystemFont(llllllIIlIIllll, llllllIIlIIlllI2, llllllIIlIIllIl, this.h);
            this.g.put(Integer.valueOf(face), j2SESystemFont);
        }
        return j2SESystemFont;
    }

    @Override // org.microemu.device.FontManager
    public int charWidth(Font llllllIIIlllIlI, char llllllIIIllIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return a(llllllIIIlllIlI).charWidth(llllllIIIllIllI);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.impl.FontManagerImpl
    public org.microemu.device.impl.Font createTrueTypeFont(URL lllllIllIlIIllI, String lllllIllIlIIlIl, int lllllIllIlIIlII, boolean lllllIllIlIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new J2SETrueTypeFont(lllllIllIlIIllI, lllllIllIlIIlIl, lllllIllIlIIlII, lllllIllIlIIIll);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.FontManager
    public int charsWidth(Font llllllIIIlIllll, char[] llllllIIIlIlllI, int llllllIIIlIllIl, int llllllIIIlIllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return a(llllllIIIlIllll).charsWidth(llllllIIIlIlllI, llllllIIIlIllIl, llllllIIIlIllII);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.FontManager
    public int stringWidth(Font llllllIIIIlIllI, String llllllIIIIlIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return a(llllllIIIIlIllI).stringWidth(llllllIIIIlIlIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.impl.FontManagerImpl
    public void setAntialiasing(boolean llllllIIIIIlIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.h = llllllIIIIIlIlI;
        Enumeration llllllIIIIIlIIl = this.g.elements();
        while (llllllIIIIIlIIl.hasMoreElements()) {
            ((J2SEFont) llllllIIIIIlIIl.nextElement()).setAntialiasing(llllllIIIIIlIlI);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    @Override // org.microemu.device.FontManager
    public int getBaselinePosition(Font llllllIIIlIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return a(llllllIIIlIIIll).getBaselinePosition();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.device.FontManager
    public void init() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.g.clear();
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 5667;
        sArr[1] = 1128;
        sArr[2] = 32227;
        sArr[3] = -12196;
        sArr[4] = -27540;
        sArr[5] = 8269;
        sArr[6] = 7752;
        sArr[7] = -32133;
        sArr[8] = -16791;
        sArr[9] = 10448;
        sArr[10] = 11209;
        sArr[11] = -3440;
        sArr[12] = -12256;
        sArr[13] = 23071;
        sArr[14] = -11918;
        sArr[15] = -28818;
        sArr[16] = -4461;
        sArr[17] = 27717;
        sArr[18] = 30180;
        sArr[19] = 6188;
        sArr[20] = 31791;
        sArr[21] = -10193;
        sArr[22] = 30212;
        sArr[23] = -21955;
        sArr[24] = -24957;
        sArr[25] = 12515;
        sArr[26] = 17307;
        sArr[27] = -30110;
        sArr[28] = -22546;
        sArr[29] = 16909;
        sArr[30] = -1724;
        sArr[31] = -18588;
        sArr[32] = -14743;
        sArr[33] = 29815;
        sArr[34] = -18976;
        sArr[35] = -4057;
        sArr[36] = 11306;
        sArr[37] = -8114;
        sArr[38] = -29177;
        sArr[39] = 12872;
        sArr[40] = 30366;
        sArr[41] = 26959;
        sArr[42] = 19355;
        sArr[43] = -28064;
        sArr[44] = -8204;
        sArr[45] = -32275;
        sArr[46] = -14060;
        sArr[47] = -4332;
        sArr[48] = -14793;
        sArr[49] = 1165;
        sArr[50] = 15678;
        sArr[51] = 16392;
        sArr[52] = 7187;
        sArr[53] = 4171;
        sArr[54] = -14872;
        sArr[55] = -30097;
        sArr[56] = 5685;
        sArr[57] = 2214;
        sArr[58] = 29706;
        sArr[59] = -30113;
        sArr[60] = -4125;
        sArr[61] = 10683;
        sArr[62] = 24942;
        sArr[63] = -6262;
        sArr[64] = -24945;
        sArr[65] = -27575;
        sArr[66] = 30152;
        sArr[67] = 2253;
        sArr[68] = 1230;
        sArr[69] = 10330;
        sArr[70] = -19015;
        sArr[71] = 25209;
        sArr[72] = -2497;
        sArr[73] = 4272;
        sArr[74] = -25567;
        sArr[75] = 23144;
        sArr[76] = -4175;
        sArr[77] = -18016;
        sArr[78] = 8547;
        sArr[79] = -16513;
        sArr[80] = 11892;
        sArr[81] = 31870;
        sArr[82] = -4689;
        sArr[83] = -16284;
        sArr[84] = 7285;
        sArr[85] = -20343;
        sArr[86] = 9672;
        sArr[87] = -17845;
        sArr[88] = 15884;
        sArr[89] = -12107;
        sArr[90] = -13343;
        sArr[91] = 18998;
        sArr[92] = 4048;
        sArr[93] = 408;
        sArr[94] = 26961;
        sArr[95] = 1905;
        sArr[96] = 11892;
        sArr[97] = -31638;
        sArr[98] = -10757;
        sArr[99] = -6000;
        sArr[100] = -19390;
        sArr[101] = 26754;
        sArr[102] = -25065;
        sArr[103] = -11696;
        sArr[104] = 3734;
        sArr[105] = 30983;
        sArr[106] = -19464;
        sArr[107] = 19135;
        sArr[108] = 14315;
        sArr[109] = 14850;
        sArr[110] = -9913;
    }

    private static String mS(int i, int i2, int i3) {
        char[] cArr = new char[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = (cK968.K[(i + i4) & 15] ^ (i3 + (i4 * 31))) & 65535;
            int i6 = (fD[i + i4] - ((i4 & 7) * 13)) & 65535;
            cArr[i4] = (char) ((((i6 << 5) | (i6 >>> 11)) & 65535) ^ i5);
        }
        return new String(cArr);
    }
}
