package emu;

import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Ticker;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_u.class */
public final class class_u implements Runnable {
    public /* synthetic */ Display a;

    public class_u(Display lIIlIIlIIllIIlI) {
        this.a = lIIlIIlIIllIIlI;
    }

    public class_u(Display lIIlIIlIIlIIIlI, byte lIIlIIlIIlIIIIl) {
        this(lIIlIIlIIlIIIlI);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Ticker lIIlIIlIIlIlIll;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (Display.access$000(this.a) == null || (lIIlIIlIIlIlIll = Display.access$000(this.a).getTicker()) == null) {
            return;
        }
        synchronized (lIIlIIlIIlIlIll) {
            if (lIIlIIlIIlIlIll.resetTextPosTo != ((cK968.K[11] + 249) ^ 885) - 790947336) {
                lIIlIIlIIlIlIll.textPos = lIIlIIlIIlIlIll.resetTextPosTo;
                lIIlIIlIIlIlIll.resetTextPosTo = cK968.K[4] ^ (-903688167);
            }
            lIIlIIlIIlIlIll.textPos -= Ticker.PAINT_MOVE;
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        this.a.repaint(Display.access$000(this.a), ((cK968.K[4] + 520) ^ 94) - 903688624, cK968.K[14] - 586648940, Display.access$000(this.a).getWidth(), Display.access$000(this.a).getHeight());
    }
}
