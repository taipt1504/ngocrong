package emu;

import org.microemu.app.Main;
import org.microemu.app.ui.ResponseInterfaceListener;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/ab.class */
public final class ab implements ResponseInterfaceListener {
    public /* synthetic */ Main a;

    public ab(Main lIlllIllIlllIIl) {
        this.a = lIlllIllIlllIIl;
    }

    /* JADX WARN: Type inference failed for: r1v11, types: [boolean, int] */
    @Override // org.microemu.app.ui.ResponseInterfaceListener
    public final void stateChanged(boolean lIlllIllIllIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Main.t(this.a).setEnabled(lIlllIllIllIIIl);
        Main.u(this.a).setEnabled(lIlllIllIllIIIl);
        Main.v(this.a).setEnabled(lIlllIllIllIIIl);
        if (this.a.common.jad.getJarURL() != null) {
            Main.w(this.a).setEnabled(lIlllIllIllIIIl);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } else {
            Main.w(this.a).setEnabled((boolean) (((cK968.K[11] + 249) ^ 885) - 790947335));
        }
        if (!lIlllIllIllIIIl) {
            this.a.setTitle(Main.TITLE);
            return;
        }
        this.a.updateActiveTitle();
        int i3 = cK968.K[1];
        if (((i3 * (i3 + 1)) & 1) != 0) {
            throw null;
        }
    }
}
