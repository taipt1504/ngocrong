package emu;

import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_l.class */
public final class class_l implements Runnable {
    public /* synthetic */ class_k b;
    public /* synthetic */ Displayable a;

    public class_l(class_k llIIlIlIllIlIlI) {
        this.b = llIIlIlIllIlIlI;
        this.a = Display.access$000(this.b.a);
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
            this.a.hideNotify(this.b.a);
        }
    }
}
