package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Enumeration;
import org.microemu.app.Config;
import org.microemu.app.ui.swing.SwingSelectDevicePanel;
import org.microemu.app.util.DeviceEntry;

public final class SwingSelectDevicePanelSetDefaultListener implements ActionListener {
   public final SwingSelectDevicePanel panel;

   public SwingSelectDevicePanelSetDefaultListener(SwingSelectDevicePanel selectPanel) {
      this.panel = selectPanel;
   }

   @Override
   public final void actionPerformed(ActionEvent event) {
      DeviceEntry deviceentry = (DeviceEntry)SwingSelectDevicePanel.getLsDevices(this.panel).getSelectedValue();
      Enumeration enumeration = SwingSelectDevicePanel.getLsDevicesModel(this.panel).elements();

      while (enumeration.hasMoreElements()) {
         DeviceEntry deviceentry1;
         if ((deviceentry1 = (DeviceEntry)enumeration.nextElement()) == deviceentry) {
            deviceentry1.setDefaultDevice(true);
         } else {
            deviceentry1.setDefaultDevice(false);
         }

         Config.changeDeviceEntry(deviceentry1);
      }

      SwingSelectDevicePanel.getLsDevices(this.panel).repaint();
      SwingSelectDevicePanel.getBtDefault(this.panel).setEnabled(false);
   }
}
