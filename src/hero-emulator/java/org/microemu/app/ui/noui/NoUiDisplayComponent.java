package org.microemu.app.ui.noui;

import java.awt.Graphics;
import org.microemu.DisplayAccess;
import org.microemu.DisplayComponent;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.ui.DisplayRepaintListener;
import org.microemu.device.Device;
import org.microemu.device.DeviceFactory;
import org.microemu.device.MutableImage;
import org.microemu.device.j2se.J2SEDeviceDisplay;
import org.microemu.device.j2se.J2SEMutableImage;

public class NoUiDisplayComponent implements DisplayComponent {
   public J2SEMutableImage displayImage = null;
   public DisplayRepaintListener displayRepaintListener;

   @Override
   public void removeDisplayRepaintListener(DisplayRepaintListener l) {
      if (this.displayRepaintListener == l) {
         this.displayRepaintListener = null;
      }
   }

   @Override
   public void repaintRequest(int x, int y, int width, int height) {
      MIDletAccess midletaccess;
      DisplayAccess displayaccess;
      Device device;
      if ((midletaccess = MIDletBridge.getMIDletAccess()) != null
         && (displayaccess = midletaccess.getDisplayAccess()) != null
         && displayaccess.getCurrent() != null
         && (device = DeviceFactory.getDevice()) != null) {
         if (this.displayImage == null) {
            this.displayImage = new J2SEMutableImage(device.getDeviceDisplay().getFullWidth(), device.getDeviceDisplay().getFullHeight());
         }

         Graphics graphics = this.displayImage.getImage().getGraphics();
         J2SEDeviceDisplay j2sedevicedisplay;
         if (!(j2sedevicedisplay = (J2SEDeviceDisplay)device.getDeviceDisplay()).isFullScreenMode()) {
            j2sedevicedisplay.paintControls(graphics);
         }

         j2sedevicedisplay.paintDisplayable(graphics, x, y, width, height);
         J2SEMutableImage j2semutableimage = this.displayImage;
         if (this.displayRepaintListener != null) {
            this.displayRepaintListener.repaintInvoked(j2semutableimage);
         }
      }
   }

   @Override
   public void addDisplayRepaintListener(DisplayRepaintListener l) {
      this.displayRepaintListener = l;
   }

   @Override
   public MutableImage getDisplayImage() {
      return this.displayImage;
   }
}
