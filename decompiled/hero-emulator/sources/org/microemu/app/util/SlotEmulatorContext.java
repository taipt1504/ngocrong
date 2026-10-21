package org.microemu.app.util;

import emu.cK968;
import java.awt.Desktop;
import java.io.InputStream;
import java.net.URI;
import org.microemu.DisplayComponent;
import org.microemu.EmulatorContext;
import org.microemu.device.DeviceDisplay;
import org.microemu.device.FontManager;
import org.microemu.device.InputMethod;
import org.microemu.device.j2se.J2SEDeviceDisplay;
import org.microemu.device.j2se.J2SEFontManager;
import org.microemu.device.j2se.J2SEInputMethod;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/app/util/SlotEmulatorContext.class */
public class SlotEmulatorContext implements EmulatorContext {
    public final /* synthetic */ DisplayComponent displayComponent;
    public /* synthetic */ ClassLoader classLoader;
    public final /* synthetic */ int slotId;
    private static short[] fD = new short[1];
    public final /* synthetic */ InputMethod inputMethod = new J2SEInputMethod();
    public final /* synthetic */ DeviceDisplay deviceDisplay = new J2SEDeviceDisplay(this);
    public final /* synthetic */ FontManager fontManager = new J2SEFontManager();

    @Override // org.microemu.EmulatorContext
    public FontManager getDeviceFontManager() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.fontManager;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.EmulatorContext
    public DisplayComponent getDisplayComponent() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.displayComponent;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.EmulatorContext
    public InputMethod getDeviceInputMethod() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.inputMethod;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.EmulatorContext
    public InputStream getResourceAsStream(String llIlIIlIIIllllI) {
        String strSubstring;
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (this.classLoader != null) {
            InputStream resourceAsStream = this.classLoader.getResourceAsStream(llIlIIlIIIllllI);
            if (resourceAsStream != null) {
                return resourceAsStream;
            }
            if (llIlIIlIIIllllI.startsWith(mS(((cK968.K[11] + 249) ^ 885) - 790947335, cK968.K[4] ^ 903688167, ((cK968.K[4] + 520) ^ 94) - 903645469))) {
                strSubstring = llIlIIlIIIllllI.substring(cK968.K[14] - 586648939);
                int i2 = cK968.K[1];
                if (((i2 * (i2 + 1)) & 1) != 0) {
                    throw null;
                }
            } else {
                strSubstring = mS(cK968.K[5] - 1168746791, cK968.K[4] - 903688165, cK968.K[7] ^ 249644526) + llIlIIlIIIllllI;
            }
            String llIlIIlIIlIIIII = strSubstring;
            InputStream resourceAsStream2 = this.classLoader.getResourceAsStream(llIlIIlIIlIIIII);
            if (resourceAsStream2 != null) {
                return resourceAsStream2;
            }
        }
        return SlotEmulatorContext.class.getResourceAsStream(llIlIIlIIIllllI);
    }

    static {
        mS_i0(fD);
    }

    public int getSlotId() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.slotId;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [boolean, int] */
    @Override // org.microemu.EmulatorContext
    public boolean platformRequest(String llIlIIlIIIlIllI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        try {
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(new URI(llIlIIlIIIlIllI));
                return ((cK968.K[11] + 249) ^ 885) - 790947335;
            }
            int i2 = cK968.K[1];
            if (((i2 * (i2 + 1)) & 1) != 0) {
                throw null;
            }
        } catch (Throwable th) {
        }
        return cK968.K[4] ^ 903688166;
    }

    public SlotEmulatorContext(int llIlIIlIlIIIIIl, DisplayComponent llIlIIlIlIIIIII, ClassLoader llIlIIlIIllllll) {
        this.slotId = llIlIIlIlIIIIIl;
        this.displayComponent = llIlIIlIlIIIIII;
        this.classLoader = llIlIIlIIllllll;
        this.fontManager.init();
    }

    public void setClassLoader(ClassLoader llIlIIlIIllIlll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            this.classLoader = llIlIIlIIllIlll;
        }
    }

    @Override // org.microemu.EmulatorContext
    public DeviceDisplay getDeviceDisplay() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.deviceDisplay;
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    private static void mS_i0(short[] sArr) {
        sArr[0] = 13861;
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
