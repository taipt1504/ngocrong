package org.microemu.app;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.cldc.http.Connection;

public final class MainNetworkConnectionListener implements ActionListener {
   public Main main;

   public MainNetworkConnectionListener(Main mainApp) {
      this.main = mainApp;
   }

   @Override
   public final void actionPerformed(ActionEvent event) {
      Connection.setAllowNetworkConnection(Main.getMenuMIDletNetworkAccess(this.main).getState());
   }
}
