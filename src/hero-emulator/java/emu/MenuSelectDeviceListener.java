package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import org.microemu.DisplayAccess;
import org.microemu.MIDletBridge;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.EmulatorSlotPanel;
import org.microemu.app.ui.swing.SwingDialogWindow;
import org.microemu.app.util.DeviceEntry;
import org.microemu.device.DeviceDisplay;
import org.microemu.device.DeviceFactory;

public final class MenuSelectDeviceListener implements ActionListener {
   public Main main;

   @Override
   public final void actionPerformed(ActionEvent event) {
      if (SwingDialogWindow.show(this.main, "Select device...", this.main.selectDevicePanel, true)) {
         DeviceEntry deviceentry = this.main.selectDevicePanel.getSelectedDeviceEntry();
         if (deviceentry == null || deviceentry.equals(Main.getDeviceEntry(this.main))) {
            return;
         }

         if (this.main.multiScreenPanel != null && this.main.multiScreenPanel.getActiveSlot() != null) {
            EmulatorSlotPanel emulatorslotpanel = this.main.multiScreenPanel.getActiveSlot();
            int j = 0;
            if (emulatorslotpanel.getCurrentJarFile() != null) {
               j = JOptionPane.showConfirmDialog(
                  this.main,
                  "Thay đổi thiết bị có thể làm gián đoạn game đang chạy.\nBạn có muốn đổi thiết bị cho Tab " + emulatorslotpanel.getSlotId() + " không?",
                  "Xác nhận",
                  0
               );
            }

            if (j == 0) {
               emulatorslotpanel.changeDevice(deviceentry);
            }

            return;
         }

         int i = 1;
         if (MIDletBridge.getCurrentMIDlet() != this.main.common.getLauncher()) {
            i = JOptionPane.showConfirmDialog(
               this.main,
               "Changing device may trigger MIDlet to the unpredictable state and restart of MIDlet is recommended. \nDo you want to restart the MIDlet? All MIDlet data will emu.be lost.",
               "Question?",
               0,
               3
            );
         }

         if (!this.main.setDevice(this.main.selectDevicePanel.getSelectedDeviceEntry())) {
            return;
         }

         if (i == 0) {
            try {
               this.main.common.initMIDlet(true);
               return;
            } catch (Exception exception) {
               System.err.println(exception);
               return;
            } catch (Throwable throwable) {
               throw new RuntimeException(throwable);
            }
         }

         DeviceDisplay devicedisplay = DeviceFactory.getDevice().getDeviceDisplay();
         DisplayAccess displayaccess;
         if ((displayaccess = MIDletBridge.getMIDletAccess().getDisplayAccess()) != null) {
            displayaccess.sizeChanged();
            devicedisplay.repaint(0, 0, devicedisplay.getFullWidth(), devicedisplay.getFullHeight());
         }
      }
   }

   public MenuSelectDeviceListener(Main mainApp) {
      this.main = mainApp;
   }
}
