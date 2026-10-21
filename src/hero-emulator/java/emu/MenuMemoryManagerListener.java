package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.MemoryDialog;

public final class MenuMemoryManagerListener implements ActionListener {
   public Main main;

   @Override
   public final void actionPerformed(ActionEvent event) {
      if (this.main.memoryDialog == null) {
         this.main.memoryDialog = new MemoryDialog(this.main);
      }

      this.main.memoryDialog.setVisible(true);
      this.main.memoryDialog.toFront();
   }

   public MenuMemoryManagerListener(Main mainApp) {
      this.main = mainApp;
   }
}
