package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.ui.swing.SwingLogConsoleDialog;

public final class MenuClearListener implements ActionListener {
   public final SwingLogConsoleDialog dialog;

   @Override
   public final void actionPerformed(ActionEvent event) {
      SwingLogConsoleDialog.getLogArea(this.dialog).setText("");
   }

   public MenuClearListener(SwingLogConsoleDialog consoleDialog) {
      this.dialog = consoleDialog;
   }
}
