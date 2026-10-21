package emu;

import org.microemu.app.Main;
import org.microemu.app.ui.ResponseInterfaceListener;

public final class MainResponseInterfaceListener implements ResponseInterfaceListener {
   public Main main;

   public MainResponseInterfaceListener(Main mainApp) {
      this.main = mainApp;
   }

   @Override
   public final void stateChanged(boolean state) {
      Main.getMenuOpenMIDletFile(this.main).setEnabled(state);
      Main.getMenuOpenMIDletURL(this.main).setEnabled(state);
      Main.getMenuSelectDevice(this.main).setEnabled(state);
      if (this.main.common.jad.getJarURL() != null) {
         Main.getMenuSaveForWeb(this.main).setEnabled(state);
      } else {
         Main.getMenuSaveForWeb(this.main).setEnabled(false);
      }

      if (state) {
         this.main.updateActiveTitle();
      } else {
         this.main.setTitle(Main.TITLE);
      }
   }
}
