package nro.model;

import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.effect.EffecMn;
import nro.effect.Effect;
import nro.effect.EffectData;
import nro.effect.MonsterDart;
import nro.effect.ServerEffect;
import nro.gfx.SmallImage;
import nro.gfx.mGraphics;
import nro.map.TileMap;
import nro.net.Service;
import nro.screen.GameScr;
import nro.util.Res;
import nro.util.mSystem;

public final class BigBoss extends Mob implements IMapObject {
   public static Image shadowBig = mSystem.load("/mainImage/shadowBig.png");
   public static EffectData bossEffData;
   public boolean isShadow = true;
   public int[] standFrames = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1};
   public int[] standFrames2 = new int[]{37, 37, 37, 38, 38, 38, 39, 39, 40, 40, 40, 39, 39, 39, 38, 38, 38};
   public int[] dartAttackFrames;
   public int[] attack1Frames;
   public int[] attack2Frames;
   public int[] attack1Frames2;
   public int[] attack2Frames2;
   public int[] flyUpFrames;
   public int[] flyDownFrames;
   public boolean isSecondForm;
   public int shadowY;
   public int shockwaveCount;
   public boolean isFlyUp;
   public int shadowX;
   public long[] attackDames;
   public boolean isShadowFalling;
   public Char[] charAttack;
   public int shadowFallCount;
   public int landX;
   public byte attackType;
   public int flySpeed;
   public int frame;
   public boolean isShockwave;
   public int frameIndex;
   public boolean isFlyDown;

   public final void setAttack(Char[] chars, long[] dames, byte type) {
      this.charAttack = chars;
      this.attackDames = dames;
      this.attackType = type;
      this.frameIndex = 0;
      if (type < 3) {
         super.status = 3;
      }

      if (type == 3) {
         this.isFlyUp = true;
         super.status = 4;
      }

      if (type == 4) {
         for (int i = 0; i < this.charAttack.length; i++) {
            this.charAttack[i].doInjure(this.attackDames[i], 0L, false, false);
         }
      }

      if (type == 7) {
         super.status = 3;
      }
   }

   public final boolean isUpdate() {
      return super.status != 0;
   }

   public final void paint(mGraphics g) {
      if (bossEffData != null && !super.isHide) {
         if (super.isMafuba) {
            if (!super.changBody) {
               bossEffData.paintFrame(g, this.frame, super.xMFB, super.yMFB, super.dir == 1 ? 0 : 1, 2);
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
               bossEffData.paintFrame(g, this.frame, super.x, super.y, super.dir == 1 ? 0 : 1, 2);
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
            if (this.isShockwave) {
               this.shockwaveCount++;
               EffecMn.addEff(new Effect(this.attackType == 2 ? 19 : 22, super.x + this.shockwaveCount * 50, super.y + 25, 2, 1, -1));
               EffecMn.addEff(new Effect(this.attackType == 2 ? 19 : 22, super.x - this.shockwaveCount * 50, super.y + 25, 2, 1, -1));
               if (this.shockwaveCount == 50) {
                  this.shockwaveCount = 0;
                  this.isShockwave = false;
               }
            }
         }
      }
   }

   public final void removeSleepEff() {
   }

   public final void updateMobAttack() {
      if (this.attackType == 7) {
         if (this.frameIndex > 8) {
            this.frameIndex = 8;
         }

         this.checkFrameTick(this.dartAttackFrames);
         if (GameCanvas.gameTick % 4 == 0) {
            ServerEffect.addServerEffect(70, super.x + (super.dir == 1 ? 15 : -15), super.y - 40, 1);
         }
      }

      if (this.attackType == 0) {
         if (this.frameIndex == this.dartAttackFrames.length - 1) {
            super.status = 2;
         }

         super.dir = super.x < this.charAttack[0].cx ? 1 : -1;
         this.checkFrameTick(this.dartAttackFrames);
         if (this.frameIndex == 8) {
            for (int i = 0; i < this.charAttack.length; i++) {
               MonsterDart.addMonsterDart(super.x + (super.dir == 1 ? 45 : -45), super.y - 30, true, this.attackDames[i], 0L, this.charAttack[i], 24);
            }
         }
      }

      if (this.attackType == 1) {
         if (this.frameIndex == (this.isSecondForm ? this.attack1Frames2.length - 1 : this.attack1Frames.length - 1)) {
            super.status = 2;
         }

         super.dir = super.x < this.charAttack[0].cx ? 1 : -1;
         this.checkFrameTick(this.isSecondForm ? this.attack1Frames2 : this.attack1Frames);
         super.x = super.x + (this.charAttack[0].cx - super.x) / 4;
         super.y = super.y + (this.charAttack[0].cy - super.y) / 4;
         if (this.frameIndex == 18) {
            for (int j = 0; j < this.charAttack.length; j++) {
               this.charAttack[j].doInjure(this.attackDames[j], 0L, false, false);
               ServerEffect.addServerEffect(102, this.charAttack[j].cx, this.charAttack[j].cy, 1);
            }
         }
      }

      if (this.attackType == 2) {
         if (this.frameIndex == (this.isSecondForm ? this.attack2Frames2.length - 1 : this.attack2Frames.length - 1)) {
            super.status = 2;
         }

         super.dir = super.x < this.charAttack[0].cx ? 1 : -1;
         this.checkFrameTick(this.isSecondForm ? this.attack2Frames2 : this.attack2Frames);
         if (this.frameIndex == 13) {
            GameScr.shock_scr = 10;
            this.isShockwave = true;

            for (int k = 0; k < this.charAttack.length; k++) {
               this.charAttack[k].doInjure(this.attackDames[k], 0L, false, false);
            }
         }
      }
   }

   public final void startDie() {
      super.hp = 0L;
      super.hp = 0L;
      super.status = 1;
      super.p1 = -3;
      super.p2 = -super.dir;
      super.p3 = 0;
   }

   public final void updateMobWalk() {
   }

   public final void setFlyUp() {
      super.status = 4;
      this.isFlyUp = true;
   }

   public final void removeHoldEff() {
      if (super.holdEffID != 0) {
         super.holdEffID = 0;
      }
   }

   public final int getW() {
      return 60;
   }

   public final void stopMoving() {
      if (super.status == 5) {
         super.status = 2;
         super.p1 = super.p2 = super.p3 = 0;
      }
   }

   public final void attackOtherMob(Mob mob) {
      super.cFocus = null;
      super.p1 = 0;
      super.p2 = 0;
      super.status = 3;
      this.frameIndex = 0;
      super.dir = mob.x > super.x ? 1 : -1;
      int i = mob.x;
      int j = mob.y;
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

   public final boolean isSpecial() {
      return super.templateId >= 58 && super.templateId <= 65 || super.templateId == 67 || super.templateId == 68;
   }

   public final void setAttack(Char target) {
      super.cFocus = target;
      super.p1 = 0;
      super.p2 = 0;
      super.status = 3;
      this.frameIndex = 0;
      super.dir = target.cx > super.x ? 1 : -1;
      int i = target.cx;
      int j = target.cy;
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

   public final void setBody(short bodyId) {
      super.changBody = true;
      super.smallBody = bodyId;
   }

   public final int getY() {
      return this.isSecondForm ? super.y - 20 : super.y - 60;
   }

   public final boolean isInvisible() {
      return super.status == 0 || super.status == 1;
   }

   public final void setInjure() {
   }

   public final int getX() {
      return super.x;
   }

   public final void checkFrameTick(int[] frames) {
      this.frameIndex++;
      if (this.frameIndex > frames.length - 1) {
         this.frameIndex = 0;
      }

      this.frame = frames[this.frameIndex];
   }

   public final boolean checkIsBoss() {
      return super.isBoss || super.levelBoss > 0;
   }

   public BigBoss(int id, short startX, short startY, int mobTemplateId, long startHp, long maximumHp, int form) {
      int[] aint = new int[]{1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 2, 2, 2};
      aint = new int[]{1, 1, 2, 2, 3, 3, 2};
      this.dartAttackFrames = new int[]{0, 0, 34, 34, 35, 35, 36, 36, 2, 2, 1, 1};
      this.attack1Frames = new int[]{0, 0, 0, 4, 4, 6, 6, 9, 9, 10, 10, 13, 13, 15, 15, 17, 17, 19, 19, 21, 21, 23, 23};
      this.attack2Frames = new int[]{0, 0, 1, 1, 4, 4, 6, 6, 8, 8, 25, 25, 26, 26, 28, 28, 30, 30, 32, 32, 2, 2, 1, 1};
      this.attack1Frames2 = new int[]{37, 37, 5, 5, 7, 7, 11, 11, 14, 14, 16, 16, 18, 18, 20, 20, 22, 22, 24, 24};
      this.attack2Frames2 = new int[]{37, 37, 37, 38, 38, 5, 5, 7, 7, 11, 11, 27, 27, 29, 29, 31, 31, 33, 33, 38, 38};
      this.flyUpFrames = new int[]{8, 8, 9, 9, 10, 10, 12, 12};
      this.flyDownFrames = new int[]{0, 0, 1, 1, 4, 4, 6, 6, 8, 8, 25, 25, 26, 26, 28, 28, 30, 30, 32, 32, 2, 2, 1, 1};
      byte[] abyte = new byte[]{-1, 1};
      super.xFirst = super.x = startX + 20;
      super.yFirst = super.y = startY;
      super.mobId = id;
      super.hp = startHp;
      super.maxHp = maximumHp;
      super.templateId = 70;
      super.unusedMobParam = 100;
      this.updateHp_bar();
      if (form == 0) {
         bossEffData = null;
         bossEffData = new EffectData();
         String s = "/x" + mGraphics.zoomLevel + "/effectdata/" + 101 + "/data";

         try {
            bossEffData.readData2(s);
            bossEffData.img = mSystem.loadImage("/effectdata/101/img.png");
         } catch (Exception exception) {
            Service.gI().requestModTemplate(super.templateId);
         }

         super.w = bossEffData.width;
         super.h = bossEffData.height;
      }

      if (form == 1) {
         this.loadSecondFormData();
      }

      if (form == 2) {
         this.loadSecondFormData();
         this.isSecondForm = true;
      }

      super.status = 2;
   }

   public final void update() {
      if (this.isUpdate()) {
         BigBoss bigboss = this;
         byte b0 = TileMap.size;
         this.shadowX = super.x;
         this.shadowFallCount = 0;
         if (this.shadowY > 0 && !TileMap.tileTypeAt(this.shadowX, this.shadowY, 2)) {
            if (TileMap.tileTypeAt(this.shadowX / b0, this.shadowY / b0) == 0) {
               this.isShadowFalling = true;
            } else if (TileMap.tileTypeAt(this.shadowX / b0, this.shadowY / b0) != 0 && !TileMap.tileTypeAt(this.shadowX, this.shadowY, 2)) {
               this.shadowX = super.x;
               this.shadowY = super.y;
               this.isShadowFalling = false;
            }

            while (bigboss.isShadowFalling && bigboss.shadowFallCount < 10) {
               bigboss.shadowFallCount++;
               bigboss.shadowY += 24;
               if (TileMap.tileTypeAt(bigboss.shadowX, bigboss.shadowY, 2)) {
                  if (bigboss.shadowY % 24 != 0) {
                     bigboss.shadowY = bigboss.shadowY - bigboss.shadowY % 24;
                  }
                  break;
               }
            }
         }

         switch (super.status) {
            case 0:
            case 1:
               this.checkFrameTick(this.isSecondForm ? this.standFrames2 : this.standFrames);
               if (GameCanvas.gameTick % 5 == 0) {
                  ServerEffect.addServerEffect(167, Res.random(super.x - 30, super.x + 30), Res.random(this.getY() + 20, this.getY() + 40), 1);
               }

               if (super.x != super.xFirst || super.y != super.yFirst) {
                  super.x = super.x + (super.xFirst - super.x) / 4;
                  super.y = super.y + (super.yFirst - super.y) / 4;
               }
               break;
            case 2:
               this.checkFrameTick(this.isSecondForm ? this.standFrames2 : this.standFrames);
               if (super.x != super.xFirst || super.y != super.yFirst) {
                  super.x = super.x + (super.xFirst - super.x) / 4;
                  super.y = super.y + (super.yFirst - super.y) / 4;
               }

               return;
            case 3:
               this.updateMobAttack();
               return;
            case 4:
               super.timeStatus = 0;
               if (this.isFlyUp) {
                  this.flySpeed++;
                  super.y = super.y - this.flySpeed;
                  this.checkFrameTick(this.flyUpFrames);
                  if (super.y <= -500) {
                     this.isFlyUp = false;
                     this.isFlyDown = true;
                     this.flySpeed = 0;
                  }
               }

               if (this.isFlyDown) {
                  super.x = this.landX;
                  this.flySpeed += 2;
                  super.y = super.y + this.flySpeed;
                  this.checkFrameTick(this.flyDownFrames);
                  if (super.y > super.yFirst) {
                     super.y = super.yFirst;
                     this.isFlyDown = false;
                     this.flySpeed = 0;
                     super.status = 2;
                     GameScr.shock_scr = 10;
                     this.isShockwave = true;
                  }
               }

               return;
            case 5:
               super.timeStatus = 0;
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

   public final void clearBody() {
      super.changBody = false;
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

   public final void updateSuperEff() {
   }

   public final void loadSecondFormData() {
      bossEffData = null;
      bossEffData = new EffectData();
      String s = "/x" + mGraphics.zoomLevel + "/effectdata/" + 100 + "/data";

      try {
         bossEffData.readData2(s);
         bossEffData.img = mSystem.loadImage("/effectdata/100/img.png");
      } catch (Exception exception) {
         Service.gI().requestModTemplate(super.templateId);
      }

      super.status = 2;
      super.w = bossEffData.width;
      super.h = bossEffData.height;
   }

   public final int getH() {
      return 40;
   }

   public final void removeBlindEff() {
   }
}
