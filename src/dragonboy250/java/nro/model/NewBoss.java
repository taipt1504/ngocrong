package nro.model;

import javax.microedition.lcdui.Image;
import nro.GameCanvas;
import nro.effect.ServerEffect;
import nro.gfx.SmallImage;
import nro.gfx.mGraphics;
import nro.map.TileMap;
import nro.net.Controller;
import nro.net.Service;
import nro.screen.GameScr;
import nro.util.Res;
import nro.util.mSystem;

public final class NewBoss extends Mob implements IMapObject {
   public static Image shadowBig = mSystem.load("/mainImage/shadowBig.png");
   public boolean isShadow = true;
   public int clampRightX = -1;
   public int clampLeftX = -1;
   public int yTemp = -1;
   public int[][] frameArr;
   public int xTo;
   public int yTo;
   public byte type;
   public int frame;
   public int xShadow;
   public Char[] charAttack;
   public int tick;
   public int offset;
   public long[] dameHP;
   public int yShadow;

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

   public final void startDie() {
      super.hp = 0L;
      super.hp = 0L;
      super.status = 1;
      super.p1 = -3;
      super.p2 = -super.dir;
      super.p3 = 0;
   }

   public NewBoss(int id, short pointX, short pointY, int mobTemplateId, long mobHp, long mobMaxHp) {
      byte[] abyte = new byte[]{-1, 1};
      this.frameArr = new int[][]{
         {0, 0, 0, 0, 1, 1, 1, 1},
         {0, 0, 0, 0, 1, 1, 1, 1},
         {0, 0, 0, 0, 1, 1, 1, 1},
         {0, 0, 0, 0, 1, 1, 1, 1},
         {0, 0, 0, 0, 1, 1, 1, 1},
         {0, 0, 0, 0, 1, 1, 1, 1},
         {0, 0, 0, 0, 1, 1, 1, 1},
         {0, 0, 0, 0, 1, 1, 1, 1},
         {0, 0, 0, 0, 1, 1, 1, 1},
         {0, 0, 0, 0, 1, 1, 1, 1},
         {0, 0, 0, 0, 1, 1, 1, 1},
         {0, 0, 0, 0, 1, 1, 1, 1},
         {0, 0, 0, 0, 1, 1, 1, 1},
         {0, 0, 0, 0, 1, 1, 1, 1},
         {0, 0, 0, 0, 1, 1, 1, 1},
         {0, 0, 0, 0, 1, 1, 1, 1},
         {0, 0, 0, 0, 1, 1, 1, 1}
      };
      super.mobId = id;
      super.x = super.xFirst = pointX + 20;
      super.y = super.yFirst = pointY;
      this.xTo = super.x;
      this.yTo = super.y;
      super.maxHp = mobMaxHp;
      super.hp = mobHp;
      super.templateId = mobTemplateId;
      super.unusedMobParam = 100;
      this.updateHp_bar();
      if (Mob.arrMobTemplate[super.templateId].data == null) {
         Service.gI().requestModTemplate(super.templateId);
      }

      super.status = 2;
      this.frameArr = (int[][])null;
   }

   public final void stopMoving() {
      if (super.status == 5) {
         super.status = 2;
         super.p1 = super.p2 = super.p3 = 0;
      }
   }

   public final void loadNewBossFrames() {
      try {
         this.frameArr = (int[][])Controller.frameNewBoss.get(String.valueOf(super.templateId));
         super.w = Mob.arrMobTemplate[super.templateId].data.width;
         super.h = Mob.arrMobTemplate[super.templateId].data.height;
      } catch (Exception exception) {
      }
   }

   public final void setStandFly() {
      super.status = 4;
   }

   public final void updateSuperEff() {
   }

   public final void setAttack(Char targetChar) {
      super.cFocus = targetChar;
      super.p1 = 0;
      super.p2 = 0;
      super.status = 3;
      this.tick = 0;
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
      this.checkFrameTick(this.frameArr[1]);
      byte b0 = Mob.arrMobTemplate[super.templateId].speed;
      int i = Mob.arrMobTemplate[super.templateId].speed;
      if (Res.abs(super.x - this.xTo) < b0) {
         i = Res.abs(super.x - this.xTo);
      }

      super.x = super.x + (super.x < this.xTo ? i : -i);
      super.y = this.yTo;
      if (super.x < this.xTo) {
         super.dir = 1;
      } else if (super.x > this.xTo) {
         super.dir = -1;
      }

      if (Res.abs(super.x - this.xTo) <= 1) {
         super.x = this.xTo;
         super.status = 2;
      }
   }

