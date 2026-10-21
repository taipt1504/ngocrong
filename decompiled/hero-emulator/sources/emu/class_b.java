package emu;

import java.io.InputStream;
import org.microemu.DisplayComponent;
import org.microemu.EmulatorContext;
import org.microemu.MIDletBridge;
import org.microemu.device.DeviceDisplay;
import org.microemu.device.FontManager;
import org.microemu.device.InputMethod;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_b.class */
public final class class_b implements EmulatorContext {
    public /* synthetic */ EmulatorContext a;

    @Override // org.microemu.EmulatorContext
    public final FontManager getDeviceFontManager() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a.getDeviceFontManager();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    public class_b(EmulatorContext lIIIIIlIlIIIIll) {
        this.a = lIIIIIlIlIIIIll;
    }

    @Override // org.microemu.EmulatorContext
    public final InputMethod getDeviceInputMethod() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return this.a.getDeviceInputMethod();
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
            return this.a.getDeviceDisplay();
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
            return this.a.getDisplayComponent();
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    @Override // org.microemu.EmulatorContext
    public final InputStream getResourceAsStream(String lIIIIIlIIllIIlI) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) == 0) {
            return MIDletBridge.getCurrentMIDlet().getClass().getResourceAsStream(lIIIIIlIIllIIlI);
        }
        try {
            throw null;
        } catch (Throwable unused) {
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [boolean, int] */
    @Override // org.microemu.EmulatorContext
    public final boolean platformRequest(String lIIIIIlIIlIllIl) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        new Thread(new class_c(this, lIIIIIlIIlIllIl)).start();
        return ((cK968.K[11] + 249) ^ 885) - 790947335;
    }
}
