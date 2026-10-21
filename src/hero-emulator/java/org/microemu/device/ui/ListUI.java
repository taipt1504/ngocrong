package org.microemu.device.ui;

import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Image;

public interface ListUI extends DisplayableUI {
   int append(String stringPart, Image imagePart);

   String getString(int elementNum);

   void setSelectCommand(Command command);

   int getSelectedIndex();
}
