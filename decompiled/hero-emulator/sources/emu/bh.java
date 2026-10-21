package emu;

import java.util.Map;
import org.microemu.app.util.MIDletThread;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/bh.class */
public final class bh extends Thread {
    public final /* synthetic */ Map a;

    public bh(String lIIIIIIlIlIIIIl, Map lIIIIIIlIlIIIII) {
        super(lIIIIIIlIlIIIIl);
        this.a = lIIIIIIlIlIIIII;
    }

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
            MIDletThread.a(this.a);
        }
    }
}
