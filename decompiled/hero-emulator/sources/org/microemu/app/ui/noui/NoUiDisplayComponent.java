package org.microemu.app.ui.noui;

import emu.cK968;
import java.awt.Graphics;
import org.microemu.DisplayAccess;
import org.microemu.DisplayComponent;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.ui.DisplayRepaintListener;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.MutableImage;
import org.microemu.device.j2se.J2SEDeviceDisplay;
import org.microemu.device.j2se.J2SEMutableImage;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/ui/noui/NoUiDisplayComponent.class */
public class NoUiDisplayComponent implements DisplayComponent {
    public /* synthetic */ DisplayRepaintListener b;
    public /* synthetic */ J2SEMutableImage a = null;

    @Override // org.microemu.DisplayComponent
    public void removeDisplayRepaintListener(DisplayRepaintListener lIlIllllIllllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.b == lIlIllllIllllII) {
            this.b = null;
        }
    }

    @Override // org.microemu.DisplayComponent
    public void repaintRequest(int lIlIllllIlIIlIl, int lIlIllllIlIIlII, int lIlIllllIlIIIll, int lIlIllllIlIIIlI) {
        DisplayAccess displayAccess;
        Device device;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        MIDletAccess lIlIllllIlIIIIl = MIDletBridge.getMIDletAccess();
        if (lIlIllllIlIIIIl == null || (displayAccess = lIlIllllIlIIIIl.getDisplayAccess()) == null || displayAccess.getCurrent() == null || (device = DeviceFactory.getDevice()) == null) {
            return;
        }
        if (this.a == null) {
            this.a = new J2SEMutableImage(device.getDeviceDisplay().getFullWidth(), device.getDeviceDisplay().getFullHeight());
        }
        Graphics graphics = this.a.getImage().getGraphics();
        J2SEDeviceDisplay j2SEDeviceDisplay = (J2SEDeviceDisplay) device.getDeviceDisplay();
        if (!j2SEDeviceDisplay.isFullScreenMode()) {
            j2SEDeviceDisplay.paintControls(graphics);
        }
        j2SEDeviceDisplay.paintDisplayable(graphics, lIlIllllIlIIlIl, lIlIllllIlIIlII, lIlIllllIlIIIll, lIlIllllIlIIIlI);
        J2SEMutableImage lIlIllllIlIlIIl = this.a;
        if (this.b != null) {
            this.b.repaintInvoked(lIlIllllIlIlIIl);
        }
    }

    @Override // org.microemu.DisplayComponent
    public void addDisplayRepaintListener(DisplayRepaintListener lIlIlllllIIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.b = lIlIlllllIIIIlI;
        }
    }

    @Override // org.microemu.DisplayComponent
    public MutableImage getDisplayImage() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
