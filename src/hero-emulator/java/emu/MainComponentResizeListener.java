package emu;

import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.Timer;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.EmulatorSlotPanel;
import org.microemu.app.ui.swing.SwingDisplayComponent;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.DeviceDisplayImpl;
import org.microemu.device.impl.Rectangle;

public final class MainComponentResizeListener extends ComponentAdapter {
   public final Main main;
   public int resizeCount;
   public Timer timer;

   @Override
   public final void componentResized(ComponentEvent event) {
      if (this.main.multiScreenPanel == null) {
         this.resizeCount++;
         DeviceDisplayImpl devicedisplayimpl;
         if ((devicedisplayimpl = (DeviceDisplayImpl)DeviceFactory.getDevice().getDeviceDisplay()).isResizable()) {
            devicedisplayimpl.setDisplayRectangle(new Rectangle(0, 0, Main.getDevicePanel(this.main).getWidth(), Main.getDevicePanel(this.main).getHeight()));
            ((SwingDisplayComponent)Main.getDevicePanel(this.main).getDisplayComponent()).init();
            MIDletAccess midletaccess;
            if ((midletaccess = MIDletBridge.getMIDletAccess()) != null) {
               DisplayAccess displayaccess;
               if ((displayaccess = midletaccess.getDisplayAccess()) != null) {
                  displayaccess.sizeChanged();
                  devicedisplayimpl.repaint(0, 0, devicedisplayimpl.getFullWidth(), devicedisplayimpl.getFullHeight());
               }

               Main.getDevicePanel(this.main).revalidate();
               Main.getStatusBarListener(this.main).statusBarChanged("New size: " + devicedisplayimpl.getFullWidth() + "x" + devicedisplayimpl.getFullHeight());
               synchronized (Main.getStatusBarListener(this.main)) {
                  if (this.timer == null) {
                     this.timer = new Timer();
                  }

                  this.timer.schedule(new MainResizeSaveTimerTask(this, this.resizeCount), 2000L);
               }
            }
         }
      } else {
         this.main.multiScreenPanel.revalidate();
         this.main.multiScreenPanel.repaint();

         for (EmulatorSlotPanel emulatorslotpanel : this.main.multiScreenPanel.getAllSlots()) {
            emulatorslotpanel.notifyDisplaySizeChanged();
         }
      }
   }

   public MainComponentResizeListener(Main mainFrame) {
      this.main = mainFrame;
      this.resizeCount = 0;
   }
}
