package emu;

import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;

public final class AlertDefaultCommandListener implements CommandListener {
   @Override
   public final void commandAction(Command command, Displayable displayable) {
      ((Alert)displayable).currentDisplay.setCurrent(Alert.nextDisplayable);
   }
}
