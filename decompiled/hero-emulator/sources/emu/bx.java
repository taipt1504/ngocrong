package emu;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.security.PrivilegedExceptionAction;
import org.microemu.cldc.file.FileSystemFileConnection;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/bx.class */
public final class bx implements PrivilegedExceptionAction {
    public final /* synthetic */ Method a;
    public final /* synthetic */ FileSystemFileConnection c;
    public final /* synthetic */ Boolean b;

    public bx(FileSystemFileConnection lllllIIIIIIIIll, Method lllllIIIIIIIIlI, Boolean lllllIIIIIIIIIl) {
        this.c = lllllIIIIIIIIll;
        this.a = lllllIIIIIIIIlI;
        this.b = lllllIIIIIIIIIl;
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
            Method method = this.a;
            File fileD = FileSystemFileConnection.d(this.c);
            Object[] objArr = new Object[((cK968.K[11] + 249) ^ 885) - 790947334];
            objArr[cK968.K[4] ^ 903688166] = this.b;
            method.invoke(fileD, objArr);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            FileSystemFileConnection.d(this.c).setReadOnly();
            return null;
        } catch (Exception llllIlllllllIlI) {
            throw new IOException(llllIlllllllIlI.getCause().getMessage());
        }
    }
}
