package emu;

import java.io.File;
import java.security.PrivilegedExceptionAction;
import org.microemu.app.util.FileRecordStoreManager;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/bb.class */
public final class bb implements PrivilegedExceptionAction {
    public final /* synthetic */ File a;
    public final /* synthetic */ FileRecordStoreManager c;
    public final /* synthetic */ String b;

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
        this.a.delete();
        this.c.fireRecordStoreListener(((cK968.K[11] + 249) ^ 885) - 790947325, this.b);
        return null;
    }

    public bb(FileRecordStoreManager llllIIIlllIIlIl, File llllIIIlllIIlII, String llllIIIlllIIIll) {
        this.c = llllIIIlllIIlIl;
        this.a = llllIIIlllIIlII;
        this.b = llllIIIlllIIIll;
    }
}
