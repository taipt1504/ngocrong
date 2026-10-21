package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import org.microemu.RecordStoreManager;
import org.microemu.app.Config;
import org.microemu.app.ui.swing.RecordStoreChangePanel;
import org.microemu.app.ui.swing.RecordStoreManagerDialog;
import org.microemu.app.ui.swing.SwingDialogWindow;
import org.microemu.app.util.FileRecordStoreManager;
import org.microemu.log.Logger;
import org.microemu.util.MemoryRecordStoreManager;

public final class RecordStoreManagerDialogChangeStoreListener implements ActionListener {
   public final RecordStoreManagerDialog dialog;

   @Override
   public final void actionPerformed(ActionEvent event) {
      if (RecordStoreManagerDialog.getRecordStoreChangePanel(this.dialog) == null) {
         RecordStoreManagerDialog.setRecordStoreChangePanel(this.dialog, new RecordStoreChangePanel(RecordStoreManagerDialog.getCommon(this.dialog)));
      }

      String s;
      if (SwingDialogWindow.show(this.dialog, "Change Record Store...", RecordStoreManagerDialog.getRecordStoreChangePanel(this.dialog), true)
         && !(s = RecordStoreManagerDialog.getRecordStoreChangePanel(this.dialog).getSelectedRecordStoreName())
            .equals(RecordStoreManagerDialog.getCommon(this.dialog).getRecordStoreManager().getName())
         && JOptionPane.showConfirmDialog(
               this.dialog,
               "Changing record store type requires MIDlet restart. \nDo you want to proceed? All MIDlet data will emu.be lost.",
               "Question?",
               0,
               3
            )
            == 0) {
         for (int i = RecordStoreManagerDialog.getModelTable(this.dialog).getRowCount() - 1; i >= 0; i--) {
            RecordStoreManagerDialog.getModelTable(this.dialog).removeRow(i);
         }

         RecordStoreManager recordstoremanager;
         if (s.equals("File record store")) {
            recordstoremanager = new FileRecordStoreManager();
         } else {
            recordstoremanager = new MemoryRecordStoreManager();
         }

         RecordStoreManagerDialog.getCommon(this.dialog).setRecordStoreManager(recordstoremanager);
         Config.setRecordStoreManagerClassName(recordstoremanager.getClass().getName());
         this.dialog.refresh();

         try {
            RecordStoreManagerDialog.getCommon(this.dialog).initMIDlet(true);
            return;
         } catch (Exception exception) {
            Logger.error(exception);
         } catch (Throwable throwable) {
            throw new RuntimeException(throwable);
         }
      }
   }

   public RecordStoreManagerDialogChangeStoreListener(RecordStoreManagerDialog managerDialog) {
      this.dialog = managerDialog;
   }
}
