package emu;

import java.io.FileNotFoundException;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/bu.class */
public final class bu implements PrivilegedExceptionAction {
    public final /* synthetic */ FileSystemFileConnection b;
    public final /* synthetic */ boolean a;

    public static FileSystemFileConnection a(bu llIIIllllIIIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return llIIIllllIIIllI.b;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public bu(FileSystemFileConnection llIIIllllIIllll, boolean llIIIllllIIlllI) {
        this.b = llIIIllllIIllll;
        this.a = llIIIllllIIlllI;
    }

    @Override // java.security.PrivilegedExceptionAction
    public final Object run() throws FileNotFoundException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new bv(this, FileSystemFileConnection.d(this.b), this.a);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
