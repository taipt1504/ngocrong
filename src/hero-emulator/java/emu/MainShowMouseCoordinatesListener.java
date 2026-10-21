package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.Main;

public final class MainShowMouseCoordinatesListener implements ActionListener {
   public Main main;

   @Override
   public final void actionPerformed(ActionEvent event) {
      if (this.main.getActiveDisplayComponent() != null) {
         this.main.getActiveDisplayComponent().switchShowMouseCoordinates();
      } else {
         Main.getDevicePanel(this.main).switchShowMouseCoordinates();
      }
   }

   public MainShowMouseCoordinatesListener(Main mainFrame) {
      this.main = mainFrame;
   }
}
