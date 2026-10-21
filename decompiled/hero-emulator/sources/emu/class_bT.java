package emu;

import java.util.TimerTask;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.device.j2se.J2SEInputMethod;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_bT.class */
public final class class_bT extends TimerTask {
    public final /* synthetic */ J2SEInputMethod b;
    public /* synthetic */ int a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        MIDletAccess mIDletAccess;
        DisplayAccess displayAccess;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.a == ((cK968.K[11] + 249) ^ 885) - (-1356536313) || (mIDletAccess = MIDletBridge.getMIDletAccess()) == null || (displayAccess = mIDletAccess.getDisplayAccess()) == null) {
            return;
        }
        displayAccess.keyReleased(this.a);
        J2SEInputMethod.a(this.b, cK968.K[4] ^ 903688166);
        this.a = ((cK968.K[4] + 520) ^ 94) - (-1243795024);
    }

    public class_bT(J2SEInputMethod llIIlIlIllIIIII, int llIIlIlIlIlllll) {
        this.b = llIIlIlIllIIIII;
        this.a = llIIlIlIlIlllll;
    }
}
