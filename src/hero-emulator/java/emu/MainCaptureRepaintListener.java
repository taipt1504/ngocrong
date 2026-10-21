package emu;

import java.awt.image.BufferedImage;
import org.microemu.app.Main;
import org.microemu.app.ui.DisplayRepaintListener;
import org.microemu.device.MutableImage;
import org.microemu.device.j2se.J2SEMutableImage;

public final class MainCaptureRepaintListener implements DisplayRepaintListener {
   public MainStartCaptureListener startCaptureListener;
   public long lastFrameTime;

   @Override
   public final void repaintInvoked(MutableImage mutableImage) {
      synchronized (this.startCaptureListener.main) {
         if (Main.getEncoder(this.startCaptureListener.main) != null) {
            if (this.lastFrameTime == 0L) {
               this.lastFrameTime = System.currentTimeMillis();
            } else {
               long i = System.currentTimeMillis();
               Main.getEncoder(this.startCaptureListener.main).setDelay((int)(i - this.lastFrameTime));
               this.lastFrameTime = i;
            }

            Main.getEncoder(this.startCaptureListener.main).addFrame((BufferedImage)((J2SEMutableImage)mutableImage).getImage());
         }
      }
   }

   public MainCaptureRepaintListener(MainStartCaptureListener captureListener) {
      this.startCaptureListener = captureListener;
      this.lastFrameTime = 0L;
   }
}
