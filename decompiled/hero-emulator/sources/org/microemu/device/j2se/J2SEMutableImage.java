package org.microemu.device.j2se;

import emu.cK968;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.awt.image.PixelGrabber;
import org.microemu.device.MutableImage;
import org.microemu.log.Logger;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/j2se/J2SEMutableImage.class */
public class J2SEMutableImage extends MutableImage {
    public /* synthetic */ int[] c;
    public /* synthetic */ PixelGrabber b = null;
    public /* synthetic */ BufferedImage a;
    private static short[] fD = new short[92];

    @Override // javax.microedition.lcdui.Image
    public int getWidth() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a.getWidth();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public Image getImage() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Image
    public void getRGB(int[] llIllllllIIIllI, int llIllllllIIIlIl, int llIllllllIIIlII, int llIllllllIIIIll, int llIllllllIIIIlI, int llIllllllIIIIIl, int llIllllllIIIIII) {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIllllllIIIIIl <= 0 || llIllllllIIIIII <= 0) {
            return;
        }
        if (llIllllllIIIIll < 0 || llIllllllIIIIlI < 0 || llIllllllIIIIll + llIllllllIIIIIl > getWidth() || llIllllllIIIIlI + llIllllllIIIIII > getHeight()) {
            throw new IllegalArgumentException(mS(((cK968.K[6] + 244) ^ 242) - 368121860, ((cK968.K[6] + 388) ^ 247) - 368122249, (-1518145187) + cK968.K[9]));
        }
        if (llIllllllIIIlII < 0) {
            i = -llIllllllIIIlII;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            i = llIllllllIIIlII;
        }
        if (i < llIllllllIIIIIl) {
            throw new IllegalArgumentException(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688140, ((cK968.K[4] + 520) ^ 94) - 903644690));
        }
        if (llIllllllIIIllI == null) {
            throw new NullPointerException(mS(cK968.K[14] - 586648898, cK968.K[5] - 1168746779, cK968.K[4] - 903643504));
        }
        if (llIllllllIIIlIl < 0 || llIllllllIIIlIl + llIllllllIIIIIl > llIllllllIIIllI.length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        if (llIllllllIIIlII < 0) {
            if (llIllllllIIIlIl + (llIllllllIIIlII * (llIllllllIIIIII - (cK968.K[7] ^ 249687420))) < 0) {
                throw new ArrayIndexOutOfBoundsException();
            }
        } else if (llIllllllIIIlIl + (llIllllllIIIlII * (llIllllllIIIIII - (((cK968.K[12] ^ 401) + 864) ^ 1055414158))) + llIllllllIIIIIl > llIllllllIIIllI.length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        try {
            new PixelGrabber(this.a, llIllllllIIIIll, llIllllllIIIIlI, llIllllllIIIIIl, llIllllllIIIIII, llIllllllIIIllI, llIllllllIIIlIl, llIllllllIIIlII).grabPixels();
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (InterruptedException llIllllllIIlIII) {
            Logger.error((Throwable) llIllllllIIlIII);
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    static {
        mS_i0(fD);
    }

    public J2SEMutableImage(int lllIIIIIIIIIIII, int llIllllllllllll) {
        this.a = new BufferedImage(lllIIIIIIIIIIII, llIllllllllllll, ((cK968.K[11] + 249) ^ 885) - 790947334);
        Graphics llIlllllllllllI = this.a.getGraphics();
        llIlllllllllllI.setColor(Color.WHITE);
        llIlllllllllllI.fillRect(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688624, lllIIIIIIIIIIII, llIllllllllllll);
    }

    @Override // javax.microedition.lcdui.Image
    public javax.microedition.lcdui.Graphics getGraphics() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Graphics2D graphics = this.a.getGraphics();
        graphics.setClip(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688166, getWidth(), getHeight());
        J2SEDisplayGraphics llIllllllllIlII = new J2SEDisplayGraphics(graphics, this);
        llIllllllllIlII.setColor(((cK968.K[4] + 520) ^ 94) - 903688624);
        llIllllllllIlII.translate(-llIllllllllIlII.getTranslateX(), -llIllllllllIlII.getTranslateY());
        return llIllllllllIlII;
    }

    @Override // org.microemu.device.MutableImage
    public int[] getData() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.b == null) {
            this.c = new int[getWidth() * getHeight()];
            this.b = new PixelGrabber(this.a, ((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688166, getWidth(), getHeight(), this.c, ((cK968.K[4] + 520) ^ 94) - 903688624, getWidth());
        }
        try {
            this.b.grabPixels();
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (InterruptedException llIlllllllIIlII) {
            Logger.error((Throwable) llIlllllllIIlII);
        }
        return this.c;
    }

    @Override // javax.microedition.lcdui.Image
    public int getHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a.getHeight();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public MutableImage scale(int llIllllllIllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        BufferedImage llIllllllIllIIl = new BufferedImage(this.a.getWidth() * llIllllllIllIlI, this.a.getHeight() * llIllllllIllIlI, this.a.getType());
        Graphics2D llIllllllIllIII = llIllllllIllIIl.createGraphics();
        llIllllllIllIII.scale(llIllllllIllIlI, llIllllllIllIlI);
        llIllllllIllIII.drawImage(this.a, ((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688166, (ImageObserver) null);
        J2SEMutableImage llIllllllIlIlll = new J2SEMutableImage(llIllllllIllIIl.getWidth(), llIllllllIllIIl.getHeight());
        llIllllllIlIlll.a = llIllllllIllIIl;
        return llIllllllIlIlll;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    @Override // javax.microedition.lcdui.Image
    public boolean isMutable() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947334;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 11839;
        sArr[1] = -23471;
        sArr[2] = 15854;
        sArr[3] = -12205;
        sArr[4] = 21584;
        sArr[5] = -1940;
        sArr[6] = 1581;
        sArr[7] = -1434;
        sArr[8] = 3652;
        sArr[9] = -20241;
        sArr[10] = -9303;
        sArr[11] = 25198;
        sArr[12] = 26616;
        sArr[13] = -5605;
        sArr[14] = -1712;
        sArr[15] = -8340;
        sArr[16] = -10737;
        sArr[17] = 21633;
        sArr[18] = 3582;
        sArr[19] = 8261;
        sArr[20] = 23616;
        sArr[21] = -12164;
        sArr[22] = -23011;
        sArr[23] = -11660;
        sArr[24] = -4524;
        sArr[25] = -22275;
        sArr[26] = 9143;
        sArr[27] = -19842;
        sArr[28] = -12278;
        sArr[29] = 27147;
        sArr[30] = -1696;
        sArr[31] = 22365;
        sArr[32] = -31208;
        sArr[33] = -2958;
        sArr[34] = -20975;
        sArr[35] = -24522;
        sArr[36] = -7115;
        sArr[37] = 18699;
        sArr[38] = 11658;
        sArr[39] = 29509;
        sArr[40] = -31069;
        sArr[41] = -4082;
        sArr[42] = -15462;
        sArr[43] = -13727;
        sArr[44] = 14325;
        sArr[45] = 492;
        sArr[46] = -3759;
        sArr[47] = -18621;
        sArr[48] = 28264;
        sArr[49] = 13502;
        sArr[50] = 5616;
        sArr[51] = 26650;
        sArr[52] = -3045;
        sArr[53] = 26715;
        sArr[54] = 15789;
        sArr[55] = -28026;
        sArr[56] = 20044;
        sArr[57] = -5955;
        sArr[58] = -21455;
        sArr[59] = 8822;
        sArr[60] = 28678;
        sArr[61] = 6655;
        sArr[62] = -32400;
        sArr[63] = 5998;
        sArr[64] = 28307;
        sArr[65] = 25641;
        sArr[66] = -12854;
        sArr[67] = -26451;
        sArr[68] = -23378;
        sArr[69] = -26448;
        sArr[70] = -6755;
        sArr[71] = -30122;
        sArr[72] = -12772;
        sArr[73] = 22733;
        sArr[74] = 17409;
        sArr[75] = 2630;
        sArr[76] = -22568;
        sArr[77] = -24081;
        sArr[78] = 22848;
        sArr[79] = 16224;
        sArr[80] = -27037;
        sArr[81] = 21593;
        sArr[82] = -550;
        sArr[83] = 4255;
        sArr[84] = 23712;
        sArr[85] = 192;
        sArr[86] = -23153;
        sArr[87] = 23141;
        sArr[88] = 3627;
        sArr[89] = -1826;
        sArr[90] = -9202;
        sArr[91] = 14933;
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
