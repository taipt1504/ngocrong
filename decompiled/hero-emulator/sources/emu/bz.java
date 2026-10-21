package emu;

import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/bz.class */
public final class bz implements PrivilegedExceptionAction {
    public final /* synthetic */ FileSystemFileConnection a;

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
        FileSystemFileConnection.d(this.a).setReadOnly();
        return null;
    }

    public bz(FileSystemFileConnection lIlIllIlIIIlIll) {
        this.a = lIlIllIlIIIlIll;
    }
}
