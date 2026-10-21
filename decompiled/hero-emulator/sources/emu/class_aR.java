package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.ui.swing.SwingLogConsoleDialog;
import org.microemu.log.Logger;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_aR.class */
public final class class_aR implements ActionListener {
    public final void actionPerformed(ActionEvent actionEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            Logger.threadDumpToConsole();
        }
    }

    public class_aR(SwingLogConsoleDialog lIllllIlIIllIl) {
    }
}
