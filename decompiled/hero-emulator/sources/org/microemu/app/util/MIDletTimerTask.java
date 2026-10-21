package org.microemu.app.util;

import emu.cK968;
import java.util.TimerTask;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/util/MIDletTimerTask.class */
public abstract class MIDletTimerTask extends TimerTask {
    public /* synthetic */ MIDletTimer a;
    public /* synthetic */ long c;
    public /* synthetic */ long b = -1;
    public /* synthetic */ boolean d = ((cK968.K[11] + 249) ^ 885) - 790947335;

    @Override // java.util.TimerTask
    public long scheduledExecutionTime() {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v27, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v35, types: [boolean, int] */
    @Override // java.util.TimerTask
    public boolean cancel() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.a == null) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        synchronized (this.a.a) {
            if (this.b == -1) {
                return cK968.K[4] ^ 903688166;
            }
            if (this.d) {
                return ((cK968.K[4] + 520) ^ 94) - 903688624;
            }
            this.a.a.remove(this);
            return cK968.K[14] - 586648939;
        }
    }
}
