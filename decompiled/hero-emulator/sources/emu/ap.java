package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.Main;
import org.microemu.cldc.http.Connection;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/ap.class */
public final class ap implements ActionListener {
    public /* synthetic */ Main a;

    public ap(Main lllllIIIIIIllll) {
        this.a = lllllIIIIIIllll;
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
            Connection.setAllowNetworkConnection(Main.j(this.a).getState());
        }
    }
}
