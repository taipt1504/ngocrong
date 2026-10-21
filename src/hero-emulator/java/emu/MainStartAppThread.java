package emu;

import org.microemu.MIDletBridge;
import org.microemu.applet.Main;

public final class MainStartAppThread extends Thread {
   public final Main main;

   @Override
   public final void run() {
      MIDletBridge.getMIDletAccess(Main.getMidlet(this.main)).startApp();
   }

   public MainStartAppThread(Main mainApp, String threadName) {
      super(threadName);
      this.main = mainApp;
   }
}
