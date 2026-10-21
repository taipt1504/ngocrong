package emu;

import java.io.IOException;
import org.microemu.device.impl.DeviceImpl;
import org.microemu.device.ui.UIFactory;

/* JADX INFO: loaded from: hero-emulator-payload.jar:emu/class_d.class */
public final class class_d extends DeviceImpl {
    @Override // org.microemu.device.Device
    public final UIFactory getUIFactory() {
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

    public final void a(class_b lIIllIlIIlIIIlI) throws IOException {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            super.init(lIIllIlIIlIIIlI);
        }
    }
}
