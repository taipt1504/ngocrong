package emu;

import javax.microedition.lcdui.Display;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_p.class */
public final class class_p implements Runnable {
    public /* synthetic */ int b;
    public /* synthetic */ class_n c;
    public /* synthetic */ int a;

    public class_p(class_n lIIIIIllllIlIlI, int lIIIIIllllIIlIl, int lIIIIIllllIlIII) {
        this.c = lIIIIIllllIlIlI;
        this.a = lIIIIIllllIIlIl;
        this.b = lIIIIIllllIlIII;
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
        }
        try {
            Display.access$000(this.c.a).pointerReleased(this.a, this.b);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Throwable lIIIIIllllIIIIl) {
            throw new RuntimeException(lIIIIIllllIIIIl);
        }
    }
}
