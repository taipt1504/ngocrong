package emu;

import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/scaledDisplayFrame2.class */
public final class scaledDisplayFrame2 implements MouseMotionListener {
    public /* synthetic */ int b;
    public /* synthetic */ menuScaledDisplayListener c;
    public /* synthetic */ MouseMotionListener a;

    public final void mouseMoved(MouseEvent lIlIlllIlIIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a.mouseMoved(menuScaledDisplayListener.a(this.c, lIlIlllIlIIlIIl, this.b));
        }
    }

    public final void mouseDragged(MouseEvent lIlIlllIlIIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a.mouseDragged(menuScaledDisplayListener.a(this.c, lIlIlllIlIIllll, this.b));
        }
    }

    public scaledDisplayFrame2(menuScaledDisplayListener lIlIlllIlIlIlll, int lIlIlllIlIlIllI) {
        this.c = lIlIlllIlIlIlll;
        this.b = lIlIlllIlIlIllI;
        this.a = this.c.a.getActiveDisplayComponent().getMouseMotionListener();
    }
}
