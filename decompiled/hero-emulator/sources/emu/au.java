package emu;

import java.net.URL;
import java.security.PrivilegedExceptionAction;
import org.microemu.app.classloader.MIDletClassLoader;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/au.class */
public final class au implements PrivilegedExceptionAction {
    public final /* synthetic */ String a;
    public final /* synthetic */ MIDletClassLoader b;

    @Override // java.security.PrivilegedExceptionAction
    public final Object run() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        URL urlFindResource = this.b.findResource(this.a);
        URL lllllllllIllIlI = urlFindResource;
        if (urlFindResource == null && MIDletClassLoader.a(this.b) && this.b.getParent() != null) {
            lllllllllIllIlI = this.b.getParent().getResource(this.a);
        }
        return lllllllllIllIlI;
    }

    public au(MIDletClassLoader lllllllllllIIII, String llllllllllIlllI) {
        this.b = lllllllllllIIII;
        this.a = llllllllllIlllI;
    }
}
