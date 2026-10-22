package nro.model;

import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.effect.EffectData;
import nro.effect.ServerEffect;
import nro.gfx.SmallImage;
import nro.gfx.mGraphics;
import nro.map.TileMap;
import nro.net.Service;
import nro.screen.GameScr;
import nro.util.Res;
import nro.util.mSystem;

public final class BachTuoc extends Mob implements IMapObject {
   public static Image shadowBig = mSystem.load("/mainImage/shadowBig.png");
   public static EffectData data;
   public boolean isShadow = true;
   public int[] stand = new int[]{0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1};
   public int[] moveFrames = new int[]{0, 0, 0, 2, 2, 2, 3, 3, 3, 4, 4, 4};
   public int[] attack1Frames = new int[]{0, 0, 0, 4, 4, 4, 5, 5, 5, 6, 6, 6};
   public int[] attack2Frames = new int[]{0, 0, 0, 7, 7, 7, 8, 8, 8, 9, 9, 9, 10, 10, 10, 11, 11};
   public int xTo;
   public int yTo;
   public int shadowX;
   public int wCount;
   public int shadowY;
   public long[] dameHP;
   public Char[] charAttack;
   public int frame;
   public boolean isOutMap;
   public byte type;
   public int tick;

   public final void setInjure() {
   }

   public final void paint(mGraphics g) {
      if (data != null && !super.isHide) {
         if (super.isMafuba) {
            if (!super.changBody) {
               data.paintFrame(g, this.frame, super.xMFB, super.yMFB, super.dir == 1 ? 0 : 1, 2);
            } else {
               SmallImage.drawSmallImage(g, super.smallBody, super.xMFB, super.yMFB, super.dir == 1 ? 0 : 2, 33);
            }
         } else {
            if (this.isShadow && super.status != 0) {
               g.drawImage(shadowBig, this.shadowX, super.yFirst, 3);
               g.setClip(GameScr.cmx, GameScr.cmy - GameCanvas.transY, GameScr.gW, GameScr.gH + 2 * GameCanvas.transY);
            }

            g.translate(0, GameCanvas.transY);
            if (!super.changBody) {
               data.paintFrame(g, this.frame, super.x, super.y, super.dir == 1 ? 0 : 1, 2);
            } else {
               SmallImage.drawSmallImage(g, super.smallBody, super.x, super.y - 9, super.dir == 1 ? 0 : 2, 33);
            }

            g.translate(0, -GameCanvas.transY);
            int i = mGraphics.getImageWidth(super.imgHPtem);
            int j = mGraphics.getImageHeight(super.imgHPtem);
            int k = i;
            int l = super.x - i;
            int i1 = super.y - super.h - 5;
            int j1;
            if ((j1 = (i << 1) * super.per / 100) > i) {
               if ((j1 = j1 - i) <= 0) {
                  j1 = 0;
               }
            } else {
               k = j1;
               j1 = 0;
            }

            g.drawImage(GameScr.imgHP_tm_xam, l, i1, 20);
            g.drawImage(GameScr.imgHP_tm_xam, l + i, i1, 20);
            g.drawRegion(super.imgHPtem, 0, 0, k, j, 0, l, i1, 20);
            g.drawRegion(super.imgHPtem, 0, 0, j1, j, 0, l + i, i1, 20);
         }
      }
   }

   public final void checkFrameTick(int[] array) {
      this.tick++;
      if (this.tick > array.length - 1) {
         this.tick = 0;
      }

      this.frame = array[this.tick];
   }

   public final void setBody(short id) {
      super.changBody = true;
      super.smallBody = id;
   }

