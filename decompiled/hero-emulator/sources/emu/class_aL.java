package emu;

import java.awt.Point;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Screen;
import javax.swing.SwingUtilities;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.ui.swing.SwingDisplayComponent;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.ButtonName;
import org.microemu.device.impl.Rectangle;
import org.microemu.device.impl.SoftButton;
import org.microemu.device.impl.ui.CommandManager;
import org.microemu.device.j2se.J2SEInputMethod;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_aL.class */
public final class class_aL extends MouseAdapter {
    public final /* synthetic */ SwingDisplayComponent a;
    private static short[] fD = new short[6];

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21, types: [boolean, int] */
    public final void mouseReleased(MouseEvent llIIllIIIlIlll) {
        Device device;
        MIDletAccess mIDletAccess;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Point llIIllIIIlIllI = this.a.translateToGameCoords(llIIllIIIlIlll.getX(), llIIllIIIlIlll.getY());
        int llIIllIIIlIlIl = llIIllIIIlIllI.x;
        int i2 = llIIllIIIlIllI.y;
        if (this.a.getSlotDevice() != null) {
            device = this.a.getSlotDevice();
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            device = DeviceFactory.getDevice();
        }
        Device llIIllIIIlIIll = device;
        DisplayAccess llIIllIIIlIIlI = this.a.getSlotDisplayAccess();
        if (llIIllIIIlIIlI == null && (mIDletAccess = MIDletBridge.getMIDletAccess()) != null) {
            llIIllIIIlIIlI = mIDletAccess.getDisplayAccess();
        }
        if (llIIllIIIlIIll != null) {
            DeviceFactory.setThreadDevice(llIIllIIIlIIll);
            J2SEInputMethod llIIllIIIllIlI = (J2SEInputMethod) llIIllIIIlIIll.getInputMethod();
            boolean llIIllIIIllIIl = llIIllIIIlIIll.getDeviceDisplay().isFullScreenMode();
            if (llIIllIIIlIIll.hasPointerEvents()) {
                if (llIIllIIIllIIl) {
                    Point pointA = SwingDisplayComponent.a(llIIllIIIlIIll.getDeviceDisplay(), llIIllIIIlIllI);
                    if (llIIllIIIlIIlI == null) {
                        if (llIIllIIIllIlI != null) {
                            llIIllIIIllIlI.pointerReleased(pointA.x, pointA.y);
                            return;
                        }
                        return;
                    } else {
                        llIIllIIIlIIlI.pointerReleased(pointA.x, pointA.y);
                        int i4 = cK968.K[1];
                        if (((i4 * (i4 + 1)) & 1) != 0) {
                            throw null;
                        }
                        return;
                    }
                }
                if (SwingDisplayComponent.b(this.a) != null && SwingDisplayComponent.b(this.a).isPressed()) {
                    SwingDisplayComponent.b(this.a).setPressed(((cK968.K[11] + 249) ^ 885) - 790947335);
                    Rectangle llIIllIIIlllII = SwingDisplayComponent.b(this.a).getPaintable();
                    if (llIIllIIIlllII != null) {
                        this.a.repaintRequest(llIIllIIIlllII.x, llIIllIIIlllII.y, llIIllIIIlllII.width, llIIllIIIlllII.height);
                        if (llIIllIIIlllII.contains(llIIllIIIlIlIl, i2) && llIIllIIIlIIlI != null) {
                            Displayable llIIllIIIllllI = llIIllIIIlIIlI.getCurrent();
                            Command llIIllIIIlllIl = SwingDisplayComponent.b(this.a).getCommand();
                            if (llIIllIIIlllIl != null) {
                                if (llIIllIIIlllIl.equals(CommandManager.CMD_MENU)) {
                                    CommandManager.getInstance().commandAction(llIIllIIIlllIl);
                                    int i5 = cK968.K[1];
                                    if (((i5 * (i5 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                } else {
                                    try {
                                        llIIllIIIlIIlI.commandAction(llIIllIIIlllIl, llIIllIIIllllI);
                                        int i6 = cK968.K[1];
                                        if (((i6 * (i6 + 1)) & 1) != 0) {
                                            throw null;
                                        }
                                    } catch (Throwable llIIllIIIlllll) {
                                        throw new RuntimeException(llIIllIIIlllll);
                                    }
                                }
                            } else if (llIIllIIIllllI != null && (llIIllIIIllllI instanceof Screen)) {
                                if (SwingDisplayComponent.b(this.a).getName().equals(mS(cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688622, cK968.K[14] - 586605766))) {
                                    llIIllIIIlIIlI.keyPressed(SwingDisplayComponent.a(this.a, ButtonName.UP).getKeyCode());
                                    int i7 = cK968.K[1];
                                    if (((i7 * (i7 + 1)) & 1) != 0) {
                                        throw null;
                                    }
                                } else if (SwingDisplayComponent.b(this.a).getName().equals(mS(cK968.K[5] - 1168746789, cK968.K[4] - 903688162, cK968.K[7] ^ 249644395))) {
                                    llIIllIIIlIIlI.keyPressed(SwingDisplayComponent.a(this.a, ButtonName.DOWN).getKeyCode());
                                }
                            }
                        }
                    }
                }
                SwingDisplayComponent.a(this.a, (SoftButton) null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v26, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v6, types: [char, int] */
    public final void mousePressed(MouseEvent llIIllIIllllll) {
        Device device;
        Rectangle paintable;
        MIDletAccess mIDletAccess;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (SwingDisplayComponent.a(this.a) != null) {
            SwingDisplayComponent.a(this.a).requestFocus();
        }
        Point pointTranslateToGameCoords = this.a.translateToGameCoords(llIIllIIllllll.getX(), llIIllIIllllll.getY());
        int llIIllIIllllIl = pointTranslateToGameCoords.x;
        int llIIllIIllllII = pointTranslateToGameCoords.y;
        SwingDisplayComponent.a(this.a, pointTranslateToGameCoords);
        if (this.a.getSlotDevice() != null) {
            device = this.a.getSlotDevice();
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            device = DeviceFactory.getDevice();
        }
        Device llIIllIIlllIll = device;
        DisplayAccess llIIllIIlllIlI = this.a.getSlotDisplayAccess();
        if (llIIllIIlllIlI == null && (mIDletAccess = MIDletBridge.getMIDletAccess()) != null) {
            llIIllIIlllIlI = mIDletAccess.getDisplayAccess();
        }
        if (llIIllIIlllIll != null) {
            DeviceFactory.setThreadDevice(llIIllIIlllIll);
            if (SwingUtilities.isMiddleMouseButton(llIIllIIllllll)) {
                if (SwingDisplayComponent.a(this.a) != null) {
                    KeyEvent llIIllIlIIIlll = new KeyEvent(SwingDisplayComponent.a(this.a), ((cK968.K[11] + 249) ^ 885) - 790947335, System.currentTimeMillis(), cK968.K[4] ^ 903688166, ((cK968.K[4] + 520) ^ 94) - 903688614, (char) (cK968.K[14] - 586583405));
                    SwingDisplayComponent.a(this.a).keyPressed(llIIllIlIIIlll);
                    SwingDisplayComponent.a(this.a).keyReleased(llIIllIlIIIlll);
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                    return;
                }
                return;
            }
            J2SEInputMethod j2SEInputMethod = (J2SEInputMethod) llIIllIIlllIll.getInputMethod();
            boolean zIsFullScreenMode = llIIllIIlllIll.getDeviceDisplay().isFullScreenMode();
            if (llIIllIIlllIll.hasPointerEvents()) {
                if (!zIsFullScreenMode) {
                    for (SoftButton softButton : llIIllIIlllIll.getSoftButtons()) {
                        if (softButton.isVisible() && (paintable = softButton.getPaintable()) != null && paintable.contains(llIIllIIllllIl, llIIllIIllllII)) {
                            SwingDisplayComponent.a(this.a, softButton);
                            softButton.setPressed(cK968.K[5] - 1168746790);
                            this.a.repaintRequest(paintable.x, paintable.y, paintable.width, paintable.height);
                            return;
                        } else {
                            int i4 = cK968.K[1];
                            if (((i4 * (i4 + 1)) & 1) != 0) {
                                throw null;
                            }
                        }
                    }
                }
                Point pointA = SwingDisplayComponent.a(llIIllIIlllIll.getDeviceDisplay(), pointTranslateToGameCoords);
                if (llIIllIIlllIlI == null) {
                    if (j2SEInputMethod != null) {
                        j2SEInputMethod.pointerPressed(pointA.x, pointA.y);
                    }
                } else {
                    llIIllIIlllIlI.pointerPressed(pointA.x, pointA.y);
                    int i5 = cK968.K[1];
                    if (((i5 * (i5 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
        }
    }

    public class_aL(SwingDisplayComponent llIIllIlIlIlll) {
        this.a = llIIllIlIlIlll;
    }

    static {
        mS_i0(fD);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 20006;
        sArr[1] = -2964;
        sArr[2] = -10806;
        sArr[3] = -10179;
        sArr[4] = 11352;
        sArr[5] = -12240;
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
