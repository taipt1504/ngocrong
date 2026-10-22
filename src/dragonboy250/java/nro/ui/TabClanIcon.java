package nro.ui;

import nro.GameCanvas;
import nro.gfx.ClanImage;
import nro.gfx.SmallImage;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.model.Char;
import nro.net.Service;
import nro.util.MyVector;
import nro.util.mResources;

public final class TabClanIcon implements IActionListener {
   public static Scroll scrMain;
   public int itemHeight = 24;
   public int currentListLength = 0;
   public int headerH = 50;
   public MyVector vItems = new MyVector("vItems");
   public Command left = new Command(mResources.SELECT, this, 1, null);
   public Command right = new Command(mResources.CLOSE, this, 2, null);
   public int x;
   public int lastSelect;
   public int w;
   public int selectIndex;
   public boolean isGetName;
   public int cmdx;
   public int cmx;
   public boolean isShow;
   public int y;
   public String name;
   public int cmtoX;
   public int h;
   public int cmvx;

   public final void paint(mGraphics g) {
      g.translate(-this.cmx, 0);
      PopUp.paintPopUp(g, this.x, this.y - 17, this.w, this.h + 17, -1, true);
      mFont.tahoma_7b_dark.drawString(g, mResources.selectClanIcon, this.x + this.w / 2, this.y - 7, 2);
      ClanImage clanimage;
      if (this.lastSelect >= 0
         && this.lastSelect <= ClanImage.vClanImage.size() - 1
         && (clanimage = (ClanImage)ClanImage.vClanImage.elementAt(this.lastSelect)).idImage != null) {
         Char.myCharz().paintBag(g, clanimage.idImage, GameCanvas.w / 2, this.y + 45, 1, false);
      }

      Char.myCharz().paintCharBody(g, GameCanvas.w / 2, this.y + 45, 1, Char.myCharz().cf, false);
      g.setClip(this.x, this.y + this.headerH, this.w, this.h - this.headerH - 10);
      if (scrMain != null) {
         g.translate(0, -scrMain.cmy);
      }

      for (int i = 0; i < this.currentListLength; i++) {
         int j = this.x + 10;
         int k;
         if ((k = this.y + i * this.itemHeight + this.headerH) + this.itemHeight - (scrMain != null ? scrMain.cmy : 0) >= this.y + this.headerH
            && k - (scrMain != null ? scrMain.cmy : 0) <= this.y + this.headerH + this.h) {
            ClanImage clanimage1 = (ClanImage)ClanImage.vClanImage.elementAt(i);
            mFont mfont = mFont.tahoma_7_grey;
            if (i == this.lastSelect) {
               mfont = mFont.tahoma_7_blue;
            }

            if (clanimage1.name != null) {
               mfont.drawString(g, clanimage1.name, j + 20, k, 0);
            }

            if (clanimage1.xu > 0) {
               mfont.drawString(g, clanimage1.xu + " " + mResources.gold, j + this.w - 20, k, 1);
            } else if (clanimage1.luong > 0) {
               mfont.drawString(g, clanimage1.luong + " " + mResources.ngoc, j + this.w - 20, k, 1);
            }

            if (clanimage1.idImage != null) {
               SmallImage.drawSmallImage(g, clanimage1.idImage[0], j, k, 0, 0);
            }
         }
      }

      g.translate(0, -g.getTranslateY());
      g.setClip(0, 0, GameCanvas.w, GameCanvas.h);
      Paint.paintCmdBar(g, this.left, (Command)null, this.right);
   }

   public void hide() {
      this.cmtoX = this.x + this.w;
   }

   public final void show(boolean isGetClanName) {
      Char.myCharz();
      this.isShow = true;
      this.isGetName = false;
      if (this.isGetName) {
         this.w = 170;
         this.h = 118;
         this.x = GameCanvas.w / 2 - this.w / 2;
         this.y = GameCanvas.h / 2 - this.h / 2;
      } else {
         this.w = 170;
         this.h = 170;
         this.x = GameCanvas.w / 2 - this.w / 2;
         this.y = GameCanvas.h / 2 - this.h / 2;
         if (GameCanvas.h < 240) {
            this.y -= 10;
         }
      }

      this.cmx = this.x;
      this.cmtoX = 0;
      this.currentListLength = ClanImage.vClanImage.size();
      if (GameCanvas.isTouch) {
         this.left.x = this.x;
         this.left.y = this.y + this.h + 5;
         this.right.x = this.x + this.w - 68;
         this.right.y = this.y + this.h + 5;
      }

      (scrMain = new Scroll()).setStyle(this.currentListLength, this.itemHeight, this.x, this.y + this.headerH, this.w, this.h - this.headerH, true, 1);
   }

   public final void perform(int idAction, Object p) {
      if (idAction == 2) {
         this.hide();
      }

      if (idAction == 1 && !this.isGetName && this.lastSelect >= 0) {
         this.hide();
         if (Char.myCharz().clan == null) {
            Service.gI().getClan((byte)2, ((ClanImage)ClanImage.vClanImage.elementAt(this.lastSelect)).ID, this.name);
            return;
         }

         Service.gI().getClan((byte)4, ((ClanImage)ClanImage.vClanImage.elementAt(this.lastSelect)).ID, "");
      }
   }
}
