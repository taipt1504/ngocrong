package emu;

import java.io.OutputStream;
import org.microemu.log.Logger;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/bf.class */
public class bf extends OutputStream {
    public /* synthetic */ boolean a;
    public /* synthetic */ StringBuffer b = new StringBuffer();

    @Override // java.io.OutputStream
    public void write(int lllIIlIIIIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lllIIlIIIIIlIl != ((cK968.K[11] + 249) ^ 885) - 790947325 && lllIIlIIIIIlIl != (cK968.K[4] ^ 903688171)) {
            this.b.append((char) lllIIlIIIIIlIl);
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
            return;
        }
        if (this.b.length() > 0) {
            if (this.a) {
                Logger.error(this.b.toString());
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                Logger.info(this.b.toString());
            }
            this.b = new StringBuffer();
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.b.length() > 0) {
            write(((cK968.K[11] + 249) ^ 885) - 790947325);
        }
    }

    public bf(boolean lllIIlIIIIlllI) {
        this.a = lllIIlIIIIlllI;
    }
}
