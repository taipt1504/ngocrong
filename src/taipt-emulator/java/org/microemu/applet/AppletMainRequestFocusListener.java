package org.microemu.applet;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public final class AppletMainRequestFocusListener implements ActionListener {
   public final Main main;

   public AppletMainRequestFocusListener(Main mainApp) {
      this.main = mainApp;
   }

   @Override
   public final void actionPerformed(ActionEvent event) {
      Main.getDevicePanel(this.main).requestFocus();
   }
}
