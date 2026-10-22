package nro.ui;

import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.map.TileMap;
import nro.model.Char;
import nro.screen.GameScr;
import nro.util.MyVector;
import nro.util.mSystem;

public final class PopUp {
   public static MyVector vPopups = new MyVector("vPopups");
   public static Image imgPopup2;
   public static Image goc;
   public static Image imgPopup;
   public static Image imgPopUp2;
   public int sayWidth = 100;
   public boolean isWayPoint = false;
   public int countShow = 0;
   public boolean isPaint = true;
   public boolean isHide = false;
   public String[] says;
   public int sayRun;
   public int cx;
   public int cy;
   public int cw;
   public int ch;
   public Command command;
   public int timeDelay;

   public static void updateAll() {
      for (int i = 0; i < vPopups.size(); i++) {
         PopUp popup = (PopUp)vPopups.elementAt(i);
         if (Char.myCharz().taskMaint != null && Char.myCharz().taskMaint.taskId == 0) {
            if (popup.cx + popup.cw >= GameScr.cmx
               && popup.cx <= GameCanvas.w + GameScr.cmx
               && popup.cy + popup.ch >= GameScr.cmy
               && popup.cy <= GameCanvas.h + GameScr.cmy) {
               popup.isHide = false;
            } else {
               popup.isHide = true;
            }
         }

         if (Char.myCharz().taskMaint == null || Char.myCharz().taskMaint != null && Char.myCharz().taskMaint.taskId != 0) {
            if (popup.cx + popup.cw / 2 >= Char.myCharz().cx - 100
               && popup.cx + popup.cw / 2 <= Char.myCharz().cx + 100
               && popup.cy + popup.ch >= GameScr.cmy
               && popup.cy <= GameCanvas.h + GameScr.cmy) {
               popup.isHide = false;
            } else {
               popup.isHide = true;
            }
         }

         if (popup.timeDelay > 0) {
            popup.timeDelay--;
            if (popup.timeDelay == 0 && popup.command != null) {
               popup.command.performAction();
            }
         }

         if (popup.isWayPoint) {
            if (Char.myCharz().taskMaint != null) {
               if (Char.myCharz().taskMaint.taskId == 0) {
                  if (Char.myCharz().taskMaint.index == 0) {
                     popup.isPaint = false;
                  }

                  if (Char.myCharz().taskMaint.index == 1) {
                     popup.isPaint = true;
                  }

                  if (Char.myCharz().taskMaint.index > 1 && Char.myCharz().taskMaint.index < 6) {
                     popup.isPaint = false;
                  }
               } else if (!popup.isPaint) {
                  popup.countShow++;
                  if (popup.countShow == 50) {
                     popup.isPaint = true;
                  }
               }
            } else if (!popup.isPaint) {
               Hint.isShow = false;
               popup.countShow++;
               if (popup.countShow == 50) {
                  popup.isPaint = true;
                  Hint.isShow = true;
               }
            }
         }
      }
   }

   public static void paintPopUp(mGraphics g, int x, int y, int w, int h, int color, boolean isButton) {
      if (!isButton) {
         g.setColor(0);
         g.fillRect(x + 6, y, w - 14 + 1, h);
         g.fillRect(x, y + 6, w, h - 12 + 1);
         g.setColor(color);
         g.fillRect(x + 6, y + 1, w - 12, h - 2);
         g.fillRect(x + 1, y + 6, w - 2, h - 12);
         g.drawRegion(goc, 0, 0, 7, 6, 0, x, y, 0);
         g.drawRegion(goc, 0, 0, 7, 6, 2, x + w - 7, y, 0);
         g.drawRegion(goc, 0, 0, 7, 6, 6, x, y + h - 7, 0);
         g.drawRegion(goc, 0, 0, 7, 6, 3, x + w - 7, y + h - 6, 0);
      } else {
         Image image = color == 1 ? imgPopup2 : imgPopup;
         g.drawRegion(image, 0, 0, 10, 10, 0, x, y, 0);
         g.drawRegion(image, 0, 20, 10, 10, 0, x + w - 10, y, 0);
         g.drawRegion(image, 0, 50, 10, 10, 0, x, y + h - 10, 0);
         g.drawRegion(image, 0, 70, 10, 10, 0, x + w - 10, y + h - 10, 0);
         int i = (w - 20) % 10 == 0 ? (w - 20) / 10 : (w - 20) / 10 + 1;
         int j = (h - 20) % 10 == 0 ? (h - 20) / 10 : (h - 20) / 10 + 1;

         for (int k = 0; k < i; k++) {
            g.drawRegion(image, 0, 10, 10, 10, 0, x + 10 + k * 10, y, 0);
         }

         for (int l = 0; l < j; l++) {
            g.drawRegion(image, 0, 30, 10, 10, 0, x, y + 10 + l * 10, 0);
         }

         for (int i1 = 0; i1 < i; i1++) {
            g.drawRegion(image, 0, 60, 10, 10, 0, x + 10 + i1 * 10, y + h - 10, 0);
         }

         for (int j1 = 0; j1 < j; j1++) {
            g.drawRegion(image, 0, 40, 10, 10, 0, x + w - 10, y + 10 + j1 * 10, 0);
         }

         g.setColor(color == 1 ? 12052656 : 16770503);
         g.fillRect(x + 10, y + 10, w - 20, h - 20);
      }
   }

