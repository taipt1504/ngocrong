package emu;

import org.microemu.app.ui.swing.SwingLogConsoleDialog;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_aT.class */
public final class class_aT implements Runnable {
    public final /* synthetic */ SwingLogConsoleDialog a;

    public String a() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        synchronized (SwingLogConsoleDialog.a(this.a)) {
            if (SwingLogConsoleDialog.a(this.a).isEmpty()) {
                return null;
            }
            String llllllIlllllIII = (String) SwingLogConsoleDialog.a(this.a).firstElement();
            SwingLogConsoleDialog.a(this.a).removeElementAt(((cK968.K[11] + 249) ^ 885) - 790947335);
            return llllllIlllllIII;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        do {
            String llllllIlllIlIIl = a();
            if (llllllIlllIlIIl == null) {
                return;
            }
            SwingLogConsoleDialog.b(this.a).append(llllllIlllIlIIl);
            i = cK968.K[1];
        } while (((i * (i + 1)) & 1) == 0);
        throw null;
    }

    public class_aT(SwingLogConsoleDialog lllllllIIIIIIIl) {
        this.a = lllllllIIIIIIIl;
    }

    public class_aT(SwingLogConsoleDialog llllllIllIlllll, byte llllllIllIllllI) {
        this(llllllIllIlllll);
    }
}
