package emu;

import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/scaledDisplayFrame3.class */
public final class scaledDisplayFrame3 implements MouseWheelListener {
    public /* synthetic */ menuScaledDisplayListener c;
    public /* synthetic */ MouseWheelListener a;
    public /* synthetic */ int b;

    public scaledDisplayFrame3(menuScaledDisplayListener lIlIIlllIlIIlll, int lIlIIlllIlIIllI) {
        this.c = lIlIIlllIlIIlll;
        this.b = lIlIIlllIlIIllI;
        this.a = this.c.a.getActiveDisplayComponent().getMouseWheelListener();
    }

    public final void mouseWheelMoved(MouseWheelEvent lIlIIlllIIlllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a.mouseWheelMoved(menuScaledDisplayListener.a(this.c, lIlIIlllIIlllll, this.b));
        }
    }
}
