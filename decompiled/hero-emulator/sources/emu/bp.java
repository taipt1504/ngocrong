package emu;

import java.security.PrivilegedAction;
import org.microemu.cldc.file.FileSystemFileConnection;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/bp.class */
public final class bp implements PrivilegedAction {
    public final /* synthetic */ FileSystemFileConnection a;

    public bp(FileSystemFileConnection lIlIIIlIllIlIl) {
        this.a = lIlIIIlIllIlIl;
    }

    @Override // java.security.PrivilegedAction
    public final Object run() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new Long(FileSystemFileConnection.d(this.a).lastModified());
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
