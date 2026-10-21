package org.microemu.app.util;

import java.awt.Desktop;
import java.awt.Desktop.Action;
import java.io.InputStream;
import java.net.URI;
import org.microemu.DisplayComponent;
import org.microemu.EmulatorContext;
import org.microemu.device.DeviceDisplay;
import org.microemu.device.FontManager;
import org.microemu.device.InputMethod;
import org.microemu.device.j2se.J2SEDeviceDisplay;
import org.microemu.device.j2se.J2SEFontManager;
import org.microemu.device.j2se.J2SEInputMethod;

public class SlotEmulatorContext implements EmulatorContext {
   public final int slotId;
   public final DisplayComponent displayComponent;
   public ClassLoader classLoader;
   public final InputMethod inputMethod;
   public final DeviceDisplay deviceDisplay;
   public final FontManager fontManager;

   @Override
   public FontManager getDeviceFontManager() {
      return this.fontManager;
   }

   @Override
   public DisplayComponent getDisplayComponent() {
      return this.displayComponent;
   }

   @Override
   public InputMethod getDeviceInputMethod() {
      return this.inputMethod;
   }

   @Override
   public InputStream getResourceAsStream(String name) {
      if (this.classLoader != null) {
         InputStream inputstream = this.classLoader.getResourceAsStream(name);
         if (inputstream != null) {
            return inputstream;
         }

         String s = name.startsWith("/") ? name.substring(1) : "/" + name;
         inputstream = this.classLoader.getResourceAsStream(s);
         if (inputstream != null) {
            return inputstream;
         }
      }

      return SlotEmulatorContext.class.getResourceAsStream(name);
   }

   public int getSlotId() {
      return this.slotId;
   }

   @Override
   public boolean platformRequest(String url) {
      try {
         if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Action.BROWSE)) {
            Desktop.getDesktop().browse(new URI(url));
            return false;
         }
      } catch (Throwable throwable) {
      }

      return false;
   }

   public SlotEmulatorContext(int id, DisplayComponent component, ClassLoader loader) {
      this.slotId = id;
      this.displayComponent = component;
      this.classLoader = loader;
      this.inputMethod = new J2SEInputMethod();
      this.deviceDisplay = new J2SEDeviceDisplay(this);
      this.fontManager = new J2SEFontManager();
      this.fontManager.init();
   }

   public void setClassLoader(ClassLoader loader) {
      this.classLoader = loader;
   }

   @Override
   public DeviceDisplay getDeviceDisplay() {
      return this.deviceDisplay;
   }
}
