package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.microedition.lcdui.Displayable;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.capture.AnimatedGifEncoder;
import org.microemu.app.util.SafeSecurityManager;
import org.microemu.device.impl.Rectangle;

public final class MainExitListener implements ActionListener {
   public Main this$0;

   public MainExitListener(Main mainFrame) {
      this.this$0 = mainFrame;
   }

   @Override
   public final void actionPerformed(ActionEvent event) {
      synchronized (this.this$0) {
         if (Main.getEncoder(this.this$0) != null) {
            Main.getEncoder(this.this$0).finish();
            Main.setEncoder(this.this$0, (AnimatedGifEncoder)null);
         }
      }

      if (Main.getLogConsoleDialog(this.this$0) != null) {
         Config.setWindow(
            "logConsole",
            new Rectangle(
               Main.getLogConsoleDialog(this.this$0).getX(),
               Main.getLogConsoleDialog(this.this$0).getY(),
               Main.getLogConsoleDialog(this.this$0).getWidth(),
               Main.getLogConsoleDialog(this.this$0).getHeight()
            ),
            Main.getLogConsoleDialog(this.this$0).isVisible()
         );
      }

      if (Main.getRecordStoreManagerDialog(this.this$0) != null) {
         Config.setWindow(
            "recordStoreManager",
            new Rectangle(
               Main.getRecordStoreManagerDialog(this.this$0).getX(),
               Main.getRecordStoreManagerDialog(this.this$0).getY(),
               Main.getRecordStoreManagerDialog(this.this$0).getWidth(),
               Main.getRecordStoreManagerDialog(this.this$0).getHeight()
            ),
            Main.getRecordStoreManagerDialog(this.this$0).isVisible()
         );
      }

      if (Main.getScaledDisplayFrame(this.this$0) != null) {
         Config.setWindow(
            "scaledDisplay", new Rectangle(Main.getScaledDisplayFrame(this.this$0).getX(), Main.getScaledDisplayFrame(this.this$0).getY(), 0, 0), false
         );
      }

      Config.setAutoSleepEnabled(Displayable.enableAutoSleep);
      if (this.this$0 != null && this.this$0.getWidth() > 200 && this.this$0.getHeight() > 200 && (this.this$0.getExtendedState() & 1) == 0) {
         Config.setWindow("main", new Rectangle(this.this$0.getX(), this.this$0.getY(), this.this$0.getWidth(), this.this$0.getHeight()), true);
      }

      SafeSecurityManager.setAllowExit(true);
      System.exit(0);
   }
}
