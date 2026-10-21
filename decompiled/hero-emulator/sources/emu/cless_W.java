package emu;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JCheckBoxMenuItem;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/cless_W.class */
public final class cless_W extends WindowAdapter {
    public /* synthetic */ JCheckBoxMenuItem a;

    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    public final void windowClosing(WindowEvent windowEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a.setSelected((boolean) (((cK968.K[11] + 249) ^ 885) - 790947335));
        }
    }

    public cless_W(menuScaledDisplayListener llIIIllllIllIll, JCheckBoxMenuItem llIIIllllIllIlI) {
        this.a = llIIIllllIllIlI;
    }
}
