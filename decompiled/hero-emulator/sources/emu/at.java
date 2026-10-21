package emu;

import java.security.PrivilegedExceptionAction;
import org.microemu.app.classloader.ExtensionsClassLoader;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/at.class */
public final class at implements PrivilegedExceptionAction {
    public final /* synthetic */ String a;
    public final /* synthetic */ ExtensionsClassLoader b;

    @Override // java.security.PrivilegedExceptionAction
    public final Object run() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.b.findResource(this.a);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public at(ExtensionsClassLoader lIIlIlIlllllII, String lIIlIlIllllIll) {
        this.b = lIIlIlIlllllII;
        this.a = lIIlIlIllllIll;
    }
}
