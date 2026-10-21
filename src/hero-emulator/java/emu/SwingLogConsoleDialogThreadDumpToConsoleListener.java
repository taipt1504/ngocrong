package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.ui.swing.SwingLogConsoleDialog;
import org.microemu.log.Logger;

public final class SwingLogConsoleDialogThreadDumpToConsoleListener implements ActionListener {
   @Override
   public final void actionPerformed(ActionEvent event) {
      Logger.threadDumpToConsole();
   }

   public SwingLogConsoleDialogThreadDumpToConsoleListener(SwingLogConsoleDialog dialog) {
   }
}
