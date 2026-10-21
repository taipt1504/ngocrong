package emu;

import java.util.TimerTask;
import javax.microedition.lcdui.Display;

public final class Display_RunnableWrapper extends TimerTask {
   public Display display;
   public final Runnable runnable;

   @Override
   public final void run() {
      Display.access$100(this.display).put(this.runnable);
   }

   public Display_RunnableWrapper(Display targetDisplay, Runnable task) {
      this.display = targetDisplay;
      this.runnable = task;
   }
}
