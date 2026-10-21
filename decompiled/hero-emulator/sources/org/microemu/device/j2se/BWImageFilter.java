package org.microemu.device.j2se;

import emu.cK968;
import org.microemu.device.DeviceFactory;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/j2se/BWImageFilter.class */
public class BWImageFilter extends java.awt.image.RGBImageFilter {
    public /* synthetic */ double a;
    public /* synthetic */ double c;
    public /* synthetic */ double b;

    public int filterRGB(int i, int i2, int lllIllIlllllll) {
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int i4 = lllIllIlllllll & (((cK968.K[11] + 249) ^ 885) - 807724551);
        int lllIlllIIIIIII = (lllIllIlllllll >>> (cK968.K[4] ^ 903688182)) & (((cK968.K[4] + 520) ^ 94) - 903688369);
        int lllIllIllllllI = (lllIllIlllllll >>> (cK968.K[14] - 586648932)) & (cK968.K[5] - 1168746536);
        if (((int) ((this.a * ((double) lllIlllIIIIIII)) + (this.b * ((double) lllIllIllllllI)) + (this.c * ((double) (lllIllIlllllll & (cK968.K[4] - 903687911)))))) <= (cK968.K[7] ^ 249687298)) {
            return i4 | ((J2SEDeviceDisplay) DeviceFactory.getDevice().getDeviceDisplay()).getForegroundColor().getRGB();
        }
        int rgb = i4 | ((J2SEDeviceDisplay) DeviceFactory.getDevice().getDeviceDisplay()).getBackgroundColor().getRGB();
        int i5 = cK968.K[1];
        if (((i5 * (i5 + 1)) & 1) != 0) {
            throw null;
        }
        return rgb;
    }

    public BWImageFilter() {
        this(0.2126d, 0.7152d, 0.0722d);
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [boolean, int] */
    public BWImageFilter(double lllIlllIIIlIlI, double lllIlllIIIllIl, double lllIlllIIIllII) {
        this.a = lllIlllIIIlIlI;
        this.b = lllIlllIIIllIl;
        this.c = lllIlllIIIllII;
        this.canFilterIndexColorModel = ((cK968.K[11] + 249) ^ 885) - 790947334;
    }
}
