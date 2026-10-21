package emu;

import org.microemu.MIDletBridge;
import org.microemu.applet.Main;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/bk.class */
public final class bk extends Thread {
    public final /* synthetic */ Main a;

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            MIDletBridge.getMIDletAccess(Main.b(this.a)).startApp();
        }
    }

    public bk(Main lIIIlIIIIlllll, String lIIIlIIIIllllI) {
        super(lIIIlIIIIllllI);
        this.a = lIIIlIIIIlllll;
    }
}
