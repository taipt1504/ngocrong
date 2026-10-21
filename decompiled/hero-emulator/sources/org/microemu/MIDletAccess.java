package org.microemu;

import emu.cK968;
import javax.microedition.midlet.MIDlet;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/MIDletAccess.class */
public abstract class MIDletAccess {
    public /* synthetic */ MIDlet midlet;
    public /* synthetic */ DisplayAccess a;

    public DisplayAccess getDisplayAccess() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public abstract void destroyApp(boolean z);

    public MIDletAccess(MIDlet llllIIllIllIlI) {
        this.midlet = llllIIllIllIlI;
    }

    public abstract void startApp();

    public void setDisplayAccess(DisplayAccess llllIIllIlIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a = llllIIllIlIIIl;
        }
    }

    public abstract void pauseApp();
}
