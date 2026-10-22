package nro.model;

import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.effect.ServerEffect;
import nro.gfx.SmallImage;
import nro.gfx.SoundMn;
import nro.gfx.mFont;
import nro.gfx.mGraphics;
import nro.net.Service;
import nro.ui.Command;
import nro.ui.IActionListener;
import nro.ui.PopUp;
import nro.util.NinjaUtil;
import nro.util.StaticObj;
import nro.util.mResources;
import nro.util.mSystem;

public final class MagicTree extends Npc implements IActionListener {
   public static Image imgPea = mSystem.load("/mainImage/myTexture2dhatdau.png");
   public static boolean isPaint = true;
   public PopUp popUp = new PopUp("", 0, 0);
   public int delay = 0;
   public boolean isPeasEffect;
   public int[] peaPostionY;
   public long lastSecondTime;
   public String name;
   public boolean waitToUpdate;
   public long curTime;
   public int remainPeas;
   public boolean isUpdate;
   public int currPeas;
   public int seconds;
   public int id;
   public int[] peaPostionX;
   public boolean isUpdateTree;
   public int maxPeas;

   public final void paint(mGraphics g) {
      if (this.id != 0) {
         SmallImage.drawSmallImage(g, this.id, super.cx, super.cy, 0, StaticObj.BOTTOM_HCENTER);
         if (Char.myCharz().npcFocus != null && Char.myCharz().npcFocus.equals(this)) {
            g.drawRegion(Mob.imgHP, 0, 0, 9, 6, 0, super.cx, super.cy - SmallImage.smallImg[this.id][4] - 1, 33);
            if (this.name != null) {
               mFont.tahoma_7_yellow.drawString(g, this.name, super.cx, super.cy - SmallImage.smallImg[this.id][4] - 20, 2, mFont.tahoma_7_grey);
            }
         } else if (this.name != null) {
            mFont.tahoma_7_yellow.drawString(g, this.name, super.cx, super.cy - SmallImage.smallImg[this.id][4] - 17, 2, mFont.tahoma_7_grey);
         }

         try {
            for (int i = 0; i < this.currPeas; i++) {
               g.drawImage(
                  imgPea,
                  super.cx + this.peaPostionX[i] - SmallImage.smallImg[this.id][3] / 2,
                  super.cy + this.peaPostionY[i] - SmallImage.smallImg[this.id][4],
                  0
               );
            }
         } catch (Exception exception) {
         }

         if (super.indexEffTask >= 0 && super.effTask != null && super.cTypePk == 0) {
            SmallImage.drawSmallImage(
               g,
               super.effTask.arrEfInfo[super.indexEffTask].idImg,
               super.cx + super.effTask.arrEfInfo[super.indexEffTask].dx,
               super.cy - 15 + super.effTask.arrEfInfo[super.indexEffTask].dy,
               0,
               3
            );
            if (GameCanvas.gameTick % 2 == 0) {
               super.indexEffTask++;
               if (super.indexEffTask >= super.effTask.arrEfInfo.length) {
                  super.indexEffTask = 0;
               }
            }
         }
      }
   }

   public MagicTree(int npcId, int status, int x, int y, int templateId, int avatarId) {
      super(npcId, status, x, y, templateId, avatarId);
      this.popUp.command = new Command((String)null, this, 1, null);
      PopUp.addPopUp(this.popUp);
   }

   public final void perform(int idAction, Object p) {
      if (idAction == 1) {
         Service.gI().magicTree((byte)1);
      }
   }

   public final void update() {
      this.popUp.isPaint = isPaint;
      this.curTime = System.currentTimeMillis();
      if (this.curTime - this.lastSecondTime >= 1000L) {
         this.seconds--;
         this.lastSecondTime = this.curTime;
         if (this.seconds < 0) {
            this.seconds = 0;
         }
      }

      if (!this.isUpdate) {
         if (this.currPeas < this.maxPeas && this.seconds == 0) {
            this.waitToUpdate = true;
         }
      } else if (this.seconds == 0) {
         this.isUpdate = false;
         this.waitToUpdate = true;
      }

      if (this.waitToUpdate) {
         this.delay++;
         if (this.delay == 20) {
            this.delay = 0;
            this.waitToUpdate = false;
            Service.gI().requestMagicTree((byte)2);
         }
      }

      if (this.isUpdateTree) {
         this.isUpdateTree = false;
         if ((this.seconds < 0 || this.currPeas >= this.maxPeas) && (this.seconds < 0 || !this.isUpdate) && !this.isPeasEffect) {
            if (this.currPeas == this.maxPeas && !this.isUpdate) {
               this.popUp
                  .updateXYWH(
                     new String[]{mResources.canHarvest, this.currPeas + "/" + this.maxPeas}, super.cx, super.cy - 20 - SmallImage.smallImg[this.id][4]
                  );
            }
         } else {
            this.popUp
               .updateXYWH(
                  new String[]{!this.isUpdate ? this.currPeas + "/" + this.maxPeas : mResources.upgrading, NinjaUtil.getTime(this.seconds)},
                  super.cx,
                  super.cy - 20 - SmallImage.smallImg[this.id][4]
               );
         }
      }

      if (this.seconds >= 0 && this.currPeas < this.maxPeas || this.seconds >= 0 && this.isUpdate) {
         this.popUp.says[this.popUp.says.length - 1] = NinjaUtil.getTime(this.seconds);
      }

      if (this.isPeasEffect) {
         this.popUp.isPaint = false;
         ServerEffect.addServerEffect(
            98,
            super.cx + this.peaPostionX[this.currPeas - 1] - SmallImage.smallImg[this.id][3] / 2,
            super.cy + this.peaPostionY[this.currPeas - 1] - SmallImage.smallImg[this.id][4],
            1
         );
         this.currPeas--;
         if (GameCanvas.gameTick % 2 == 0) {
            SoundMn.gI();
         }

         if (this.currPeas == this.remainPeas) {
            this.popUp.isPaint = true;
            this.isUpdateTree = true;
            this.isPeasEffect = false;
         }
      }

      super.update();
   }
}
