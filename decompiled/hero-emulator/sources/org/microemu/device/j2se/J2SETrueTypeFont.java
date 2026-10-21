package org.microemu.device.j2se;

import emu.cK968;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import org.microemu.log.Logger;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/j2se/J2SETrueTypeFont.class */
public class J2SETrueTypeFont implements J2SEFont {
    public /* synthetic */ FontMetrics g;
    public /* synthetic */ String c;
    public /* synthetic */ URL b;
    public /* synthetic */ int d;
    public /* synthetic */ boolean e;
    public /* synthetic */ boolean f = ((cK968.K[11] + 249) ^ 885) - 790947335;
    public static final /* synthetic */ Graphics2D a;
    private static short[] fD = new short[25];

    @Override // org.microemu.device.impl.Font
    public int charsWidth(char[] lIllIllllIlllI, int lIllIllllIllIl, int lIllIllllIllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        a();
        return this.g.charsWidth(lIllIllllIlllI, lIllIllllIllIl, lIllIllllIllII);
    }

    @Override // org.microemu.device.impl.Font
    public int getHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        a();
        return this.g.getHeight();
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [boolean, int] */
    public J2SETrueTypeFont(URL lIlllIIIIIlIII, String lIlllIIIIIIlll, int lIlllIIIIIIIIl, boolean lIlllIIIIIIlIl) {
        this.b = lIlllIIIIIlIII;
        this.c = lIlllIIIIIIlll.toLowerCase();
        this.d = lIlllIIIIIIIIl;
        this.e = lIlllIIIIIIlIl;
    }

    @Override // org.microemu.device.impl.Font
    public int stringWidth(String lIllIlllIllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        a();
        return this.g.stringWidth(lIllIlllIllllI);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized void a() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.f) {
            return;
        }
        int lIllIlllIlIIlI = ((cK968.K[11] + 249) ^ 885) - 790947335;
        if (this.c.indexOf(mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688619, cK968.K[14] - 586605709)) != cK968.K[5] - 1168746792) {
            lIllIlllIlIIlI = cK968.K[4] - 903688166;
        }
        if (this.c.indexOf(mS(cK968.K[7] ^ 249687416, ((cK968.K[12] ^ 401) + 864) ^ 1055414155, ((cK968.K[6] + 244) ^ 242) - 368078517)) != ((cK968.K[6] + 388) ^ 247) - 368122288) {
            lIllIlllIlIIlI = (-1518186690) + cK968.K[9];
        }
        if (this.c.indexOf(mS(cK968.K[3] ^ 954838600, cK968.K[13] - 570463769, ((cK968.K[2] + 714) ^ 165) - 1318545944)) != (cK968.K[12] ^ (-1055413695))) {
            lIllIlllIlIIlI |= cK968.K[9] - 1518186689;
        }
        this.c.indexOf(mS(((cK968.K[9] ^ 808) + 936) ^ 1518188444, ((cK968.K[0] + 194) ^ 441) - 1240755547, (-570420150) + cK968.K[13]));
        if (this.e) {
            a.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            a.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_OFF);
        }
        try {
            this.g = a.getFontMetrics(Font.createFont(cK968.K[6] ^ 368121812, this.b.openStream()).deriveFont(lIllIlllIlIIlI, this.d));
            this.f = ((cK968.K[15] ^ 262) + 4) ^ 503729718;
        } catch (IOException lIllIlllIlIIll) {
            Logger.error((Throwable) lIllIlllIlIIll);
        } catch (FontFormatException lIllIlllIlIlII) {
            Logger.error((Throwable) lIllIlllIlIlII);
        }
    }

    static {
        mS_i0(fD);
        a = new BufferedImage(1, 1, 2).getGraphics();
    }

    @Override // org.microemu.device.j2se.J2SEFont
    public Font getFont() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        a();
        return this.g.getFont();
    }

    @Override // org.microemu.device.impl.Font
    public int getBaselinePosition() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        a();
        return this.g.getAscent();
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [boolean, int] */
    @Override // org.microemu.device.j2se.J2SEFont
    public void setAntialiasing(boolean lIllIlllllllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.e != lIllIlllllllII) {
            this.e = lIllIlllllllII;
            this.f = ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
    }

    @Override // org.microemu.device.impl.Font
    public int charWidth(char lIllIlllllIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        a();
        return this.g.charWidth(lIllIlllllIllI);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -20955;
        sArr[1] = -13205;
        sArr[2] = -23076;
        sArr[3] = -24481;
        sArr[4] = -25494;
        sArr[5] = 6;
        sArr[6] = -515;
        sArr[7] = -28096;
        sArr[8] = -22890;
        sArr[9] = -22324;
        sArr[10] = 21424;
        sArr[11] = 10885;
        sArr[12] = 30729;
        sArr[13] = 27186;
        sArr[14] = -22169;
        sArr[15] = 20265;
        sArr[16] = -6588;
        sArr[17] = 17510;
        sArr[18] = 24067;
        sArr[19] = -20390;
        sArr[20] = 29797;
        sArr[21] = 26721;
        sArr[22] = -14782;
        sArr[23] = -13773;
        sArr[24] = -18807;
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
