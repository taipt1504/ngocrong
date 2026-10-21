package org.microemu.device.j2se.ui;

import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.List;
import org.microemu.device.impl.ui.DisplayableImplUI;
import org.microemu.device.ui.ListUI;

public class J2SEListUI extends DisplayableImplUI implements ListUI {
   @Override
   public String getString(int elementNum) {
      return null;
   }

   @Override
   public int append(String stringPart, Image imagePart) {
      return -1;
   }

   @Override
   public int getSelectedIndex() {
      return 0;
   }

   public J2SEListUI(List list) {
      super(list);
   }

   @Override
   public void setSelectCommand(Command command) {
   }
}
