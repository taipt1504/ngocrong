package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JCheckBoxMenuItem;
import org.microemu.app.ui.swing.SwingLogConsoleDialog;
import org.microemu.log.StdOutAppender;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_aQ.class */
public final class class_aQ implements ActionListener {
    public final /* synthetic */ JCheckBoxMenuItem a;

    public class_aQ(SwingLogConsoleDialog llIIlIllIIIIll, JCheckBoxMenuItem llIIlIllIIIIlI) {
        this.a = llIIlIllIIIIlI;
    }

    public final void actionPerformed(ActionEvent actionEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            StdOutAppender.enabled = this.a.getState();
        }
    }
}
