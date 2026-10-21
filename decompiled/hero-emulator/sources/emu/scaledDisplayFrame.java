package emu;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/scaledDisplayFrame.class */
public final class scaledDisplayFrame implements MouseListener {
    public /* synthetic */ menuScaledDisplayListener c;
    public /* synthetic */ int b;
    public /* synthetic */ MouseListener a;

    public final void mousePressed(MouseEvent lIlIlIlllIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a.mousePressed(menuScaledDisplayListener.a(this.c, lIlIlIlllIIIlI, this.b));
        }
    }

    public final void mouseClicked(MouseEvent lIlIlIllllIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a.mouseClicked(menuScaledDisplayListener.a(this.c, lIlIlIllllIIll, this.b));
        }
    }

    public final void mouseExited(MouseEvent lIlIlIllIIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a.mouseExited(menuScaledDisplayListener.a(this.c, lIlIlIllIIIIIl, this.b));
        }
    }

    public scaledDisplayFrame(menuScaledDisplayListener lIlIllIIIIIlll, int lIlIllIIIIIlIl) {
        this.c = lIlIllIIIIIlll;
        this.b = lIlIllIIIIIlIl;
        this.a = this.c.a.getActiveDisplayComponent().getMouseListener();
    }

    public final void mouseEntered(MouseEvent lIlIlIllIIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a.mouseEntered(menuScaledDisplayListener.a(this.c, lIlIlIllIIlIII, this.b));
        }
    }

    public final void mouseReleased(MouseEvent lIlIlIllIllIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a.mouseReleased(menuScaledDisplayListener.a(this.c, lIlIlIllIllIIl, this.b));
        }
    }
}
