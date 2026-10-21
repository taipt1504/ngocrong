package emu;

import java.security.PrivilegedExceptionAction;
import org.microemu.app.util.FileRecordStoreManager;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/bc.class */
public final class bc implements PrivilegedExceptionAction {
    public final /* synthetic */ FileRecordStoreManager a;

    public bc(FileRecordStoreManager lIllIllllIIllIl) {
        this.a = lIllIllllIIllIl;
    }

    @Override // java.security.PrivilegedExceptionAction
    public final Object run() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a.getSuiteFolder().list(FileRecordStoreManager.a(this.a));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
