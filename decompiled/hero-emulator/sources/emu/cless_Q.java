package emu;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import org.microemu.app.Main;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/cless_Q.class */
public final class cless_Q extends WindowAdapter {
    public /* synthetic */ menuLogConsoleListener a;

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
            Main.o(this.a.a).setState((boolean) (((cK968.K[11] + 249) ^ 885) - 790947335));
        }
    }

    public cless_Q(menuLogConsoleListener llIIIlIIlIIIlll) {
        this.a = llIIIlIIlIIIlll;
    }
}
