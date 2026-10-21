package emu;

import javax.microedition.midlet.MIDlet;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/MIDletAccessor.class */
public final class MIDletAccessor extends MIDletAccess {
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    public MIDletAccessor(MIDlet lIlIlllIllIlll) {
        super(lIlIlllIllIlll);
        MIDlet.access$002(lIlIlllIllIlll, ((cK968.K[11] + 249) ^ 885) - 790947335);
    }

    @Override // org.microemu.MIDletAccess
    public final void startApp() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            MIDletBridge.setCurrentMIDlet(this.midlet);
            this.midlet.startApp();
        }
    }

    @Override // org.microemu.MIDletAccess
    public final void pauseApp() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.midlet.pauseApp();
        }
    }

    @Override // org.microemu.MIDletAccess
    public final void destroyApp(boolean lIlIlllIlIlIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!MIDlet.access$000(this.midlet)) {
            this.midlet.destroyApp(lIlIlllIlIlIlI);
        }
        DisplayAccess displayAccess = getDisplayAccess();
        if (displayAccess != null) {
            displayAccess.clean();
            setDisplayAccess((DisplayAccess) null);
        }
        MIDletBridge.destroyMIDletContext(MIDletBridge.getMIDletContext(this.midlet));
    }
}
