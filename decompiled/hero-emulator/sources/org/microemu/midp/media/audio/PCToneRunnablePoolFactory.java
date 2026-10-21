package org.microemu.midp.media.audio;

import emu.cK968;
import emu.cb;
import java.util.EmptyStackException;
import java.util.Stack;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.SourceDataLine;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/midp/media/audio/PCToneRunnablePoolFactory.class */
public class PCToneRunnablePoolFactory {
    public static /* synthetic */ Stack a = new Stack();

    public static synchronized void push(cb llIIlllIlIIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            a.push(llIIlllIlIIIlII);
        }
    }

    public static synchronized cb getInstance(SourceDataLine llIIlllIlIIlllI, AudioInputStream llIIlllIlIIllIl, AudioFormat llIIlllIlIIllII, int llIIlllIlIIlIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            cb llIIlllIlIlIIII = (cb) a.pop();
            llIIlllIlIlIIII.a(llIIlllIlIIlllI);
            llIIlllIlIlIIII.a(llIIlllIlIIllIl);
            llIIlllIlIlIIII.a(llIIlllIlIIllII);
            return llIIlllIlIlIIII;
        } catch (EmptyStackException e) {
            return new cb(llIIlllIlIIlllI, llIIlllIlIIllIl, llIIlllIlIIllII, llIIlllIlIIlIll);
        }
    }
}
