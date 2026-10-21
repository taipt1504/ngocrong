package emu;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import org.microemu.app.ui.swing.SwingDialogPanel;

public final class SwingDialogWindowCloseListener extends WindowAdapter {
   public final SwingDialogPanel panel;

   public SwingDialogWindowCloseListener(SwingDialogPanel dialogPanel) {
      this.panel = dialogPanel;
   }

   @Override
   public final void windowClosing(WindowEvent e) {
      this.panel.state = false;
      this.panel.hideNotify();
   }
}
