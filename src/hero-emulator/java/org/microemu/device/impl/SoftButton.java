package org.microemu.device.impl;

import javax.microedition.lcdui.Command;

public interface SoftButton {
   int TYPE_ICON = 2;
   int TYPE_COMMAND = 1;

   boolean isVisible();

   void setVisible(boolean state);

   Rectangle getPaintable();

   boolean preferredCommandType(Command cmd);

   void setPressed(boolean state);

   String getName();

   int getType();

   Command getCommand();

   void setCommand(Command cmd);

   boolean isPressed();

   void setPaintable(Rectangle paintableArea);
}
