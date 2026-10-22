package org.microemu.app.ui.swing;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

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