   public final void move(short xMoveTo, short yMoveTo) {
      if (yMoveTo != -1) {
         if (Res.distance(super.x, super.y, this.xTo, this.yTo) > 100) {
            super.x = xMoveTo;
            super.y = yMoveTo;
            super.status = 2;
         } else {
            this.xTo = xMoveTo;
            this.yTo = yMoveTo;
            super.status = 5;
         }
      } else {
         this.xTo = xMoveTo;
         super.status = 5;
      }
   }

   public final void setBody(short id) {
      super.changBody = true;
      super.smallBody = id;
   }

   public final void checkFrameTick(int[] array) {
      this.tick++;
      if (this.tick > array.length - 1) {
         this.tick = 0;
      }

      this.frame = array[this.tick];
   }

   public final void removeSleepEff() {
   }

   public final int getW() {
      return super.w;
   }

   public final int getX() {
      return super.x;
   }

   public final void removeBlindEff() {
   }

   public final void attackOtherMob(Mob targetMob) {
      super.cFocus = null;
      super.p1 = 0;
      super.p2 = 0;
      super.status = 3;
      this.tick = 0;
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

   public final void updateMobAttack() {
      if (this.tick == this.frameArr[this.type + 1].length - 1) {
         super.status = 2;
      }

      this.checkFrameTick(this.frameArr[this.type + 1]);
      if (this.tick == this.frameArr[15][this.type - 1]) {
         for (int i = 0; i < this.charAttack.length; i++) {
            this.charAttack[i].doInjure(this.dameHP[i], 0L, false, false);
            ServerEffect.addServerEffect(this.frameArr[16][this.type - 1], this.charAttack[i].cx, this.charAttack[i].cy, 1);
         }
      }
   }

   public final void update() {
      if (this.frameArr == null && Mob.arrMobTemplate[super.templateId].data != null) {
         this.loadNewBossFrames();
      }

      if (this.frameArr != null && this.isUpdate()) {
         NewBoss newboss = this;
         int i = 0;
         this.xShadow = super.x;
         if (TileMap.tileTypeAt(super.x, super.y, 2)) {
            this.yShadow = super.y;
         } else {
            this.yShadow = super.y;

            while (i < 30) {
               i++;
               newboss.yShadow += 24;
               if (TileMap.tileTypeAt(newboss.xShadow, newboss.yShadow, 2)) {
                  if (newboss.yShadow % 24 != 0) {
                     newboss.yShadow = newboss.yShadow - newboss.yShadow % 24;
                  }
                  break;
               }
            }
         }

         switch (super.status) {
            case 0:
            case 1:
               this.tick++;
               if (this.tick > this.frameArr[13].length - 1) {
                  this.tick = this.frameArr[13].length - 1;
               }

               this.frame = this.frameArr[13][this.tick];
               if (super.x != this.xTo || super.y != this.yTo) {
                  super.x = super.x + (this.xTo - super.x) / 4;
                  super.y = super.y + (this.yTo - super.y) / 4;
               }
               break;
            case 2:
               this.checkFrameTick(this.frameArr[0]);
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
               super.update();
               return;
         }
      }
   }

   public final void paint(mGraphics g) {
      if (Mob.arrMobTemplate[super.templateId].data != null && !super.isHide) {
         if (super.isMafuba) {
            if (!super.changBody) {
               Mob.arrMobTemplate[super.templateId].data.paintFrame(g, this.frame, super.xMFB, super.yMFB, super.dir == 1 ? 0 : 1, 2);
            } else {
               SmallImage.drawSmallImage(g, super.smallBody, super.xMFB, super.yMFB, super.dir == 1 ? 0 : 2, 33);
            }
         } else {
            if (this.isShadow) {
               byte b0 = TileMap.size;
               if ((TileMap.mapID < 114 || TileMap.mapID > 120) && TileMap.mapID != 127 && TileMap.mapID != 128) {
                  if (TileMap.tileTypeAt(this.xShadow + b0 / 2, this.yShadow + 1, 4)) {
                     g.setClip(this.xShadow / b0 * b0, (this.yShadow - 30) / b0 * b0, b0, 100);
                  } else if (TileMap.tileTypeAt((this.xShadow - b0 / 2) / b0, (this.yShadow + 1) / b0) == 0) {
                     g.setClip(this.xShadow / b0 * b0, (this.yShadow - 30) / b0 * b0, 100, 100);
                  } else if (TileMap.tileTypeAt((this.xShadow + b0 / 2) / b0, (this.yShadow + 1) / b0) == 0) {
                     g.setClip(this.xShadow / b0 * b0, (this.yShadow - 30) / b0 * b0, b0, 100);
                  } else if (TileMap.tileTypeAt(this.xShadow - b0 / 2, this.yShadow + 1, 8)) {
                     g.setClip(this.xShadow / 24 * b0, (this.yShadow - 30) / b0 * b0, b0, 100);
                  }
               }

               g.drawImage(shadowBig, this.xShadow, this.yShadow - 5, 3);
               g.setClip(GameScr.cmx, GameScr.cmy - GameCanvas.transY, GameScr.gW, GameScr.gH + 2 * GameCanvas.transY);
            }

            g.translate(0, GameCanvas.transY);
            if (!super.changBody) {
               if (this.yTemp == -1) {
                  this.yTemp = super.y;
               }

               if (TileMap.tileTypeAt(super.x + 33, super.y, 4)) {
                  this.clampLeftX = TileMap.tileXofPixel(super.x + 33) - 33;
                  this.clampRightX = TileMap.tileXofPixel(super.x + 33);
                  if (super.x > this.clampLeftX && super.x < this.clampRightX && this.clampRightX != -1) {
                     super.x = this.clampLeftX;
                  }
               }

               if (super.y < this.yTemp && this.yTemp != -1) {
                  this.yTemp = super.y;
                  super.x += 33;
               }

               if (super.y > this.yTemp) {
                  this.yTemp = super.y;
                  super.x -= 33;
               }

               Mob.arrMobTemplate[super.templateId].data.paintFrame(g, this.frame, super.x, super.y, super.dir == 1 ? 0 : 1, 2);
            } else {
               SmallImage.drawSmallImage(g, super.smallBody, super.x, super.y - 9, super.dir == 1 ? 0 : 2, 33);
            }

            g.translate(0, -GameCanvas.transY);
            if (super.hp > 0L) {
               int j2 = mGraphics.getImageWidth(super.imgHPtem);
               int i = mGraphics.getImageHeight(super.imgHPtem);
               int j = j2;
               int k = super.x - j2;
               int l = super.y - super.h - 5;
               int i1;
               int j1 = i1 = (j2 << 1) * super.per / 100;
               if (super.per_tem >= super.per) {
                  int k1 = super.per_tem;
                  int l1;
                  if (GameCanvas.gameTick % 6 > 3) {
                     int i2 = this.offset;
                     l1 = i2;
                     this.offset = i2 + 1;
                  } else {
                     l1 = this.offset;
                  }

                  j1 = j2 * (super.per_tem = k1 - l1) / 100;
                  if (super.per_tem <= 0) {
                     super.per_tem = 0;
                  }

                  if (super.per_tem < super.per) {
                     super.per_tem = super.per;
                  }

                  if (this.offset >= 3) {
                     this.offset = 3;
                  }
               }

               if (i1 > j2) {
                  if ((i1 = i1 - j2) <= 0) {
                     i1 = 0;
                  }
               } else {
                  j = i1;
                  i1 = 0;
               }

               g.drawImage(GameScr.imgHP_tm_xam, k, l, 20);
               g.drawImage(GameScr.imgHP_tm_xam, k + j2, l, 20);
               g.setColor(16777215);
               g.fillRect(k, l, j1, 2);
               g.drawRegion(super.imgHPtem, 0, 0, j, i, 0, k, l, 20);
               g.drawRegion(super.imgHPtem, 0, 0, i1, i, 0, k + j2, l, 20);
            }
         }
      }
   }

   public final void removeHoldEff() {
      if (super.holdEffID != 0) {
         super.holdEffID = 0;
      }
   }

   public final boolean isUpdate() {
      return super.status != 0;
   }

   static {
      mSystem.load("/mainImage/myTexture2dmobHP.png");
   }

   public final void setAttackChars(Char[] targets, long[] damages, byte attackType, byte direction) {
      this.charAttack = targets;
      this.dameHP = damages;
      this.type = attackType;
      super.dir = direction;
      super.status = 3;
      if (super.x != this.xTo || super.y != this.yTo) {
         super.x = super.x + (this.xTo - super.x) / 4;
         super.y = super.y + (this.yTo - super.y) / 4;
      }
   }

   public final void setInHell() {
      super.status = 0;
   }

   public final int getY() {
      return super.y;
   }

   public final int getH() {
      return super.h;
   }

   public final void clearBody() {
      super.changBody = false;
   }

   public final boolean checkIsBoss() {
      return super.isBoss || super.levelBoss > 0;
   }

   public final boolean isInvisible() {
      return super.status == 0 || super.status == 1;
   }
}
