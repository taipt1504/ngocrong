package emu;

import java.awt.image.BufferedImage;
import org.microemu.app.Main;
import org.microemu.app.ui.DisplayRepaintListener;
import org.microemu.device.MutableImage;
import org.microemu.device.j2se.J2SEMutableImage;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/an.class */
public final class an implements DisplayRepaintListener {
    public /* synthetic */ long a = 0;
    public /* synthetic */ am b;

    @Override // org.microemu.app.ui.DisplayRepaintListener
    public final void repaintInvoked(MutableImage lllIlIlIlIlIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this.b.a) {
            if (Main.g(this.b.a) != null) {
                if (this.a == 0) {
                    this.a = System.currentTimeMillis();
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    long lllIlIlIlIllIII = System.currentTimeMillis();
                    Main.g(this.b.a).setDelay((int) (lllIlIlIlIllIII - this.a));
                    this.a = lllIlIlIlIllIII;
                }
                Main.g(this.b.a).addFrame((BufferedImage) ((J2SEMutableImage) lllIlIlIlIlIllI).getImage());
            }
        }
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public an(am lllIlIlIllIIIII) {
        this.b = lllIlIlIllIIIII;
    }
}
