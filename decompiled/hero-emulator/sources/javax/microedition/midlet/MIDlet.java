package javax.microedition.midlet;

import emu.MIDletAccessor;
import emu.cK968;
import org.microemu.MIDletBridge;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/midlet/MIDlet.class */
public abstract class MIDlet {
    public /* synthetic */ boolean destroyed;

    public abstract void startApp();

    public abstract void pauseApp();

    public abstract void destroyApp(boolean z);

    public MIDlet() {
        MIDletBridge.registerMIDletAccess(new MIDletAccessor(this));
    }

    public final boolean platformRequest(String lllIllllIlIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return MIDletBridge.platformRequest(lllIllllIlIlIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    public final void notifyDestroyed() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.destroyed = ((cK968.K[11] + 249) ^ 885) - 790947334;
            MIDletBridge.notifyDestroyed(this);
        }
    }

    public final void notifyPaused() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public static boolean access$000(MIDlet lllIllllIIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return lllIllllIIlIll.destroyed;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static boolean access$002(MIDlet lllIllllIlIIII, boolean lllIllllIIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        lllIllllIlIIII.destroyed = lllIllllIIllll;
        return lllIllllIIllll;
    }

    public final void resumeRequest() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public final String getAppProperty(String lllIllllIlllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return MIDletBridge.getAppProperty(lllIllllIlllIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public final int checkPermission(String lllIlllllIIIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return MIDletBridge.checkPermission(lllIlllllIIIIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
