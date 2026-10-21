package emu;

import java.awt.Image;
import java.awt.image.ImageObserver;
import org.microemu.device.j2se.J2SEImmutableImage;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_bS.class */
public final class class_bS implements ImageObserver {
    public final /* synthetic */ J2SEImmutableImage a;

    public class_bS(J2SEImmutableImage lIIIIIIIIIIIIlI) {
        this.a = lIIIIIIIIIIIIlI;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v22, types: [boolean, int] */
    public final boolean imageUpdate(Image image, int llllllllllIlll, int i, int i2, int llllllllllIlII, int llllllllllIIll) {
        ?? r0;
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if ((llllllllllIlll & (((cK968.K[11] + 249) ^ 885) - 790947333)) != 0) {
            J2SEImmutableImage.b(this.a, llllllllllIIll);
        }
        if ((llllllllllIlll & (cK968.K[4] ^ 903688167)) == 0) {
            return cK968.K[14] - 586648939;
        }
        synchronized (this) {
            J2SEImmutableImage.a(this.a, llllllllllIlII);
            notify();
            r0 = ((cK968.K[4] + 520) ^ 94) - 903688624;
        }
        return r0;
    }
}
