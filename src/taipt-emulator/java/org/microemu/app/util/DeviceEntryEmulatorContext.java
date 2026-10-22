package org.microemu.app.util;

import java.io.InputStream;
import org.microemu.DisplayComponent;
import org.microemu.EmulatorContext;
import org.microemu.MIDletBridge;
import org.microemu.device.DeviceDisplay;
import org.microemu.device.FontManager;
import org.microemu.device.InputMethod;

public final class DeviceEntryEmulatorContext implements EmulatorContext {
   public EmulatorContext emulatorContext;

   @Override
   public final FontManager getDeviceFontManager() {
      return this.emulatorContext.getDeviceFontManager();
   }

   public DeviceEntryEmulatorContext(EmulatorContext context) {
      this.emulatorContext = context;
   }

   @Override
   public final InputMethod getDeviceInputMethod() {
      return this.emulatorContext.getDeviceInputMethod();
   }

   @Override
   public final DeviceDisplay getDeviceDisplay() {
      return this.emulatorContext.getDeviceDisplay();
   }

   @Override
   public final DisplayComponent getDisplayComponent() {
      return this.emulatorContext.getDisplayComponent();
   }

   @Override
   public final InputStream getResourceAsStream(String name) {
      return MIDletBridge.getCurrentMIDlet().getClass().getResourceAsStream(name);
   }

   @Override
   public final boolean platformRequest(String url) {
      new Thread(new DeviceEntryPlatformRequestRunnable(this, url)).start();
      return false;
   }
}
