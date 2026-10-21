package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.Enumeration;
import org.microemu.app.Config;
import org.microemu.app.ui.swing.SwingSelectDevicePanel;
import org.microemu.app.util.DeviceEntry;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_aV.class */
public final class class_aV implements ActionListener {
    public final /* synthetic */ SwingSelectDevicePanel a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14, types: [boolean, int] */
    public final void actionPerformed(ActionEvent actionEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        DeviceEntry llIlIllIIlIIIlI = (DeviceEntry) SwingSelectDevicePanel.c(this.a).getSelectedValue();
        int i2 = ((cK968.K[11] + 249) ^ 885) - 790947334;
        Enumeration llIlIllIIlIIIII = SwingSelectDevicePanel.b(this.a).elements();
        while (llIlIllIIlIIIII.hasMoreElements()) {
            DeviceEntry deviceEntry = (DeviceEntry) llIlIllIIlIIIII.nextElement();
            if (deviceEntry != llIlIllIIlIIIlI && deviceEntry.getFileName() != null && deviceEntry.getFileName().equals(llIlIllIIlIIIlI.getFileName())) {
                i2 = cK968.K[4] ^ 903688166;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) == 0) {
                    break;
                } else {
                    throw null;
                }
            }
        }
        if (i2 != 0) {
            new File(Config.getConfigPath(), llIlIllIIlIIIlI.getFileName()).delete();
        }
        if (llIlIllIIlIIIlI.isDefaultDevice()) {
            Enumeration llIlIllIIlIIIII2 = SwingSelectDevicePanel.b(this.a).elements();
            while (llIlIllIIlIIIII2.hasMoreElements()) {
                DeviceEntry deviceEntry2 = (DeviceEntry) llIlIllIIlIIIII2.nextElement();
                if (!deviceEntry2.canRemove()) {
                    deviceEntry2.setDefaultDevice(((cK968.K[4] + 520) ^ 94) - 903688623);
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) == 0) {
                        break;
                    } else {
                        throw null;
                    }
                }
            }
        }
        SwingSelectDevicePanel.b(this.a).removeElement(llIlIllIIlIIIlI);
        Config.removeDeviceEntry(llIlIllIIlIIIlI);
    }

    public class_aV(SwingSelectDevicePanel llIlIllIIlIlllI) {
        this.a = llIlIllIIlIlllI;
    }
}
