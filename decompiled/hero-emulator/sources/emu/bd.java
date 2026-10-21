package emu;

import java.io.File;
import java.io.FileNotFoundException;
import java.security.PrivilegedExceptionAction;
import org.microemu.app.util.FileRecordStoreManager;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/bd.class */
public final class bd implements PrivilegedExceptionAction {
    public final /* synthetic */ FileRecordStoreManager b;
    public final /* synthetic */ File a;

    @Override // java.security.PrivilegedExceptionAction
    public final Object run() throws FileNotFoundException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return FileRecordStoreManager.a(this.b, this.a);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public bd(FileRecordStoreManager llIIllIllIIlIll, File llIIllIllIIlIlI) {
        this.b = llIIllIllIIlIll;
        this.a = llIIllIllIIlIlI;
    }
}
