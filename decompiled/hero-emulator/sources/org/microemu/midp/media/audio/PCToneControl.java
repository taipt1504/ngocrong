package org.microemu.midp.media.audio;

import emu.cK968;
import javax.microedition.media.control.ToneControl;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/midp/media/audio/PCToneControl.class */
public class PCToneControl implements ToneControl {
    public /* synthetic */ byte[] sequence;

    @Override // javax.microedition.media.control.ToneControl
    public void setSequence(byte[] lllIIlIlIIIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.sequence = lllIIlIlIIIIIlI;
        }
    }

    public byte[] getSequence() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.sequence;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }
}
