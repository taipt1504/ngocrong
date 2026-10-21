package emu;

import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;

public final class DisplayAlertTimeout implements Runnable {
   public Display display;
   public int time;

   public DisplayAlertTimeout(Display ownerDisplay, int timeout) {
      this.display = ownerDisplay;
      this.time = timeout;
   }

   @Override
   public final void run() {
      try {
         Thread.sleep(this.time);
      } catch (InterruptedException interruptedexception) {
         interruptedexception.printStackTrace();
      }

      Displayable displayable;
      Alert alert;
      if ((displayable = Display.access$000(this.display)) != null && displayable instanceof Alert && (alert = (Alert)displayable).time != -2) {
         try {
            alert.getCommandListener().commandAction((Command)alert.getCommands().get(0), alert);
         } catch (Throwable throwable) {
            throw new RuntimeException(throwable);
         }
      }
   }
}
