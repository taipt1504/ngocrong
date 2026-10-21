package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JCheckBoxMenuItem;
import org.microemu.app.Config;
import org.microemu.app.ui.swing.SwingLogConsoleDialog;
import org.microemu.log.Logger;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/menuRecordLocation.class */
public final class menuRecordLocation implements ActionListener {
    public final /* synthetic */ JCheckBoxMenuItem a;

    public final void actionPerformed(ActionEvent actionEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            Logger.setLocationEnabled(this.a.getState());
            Config.setLogConsoleLocationEnabled(this.a.getState());
        }
    }

    public menuRecordLocation(SwingLogConsoleDialog lIIlllIlllIIIll, JCheckBoxMenuItem lIIlllIlllIIIlI) {
        this.a = lIIlllIlllIIIlI;
    }
}
