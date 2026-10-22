package org.microemu.app.ui.swing;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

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
