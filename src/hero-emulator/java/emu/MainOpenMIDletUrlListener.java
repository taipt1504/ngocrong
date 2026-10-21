package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.Common;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.MIDletUrlPanel;
import org.microemu.app.ui.swing.SwingDialogWindow;

public final class MainOpenMIDletUrlListener implements ActionListener {
   public Main main;

   @Override
   public final void actionPerformed(ActionEvent event) {
      if (Main.getMidletUrlPanel(this.main) == null) {
         Main.setMidletUrlPanel(this.main, new MIDletUrlPanel());
      }

      if (SwingDialogWindow.show(this.main, "Enter MIDlet URL:", Main.getMidletUrlPanel(this.main), true)) {
         String s = Main.getMidletUrlPanel(this.main).getText();
         if (this.main.multiScreenPanel != null) {
            this.main.multiScreenPanel.loadGameUrlToActive(s);
         } else {
            try {
               Common.openMIDletUrlSafe(s);
            } catch (Throwable throwable) {
               throw new RuntimeException(throwable);
            }
         }

         if (Main.getRecordStoreManagerDialog(this.main) != null) {
            Main.getRecordStoreManagerDialog(this.main).refresh();
         }
      }
   }

   public MainOpenMIDletUrlListener(Main mainFrame) {
      this.main = mainFrame;
   }
}
