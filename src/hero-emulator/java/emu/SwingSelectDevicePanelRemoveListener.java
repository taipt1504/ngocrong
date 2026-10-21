package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.Enumeration;
import org.microemu.app.Config;
import org.microemu.app.ui.swing.SwingSelectDevicePanel;
import org.microemu.app.util.DeviceEntry;

public final class SwingSelectDevicePanelRemoveListener implements ActionListener {
   public final SwingSelectDevicePanel panel;

   @Override
   public final void actionPerformed(ActionEvent event) {
      DeviceEntry deviceentry = (DeviceEntry)SwingSelectDevicePanel.getLsDevices(this.panel).getSelectedValue();
      boolean flag = true;
      Enumeration enumeration = SwingSelectDevicePanel.getLsDevicesModel(this.panel).elements();

      while (enumeration.hasMoreElements()) {
         DeviceEntry deviceentry1;
         if ((deviceentry1 = (DeviceEntry)enumeration.nextElement()) != deviceentry
            && deviceentry1.getFileName() != null
            && deviceentry1.getFileName().equals(deviceentry.getFileName())) {
            flag = false;
            break;
         }
      }

      if (flag) {
         new File(Config.getConfigPath(), deviceentry.getFileName()).delete();
      }

      if (deviceentry.isDefaultDevice()) {
         enumeration = SwingSelectDevicePanel.getLsDevicesModel(this.panel).elements();

         while (enumeration.hasMoreElements()) {
            DeviceEntry deviceentry2;
            if (!(deviceentry2 = (DeviceEntry)enumeration.nextElement()).canRemove()) {
               deviceentry2.setDefaultDevice(true);
               break;
            }
         }
      }

      SwingSelectDevicePanel.getLsDevicesModel(this.panel).removeElement(deviceentry);
      Config.removeDeviceEntry(deviceentry);
   }

   public SwingSelectDevicePanelRemoveListener(SwingSelectDevicePanel devicePanel) {
      this.panel = devicePanel;
   }
}
