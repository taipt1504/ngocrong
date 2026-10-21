package emu;

import java.security.PrivilegedAction;
import org.microemu.cldc.file.FileSystemFileConnection;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_bJ.class */
public abstract class class_bJ implements PrivilegedAction {
    @Override // java.security.PrivilegedAction
    public Object run() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new Boolean(a());
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public abstract boolean a();

    public class_bJ(FileSystemFileConnection lIIIlIllllIlII) {
    }

    public class_bJ(FileSystemFileConnection lIIIlIlllIllII, byte lIIIlIlllIlIll) {
        this(lIIIlIlllIllII);
    }
}
