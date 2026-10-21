package javax.microedition.lcdui;

import emu.cK968;
import java.io.IOException;
import java.io.InputStream;
import org.microemu.device.DeviceFactory;

/* JADX INFO: loaded from: hero-emulator-payload.jar:javax/microedition/lcdui/Image.class */
public class Image {
    private static short[] fD = new short[18];

    public static Image createImage(Image llIIlIlIIIlllI, int llIIlIlIIIllIl, int llIIlIlIIIllII, int llIIlIlIIIlIll, int llIIlIlIIIlIlI, int llIIlIlIIIlIIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return DeviceFactory.getDevice().getDeviceDisplay().createImage(llIIlIlIIIlllI, llIIlIlIIIllIl, llIIlIlIIIllII, llIIlIlIIIlIll, llIIlIlIIIlIlI, llIIlIlIIIlIIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static Image createImage(InputStream llIIlIlIIlIllI) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return DeviceFactory.getDevice().getDeviceDisplay().createImage(llIIlIlIIlIllI);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public int getHeight() {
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

    public static Image createImage(Image llIIlIlIlIlllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return DeviceFactory.getDevice().getDeviceDisplay().createImage(llIIlIlIlIlllI);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static Image createImage(String llIIlIlIllIIIl) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return DeviceFactory.getDevice().getDeviceDisplay().createImage(llIIlIlIllIIIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public void getRGB(int[] iArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = cK968.K[0];
        if (((i7 * (i7 + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
    }

    public Graphics getGraphics() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            throw new IllegalStateException(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688180, ((cK968.K[4] + 520) ^ 94) - 903645146));
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [boolean, int] */
    public boolean isMutable() {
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

    public int getWidth() {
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

    public static Image createRGBImage(int[] llIIlIIllllllI, int llIIlIIlllllIl, int llIIlIIlllllII, boolean llIIlIIllllIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return DeviceFactory.getDevice().getDeviceDisplay().createRGBImage(llIIlIIllllllI, llIIlIIlllllIl, llIIlIIlllllII, llIIlIIllllIll);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public static Image createImage(int llIIlIlIllIllI, int llIIlIlIllIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (llIIlIlIllIllI <= 0 || llIIlIlIllIlIl <= 0) {
            throw new IllegalArgumentException();
        }
        return DeviceFactory.getDevice().getDeviceDisplay().createImage(llIIlIlIllIllI, llIIlIlIllIlIl);
    }

    public static Image createImage(byte[] llIIlIlIlIlIIl, int llIIlIlIlIlIII, int llIIlIlIlIIlII) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return DeviceFactory.getDevice().getDeviceDisplay().createImage(llIIlIlIlIlIIl, llIIlIlIlIlIII, llIIlIlIlIIlII);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    static {
        mS_i0(fD);
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 11820;
        sArr[1] = -25501;
        sArr[2] = -4620;
        sArr[3] = -22457;
        sArr[4] = -29598;
        sArr[5] = -20388;
        sArr[6] = 28215;
        sArr[7] = 2712;
        sArr[8] = -6540;
        sArr[9] = 14559;
        sArr[10] = 3019;
        sArr[11] = -1376;
        sArr[12] = 4136;
        sArr[13] = 4649;
        sArr[14] = 10626;
        sArr[15] = -30846;
        sArr[16] = -31171;
        sArr[17] = 23635;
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
