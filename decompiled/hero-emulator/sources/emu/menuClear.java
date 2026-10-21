package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.ui.swing.SwingLogConsoleDialog;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/menuClear.class */
public final class menuClear implements ActionListener {
    public final /* synthetic */ SwingLogConsoleDialog a;

    public final void actionPerformed(ActionEvent actionEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            SwingLogConsoleDialog.b(this.a).setText("");
        }
    }

    public menuClear(SwingLogConsoleDialog lIIlllIlIlIllI) {
        this.a = lIIlllIlIlIllI;
    }
}
