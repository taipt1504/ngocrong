package emu;

import java.awt.Image;
import java.awt.image.ImageObserver;
import org.microemu.device.j2se.J2SEImmutableImage;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_bR.class */
public final class class_bR implements ImageObserver {
    public final /* synthetic */ J2SEImmutableImage a;

    public class_bR(J2SEImmutableImage llIlIllIllIlllI) {
        this.a = llIlIllIllIlllI;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v22, types: [boolean, int] */
    public final boolean imageUpdate(Image image, int llIlIllIllIIIll, int i, int i2, int llIlIllIllIIIII, int llIlIllIlIlllll) {
        ?? r0;
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if ((llIlIllIllIIIll & (((cK968.K[11] + 249) ^ 885) - 790947334)) != 0) {
            J2SEImmutableImage.a(this.a, llIlIllIllIIIII);
        }
        if ((llIlIllIllIIIll & (cK968.K[4] ^ 903688164)) == 0) {
            return cK968.K[14] - 586648939;
        }
        synchronized (this) {
            J2SEImmutableImage.b(this.a, llIlIllIlIlllll);
            notify();
            r0 = ((cK968.K[4] + 520) ^ 94) - 903688624;
        }
        return r0;
    }
}
