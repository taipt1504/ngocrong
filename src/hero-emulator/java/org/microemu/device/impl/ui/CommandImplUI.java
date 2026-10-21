package org.microemu.device.impl.ui;

import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Image;
import org.microemu.device.ui.CommandUI;

public class CommandImplUI implements CommandUI {
   public Command command;

   public CommandImplUI(Command cmd) {
      this.command = cmd;
   }

   @Override
   public void setImage(Image image) {
   }

   @Override
   public Command getCommand() {
      return this.command;
   }
}
