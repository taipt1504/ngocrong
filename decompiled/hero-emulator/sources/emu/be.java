package emu;

import java.io.File;
import java.security.PrivilegedExceptionAction;
import javax.microedition.rms.RecordStoreException;
import org.microemu.app.util.FileRecordStoreManager;
import org.microemu.util.RecordStoreImpl;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/be.class */
public final class be implements PrivilegedExceptionAction {
    public final /* synthetic */ RecordStoreImpl b;
    public final /* synthetic */ File a;
    public final /* synthetic */ FileRecordStoreManager c;

    @Override // java.security.PrivilegedExceptionAction
    public final Object run() throws RecordStoreException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        FileRecordStoreManager.a(this.c, this.a, this.b);
        return null;
    }

    public be(FileRecordStoreManager llIlIlllIlIIIlI, File llIlIlllIlIIIIl, RecordStoreImpl llIlIlllIlIIIII) {
        this.c = llIlIlllIlIIIlI;
        this.a = llIlIlllIlIIIIl;
        this.b = llIlIlllIlIIIII;
    }
}
