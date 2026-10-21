package emu;

import java.io.InputStream;
import java.net.URL;
import org.microemu.DisplayComponent;
import org.microemu.EmulatorContext;
import org.microemu.applet.Main;
import org.microemu.device.DeviceDisplay;
import org.microemu.device.FontManager;
import org.microemu.device.InputMethod;
import org.microemu.device.j2se.J2SEDeviceDisplay;
import org.microemu.device.j2se.J2SEFontManager;
import org.microemu.device.j2se.J2SEInputMethod;

public final class AppletMainEmulatorContext implements EmulatorContext {
   public final Main main;
   public InputMethod inputMethod;
   public DeviceDisplay deviceDisplay;
   public FontManager fontManager;

   public AppletMainEmulatorContext(Main applet) {
      this.main = applet;
      this.inputMethod = new J2SEInputMethod();
      this.deviceDisplay = new J2SEDeviceDisplay(this);
      this.fontManager = new J2SEFontManager();
   }

   @Override
   public final FontManager getDeviceFontManager() {
      return this.fontManager;
   }

   @Override
   public final DeviceDisplay getDeviceDisplay() {
      return this.deviceDisplay;
   }

   @Override
   public final InputStream getResourceAsStream(String name) {
      return this.getClass().getResourceAsStream(name);
   }

   @Override
   public final InputMethod getDeviceInputMethod() {
      return this.inputMethod;
   }

   @Override
   public final DisplayComponent getDisplayComponent() {
      return Main.getDevicePanel(this.main).getDisplayComponent();
   }

   @Override
   public final boolean platformRequest(String url) {
      try {
         this.main.getAppletContext().showDocument(new URL(url), "mini");
      } catch (Exception exception) {
      }

      return false;
   }
}
