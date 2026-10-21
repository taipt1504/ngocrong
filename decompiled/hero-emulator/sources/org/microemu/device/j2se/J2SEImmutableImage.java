package org.microemu.device.j2se;

import emu.cK968;
import emu.class_bR;
import emu.class_bS;
import java.awt.Toolkit;
import java.awt.image.PixelGrabber;
import javax.microedition.lcdui.Image;
import org.microemu.log.Logger;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/j2se/J2SEImmutableImage.class */
public class J2SEImmutableImage extends Image {
    public /* synthetic */ java.awt.Image a;
    private static short[] fD = new short[92];
    public /* synthetic */ int b = ((cK968.K[11] + 249) ^ 885) - 790947336;
    public /* synthetic */ int c = cK968.K[4] ^ (-903688167);

    public J2SEImmutableImage(J2SEMutableImage llIIlllllllIIII) {
        this.a = Toolkit.getDefaultToolkit().createImage(llIIlllllllIIII.getImage().getSource());
    }

    @Override // javax.microedition.lcdui.Image
    public int getWidth() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.b == ((cK968.K[11] + 249) ^ 885) - 790947336) {
            class_bS class_bs = new class_bS(this);
            synchronized (class_bs) {
                try {
                    this.b = this.a.getWidth(class_bs);
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (NullPointerException e) {
                }
                if (this.b == (cK968.K[4] ^ (-903688167))) {
                    try {
                        class_bs.wait();
                        int i3 = cK968.K[1];
                        if (((i3 * (i3 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } catch (InterruptedException e2) {
                    }
                }
            }
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return this.b;
    }

    @Override // javax.microedition.lcdui.Image
    public int getHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.c == ((cK968.K[11] + 249) ^ 885) - 790947336) {
            class_bR llIIllllllIlIII = new class_bR(this);
            synchronized (llIIllllllIlIII) {
                try {
                    this.c = this.a.getHeight(llIIllllllIlIII);
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (NullPointerException e) {
                }
                if (this.c == (cK968.K[4] ^ (-903688167))) {
                    try {
                        llIIllllllIlIII.wait();
                        int i3 = cK968.K[1];
                        if (((i3 * (i3 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } catch (InterruptedException e2) {
                    }
                }
            }
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return this.c;
    }

    public static int a(J2SEImmutableImage llIIllllIllIlIl, int llIIllllIllIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        llIIllllIllIlIl.b = llIIllllIllIlII;
        return llIIllllIllIlII;
    }

    @Override // javax.microedition.lcdui.Image
    public void getRGB(int[] llIIlllllIIIlll, int llIIlllllIIIllI, int llIIlllllIIIlIl, int llIIlllllIIIlII, int llIIlllllIIIIll, int llIIlllllIIIIlI, int llIIlllllIIIIIl) {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIIlllllIIIIlI <= 0 || llIIlllllIIIIIl <= 0) {
            return;
        }
        if (llIIlllllIIIlII < 0 || llIIlllllIIIIll < 0 || llIIlllllIIIlII + llIIlllllIIIIlI > getWidth() || llIIlllllIIIIll + llIIlllllIIIIIl > getHeight()) {
            throw new IllegalArgumentException(mS(((cK968.K[6] + 244) ^ 242) - 368121860, ((cK968.K[6] + 388) ^ 247) - 368122249, (-1518145187) + cK968.K[9]));
        }
        if (llIIlllllIIIlIl < 0) {
            i = -llIIlllllIIIlIl;
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            i = llIIlllllIIIlIl;
        }
        if (i < llIIlllllIIIIlI) {
            throw new IllegalArgumentException(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688140, ((cK968.K[4] + 520) ^ 94) - 903644690));
        }
        if (llIIlllllIIIlll == null) {
            throw new NullPointerException(mS(cK968.K[14] - 586648898, cK968.K[5] - 1168746779, cK968.K[4] - 903643504));
        }
        if (llIIlllllIIIllI < 0 || llIIlllllIIIllI + llIIlllllIIIIlI > llIIlllllIIIlll.length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        if (llIIlllllIIIlIl < 0) {
            if (llIIlllllIIIllI + (llIIlllllIIIlIl * (llIIlllllIIIIIl - (cK968.K[7] ^ 249687420))) < 0) {
                throw new ArrayIndexOutOfBoundsException();
            }
        } else if (llIIlllllIIIllI + (llIIlllllIIIlIl * (llIIlllllIIIIIl - (((cK968.K[12] ^ 401) + 864) ^ 1055414158))) + llIIlllllIIIIlI > llIIlllllIIIlll.length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        try {
            new PixelGrabber(this.a, llIIlllllIIIlII, llIIlllllIIIIll, llIIlllllIIIIlI, llIIlllllIIIIIl, llIIlllllIIIlll, llIIlllllIIIllI, llIIlllllIIIlIl).grabPixels();
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (InterruptedException llIIlllllIIlIIl) {
            Logger.error((Throwable) llIIlllllIIlIIl);
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        }
    }

    public static int b(J2SEImmutableImage llIIllllIlIllll, int llIIllllIlIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        llIIllllIlIllll.c = llIIllllIlIlllI;
        return llIIllllIlIlllI;
    }

    public java.awt.Image getImage() {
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

    static {
        mS_i0(fD);
    }

    public J2SEImmutableImage(java.awt.Image llIIlllllllIllI) {
        this.a = llIIlllllllIllI;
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
