package emu;

import javax.microedition.media.control.VolumeControl;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/J2SEVolumeControl.class */
public final class J2SEVolumeControl implements VolumeControl {
    public J2SEVolumeControl(MidiAudioPlayer llIIlllIIIIIlI) {
    }

    @Override // javax.microedition.media.control.VolumeControl
    public final int getLevel() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.media.control.VolumeControl
    public final int setLevel(int i) {
        int i2 = cK968.K[0];
        if (((i2 * (i2 + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    @Override // javax.microedition.media.control.VolumeControl
    public final boolean isMuted() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.media.control.VolumeControl
    public final void setMute(boolean z) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }
}
