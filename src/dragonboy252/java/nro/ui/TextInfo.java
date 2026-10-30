package nro.ui;

import nro.GameCanvas;
import nro.gfx.mFont;
import nro.gfx.mGraphics;

public final class TextInfo {
   public static String lastString = "";
   public static int tx;
   public static boolean isBack;
   public static int dx;
   public static int wStr;

   public static void paint(mGraphics g, String str, int x, int y, int w, int h, mFont f) {
      if (wStr != f.getWidth(str) || !lastString.equals(str)) {
         lastString = str;
         dx = 0;
         wStr = f.getWidth(str);
         isBack = false;
         tx = 0;
      }

      g.setClip(x, y, w, h);
      if (wStr > w) {
         f.drawString(g, str, x - dx, y, 0);
      } else {
         f.drawString(g, str, x + w / 2, y, 2);
      }

      GameCanvas.resetTrans(g);
      if (wStr > w) {
         if (!isBack) {
            if (++tx > 50 && ++dx >= wStr) {
               tx = 0;
               dx = -w + 30;
               isBack = true;
               return;
            }
         } else {
            if (dx < 0) {
               int i = w + dx >> 1;
               dx += i;
            }

            if (dx > 0) {
               dx = 0;
            }

            if (dx == 0 && ++tx == 50) {
               tx = 0;
               isBack = false;
            }
         }
      }
   }

   public static void reset() {
      dx = 0;
      tx = 0;
      isBack = false;
   }
}
