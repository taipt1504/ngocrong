package javax.microedition.lcdui;

import emu.cK968;
import emu.class_k;
import emu.class_m;
import emu.class_n;
import emu.class_r;
import emu.class_t;
import emu.class_u;
import java.util.Timer;
import javax.microedition.midlet.MIDlet;
import org.microemu.MIDletBridge;
import org.microemu.device.DeviceFactory;
import org.microemu.device.ui.EventDispatcher;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/Display.class */
public class Display {
    public /* synthetic */ class_n accessor;
    public static final /* synthetic */ int COLOR_BORDER;
    public static final /* synthetic */ int COLOR_HIGHLIGHTED_BORDER;
    public static final /* synthetic */ int ALERT;
    public static final /* synthetic */ int COLOR_HIGHLIGHTED_FOREGROUND;
    public static final /* synthetic */ int COLOR_BACKGROUND;
    public static final /* synthetic */ int COLOR_FOREGROUND;
    public static final /* synthetic */ int CHOICE_GROUP_ELEMENT;
    public static final /* synthetic */ int LIST_ELEMENT;
    public static final /* synthetic */ int COLOR_HIGHLIGHTED_BACKGROUND;
    private static short[] fD = new short[12];
    public /* synthetic */ Displayable current = null;
    public final /* synthetic */ Timer timer = new Timer();
    public /* synthetic */ EventDispatcher eventDispatcher = DeviceFactory.getDevice().getUIFactory().createEventDispatcher(this);

