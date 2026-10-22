package org.microemu.app;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.ui.swing.EmulatorSlotPanel;
import org.microemu.app.ui.swing.RecordStoreManagerDialog;
import org.microemu.app.ui.swing.RecordStoreManagerDialogRecordListener;
import org.microemu.device.impl.Rectangle;

public final class MenuRecordStoreManagerListener implements ActionListener {
   public final Main instance;

   public MenuRecordStoreManagerListener(Main mainFrame) {
      this.instance = mainFrame;
   }

   @Override
   public final void actionPerformed(ActionEvent e) {
      if (Main.getRecordStoreManagerDialog(this.instance) == null) {
         try {
            Main.setRecordStoreManagerDialog(this.instance, new RecordStoreManagerDialog(this.instance, this.instance.common));
         } catch (Throwable throwable) {
            throw new RuntimeException(throwable);
         }

         Main.getRecordStoreManagerDialog(this.instance).addWindowListener(new MainRecordStoreManagerCloseListener(this));
         Main.getRecordStoreManagerDialog(this.instance).pack();
         Rectangle rectangle = Config.getWindow("recordStoreManager", new Rectangle(0, 0, 640, 320));
         Main.getRecordStoreManagerDialog(this.instance).setBounds(rectangle.x, rectangle.y, rectangle.width, rectangle.height);
      }

      if (this.instance.multiScreenPanel != null && this.instance.multiScreenPanel.getActiveSlot() != null) {
         EmulatorSlotPanel emulatorslotpanel = this.instance.multiScreenPanel.getActiveSlot();
         String s = "Record Store Manager - Tab " + emulatorslotpanel.getSlotId();
         if (!emulatorslotpanel.getGameTitle().isEmpty()) {
            s = s + " (" + emulatorslotpanel.getGameTitle() + ")";
         }

         Main.getRecordStoreManagerDialog(this.instance).setTitle(s);
         if (emulatorslotpanel.getSlotRms() != null) {
            emulatorslotpanel.getSlotRms().setRecordListener(new RecordStoreManagerDialogRecordListener(Main.getRecordStoreManagerDialog(this.instance)));
         }
      }

      Main.getRecordStoreManagerDialog(this.instance).setVisible(!Main.getRecordStoreManagerDialog(this.instance).isVisible());
   }
}
