package emu;

import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Ticker;

public final class DisplayTickerPaintTask implements Runnable {
   public Display display;

   public DisplayTickerPaintTask(Display targetDisplay) {
      this.display = targetDisplay;
   }

   public DisplayTickerPaintTask(Display targetDisplay, byte dummy) {
      this(targetDisplay);
   }

   @Override
   public final void run() {
      Ticker ticker;
      if (Display.access$000(this.display) != null && (ticker = Display.access$000(this.display).getTicker()) != null) {
         synchronized (ticker) {
            if (ticker.resetTextPosTo != -1) {
               ticker.textPos = ticker.resetTextPosTo;
               ticker.resetTextPosTo = -1;
            }

            ticker.textPos = ticker.textPos - Ticker.PAINT_MOVE;
         }

         this.display
            .repaint(Display.access$000(this.display), 0, 0, Display.access$000(this.display).getWidth(), Display.access$000(this.display).getHeight());
      }
   }
}
