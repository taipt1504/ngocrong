package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JCheckBoxMenuItem;
import org.microemu.app.ui.swing.SwingLogConsoleDialog;
import org.microemu.log.StdOutAppender;

public final class SwingLogConsoleDialogStdOutListener implements ActionListener {
   public final JCheckBoxMenuItem menuStdOut;

   public SwingLogConsoleDialogStdOutListener(SwingLogConsoleDialog dialog, JCheckBoxMenuItem stdOutMenuItem) {
      this.menuStdOut = stdOutMenuItem;
   }

   @Override
   public final void actionPerformed(ActionEvent event) {
      StdOutAppender.enabled = this.menuStdOut.getState();
   }
}
