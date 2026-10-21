package emu;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.microedition.lcdui.Command;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.ui.swing.SwingDeviceComponent;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.SoftButton;
import org.microemu.device.impl.ui.CommandManager;
import org.microemu.device.j2se.J2SEButton;
import org.microemu.device.j2se.J2SEDeviceButtonsHelper;
import org.microemu.device.j2se.J2SEInputMethod;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_aG.class */
public final class class_aG extends MouseAdapter {
    public final /* synthetic */ SwingDeviceComponent a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    public final void mousePressed(MouseEvent mouseEvent) {
        DisplayAccess displayAccess;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.a.requestFocus();
        SwingDeviceComponent.a(this.a, (boolean) (((cK968.K[11] + 249) ^ 885) - 790947334));
        SwingDeviceComponent.a(this.a, mouseEvent.getX());
        SwingDeviceComponent.b(this.a, mouseEvent.getY());
        class_aI.a();
        if (MIDletBridge.getCurrentMIDlet() != null) {
            Device device = DeviceFactory.getDevice();
            J2SEInputMethod j2SEInputMethod = (J2SEInputMethod) device.getInputMethod();
            boolean zIsFullScreenMode = device.getDeviceDisplay().isFullScreenMode();
            this.a.c = J2SEDeviceButtonsHelper.getSkinButton(mouseEvent);
            if (this.a.c != null) {
                if (!(this.a.c instanceof SoftButton) || zIsFullScreenMode) {
                    try {
                        j2SEInputMethod.buttonPressed(this.a.c, (cK968.K[4] ^ 903688166) == true ? (char) 1 : (char) 0);
                        int i2 = cK968.K[1];
                        if (((i2 * (i2 + 1)) & 1) != 0) {
                            throw null;
                        }
                        class_aI.a(this.a, this.a.c, j2SEInputMethod);
                    } catch (Throwable th) {
                        throw new RuntimeException(th);
                    }
                } else {
                    Command command = ((SoftButton) this.a.c).getCommand();
                    if (command != null) {
                        MIDletAccess mIDletAccess = MIDletBridge.getMIDletAccess();
                        if (mIDletAccess == null || (displayAccess = mIDletAccess.getDisplayAccess()) == null) {
                            return;
                        }
                        if (command.equals(CommandManager.CMD_MENU)) {
                            CommandManager.getInstance().commandAction(command);
                            int i3 = cK968.K[1];
                            if (((i3 * (i3 + 1)) & 1) != 0) {
                                throw null;
                            }
                        } else {
                            try {
                                displayAccess.commandAction(command, displayAccess.getCurrent());
                                int i4 = cK968.K[1];
                                if (((i4 * (i4 + 1)) & 1) != 0) {
                                    throw null;
                                }
                            } catch (Throwable th2) {
                                throw new RuntimeException(th2);
                            }
                        }
                    }
                    int i5 = cK968.K[1];
                    if (((i5 * (i5 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
                SwingDeviceComponent.a(this.a, this.a.c.getShape().getBounds());
            }
        }
    }

    public class_aG(SwingDeviceComponent llIIIlIIIllIlII) {
        this.a = llIIIlIIIllIlII;
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    public final void mouseReleased(MouseEvent mouseEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        SwingDeviceComponent.a(this.a, (boolean) (((cK968.K[11] + 249) ^ 885) - 790947335));
        class_aI.a();
        if (this.a.c == null || MIDletBridge.getCurrentMIDlet() == null) {
            return;
        }
        J2SEInputMethod j2SEInputMethod = (J2SEInputMethod) DeviceFactory.getDevice().getInputMethod();
        J2SEButton skinButton = J2SEDeviceButtonsHelper.getSkinButton(mouseEvent);
        if (skinButton != null) {
            j2SEInputMethod.buttonReleased(skinButton, (cK968.K[4] ^ 903688166) == true ? (char) 1 : (char) 0);
        }
        this.a.c = null;
        if (skinButton == null) {
            this.a.repaint();
            return;
        }
        SwingDeviceComponent.a(this.a, skinButton.getShape().getBounds());
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }
}
