package emu;

import javax.microedition.rms.RecordListener;
import javax.microedition.rms.RecordStore;
import org.microemu.util.RecordEnumerationImpl;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/cc.class */
public final class cc implements RecordListener {
    public final /* synthetic */ RecordEnumerationImpl a;

    public cc(RecordEnumerationImpl llIllIlllllIlIl) {
        this.a = llIllIlllllIlIl;
    }

    @Override // javax.microedition.rms.RecordListener
    public final void recordAdded(RecordStore recordStore, int i) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a.rebuild();
        }
    }

    @Override // javax.microedition.rms.RecordListener
    public final void recordDeleted(RecordStore recordStore, int i) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a.rebuild();
        }
    }

    @Override // javax.microedition.rms.RecordListener
    public final void recordChanged(RecordStore recordStore, int i) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a.rebuild();
        }
    }
}
