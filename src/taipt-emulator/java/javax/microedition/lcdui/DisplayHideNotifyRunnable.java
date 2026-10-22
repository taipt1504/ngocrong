package javax.microedition.lcdui;

public final class DisplayHideNotifyRunnable implements Runnable {
   public DisplayShowNotifyRunnable showNotifyRunnable;
   public Displayable displayable;

   public DisplayHideNotifyRunnable(DisplayShowNotifyRunnable showRunnable) {
      this.showNotifyRunnable = showRunnable;
      this.displayable = Display.access$000(this.showNotifyRunnable.display);
   }

   @Override
   public final void run() {
      this.displayable.hideNotify(this.showNotifyRunnable.display);
   }
}
