package emu;

import java.io.IOException;
import java.net.URL;
import java.security.PrivilegedExceptionAction;
import org.microemu.app.classloader.MIDletClassLoader;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/av.class */
public final class av implements PrivilegedExceptionAction {
    public final /* synthetic */ URL a;

    @Override // java.security.PrivilegedExceptionAction
    public final Object run() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a.openStream();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public av(MIDletClassLoader lIIIIIIIlIllIII, URL lIIIIIIIlIlIlll) {
        this.a = lIIIIIIIlIlIlll;
    }
}
