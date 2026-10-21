package org.microemu.device;

import emu.cK968;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/device/DeviceFactory.class */
public class DeviceFactory {
    public static /* synthetic */ InheritableThreadLocal threadDevice = new InheritableThreadLocal();
    public static /* synthetic */ Device a;

    public static void setThreadDevice(Device llllIIIllIIIll) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        } else {
            threadDevice.set(llllIIIllIIIll);
        }
    }

    public static void setDevice(Device llllIIIllIIIII) {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (a != null) {
            a.destroy();
        }
        llllIIIllIIIII.init();
        a = llllIIIllIIIII;
    }

    public static Device getDevice() {
        int i = cK968.K[0];
        if (((i * (i + 1)) & 1) != 0) {
            try {
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        Device llllIIIllIIllI = (Device) threadDevice.get();
        return llllIIIllIIllI != null ? llllIIIllIIllI : a;
    }
}
