package org.microemu.app.util;

import emu.cK968;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/util/MIDletResourceInputStream.class */
public class MIDletResourceInputStream extends InputStream {
    public /* synthetic */ InputStream a;

    @Override // java.io.InputStream
    public int read(byte[] lIllIIIlIlIllI) throws IOException {
        int lIllIIIlIlIlII;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        int lIllIIIlIlIlIl = ((cK968.K[11] + 249) ^ 885) - 790947335;
        do {
            lIllIIIlIlIlII = this.a.read(lIllIIIlIlIllI, lIllIIIlIlIlIl, lIllIIIlIlIllI.length - lIllIIIlIlIlIl);
            if (lIllIIIlIlIlII != (cK968.K[4] ^ (-903688167))) {
                int i2 = lIllIIIlIlIlIl + lIllIIIlIlIlII;
                lIllIIIlIlIlIl = i2;
                if (i2 == lIllIIIlIlIllI.length) {
                    return lIllIIIlIlIlIl;
                }
            } else if (lIllIIIlIlIlIl != 0) {
                return lIllIIIlIlIlIl;
            }
        } while (lIllIIIlIlIlII != ((cK968.K[4] + 520) ^ 94) - 903688625);
        return cK968.K[14] - 586648941;
    }

    public MIDletResourceInputStream(InputStream lIllIIIllIIlII) {
        this.a = lIllIIIllIIlII;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a.read();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a.available();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
