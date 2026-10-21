package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.Config;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.SwingLogConsoleDialog;
import org.microemu.device.impl.Rectangle;

public final class MenuLogConsoleListener implements ActionListener {
   public final Main main;

   public MenuLogConsoleListener(Main mainFrame) {
      this.main = mainFrame;
   }

   @Override
   public final void actionPerformed(ActionEvent e) {
      if (Main.getLogConsoleDialog(this.main) == null) {
         Main.setLogConsoleDialog(this.main, new SwingLogConsoleDialog(this.main, Main.getLogQueueAppender(this.main)));
         Main.getLogConsoleDialog(this.main).addWindowListener(new MainLogConsoleCloseListener(this));
         Main.getLogConsoleDialog(this.main).pack();
         Main.getLogConsoleDialog(this.main).setFocusableWindowState(false);
         Rectangle rectangle = Config.getWindow("logConsole", new Rectangle(0, 0, 640, 320));
         Main.getLogConsoleDialog(this.main).setBounds(rectangle.x, rectangle.y, rectangle.width, rectangle.height);
      }

      Main.getLogConsoleDialog(this.main).setVisible(!Main.getLogConsoleDialog(this.main).isVisible());
   }
}
