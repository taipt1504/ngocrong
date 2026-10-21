package org.microemu.app.ui.swing;

import javax.swing.JTextField;

public class MIDletUrlPanel extends SwingDialogPanel {
   public JTextField jadUrlField = new JTextField(50);

   @Override
   public void showNotify() {
      this.jadUrlField.setText("");
   }

   public MIDletUrlPanel() {
      this.add(this.jadUrlField);
   }

   public String getText() {
      return this.jadUrlField.getText();
   }
}
