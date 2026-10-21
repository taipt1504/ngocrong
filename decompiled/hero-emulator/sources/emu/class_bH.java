package emu;

import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_bH.class */
public final class class_bH implements PrivilegedExceptionAction {
    public final /* synthetic */ FileSystemFileConnection a;

    public class_bH(FileSystemFileConnection lIIlllIlllIllI) {
        this.a = lIIlllIlllIllI;
    }

    @Override // java.security.PrivilegedExceptionAction
    public final Object run() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new Long(FileSystemFileConnection.d(this.a).length());
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
