package emu;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import org.microemu.app.Main;

public final class MainRecordStoreManagerCloseListener extends WindowAdapter {
   public MenuRecordStoreManagerListener menuListener;

   @Override
   public final void windowClosing(WindowEvent event) {
      Main.getMenuRecordStoreManager(this.menuListener.instance).setState(false);
   }

   public MainRecordStoreManagerCloseListener(MenuRecordStoreManagerListener listener) {
      this.menuListener = listener;
   }
}
