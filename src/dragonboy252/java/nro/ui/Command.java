package nro.ui;

import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.gfx.SoundMn;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.model.ItemMap;
import nro.screen.GameScr;
import nro.screen.mScreen;
import nro.util.mResources;
import nro.util.mSystem;

public final class Command {
   public static Image btnleft = mSystem.load("/mainImage/btn0left.png");
   public static Image btnmid = mSystem.load("/mainImage/btn0mid.png");
   public static Image btnrighnt = mSystem.load("/mainImage/btn0right.png");
   public static Image btnleft1 = mSystem.load("/mainImage/btn1left.png");
   public static Image btnmid1 = mSystem.load("/mainImage/btn1mid.png");
   public static Image btnrighnt1 = mSystem.load("/mainImage/btn1right.png");
   public boolean isPlaySoundButton = false;
   public boolean playClickSound = true;
   public int x = 0;
   public int y = 0;
   public int w = mScreen.cmdW;
   public int h = mScreen.cmdH;
   public boolean isFocus = false;
   public String caption2 = "";
   public String caption;
   public int idAction;
   public Image icon;
   public Object p;
   public IActionListener actionListener;
   public Image imgFocus;
   public String[] subCaption;
   public boolean cmdClosePanel;
   public Image img;
   public boolean isNew;

   public final boolean isPointerPressInsideCamera(int cmx, int cmy) {
      this.isFocus = false;
      if (GameCanvas.isPointerHoldIn(this.x, this.y - cmy, this.w, this.h)) {
         if (GameCanvas.isPointerDown) {
            this.isFocus = true;
         }

         if (GameCanvas.isPointerJustRelease) {
            return true;
         }
      }

      return false;
   }

   public Command(String captionText, int actionId, int posX, int posY) {
      this.caption = captionText;
      this.idAction = 0;
      this.x = posX;
      this.y = posY;
   }

   public final void setType() {
      this.w = 160;
   }

   public Command(String captionText, int actionId) {
      this.caption = captionText;
      this.idAction = actionId;
   }

   public static void paintOngMau(Image img0, Image img1, Image img2, int posX, int posY, int size, mGraphics g) {
      for (int b0 = 10; b0 <= size - 20; b0 += 10) {
         g.drawImage(img1, posX + b0, posY, 0);
      }

      int i;
      if ((i = size % 10) > 0) {
         g.drawRegion(img1, 0, 0, i, 24, 0, posX + size - 10 - i, posY, 0);
      }

      g.drawImage(img0, posX, posY, 0);
      g.drawImage(img2, posX + size - 10, posY, 0);
   }

   public Command(String captionText, IActionListener listener, int actionId, Object param, int posX, int posY) {
      this.caption = captionText;
      this.idAction = actionId;
      this.actionListener = listener;
      this.p = null;
      this.x = posX;
      this.y = posY;
   }

   public Command(String captionText, int actionId, Object param) {
      this.caption = captionText;
      this.idAction = actionId;
      this.p = param;
   }

   public final void paint(mGraphics g) {
      if (this.img != null) {
         g.drawImage(this.img, this.x, this.y, 0);
         if (this.isFocus) {
            if (this.imgFocus == null) {
               if (this.cmdClosePanel) {
                  g.drawImage(ItemMap.imageFlare, this.x + 8, this.y + 8, 3);
               } else {
                  g.drawImage(ItemMap.imageFlare, this.x - (this.img.equals(GameScr.imgMenu) ? 10 : 0), this.y, 0);
               }
            } else {
               g.drawImage(this.imgFocus, this.x, this.y, 0);
            }
         }

         if (this.caption != "" && this.caption != null) {
            if (!this.isFocus) {
               mFont.tahoma_7b_dark
                  .drawString(g, this.caption, this.x + mGraphics.getImageWidth(this.img) / 2, this.y + mGraphics.getImageHeight(this.img) / 2 - 5, 2);
               return;
            }

            mFont.tahoma_7b_green2
               .drawString(g, this.caption, this.x + mGraphics.getImageWidth(this.img) / 2, this.y + mGraphics.getImageHeight(this.img) / 2 - 5, 2);
         }
      } else {
         if (this.caption != "") {
            if (!this.isFocus) {
               paintOngMau(btnleft, btnmid, btnrighnt, this.x, this.y, this.w, g);
            } else {
               paintOngMau(btnleft1, btnmid1, btnrighnt1, this.x, this.y, this.w, g);
            }
         }

         int i = 0;
         int j = this.x + this.w / 2;
         if (this.icon != null) {
            i = this.icon.getWidth();
            j = this.x + i;
            if (!this.isFocus) {
               g.drawImage(this.icon, this.x, this.y, 0);
            } else {
               g.drawImage(this.icon, this.x, this.y + 1, 0);
            }
         }

         if (!this.isFocus) {
            mFont.tahoma_7b_dark.drawString(g, this.caption, j, this.y + 7, i == 0 ? 2 : 0);
         } else {
            mFont.tahoma_7b_green2.drawString(g, this.caption, j, this.y + 7, i == 0 ? 2 : 0);
         }
      }
   }

   public final void performAction() {
      GameCanvas.clearAllPointerEvent();
      if (this.playClickSound && (this.caption != null && !this.caption.equals("") && !this.caption.equals(mResources.talk) || this.img != null)) {
         SoundMn.gI();
      }

      if (this.idAction > 0) {
         if (this.actionListener != null) {
            this.actionListener.perform(this.idAction, this.p);
            return;
         }

         GameScr.gI().actionPerform(this.idAction, this.p);
      }
   }

   public final boolean isPointerPressInside() {
      this.isFocus = false;
      if (GameCanvas.isPointerHoldIn(this.x, this.y, this.w, this.h)) {
         if (GameCanvas.isPointerDown) {
            this.isFocus = true;
         }

         if (GameCanvas.isPointerJustRelease) {
            return true;
         }
      }

      return false;
   }

   public Command(String captionText, IActionListener listener, int actionId, Object param) {
      this.caption = captionText;
      this.idAction = actionId;
      this.actionListener = listener;
      this.p = param;
   }
}
