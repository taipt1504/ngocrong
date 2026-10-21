package emu;

import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import org.microemu.device.DeviceFactory;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_w.class */
public class class_w {
    public /* synthetic */ int d;
    public /* synthetic */ int[] b;
    public /* synthetic */ boolean c;
    public /* synthetic */ int f;
    public /* synthetic */ int e;
    public /* synthetic */ String a;

    public final int a(int lIlIIllIIllIll) {
        int iSubstringWidth;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this) {
            if (this.d == ((cK968.K[11] + 249) ^ 885) - 790947336) {
                c();
            }
            int lIlIIllIIllllI = cK968.K[4] ^ 903688166;
            Font defaultFont = Font.getDefaultFont();
            int lIlIIllIIlllll = ((cK968.K[4] + 520) ^ 94) - 903688624;
            while (lIlIIllIIlllll < this.d && lIlIIllIIllIll >= this.b[lIlIIllIIlllll]) {
                lIlIIllIIllllI = this.b[lIlIIllIIlllll];
                lIlIIllIIlllll++;
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            iSubstringWidth = defaultFont.substringWidth(this.a, lIlIIllIIllllI, lIlIIllIIllIll - lIlIIllIIllllI);
        }
        return iSubstringWidth;
    }

    public final void c(int lIlIIIllllllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this) {
            this.f = lIlIIIllllllII;
            this.d = ((cK968.K[11] + 249) ^ 885) - 790947336;
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public void c() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.a != null) {
            this.e = DeviceFactory.getDevice().getDeviceDisplay().getWidth() - this.f;
            int lIlIIIlllIIlII = ((cK968.K[11] + 249) ^ 885) - 790947335;
            int lIlIIIlllIIIll = cK968.K[4] ^ 903688166;
            this.d = ((cK968.K[4] + 520) ^ 94) - 903688624;
            Font defaultFont = Font.getDefaultFont();
            int lIlIIIlllIIlIl = cK968.K[14] - 586648940;
            while (lIlIIIlllIIlIl < this.a.length()) {
                if (this.a.charAt(lIlIIIlllIIlIl) == cK968.K[5] - 1168746759) {
                    lIlIIIlllIIIll = lIlIIIlllIIlIl + (cK968.K[4] - 903688165);
                }
                if (this.a.charAt(lIlIIIlllIIlIl) == (cK968.K[7] ^ 249687415)) {
                    d(lIlIIIlllIIlIl);
                    lIlIIIlllIIIll = ((cK968.K[12] ^ 401) + 864) ^ 1055414159;
                    lIlIIIlllIIlII = lIlIIIlllIIlIl + (((cK968.K[6] + 244) ^ 242) - 368121913);
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else if (defaultFont.substringWidth(this.a, lIlIIIlllIIlII, (lIlIIIlllIIlIl - lIlIIIlllIIlII) + (((cK968.K[6] + 388) ^ 247) - 368122286)) > this.e) {
                    if (lIlIIIlllIIIll != 0) {
                        d(lIlIIIlllIIIll);
                        lIlIIIlllIIlIl = lIlIIIlllIIIll;
                        lIlIIIlllIIlII = lIlIIIlllIIIll;
                        int i3 = cK968.K[1];
                        if (((i3 * (i3 + 1)) & 1) != 0) {
                            throw null;
                        }
                    } else {
                        d(lIlIIIlllIIlIl);
                        lIlIIIlllIIlII = lIlIIIlllIIlIl + (-1518186690) + cK968.K[9];
                    }
                    lIlIIIlllIIIll = cK968.K[3] ^ 954838593;
                }
                lIlIIIlllIIlIl++;
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
    }

    public final int b(int lIlIIllIIIlIIl) {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIlIIllIIIlIII = ((cK968.K[11] + 249) ^ 885) - 790947335;
        synchronized (this) {
            if (this.d == (cK968.K[4] ^ (-903688167))) {
                c();
            }
            Font lIlIIllIIIlIll = Font.getDefaultFont();
            int lIlIIllIIIllII = ((cK968.K[4] + 520) ^ 94) - 903688624;
            while (lIlIIllIIIllII < this.d && lIlIIllIIIlIIl >= this.b[lIlIIllIIIllII]) {
                lIlIIllIIIlIII += lIlIIllIIIlIll.getHeight();
                lIlIIllIIIllII++;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            i = lIlIIllIIIlIII;
        }
        return i;
    }

    public static int a() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return Font.getDefaultFont().getHeight();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public final int a(Graphics lIlIIlIIIllIlI) {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.a == null) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        synchronized (this) {
            if (this.d == (cK968.K[4] ^ (-903688167))) {
                c();
            }
            Font lIlIIlIIlIIIIl = Font.getDefaultFont();
            int lIlIIlIIIlllll = ((cK968.K[4] + 520) ^ 94) - 903688624;
            int lIlIIlIIIlllIl = cK968.K[14] - 586648940;
            int lIlIIlIIlIIlIl = cK968.K[5] - 1168746791;
            while (lIlIIlIIlIIlIl < this.d) {
                if (this.c) {
                    lIlIIlIIIllIlI.setGrayScale(cK968.K[4] - 903688166);
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    lIlIIlIIIllIlI.setGrayScale(cK968.K[7] ^ 249687426);
                }
                lIlIIlIIIllIlI.fillRect(((cK968.K[12] ^ 401) + 864) ^ 1055414159, lIlIIlIIIlllll, this.e, lIlIIlIIlIIIIl.getHeight());
                if (this.c) {
                    lIlIIlIIIllIlI.setGrayScale(((cK968.K[6] + 244) ^ 242) - 368121659);
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    lIlIIlIIIllIlI.setGrayScale(((cK968.K[6] + 388) ^ 247) - 368122287);
                }
                lIlIIlIIIllIlI.drawSubstring(this.a, lIlIIlIIIlllIl, this.b[lIlIIlIIlIIlIl] - lIlIIlIIIlllIl, (-1518186691) + cK968.K[9], lIlIIlIIIlllll, cK968.K[3] ^ 954838593);
                lIlIIlIIIlllIl = this.b[lIlIIlIIlIIlIl];
                lIlIIlIIIlllll += lIlIIlIIlIIIIl.getHeight();
                lIlIIlIIlIIlIl++;
                int i5 = cK968.K[1];
                if (((i5 * (i5 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            if (lIlIIlIIIlllIl != this.a.length() || this.a.length() == 0) {
                if (this.c) {
                    lIlIIlIIIllIlI.setGrayScale(cK968.K[13] - 570463775);
                    int i6 = cK968.K[1];
                    if (((i6 * (i6 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    lIlIIlIIIllIlI.setGrayScale(((cK968.K[2] + 714) ^ 165) - 1318589016);
                }
                lIlIIlIIIllIlI.fillRect(cK968.K[12] ^ 1055413694, lIlIIlIIIlllll, this.e, lIlIIlIIlIIIIl.getHeight());
                if (this.c) {
                    lIlIIlIIIllIlI.setGrayScale(cK968.K[9] - 1518186436);
                    int i7 = cK968.K[1];
                    if (((i7 * (i7 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    lIlIIlIIIllIlI.setGrayScale(((cK968.K[9] ^ 808) + 936) ^ 1518188435);
                }
                String lIlIIlIIlIIIll = this.a;
                lIlIIlIIIllIlI.drawSubstring(lIlIIlIIlIIIll, lIlIIlIIIlllIl, lIlIIlIIlIIIll.length() - lIlIIlIIIlllIl, ((cK968.K[0] + 194) ^ 441) - 1240755557, lIlIIlIIIlllll, (-570463775) + cK968.K[13]);
                lIlIIlIIIlllll += lIlIIlIIlIIIIl.getHeight();
            }
            i = lIlIIlIIIlllll;
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public class_w(String lIlIIllIlIllll) {
        this.b = new int[((cK968.K[11] + 249) ^ 885) - 790947331];
        this.c = cK968.K[4] ^ 903688166;
        synchronized (this) {
            this.e = ((cK968.K[4] + 520) ^ 94) - 903688625;
            this.f = cK968.K[14] - 586648940;
            a(lIlIIllIlIllll);
        }
    }

    public final int b() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this) {
            if (this.d == ((cK968.K[11] + 249) ^ 885) - 790947336) {
                c();
            }
            Font defaultFont = Font.getDefaultFont();
            if (this.a == null) {
                return cK968.K[4] ^ 903688166;
            }
            if (this.d == 0) {
                return defaultFont.getHeight();
            }
            int lIlIIlIllIIIlI = this.d * defaultFont.getHeight();
            if (this.b[this.d - (((cK968.K[4] + 520) ^ 94) - 903688623)] != this.a.length() - (cK968.K[14] - 586648939) || this.a.charAt(this.a.length() - (cK968.K[5] - 1168746790)) != cK968.K[4] - 903688156) {
                lIlIIlIllIIIlI += defaultFont.getHeight();
            }
            return lIlIIlIllIIIlI;
        }
    }

    public final void a(boolean lIlIIlIlIlIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this) {
            this.c = lIlIIlIlIlIlIl;
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public class_w() {
        this((String) null);
    }

    public void d(int lIlIIIllllIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIlIIIllllIIII = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (lIlIIIllllIIII < this.d && lIlIIIllllIIIl >= this.b[lIlIIIllllIIII]) {
            lIlIIIllllIIII++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (this.d + (cK968.K[4] ^ 903688167) == this.b.length) {
            int[] lIlIIIllllIIll = new int[this.b.length + (((cK968.K[4] + 520) ^ 94) - 903688620)];
            System.arraycopy(this.b, cK968.K[14] - 586648940, lIlIIIllllIIll, cK968.K[5] - 1168746791, this.d);
            this.b = lIlIIIllllIIll;
        }
        int[] iArr = this.b;
        System.arraycopy(iArr, lIlIIIllllIIII, iArr, lIlIIIllllIIII + (cK968.K[4] - 903688165), this.d - lIlIIIllllIIII);
        this.b[lIlIIIllllIIII] = lIlIIIllllIIIl;
        this.d += cK968.K[7] ^ 249687420;
    }

    public final void a(String lIlIIlIIIIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this) {
            this.a = lIlIIlIIIIIlII;
            this.d = ((cK968.K[11] + 249) ^ 885) - 790947336;
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }
}
