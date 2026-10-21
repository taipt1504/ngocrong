package emu;

import org.microemu.device.ui.EventDispatcher;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_bU.class */
public final class class_bU extends EventDispatcher.Event {
    public /* synthetic */ Runnable b;

    public class_bU(EventDispatcher lIllIllllIIIIll, Runnable lIllIllllIIIIlI) {
        super(lIllIllllIIIIll);
        this.b = lIllIllllIIIIlI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.b.run();
        }
    }
}
