package org.microemu.app.ui.swing;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import org.microemu.app.Common;
import org.microemu.app.util.FileRecordStoreManager;

public class RecordStoreChangePanel extends SwingDialogPanel {
   public JComboBox selectStoreCombo = new JComboBox<>(new String[]{"File record store", "Memory record store"});
   public Common common;

   @Override
   public void showNotify() {
      if (this.common.getRecordStoreManager() instanceof FileRecordStoreManager) {
         this.selectStoreCombo.setSelectedIndex(0);
      } else {
         this.selectStoreCombo.setSelectedIndex(1);
      }
   }

   public RecordStoreChangePanel(Common commonApp) {
      this.common = commonApp;
      this.add(new JLabel("Record store type:"));
      this.add(this.selectStoreCombo);
   }

   public String getSelectedRecordStoreName() {
      return (String)this.selectStoreCombo.getSelectedItem();
   }
}
