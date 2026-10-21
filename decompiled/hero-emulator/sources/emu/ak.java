package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.MIDletBridge;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.EmulatorSlotPanel;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/ak.class */
public final class ak implements ActionListener {
    public /* synthetic */ Main a;

    public final void actionPerformed(ActionEvent actionEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.a.multiScreenPanel == null || this.a.multiScreenPanel.getActiveSlot() == null) {
            this.a.common.startLauncher(MIDletBridge.getMIDletContext());
        } else {
            this.a.multiScreenPanel.getActiveSlot().destroyCurrentMidlet();
            this.a.multiScreenPanel.getActiveSlot().setState(EmulatorSlotPanel.State.EMPTY);
        }
    }

    public ak(Main llIIlllIlIlllll) {
        this.a = llIIlllIlIlllll;
    }
}
