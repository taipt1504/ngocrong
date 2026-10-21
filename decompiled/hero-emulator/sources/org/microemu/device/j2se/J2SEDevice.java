package org.microemu.device.j2se;

import emu.cK968;
import emu.class_bP;
import org.microemu.device.impl.DeviceImpl;
import org.microemu.device.ui.UIFactory;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/j2se/J2SEDevice.class */
public class J2SEDevice extends DeviceImpl {
    public /* synthetic */ UIFactory a = new class_bP(this);

    @Override // org.microemu.device.Device
    public UIFactory getUIFactory() {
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
}
