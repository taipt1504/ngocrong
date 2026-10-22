package nro.ui;

import nro.GameCanvas;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.screen.LoginScr;
import nro.util.mResources;
import nro.util.mSystem;

public final class MsgDlg extends Dialog {
   public int padLeft = 35;
   public long time = -1L;
   public String[] info;
   public boolean isWait;
   public int h;

   public MsgDlg() {
      if (GameCanvas.w <= 176) {
         this.padLeft = 10;
      }

      if (GameCanvas.w > 320) {
         this.padLeft = 80;
      }
   }

   public final void show() {
      GameCanvas.currentDialog = this;
      this.time = -1L;
   }

   public final void setInfo(String text, Command cmdLeft, Command cmdCenter, Command cmdRight) {
      this.info = mFont.tahoma_8b.splitFontArray(text, GameCanvas.w - ((this.padLeft << 1) + 20));
      super.left = cmdLeft;
      super.center = cmdCenter;
      super.right = cmdRight;
      this.h = 80;
      if (this.info.length >= 5) {
         this.h = this.info.length * mFont.tahoma_8b.getWidth() + 20;
      }

      if (GameCanvas.isTouch) {
         if (cmdLeft != null) {
            super.left.x = GameCanvas.w / 2 - 68 - 5;
            super.left.y = GameCanvas.h - 50;
         }

         if (cmdRight != null) {
            super.right.x = GameCanvas.w / 2 + 5;
            super.right.y = GameCanvas.h - 50;
         }

         if (cmdCenter != null) {
            super.center.x = GameCanvas.w / 2 - 35;
            super.center.y = GameCanvas.h - 50;
         }
      }

      this.isWait = false;
      this.time = -1L;
   }

   public final void paint(mGraphics g) {
      g.setClip(0, 0, GameCanvas.w, GameCanvas.h);
      if (!LoginScr.isContinueToLogin) {
         int i = GameCanvas.h - this.h - 38;
         int j = GameCanvas.w - (this.padLeft << 1);
         Paint.paintCmdBar(this.padLeft, i, j, this.h, g);
         i = i + (this.h - this.info.length * mFont.tahoma_8b.getWidth()) / 2 - 2;
         if (this.isWait) {
            i += 8;
            GameCanvas.paintShukiren(GameCanvas.hw, i - 12, g);
         }

         j = 0;

         for (int k = i; j < this.info.length; k += mFont.tahoma_8b.getWidth()) {
            mFont.tahoma_7b_dark.drawString(g, this.info[j], GameCanvas.hw, k, 2);
            j++;
         }

         super.paint(g);
      }
   }

   public final void update() {
      super.update();
      if (this.time != -1L && mSystem.currentTimeMillis() > this.time) {
         GameCanvas.endDlg();
      }
   }

   public final void pleaseWait() {
      this.setInfo(mResources.pleaseWait, (Command)null, (Command)null, (Command)null);
      GameCanvas.currentDialog = this;
      this.time = mSystem.currentTimeMillis() + 5000L;
   }

   public final void setInfo(String text) {
      this.info = mFont.tahoma_8b.splitFontArray(text, GameCanvas.w - ((this.padLeft << 1) + 20));
      this.h = 80;
      if (this.info.length >= 5) {
         this.h = this.info.length * mFont.tahoma_8b.getWidth() + 20;
      }
   }
}
