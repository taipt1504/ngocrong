package org.microemu;

import java.io.InputStream;
import org.microemu.device.DeviceDisplay;
import org.microemu.device.FontManager;
import org.microemu.device.InputMethod;

/* JADX INFO: loaded from: hero-emulator-payload.jar:org/microemu/EmulatorContext.class */
public interface EmulatorContext {
    boolean platformRequest(String str);

    DisplayComponent getDisplayComponent();

    DeviceDisplay getDeviceDisplay();

    InputStream getResourceAsStream(String str);

    InputMethod getDeviceInputMethod();

    FontManager getDeviceFontManager();
}
