package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.Main;
import org.microemu.app.capture.AnimatedGifEncoder;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/ao.class */
public final class ao implements ActionListener {
    public /* synthetic */ Main a;

    public ao(Main lIIIllIIlIlIIll) {
        this.a = lIIIllIIlIlIIll;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    public final void actionPerformed(ActionEvent actionEvent) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Main.i(this.a).setEnabled((boolean) (((cK968.K[11] + 249) ^ 885) - 790947335));
        synchronized (this.a) {
            Main.g(this.a).finish();
            Main.a(this.a, (AnimatedGifEncoder) null);
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        Main.h(this.a).setEnabled(cK968.K[4] ^ 903688167);
    }
}
