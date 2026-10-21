package emu;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import org.microemu.cldc.file.FileSystemFileConnection;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/bt.class */
public final class bt extends FileInputStream {
    public final /* synthetic */ bs a;

    public bt(bs lIIIIIlllIlIIII, File lIIIIIlllIIllll) throws FileNotFoundException {
        super(lIIIIIlllIIllll);
        this.a = lIIIIIlllIlIIII;
    }

    @Override // java.io.FileInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            FileSystemFileConnection.a(bs.a(this.a), (InputStream) null);
            super.close();
        }
    }
}
