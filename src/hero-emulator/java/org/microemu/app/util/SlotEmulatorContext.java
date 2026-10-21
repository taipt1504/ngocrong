package org.microemu.app.util;

import java.awt.Desktop;
import java.awt.Desktop.Action;
import java.io.InputStream;
import java.net.URI;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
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
         // only web links, and only after the user agrees: a MIDlet must not open files or other URI handlers
         URI uri = new URI(url);
         String scheme = uri.getScheme();
         if (scheme == null || !(scheme.equalsIgnoreCase("http") || scheme.equalsIgnoreCase("https"))) {
            return false;
         }

         if (confirmOpen(url) && Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Action.BROWSE)) {
            Desktop.getDesktop().browse(uri);
         }
      } catch (Throwable throwable) {
      }

      return false;
   }

   private static boolean confirmOpen(String url) throws Exception {
      final boolean[] ok = new boolean[1];
      Runnable ask = new Runnable() {
         @Override
         public void run() {
            ok[0] = JOptionPane.showConfirmDialog(null, "Game muốn mở liên kết:\n" + url + "\n\nMở trong trình duyệt?", "Mở liên kết",
               JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
         }
      };
      if (SwingUtilities.isEventDispatchThread()) {
         ask.run();
      } else {
         SwingUtilities.invokeAndWait(ask);
      }

      return ok[0];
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
