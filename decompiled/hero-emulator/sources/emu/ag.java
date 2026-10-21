package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.Common;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.JMRUMenu;
import org.microemu.app.util.MidletURLReference;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/ag.class */
public final class ag implements ActionListener {
    public /* synthetic */ Main a;

    public final void actionPerformed(ActionEvent llIIlIlIIllllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIIlIlIIllllll instanceof JMRUMenu.MRUActionEvent) {
            String llIIlIlIlIIIIIl = ((MidletURLReference) ((JMRUMenu.MRUActionEvent) llIIlIlIIllllll).getSourceMRU()).getUrl();
            if (this.a.multiScreenPanel != null) {
                this.a.multiScreenPanel.loadGameUrlToActive(llIIlIlIlIIIIIl);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                try {
                    Common.openMIDletUrlSafe(llIIlIlIlIIIIIl);
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                } catch (Throwable llIIlIlIlIIIIlI) {
                    throw new RuntimeException(llIIlIlIlIIIIlI);
                }
            }
            if (Main.c(this.a) != null) {
                Main.c(this.a).refresh();
            }
        }
    }

    public ag(Main llIIlIlIlIIlIIl) {
        this.a = llIIlIlIlIIlIIl;
    }
}
