package emu;

import java.awt.Point;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.Common;
import org.microemu.app.ui.swing.SwingDisplayComponent;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.InputMethodImpl;
import org.microemu.device.impl.Rectangle;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_aM.class */
public final class class_aM implements MouseMotionListener {
    public final /* synthetic */ SwingDisplayComponent a;
    private static short[] fD = new short[3];

    public class_aM(SwingDisplayComponent lIlIIIlIlIllII) {
        this.a = lIlIIIlIlIllII;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v25, types: [boolean, int] */
    public final void mouseDragged(MouseEvent lIlIIIlIIlIllI) {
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
        Point pointTranslateToGameCoords = this.a.translateToGameCoords(lIlIIIlIIlIllI.getX(), lIlIIIlIIlIllI.getY());
        int lIlIIIlIIlIlII = pointTranslateToGameCoords.x;
        int lIlIIIlIIlIIll = pointTranslateToGameCoords.y;
        if (this.a.getSlotDevice() != null) {
            device = this.a.getSlotDevice();
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            device = DeviceFactory.getDevice();
        }
        Device lIlIIIlIIlIIlI = device;
        DisplayAccess lIlIIIlIIlIIIl = this.a.getSlotDisplayAccess();
        if (lIlIIIlIIlIIIl == null && (mIDletAccess = MIDletBridge.getMIDletAccess()) != null) {
            lIlIIIlIIlIIIl = mIDletAccess.getDisplayAccess();
        }
        if (lIlIIIlIIlIIlI == null) {
            return;
        }
        if (SwingDisplayComponent.c(this.a)) {
            StringBuffer stringBuffer = new StringBuffer();
            int lIlIIIlIIlllII = lIlIIIlIIlIlII - SwingDisplayComponent.d(this.a).x;
            int lIlIIIlIIIIlII = lIlIIIlIIlIIll - SwingDisplayComponent.d(this.a).y;
            Point lIlIIIlIIllIlI = SwingDisplayComponent.a(lIlIIIlIIlIIlI.getDeviceDisplay(), SwingDisplayComponent.d(this.a));
            stringBuffer.append(lIlIIIlIIllIlI.x).append(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688167, ((cK968.K[4] + 520) ^ 94) - 903645469)).append(lIlIIIlIIllIlI.y).append(mS(cK968.K[14] - 586648939, cK968.K[5] - 1168746790, cK968.K[4] - 903644974)).append(lIlIIIlIIlllII).append(mS(cK968.K[7] ^ 249687423, ((cK968.K[12] ^ 401) + 864) ^ 1055414158, ((cK968.K[6] + 244) ^ 242) - 368078685)).append(lIlIIIlIIIIlII);
            Common.setStatusBar(stringBuffer.toString());
        }
        InputMethodImpl inputMethodImpl = (InputMethodImpl) lIlIIIlIIlIIlI.getInputMethod();
        boolean lIlIIIlIIIllll = lIlIIIlIIlIIlI.getDeviceDisplay().isFullScreenMode();
        if (lIlIIIlIIlIIlI.hasPointerMotionEvents()) {
            if (!lIlIIIlIIIllll && SwingDisplayComponent.b(this.a) != null && (paintable = SwingDisplayComponent.b(this.a).getPaintable()) != null) {
                if (paintable.contains(lIlIIIlIIlIlII, lIlIIIlIIlIIll)) {
                    if (!SwingDisplayComponent.b(this.a).isPressed()) {
                        SwingDisplayComponent.b(this.a).setPressed(((cK968.K[6] + 388) ^ 247) - 368122286);
                        this.a.repaintRequest(paintable.x, paintable.y, paintable.width, paintable.height);
                        int i3 = cK968.K[1];
                        if (((i3 * (i3 + 1)) & 1) != 0) {
                            throw null;
                        }
                    }
                } else if (SwingDisplayComponent.b(this.a).isPressed()) {
                    SwingDisplayComponent.b(this.a).setPressed((-1518186691) + cK968.K[9]);
                    this.a.repaintRequest(paintable.x, paintable.y, paintable.width, paintable.height);
                }
            }
            Point lIlIIIlIIllIII = SwingDisplayComponent.a(lIlIIIlIIlIIlI.getDeviceDisplay(), pointTranslateToGameCoords);
            if (lIlIIIlIIlIIIl == null) {
                if (inputMethodImpl != null) {
                    inputMethodImpl.pointerDragged(lIlIIIlIIllIII.x, lIlIIIlIIllIII.y);
                }
            } else {
                lIlIIIlIIlIIIl.pointerDragged(lIlIIIlIIllIII.x, lIlIIIlIIllIII.y);
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) != 0) {
                    throw null;
                }
            }
        }
    }

    static {
        mS_i0(fD);
    }

    public final void mouseMoved(MouseEvent lIlIIIIlllIlII) {
        Device device;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (SwingDisplayComponent.c(this.a)) {
            Point lIlIIIIllllIIl = this.a.translateToGameCoords(lIlIIIIlllIlII.getX(), lIlIIIIlllIlII.getY());
            int lIlIIIIllllIII = lIlIIIIllllIIl.x;
            int lIlIIIIlllIlll = lIlIIIIllllIIl.y;
            if (this.a.getSlotDevice() != null) {
                device = this.a.getSlotDevice();
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                device = DeviceFactory.getDevice();
            }
            Device lIlIIIIlllIllI = device;
            if (lIlIIIIlllIllI != null) {
                StringBuffer stringBuffer = new StringBuffer();
                Point lIlIIIIllllIlI = SwingDisplayComponent.a(lIlIIIIlllIllI.getDeviceDisplay(), new Point(lIlIIIIllllIII, lIlIIIIlllIlll));
                stringBuffer.append(lIlIIIIllllIlI.x).append(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688167, ((cK968.K[4] + 520) ^ 94) - 903645469)).append(lIlIIIIllllIlI.y);
                Common.setStatusBar(stringBuffer.toString());
            }
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 11813;
        sArr[1] = -25506;
        sArr[2] = 28108;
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
