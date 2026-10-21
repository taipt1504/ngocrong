package emu;

import java.io.OutputStream;
import java.nio.BufferOverflowException;
import org.microemu.cldc.datagram.DatagramImpl;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/bm.class */
public final class bm extends OutputStream {
    public final /* synthetic */ DatagramImpl c;
    public /* synthetic */ int a;
    public /* synthetic */ int b;

    public bm(DatagramImpl lllIllllllllI) {
        this.c = lllIllllllllI;
        this.a = DatagramImpl.a(lllIllllllllI).getOffset();
        this.b = this.a;
    }

    @Override // java.io.OutputStream
    public final void write(int lllIlllllIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        byte[] data = DatagramImpl.a(this.c).getData();
        if (this.b == data.length - (((cK968.K[11] + 249) ^ 885) - 790947334)) {
            throw new BufferOverflowException();
        }
        int i2 = this.b;
        this.b = i2 + (cK968.K[4] ^ 903688167);
        data[i2] = (byte) lllIlllllIlll;
    }
}
