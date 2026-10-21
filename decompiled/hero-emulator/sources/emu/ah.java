package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.Main;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/ah.class */
public final class ah implements ActionListener {
    public /* synthetic */ Main a;

    public final void actionPerformed(ActionEvent actionEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.a.getActiveDisplayComponent() == null) {
            Main.a(this.a).switchShowMouseCoordinates();
            return;
        }
        this.a.getActiveDisplayComponent().switchShowMouseCoordinates();
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
    }

    public ah(Main lIlllIllllIlIIl) {
        this.a = lIlllIllllIlIIl;
    }
}
