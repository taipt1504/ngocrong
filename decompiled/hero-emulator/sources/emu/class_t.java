package emu;

import java.util.TimerTask;
import javax.microedition.lcdui.Display;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_t.class */
public final class class_t extends TimerTask {
    public final /* synthetic */ Runnable a;
    public /* synthetic */ Display b;

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            Display.access$100(this.b).put(this.a);
        }
    }

    public class_t(Display lllIllllIlllI, Runnable lllIllllIllIl) {
        this.b = lllIllllIlllI;
        this.a = lllIllllIllIl;
    }
}
