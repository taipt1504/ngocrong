package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.applet.Main;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/bl.class */
public final class bl implements ActionListener {
    public final /* synthetic */ Main a;

    public bl(Main lllllIIIIIIlI) {
        this.a = lllllIIIIIIlI;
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
            Main.a(this.a).requestFocus();
        }
    }
}
