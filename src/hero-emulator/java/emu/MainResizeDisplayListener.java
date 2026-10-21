package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.DisplayAccess;
import org.microemu.MIDletAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.ResizeDeviceDisplayDialog;
import org.microemu.app.ui.swing.SwingDialogWindow;
import org.microemu.app.ui.swing.SwingDisplayComponent;
import org.microemu.device.DeviceFactory;
import org.microemu.device.impl.DeviceDisplayImpl;
import org.microemu.device.impl.Rectangle;

public final class MainResizeDisplayListener implements ActionListener {
   public Main main;

   @Override
   public final void actionPerformed(ActionEvent e) {
      if (Main.getResizeDeviceDisplayDialog(this.main) == null) {
         Main.setResizeDeviceDisplayDialog(this.main, new ResizeDeviceDisplayDialog());
      }

      DeviceDisplayImpl devicedisplayimpl = (DeviceDisplayImpl)DeviceFactory.getDevice().getDeviceDisplay();
      Main.getResizeDeviceDisplayDialog(this.main).setDeviceDisplaySize(devicedisplayimpl.getFullWidth(), devicedisplayimpl.getFullHeight());
      if (SwingDialogWindow.show(this.main, "Enter new size...", Main.getResizeDeviceDisplayDialog(this.main), true)) {
         devicedisplayimpl.setDisplayRectangle(
            new Rectangle(
               0,
               0,
               Main.getResizeDeviceDisplayDialog(this.main).getDeviceDisplayWidth(),
               Main.getResizeDeviceDisplayDialog(this.main).getDeviceDisplayHeight()
            )
         );
         ((SwingDisplayComponent)Main.getDevicePanel(this.main).getDisplayComponent()).init();
         MIDletAccess midletaccess;
         if ((midletaccess = MIDletBridge.getMIDletAccess()) == null) {
            return;
         }

         DisplayAccess displayaccess;
         if ((displayaccess = midletaccess.getDisplayAccess()) != null) {
            displayaccess.sizeChanged();
            devicedisplayimpl.repaint(0, 0, devicedisplayimpl.getFullWidth(), devicedisplayimpl.getFullHeight());
         }

         this.main.pack();
      }
   }

   public MainResizeDisplayListener(Main mainFrame) {
      this.main = mainFrame;
   }
}
