package emu;

import java.io.InputStream;
import org.microemu.DisplayComponent;
import org.microemu.EmulatorContext;
import org.microemu.MIDletBridge;
import org.microemu.app.Main;
import org.microemu.device.DeviceDisplay;
import org.microemu.device.FontManager;
import org.microemu.device.InputMethod;
import org.microemu.device.j2se.J2SEDeviceDisplay;
import org.microemu.device.j2se.J2SEFontManager;
import org.microemu.device.j2se.J2SEInputMethod;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/cless_Loser.class */
public final class cless_Loser implements EmulatorContext {
    public /* synthetic */ Main d;
    public /* synthetic */ InputMethod a = new J2SEInputMethod();
    public /* synthetic */ DeviceDisplay b = new J2SEDeviceDisplay(this);
    public /* synthetic */ FontManager c = new J2SEFontManager();

    /* JADX WARN: Type inference failed for: r0v9, types: [boolean, int] */
    @Override // org.microemu.EmulatorContext
    public final boolean platformRequest(String llllIllllIlllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        new Thread(new cless_M(this, llllIllllIlllIl)).start();
        return ((cK968.K[11] + 249) ^ 885) - 790947335;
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

    public cless_Loser(Main llllIllllllIIll) {
        this.d = llllIllllllIIll;
    }

    @Override // org.microemu.EmulatorContext
    public final InputStream getResourceAsStream(String llllIlllllIIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return MIDletBridge.getCurrentMIDlet().getClass().getResourceAsStream(llllIlllllIIIlI);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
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
}
