package emu;

import java.security.PrivilegedExceptionAction;
import org.microemu.app.classloader.MIDletClassLoader;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/ax.class */
public final class ax implements PrivilegedExceptionAction {
    public final /* synthetic */ MIDletClassLoader b;
    public final /* synthetic */ String a;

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

    public ax(MIDletClassLoader llIIlllIIlllllI, String llIIlllIIllllIl) {
        this.b = llIIlllIIlllllI;
        this.a = llIIlllIIllllIl;
    }
}
