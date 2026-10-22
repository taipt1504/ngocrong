package org.microemu;

import java.io.InputStream;
import org.microemu.device.DeviceDisplay;
import org.microemu.device.FontManager;
import org.microemu.device.InputMethod;

public interface EmulatorContext {
   boolean platformRequest(String url);

   DisplayComponent getDisplayComponent();

   DeviceDisplay getDeviceDisplay();

   InputStream getResourceAsStream(String name);

   InputMethod getDeviceInputMethod();

   FontManager getDeviceFontManager();
}
