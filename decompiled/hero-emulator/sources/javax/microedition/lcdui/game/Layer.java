package javax.microedition.lcdui.game;

import emu.cK968;
import javax.microedition.lcdui.Graphics;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/game/Layer.class */
public abstract class Layer {
    public /* synthetic */ int y;
    public /* synthetic */ boolean visible;
    public /* synthetic */ int x;
    public /* synthetic */ int width;
    public /* synthetic */ int height;

    public final int getHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.height;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public final int getX() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.x;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setPosition(int llllllIIllIlIIl, int llllllIIllIlIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this) {
            this.x = llllllIIllIlIIl;
            this.y = llllllIIllIlIII;
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public abstract void paint(Graphics graphics);

    public final boolean isVisible() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.visible;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public final int getY() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.y;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void move(int llllllIIlllIllI, int llllllIIlllIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this) {
            this.x += llllllIIlllIllI;
            this.y += llllllIIlllIlIl;
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public Layer(int llllllIlIIlllll, int llllllIlIIllllI, int llllllIlIIlllIl, int llllllIlIIlllII, boolean llllllIlIIllIll) {
        setSize(llllllIlIIlllIl, llllllIlIIlllII);
        setPosition(llllllIlIIlllll, llllllIlIIllllI);
        setVisible(llllllIlIIllIll);
    }

    public final int getWidth() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.width;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setSize(int llllllIlIIlIIII, int llllllIlIIIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llllllIlIIlIIII <= 0 || llllllIlIIIllll <= 0) {
            throw new IllegalArgumentException();
        }
        this.width = llllllIlIIlIIII;
        this.height = llllllIlIIIllll;
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public void setVisible(boolean llllllIIlIlllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.visible = llllllIIlIlllll;
        }
    }
}
