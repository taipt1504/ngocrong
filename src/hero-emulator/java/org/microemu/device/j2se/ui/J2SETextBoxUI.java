package org.microemu.device.j2se.ui;

import javax.microedition.lcdui.TextBox;
import org.microemu.device.impl.ui.DisplayableImplUI;
import org.microemu.device.ui.TextBoxUI;

public class J2SETextBoxUI extends DisplayableImplUI implements TextBoxUI {
   public String text;

   @Override
   public void setString(String newText) {
      this.text = newText;
   }

   public J2SETextBoxUI(TextBox textBox) {
      super(textBox);
   }

   @Override
   public int getCaretPosition() {
      return -1;
   }

   @Override
   public String getString() {
      return this.text;
   }
}
