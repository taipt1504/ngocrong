package emu;

import java.io.InputStream;
import java.net.URL;
import org.microemu.DisplayComponent;
import org.microemu.EmulatorContext;
import org.microemu.applet.Main;
import org.microemu.device.DeviceDisplay;
import org.microemu.device.FontManager;
import org.microemu.device.InputMethod;
import org.microemu.device.j2se.J2SEDeviceDisplay;
import org.microemu.device.j2se.J2SEFontManager;
import org.microemu.device.j2se.J2SEInputMethod;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/bj.class */
public final class bj implements EmulatorContext {
    public final /* synthetic */ Main d;
    private static short[] fD = new short[4];
    public /* synthetic */ InputMethod a = new J2SEInputMethod();
    public /* synthetic */ DeviceDisplay b = new J2SEDeviceDisplay(this);
    public /* synthetic */ FontManager c = new J2SEFontManager();

    static {
        mS_i0(fD);
    }

    public bj(Main llIIllIlllIlll) {
        this.d = llIIllIlllIlll;
    }

    @Override // org.microemu.EmulatorContext
    public final FontManager getDeviceFontManager() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.c;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.EmulatorContext
    public final DeviceDisplay getDeviceDisplay() {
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

    @Override // org.microemu.EmulatorContext
    public final InputStream getResourceAsStream(String llIIllIllIIlIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return getClass().getResourceAsStream(llIIllIllIIlIl);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.EmulatorContext
    public final InputMethod getDeviceInputMethod() {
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

    @Override // org.microemu.EmulatorContext
    public final DisplayComponent getDisplayComponent() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return Main.a(this.d).getDisplayComponent();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [boolean, int] */
    @Override // org.microemu.EmulatorContext
    public final boolean platformRequest(String llIIllIlIllllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            this.d.getAppletContext().showDocument(new URL(llIIllIlIllllI), mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688162, ((cK968.K[4] + 520) ^ 94) - 903645412));
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Exception e) {
        }
        return cK968.K[14] - 586648940;
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = -8667;
        sArr[1] = 19563;
        sArr[2] = 26076;
        sArr[3] = 2143;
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
