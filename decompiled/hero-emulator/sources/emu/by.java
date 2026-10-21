package emu;

import java.io.IOException;
import java.lang.reflect.Method;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/by.class */
public final class by implements PrivilegedExceptionAction {
    public final /* synthetic */ Method a;
    public final /* synthetic */ FileSystemFileConnection b;

    public by(FileSystemFileConnection lIlIIIlllIllllI, Method lIlIIIlllIlllIl) {
        this.b = lIlIIIlllIllllI;
        this.a = lIlIIIlllIlllIl;
    }

    @Override // java.security.PrivilegedExceptionAction
    public final Object run() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return this.a.invoke(FileSystemFileConnection.d(this.b), new Object[((cK968.K[11] + 249) ^ 885) - 790947335]);
        } catch (Exception lIlIIIlllIlIlll) {
            throw new IOException(lIlIIIlllIlIlll.getCause().getMessage());
        }
    }
}
