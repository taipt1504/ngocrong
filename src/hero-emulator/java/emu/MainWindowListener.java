package emu;

import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import org.microemu.MIDletBridge;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.device.impl.Rectangle;

public final class MainWindowListener extends WindowAdapter {
   public Main main;

   @Override
   public final void windowDeiconified(WindowEvent event) {
      MIDletBridge.getMIDletAccess(MIDletBridge.getCurrentMIDlet()).startApp();
   }

   @Override
   public final void windowIconified(WindowEvent event) {
      MIDletBridge.getMIDletAccess(MIDletBridge.getCurrentMIDlet()).pauseApp();
   }

   @Override
   public final void windowClosing(WindowEvent event) {
      if (this.main != null && this.main.getWidth() > 200 && this.main.getHeight() > 200 && (this.main.getExtendedState() & 1) == 0) {
         Config.setWindow("main", new Rectangle(this.main.getX(), this.main.getY(), this.main.getWidth(), this.main.getHeight()), true);
      }

      Main.getMenuExitListener(this.main).actionPerformed((ActionEvent)null);
   }

   public MainWindowListener(Main mainWindow) {
      this.main = mainWindow;
   }
}
