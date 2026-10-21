package emu;

import java.security.PrivilegedAction;
import org.microemu.cldc.file.FileSystemFileConnection;
import org.microemu.cldc.file.FileSystemRegistryImpl;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_bK.class */
public final class class_bK implements PrivilegedAction {
    public final /* synthetic */ FileSystemRegistryImpl a;

    public class_bK(FileSystemRegistryImpl llllIllIlIlIl) {
        this.a = llllIllIlIlIl;
    }

    @Override // java.security.PrivilegedAction
    public final Object run() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return FileSystemFileConnection.a(FileSystemRegistryImpl.a(this.a), FileSystemRegistryImpl.b(this.a));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
