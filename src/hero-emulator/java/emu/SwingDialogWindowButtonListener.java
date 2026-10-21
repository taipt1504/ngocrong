package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JDialog;
import org.microemu.app.ui.swing.SwingDialogPanel;

public final class SwingDialogWindowButtonListener implements ActionListener {
   public final SwingDialogPanel panel;
   public final JButton extraButton;
   public final JDialog dialog;

   @Override
   public final void actionPerformed(ActionEvent event) {
      Object object = event.getSource();
      this.panel.extra = false;
      if (object != this.panel.btOk && object != this.extraButton) {
         this.panel.state = false;
         this.dialog.setVisible(false);
         this.panel.hideNotify();
      } else if (this.panel.check(true)) {
         if (object == this.extraButton) {
            this.panel.extra = true;
         }

         this.panel.state = true;
         this.dialog.setVisible(false);
         this.panel.hideNotify();
         return;
      }
   }

   public SwingDialogWindowButtonListener(SwingDialogPanel dialogPanel, JButton button, JDialog ownerDialog) {
      this.panel = dialogPanel;
      this.extraButton = button;
      this.dialog = ownerDialog;
   }
}
