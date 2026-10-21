package emu;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import org.microemu.app.Main;

public final class MainLogConsoleCloseListener extends WindowAdapter {
   public MenuLogConsoleListener menuListener;

   @Override
   public final void windowClosing(WindowEvent e) {
      Main.getMenuLogConsole(this.menuListener.main).setState(false);
   }

   public MainLogConsoleCloseListener(MenuLogConsoleListener listener) {
      this.menuListener = listener;
   }
}
