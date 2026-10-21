package emu;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.microemu.app.Main;
import org.microemu.app.capture.AnimatedGifEncoder;

public final class MainStopCaptureListener implements ActionListener {
   public Main main;

   public MainStopCaptureListener(Main mainFrame) {
      this.main = mainFrame;
   }

   @Override
   public final void actionPerformed(ActionEvent event) {
      Main.getMenuStopCapture(this.main).setEnabled(false);
      synchronized (this.main) {
         Main.getEncoder(this.main).finish();
         Main.setEncoder(this.main, (AnimatedGifEncoder)null);
      }

      Main.getMenuStartCapture(this.main).setEnabled(true);
   }
}
