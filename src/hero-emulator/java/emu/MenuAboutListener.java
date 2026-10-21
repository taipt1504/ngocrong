package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.SwingAboutDialog;
import org.microemu.app.ui.swing.SwingDialogWindow;

public final class MenuAboutListener implements ActionListener {
   public Main main;

   public MenuAboutListener(Main mainFrame) {
      this.main = mainFrame;
   }

   @Override
   public final void actionPerformed(ActionEvent event) {
      try {
         SwingDialogWindow.show(this.main, "About", new SwingAboutDialog(), false);
      } catch (Throwable throwable) {
         throw new RuntimeException(throwable);
      }
   }
}
