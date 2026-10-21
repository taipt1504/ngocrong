package emu;

import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.device.impl.Rectangle;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_adD.class */
public final class class_adD extends ar {
    public /* synthetic */ ac b;

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.a == this.b.b) {
            Config.setDeviceEntryDisplaySize(Main.q(this.b.c), new Rectangle(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688166, Main.a(this.b.c).getWidth(), Main.a(this.b.c).getHeight()));
            Main.x(this.b.c).statusBarChanged("");
            this.b.a.cancel();
            this.b.a = null;
        }
    }

    public class_adD(ac lIIIlllIIlIIIIl, int lIIIlllIIlIIIII) {
        super(lIIIlllIIlIIIIl.c, lIIIlllIIlIIIII);
        this.b = lIIIlllIIlIIIIl;
    }
}