   public BachTuoc(int id, short pointX, short pointY, int mobTemplateId, long mobHp, long mobMaxHp) {
      int[] aint = new int[]{1, 1, 7, 7};
      byte[] abyte = new byte[]{-1, 1};
      super.mobId = id;
      super.x = pointX + 20;
      super.y = pointY;
      this.xTo = super.x;
      this.yTo = super.y;
      super.maxHp = mobMaxHp;
      super.hp = mobHp;
      super.templateId = 71;
      super.unusedMobParam = 100;
      this.updateHp_bar();
      data = null;
      data = new EffectData();
      String s = "/x" + mGraphics.zoomLevel + "/effectdata/" + 108 + "/data";

      try {
         data.readData2(s);
         data.img = mSystem.loadImage("/effectdata/108/img.png");
      } catch (Exception exception) {
         Service.gI().requestModTemplate(super.templateId);
      }

      super.w = data.width;
      super.h = data.height;
      super.status = 2;
   }

   public final void attackOtherMob(Mob targetMob) {
      super.cFocus = null;
      super.p1 = 0;
      super.p2 = 0;
      super.status = 3;
      this.tick = 0;
      super.dir = targetMob.x > super.x ? 1 : -1;
      int i = targetMob.x;
      int j = targetMob.y;
      if (Res.abs(i - super.x) < super.w << 1 && Res.abs(j - super.y) < super.h << 1) {
         if (super.x < i) {
            super.x = i - super.w;
         } else {
            super.x = i + super.w;
         }

         super.p3 = 0;
      } else {
         super.p3 = 1;
      }
   }

   public final boolean isInvisible() {
      return super.status == 0 || super.status == 1;
   }

   public final boolean isSpecial() {
      return super.templateId >= 58 && super.templateId <= 65 || super.templateId == 67 || super.templateId == 68;
   }

   public final void updateSuperEff() {
   }

   public final void stopMoving() {
      if (super.status == 5) {
         super.status = 2;
         super.p1 = super.p2 = super.p3 = 0;
      }
   }

   public final void update() {
      if (this.isUpdate()) {
         BachTuoc bachtuoc = this;
         byte b0 = TileMap.size;
         this.shadowX = super.x;
         this.wCount = 0;
         if (this.shadowY > 0 && !TileMap.tileTypeAt(this.shadowX, this.shadowY, 2)) {
            if (TileMap.tileTypeAt(this.shadowX / b0, this.shadowY / b0) == 0) {
               this.isOutMap = true;
            } else if (TileMap.tileTypeAt(this.shadowX / b0, this.shadowY / b0) != 0 && !TileMap.tileTypeAt(this.shadowX, this.shadowY, 2)) {
               this.shadowX = super.x;
               this.shadowY = super.y;
               this.isOutMap = false;
            }

            while (bachtuoc.isOutMap && bachtuoc.wCount < 10) {
               bachtuoc.wCount++;
               bachtuoc.shadowY += 24;
               if (TileMap.tileTypeAt(bachtuoc.shadowX, bachtuoc.shadowY, 2)) {
                  if (bachtuoc.shadowY % 24 != 0) {
                     bachtuoc.shadowY = bachtuoc.shadowY - bachtuoc.shadowY % 24;
                  }
                  break;
               }
            }
         }

         switch (super.status) {
            case 0:
            case 1:
               this.checkFrameTick(this.stand);
               if (GameCanvas.gameTick % 5 == 0) {
                  ServerEffect.addServerEffect(167, Res.random(super.x - 20, super.x + 20), Res.random(super.y - 40 + 20, super.y - 40 + 40), 1);
               }

               if (super.x != this.xTo || super.y != this.yTo) {
                  super.x = super.x + (this.xTo - super.x) / 4;
                  super.y = super.y + (this.yTo - super.y) / 4;
               }
               break;
            case 2:
               this.checkFrameTick(this.stand);
               if (super.x != this.xTo || super.y != this.yTo) {
                  super.x = super.x + (this.xTo - super.x) / 4;
                  super.y = super.y + (this.yTo - super.y) / 4;
               }

               return;
            case 3:
               this.updateMobAttack();
               return;
            case 4:
            default:
               break;
            case 5:
               super.timeStatus = 0;
               this.updateMobWalk();
               return;
            case 6:
               super.timeStatus = 0;
               super.p1++;
               super.y = super.y + super.p1;
               if (super.y >= super.yFirst) {
                  super.y = super.yFirst;
                  super.p1 = 0;
                  super.status = 5;
                  return;
               }
               break;
            case 7:
               return;
         }
      }
   }

