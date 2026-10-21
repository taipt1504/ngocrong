package javax.microedition.media;

import emu.MidiAudioPlayer;
import emu.SampledAudioPlayer;
import emu.cK968;
import java.io.InputStream;
import org.microemu.MIDletBridge;
import org.microemu.midp.media.audio.PCTone;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/media/Manager.class */
public final class Manager {
    public static final /* synthetic */ PCTone pcTone;
    public static final /* synthetic */ String TONE_DEVICE_LOCATOR;
    private static short[] fD = new short[55];

    public static synchronized void playTone(int lIllIIllIlIlIII, int lIllIIllIlIIlll, int lIllIIllIlIIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            pcTone.play(lIllIIllIlIlIII, lIllIIllIlIIlll, lIllIIllIlIIllI);
        }
    }

    public static Player createPlayer(String str) {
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

    public static Player createPlayer(InputStream lIllIIllIllIIII, String lIllIIllIlIllll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (lIllIIllIlIllll.equals(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688173, ((cK968.K[4] + 520) ^ 94) - 903645535)) || lIllIIllIlIllll.equals(mS(cK968.K[14] - 586648929, cK968.K[5] - 1168746780, cK968.K[4] - 903644414)) || lIllIIllIlIllll.equals(mS(cK968.K[7] ^ 249687403, ((cK968.K[12] ^ 401) + 864) ^ 1055414149, ((cK968.K[6] + 244) ^ 242) - 368078030))) {
            SampledAudioPlayer lIllIIllIllIIIl = new SampledAudioPlayer();
            lIllIIllIllIIIl.open(lIllIIllIllIIII, lIllIIllIlIllll);
            MIDletBridge.addMediaPlayer(lIllIIllIllIIIl);
            return lIllIIllIllIIIl;
        }
        if (!lIllIIllIlIllll.equals(mS(((cK968.K[6] + 388) ^ 247) - 368122255, (-1518186681) + cK968.K[9], cK968.K[3] ^ 954794911))) {
            return null;
        }
        MidiAudioPlayer midiAudioPlayer = new MidiAudioPlayer();
        midiAudioPlayer.a(lIllIIllIllIIII);
        MIDletBridge.addMediaPlayer(midiAudioPlayer);
        return midiAudioPlayer;
    }

    public static String[] getSupportedProtocols(String str) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new String[((cK968.K[11] + 249) ^ 885) - 790947335];
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    static {
        mS_i0(fD);
        TONE_DEVICE_LOCATOR = mS(42, 13, 44937);
        pcTone = new PCTone();
    }

    public static String[] getSupportedContentTypes(String str) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return new String[((cK968.K[11] + 249) ^ 885) - 790947335];
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 22049;
        sArr[1] = 29799;
        sArr[2] = 7656;
        sArr[3] = 12379;
        sArr[4] = 9326;
        sArr[5] = 8272;
        sArr[6] = 15939;
        sArr[7] = -11650;
        sArr[8] = 26218;
        sArr[9] = 20699;
        sArr[10] = -29761;
        sArr[11] = -32137;
        sArr[12] = 26627;
        sArr[13] = -5628;
        sArr[14] = 345;
        sArr[15] = -2219;
        sArr[16] = -18818;
        sArr[17] = 23698;
        sArr[18] = 17967;
        sArr[19] = -28626;
        sArr[20] = -31696;
        sArr[21] = -12220;
        sArr[22] = -12826;
        sArr[23] = 6721;
        sArr[24] = -6505;
        sArr[25] = 6402;
        sArr[26] = 15338;
        sArr[27] = -30077;
        sArr[28] = -20451;
        sArr[29] = 21036;
        sArr[30] = 26891;
        sArr[31] = -28885;
        sArr[32] = 11789;
        sArr[33] = 7299;
        sArr[34] = -31212;
        sArr[35] = -26585;
        sArr[36] = -25534;
        sArr[37] = -30596;
        sArr[38] = 3607;
        sArr[39] = 6776;
        sArr[40] = 1622;
        sArr[41] = -1793;
        sArr[42] = 27541;
        sArr[43] = -23958;
        sArr[44] = 32746;
        sArr[45] = -32269;
        sArr[46] = 21020;
        sArr[47] = -22468;
        sArr[48] = 7985;
        sArr[49] = 13555;
        sArr[50] = 13580;
        sArr[51] = -22271;
        sArr[52] = -19181;
        sArr[53] = -18189;
        sArr[54] = 25966;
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