   public PopUp(String text, int x, int y) {
      if (text.length() < 10) {
         this.sayWidth = 60;
      }

      if (GameCanvas.w == 128) {
         this.sayWidth = 128;
      }

      this.says = mFont.tahoma_7b_dark.splitFontArray(text, this.sayWidth - 10);
      this.sayRun = 7;
      this.cx = x - this.sayWidth / 2 - 1;
      this.cy = y - 15 + this.sayRun - this.says.length * 12 - 10;
      this.cw = this.sayWidth + 2;
      this.ch = (this.says.length + 1) * 12 + 1;

      while (this.cw % 10 != 0) {
         this.cw++;
      }

      while (this.ch % 10 != 0) {
         this.ch++;
      }

      if (x >= 0 && x <= 24) {
         this.cx = this.cx + this.cw / 2 + 30;
      }

      if (x <= TileMap.tmw * 24 && x >= TileMap.tmw * 24 - 24) {
         this.cx = this.cx - (this.cw / 2 + 6);
      }

      while (this.cx <= 30) {
         this.cx += 2;
      }

      while (this.cx + this.cw >= TileMap.tmw * 24 - 30) {
         this.cx -= 2;
      }
   }

   public final void updateXYWH(String[] info, int x, int y) {
      this.sayWidth = 0;

      for (int i = 0; i < info.length; i++) {
         if (this.sayWidth < mFont.tahoma_7b_dark.getWidth(info[i])) {
            this.sayWidth = mFont.tahoma_7b_dark.getWidth(info[i]);
         }
      }

      this.sayWidth += 20;
      this.says = info;
      this.sayRun = 7;
      this.cx = x - this.sayWidth / 2 - 1;
      this.cy = y - 15 + this.sayRun - this.says.length * 12 - 10;
      this.cw = this.sayWidth + 2;
      this.ch = (this.says.length + 1) * 12 + 1;

      while (this.cw % 10 != 0) {
         this.cw++;
      }

      while (this.ch % 10 != 0) {
         this.ch++;
      }

      if (x >= 0 && x <= 24) {
         this.cx = this.cx + this.cw / 2 + 30;
      }

      if (x <= TileMap.tmw * 24 && x >= TileMap.tmw * 24 - 24) {
         this.cx = this.cx - (this.cw / 2 + 6);
      }

      while (this.cx <= 30) {
         this.cx += 2;
      }

      while (this.cx + this.cw >= TileMap.tmw * 24 - 30) {
         this.cx -= 2;
      }
   }

   public static void paintAll(mGraphics g) {
      for (int i = 0; i < vPopups.size(); i++) {
         PopUp popup = (PopUp)vPopups.elementAt(i);
         mGraphics mgraphics = g;
         PopUp popup1 = popup;
         if (popup.isPaint && popup1.says != null && ChatPopup.currChatPopup == null && !popup1.isHide) {
            if (mSystem.clientType == 1) {
               int j = popup1.cx;
               int k = popup1.cy - GameCanvas.transY;
               g.setClip(j, k, popup1.cw, popup1.ch);
               g.drawImage(imgPopUp2, j, k, 0);
               if (popup1.cw > 70) {
                  g.drawImage(imgPopUp2, j + 70, k, 0);
               }

               if (popup1.ch > 30) {
                  g.drawImage(imgPopUp2, j, k + 30, 0);
                  if (popup1.cw > 70) {
                     g.drawImage(imgPopUp2, j + 70, k + 30, 0);
                  }
               }

               g.setClip(GameScr.cmx, GameScr.cmy, GameCanvas.w, GameCanvas.h);
            } else {
               int l1 = popup1.cy - GameCanvas.transY;
               boolean flag = popup1.timeDelay != 0;
               int l = popup1.ch;
               int i1 = popup1.cw;
               int j1 = l1;
               int k1 = popup1.cx;
               if (flag) {
                  g.fillRect(k1, j1, i1, l, 16777215);
               } else {
                  g.fillRect(k1, j1, i1, l, 0);
               }
            }

            for (int i2 = 0; i2 < popup1.says.length; i2++) {
               (popup1.timeDelay == 0 ? mFont.tahoma_7b_white : mFont.tahoma_7b_green2)
                  .drawString(
                     mgraphics,
                     popup1.says[i2],
                     popup1.cx + popup1.cw / 2,
                     popup1.cy + (popup1.ch / 2 - popup1.says.length * 12 / 2) + i2 * 12 - GameCanvas.transY,
                     2
                  );
            }
         }
      }
   }

   public final void doClick(int index) {
      this.timeDelay = 10;
   }

   public static void loadBg() {
      if (goc == null) {
         goc = mSystem.load("/mainImage/myTexture2dbd3.png");
      }

      if (imgPopup == null) {
         imgPopup = mSystem.load("/mainImage/myTexture2dimgPopup.png");
      }

      if (imgPopup2 == null) {
         imgPopup2 = mSystem.load("/mainImage/myTexture2dimgPopup2.png");
      }

      if (imgPopUp2 == null && mSystem.clientType == 1) {
         imgPopUp2 = mSystem.load("/mainImage/portal.png");
      }
   }

   public static void addPopUp(PopUp p) {
      vPopups.addElement(p);
   }
}
