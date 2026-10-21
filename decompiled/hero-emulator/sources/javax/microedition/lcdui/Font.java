package javax.microedition.lcdui;

import emu.cK968;
import java.util.Hashtable;
import org.microemu.device.DeviceFactory;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/Font.class */
public final class Font {
    public static final /* synthetic */ int SIZE_LARGE;
    public static final /* synthetic */ int STYLE_PLAIN;
    public static /* synthetic */ Font[] fontsBySpecifier;
    public static final /* synthetic */ int SIZE_SMALL;
    public static final /* synthetic */ Font DEFAULT_FONT;
    public /* synthetic */ int size;
    public /* synthetic */ int style;
    public static /* synthetic */ Hashtable fonts;
    public static final /* synthetic */ int STYLE_UNDERLINED;
    public static final /* synthetic */ int SIZE_MEDIUM;
    public static final /* synthetic */ int FONT_INPUT_TEXT;
    public static final /* synthetic */ int FACE_SYSTEM;
    public static final /* synthetic */ int FACE_MONOSPACE;
    public static final /* synthetic */ int FACE_PROPORTIONAL;
    public static final /* synthetic */ int FONT_STATIC_TEXT;
    public /* synthetic */ int face;
    public static final /* synthetic */ int STYLE_BOLD;
    public static final /* synthetic */ int STYLE_ITALIC;
    private static short[] fD = new short[13];
    public /* synthetic */ int baselinePosition = ((cK968.K[11] + 249) ^ 885) - 790947336;
    public /* synthetic */ int height = cK968.K[4] ^ (-903688167);

    public final int substringWidth(String lllIIIIIIllIll, int lllIIIIIIllIlI, int lllIIIIIIlIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return stringWidth(lllIIIIIIllIll.substring(lllIIIIIIllIlI, lllIIIIIIllIlI + lllIIIIIIlIlIl));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public final int getHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.height == ((cK968.K[11] + 249) ^ 885) - 790947336) {
            this.height = DeviceFactory.getDevice().getFontManager().getHeight(this);
        }
        return this.height;
    }

    public final int hashCode() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.style + this.size + this.face;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public final int charsWidth(char[] lllIIIIIlIllIl, int lllIIIIIlIllII, int lllIIIIIlIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return DeviceFactory.getDevice().getFontManager().charsWidth(this, lllIIIIIlIllIl, lllIIIIIlIllII, lllIIIIIlIlIll);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [boolean, int] */
    public final boolean isItalic() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if ((this.style & (((cK968.K[11] + 249) ^ 885) - 790947333)) == 0) {
            return ((cK968.K[4] + 520) ^ 94) - 903688624;
        }
        boolean z = cK968.K[4] ^ 903688167;
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return z;
    }

    public Font(int lllIIIIllIllII, int lllIIIIllIlIll, int lllIIIIllIlIlI) {
        if (lllIIIIllIllII != 0 && lllIIIIllIllII != ((cK968.K[4] + 520) ^ 94) - 903688592 && lllIIIIllIllII != cK968.K[14] - 586648876) {
            throw new IllegalArgumentException();
        }
        if (!isPlain() && !isBold() && !isItalic() && !isUnderlined()) {
            throw new IllegalArgumentException();
        }
        if (lllIIIIllIlIlI != cK968.K[5] - 1168746783 && lllIIIIllIlIlI != 0 && lllIIIIllIlIlI != cK968.K[4] - 903688150) {
            throw new IllegalArgumentException();
        }
        this.face = lllIIIIllIllII;
        this.style = lllIIIIllIlIll;
        this.size = lllIIIIllIlIlI;
    }

    public final int getStyle() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.style;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [boolean, int] */
    public final boolean isBold() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if ((this.style & (((cK968.K[11] + 249) ^ 885) - 790947334)) == 0) {
            return ((cK968.K[4] + 520) ^ 94) - 903688624;
        }
        boolean z = cK968.K[4] ^ 903688167;
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return z;
    }

    public final int getBaselinePosition() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.baselinePosition == ((cK968.K[11] + 249) ^ 885) - 790947336) {
            this.baselinePosition = DeviceFactory.getDevice().getFontManager().getBaselinePosition(this);
        }
        return this.baselinePosition;
    }

    public static Font getDefaultFont() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return DEFAULT_FONT;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    static {
        mS_i0(fD);
        SIZE_SMALL = 8;
        FONT_STATIC_TEXT = 0;
        SIZE_LARGE = 16;
        STYLE_UNDERLINED = 4;
        FACE_SYSTEM = 0;
        STYLE_PLAIN = 0;
        STYLE_BOLD = 1;
        FONT_INPUT_TEXT = 1;
        STYLE_ITALIC = 2;
        SIZE_MEDIUM = 0;
        FACE_MONOSPACE = 32;
        FACE_PROPORTIONAL = 64;
        DEFAULT_FONT = new Font(0, 0, 0);
        fontsBySpecifier = new Font[]{DEFAULT_FONT, DEFAULT_FONT};
        fonts = new Hashtable();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [boolean, int] */
    public final boolean isPlain() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.style != 0) {
            return cK968.K[4] ^ 903688166;
        }
        ?? r0 = ((cK968.K[11] + 249) ^ 885) - 790947334;
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return r0;
    }

    public final int getSize() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.size;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [boolean, int] */
    public final boolean isUnderlined() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if ((this.style & (((cK968.K[11] + 249) ^ 885) - 790947331)) == 0) {
            return ((cK968.K[4] + 520) ^ 94) - 903688624;
        }
        boolean z = cK968.K[4] ^ 903688167;
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return z;
    }

    public static Font getFont(int lllIIIIllIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lllIIIIllIIlII == ((cK968.K[11] + 249) ^ 885) - 790947334 || lllIIIIllIIlII == 0) {
            return fontsBySpecifier[lllIIIIllIIlII];
        }
        throw new IllegalArgumentException(mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688611, cK968.K[14] - 586605813));
    }

    public final int stringWidth(String lllIIIIIlIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return DeviceFactory.getDevice().getFontManager().stringWidth(this, lllIIIIIlIIIll);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public final int charWidth(char lllIIIIIllIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return DeviceFactory.getDevice().getFontManager().charWidth(this, lllIIIIIllIlIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static Font getFont(int lllIIIIlIlllIl, int lllIIIIlIlllII, int lllIIIIlIllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Integer lllIIIIlIllIlI = new Integer(lllIIIIlIlllII + lllIIIIlIllIll + lllIIIIlIlllIl);
        Font font = (Font) fonts.get(lllIIIIlIllIlI);
        Font lllIIIIlIllIIl = font;
        if (font == null) {
            lllIIIIlIllIIl = new Font(lllIIIIlIlllIl, lllIIIIlIlllII, lllIIIIlIllIll);
            fonts.put(lllIIIIlIllIlI, lllIIIIlIllIIl);
        }
        return lllIIIIlIllIIl;
    }

    public final int getFace() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.face;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 32289;
        sArr[1] = -7062;
        sArr[2] = -12823;
        sArr[3] = -22436;
        sArr[4] = 13423;
        sArr[5] = 10307;
        sArr[6] = 1602;
        sArr[7] = 29309;
        sArr[8] = -22933;
        sArr[9] = 22742;
        sArr[10] = 9150;
        sArr[11] = -32107;
        sArr[12] = 16405;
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
