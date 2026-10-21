package org.microemu.device.j2se;

import emu.cK968;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.Color;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/j2se/RGBImageFilter.class */
public class RGBImageFilter extends java.awt.image.RGBImageFilter {
    public /* synthetic */ Color d;
    public /* synthetic */ double c;
    public /* synthetic */ double a;
    public /* synthetic */ double b;
    public /* synthetic */ Color e;

    public int filterRGB(int i, int i2, int lIlIIllllllIllI) {
        int lIlIIllllllIlll;
        int lIlIIllllllIlIl;
        int lIlIIllllllIllI2;
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIlIIlllllllIII = lIlIIllllllIllI & (((cK968.K[11] + 249) ^ 885) - 807724551);
        int i4 = (lIlIIllllllIllI >>> (cK968.K[4] ^ 903688182)) & (((cK968.K[4] + 520) ^ 94) - 903688369);
        int i5 = (lIlIIllllllIllI >>> (cK968.K[14] - 586648932)) & (cK968.K[5] - 1168746536);
        int i6 = lIlIIllllllIllI & (cK968.K[4] - 903687911);
        if (this.a > 0.0d) {
            lIlIIllllllIlll = (((int) (((double) i4) * this.a)) / (cK968.K[7] ^ 249687426)) + this.d.getRed();
            int i7 = cK968.K[1];
            if (((i7 * (i7 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            lIlIIllllllIlll = (((int) (((double) i4) * (-this.a))) / (((cK968.K[12] ^ 401) + 864) ^ 1055414128)) + this.e.getRed();
        }
        if (this.a > 0.0d) {
            lIlIIllllllIlIl = (((int) (((double) i5) * this.b)) / (((cK968.K[6] + 244) ^ 242) - 368121659)) + this.d.getGreen();
            int i8 = cK968.K[1];
            if (((i8 * (i8 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            lIlIIllllllIlIl = (((int) (((double) i5) * (-this.b))) / (((cK968.K[6] + 388) ^ 247) - 368122032)) + this.e.getGreen();
        }
        if (this.a > 0.0d) {
            lIlIIllllllIllI2 = (((int) (((double) i6) * this.c)) / ((-1518186436) + cK968.K[9])) + this.d.getBlue();
            int i9 = cK968.K[1];
            if (((i9 * (i9 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            lIlIIllllllIllI2 = (((int) (((double) i6) * (-this.c))) / (cK968.K[3] ^ 954838718)) + this.e.getBlue();
        }
        return lIlIIlllllllIII | (lIlIIllllllIlll << (cK968.K[13] - 570463759)) | (lIlIIllllllIlIl << (((cK968.K[2] + 714) ^ 165) - 1318589263)) | lIlIIllllllIllI2;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    public RGBImageFilter() {
        this.canFilterIndexColorModel = ((cK968.K[11] + 249) ^ 885) - 790947334;
        this.d = ((J2SEDeviceDisplay) DeviceFactory.getDevice().getDeviceDisplay()).getBackgroundColor();
        this.e = ((J2SEDeviceDisplay) DeviceFactory.getDevice().getDeviceDisplay()).getForegroundColor();
        this.a = this.e.getRed() - this.d.getRed();
        this.b = this.e.getGreen() - this.d.getGreen();
        this.c = this.e.getBlue() - this.d.getBlue();
    }
}
