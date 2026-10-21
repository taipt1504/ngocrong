package org.microemu;

import emu.cK968;
import javax.microedition.midlet.MIDlet;
import org.microemu.app.launcher.Launcher;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/MIDletContext.class */
public class MIDletContext {
    public /* synthetic */ MicroEmulator microEmulator;
    public /* synthetic */ MIDletAccess a;

    public boolean isLauncher() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return getMIDlet() instanceof Launcher;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public MIDlet getMIDlet() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.a != null) {
            return this.a.midlet;
        }
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return null;
    }

    public void setMicroEmulator(MicroEmulator llIlIllIlIIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.microEmulator = llIlIllIlIIIIll;
        }
    }

    public void setMIDletAccess(MIDletAccess llIlIllIIlllIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a = llIlIllIIlllIlI;
        }
    }

    public MicroEmulator getMicroEmulator() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.microEmulator;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public MIDletAccess getMIDletAccess() {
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
}
