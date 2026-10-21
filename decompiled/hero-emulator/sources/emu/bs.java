package emu;

import java.io.FileNotFoundException;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/bs.class */
public final class bs implements PrivilegedExceptionAction {
    public final /* synthetic */ FileSystemFileConnection a;

    public static FileSystemFileConnection a(bs llIlIllIlIIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llIlIllIlIIlllI.a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public bs(FileSystemFileConnection llIlIllIlIlIlIl) {
        this.a = llIlIllIlIlIlIl;
    }

    @Override // java.security.PrivilegedExceptionAction
    public final Object run() throws FileNotFoundException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new bt(this, FileSystemFileConnection.d(this.a));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
