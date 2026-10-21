package emu;

import java.io.InputStream;
import org.microemu.DisplayComponent;
import org.microemu.EmulatorContext;
import org.microemu.MIDletBridge;
import org.microemu.app.Headless;
import org.microemu.app.ui.noui.NoUiDisplayComponent;
import org.microemu.device.DeviceDisplay;
import org.microemu.device.FontManager;
import org.microemu.device.InputMethod;
import org.microemu.device.j2se.J2SEDeviceDisplay;
import org.microemu.device.j2se.J2SEFontManager;
import org.microemu.device.j2se.J2SEInputMethod;

public final class HeadlessEmulatorContext implements EmulatorContext {
   public DisplayComponent displayComponent = new NoUiDisplayComponent();
   public InputMethod inputMethod = new J2SEInputMethod();
   public DeviceDisplay deviceDisplay = new J2SEDeviceDisplay(this);
   public FontManager fontManager = new J2SEFontManager();

   @Override
   public final FontManager getDeviceFontManager() {
      return this.fontManager;
   }

   @Override
   public final InputStream getResourceAsStream(String name) {
      return MIDletBridge.getCurrentMIDlet().getClass().getResourceAsStream(name);
   }

   @Override
   public final DeviceDisplay getDeviceDisplay() {
      return this.deviceDisplay;
   }

   public HeadlessEmulatorContext(Headless headless) {
   }

   @Override
   public final InputMethod getDeviceInputMethod() {
      return this.inputMethod;
   }

   @Override
   public final DisplayComponent getDisplayComponent() {
      return this.displayComponent;
   }

   @Override
   public final boolean platformRequest(String url) {
      new Thread(new HeadlessPlatformRequestRunnable(this, url)).start();
      return false;
   }
}
