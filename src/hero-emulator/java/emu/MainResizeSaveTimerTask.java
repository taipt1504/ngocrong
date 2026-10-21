package emu;

import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.device.impl.Rectangle;

public final class MainResizeSaveTimerTask extends MainCountTimerTask {
   public MainComponentResizeListener resizeListener;

   @Override
   public final void run() {
      if (this.counter == this.resizeListener.resizeCount) {
         Config.setDeviceEntryDisplaySize(
            Main.getDeviceEntry(this.resizeListener.main),
            new Rectangle(0, 0, Main.getDevicePanel(this.resizeListener.main).getWidth(), Main.getDevicePanel(this.resizeListener.main).getHeight())
         );
         Main.getStatusBarListener(this.resizeListener.main).statusBarChanged("");
         this.resizeListener.timer.cancel();
         this.resizeListener.timer = null;
      }
   }

   public MainResizeSaveTimerTask(MainComponentResizeListener listener, int count) {
      super(listener.main, count);
      this.resizeListener = listener;
   }
}
