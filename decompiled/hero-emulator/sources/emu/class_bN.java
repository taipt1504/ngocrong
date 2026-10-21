package emu;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.SourceDataLine;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_bN.class */
public class class_bN {
    public /* synthetic */ AudioInputStream c;
    public /* synthetic */ byte[] a;
    public /* synthetic */ SourceDataLine b;
    public /* synthetic */ AudioFormat d;

    public AudioInputStream b() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.c;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void a(SourceDataLine lIllIlIllIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.b = lIllIlIllIlIll;
        }
    }

    public AudioFormat c() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.d;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void a(AudioFormat lIllIlIlIllIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.d = lIllIlIlIllIIl;
        }
    }

    public void a(AudioInputStream lIllIlIllIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.c = lIllIlIllIIIlI;
        }
    }

    public class_bN(SourceDataLine lIllIlIllllIlI, AudioInputStream lIllIlIllllIIl, AudioFormat lIllIlIllllIII, int lIllIlIlllIlll) {
        this.a = new byte[lIllIlIlllIlll];
        a(lIllIlIllllIlI);
        a(lIllIlIllllIIl);
        a(lIllIlIllllIII);
    }

    public SourceDataLine a() {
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
}
