package emu;

import org.microemu.midp.media.TimeBase;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/ca.class */
public final class ca implements TimeBase {
    public static /* synthetic */ long a = System.currentTimeMillis();

    @Override // org.microemu.midp.media.TimeBase
    public final long getTime() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return System.currentTimeMillis() - a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
