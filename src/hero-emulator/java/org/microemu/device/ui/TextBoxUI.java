package org.microemu.device.ui;

public interface TextBoxUI extends DisplayableUI {
   String getString();

   void setString(String newText);

   int getCaretPosition();
}
