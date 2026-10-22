package org.microemu.device.ui;

import java.util.Vector;
import javax.microedition.lcdui.CommandListener;

public interface DisplayableUI {
   void showNotify();

   void hideNotify();

   Vector getCommandsUI();

   void removeCommandUI(CommandUI cmd);

   void addCommandUI(CommandUI cmd);

   void invalidate();

   void setCommandListener(CommandListener l);
}
