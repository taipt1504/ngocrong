package emu;

import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import org.microemu.app.ui.swing.SwingSelectDevicePanel;
import org.microemu.app.util.DeviceEntry;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_aX.class */
public final class class_aX implements ListSelectionListener {
    public final /* synthetic */ SwingSelectDevicePanel a;

    public class_aX(SwingSelectDevicePanel lIIIIIlIIlIIlll) {
        this.a = lIIIIIlIIlIIlll;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v24, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v33, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v42, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean, int] */
    public final void valueChanged(ListSelectionEvent listSelectionEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        DeviceEntry lIIIIIlIIlIIIII = (DeviceEntry) SwingSelectDevicePanel.c(this.a).getSelectedValue();
        if (lIIIIIlIIlIIIII == null) {
            SwingSelectDevicePanel.d(this.a).setEnabled((boolean) (cK968.K[4] - 903688166));
            SwingSelectDevicePanel.e(this.a).setEnabled(cK968.K[7] ^ 249687421);
            this.a.btOk.setEnabled(((cK968.K[12] ^ 401) + 864) ^ 1055414159);
            return;
        }
        if (lIIIIIlIIlIIIII.isDefaultDevice()) {
            SwingSelectDevicePanel.d(this.a).setEnabled((boolean) (((cK968.K[11] + 249) ^ 885) - 790947335));
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            SwingSelectDevicePanel.d(this.a).setEnabled(cK968.K[4] ^ 903688167);
        }
        if (lIIIIIlIIlIIIII.canRemove()) {
            SwingSelectDevicePanel.e(this.a).setEnabled((boolean) (((cK968.K[4] + 520) ^ 94) - 903688623));
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            SwingSelectDevicePanel.e(this.a).setEnabled((boolean) (cK968.K[14] - 586648940));
        }
        this.a.btOk.setEnabled((boolean) (cK968.K[5] - 1168746790));
        int i4 = cK968.K[1];
        if (((i4 * (i4 + 1)) & 1) != 0) {
            throw null;
        }
    }
}
