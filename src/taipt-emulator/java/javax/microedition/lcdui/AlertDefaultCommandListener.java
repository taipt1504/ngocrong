package javax.microedition.lcdui;

public final class AlertDefaultCommandListener implements CommandListener {
   @Override
   public final void commandAction(Command command, Displayable displayable) {
      ((Alert)displayable).currentDisplay.setCurrent(Alert.nextDisplayable);
   }
}
