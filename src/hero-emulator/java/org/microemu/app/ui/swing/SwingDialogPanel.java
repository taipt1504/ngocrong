package org.microemu.app.ui.swing;

import javax.swing.JButton;
import javax.swing.JPanel;

public class SwingDialogPanel extends JPanel {
   public JButton btOk = new JButton("OK");
   public JButton btCancel = new JButton("Cancel");
   public boolean extra;
   public boolean state;

   public boolean isExtraButtonPressed() {
      return this.extra;
   }

   public void hideNotify() {
   }

   public JButton getExtraButton() {
      return null;
   }

   public void showNotify() {
   }

   public boolean check(boolean okPressed) {
      return true;
   }
}
