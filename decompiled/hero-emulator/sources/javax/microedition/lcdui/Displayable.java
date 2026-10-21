package javax.microedition.lcdui;

import emu.cK968;
import emu.class_w;
import java.util.Vector;
import org.microemu.app.Main;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.ui.CommandUI;
import org.microemu.device.ui.DisplayableUI;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/Displayable.class */
public abstract class Displayable {
    public /* synthetic */ DisplayableUI ui;
    public /* synthetic */ int viewPortHeight;
    public /* synthetic */ Ticker ticker;
    public /* synthetic */ String title;
    public /* synthetic */ int viewPortY;
    public static /* synthetic */ long timeClick = 0;
    public static /* synthetic */ boolean enableAutoSleep = false;
    public /* synthetic */ Device device = DeviceFactory.getDevice();
    public /* synthetic */ Display currentDisplay = null;
    public /* synthetic */ int width = ((cK968.K[11] + 249) ^ 885) - 790947336;
    public /* synthetic */ int height = cK968.K[4] ^ (-903688167);
    public /* synthetic */ boolean fullScreenMode = ((cK968.K[4] + 520) ^ 94) - 903688624;
    public /* synthetic */ CommandListener listener = null;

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

    public Device getDevice() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.device;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void keyRepeated(int i) throws Throwable {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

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

    public final void hideNotify(Display display) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.ui.hideNotify();
            hideNotify();
        }
    }

    public void removeCommand(Command lllllIIlIIlIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.ui.removeCommandUI(lllllIIlIIlIIII.ui);
        }
    }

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

    public final void showNotify(Display lllllIIIIlIIlll) {
        int lllllIIIIlIIlIl;
        int lllllIIIIlIIlII;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.currentDisplay = lllllIIIIlIIlll;
        this.viewPortY = ((cK968.K[11] + 249) ^ 885) - 790947335;
        class_w lllllIIIIlIIllI = new class_w(getTitle());
        this.viewPortHeight = (getHeight() - lllllIIIIlIIllI.b()) - (cK968.K[4] ^ 903688167);
        if (this.ticker != null) {
            this.viewPortHeight -= this.ticker.getHeight();
        }
        if (this.fullScreenMode) {
            lllllIIIIlIIlIl = this.device.getDeviceDisplay().getFullWidth();
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            lllllIIIIlIIlIl = this.device.getDeviceDisplay().getWidth();
        }
        if (this.fullScreenMode) {
            lllllIIIIlIIlII = this.device.getDeviceDisplay().getFullHeight();
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            lllllIIIIlIIlII = this.device.getDeviceDisplay().getHeight();
        }
        if (this.width != lllllIIIIlIIlIl || this.height != lllllIIIIlIIlII) {
            sizeChanged(lllllIIIIlIIlll);
        }
        showNotify();
        this.ui.showNotify();
    }

    public abstract void paint(Graphics graphics);

    public void pointerReleased(int i, int i2) throws Throwable {
        int i3 = cK968.K[0];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public void keyPressed(int i) throws Throwable {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public void setUI(DisplayableUI lllllIIlIIlllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.ui = lllllIIlIIlllII;
        }
    }

    public Vector getCommands() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Vector lllllIIIllIIIll = new Vector();
        Vector commandsUI = this.ui.getCommandsUI();
        int lllllIIIllIIlIl = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (lllllIIIllIIlIl < commandsUI.size()) {
            lllllIIIllIIIll.addElement(((CommandUI) commandsUI.elementAt(lllllIIIllIIlIl)).getCommand());
            lllllIIIllIIlIl++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        return lllllIIIllIIIll;
    }

    public String getTitle() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.title;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setTitle(String lllllIIIlllIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.title = lllllIIIlllIlIl;
            this.ui.invalidate();
        }
    }

    public void addCommand(Command lllllIIlIIlIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.ui.addCommandUI(lllllIIlIIlIllI.ui);
        }
    }

    public void repaint(int lllllIIIlIIIIII, int lllllIIIIlllIlI, int lllllIIIIlllllI, int lllllIIIIllllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.currentDisplay != null) {
            this.currentDisplay.repaint(this, lllllIIIlIIIIII, lllllIIIIlllIlI, lllllIIIIlllllI, lllllIIIIllllIl);
        }
    }

    public void setTicker(Ticker lllllIIIllllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.ticker = lllllIIIllllllI;
            repaint();
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [boolean, int] */
    public boolean isShown() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.currentDisplay != null) {
            return this.currentDisplay.isShown(this);
        }
        ?? r0 = ((cK968.K[11] + 249) ^ 885) - 790947335;
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return r0;
    }

    public void setCommandListener(CommandListener lllllIIIllIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.listener = lllllIIIllIllll;
            this.ui.setCommandListener(lllllIIIllIllll);
        }
    }

    /* JADX WARN: Type inference failed for: r1v14, types: [boolean, int] */
    public Displayable(String lllllIIlIlIIlIl) {
        this.title = lllllIIlIlIIlIl;
        timeClick = System.currentTimeMillis();
    }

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

    public CommandListener getCommandListener() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.listener;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getHeight() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.height == ((cK968.K[11] + 249) ^ 885) - 790947336) {
            if (this.fullScreenMode) {
                this.height = this.device.getDeviceDisplay().getFullHeight();
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                this.height = this.device.getDeviceDisplay().getHeight();
            }
        }
        return this.height;
    }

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

    public Ticker getTicker() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.ticker;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getWidth() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.width == ((cK968.K[11] + 249) ^ 885) - 790947336) {
            if (this.fullScreenMode) {
                this.width = this.device.getDeviceDisplay().getFullWidth();
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                this.width = this.device.getDeviceDisplay().getWidth();
            }
        }
        return this.width;
    }

    public void repaint() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.currentDisplay != null) {
            if (!enableAutoSleep || System.currentTimeMillis() - timeClick < 300000) {
                repaint(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688166, getWidth(), getHeight());
            } else {
                Main.toggleGlobalSleep();
            }
        }
    }

    public final void sizeChanged(Display display) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.width = ((cK968.K[11] + 249) ^ 885) - 790947336;
        this.height = cK968.K[4] ^ (-903688167);
        sizeChanged(getWidth(), getHeight());
    }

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
