package emu;

import javax.microedition.lcdui.Display;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_o.class */
public final class class_o implements Runnable {
    public /* synthetic */ int b;
    public /* synthetic */ int a;
    public /* synthetic */ class_n c;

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
            Display.access$000(this.c.a).pointerPressed(this.a, this.b);
        }
    }

    public class_o(class_n lllllllIllIllll, int lllllllIllIlllI, int lllllllIllIllIl) {
        this.c = lllllllIllIllll;
        this.a = lllllllIllIlllI;
        this.b = lllllllIllIllIl;
    }
}
