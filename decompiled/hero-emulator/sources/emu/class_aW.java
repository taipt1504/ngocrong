package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Enumeration;
import org.microemu.app.Config;
import org.microemu.app.ui.swing.SwingSelectDevicePanel;
import org.microemu.app.util.DeviceEntry;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_aW.class */
public final class class_aW implements ActionListener {
    public final /* synthetic */ SwingSelectDevicePanel a;

    public class_aW(SwingSelectDevicePanel llIIllIllllllIl) {
        this.a = llIIllIllllllIl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    public final void actionPerformed(ActionEvent actionEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        DeviceEntry llIIllIllllIIlI = (DeviceEntry) SwingSelectDevicePanel.c(this.a).getSelectedValue();
        Enumeration enumerationElements = SwingSelectDevicePanel.b(this.a).elements();
        while (enumerationElements.hasMoreElements()) {
            DeviceEntry deviceEntry = (DeviceEntry) enumerationElements.nextElement();
            if (deviceEntry == llIIllIllllIIlI) {
                deviceEntry.setDefaultDevice(((cK968.K[11] + 249) ^ 885) - 790947334);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                deviceEntry.setDefaultDevice(cK968.K[4] ^ 903688166);
            }
            Config.changeDeviceEntry(deviceEntry);
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        }
        SwingSelectDevicePanel.c(this.a).repaint();
        SwingSelectDevicePanel.d(this.a).setEnabled((boolean) (((cK968.K[4] + 520) ^ 94) - 903688624));
    }
}
