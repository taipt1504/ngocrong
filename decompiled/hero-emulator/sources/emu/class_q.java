package emu;

import javax.microedition.lcdui.Display;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_q.class */
public final class class_q implements Runnable {
    public /* synthetic */ int b;
    public /* synthetic */ int a;
    public /* synthetic */ class_n c;

    public class_q(class_n lIlllIlIIIlIlI, int lIlllIlIIIlIIl, int lIlllIlIIIlIII) {
        this.c = lIlllIlIIIlIlI;
        this.a = lIlllIlIIIlIIl;
        this.b = lIlllIlIIIlIII;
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
            Display.access$000(this.c.a).pointerDragged(this.a, this.b);
        }
    }
}
