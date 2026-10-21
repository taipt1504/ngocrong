package javax.microedition.lcdui;

import emu.cK968;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/Graphics.class */
public class Graphics {
    public static final /* synthetic */ int DOTTED;
    public static final /* synthetic */ int HCENTER;
    public static final /* synthetic */ int VCENTER;
    public static final /* synthetic */ int RIGHT;
    public static final /* synthetic */ int TOP;
    public static final /* synthetic */ int BASELINE;
    public static final /* synthetic */ int BOTTOM;
    public static final /* synthetic */ int LEFT;
    public static final /* synthetic */ int SOLID;
    private static short[] fD = new short[42];
    public /* synthetic */ int strokeStyle = ((cK968.K[11] + 249) ^ 885) - 790947335;
    public /* synthetic */ int translateX = cK968.K[4] ^ 903688166;
    public /* synthetic */ int translateY = ((cK968.K[4] + 520) ^ 94) - 903688624;

    public int getClipHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        implementationError();
        return ((cK968.K[11] + 249) ^ 885) - 790947336;
    }

    public void implementationError() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            throw new RuntimeException(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688140, ((cK968.K[4] + 520) ^ 94) - 903644690));
        } catch (RuntimeException lIIIlIIllIIlIIl) {
            lIIIlIIllIIlIIl.printStackTrace();
        }
    }

    public void fillRoundRect(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = cK968.K[0];
        if (((i7 * (i7 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            implementationError();
        }
    }

    public void drawRect(int i, int i2, int i3, int i4) {
        int i5 = cK968.K[0];
        if (((i5 * (i5 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            implementationError();
        }
    }

    public void setStrokeStyle(int lIIIlIlIIIIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            if (lIIIlIlIIIIIlII != 0 && lIIIlIlIIIIIlII != ((cK968.K[11] + 249) ^ 885) - 790947334) {
                throw new IllegalArgumentException();
            }
            this.strokeStyle = lIIIlIlIIIIIlII;
        }
    }

    public void drawChar(char lIIIlIlllIIIIlI, int lIIIlIlllIIIIIl, int lIIIlIlllIIIIII, int lIIIlIllIllllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        char[] lIIIlIllIlllllI = new char[((cK968.K[11] + 249) ^ 885) - 790947334];
        lIIIlIllIlllllI[cK968.K[4] ^ 903688166] = lIIIlIlllIIIIlI;
        drawString(new String(lIIIlIllIlllllI), lIIIlIlllIIIIIl, lIIIlIlllIIIIII, lIIIlIllIllllll);
    }

    public int getTranslateX() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.translateX;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void drawRGB(int[] iArr, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        int i7 = cK968.K[0];
        if (((i7 * (i7 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            implementationError();
        }
    }

    public int getGreenComponent() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return (getColor() >> (((cK968.K[11] + 249) ^ 885) - 790947327)) & (cK968.K[4] ^ 903687961);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void drawRoundRect(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = cK968.K[0];
        if (((i7 * (i7 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            implementationError();
        }
    }

    public int getClipY() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        implementationError();
        return ((cK968.K[11] + 249) ^ 885) - 790947336;
    }

    public void drawSubstring(String lIIIlIlIlllIlIl, int lIIIlIlIlllIlII, int lIIIlIlIlllIIll, int lIIIlIlIlllIIlI, int lIIIlIlIlllIIIl, int lIIIlIlIlllIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            drawString(lIIIlIlIlllIlIl.substring(lIIIlIlIlllIlII, lIIIlIlIlllIlII + lIIIlIlIlllIIll), lIIIlIlIlllIIlI, lIIIlIlIlllIIIl, lIIIlIlIlllIIII);
        }
    }

    public int getGrayScale() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((getRedComponent() + getGreenComponent()) + getBlueComponent()) / (((cK968.K[11] + 249) ^ 885) - 790947332);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    static {
        mS_i0(fD);
        SOLID = 0;
        BOTTOM = 32;
        HCENTER = 1;
        VCENTER = 2;
        BASELINE = 64;
        DOTTED = 1;
        LEFT = 4;
        TOP = 16;
        RIGHT = 8;
    }

    public void drawRegion(Image image, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = cK968.K[0];
        if (((i9 * (i9 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            implementationError();
        }
    }

    public int getColor() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        implementationError();
        return ((cK968.K[11] + 249) ^ 885) - 790947336;
    }

    public int getStrokeStyle() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.strokeStyle;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public Font getFont() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        implementationError();
        return null;
    }

    public void setColor(int lIIIlIlIIIllIII, int lIIIlIlIIIlIlll, int lIIIlIlIIIlIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            setColor(lIIIlIlIIIlIllI + (lIIIlIlIIIlIlll << (((cK968.K[11] + 249) ^ 885) - 790947327)) + (lIIIlIlIIIllIII << (cK968.K[4] ^ 903688182)));
        }
    }

    public void fillRect(int i, int i2, int i3, int i4) {
        int i5 = cK968.K[0];
        if (((i5 * (i5 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            implementationError();
        }
    }

    public void drawChars(char[] lIIIlIllIlIllll, int lIIIlIllIlIlllI, int lIIIlIllIlIllIl, int lIIIlIllIlIllII, int lIIIlIllIlIlIll, int lIIIlIllIlIlIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            drawString(new String(lIIIlIllIlIllll, lIIIlIllIlIlllI, lIIIlIllIlIllIl), lIIIlIllIlIllII, lIIIlIllIlIlIll, lIIIlIllIlIlIlI);
        }
    }

    public void translate(int lIIIlIIllllllIl, int lIIIlIIllllllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.translateX += lIIIlIIllllllIl;
            this.translateY += lIIIlIIllllllII;
        }
    }

    public void drawImage(Image image, int i, int i2, int i3) {
        int i4 = cK968.K[0];
        if (((i4 * (i4 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            implementationError();
        }
    }

    public int getTranslateY() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.translateY;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setFont(Font font) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            implementationError();
        }
    }

    public int getBlueComponent() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return getColor() & (((cK968.K[11] + 249) ^ 885) - 790947080);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void fillArc(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = cK968.K[0];
        if (((i7 * (i7 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            implementationError();
        }
    }

    public void copyArea(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        int i8 = cK968.K[0];
        if (((i8 * (i8 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            implementationError();
        }
    }

    public void drawLine(int i, int i2, int i3, int i4) {
        int i5 = cK968.K[0];
        if (((i5 * (i5 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            implementationError();
        }
    }

    public int getRedComponent() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return (getColor() >> (((cK968.K[11] + 249) ^ 885) - 790947319)) & (cK968.K[4] ^ 903687961);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getClipWidth() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        implementationError();
        return ((cK968.K[11] + 249) ^ 885) - 790947336;
    }

    public void drawArc(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = cK968.K[0];
        if (((i7 * (i7 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            implementationError();
        }
    }

    public int getClipX() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        implementationError();
        return ((cK968.K[11] + 249) ^ 885) - 790947336;
    }

    public void drawString(String str, int i, int i2, int i3) {
        int i4 = cK968.K[0];
        if (((i4 * (i4 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            implementationError();
        }
    }

    public void fillTriangle(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = cK968.K[0];
        if (((i7 * (i7 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            implementationError();
        }
    }

    public void setColor(int i) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            implementationError();
        }
    }

    public void clipRect(int i, int i2, int i3, int i4) {
        int i5 = cK968.K[0];
        if (((i5 * (i5 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            implementationError();
        }
    }

    public void setClip(int i, int i2, int i3, int i4) {
        int i5 = cK968.K[0];
        if (((i5 * (i5 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            implementationError();
        }
    }

    public void setGrayScale(int lIIIlIlIIIIlIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIIIlIlIIIIlIlI < 0 || lIIIlIlIIIIlIlI > ((cK968.K[11] + 249) ^ 885) - 790947080) {
            throw new IllegalArgumentException();
        }
        setColor(lIIIlIlIIIIlIlI, lIIIlIlIIIIlIlI, lIIIlIlIIIIlIlI);
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public int getDisplayColor(int i) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        implementationError();
        return ((cK968.K[11] + 249) ^ 885) - 790947336;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 20030;
        sArr[1] = 7249;
        sArr[2] = 15854;
        sArr[3] = 28757;
        sArr[4] = -7086;
        sArr[5] = -10132;
        sArr[6] = 3629;
        sArr[7] = -1434;
        sArr[8] = 22086;
        sArr[9] = -24339;
        sArr[10] = -29783;
        sArr[11] = 21100;
        sArr[12] = 12282;
        sArr[13] = 6683;
        sArr[14] = 24912;
        sArr[15] = -18580;
        sArr[16] = -29169;
        sArr[17] = 23681;
        sArr[18] = 3582;
        sArr[19] = 8261;
        sArr[20] = -15296;
        sArr[21] = 22652;
        sArr[22] = -14819;
        sArr[23] = -11660;
        sArr[24] = -4524;
        sArr[25] = 16637;
        sArr[26] = 9143;
        sArr[27] = -3459;
        sArr[28] = -20470;
        sArr[29] = 27147;
        sArr[30] = -7840;
        sArr[31] = 14171;
        sArr[32] = 11800;
        sArr[33] = 31858;
        sArr[34] = -25072;
        sArr[35] = 16438;
        sArr[36] = -5065;
        sArr[37] = 28939;
        sArr[38] = 9610;
        sArr[39] = 6981;
        sArr[40] = 16035;
        sArr[41] = 10254;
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
