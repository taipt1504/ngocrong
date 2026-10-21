package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import org.microemu.MIDletBridge;
import org.microemu.app.Config;
import org.microemu.app.Main;

public final class MainAutoSleepListener implements ActionListener {
   public Main main;

   @Override
   public final void actionPerformed(ActionEvent e) {
      boolean flag = Main.getMenuMIDletNetworkConnection(this.main).getState();
      Displayable.enableAutoSleep = flag;
      Config.setAutoSleepEnabled(flag);
      if (!flag) {
         if (this.main != null && this.main.isSleeping()) {
            this.main.wakeUpFromSleep();
         }

         Displayable displayable;
         if (MIDletBridge.getCurrentMIDlet() != null
            && (displayable = Display.getDisplay(MIDletBridge.getCurrentMIDlet()).getCurrent()) instanceof AutoSleepCanvas) {
            ((AutoSleepCanvas)displayable).keyPressed(92);
         }
      } else {
         if (this.main != null) {
            this.main.recordUserActivity();
         }

         Displayable.timeClick = System.currentTimeMillis();
      }
   }

   public MainAutoSleepListener(Main mainFrame) {
      this.main = mainFrame;
   }
}
