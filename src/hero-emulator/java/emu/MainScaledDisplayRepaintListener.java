package emu;

import org.microemu.app.Main;
import org.microemu.app.ui.DisplayRepaintListener;
import org.microemu.device.MutableImage;

public final class MainScaledDisplayRepaintListener implements DisplayRepaintListener {
   public MenuScaledDisplayListener scaledDisplayListener;
   public int scale;

   public MainScaledDisplayRepaintListener(MenuScaledDisplayListener listener, int scaleFactor) {
      this.scaledDisplayListener = listener;
      this.scale = scaleFactor;
   }

   @Override
   public final void repaintInvoked(MutableImage image) {
      MenuScaledDisplayListener.accessUpdateScaledImage(this.scaledDisplayListener, this.scale, Main.getScaledDisplayFrame(this.scaledDisplayListener.main));
      Main.getScaledDisplayFrame(this.scaledDisplayListener.main).validate();
   }
}
