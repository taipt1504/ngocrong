package nro.ui;

import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.screen.GameScr;
import nro.screen.mScreen;
import nro.util.StaticObj;
import nro.util.mSystem;

public final class Paint {
   public static int COLORBACKGROUND = 15787715;
   public static Image[] goc = new Image[6];
   public static int hTab;
   public static int lenCaption;

   public static void paintFrameSimple(int x, int y, int w, int h, mGraphics g) {
      g.setColor(6702080);
      g.fillRect(x, y, w, h);
      g.setColor(14338484);
      g.fillRect(x + 1, y + 1, w - 2, h - 2);
   }

   public Paint() {
      int[] aint = new int[]{15970400, -844109861, 2250052, 16374659, 15906669, 12931125, 3108954};
   }

   static {
      for (int i = 0; i < goc.length; i++) {
         goc[i] = mSystem.load("/mainImage/myTexture2dgoc" + (i + 1) + ".png");
      }

      hTab = 24;
      lenCaption = 0;
      mSystem.load("/mainImage/myTexture2dcheck.png");
   }

   public final void paintCmdBar(mGraphics g, int x, int y, int w, int h, String[] str) {
      paintFrame(x, y, w, 69, g);
      y = y + 20 - mFont.tahoma_8b.getWidth();
      h = 0;

      for (int i = y; h < str.length; i += mFont.tahoma_8b.getWidth()) {
         mFont.tahoma_8b.drawString(g, str[h], x + w / 2, i, 2);
         h++;
      }
   }

   public static void paintFrame(int x, int y, int w, int h, mGraphics g) {
      g.setColor(13524492);
      g.drawRect(x + 6, y, w - 12, h);
      g.drawRect(x, y + 6, w, h - 12);
      g.drawRect(x + 7, y + 1, w - 14, h - 2);
      g.drawRect(x + 1, y + 7, w - 2, h - 14);
      g.setColor(14338484);
      g.fillRect(x + 8, y + 2, w - 16, h - 3);
      g.fillRect(x + 2, y + 8, w - 3, h - 14);
      g.drawImage(GameCanvas.imgBorder[2], x, y, 20);
      g.drawRegion(GameCanvas.imgBorder[2], 0, 0, 16, 16, 2, x + w + 1, y, StaticObj.TOP_RIGHT);
      g.drawRegion(GameCanvas.imgBorder[2], 0, 0, 16, 16, 1, x, y + h + 1, StaticObj.BOTTOM_LEFT);
      g.drawRegion(GameCanvas.imgBorder[2], 0, 0, 16, 16, 3, x + w + 1, y + h + 1, StaticObj.BOTTOM_RIGHT);
   }

   public static void paintCmdBar(int x, int y, int w, int h, mGraphics g) {
      g.setColor(9340251);
      g.drawRect(x + 18, y, (w - 36) / 2 - 32, h);
      g.drawRect(x + 18 + (w - 36) / 2 + 32, y, (w - 36) / 2 - 22, h);
      g.drawRect(x, y + 8, w, h - 17);
      g.setColor(COLORBACKGROUND);
      g.fillRect(x + 18, y + 3, (w - 36) / 2 - 32, h - 4);
      g.fillRect(x + 18 + (w - 36) / 2 + 31, y + 3, (w - 38) / 2 - 22, h - 4);
      g.fillRect(x + 1, y + 6, w - 1, h - 11);
      g.setColor(14667919);
      g.fillRect(x + 18, y + 1, (w - 36) / 2 - 32, 2);
      g.fillRect(x + 18 + (w - 36) / 2 + 32, y + 1, (w - 36) / 2 - 12, 2);
      g.fillRect(x + 18, y + h - 2, (w - 36) / 2 - 31, 2);
      g.fillRect(x + 18 + (w - 36) / 2 + 32, y + h - 2, (w - 36) / 2 - 31, 2);
      g.fillRect(x + 1, y + 11, 2, h - 18);
      g.fillRect(x + w - 2, y + 11, 2, h - 18);
      g.drawImage(goc[0], x - 3, y - 2, 20);
      g.drawImage(goc[2], x + w + 3, y - 2, StaticObj.TOP_RIGHT);
      g.drawImage(goc[1], x - 3, y + h + 3, StaticObj.BOTTOM_LEFT);
      g.drawImage(goc[3], x + w + 4, y + h + 2, StaticObj.BOTTOM_RIGHT);
      g.drawImage(goc[4], x + w / 2, y, StaticObj.TOP_CENTER);
      g.drawImage(goc[5], x + w / 2, y + h + 1, StaticObj.BOTTOM_HCENTER);
   }

   public static void paintCmdBar(mGraphics g, Command left, Command center, Command right) {
      boolean flag = GameCanvas.isTouch;
      mFont mfont = mFont.tahoma_7b_dark;
      if (left != null && (lenCaption = mfont.getWidth(left.caption)) > 0) {
         if (left.x >= 0 && left.y > 0) {
            left.paint(g);
         } else {
            g.drawImage(mScreen.keyTouch == 0 ? GameScr.imgLbtnFocus : GameScr.imgLbtn, 1, GameCanvas.h - mScreen.cmdH - 1, 0);
            mfont.drawString(g, left.caption, 35, GameCanvas.h - mScreen.cmdH + 3 + 3, 2);
         }
      }

      if (center != null && (lenCaption = mfont.getWidth(center.caption)) > 0) {
         if (center.x > 0 && center.y > 0) {
            center.paint(g);
         } else {
            g.drawImage(mScreen.keyTouch == 1 ? GameScr.imgLbtnFocus : GameScr.imgLbtn, GameCanvas.hw - 35, GameCanvas.h - mScreen.cmdH - 1, 0);
            mfont.drawString(g, center.caption, GameCanvas.hw, GameCanvas.h - mScreen.cmdH + 3 + 3, 2);
         }
      }

      if (right != null && (lenCaption = mfont.getWidth(right.caption)) > 0) {
         if (right.x > 0 && right.y > 0) {
            right.paint(g);
            return;
         }

         g.drawImage(mScreen.keyTouch == 2 ? GameScr.imgLbtnFocus : GameScr.imgLbtn, GameCanvas.w - 71, GameCanvas.h - mScreen.cmdH - 1, 0);
         mfont.drawString(g, right.caption, GameCanvas.w - 35, GameCanvas.h - mScreen.cmdH + 3 + 3, 2);
      }
   }
}
