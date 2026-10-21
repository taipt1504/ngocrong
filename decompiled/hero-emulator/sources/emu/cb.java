package emu;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.SourceDataLine;
import org.microemu.midp.media.RunnableInterface;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/cb.class */
public class cb extends class_bN implements RunnableInterface {
    public /* synthetic */ boolean b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
    @Override // java.lang.Runnable
    public void run() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            setRunning(((cK968.K[11] + 249) ^ 885) - 790947334);
            a().open(c());
            a().start();
            while (true) {
                int i2 = b().read(this.a, cK968.K[4] ^ 903688166, this.a.length);
                if (i2 == ((cK968.K[4] + 520) ^ 94) - 903688625) {
                    a().drain();
                    a().stop();
                    a().close();
                    setRunning(cK968.K[5] - 1168746791);
                    int i3 = cK968.K[1];
                    if (((i3 * (i3 + 1)) & 1) != 0) {
                        throw null;
                    }
                    return;
                }
                if (i2 > 0) {
                    a().write(this.a, cK968.K[14] - 586648940, i2);
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
        } catch (Exception llllIIIIlIlIlI) {
            llllIIIIlIlIlI.printStackTrace();
        }
    }

    @Override // org.microemu.midp.media.RunnableInterface
    public synchronized boolean isRunning() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.b;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public cb(SourceDataLine llllIIIIllllll, AudioInputStream llllIIIIlllllI, AudioFormat llllIIIIllllIl, int llllIIIIllllII) {
        super(llllIIIIllllll, llllIIIIlllllI, llllIIIIllllIl, llllIIIIllllII);
    }

    @Override // org.microemu.midp.media.RunnableInterface
    public synchronized void setRunning(boolean llllIIIIllIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.b = llllIIIIllIIII;
        }
    }
}
