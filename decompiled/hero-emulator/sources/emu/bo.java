package emu;

import java.io.File;
import java.security.PrivilegedAction;
import org.microemu.cldc.file.FileSystemFileConnection;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/bo.class */
public final class bo implements PrivilegedAction {
    public final /* synthetic */ FileSystemFileConnection a;

    @Override // java.security.PrivilegedAction
    public final Object run() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        FileSystemFileConnection.a(this.a, FileSystemFileConnection.getRoot(FileSystemFileConnection.a(this.a)));
        FileSystemFileConnection.b(this.a, new File(FileSystemFileConnection.b(this.a), FileSystemFileConnection.c(this.a)));
        FileSystemFileConnection.a(this.a, FileSystemFileConnection.d(this.a).isDirectory());
        return null;
    }

    public bo(FileSystemFileConnection lIllIlIlIIllII) {
        this.a = lIllIlIlIIllII;
    }
}
