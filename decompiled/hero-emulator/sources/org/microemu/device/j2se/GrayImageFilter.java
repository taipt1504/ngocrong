package org.microemu.device.j2se;

import emu.cK968;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.Color;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/j2se/GrayImageFilter.class */
public class GrayImageFilter extends java.awt.image.RGBImageFilter {
    public /* synthetic */ double c;
    public /* synthetic */ double e;
    public /* synthetic */ double f;
    public /* synthetic */ double d;
    public /* synthetic */ double a;
    public /* synthetic */ double b;

    public int filterRGB(int i, int i2, int lIIlIIllIlIlIll) {
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIIlIIllIlIllIl = lIIlIIllIlIlIll & (((cK968.K[11] + 249) ^ 885) - 807724551);
        int lIIlIIllIlIIllI = (lIIlIIllIlIlIll >>> (cK968.K[4] ^ 903688182)) & (((cK968.K[4] + 520) ^ 94) - 903688369);
        int lIIlIIllIlIlIlI = (lIIlIIllIlIlIll >>> (cK968.K[14] - 586648932)) & (cK968.K[5] - 1168746536);
        int i4 = ((int) (((this.a * ((double) lIIlIIllIlIIllI)) + (this.b * ((double) lIIlIIllIlIlIlI))) + (this.c * ((double) (lIIlIIllIlIlIll & (cK968.K[4] - 903687911)))))) % (cK968.K[7] ^ 249687165);
        int lIIlIIllIlIlIll2 = i4;
        if (i4 > (((cK968.K[12] ^ 401) + 864) ^ 1055414128)) {
            lIIlIIllIlIlIll2 = ((cK968.K[6] + 244) ^ 242) - 368121659;
        }
        Color lIIlIIllIlIlIIl = ((J2SEDeviceDisplay) DeviceFactory.getDevice().getDeviceDisplay()).getForegroundColor();
        int lIIlIIllIlIIllI2 = ((int) (this.d * ((double) lIIlIIllIlIlIll2))) + lIIlIIllIlIlIIl.getRed();
        int lIIlIIllIlIlIlI2 = ((int) (this.e * ((double) lIIlIIllIlIlIll2))) + lIIlIIllIlIlIIl.getGreen();
        return lIIlIIllIlIllIl | (lIIlIIllIlIIllI2 << (((cK968.K[6] + 388) ^ 247) - 368122271)) | (lIIlIIllIlIlIlI2 << ((-1518186683) + cK968.K[9])) | (((int) (this.f * ((double) lIIlIIllIlIlIll2))) + lIIlIIllIlIlIIl.getBlue());
    }

    public GrayImageFilter() {
        this(0.2126d, 0.7152d, 0.0722d);
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [boolean, int] */
    public GrayImageFilter(double lIIlIIllIllllll, double lIIlIIllIlllllI, double lIIlIIllIllllIl) {
        this.a = lIIlIIllIllllll;
        this.b = lIIlIIllIlllllI;
        this.c = lIIlIIllIllllIl;
        this.canFilterIndexColorModel = ((cK968.K[11] + 249) ^ 885) - 790947334;
        Color lIIlIIllIllllII = ((J2SEDeviceDisplay) DeviceFactory.getDevice().getDeviceDisplay()).getBackgroundColor();
        Color foregroundColor = ((J2SEDeviceDisplay) DeviceFactory.getDevice().getDeviceDisplay()).getForegroundColor();
        this.d = ((double) (lIIlIIllIllllII.getRed() - foregroundColor.getRed())) / 256.0d;
        this.e = ((double) (lIIlIIllIllllII.getGreen() - foregroundColor.getGreen())) / 256.0d;
        this.f = ((double) (lIIlIIllIllllII.getBlue() - foregroundColor.getBlue())) / 256.0d;
    }
}
