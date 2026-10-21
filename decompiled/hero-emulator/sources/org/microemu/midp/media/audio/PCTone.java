package org.microemu.midp.media.audio;

import emu.cK968;
import emu.cb;
import java.io.ByteArrayInputStream;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.SourceDataLine;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/midp/media/audio/PCTone.class */
public class PCTone {
    public final /* synthetic */ byte[] c = new byte[((cK968.K[11] + 249) ^ 885) - 790883335];
    public static final /* synthetic */ AudioFormat a;
    public static final /* synthetic */ DataLine.Info b;
    public static /* synthetic */ Class d;
    private static short[] fD = new short[34];

    public void play(double llllIIIlIllllIl, double llllIIIlIllllII, double d2) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            AudioInputStream llllIIIllIIIIll = new AudioInputStream(new ByteArrayInputStream(this.c), a, (((cK968.K[11] + 249) ^ 885) - 790883335) / a.getFrameSize());
            SourceDataLine line = AudioSystem.getLine(b);
            int i2 = (int) ((16000.0d * (llllIIIlIllllII / 1000.0d)) / 2.0d);
            int llllIIIllIIIlIl = cK968.K[4] ^ 903688166;
            while (llllIIIllIIIlIl < i2) {
                double llllIIIllIIIllI = ((double) llllIIIllIIIlIl) / 16000.0d;
                Math.sin(llllIIIlIllllIl * 6.283185307179586d * llllIIIllIIIllI);
                llllIIIllIIIlIl++;
                int i3 = cK968.K[1];
                if (((i3 * (i3 + 1)) & 1) != 0) {
                    throw null;
                }
            }
            cb llllIIIllIIIIII = PCToneRunnablePoolFactory.getInstance(line, llllIIIllIIIIll, a, ((cK968.K[4] + 520) ^ 94) - 903624624);
            new Thread(llllIIIllIIIIII).start();
            int i4 = cK968.K[1];
            if (((i4 * (i4 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Exception llllIIIlIllllll) {
            llllIIIlIllllll.printStackTrace();
        }
    }

    static {
        Class clsA;
        mS_i0(fD);
        a = new AudioFormat(16000.0f, 16, 1, true, true);
        try {
            if (d == null) {
                clsA = a(mS(0, 34, 43526));
                d = clsA;
            } else {
                clsA = d;
            }
            b = new DataLine.Info(clsA, a);
        } catch (Throwable llllIIIlIlIlIlI) {
            throw new RuntimeException(llllIIIlIlIlIlI);
        }
    }

    public static Class a(String llllIIIlIlIlllI) throws Throwable {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            return Class.forName(llllIIIlIlIlllI);
        } catch (ClassNotFoundException llllIIIlIlIllll) {
            throw new NoClassDefFoundError().initCause(llllIIIlIlIllll);
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -18893;
        sArr[1] = 31829;
        sArr[2] = -10766;
        sArr[3] = 6217;
        sArr[4] = -7076;
        sArr[5] = 16478;
        sArr[6] = 15929;
        sArr[7] = 27289;
        sArr[8] = -12681;
        sArr[9] = -32534;
        sArr[10] = -15414;
        sArr[11] = 25247;
        sArr[12] = -16343;
        sArr[13] = 14896;
        sArr[14] = -13949;
        sArr[15] = -26753;
        sArr[16] = 1596;
        sArr[17] = -9082;
        sArr[18] = -14843;
        sArr[19] = -8136;
        sArr[20] = 15442;
        sArr[21] = -14225;
        sArr[22] = -29146;
        sArr[23] = 617;
        sArr[24] = -441;
        sArr[25] = 22778;
        sArr[26] = 17307;
        sArr[27] = -25999;
        sArr[28] = 2041;
        sArr[29] = -17888;
        sArr[30] = 16722;
        sArr[31] = -8337;
        sArr[32] = -27124;
        sArr[33] = 23670;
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