    public void repaint(Displayable llllIIIIIllIllI, int llllIIIIIllIlIl, int llllIIIIIllIlII, int llllIIIIIllIIll, int llllIIIIIllIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.current == llllIIIIIllIllI) {
            EventDispatcher llllIIIIIlllIIl = this.eventDispatcher;
            EventDispatcher llllIIIIIlllIII = this.eventDispatcher;
            llllIIIIIlllIII.getClass();
            llllIIIIIlllIIl.put((EventDispatcher.Event) new EventDispatcher.PaintEvent(llllIIIIIlllIII, llllIIIIIllIlIl, llllIIIIIllIlII, llllIIIIIllIIll, llllIIIIIllIIlI));
        }
    }

    public void setCurrentItem(Item item) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public int numColors() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return DeviceFactory.getDevice().getDeviceDisplay().numColors();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [boolean, int] */
    public boolean isShown(Displayable llllIIIIlIIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.current == null || this.current != llllIIIIlIIIlII) {
            return cK968.K[4] ^ 903688166;
        }
        ?? r0 = ((cK968.K[11] + 249) ^ 885) - 790947334;
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return r0;
    }

    public static Displayable access$002(Display llllIIIIIIlIIll, Displayable llllIIIIIIlIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        llllIIIIIIlIIll.current = llllIIIIIIlIIlI;
        return llllIIIIIIlIIlI;
    }

    public static Timer access$200(Display llllIIIIIIlIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llllIIIIIIlIlll.timer;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    public boolean flashBacklight(int i) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setScrollUp(boolean llllIIIIIlIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            DeviceFactory.getDevice().getDeviceDisplay().setScrollUp(llllIIIIIlIIIII);
        }
    }

    public static Displayable access$000(Display llllIIIIIIlllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llllIIIIIIlllIl.current;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int numAlphaLevels() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return DeviceFactory.getDevice().getDeviceDisplay().numAlphaLevels();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getBestImageHeight(int i) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void callSerially(Runnable llllIIIlIIIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.eventDispatcher.put(llllIIIlIIIllll);
        }
    }

    public boolean isColor() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return DeviceFactory.getDevice().getDeviceDisplay().isColor();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setScrollDown(boolean llllIIIIIlIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            DeviceFactory.getDevice().getDeviceDisplay().setScrollDown(llllIIIIIlIIlII);
        }
    }

    public Displayable getCurrent() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.current;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static Display getDisplay(MIDlet llllIIIlIIIIlIl) {
        Display llllIIIlIIIIllI;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (MIDletBridge.getMIDletAccess(llllIIIlIIIIlIl).getDisplayAccess() == null) {
            llllIIIlIIIIllI = new Display();
            MIDletBridge.getMIDletAccess(llllIIIlIIIIlIl).setDisplayAccess(llllIIIlIIIIllI.accessor);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            llllIIIlIIIIllI = MIDletBridge.getMIDletAccess(llllIIIlIIIIlIl).getDisplayAccess().getDisplay();
        }
        return llllIIIlIIIIllI;
    }

    /* JADX WARN: Type inference failed for: r7v4, types: [byte, int] */
    public Display() {
        this.accessor = null;
        this.accessor = new class_n(this, this);
        this.timer.scheduleAtFixedRate(new class_t(this, new class_u(this, ((cK968.K[11] + 249) ^ 885) - 790947335)), 0L, Ticker.PAINT_TIMEOUT);
        this.timer.scheduleAtFixedRate(new class_t(this, new class_r(this, (cK968.K[4] ^ 903688166) == true ? (byte) 1 : (byte) 0)), 0L, Ticker.PAINT_TIMEOUT);
    }

    public int getBorderStyle(boolean llllIIIIllllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!llllIIIIllllIll) {
            return cK968.K[4] ^ 903688166;
        }
        int i2 = ((cK968.K[11] + 249) ^ 885) - 790947334;
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
        return i2;
    }

    public void serviceRepaints() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688170, ((cK968.K[4] + 520) ^ 94) - 903645516).equals(Thread.currentThread().getName())) {
            this.eventDispatcher.serviceRepaints();
            return;
        }
        DeviceFactory.getDevice().getDeviceDisplay().repaint(cK968.K[14] - 586648940, cK968.K[5] - 1168746791, this.current.getWidth(), this.current.getHeight());
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public void clearAlert() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            setCurrent(Alert.nextDisplayable);
        }
    }

    public void setCurrent(Displayable llllIIIIllIlIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (llllIIIIllIlIlI != null) {
            EventDispatcher eventDispatcher = this.eventDispatcher;
            EventDispatcher llllIIIIllIllII = this.eventDispatcher;
            llllIIIIllIllII.getClass();
            eventDispatcher.put((EventDispatcher.Event) new EventDispatcher.ShowNotifyEvent(llllIIIIllIllII, new class_k(this, llllIIIIllIlIlI)));
        }
    }

    public int getBestImageWidth(int i) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public boolean vibrate(int llllIIIIlIlIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return DeviceFactory.getDevice().vibrate(llllIIIIlIlIlIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void setCurrent(Alert llllIIIIlIlllll, Displayable llllIIIIlIllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Alert.nextDisplayable = llllIIIIlIllllI;
        this.current = llllIIIIlIlllll;
        this.current.showNotify(this);
        this.current.repaint();
        if (llllIIIIlIlllll.getTimeout() != ((cK968.K[11] + 249) ^ 885) - 790947337) {
            new Thread(new class_m(this, llllIIIIlIlllll.getTimeout())).start();
        }
    }

    public static int getKeyCode(int llllIIIIlIIllII) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return DeviceFactory.getDevice().getInputMethod().getKeyCode(llllIIIIlIIllII);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static int getGameAction(int llllIIIIlIIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return DeviceFactory.getDevice().getInputMethod().getGameAction(llllIIIIlIIllll);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static String getKeyName(int llllIIIIlIIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return DeviceFactory.getDevice().getInputMethod().getKeyName(llllIIIIlIIlIIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static EventDispatcher access$100(Display llllIIIIIIllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llllIIIIIIllIlI.eventDispatcher;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getColor(int llllIIIIlllllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        switch (llllIIIIlllllll) {
            case 0:
            case 3:
            case 5:
                return ((cK968.K[11] + 249) ^ 885) - 774170120;
            default:
                return cK968.K[4] ^ 903688166;
        }
    }

    static {
        mS_i0(fD);
        COLOR_FOREGROUND = 1;
        LIST_ELEMENT = 1;
        CHOICE_GROUP_ELEMENT = 2;
        COLOR_HIGHLIGHTED_BORDER = 5;
        COLOR_BORDER = 4;
        COLOR_BACKGROUND = 0;
        ALERT = 3;
        COLOR_HIGHLIGHTED_BACKGROUND = 2;
        COLOR_HIGHLIGHTED_FOREGROUND = 3;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -8672;
        sArr[1] = -2966;
        sArr[2] = 32233;
        sArr[3] = 28766;
        sArr[4] = -27537;
        sArr[5] = -22448;
        sArr[6] = -2493;
        sArr[7] = 17020;
        sArr[8] = -6550;
        sArr[9] = -5925;
        sArr[10] = -9281;
        sArr[11] = 8852;
    }

    private static String mS(int i, int i2, int i3) {
        char[] cArr = new char[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = (cK968.K[(i + i4) & 15] ^ (i3 + (i4 * 31))) & 65535;
            int i6 = (fD[i + i4] - ((i4 & 7) * 13)) & 65535;
            cArr[i4] = (char) ((((i6 << 5) | (i6 >>> 11)) & 65535) ^ i5);
        }
        return new String(cArr);
    }
}
