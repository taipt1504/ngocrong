package emu;

import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import org.microemu.app.ui.swing.SwingSelectDevicePanel;
import org.microemu.app.util.DeviceEntry;

public final class SwingSelectDevicePanelSelectionListener implements ListSelectionListener {
   public final SwingSelectDevicePanel panel;

   public SwingSelectDevicePanelSelectionListener(SwingSelectDevicePanel devicePanel) {
      this.panel = devicePanel;
   }

   @Override
   public final void valueChanged(ListSelectionEvent event) {
      DeviceEntry deviceentry;
      if ((deviceentry = (DeviceEntry)SwingSelectDevicePanel.getLsDevices(this.panel).getSelectedValue()) != null) {
         if (deviceentry.isDefaultDevice()) {
            SwingSelectDevicePanel.getBtDefault(this.panel).setEnabled(false);
         } else {
            SwingSelectDevicePanel.getBtDefault(this.panel).setEnabled(true);
         }

         if (deviceentry.canRemove()) {
            SwingSelectDevicePanel.getBtRemove(this.panel).setEnabled(true);
         } else {
            SwingSelectDevicePanel.getBtRemove(this.panel).setEnabled(false);
         }

         this.panel.btOk.setEnabled(true);
      } else {
         SwingSelectDevicePanel.getBtDefault(this.panel).setEnabled(false);
         SwingSelectDevicePanel.getBtRemove(this.panel).setEnabled(false);
         this.panel.btOk.setEnabled(false);
      }
   }
}
