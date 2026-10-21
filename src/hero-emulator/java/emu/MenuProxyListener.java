package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.Main;
import org.microemu.app.ui.swing.ProxyDialog;

public final class MenuProxyListener implements ActionListener {
   public Main main;

   @Override
   public final void actionPerformed(ActionEvent event) {
      if (this.main.proxyDialog == null) {
         this.main.proxyDialog = new ProxyDialog(this.main);
      }

      this.main.proxyDialog.setVisible(true);
      this.main.proxyDialog.toFront();
   }

   public MenuProxyListener(Main mainFrame) {
      this.main = mainFrame;
   }
}
