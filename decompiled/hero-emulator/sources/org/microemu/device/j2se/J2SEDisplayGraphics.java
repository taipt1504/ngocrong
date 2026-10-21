package org.microemu.device.j2se;

import emu.cK968;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.util.HashMap;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.DisplayGraphics;
import org.microemu.device.MutableImage;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/j2se/J2SEDisplayGraphics.class */
public class J2SEDisplayGraphics extends Graphics implements DisplayGraphics {
    public static /* synthetic */ HashMap a;
    public /* synthetic */ Graphics2D b;
    public /* synthetic */ MutableImage c;
    public /* synthetic */ Rectangle e;
    public /* synthetic */ java.awt.image.RGBImageFilter g;
    private static short[] fD = new short[66];
    public /* synthetic */ int d = ((cK968.K[11] + 249) ^ 885) - 790947335;
    public /* synthetic */ Font f = Font.getDefaultFont();

    @Override // javax.microedition.lcdui.Graphics
    public void drawImage(Image llIlIIllIlllII, int llIlIIllIllIll, int llIlIIllIllIlI, int llIlIIllIllIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int llIlIIllIllIII = llIlIIllIllIll;
        int llIlIIllIlIlll = llIlIIllIllIlI;
        if (llIlIIllIllIIl == 0) {
            llIlIIllIllIIl = ((cK968.K[11] + 249) ^ 885) - 790947315;
        }
        if ((llIlIIllIllIIl & (cK968.K[4] ^ 903688174)) != 0) {
            llIlIIllIllIII = llIlIIllIllIll - llIlIIllIlllII.getWidth();
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else if ((llIlIIllIllIIl & (((cK968.K[4] + 520) ^ 94) - 903688623)) != 0) {
            llIlIIllIllIII = llIlIIllIllIll - (llIlIIllIlllII.getWidth() / (cK968.K[14] - 586648938));
        }
        if ((llIlIIllIllIIl & (cK968.K[5] - 1168746759)) != 0) {
            llIlIIllIlIlll = llIlIIllIllIlI - llIlIIllIlllII.getHeight();
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else if ((llIlIIllIllIIl & (cK968.K[4] - 903688164)) != 0) {
            llIlIIllIlIlll = llIlIIllIllIlI - (llIlIIllIlllII.getHeight() / (cK968.K[7] ^ 249687423));
        }
        if (!llIlIIllIlllII.isMutable()) {
            this.b.drawImage(((J2SEImmutableImage) llIlIIllIlllII).getImage(), llIlIIllIllIII, llIlIIllIlIlll, (ImageObserver) null);
            return;
        }
        this.b.drawImage(((J2SEMutableImage) llIlIIllIlllII).getImage(), llIlIIllIllIII, llIlIIllIlIlll, (ImageObserver) null);
        int i4 = cK968.K[1];
        if (((i4 * (i4 + 1)) & 1) != 0) {
            throw null;
        }
    }

    @Override // org.microemu.device.DisplayGraphics
    public MutableImage getImage() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.c;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Graphics
    public void drawRGB(int[] llIIllllllllIl, int llIIllllllllII, int llIIlllllllIll, int llIIlllllllIlI, int llIIlllllllIIl, int llIIlllllllIII, int llIIllllllIlll, boolean llIIllllllIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIIllllllllIl == null) {
            throw new NullPointerException();
        }
        if (llIIlllllllIII == 0 || llIIllllllIlll == 0) {
            return;
        }
        int llIIllllllllll = llIIllllllllIl.length;
        if (llIIlllllllIII < 0 || llIIllllllIlll < 0 || llIIllllllllII < 0 || llIIllllllllII >= llIIllllllllll || ((llIIlllllllIll < 0 && llIIlllllllIll * (llIIllllllIlll - (((cK968.K[11] + 249) ^ 885) - 790947334)) < 0) || (llIIlllllllIll >= 0 && ((llIIlllllllIll * (llIIllllllIlll - (cK968.K[4] ^ 903688167))) + llIIlllllllIII) - (((cK968.K[4] + 520) ^ 94) - 903688623) >= llIIllllllllll))) {
            throw new ArrayIndexOutOfBoundsException();
        }
        BufferedImage llIlIIIIIIIIII = ((J2SEMutableImage) this.c).getImage();
        if (llIIllllllIllI) {
            llIlIIIIIIIIII.setRGB(llIIlllllllIlI, llIIlllllllIIl, llIIlllllllIII, llIIllllllIlll, llIIllllllllIl, llIIllllllllII, llIIlllllllIll);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        int[] llIlIIIIIIIIIl = new int[llIIlllllllIII * llIIllllllIlll];
        int llIlIIIIIIIIlI = cK968.K[14] - 586648940;
        while (llIlIIIIIIIIlI < llIIllllllIlll) {
            int llIlIIIIIIIIll = cK968.K[5] - 1168746791;
            while (llIlIIIIIIIIll < llIIlllllllIII) {
                llIlIIIIIIIIIl[(llIlIIIIIIIIlI * llIIlllllllIII) + llIlIIIIIIIIll] = llIIllllllllIl[llIIllllllllII + llIlIIIIIIIIll] | (cK968.K[4] - 920465382);
                llIlIIIIIIIIll++;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            llIIllllllllII += llIIlllllllIll;
            llIlIIIIIIIIlI++;
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        }
        llIlIIIIIIIIII.setRGB(llIIlllllllIlI, llIIlllllllIIl, llIIlllllllIII, llIIllllllIlll, llIlIIIIIIIIIl, cK968.K[7] ^ 249687421, llIIlllllllIII);
    }

    @Override // javax.microedition.lcdui.Graphics
    public int getClipY() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.e.y;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Graphics
    public void drawRoundRect(int llIlIIlIlIlIIl, int llIlIIlIlIlIII, int llIlIIlIlIIlll, int llIlIIlIlIIllI, int llIlIIlIlIIlIl, int llIlIIlIlIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.b.drawRoundRect(llIlIIlIlIlIIl, llIlIIlIlIlIII, llIlIIlIlIIlll, llIlIIlIlIIllI, llIlIIlIlIIlIl, llIlIIlIlIIlII);
        }
    }

    @Override // javax.microedition.lcdui.Graphics
    public void drawString(String llIlIIlIIlIlII, int llIlIIlIIlIIll, int llIlIIlIIlIIlI, int llIlIIlIIIlIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int llIlIIlIIlIIII = llIlIIlIIlIIll;
        int llIlIIlIIIllll = llIlIIlIIlIIlI;
        if (llIlIIlIIIlIlI == 0) {
            llIlIIlIIIlIlI = ((cK968.K[11] + 249) ^ 885) - 790947315;
        }
        if ((llIlIIlIIIlIlI & (cK968.K[4] ^ 903688182)) != 0) {
            llIlIIlIIIllll = llIlIIlIIlIIlI + this.b.getFontMetrics().getAscent();
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else if ((llIlIIlIIIlIlI & (((cK968.K[4] + 520) ^ 94) - 903688592)) != 0) {
            llIlIIlIIIllll = llIlIIlIIlIIlI - this.b.getFontMetrics().getDescent();
        }
        if ((llIlIIlIIIlIlI & (cK968.K[14] - 586648939)) != 0) {
            llIlIIlIIlIIII = llIlIIlIIlIIll - (this.b.getFontMetrics().stringWidth(llIlIIlIIlIlII) / (cK968.K[5] - 1168746789));
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else if ((llIlIIlIIIlIlI & (cK968.K[4] - 903688158)) != 0) {
            llIlIIlIIlIIII = llIlIIlIIlIIll - this.b.getFontMetrics().stringWidth(llIlIIlIIlIlII);
        }
        this.b.drawString(llIlIIlIIlIlII, llIlIIlIIlIIII, llIlIIlIIIllll);
        if ((this.f.getStyle() & (cK968.K[7] ^ 249687417)) != 0) {
            this.b.drawLine(llIlIIlIIlIIII, llIlIIlIIIllll + (((cK968.K[12] ^ 401) + 864) ^ 1055414158), llIlIIlIIlIIII + this.b.getFontMetrics().stringWidth(llIlIIlIIlIlII), llIlIIlIIIllll + (((cK968.K[6] + 244) ^ 242) - 368121913));
        }
    }

    @Override // javax.microedition.lcdui.Graphics
    public void translate(int llIlIIIlIIlIIl, int llIlIIIlIIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        super.translate(llIlIIIlIIlIIl, llIlIIIlIIlIII);
        this.b.translate(llIlIIIlIIlIIl, llIlIIIlIIlIII);
        Rectangle llIlIIIlIIIlll = this.e;
        llIlIIIlIIIlll.x -= llIlIIIlIIlIIl;
        Rectangle llIlIIIlIIIlll2 = this.e;
        llIlIIIlIIIlll2.y -= llIlIIIlIIlIII;
    }

    @Override // javax.microedition.lcdui.Graphics
    public Font getFont() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.f;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Graphics
    public int getClipWidth() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.e.width;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Graphics
    public void drawRect(int llIlIIlIlllIlI, int llIlIIlIlllIIl, int llIlIIlIlllIII, int llIlIIlIllIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        drawLine(llIlIIlIlllIlI, llIlIIlIlllIIl, llIlIIlIlllIlI + llIlIIlIlllIII, llIlIIlIlllIIl);
        drawLine(llIlIIlIlllIlI + llIlIIlIlllIII, llIlIIlIlllIIl, llIlIIlIlllIlI + llIlIIlIlllIII, llIlIIlIlllIIl + llIlIIlIllIlll);
        drawLine(llIlIIlIlllIlI + llIlIIlIlllIII, llIlIIlIlllIIl + llIlIIlIllIlll, llIlIIlIlllIlI, llIlIIlIlllIIl + llIlIIlIllIlll);
        drawLine(llIlIIlIlllIlI, llIlIIlIlllIIl + llIlIIlIllIlll, llIlIIlIlllIlI, llIlIIlIlllIIl);
    }

    public J2SEDisplayGraphics(Graphics2D llIlIlIlIIlIll, MutableImage llIlIlIlIIlIlI) {
        this.g = null;
        this.b = llIlIlIlIIlIll;
        this.c = llIlIlIlIIlIlI;
        this.e = llIlIlIlIIlIll.getClipBounds();
        Device llIlIlIlIIlIIl = DeviceFactory.getDevice();
        J2SEFontManager j2SEFontManager = (J2SEFontManager) llIlIlIlIIlIIl.getFontManager();
        J2SEFont llIlIlIlIIIlll = (J2SEFont) j2SEFontManager.a(this.f);
        this.b.setFont(llIlIlIlIIIlll.getFont());
        if (j2SEFontManager.getAntialiasing()) {
            this.b.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        } else {
            this.b.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_OFF);
        }
        J2SEDeviceDisplay j2SEDeviceDisplay = (J2SEDeviceDisplay) llIlIlIlIIlIIl.getDeviceDisplay();
        if (!j2SEDeviceDisplay.isColor()) {
            if (j2SEDeviceDisplay.numColors() == cK968.K[5] - 1168746789) {
                this.g = new BWImageFilter();
                return;
            } else {
                this.g = new GrayImageFilter();
                return;
            }
        }
        if (j2SEDeviceDisplay.a.getRed() == (cK968.K[4] ^ 903687961) && j2SEDeviceDisplay.a.getGreen() == ((cK968.K[4] + 520) ^ 94) - 903688369 && j2SEDeviceDisplay.a.getBlue() == cK968.K[14] - 586648685 && j2SEDeviceDisplay.b.getRed() == 0 && j2SEDeviceDisplay.b.getGreen() == 0 && j2SEDeviceDisplay.b.getBlue() == 0) {
            return;
        }
        this.g = new RGBImageFilter();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0125  */
    /* JADX WARN: Code duplicated, block: B:62:0x01e9  */
    @Override // javax.microedition.lcdui.Graphics
    public void copyArea(int llIIllllIIIIIl, int llIIlllIlllIII, int llIIlllIllllll, int llIIlllIlllllI, int llIIlllIllllIl, int llIIlllIllllII, int llIIlllIlllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIIlllIllllll <= 0 || llIIlllIlllllI <= 0) {
            return;
        }
        int i2 = ((cK968.K[11] + 249) ^ 885) - 790947335;
        if ((llIIlllIlllIll & (cK968.K[4] ^ 903688089)) != llIIlllIlllIll || (llIIlllIlllIll & (((cK968.K[4] + 520) ^ 94) - 903688560)) != 0) {
            i2 = cK968.K[14] - 586648939;
        }
        if ((llIIlllIlllIll & (cK968.K[5] - 1168746775)) != 0) {
            if ((llIIlllIlllIll & (cK968.K[4] - 903688132)) == 0) {
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i2 = cK968.K[13] - 570463774;
            }
        } else if ((llIIlllIlllIll & (cK968.K[7] ^ 249687389)) != 0) {
            if ((llIIlllIlllIll & (((cK968.K[12] ^ 401) + 864) ^ 1055414157)) == 0) {
                llIIlllIllllII -= llIIlllIlllllI - (((cK968.K[6] + 244) ^ 242) - 368121913);
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i2 = cK968.K[13] - 570463774;
            }
        } else if ((llIIlllIlllIll & (((cK968.K[6] + 388) ^ 247) - 368122285)) != 0) {
            llIIlllIllllII -= (llIIlllIlllllI - ((-1518186690) + cK968.K[9])) >>> (cK968.K[3] ^ 954838592);
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            i2 = cK968.K[13] - 570463774;
        }
        if ((llIIlllIlllIll & (((cK968.K[2] + 714) ^ 165) - 1318589267)) != 0) {
            if ((llIIlllIlllIll & (cK968.K[12] ^ 1055413687)) == 0) {
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i2 = ((cK968.K[15] ^ 262) + 4) ^ 503729718;
            }
        } else if ((llIIlllIlllIll & (cK968.K[9] - 1518186683)) != 0) {
            if ((llIIlllIlllIll & (((cK968.K[9] ^ 808) + 936) ^ 1518188434)) == 0) {
                llIIlllIllllIl -= llIIlllIllllll;
                int i7 = cK968.K[1];
                if (((i7 * (i7 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i2 = ((cK968.K[15] ^ 262) + 4) ^ 503729718;
            }
        } else if ((llIIlllIlllIll & (((cK968.K[0] + 194) ^ 441) - 1240755556)) != 0) {
            llIIlllIllllIl -= (llIIlllIllllll - ((-570463774) + cK968.K[13])) >>> (cK968.K[6] ^ 368121813);
            int i8 = cK968.K[1];
            if (((i8 * (i8 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            i2 = ((cK968.K[15] ^ 262) + 4) ^ 503729718;
        }
        if (i2 != 0) {
            throw new IllegalArgumentException(mS(((cK968.K[7] ^ 553) + 602) ^ 249688494, ((cK968.K[15] ^ 799) + 720) ^ 503729904, ((cK968.K[10] ^ 391) + 502) ^ 221345411));
        }
        this.b.copyArea(llIIllllIIIIIl, llIIlllIlllIII, llIIlllIllllll, llIIlllIlllllI, llIIlllIllllIl - llIIllllIIIIIl, llIIlllIllllII - llIIlllIlllIII);
    }

    @Override // javax.microedition.lcdui.Graphics
    public void fillRoundRect(int llIlIIIlIllIll, int llIlIIIlIllIlI, int llIlIIIlIllIIl, int llIlIIIlIllIII, int llIlIIIlIlIIII, int llIlIIIlIlIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.b.fillRoundRect(llIlIIIlIllIll, llIlIIIlIllIlI, llIlIIIlIllIIl, llIlIIIlIllIII, llIlIIIlIlIIII, llIlIIIlIlIllI);
        }
    }

    @Override // javax.microedition.lcdui.Graphics
    public void fillRect(int llIlIIIllIllII, int llIlIIIllIlIll, int llIlIIIllIlIlI, int llIlIIIllIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.b.fillRect(llIlIIIllIllII, llIlIIIllIlIll, llIlIIIllIlIlI, llIlIIIllIlIIl);
        }
    }

    @Override // javax.microedition.lcdui.Graphics
    public int getClipHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.e.height;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Graphics
    public void fillTriangle(int llIIllllIlllIl, int llIIllllIlllII, int llIIllllIllIll, int llIIllllIllIlI, int llIIllllIllIIl, int llIIllllIllIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int[] iArr = new int[((cK968.K[11] + 249) ^ 885) - 790947332];
        int[] iArr2 = new int[cK968.K[4] ^ 903688165];
        iArr[((cK968.K[4] + 520) ^ 94) - 903688624] = llIIllllIlllIl;
        iArr[cK968.K[14] - 586648939] = llIIllllIllIll;
        iArr[cK968.K[5] - 1168746789] = llIIllllIllIIl;
        iArr2[cK968.K[4] - 903688166] = llIIllllIlllII;
        iArr2[cK968.K[7] ^ 249687420] = llIIllllIllIlI;
        iArr2[((cK968.K[12] ^ 401) + 864) ^ 1055414157] = llIIllllIllIII;
        this.b.fillPolygon(iArr, iArr2, ((cK968.K[6] + 244) ^ 242) - 368121911);
    }

    static {
        mS_i0(fD);
        a = new HashMap();
    }

    @Override // javax.microedition.lcdui.Graphics
    public void setColor(int llIlIlIIllIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.d = llIlIlIIllIlII;
        Color color = (Color) a.get(Integer.valueOf(llIlIlIIllIlII));
        Color llIlIlIIllIIll = color;
        if (color == null) {
            if (this.g != null) {
                llIlIlIIllIIll = new Color(this.g.filterRGB(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688166, this.d));
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                llIlIlIIllIIll = new Color(llIlIlIIllIlII);
            }
            a.put(Integer.valueOf(llIlIlIIllIlII), llIlIlIIllIIll);
        }
        this.b.setColor(llIlIlIIllIIll);
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0461  */
    /* JADX WARN: Code duplicated, block: B:99:0x0379  */
    @Override // javax.microedition.lcdui.Graphics
    public void drawRegion(Image llIlIIIIlIlIlI, int llIlIIIIlIlIIl, int llIlIIIIlIlIII, int llIlIIIIlIIlll, int llIlIIIIIlllII, int llIlIIIIlIIlIl, int llIlIIIIlIIlII, int llIlIIIIlIIIll, int llIlIIIIlIIIlI) {
        java.awt.Image llIlIIIIllIIII;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIlIIIIlIlIIl + llIlIIIIlIIlll > llIlIIIIlIlIlI.getWidth() || llIlIIIIlIlIII + llIlIIIIIlllII > llIlIIIIlIlIlI.getHeight() || llIlIIIIlIIlll < 0 || llIlIIIIIlllII < 0 || llIlIIIIlIlIIl < 0 || llIlIIIIlIlIII < 0) {
            throw new IllegalArgumentException(mS((-1168746742) + cK968.K[5], cK968.K[9] - 1518186674, ((cK968.K[5] ^ 598) + 452) ^ 1168707053));
        }
        if (llIlIIIIlIlIlI.isMutable() && llIlIIIIlIlIlI.getGraphics() == this) {
            throw new IllegalArgumentException(mS(((cK968.K[11] + 249) ^ 885) - 790947325, cK968.K[4] ^ 903688188, ((cK968.K[4] + 520) ^ 94) - 903644624));
        }
        if (llIlIIIIlIlIlI.isMutable()) {
            llIlIIIIllIIII = ((J2SEMutableImage) llIlIIIIlIlIlI).getImage();
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            llIlIIIIllIIII = ((J2SEImmutableImage) llIlIIIIlIlIlI).getImage();
        }
        AffineTransform affineTransform = new AffineTransform();
        int llIlIIIIlIlllI = llIlIIIIlIIlll;
        int llIlIIIIlIllIl = llIlIIIIIlllII;
        switch (llIlIIIIlIIlIl) {
            case 0:
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 1:
                affineTransform.translate(llIlIIIIlIIlll, 0.0d);
                affineTransform.scale(-1.0d, 1.0d);
                affineTransform.translate(llIlIIIIlIIlll, llIlIIIIIlllII);
                affineTransform.rotate(3.141592653589793d);
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 2:
                affineTransform.translate(llIlIIIIlIIlll, 0.0d);
                affineTransform.scale(-1.0d, 1.0d);
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 3:
                affineTransform.translate(llIlIIIIlIIlll, llIlIIIIIlllII);
                affineTransform.rotate(3.141592653589793d);
                int i6 = cK968.K[1];
                if (((i6 * (i6 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 4:
                affineTransform.rotate(4.71238898038469d);
                affineTransform.scale(-1.0d, 1.0d);
                llIlIIIIlIlllI = llIlIIIIIlllII;
                llIlIIIIlIllIl = llIlIIIIlIIlll;
                int i7 = cK968.K[1];
                if (((i7 * (i7 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 5:
                affineTransform.translate(llIlIIIIIlllII, 0.0d);
                affineTransform.rotate(1.5707963267948966d);
                llIlIIIIlIlllI = llIlIIIIIlllII;
                llIlIIIIlIllIl = llIlIIIIlIIlll;
                int i8 = cK968.K[1];
                if (((i8 * (i8 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 6:
                affineTransform.translate(0.0d, llIlIIIIlIIlll);
                affineTransform.rotate(4.71238898038469d);
                llIlIIIIlIlllI = llIlIIIIIlllII;
                llIlIIIIlIllIl = llIlIIIIlIIlll;
                int i9 = cK968.K[1];
                if (((i9 * (i9 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            case 7:
                affineTransform.translate(llIlIIIIIlllII, 0.0d);
                affineTransform.rotate(1.5707963267948966d);
                affineTransform.translate(llIlIIIIlIIlll, 0.0d);
                affineTransform.scale(-1.0d, 1.0d);
                llIlIIIIlIlllI = llIlIIIIIlllII;
                llIlIIIIlIllIl = llIlIIIIlIIlll;
                int i10 = cK968.K[1];
                if (((i10 * (i10 + 1)) & 1) != 0) {
                    throw null;
                }
                break;
            default:
                throw new IllegalArgumentException(mS(cK968.K[14] - 586648904, cK968.K[5] - 1168746778, cK968.K[4] - 903643451));
        }
        int i11 = cK968.K[7] ^ 249687421;
        if (llIlIIIIlIIIlI == 0) {
            llIlIIIIlIIIlI = ((cK968.K[12] ^ 401) + 864) ^ 1055414171;
        }
        if ((llIlIIIIlIIIlI & (((cK968.K[6] + 244) ^ 242) - 368121787)) != llIlIIIIlIIIlI || (llIlIIIIlIIIlI & (((cK968.K[6] + 388) ^ 247) - 368122223)) != 0) {
            i11 = (-1518186690) + cK968.K[9];
        }
        if ((llIlIIIIlIIIlI & (cK968.K[3] ^ 954838609)) != 0) {
            if ((llIlIIIIlIIIlI & (cK968.K[13] - 570463741)) == 0) {
                int i12 = cK968.K[1];
                if (((i12 * (i12 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i11 = cK968.K[6] ^ 368121813;
            }
        } else if ((llIlIIIIlIIIlI & (((cK968.K[2] + 714) ^ 165) - 1318589239)) != 0) {
            if ((llIlIIIIlIIIlI & (cK968.K[12] ^ 1055413692)) == 0) {
                llIlIIIIlIIIll -= llIlIIIIlIllIl - (cK968.K[9] - 1518186690);
                int i13 = cK968.K[1];
                if (((i13 * (i13 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i11 = cK968.K[6] ^ 368121813;
            }
        } else if ((llIlIIIIlIIIlI & (((cK968.K[9] ^ 808) + 936) ^ 1518188433)) != 0) {
            llIlIIIIlIIIll -= (llIlIIIIlIllIl - (((cK968.K[0] + 194) ^ 441) - 1240755556)) >>> ((-570463774) + cK968.K[13]);
            int i14 = cK968.K[1];
            if (((i14 * (i14 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            i11 = cK968.K[6] ^ 368121813;
        }
        if ((llIlIIIIlIIIlI & (((cK968.K[15] ^ 262) + 4) ^ 503729715)) != 0) {
            if ((llIlIIIIlIIIlI & (((cK968.K[7] ^ 553) + 602) ^ 249688487)) == 0) {
                int i15 = cK968.K[1];
                if (((i15 * (i15 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i11 = ((cK968.K[2] + 110) ^ 745) - 1318589310;
            }
        } else if ((llIlIIIIlIIIlI & (((cK968.K[15] ^ 799) + 720) ^ 503729906)) != 0) {
            if ((llIlIIIIlIIIlI & (((cK968.K[10] ^ 391) + 502) ^ 221372092)) == 0) {
                llIlIIIIlIIlII -= llIlIIIIlIlllI - (((cK968.K[5] ^ 574) + 734) ^ 1168748022);
                int i16 = cK968.K[1];
                if (((i16 * (i16 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                i11 = ((cK968.K[2] + 110) ^ 745) - 1318589310;
            }
        } else if ((llIlIIIIlIIIlI & (cK968.K[7] ^ 249687420)) != 0) {
            llIlIIIIlIIlII -= (llIlIIIIlIlllI - (((cK968.K[7] + 201) ^ 595) - 249687060)) >>> (cK968.K[13] - 570463774);
            int i17 = cK968.K[1];
            if (((i17 * (i17 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            i11 = ((cK968.K[2] + 110) ^ 745) - 1318589310;
        }
        if (i11 != 0) {
            throw new IllegalArgumentException(mS(((cK968.K[7] ^ 748) + 697) ^ 249688650, cK968.K[3] ^ 954838603, ((cK968.K[2] + 230) ^ 977) - 1318545825));
        }
        AffineTransform transform = this.b.getTransform();
        this.b.translate(llIlIIIIlIIlII, llIlIIIIlIIIll);
        this.b.transform(affineTransform);
        this.b.drawImage(llIlIIIIllIIII, ((cK968.K[7] + 871) ^ 141) - 249688169, ((cK968.K[10] ^ 984) + 912) ^ 221372968, llIlIIIIlIIlll, llIlIIIIIlllII, llIlIIIIlIlIIl, llIlIIIIlIlIII, llIlIIIIlIlIIl + llIlIIIIlIIlll, llIlIIIIlIlIII + llIlIIIIIlllII, (ImageObserver) null);
        this.b.setTransform(transform);
        int i18 = cK968.K[1];
        if (((i18 * (i18 + 1)) & 1) != 0) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Graphics
    public void setClip(int llIlIlIIIIlllI, int llIlIlIIIIllIl, int llIlIlIIIIllII, int llIlIlIIIIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.b.setClip(llIlIlIIIIlllI, llIlIlIIIIllIl, llIlIlIIIIllII, llIlIlIIIIlIll);
        this.e.x = llIlIlIIIIlllI;
        this.e.y = llIlIlIIIIllIl;
        this.e.width = llIlIlIIIIllII;
        this.e.height = llIlIlIIIIlIll;
    }

    public Graphics2D getGraphics() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.b;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Graphics
    public void setFont(Font llIlIlIIlIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.f = llIlIlIIlIlIII;
        J2SEFont llIlIlIIlIIlll = (J2SEFont) ((J2SEFontManager) DeviceFactory.getDevice().getFontManager()).a(this.f);
        this.b.setFont(llIlIlIIlIIlll.getFont());
    }

    @Override // javax.microedition.lcdui.Graphics
    public void clipRect(int llIlIlIIIlllIl, int llIlIlIIIlllII, int llIlIlIIIllIll, int llIlIlIIIllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.b.clipRect(llIlIlIIIlllIl, llIlIlIIIlllII, llIlIlIIIllIll, llIlIlIIIllIlI);
            this.e = this.b.getClipBounds();
        }
    }

    @Override // javax.microedition.lcdui.Graphics
    public int getColor() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.d;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Graphics
    public void drawArc(int llIlIIllllIIIl, int llIlIIllllIIII, int llIlIIlllIllll, int llIlIIlllIlllI, int llIlIIlllIllIl, int llIlIIlllIllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.b.drawArc(llIlIIllllIIIl, llIlIIllllIIII, llIlIIlllIllll, llIlIIlllIlllI, llIlIIlllIllIl, llIlIIlllIllII);
        }
    }

    @Override // javax.microedition.lcdui.Graphics
    public void drawLine(int llIlIIllIIlIIl, int llIlIIllIIlIII, int llIlIIllIIIlll, int llIlIIllIIIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.b.drawLine(llIlIIllIIlIIl, llIlIIllIIlIII, llIlIIllIIIlll, llIlIIllIIIllI);
        }
    }

    @Override // javax.microedition.lcdui.Graphics
    public int getClipX() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.e.x;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Graphics
    public void fillArc(int llIlIIIlllllll, int llIlIIIllllllI, int llIlIIIlllllIl, int llIlIIIlllllII, int llIlIIIllllIll, int llIlIIIllllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.b.fillArc(llIlIIIlllllll, llIlIIIllllllI, llIlIIIlllllIl, llIlIIIlllllII, llIlIIIllllIll, llIlIIIllllIlI);
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 13859;
        sArr[1] = -17304;
        sArr[2] = -31261;
        sArr[3] = -12194;
        sArr[4] = -5012;
        sArr[5] = -32691;
        sArr[6] = 32328;
        sArr[7] = 4731;
        sArr[8] = 24169;
        sArr[9] = 8412;
        sArr[10] = 19383;
        sArr[11] = 23180;
        sArr[12] = 4072;
        sArr[13] = 10745;
        sArr[14] = -22210;
        sArr[15] = 30556;
        sArr[16] = 20053;
        sArr[17] = 3287;
        sArr[18] = -31250;
        sArr[19] = 10275;
        sArr[20] = -978;
        sArr[21] = 14410;
        sArr[22] = -27125;
        sArr[23] = 27204;
        sArr[24] = 11930;
        sArr[25] = -28347;
        sArr[26] = -29817;
        sArr[27] = -15780;
        sArr[28] = -22536;
        sArr[29] = -28185;
        sArr[30] = -24242;
        sArr[31] = -182;
        sArr[32] = 5733;
        sArr[33] = 11463;
        sArr[34] = 11772;
        sArr[35] = -28653;
        sArr[36] = 31752;
        sArr[37] = 24649;
        sArr[38] = -12828;
        sArr[39] = -21959;
        sArr[40] = 3725;
        sArr[41] = -18112;
        sArr[42] = 9184;
        sArr[43] = -25929;
        sArr[44] = 30675;
        sArr[45] = -9766;
        sArr[46] = 4401;
        sArr[47] = 16417;
        sArr[48] = 18199;
        sArr[49] = -27618;
        sArr[50] = 28058;
        sArr[51] = -28525;
        sArr[52] = -27492;
        sArr[53] = -26506;
        sArr[54] = 17911;
        sArr[55] = -11598;
        sArr[56] = -16760;
        sArr[57] = -26487;
        sArr[58] = 1011;
        sArr[59] = -30134;
        sArr[60] = -24604;
        sArr[61] = -11820;
        sArr[62] = 20924;
        sArr[63] = -2116;
        sArr[64] = -22831;
        sArr[65] = 13327;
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
