package emu;

import org.microemu.app.Main;
import org.microemu.app.ui.DisplayRepaintListener;
import org.microemu.device.MutableImage;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/cless_V.class */
public final class cless_V implements DisplayRepaintListener {
    public /* synthetic */ int a;
    public /* synthetic */ menuScaledDisplayListener b;

    public cless_V(menuScaledDisplayListener lIlIIlIlIIIllll, int lIlIIlIlIIIlllI) {
        this.b = lIlIIlIlIIIllll;
        this.a = lIlIIlIlIIIlllI;
    }

    @Override // org.microemu.app.ui.DisplayRepaintListener
    public final void repaintInvoked(MutableImage mutableImage) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            menuScaledDisplayListener.a(this.b, this.a, Main.p(this.b.a));
            Main.p(this.b.a).validate();
        }
    }
}
