package emu;

import java.io.IOException;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemConnectorImpl;
import org.microemu.cldc.file.FileSystemFileConnection;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/bn.class */
public final class bn implements PrivilegedExceptionAction {
    public final /* synthetic */ FileSystemConnectorImpl b;
    public final /* synthetic */ String a;

    public bn(FileSystemConnectorImpl lIIlllIllIllII, String lIIlllIllIlIll) {
        this.b = lIIlllIllIllII;
        this.a = lIIlllIllIlIll;
    }

    @Override // java.security.PrivilegedExceptionAction
    public final Object run() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new FileSystemFileConnection(FileSystemConnectorImpl.a(this.b), this.a.substring(((cK968.K[11] + 249) ^ 885) - 790947328), this.b);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
