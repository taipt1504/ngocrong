package emu;

import java.awt.Dimension;
import java.awt.FontMetrics;
import org.microemu.app.Main;
import org.microemu.app.ui.StatusBarListener;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/aa.class */
public final class aa implements StatusBarListener {
    public /* synthetic */ Main a;

    @Override // org.microemu.app.ui.StatusBarListener
    public final void statusBarChanged(String lIlllIlllIIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        FontMetrics lIlllIlllIIIIII = Main.s(this.a).getFontMetrics(Main.s(this.a).getFont());
        Main.s(this.a).setPreferredSize(new Dimension(lIlllIlllIIIIII.stringWidth(lIlllIlllIIIIIl), lIlllIlllIIIIII.getHeight()));
        Main.s(this.a).setText(lIlllIlllIIIIIl);
    }

    public aa(Main lIlllIlllIIlIII) {
        this.a = lIlllIlllIIlIII;
    }
}