   public final boolean isPaint() {
      if (super.x < GameScr.cmx) {
         return false;
      } else if (super.x > GameScr.cmx + GameScr.gW) {
         return false;
      } else if (super.y < GameScr.cmy) {
         return false;
      } else {
         return super.y > GameScr.cmy + GameScr.gH + 30 ? false : super.status != 0;
      }
   }

   public final void setAttack(Char targetChar) {
      super.cFocus = targetChar;
      super.p1 = 0;
      super.p2 = 0;
      super.status = 3;
      this.tick = 0;
      super.dir = targetChar.cx > super.x ? 1 : -1;
      int i = targetChar.cx;
      int j = targetChar.cy;
      if (Res.abs(i - super.x) < super.w << 1 && Res.abs(j - super.y) < super.h << 1) {
         if (super.x < i) {
            super.x = i - super.w;
         } else {
            super.x = i + super.w;
         }

         super.p3 = 0;
      } else {
         super.p3 = 1;
      }
   }

   public final void updateMobWalk() {
      this.checkFrameTick(this.moveFrames);
      super.x = super.x + (super.x < this.xTo ? 2 : -2);
      super.y = this.yTo;
      super.dir = super.x < this.xTo ? 1 : -1;
      if (Res.abs(super.x - this.xTo) <= 1) {
         super.x = this.xTo;
         super.status = 2;
      }
   }

   static {
      mSystem.load("/mainImage/myTexture2dmobHP.png");
   }

   public final int getH() {
      return 40;
   }

   public final void removeHoldEff() {
      if (super.holdEffID != 0) {
         super.holdEffID = 0;
      }
   }

   public final void removeBlindEff() {
   }

   public final void removeSleepEff() {
   }

   public final void setAttack(Char[] targets, long[] damages, byte attackType) {
      this.charAttack = targets;
      this.dameHP = damages;
      this.type = attackType;
      super.status = 3;
   }

   public final void startDie() {
      super.hp = 0L;
      super.hp = 0L;
      super.status = 1;
      super.p1 = -3;
      super.p2 = -super.dir;
      super.p3 = 0;
   }

   public final void clearBody() {
      super.changBody = false;
   }

   public final int getW() {
      return 40;
   }

   public final void move(short xMoveTo) {
      this.xTo = xMoveTo;
      super.status = 5;
   }

   public final void updateMobAttack() {
      if (this.type == 3) {
         if (this.tick == this.attack1Frames.length - 1) {
            super.status = 2;
         }

         super.dir = super.x < this.charAttack[0].cx ? 1 : -1;
         this.checkFrameTick(this.attack1Frames);
         super.x = super.x + (this.charAttack[0].cx - super.x) / 4;
         super.y = super.y + (this.charAttack[0].cy - super.y) / 4;
         this.xTo = super.x;
         if (this.tick == 8) {
            for (int i = 0; i < this.charAttack.length; i++) {
               this.charAttack[i].doInjure(this.dameHP[i], 0L, false, false);
               ServerEffect.addServerEffect(102, this.charAttack[i].cx, this.charAttack[i].cy, 1);
            }
         }
      }

      if (this.type == 4) {
         if (this.tick == this.attack2Frames.length - 1) {
            super.status = 2;
         }

         super.dir = super.x < this.charAttack[0].cx ? 1 : -1;
         this.checkFrameTick(this.attack2Frames);
         if (this.tick == 8) {
            for (int j = 0; j < this.charAttack.length; j++) {
               this.charAttack[j].doInjure(this.dameHP[j], 0L, false, false);
               ServerEffect.addServerEffect(102, this.charAttack[j].cx, this.charAttack[j].cy, 1);
            }
         }
      }
   }

   public final boolean checkIsBoss() {
      return super.isBoss || super.levelBoss > 0;
   }

   public final int getX() {
      return super.x;
   }

   public final int getY() {
      return super.y - 40;
   }

   public final boolean isUpdate() {
      return super.status != 0;
   }
}
