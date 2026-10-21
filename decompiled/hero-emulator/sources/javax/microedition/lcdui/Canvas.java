package javax.microedition.lcdui;

import emu.cK968;
import javax.microedition.lcdui.game.GameCanvas;
import org.microemu.MIDletBridge;
import org.microemu.device.DeviceFactory;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/Canvas.class */
public abstract class Canvas extends Displayable {
    public static final /* synthetic */ int FIRE = 8;
    public static final /* synthetic */ int KEY_NUM0 = 48;
    public static final /* synthetic */ int GAME_D = 12;
    public static final /* synthetic */ int KEY_NUM2 = 50;
    public static final /* synthetic */ int KEY_STAR = 42;
    public static final /* synthetic */ int KEY_NUM8 = 56;
    public static final /* synthetic */ int KEY_NUM9 = 57;
    public static final /* synthetic */ int DOWN = 6;
    public static final /* synthetic */ int KEY_NUM4 = 52;
    public static final /* synthetic */ int KEY_NUM5 = 53;
    public static final /* synthetic */ int GAME_B = 10;
    public static final /* synthetic */ int UP = 1;
    public static final /* synthetic */ int GAME_C = 11;
    public static final /* synthetic */ int GAME_A = 9;
    public static final /* synthetic */ int KEY_NUM6 = 54;
    public static final /* synthetic */ int KEY_NUM7 = 55;
    public static final /* synthetic */ int KEY_POUND = 35;
    public static final /* synthetic */ int KEY_NUM1 = 49;
    public static final /* synthetic */ int LEFT = 2;
    public static final /* synthetic */ int RIGHT = 5;
    public static final /* synthetic */ int KEY_NUM3 = 51;

    public void setFullScreenMode(boolean lIIllIIllIIllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.fullScreenMode != lIIllIIllIIllIl) {
            this.fullScreenMode = lIIllIIllIIllIl;
            if (this instanceof GameCanvas) {
                this.width = ((cK968.K[11] + 249) ^ 885) - 790947336;
                this.height = cK968.K[4] ^ (-903688167);
                MIDletBridge.getGameCanvasKeyAccess((GameCanvas) this).initBuffer();
            }
            if (this.currentDisplay != null) {
                sizeChanged(this.currentDisplay);
            }
        }
    }

    public boolean hasPointerMotionEvents() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.device.hasPointerMotionEvents();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Displayable
    public void sizeChanged(int i, int i2) {
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    @Override // javax.microedition.lcdui.Displayable
    public void pointerPressed(int i, int i2) {
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    @Override // javax.microedition.lcdui.Displayable
    public void keyPressed(int i) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public boolean hasPointerEvents() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.device.hasPointerEvents();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Displayable
    public void pointerReleased(int i, int i2) {
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public Canvas() {
        super((String) null);
        super.setUI(DeviceFactory.getDevice().getUIFactory().createCanvasUI(this));
    }

    public int getGameAction(int lIIllIlIIIIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return Display.getGameAction(lIIllIlIIIIlIIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public boolean hasRepeatEvents() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.device.hasRepeatEvents();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Displayable
    public void keyReleased(int i) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public final void serviceRepaints() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.currentDisplay != null) {
            this.currentDisplay.serviceRepaints();
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    public boolean isDoubleBuffered() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947334;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public String getKeyName(int lIIllIlIIIIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return Display.getKeyName(lIIllIlIIIIIIIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Displayable
    public void showNotify() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public int getKeyCode(int lIIllIlIIIIIlIl) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return Display.getKeyCode(lIIllIlIIIIIlIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.lcdui.Displayable
    public abstract void paint(Graphics graphics);

    @Override // javax.microedition.lcdui.Displayable
    public void pointerDragged(int i, int i2) {
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    @Override // javax.microedition.lcdui.Displayable
    public final void repaint() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.repaint();
        }
    }

    @Override // javax.microedition.lcdui.Displayable
    public final void repaint(int lIIllIIllIlllII, int lIIllIIllIllIll, int lIIllIIllIllIlI, int lIIllIIllIllIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.repaint(lIIllIIllIlllII, lIIllIIllIllIll, lIIllIIllIllIlI, lIIllIIllIllIIl);
        }
    }

    @Override // javax.microedition.lcdui.Displayable
    public void keyRepeated(int i) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    @Override // javax.microedition.lcdui.Displayable
    public void hideNotify() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }
}
