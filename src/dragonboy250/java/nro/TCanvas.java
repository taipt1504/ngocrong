package nro;

import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import nro.gfx.mGraphics;
import nro.mod.TaiptMod;

public abstract class TCanvas extends Canvas implements Runnable {
   public static boolean bRun;

   public final void pointerPressed(int x, int y) {
      x /= mGraphics.zoomLevel;
      y /= mGraphics.zoomLevel;
      this.onPress(x, y);
   }

   public void run() {
      try {
         Thread.sleep(100L);
      } catch (Exception exception1) {
      }

      bRun = true;

      while (bRun) {
         long i = System.currentTimeMillis();
         this.update();
         this.repaint();
         this.serviceRepaints();
         long j = System.currentTimeMillis() - i;

         try {
            long k = TaiptMod.gameSpeedDelay - j;
            if (k > 0L) {
               Thread.sleep(k);
            } else {
               Thread.sleep(2L);
            }
         } catch (Exception exception) {
         }
      }
   }

   public int getHeight() {
      return super.getHeight();
   }

   public abstract void onRelease(int x, int y);

   public final int getHeightz() {
      int i;
      return (i = super.getHeight()) / mGraphics.zoomLevel + (i % mGraphics.zoomLevel == 0 ? 0 : 1);
   }

   public final int getWidthz() {
      int i;
      return (i = super.getWidth()) / mGraphics.zoomLevel + (i % mGraphics.zoomLevel == 0 ? 0 : 1);
   }

   public abstract void update();

   public final void pointerDragged(int x, int y) {
      x /= mGraphics.zoomLevel;
      y /= mGraphics.zoomLevel;
      this.onDrag(x, y);
   }

   public abstract void onDrag(int x, int y);

   public abstract void onPress(int x, int y);

   public int getWidth() {
      return super.getWidth();
   }

   public static void setCurrentScreen(TaiptMidlet midlet) {
      Display.getDisplay(midlet).setCurrent(GameCanvas.instance);
   }

   public final void pointerReleased(int x, int y) {
      x /= mGraphics.zoomLevel;
      y /= mGraphics.zoomLevel;
      this.onRelease(x, y);
   }

   public TCanvas() {
      this.setFullScreenMode(true);
      int i = super.getWidth();
      int j = super.getHeight();
      int k = i;
      if (i * j >= 2073600) {
         mGraphics.zoomLevel = 1;
      } else if (k * j >= 691200) {
         mGraphics.zoomLevel = 1;
      } else if (k * j > 153600) {
         mGraphics.zoomLevel = 1;
      } else {
         mGraphics.zoomLevel = 1;
      }
   }
}
