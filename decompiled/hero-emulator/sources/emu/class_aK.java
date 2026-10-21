package emu;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import org.microemu.app.ui.swing.SwingDialogPanel;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_aK.class */
public final class class_aK extends WindowAdapter {
    public final /* synthetic */ SwingDialogPanel a;

    public class_aK(SwingDialogPanel llllIIlllIIlII) {
        this.a = llllIIlllIIlII;
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    public final void windowClosing(WindowEvent windowEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.a.a = ((cK968.K[11] + 249) ^ 885) - 790947335;
        this.a.hideNotify();
    }
}
