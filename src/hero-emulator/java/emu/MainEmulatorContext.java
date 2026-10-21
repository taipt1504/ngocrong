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

public final class MainEmulatorContext implements EmulatorContext {
   public Main main;
   public InputMethod inputMethod;
   public DeviceDisplay deviceDisplay;
   public FontManager fontManager;

   @Override
   public final boolean platformRequest(String url) {
      new Thread(new MainPlatformRequestRunnable(this, url)).start();
      return false;
   }

   @Override
   public final DeviceDisplay getDeviceDisplay() {
      return this.deviceDisplay;
   }

   @Override
   public final InputMethod getDeviceInputMethod() {
      return this.inputMethod;
   }

   @Override
   public final DisplayComponent getDisplayComponent() {
      return Main.getDevicePanel(this.main).getDisplayComponent();
   }

   public MainEmulatorContext(Main mainFrame) {
      this.main = mainFrame;
      this.inputMethod = new J2SEInputMethod();
      this.deviceDisplay = new J2SEDeviceDisplay(this);
      this.fontManager = new J2SEFontManager();
   }

   @Override
   public final InputStream getResourceAsStream(String name) {
      return MIDletBridge.getCurrentMIDlet().getClass().getResourceAsStream(name);
   }

   @Override
   public final FontManager getDeviceFontManager() {
      return this.fontManager;
   }
}
