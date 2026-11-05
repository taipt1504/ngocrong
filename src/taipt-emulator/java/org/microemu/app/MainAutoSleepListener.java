package org.microemu.app;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.SwingUtilities;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import org.microemu.MIDletBridge;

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
      } else if (this.main != null) {
         // Turning it on puts every tab to sleep now (it used to only restart the 5 min idle clock); a key or a
         // click wakes them, and after that the idle clock (Main.autoSleepTimer) puts them back to sleep.
         // Later, once this menu click has finished.
         SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
               if (Displayable.enableAutoSleep) {
                  MainAutoSleepListener.this.main.enterSleepMode();
               }
            }
         });
      }
   }

   public MainAutoSleepListener(Main mainFrame) {
      this.main = mainFrame;
   }
}
