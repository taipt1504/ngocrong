package emu;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.microemu.cldc.file.FileSystemFileConnection;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/bv.class */
public final class bv extends FileOutputStream {
    public final /* synthetic */ bu a;

    public bv(bu lIlllIllIlIIIlI, File lIlllIllIlIIIIl, boolean lIlllIllIlIIIII) throws FileNotFoundException {
        super(lIlllIllIlIIIIl, lIlllIllIlIIIII);
        this.a = lIlllIllIlIIIlI;
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            FileSystemFileConnection.a(bu.a(this.a), (OutputStream) null);
            super.close();
        }
    }
}
