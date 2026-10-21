package org.microemu.device.impl.ui;

import emu.cK968;
import java.util.Vector;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.ui.CommandUI;
import org.microemu.device.ui.DisplayableUI;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/impl/ui/DisplayableImplUI.class */
public class DisplayableImplUI implements DisplayableUI {
    public /* synthetic */ Vector a = new Vector();
    public /* synthetic */ Displayable displayable;

    public DisplayableImplUI(Displayable lllIIlIIllllIIl) {
        this.displayable = lllIIlIIllllIIl;
    }

    @Override // org.microemu.device.ui.DisplayableUI
    public void addCommandUI(CommandUI lllIIlIIllIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lllIIlIIlllIIlI = ((cK968.K[11] + 249) ^ 885) - 790947335;
        while (lllIIlIIlllIIlI < this.a.size()) {
            if (lllIIlIIllIllll == ((CommandUI) this.a.elementAt(lllIIlIIlllIIlI))) {
                return;
            }
            lllIIlIIlllIIlI++;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        }
        int i3 = cK968.K[4] ^ 903688166;
        int lllIIlIIlllIIIl = ((cK968.K[4] + 520) ^ 94) - 903688624;
        while (lllIIlIIlllIIIl < this.a.size()) {
            if (lllIIlIIllIllll.getCommand().getPriority() < ((CommandUI) this.a.elementAt(lllIIlIIlllIIIl)).getCommand().getPriority()) {
                this.a.insertElementAt(lllIIlIIllIllll, lllIIlIIlllIIIl);
                i3 = cK968.K[14] - 586648939;
                int i4 = cK968.K[1];
                if (((i4 * (i4 + 1)) & 1) == 0) {
                    break;
                } else {
                    throw null;
                }
            }
            lllIIlIIlllIIIl++;
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        }
        if (i3 == 0) {
            this.a.addElement(lllIIlIIllIllll);
        }
        if (this.displayable.isShown()) {
            a();
        }
    }

    @Override // org.microemu.device.ui.DisplayableUI
    public Vector getCommandsUI() {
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

    @Override // org.microemu.device.ui.DisplayableUI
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

    @Override // org.microemu.device.ui.DisplayableUI
    public void removeCommandUI(CommandUI lllIIlIIllIIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.a.removeElement(lllIIlIIllIIllI);
        if (this.displayable.isShown()) {
            a();
        }
    }

    @Override // org.microemu.device.ui.DisplayableUI
    public void showNotify() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            a();
        }
    }

    public void a() {
        DisplayAccess displayAccess;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Device lllIIlIIlIlIIll = DeviceFactory.getDevice();
        try {
            if (this.displayable != null && this.displayable.getDevice() != null) {
                DeviceFactory.setThreadDevice(this.displayable.getDevice());
            }
            CommandManager.getInstance().updateCommands(getCommandsUI());
            DeviceFactory.setThreadDevice(lllIIlIIlIlIIll);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            MIDletAccess mIDletAccess = MIDletBridge.getMIDletAccess();
            if (mIDletAccess == null || (displayAccess = mIDletAccess.getDisplayAccess()) == null) {
                return;
            }
            displayAccess.repaint();
        } catch (Throwable th) {
            DeviceFactory.setThreadDevice(lllIIlIIlIlIIll);
            throw th;
        }
    }

    @Override // org.microemu.device.ui.DisplayableUI
    public void invalidate() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    @Override // org.microemu.device.ui.DisplayableUI
    public void setCommandListener(CommandListener commandListener) {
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
