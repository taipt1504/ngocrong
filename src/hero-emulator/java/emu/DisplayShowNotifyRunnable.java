package emu;

import javax.microedition.lcdui.Alert;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import org.microemu.device.ui.EventDispatcher;
import org.microemu.device.ui.HideNotifyEvent;

public final class DisplayShowNotifyRunnable implements Runnable {
   public final Display display;
   public Displayable nextDisplayable;

   @Override
   public final void run() {
      if (Display.access$000(this.display) != null) {
         EventDispatcher eventdispatcher = Display.access$100(this.display);
         EventDispatcher eventdispatcher1 = Display.access$100(this.display);
         eventdispatcher1.getClass();
         eventdispatcher.put(new HideNotifyEvent(eventdispatcher1, new DisplayHideNotifyRunnable(this)));
      }

      if (this.nextDisplayable instanceof Alert) {
         this.display.setCurrent((Alert)this.nextDisplayable, Display.access$000(this.display));
      } else {
         this.nextDisplayable.showNotify(this.display);
         Display.access$002(this.display, this.nextDisplayable);
         this.display.setScrollUp(false);
         this.display.setScrollDown(false);
         this.nextDisplayable.repaint();
      }
   }

   public DisplayShowNotifyRunnable(Display targetDisplay, Displayable displayable) {
      this.display = targetDisplay;
      this.nextDisplayable = displayable;
   }
}
