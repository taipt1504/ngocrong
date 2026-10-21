package emu;

import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Vector;
import javax.microedition.media.Control;
import javax.microedition.media.Player;
import javax.microedition.media.PlayerListener;
import javax.sound.midi.InvalidMidiDataException;
import javax.sound.midi.MetaEventListener;
import javax.sound.midi.MetaMessage;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.MidiUnavailableException;
import javax.sound.midi.Sequence;
import javax.sound.midi.Sequencer;
import javax.sound.midi.Synthesizer;
import org.microemu.MIDletBridge;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/MidiAudioPlayer.class */
public final class MidiAudioPlayer implements Player, MetaEventListener {
    public /* synthetic */ int a;
    public /* synthetic */ Sequence b = null;
    public /* synthetic */ Sequencer c = null;
    public /* synthetic */ Vector d = null;
    public /* synthetic */ int e = ((cK968.K[11] + 249) ^ 885) - 790947334;
    private static short[] fD = new short[33];

    @Override // javax.microedition.media.Player
    public final void start() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.c != null) {
            this.c.addMetaEventListener(this);
            this.c.start();
        }
        this.a = ((cK968.K[11] + 249) ^ 885) - 790946935;
    }

    @Override // javax.microedition.media.Player
    public final int getState() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.media.Player
    public final void realize() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a = ((cK968.K[11] + 249) ^ 885) - 790947135;
        }
    }

    @Override // javax.microedition.media.Player
    public final long getDuration() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return 0L;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.media.Player
    public final void addPlayerListener(PlayerListener llIlllIlllIIlII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.d == null) {
            this.d = new Vector();
        }
        this.d.add(llIlllIlllIIlII);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a(InputStream llIlllIlllIllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            this.c = MidiSystem.getSequencer();
            this.c.open();
            Synthesizer synthesizer = MidiSystem.getSynthesizer();
            synthesizer.open();
            this.c.getTransmitter().setReceiver(synthesizer.getReceiver());
            this.b = MidiSystem.getSequence(llIlllIlllIllIl);
            this.c.setSequence(this.b);
            this.a = ((cK968.K[11] + 249) ^ 885) - 790947235;
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (IOException llIlllIllllIIIl) {
            llIlllIllllIIIl.printStackTrace();
            int i3 = cK968.K[1];
            if (((i3 * (i3 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (UnsatisfiedLinkError llIlllIllllIIlI) {
            llIlllIllllIIlI.printStackTrace();
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (MidiUnavailableException llIlllIllllIIII) {
            llIlllIllllIIII.printStackTrace();
            int i5 = cK968.K[1];
            if (((i5 * (i5 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (InvalidMidiDataException llIlllIlllIllll) {
            llIlllIlllIllll.printStackTrace();
        }
        return cK968.K[4] ^ 903688166;
    }

    @Override // javax.microedition.media.Player
    public final String getContentType() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688172, ((cK968.K[4] + 520) ^ 94) - 903645554);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.media.Controllable
    public final Control getControl(String llIlllIlIlIllII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (!llIlllIlIlIllII.equals(mS(((cK968.K[11] + 249) ^ 885) - 790947325, cK968.K[4] ^ 903688171, ((cK968.K[4] + 520) ^ 94) - 903644871))) {
            return null;
        }
        J2SEVolumeControl j2SEVolumeControl = new J2SEVolumeControl(this);
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return j2SEVolumeControl;
    }

    @Override // javax.microedition.media.Player
    public final long setMediaTime(long llIlllIlIlllIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.c != null) {
            this.c.setMicrosecondPosition(llIlllIlIlllIII);
        }
        return llIlllIlIlllIII;
    }

    @Override // javax.microedition.media.Player
    public final void removePlayerListener(PlayerListener llIlllIllIIIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.d != null) {
            for (PlayerListener playerListener : this.d) {
                if (playerListener == llIlllIllIIIllI) {
                    this.d.remove(playerListener);
                    return;
                }
            }
        }
    }

    @Override // javax.microedition.media.Player
    public final void deallocate() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a = ((cK968.K[11] + 249) ^ 885) - 790947135;
        }
    }

    @Override // javax.microedition.media.Player
    public final void close() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.a != 0) {
            MIDletBridge.removeMediaPlayer(this);
            if (this.c != null) {
                this.c.close();
            }
            this.a = ((cK968.K[11] + 249) ^ 885) - 790947335;
        }
    }

    static {
        mS_i0(fD);
    }

    public final void meta(MetaMessage llIlllIlIlIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIlllIlIlIIIll.getType() == ((cK968.K[11] + 249) ^ 885) - 790947288) {
            if (this.e > 0) {
                this.e -= cK968.K[4] ^ 903688167;
            }
            if (this.e > 0 || this.e == ((cK968.K[4] + 520) ^ 94) - 903688625) {
                this.c.setMicrosecondPosition(0L);
                start();
                return;
            }
            close();
            if (this.d != null) {
                Iterator llIlllIlIlIIlIl = this.d.iterator();
                while (llIlllIlIlIIlIl.hasNext()) {
                    ((PlayerListener) llIlllIlIlIIlIl.next()).playerUpdate(this, mS(cK968.K[14] - 586648917, cK968.K[5] - 1168746781, cK968.K[4] - 903643989), null);
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
        }
    }

    @Override // javax.microedition.media.Player
    public final void prefetch() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.a = ((cK968.K[11] + 249) ^ 885) - 790947035;
        }
    }

    @Override // javax.microedition.media.Controllable
    public final Control[] getControls() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return null;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.media.Player
    public final void stop() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.c != null) {
            this.c.stop();
        }
        this.a = ((cK968.K[11] + 249) ^ 885) - 790947035;
    }

    @Override // javax.microedition.media.Player
    public final long getMediaTime() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.c == null) {
            return 0L;
        }
        long microsecondPosition = this.c.getMicrosecondPosition();
        int i2 = cK968.K[1];
        if (((i2 * (i2 + 1)) & 1) != 0) {
            throw null;
        }
        return microsecondPosition;
    }

    @Override // javax.microedition.media.Player
    public final void setLoopCount(int llIlllIlIlllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.e = llIlllIlIlllllI;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 11810;
        sArr[1] = 7272;
        sArr[2] = -31261;
        sArr[3] = -26532;
        sArr[4] = -25491;
        sArr[5] = -30641;
        sArr[6] = 3656;
        sArr[7] = 6779;
        sArr[8] = 1641;
        sArr[9] = -1828;
        sArr[10] = -1089;
        sArr[11] = -3451;
        sArr[12] = -20463;
        sArr[13] = 25104;
        sArr[14] = 8551;
        sArr[15] = -22681;
        sArr[16] = -10611;
        sArr[17] = 13474;
        sArr[18] = 15829;
        sArr[19] = -22498;
        sArr[20] = 23606;
        sArr[21] = -20398;
        sArr[22] = 11795;
        sArr[23] = 18956;
        sArr[24] = 26194;
        sArr[25] = 16637;
        sArr[26] = 2998;
        sArr[27] = -28036;
        sArr[28] = 7;
        sArr[29] = -30169;
        sArr[30] = 4446;
        sArr[31] = -20714;
        sArr[32] = -25061;
    }

    private static String mS(int i, int i2, int i3) {
        char[] cArr = new char[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = (cK968.K[(i + i4) & 15] ^ (i3 + (i4 * 31))) & 65535;
            int i6 = (fD[i + i4] - ((i4 & 7) * 13)) & 65535;
            cArr[i4] = (char) ((((i6 << 5) | (i6 >>> 11)) & 65535) ^ i5);
        }
        return new String(cArr);
    }
}
