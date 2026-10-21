package emu;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Vector;
import javax.microedition.media.Control;
import javax.microedition.media.Player;
import javax.microedition.media.PlayerListener;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineListener;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import org.microemu.MIDletBridge;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/SampledAudioPlayer.class */
public final class SampledAudioPlayer implements LineListener, Player {
    public static /* synthetic */ Class f;
    private static short[] fD = new short[34];
    public /* synthetic */ AudioInputStream a = null;
    public /* synthetic */ AudioInputStream b = null;
    public /* synthetic */ Clip c = null;
    public /* synthetic */ Vector d = null;
    public /* synthetic */ String e = null;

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
    public final int getState() {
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

    @Override // javax.microedition.media.Player
    public final void stop() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.c != null) {
            this.c.stop();
        }
    }

    public final void update(LineEvent llIlllIIIIllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIlllIIIIllllI.getType().equals(LineEvent.Type.STOP)) {
            close();
            if (this.d != null) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((PlayerListener) it.next()).playerUpdate(this, mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688172, ((cK968.K[4] + 520) ^ 94) - 903645554), null);
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                }
            }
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

    public static Class a(String llIlllIIIIlIlll) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(llIlllIIIIlIlll);
        } catch (ClassNotFoundException llIlllIIIIllIII) {
            throw new NoClassDefFoundError().initCause(llIlllIIIIllIII);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v30, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v6, types: [boolean, int] */
    public final boolean open(InputStream llIlllIIllIIllI, String llIlllIIllIIlIl) {
        Class clsA;
        Class clsA2;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        this.e = llIlllIIllIIlIl;
        try {
            this.a = AudioSystem.getAudioInputStream(new BufferedInputStream(llIlllIIllIIllI));
            AudioFormat llIlllIIllIllIl = this.a.getFormat();
            if (llIlllIIllIllIl.getEncoding() != AudioFormat.Encoding.PCM_SIGNED) {
                AudioFormat llIlllIIllIllIl2 = this.a.getFormat();
                AudioFormat llIlllIIllIllIl3 = new AudioFormat(AudioFormat.Encoding.PCM_SIGNED, llIlllIIllIllIl2.getSampleRate(), ((cK968.K[11] + 249) ^ 885) - 790947319, llIlllIIllIllIl2.getChannels(), llIlllIIllIllIl2.getChannels() << (cK968.K[4] ^ 903688167), llIlllIIllIllIl2.getSampleRate(), (boolean) (((cK968.K[4] + 520) ^ 94) - 903688624));
                this.b = AudioSystem.getAudioInputStream(llIlllIIllIllIl3, this.a);
                int frameLength = (int) this.b.getFrameLength();
                int frameSize = llIlllIIllIllIl3.getFrameSize();
                if (f == null) {
                    clsA2 = a(mS(cK968.K[14] - 586648930, cK968.K[5] - 1168746767, cK968.K[4] - 903644204));
                    f = clsA2;
                    int i2 = cK968.K[1];
                    if (((i2 * (i2 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    clsA2 = f;
                }
                this.c = AudioSystem.getLine(new DataLine.Info(clsA2, llIlllIIllIllIl3, frameLength * frameSize));
                this.c.open(this.b);
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                if (f == null) {
                    clsA = a(mS(cK968.K[7] ^ 249687415, ((cK968.K[12] ^ 401) + 864) ^ 1055414167, ((cK968.K[6] + 244) ^ 242) - 368077952));
                    f = clsA;
                    int i4 = cK968.K[1];
                    if (((i4 * (i4 + 1)) & 1) != 0) {
                        throw null;
                    }
                } else {
                    clsA = f;
                }
                this.c = AudioSystem.getLine(new DataLine.Info(clsA, llIlllIIllIllIl, ((cK968.K[6] + 388) ^ 247) - 368122288));
                this.c.open(this.a);
            }
            return (-1518186690) + cK968.K[9];
        } catch (LineUnavailableException llIlllIIllIlIIl) {
            llIlllIIllIlIIl.printStackTrace();
            return ((cK968.K[2] + 714) ^ 165) - 1318589271;
        } catch (IOException llIlllIIllIlIlI) {
            llIlllIIllIlIlI.printStackTrace();
            return cK968.K[13] - 570463775;
        } catch (UnsupportedAudioFileException llIlllIIllIlIll) {
            llIlllIIllIlIll.printStackTrace();
            return cK968.K[3] ^ 954838593;
        } catch (Throwable llIlllIIllIlIII) {
            throw new RuntimeException(llIlllIIllIlIII);
        }
    }

    @Override // javax.microedition.media.Player
    public final void start() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.c != null) {
            this.c.addLineListener(this);
            this.c.start();
        }
    }

    @Override // javax.microedition.media.Player
    public final void addPlayerListener(PlayerListener llIlllIIlIllIlI) {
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
        this.d.add(llIlllIIlIllIlI);
    }

    @Override // javax.microedition.media.Player
    public final String getContentType() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.e;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // javax.microedition.media.Player
    public final void removePlayerListener(PlayerListener llIlllIIIllllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.d != null) {
            for (PlayerListener llIlllIIIllllll : this.d) {
                if (llIlllIIIllllll == llIlllIIIllllIl) {
                    this.d.remove(llIlllIIIllllll);
                    return;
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
        }
    }

    @Override // javax.microedition.media.Player
    public final void setLoopCount(int llIlllIIIllIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else if (this.c != null) {
            this.c.loop(llIlllIIIllIlIl);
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
        }
        MIDletBridge.removeMediaPlayer(this);
        if (this.c != null) {
            this.c.flush();
            this.c.close();
        }
        try {
            if (this.b != null) {
                this.b.close();
            }
            if (this.a != null) {
                this.a.close();
            }
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (IOException llIlllIIlIlIlIl) {
            llIlllIIlIlIlIl.printStackTrace();
        }
    }

    static {
        mS_i0(fD);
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
        } else if (this.c != null) {
            this.c.flush();
        }
    }

    @Override // javax.microedition.media.Controllable
    public final Control getControl(String str) {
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
    public final void realize() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    @Override // javax.microedition.media.Player
    public final long setMediaTime(long llIlllIIIlIllll) {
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
        this.c.setMicrosecondPosition(llIlllIIIlIllll);
        return 0L;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 3618;
        sArr[1] = -15256;
        sArr[2] = -31261;
        sArr[3] = -22437;
        sArr[4] = -11155;
        sArr[5] = -26546;
        sArr[6] = 20040;
        sArr[7] = 29307;
        sArr[8] = 28265;
        sArr[9] = -18212;
        sArr[10] = -31820;
        sArr[11] = 2699;
        sArr[12] = -30709;
        sArr[13] = 18938;
        sArr[14] = 4413;
        sArr[15] = 30555;
        sArr[16] = -4530;
        sArr[17] = -17192;
        sArr[18] = 32239;
        sArr[19] = -4060;
        sArr[20] = -27595;
        sArr[21] = 12359;
        sArr[22] = 19976;
        sArr[23] = -30141;
        sArr[24] = -24935;
        sArr[25] = -16060;
        sArr[26] = 13188;
        sArr[27] = -21925;
        sArr[28] = -26661;
        sArr[29] = -19992;
        sArr[30] = 18764;
        sArr[31] = -6327;
        sArr[32] = -16802;
        sArr[33] = -15160;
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
