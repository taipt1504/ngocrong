package javax.microedition.lcdui.game;

import emu.cK968;
import emu.class_Beeee;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import org.microemu.MIDletBridge;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/game/GameCanvas.class */
public abstract class GameCanvas extends Canvas {
    public /* synthetic */ Image offscreenBuffer;
    public /* synthetic */ int latchedKeyState;
    public /* synthetic */ int actualKeyState;
    public /* synthetic */ boolean suppressKeyEvents;
    public static final /* synthetic */ int GAME_D_PRESSED = 4096;
    public static final /* synthetic */ int LEFT_PRESSED = 4;
    public static final /* synthetic */ int RIGHT_PRESSED = 32;
    public static final /* synthetic */ int GAME_B_PRESSED = 1024;
    public static final /* synthetic */ int DOWN_PRESSED = 64;
    public static final /* synthetic */ int GAME_C_PRESSED = 2048;
    public static final /* synthetic */ int GAME_A_PRESSED = 512;
    public static final /* synthetic */ int FIRE_PRESSED = 256;
    public static final /* synthetic */ int UP_PRESSED = 2;

    public static int access$272(GameCanvas lIIIllIIIIIIII, int lIIIlIllllllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int i2 = lIIIllIIIIIIII.actualKeyState & lIIIlIllllllll;
        lIIIllIIIIIIII.actualKeyState = i2;
        return i2;
    }

    @Override // javax.microedition.lcdui.Canvas, javax.microedition.lcdui.Displayable
    public void paint(Graphics lIIIllIIllIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            lIIIllIIllIIII.drawImage(this.offscreenBuffer, ((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688604);
        }
    }

    public int getKeyStates() {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (this) {
            i = this.latchedKeyState;
            this.latchedKeyState = this.actualKeyState;
        }
        return i;
    }

    public static boolean access$000(GameCanvas lIIIllIIIlIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lIIIllIIIlIIII.suppressKeyEvents;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void flushGraphics(int lIIIllIIlIIlll, int lIIIllIIlIIIIl, int lIIIllIIlIIlIl, int lIIIllIIIlllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            repaint(lIIIllIIlIIlll, lIIIllIIlIIIIl, lIIIllIIlIIlIl, lIIIllIIIlllll);
            serviceRepaints();
        }
    }

    public static int access$202(GameCanvas lIIIlIlllllIlI, int lIIIlIlllllIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lIIIlIlllllIlI.actualKeyState = lIIIlIlllllIIl;
        return lIIIlIlllllIIl;
    }

    public void flushGraphics() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            repaint();
            serviceRepaints();
        }
    }

    public Graphics getGraphics() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.offscreenBuffer.getGraphics();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static int access$276(GameCanvas lIIIllIIIIIllI, int lIIIllIIIIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int i2 = lIIIllIIIIIllI.actualKeyState | lIIIllIIIIIlIl;
        lIIIllIIIIIllI.actualKeyState = i2;
        return i2;
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [byte, int] */
    public GameCanvas(boolean lIIIllIIlllIIl) {
        MIDletBridge.registerGameCanvasKeyAccess(this, new class_Beeee(this, ((cK968.K[11] + 249) ^ 885) - 790947335));
        this.suppressKeyEvents = lIIIllIIlllIIl;
        this.offscreenBuffer = Image.createImage(getWidth(), getHeight());
    }

    public static int access$176(GameCanvas lIIIllIIIIllII, int lIIIllIIIIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int i2 = lIIIllIIIIllII.latchedKeyState | lIIIllIIIIlIll;
        lIIIllIIIIllII.latchedKeyState = i2;
        return i2;
    }
}
