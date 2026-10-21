package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.Common;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.JMRUMenuActionEvent;
import org.microemu.app.util.MidletURLReference;

public final class MainRecentMIDletListener implements ActionListener {
   public Main main;

   @Override
   public final void actionPerformed(ActionEvent event) {
      if (event instanceof JMRUMenuActionEvent) {
         String s = ((MidletURLReference)((JMRUMenuActionEvent)event).getSourceMRU()).getUrl();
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

   public MainRecentMIDletListener(Main mainFrame) {
      this.main = mainFrame;
   }
}
