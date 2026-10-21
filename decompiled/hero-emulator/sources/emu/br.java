package emu;

import java.io.IOException;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/br.class */
public final class br implements PrivilegedExceptionAction {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ FileSystemFileConnection c;

    public br(FileSystemFileConnection lIIllIIlIIIIIIl, String lIIllIIlIIIIIII, boolean lIIllIIIlllllll) {
        this.c = lIIllIIlIIIIIIl;
        this.a = lIIllIIlIIIIIII;
        this.b = lIIllIIIlllllll;
    }

    @Override // java.security.PrivilegedExceptionAction
    public final Object run() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return FileSystemFileConnection.a(this.c, this.a, this.b);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
