package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JCheckBoxMenuItem;
import org.microemu.app.Config;
import org.microemu.app.ui.swing.SwingLogConsoleDialog;
import org.microemu.log.Logger;

public final class MenuRecordLocationListener implements ActionListener {
   public final JCheckBoxMenuItem menuItem;

   @Override
   public final void actionPerformed(ActionEvent event) {
      Logger.setLocationEnabled(this.menuItem.getState());
      Config.setLogConsoleLocationEnabled(this.menuItem.getState());
   }

   public MenuRecordLocationListener(SwingLogConsoleDialog consoleDialog, JCheckBoxMenuItem item) {
      this.menuItem = item;
   }
}
