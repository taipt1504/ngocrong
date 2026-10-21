package emu;

import java.security.PrivilegedExceptionAction;
import org.microemu.app.classloader.MIDletClassLoader;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/aw.class */
public final class aw implements PrivilegedExceptionAction {
    public final /* synthetic */ String a;
    public final /* synthetic */ MIDletClassLoader b;

    public aw(MIDletClassLoader llIlIllIIIlIllI, String llIlIllIIIlIlIl) {
        this.b = llIlIllIIIlIllI;
        this.a = llIlIllIIIlIlIl;
    }

    @Override // java.security.PrivilegedExceptionAction
    public final Object run() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.b.getResourceAsStream(MIDletClassLoader.getClassResourceName(this.a));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
