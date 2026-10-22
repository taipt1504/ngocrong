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

public final class BigBoss2 extends Mob implements IMapObject {
   public static Image imgShadowBig = mSystem.load("/mainImage/shadowBig.png");
   public static EffectData effData;
   public boolean isShowShadow = true;
   public int[] standFrames = new int[]{0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1};
   public int[] attack1Frames;
   public int[] attack2Frames;
   public int[] attack3Frames;
   public int[] fallFrames;
   public int moveToX;
   public int moveToY;
   public byte type;
   public int fallSpeed;
   public long[] dameHits;
   public Char[] charAttack;
   public int shadowX;
   public boolean isShadowFalling;
   public int tShock;
   public boolean shock;
   public int frame;
   public int shadowFallCount;
   public int shadowY;
   public boolean isFalling;
   public int tick;

   public final void updateMobAttack() {
      if (this.type == 0) {
         if (this.tick == this.attack1Frames.length - 1) {
            super.status = 2;
         }

         super.dir = super.x < this.charAttack[0].cx ? 1 : -1;
         this.checkFrameTick(this.attack1Frames);
         super.x = super.x + (this.charAttack[0].cx - super.x) / 4;
         super.y = super.y + (this.charAttack[0].cy - super.y) / 4;
         this.moveToX = super.x;
         if (this.tick == 8) {
            for (int i = 0; i < this.charAttack.length; i++) {
               this.charAttack[i].doInjure(this.dameHits[i], 0L, false, false);
               ServerEffect.addServerEffect(102, this.charAttack[i].cx, this.charAttack[i].cy, 1);
            }
         }
      }

      if (this.type == 1) {
         if (this.tick == this.attack2Frames.length - 1) {
            super.status = 2;
         }

         super.dir = super.x < this.charAttack[0].cx ? 1 : -1;
         this.checkFrameTick(this.attack2Frames);
         if (this.tick == 8) {
            for (int j = 0; j < this.charAttack.length; j++) {
               MonsterDart.addMonsterDart(super.x + (super.dir == 1 ? 45 : -45), super.y - 25, true, this.dameHits[j], 0L, this.charAttack[j], 24);
            }
         }
      }

      if (this.type == 2) {
         if (this.tick == this.attack3Frames.length - 1) {
            super.status = 2;
         }

         super.dir = super.x < this.charAttack[0].cx ? 1 : -1;
         this.checkFrameTick(this.attack3Frames);
         super.x = super.x + (this.charAttack[0].cx - super.x) / 4;
         this.moveToX = super.x;
         this.moveToY = super.y;
         if (this.tick == 12) {
            for (int k = 0; k < this.charAttack.length; k++) {
               this.charAttack[k].doInjure(this.dameHits[k], 0L, false, false);
               ServerEffect.addServerEffect(102, this.charAttack[k].cx, this.charAttack[k].cy, 1);
            }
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

   public final void setAttack(Char target) {
      super.cFocus = target;
      super.p1 = 0;
      super.p2 = 0;
      super.status = 3;
      this.tick = 0;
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

   public final void paint(mGraphics g) {
      if (effData != null && !super.isHide) {
         if (super.isMafuba) {
            if (!super.changBody) {
               effData.paintFrame(g, this.frame, super.xMFB, super.yMFB, super.dir == 1 ? 0 : 1, 2);
            } else {
               SmallImage.drawSmallImage(g, super.smallBody, super.xMFB, super.yMFB, super.dir == 1 ? 0 : 2, 33);
            }
         } else {
            if (this.isShowShadow && super.status != 0) {
               g.drawImage(imgShadowBig, this.shadowX, super.yFirst, 3);
               g.setClip(GameScr.cmx, GameScr.cmy - GameCanvas.transY, GameScr.gW, GameScr.gH + 2 * GameCanvas.transY);
            }

            g.translate(0, GameCanvas.transY);
            if (!super.changBody) {
               effData.paintFrame(g, this.frame, super.x, super.y, super.dir == 1 ? 0 : 1, 2);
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
            if (this.shock) {
               this.tShock++;
               EffecMn.addEff(new Effect(this.type == 2 ? 19 : 22, super.x + this.tShock * 50, super.y + 25, 2, 1, -1));
               EffecMn.addEff(new Effect(this.type == 2 ? 19 : 22, super.x - this.tShock * 50, super.y + 25, 2, 1, -1));
               if (this.tShock == 50) {
                  this.tShock = 0;
                  this.shock = false;
               }
            }
         }
      }
   }

   static {
      mSystem.load("/mainImage/myTexture2dmobHP.png");
   }

   public final boolean isUpdate() {
      return super.status != 0;
   }

   public BigBoss2(int id, short posX, short posY, int mobTemplateId, long hpValue, long maxHpValue) {
      int[] aint = new int[]{1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 2, 2, 2};
      aint = new int[]{1, 1, 2, 2, 3, 3, 2};
      this.attack1Frames = new int[]{0, 0, 0, 7, 7, 7, 8, 8, 8, 9, 9, 9};
      this.attack2Frames = new int[]{0, 0, 0, 10, 10, 10, 11, 11, 11, 12, 12, 12};
      aint = new int[]{0, 0, 1, 1, 4, 4, 6, 6, 8, 8, 25, 25, 26, 26, 28, 28, 30, 30, 32, 32, 2, 2, 1, 1};
      this.attack3Frames = new int[]{4, 4, 4, 5, 5, 5, 6, 6, 6, 6, 6, 6, 3, 3, 3, 2, 2, 2, 1, 1, 1};
      this.fallFrames = new int[]{6, 6, 6, 3, 3, 3, 2, 2, 2, 1, 1, 1};
      byte[] abyte = new byte[]{-1, 1};
      super.mobId = id;
      this.moveToX = super.x = posX + 20;
      this.moveToY = super.y = posY;
      super.yFirst = posY;
      super.hp = hpValue;
      super.maxHp = maxHpValue;
      super.templateId = 72;
      super.unusedMobParam = 100;
      this.updateHp_bar();
      effData = null;
      effData = new EffectData();
      String s = "/x" + mGraphics.zoomLevel + "/effectdata/" + 109 + "/data";

      try {
         effData.readData2(s);
         effData.img = mSystem.loadImage("/effectdata/109/img.png");
      } catch (Exception exception) {
         Service.gI().requestModTemplate(super.templateId);
      }

      super.w = effData.width;
      super.h = effData.height;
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

   public final void removeHoldEff() {
      if (super.holdEffID != 0) {
         super.holdEffID = 0;
      }
   }

   public final void updateMobWalk() {
   }

   public final void checkFrameTick(int[] array) {
      this.tick++;
      if (this.tick > array.length - 1) {
         this.tick = 0;
      }

      this.frame = array[this.tick];
   }

   public final int getY() {
      return super.y - 50;
   }

   public final void removeSleepEff() {
   }

   public final void updateSuperEff() {
   }

   public final int getX() {
      return super.x;
   }

   public final void setInjure() {
   }

   public final void stopMoving() {
      if (super.status == 5) {
         super.status = 2;
         super.p1 = super.p2 = super.p3 = 0;
      }
   }

   public final boolean isInvisible() {
      return super.status == 0 || super.status == 1;
   }

   public final int getH() {
      return 40;
   }

   public final void clearBody() {
      super.changBody = false;
   }

   public final boolean isSpecial() {
      return super.templateId >= 58 && super.templateId <= 65 || super.templateId == 67 || super.templateId == 68;
   }

   public final int getW() {
      return 50;
   }

   public final void removeBlindEff() {
   }

   public final void update() {
      if (this.isUpdate()) {
         BigBoss2 bigboss2 = this;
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

            while (bigboss2.isShadowFalling && bigboss2.shadowFallCount < 10) {
               bigboss2.shadowFallCount++;
               bigboss2.shadowY += 24;
               if (TileMap.tileTypeAt(bigboss2.shadowX, bigboss2.shadowY, 2)) {
                  if (bigboss2.shadowY % 24 != 0) {
                     bigboss2.shadowY = bigboss2.shadowY - bigboss2.shadowY % 24;
                  }
                  break;
               }
            }
         }

         switch (super.status) {
            case 0:
            case 1:
               this.checkFrameTick(this.standFrames);
               if (GameCanvas.gameTick % 5 == 0) {
                  ServerEffect.addServerEffect(167, Res.random(super.x - 25, super.x + 25), Res.random(super.y - 50 + 20, super.y - 50 + 40), 1);
               }

               if (super.x != this.moveToX || super.y != this.moveToY) {
                  super.x = super.x + (this.moveToX - super.x) / 4;
                  super.y = super.y + (this.moveToY - super.y) / 4;
               }
               break;
            case 2:
               this.checkFrameTick(this.standFrames);
               if (super.x != this.moveToX || super.y != this.moveToY) {
                  super.x = super.x + (this.moveToX - super.x) / 4;
                  super.y = super.y + (this.moveToY - super.y) / 4;
               }

               return;
            case 3:
               this.updateMobAttack();
               return;
            case 4:
               super.timeStatus = 0;
               if (this.isFalling) {
                  super.x = this.moveToX;
                  this.fallSpeed += 2;
                  super.y = super.y + this.fallSpeed;
                  this.checkFrameTick(this.fallFrames);
                  if (super.y > super.yFirst) {
                     super.y = super.yFirst;
                     this.isFalling = false;
                     this.fallSpeed = 0;
                     super.status = 2;
                     GameScr.shock_scr = 10;
                     this.shock = true;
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

   public final boolean checkIsBoss() {
      return super.isBoss || super.levelBoss > 0;
   }

   public final void startDie() {
      super.hp = 0L;
      super.hp = 0L;
      super.status = 1;
      super.p1 = -3;
      super.p2 = -super.dir;
      super.p3 = 0;
   }

   public final void setBody(short id) {
      super.changBody = true;
      super.smallBody = id;
   }

   public final void setAttack(Char[] targets, long[] damages, byte attackType) {
      super.status = 3;
      this.charAttack = targets;
      this.dameHits = damages;
      this.type = attackType;
      this.tick = 0;
   }
}
